package com.tl.bjts.swgl.dzba.service.impl;

import com.google.gson.reflect.TypeToken;
import com.tl.bjts.swgl.dzba.dao.jsxt.JsxtAccessMapper;
import com.tl.bjts.swgl.dzba.dao.msba.MsbaAccessMapper;
import com.tl.bjts.swgl.dzba.dao.profile.DsfDeclareCompanyinfoProfileMapper;
import com.tl.bjts.swgl.dzba.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.dzba.datasource.TargetDataSource;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.ResultCode;
import com.tl.bjts.swgl.dzba.model.domain.DsfDeclareCompanyinfoProfile;
import com.tl.bjts.swgl.dzba.model.domain.Nsrxx;
import com.tl.bjts.swgl.dzba.model.dto.msba.MsbaContentDTO;
import com.tl.bjts.swgl.dzba.model.dto.msba.MsbaPushDTO;
import com.tl.bjts.swgl.dzba.model.dto.msba.MsbaResultDTO;
import com.tl.bjts.swgl.dzba.model.vo.msba.MsbaResultVO;
import com.tl.bjts.swgl.dzba.service.IMsbaService;
import com.tl.bjts.swgl.dzba.service.impl.innerfile.InnerFileCommonService;
import com.tl.bjts.swgl.dzba.utils.JAXBUtils;
import com.tl.bjts.swgl.dzba.utils.SysConst;
import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import com.tl.bjts.swgl.dzba.utils.TlUtils;
import com.tl.bjts.swgl.general.service.TPCommonService;
import com.tl.common.ext.utils.AnnoUtil;
import com.tl.common.ext.utils.GsonUtils;
import com.tl.common.ext.utils.TlDateUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Map;
import java.util.Objects;

/**
 * @author : likun
 * @description : 无票免税备案服务实现类
 * @date : 2024/6/16 15:22
 */
@Service
public class MsbaServiceImpl implements IMsbaService {
    private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());
    //免税备案 企业类型、申报方式、备案撤回标志
    public static String[] msbaQylx = new String[]{"01","02","03","04","1","2","3","9"};
    public static String[] msbaSbfs = new String[]{"01","02"};
    public static String[] msbaWithdrawFlag = new String[]{"1"};
    @Autowired
    private DsfDeclareCompanyinfoProfileMapper msbaProfileMapper;
    @Autowired
    private CommonService commonService;
    @Autowired
    private JsxtAccessMapper jsxtAccessMapper;
    @Autowired
    private MsbaAccessMapper msbaAccessMapper;
    @Autowired
    private TPCommonService tpCommonService;
    @Override
    public MsbaResultVO getMsbaResult(String nsrsbh, String content, String transno) {
        MsbaResultDTO resultDTO = GsonUtils.getDefaultGson().fromJson(content,new TypeToken<MsbaResultDTO>(){}.getType());
        if (resultDTO == null){
            throw new BusinessException("请求内容不能为空");
        }
        /**
         * 校验
         */
        AnnoUtil.checkParam(resultDTO);
        /**
         * 获取备案结果信息
         */
        MsbaServiceImpl proxy = (MsbaServiceImpl) AopContext.currentProxy();
        MsbaResultVO resultVo = proxy.getMsbaResult(resultDTO.getSocialCreditCode());
        if (resultVo != null) {
            LOGGER.info("{}-{}-获取无免税备案结果:{}",transno,nsrsbh,GsonUtils.getDefaultGson().toJson(resultVo));
        } else {
            LOGGER.info("{}-{}-未获取到免税备案信息",transno,nsrsbh);
        }
        return resultVo;
    }

    /**
     * 免税备案-从数据库获取备案结果信息
     * @param nsrsbh 税号
     * @return 审核的相关信息
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHZS)
    public MsbaResultVO getMsbaResult(String nsrsbh){
        // 根据社会信用代码查询
        DsfDeclareCompanyinfoProfile paramProfile = new DsfDeclareCompanyinfoProfile();
        paramProfile.setSocialCreditCode(nsrsbh);
        DsfDeclareCompanyinfoProfile result = msbaProfileMapper.selectOne(paramProfile);
        if (result == null){
            return null;
        }
        MsbaResultVO resultVO = new MsbaResultVO();
        BeanUtils.copyProperties(result,resultVO);

        // 处理审核时间
        Date updateTime = result.getUpdateTime();
        if (updateTime != null){
            resultVO.setApproveTime(TlDateUtils.format(updateTime, "yyyy-MM-dd HH:mm:ss"));
        }
        // 处理备案撤回标志
        String withdrawFlag = result.getWithdrawFlag();
        if (StringUtils.isBlank(withdrawFlag)) {
            resultVO.setWithdrawFlag("");
        }
        return resultVO;
    }

    /**
     * 免税备案-推送备案数据
     * @param nsrsbh 税号
     * @param content 报文内容
     * @param transno 流水号
     */
    public void pushMsbaData(String nsrsbh,String content,String transno) {
        // 特色管理参数为MsbaContentDTO， 易税云平台为MsbaPushDTO
        MsbaContentDTO contentDto = GsonUtils.getDefaultGson().fromJson(content,new TypeToken<MsbaContentDTO>(){}.getType());
        MsbaPushDTO pushDTO = null;
        if (contentDto == null || StringUtils.isBlank(contentDto.getMessage())) {
            pushDTO = GsonUtils.getDefaultGson().fromJson(content,new TypeToken<MsbaPushDTO>(){}.getType());
            if (pushDTO == null || StringUtils.isBlank(pushDTO.getSocialCreditCode())) {
                LOGGER.error("[nsrsbh:{}, transno:{}]推送免税备案，参数为空", nsrsbh, transno);
                throw new BusinessException(ResultCode.REQ_DATA_ERROR);
            }
        }
        // 来自电子税务局特色管理，xml文件通过base64编码
        if (!Objects.equals(SysConst.FLAG_ZTYSY, contentDto.getFlag()) && StringUtils.isNotBlank(contentDto.getMessage())) {
            try {
                // base64解码
                String message = TlUtils.base64Decode2String(contentDto.getMessage());
                 pushDTO = (MsbaPushDTO) JAXBUtils.stringXmlToModelIgnoreNS(new MsbaPushDTO(), message);
            } catch (Exception e) {
                throw new BusinessException("请上传xml文件");
            }
        }

        if (pushDTO == null){
            throw new BusinessException("请求内容不能为空");
        }
        /**
         * 校验
         */
        AnnoUtil.checkParam(pushDTO);
        /**
         * 当申报状态为代理申报时，相关代理的信息不能为空
         */
        if ("01".equals(pushDTO.getDeclareType())){ // 代理申报
            if (StringUtils.isBlank(pushDTO.getAgentCreditCode())){
                throw new BusinessException("【代理企业统一社会信用代码】不能为空");
            }
            if (StringUtils.isBlank(pushDTO.getAgentName())){
                throw new BusinessException("【代理企业纳税人名称】不能为空");
            }
            if (StringUtils.isBlank(pushDTO.getAgentCustomsCode())){
                throw new BusinessException("【代理企业海关企业代码】不能为空");
            }
            if (StringUtils.isBlank(pushDTO.getAgentOperator())){
                throw new BusinessException("【代理经办人员-姓名】不能为空");
            }
            if (StringUtils.isBlank(pushDTO.getAgentOperatorId())){
                throw new BusinessException("【代理经办人员-身份证号】不能为空");
            }
            if (StringUtils.isBlank(pushDTO.getAgentOperatorPhone())){
                throw new BusinessException("【代理经办人员-电话】不能为空");
            }
        }

        /**
         * 校验企业类型的合法性
         */
        String companyType = pushDTO.getCompanyType();
        if(!TlUtils.judgeArrContainElement(msbaQylx,companyType)){
            throw new BusinessException(pushDTO.getSocialCreditCode() + "对应的【企业类型】不合规");
        }

        /**
         * 校验免税申报方式的合法性
         */
        String declareType = pushDTO.getDeclareType();
        if(!TlUtils.judgeArrContainElement(msbaSbfs,declareType)){
            throw new BusinessException(pushDTO.getSocialCreditCode() + "对应的【免税申报方式】不合规");
        }
        /**
         *  校验备案撤回标志
         */
        String withdrawFlag = pushDTO.getWithdrawFlag();
        if (StringUtils.isNotBlank(withdrawFlag)) {
            if(!TlUtils.judgeArrContainElement(msbaWithdrawFlag,withdrawFlag)){
                throw new BusinessException(pushDTO.getSocialCreditCode() + "对应的【备案撤销标志】不合规");
            }
        }

        /**
         * 如果企业海关代码为空，则从便捷退税获取
         */
        String qyhgdm = pushDTO.getCustomsCompanyCode();
        if (StringUtils.isBlank(qyhgdm)){
            // 根据税号获取纳税人信息
            Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
            if (nsrxx == null){
                throw new BusinessException(pushDTO.getSocialCreditCode() + "对应的纳税人信息在电子税务局不存在");
            }
            pushDTO.setCustomsCompanyCode(nsrxx.getQyhgdm());
        }

        /**
         * 获取税务机关信息
         */
        Map swjgMap = getSwjgInfo(pushDTO.getSocialCreditCode());

        /**
         * 写入数据库
         */
        MsbaServiceImpl proxy = (MsbaServiceImpl) AopContext.currentProxy();
        proxy.msbaDataPush(pushDTO,swjgMap);
        LOGGER.info("{}-{}-无免税备案推送成功",transno,nsrsbh);
    }

    /**
     * 免税备案-写入oracle数据库
     * @param pushDTO 推送对象
     * @param swjgMap 税务机关信息
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHZS)
    public void msbaDataPush(MsbaPushDTO pushDTO, Map swjgMap) {
        // 根据社会信用代码查询
        DsfDeclareCompanyinfoProfile paramProfile = new DsfDeclareCompanyinfoProfile();
        paramProfile.setSocialCreditCode(pushDTO.getSocialCreditCode());
        DsfDeclareCompanyinfoProfile result = msbaProfileMapper.selectOne(paramProfile);

        BeanUtils.copyProperties(pushDTO,paramProfile);

        Date currentDate = new Date();
        paramProfile.setUpdateTime(currentDate);
        /**
         *  处理税务机关信息
         */
        if (swjgMap != null){
            paramProfile.setTaxOrgCode((String)swjgMap.get("SWJGDM"));
            paramProfile.setTaxOrgName((String)swjgMap.get("SWJGJC"));
        }
        /**
         * 处理申报时间
         */
        if (StringUtils.isNotBlank(pushDTO.getDeclTime())){
            paramProfile.setDeclTime(TlDateUtils.parseString2Date(pushDTO.getDeclTime(),"yyyy-MM-dd HH:mm:ss"));
        }
        if (result == null) {
            paramProfile.setId(tpCommonService.nextVal(SysConst.TABLE_MSBA));
            paramProfile.setCreateTime(currentDate);
            paramProfile.setApproveState(SysConst.MSBA_APPROVATE_STATE_DOING);
            msbaProfileMapper.insertSelective(paramProfile);
        } else {
            // 如果处于"审核中"，则提示已经存在备案信息，不能重复推送
            // 如果"审核通过"，请求前后都是备案时提示"审核通过，不能推送信息"；否则执行更新
            // 如果"审核不通过"，更新
            String state = result.getApproveState();
            String creatTime = TlDateUtils.format(result.getCreateTime(),"yyyy-MM-dd HH:mm:ss");

            /**
             *  备案撤回标志
             *  1：备案撤回
             *  空值：备案
             */
            String withdrawFlag = pushDTO.getWithdrawFlag();
            // 为兼容接口中备案撤销标志传值为null的情形，这里做转换处理
            if (withdrawFlag == null) {
                withdrawFlag = "";
            }
            // 更新标志
            boolean updateFlag = false;
            if (SysConst.MSBA_APPROVATE_STATE_DOING.equals(state)){
                throw new BusinessException(pushDTO.getSocialCreditCode() + "在" + creatTime + "推送过备案信息,目前状态为" + transferMsbaState(result.getApproveState()) +"，不能再次推送。");
            } else if (SysConst.MSBA_APPROVATE_STATE_SUCCESS.equals(state)) { // 审核通过
                // 审核通过-如果请求前后都是备案，则给予提示
                if (StringUtils.isBlank(withdrawFlag) && StringUtils.isBlank(result.getWithdrawFlag())) {
                    throw new BusinessException(pushDTO.getSocialCreditCode() + "在" + creatTime + "推送过备案信息,目前状态为" + transferMsbaState(result.getApproveState()) +"，不能再次推送。");
                }
                updateFlag = true;
            } else if (SysConst.MSBA_APPROVATE_STATE_FAILURE.equals(state)) { // 审核不通过
                // 审核不通过时，更新状态为审核中
                updateFlag = true;
            }

            if (updateFlag) {
                paramProfile.setId(result.getId());
                paramProfile.setApproveState(SysConst.MSBA_APPROVATE_STATE_DOING);
                msbaProfileMapper.updateByPrimaryKeySelective(paramProfile);
                // 如果审批信息、经办人置为null，使用上述的updateByPrimaryKeySelective，那么更新会不成功，所以执行下面的更新
                // 更新审核相关信息为空{审批信息、经办人}
                msbaAccessMapper.updateMsbaApproveInfo(result.getId());
            }
        }
    }

    /**
     * 获取税务机关信息
     * @param nsrsbh 税号
     * @return 税务机关信息
     */
    public Map getSwjgInfo(String nsrsbh) {
        try {
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
            Map resultMap = jsxtAccessMapper.getSwjginfo(nsrsbh);
            if (resultMap == null){
                throw new BusinessException(nsrsbh + "无法从金三获取到税务机关信息");
            }
            LOGGER.info("免税备案-{}从金三获取税务机关结果：{}",nsrsbh,resultMap);
            return resultMap;
        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            LOGGER.error("免税备案-{}从金三获取税务机关信息失败 {}",nsrsbh,e);
            throw new BusinessException( nsrsbh + "从金三获取税务机关信息失败");
        } finally {
            MultipleDataSourceHolder.clearDBType();
        }
    }

    /**
     *  免税备案-审核状态转换
     * @param state
     * @return
     */
    public static String transferMsbaState(String state) {
        if (StringUtils.isBlank(state)){
            return "";
        }
        if (SysConst.MSBA_APPROVATE_STATE_DOING.equals(state)){
            return "审核中";
        } else if (SysConst.MSBA_APPROVATE_STATE_SUCCESS.equals(state)){
            return "审核通过";
        } else if (SysConst.MSBA_APPROVATE_STATE_FAILURE.equals(state)){
            return "审核不通过";
        }
        return "";
    }
}
