package com.tl.bjts.swgl.dzba.service.impl;

import com.google.gson.reflect.TypeToken;
import com.tl.bjts.swgl.dzba.dao.ShxtMapper;
import com.tl.bjts.swgl.dzba.dao.profile.ExamineBusinessProfileMapper;
import com.tl.bjts.swgl.dzba.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.dzba.datasource.TargetDataSource;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.ResultCode;
import com.tl.bjts.swgl.dzba.model.SysUser;
import com.tl.bjts.swgl.dzba.model.domain.ExamineBusinessProfile;
import com.tl.bjts.swgl.dzba.model.domain.Nsrxx;
import com.tl.bjts.swgl.dzba.model.dto.IdDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.InspectBusinessAvailableDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.InspectTreeDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.daily.DailyReleaseBatchDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.edit.InspectTaskAddDTO;
import com.tl.bjts.swgl.dzba.model.dto.shzs.ShzsBaseDTO;
import com.tl.bjts.swgl.dzba.model.dto.shzs.ShzsGlxtLoginInfoDTO;
import com.tl.bjts.swgl.dzba.model.dto.shzs.ShzsInspectBusinessAvailableDTO;
import com.tl.bjts.swgl.dzba.model.dto.shzs.ShzsInspectStateCheckDTO;
import com.tl.bjts.swgl.dzba.model.vo.common.IdVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.InspectBusinessAvailableVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.InspectTreeVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.edit.InspectTaskOpenVO;
import com.tl.bjts.swgl.dzba.model.vo.shzs.ShzsInspectStateCheckVO;
import com.tl.bjts.swgl.dzba.service.IInspectDailyService;
import com.tl.bjts.swgl.dzba.service.IInspectService;
import com.tl.bjts.swgl.dzba.service.IShzsService;
import com.tl.bjts.swgl.dzba.utils.TlConsUtilV2;
import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.GsonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @描述: 与审核助手交互服务实现类
 * @作者: likun
 * @时间: 2022/4/22 15:25
 */
@Service
public class ShzsServiceImpl implements IShzsService{
    private  final Logger logger = LoggerFactory.getLogger(ShzsServiceImpl.class);
    @Autowired
    ExamineBusinessProfileMapper examineBusinessProfileMapper;
    @Autowired
    IInspectDailyService dailyService;
    @Autowired
    CommonService commonService;
    @Autowired
    IInspectService inspectService;
    @Autowired
    ShxtMapper shxtMapper;

    @Override
    public Object dataInterchange(ShzsBaseDTO dto) {
        // 功能号
        String funcNo = dto.getFuncNo();
        //纳税人识别号
        String nsrsbh = dto.getNsrsbh();
        //请求报文
        String content = dto.getContent();
        //流水号
        String transno = dto.getTransno();
        // 操作人员
        String czry = dto.getCzry();
        Object returnObj = new Object();
        logger.info("审核助手请求-transno={}-funcNo={}-request={}-czry={}-nsrsbh={}",transno,funcNo,content,czry,nsrsbh);
        switch (funcNo){

            case TlConsUtilV2.SZHZ_FUNCNO_STATE_CHECK: //校验出口业务审单核查状态
                returnObj = inspectStateCheck(content);
                break;
            case TlConsUtilV2.SZHZ_FUNCNO_INSPECT_VIEW: //查看日常审单核查业务
                returnObj = inspectBusinessView(content);
                break;
            case TlConsUtilV2.SZHZ_FUNCNO_BUSINESS_LIST: //获取出口业务数据
                returnObj = listInspectBusinessAvailable(content);
                break;
            case TlConsUtilV2.SZHZ_FUNCNO_INSPECT_RANGE: //获取单证核查类型树(单证类型核查范围)
                returnObj = inspectTree(content);
                break;
            case TlConsUtilV2.SZHZ_FUNCNO_INSPECT_GENERATE: //生成日常审单核查任务
                returnObj = addDailyBusiness(content);
                break;
            case TlConsUtilV2.SZHZ_FUNCNO_INSPECT_RELEASE: //下达日常审单核查任务
                returnObj = releaseBatchDailyBusiness(content);
                break;
            case TlConsUtilV2.SZHZ_FUNCNO_GLXT_LOGIN_CHECK: //校验出口业务审单核查状态
                returnObj = loginCheck(content);
                break;
            default:
                throw new BusinessException(TlConstUtil.INVALID_BIZID);
        }
        logger.info("审核助手响应-transno={}-funcNo={}-response={}",transno,funcNo, GsonUtils.getDefaultGson().toJson(returnObj));
        return returnObj;
    }

    /**
     *  校验出口业务审单核查状态
     * @param content 请求报文数据
     * @return
     */
    public List<ShzsInspectStateCheckVO> inspectStateCheck(String content){
        List<ShzsInspectStateCheckVO> retList = new ArrayList<>();
        ShzsInspectStateCheckDTO checkDTO = GsonUtils.getDefaultGson().fromJson(content,new TypeToken<ShzsInspectStateCheckDTO>(){}.getType());
        List<String> entryIds = checkDTO.getEntryIds();
        ExamineBusinessProfile profile = new ExamineBusinessProfile();
        profile.setNsrsbh(checkDTO.getNsrsbh());
        profile.setSbywzl(checkDTO.getSbywzl());
        profile.setSbnypc(checkDTO.getSbnypc());
        profile.setVoidFlag(TlConsUtilV2.VOID_FLAG_WZF); // 未作废
        /**
         *  根据nsrsbh+sbywzl+sbnypc+entryId+voidFlag查询记录
         */
        for (String entryId : entryIds){
            profile.setEntryId(entryId);
            ExamineBusinessProfile retProfile = examineBusinessProfileMapper.selectOne(profile);
            ShzsInspectStateCheckVO checkVO = new ShzsInspectStateCheckVO();
            checkVO.setEntryId(entryId);
            if (retProfile != null){
                checkVO.setId(retProfile.getId().longValue());
                checkVO.setStatus(retProfile.getStatus());
                checkVO.setStatusName(CommonService.inspectStateCode2Name(retProfile.getStatus()));
                // 如果状态为1，并且退回次数大于0，状态中文为“已退回”
                if (TlConstUtil.INSPECT_STATUS_RELEASE_YES.equals(retProfile.getStatus()) && retProfile.getBackCount() > 0){
                    checkVO.setStatusName(TlConstUtil.INSPECT_STATUS_NAME_BACK);
                }
            }
            retList.add(checkVO);
        }
        return retList;
    }

    /**
     *  查看日常审单核查业务
     * @param content 请求报文数据
     * @return
     */
    public InspectTaskOpenVO inspectBusinessView(String content){
        IdDTO dto =  GsonUtils.getDefaultGson().fromJson(content,new TypeToken<IdDTO>(){}.getType());
        InspectTaskOpenVO data = dailyService.viewDailyBusiness(dto);
        return data;
    }

    /**
     *  获取出口业务数据
     * @param content 请求报文数据
     * @return
     */
    public List<InspectBusinessAvailableVO> listInspectBusinessAvailable(String content){
        ShzsInspectBusinessAvailableDTO shzsDTO =  GsonUtils.getDefaultGson().fromJson(content,new TypeToken<ShzsInspectBusinessAvailableDTO>(){}.getType());
        List<InspectBusinessAvailableVO> retList = new ArrayList<>();

        InspectBusinessAvailableDTO dto =  new InspectBusinessAvailableDTO();
        dto.setNsrsbh(shzsDTO.getNsrsbh());
        dto.setSbnypc(shzsDTO.getSbnypc());
        // 页码和每页记录数固定为默认值
        dto.setPageNo(0);
        dto.setPageSize(5000);
        //根据企业标识查询用户信息
        Nsrxx nsrxx = commonService.getNsrxxByQybs(shzsDTO.getNsrsbh());
        ShzsServiceImpl proxy=(ShzsServiceImpl) AopContext.currentProxy();

        /**
         *  循环处理18位报关单，获取对应的业务数据
         */
        List<String> entryIds = shzsDTO.getEntryIds();
        for (String entryId : entryIds){
            dto.setEntryId(entryId);
            /**
             *  调用获取可用的出口业务列表
             */
            List<InspectBusinessAvailableVO> itemList = dailyService.listBusinessAvaiable(dto);
            if (!CollectionUtils.isEmpty(itemList)){
                retList.addAll(itemList);
            } else {
                /**
                 *  查询为空的时候前端传递到服务端的可能是代理证明号转换后的报关单号，此时需要转换为代理证明号，
                 *  重试查询
                 */
                List<String> dlzmhList = proxy.listDlzmhByCkbgdhFromJsxt(nsrxx.getDjxh(),entryId);
                if (CollectionUtils.isEmpty(dlzmhList)){
                    continue;
                }

                for (String dlzmh : dlzmhList){
                    dto.setEntryId(dlzmh);
                    List<InspectBusinessAvailableVO> itemList4Dlzm = dailyService.listBusinessAvaiable(dto);
                    if (!CollectionUtils.isEmpty(itemList4Dlzm)){
                        // 过滤传递指定报关单的数据
                        InspectBusinessAvailableVO result = itemList4Dlzm.stream().filter((item) -> item.getEntryId().equals(entryId)).findFirst().orElse(null);
                        if (result != null){
                            retList.add(result);
                        }
                    }
                }
            }
            // 数据进行除虫，防止出现多笔重复的报关单
            if (!CollectionUtils.isEmpty(retList)){
                retList  = retList.stream().distinct().collect(Collectors.toList());
            }
        }
        return retList;
    }

    /**
     *   从金三系统中,根据18位报关单号查询代理证明号
     * @param djxh 登记序号
     * @param bgdh 18位报关单号
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    List<String> listDlzmhByCkbgdhFromJsxt(String djxh, String bgdh){
        return shxtMapper.listDlzmhByCkbgdhFromJsxt(djxh,bgdh);
    }

    /**
     *  获取出口业务数据
     * @param content 请求报文数据
     * @return
     */
    public List<InspectTreeVO> inspectTree(String content){
        InspectTreeDTO treeDTO =  GsonUtils.getDefaultGson().fromJson(content,new TypeToken<InspectTreeDTO>(){}.getType());

        /**
         *  调用获取单证类型树
         */
        List<InspectTreeVO> retList = inspectService.inspectTree(treeDTO);
        return retList;
    }

    /**
     *  生成日常审单任务
     * @param content 请求报文数据
     * @return
     */
    public List<IdVO> addDailyBusiness(String content){
        InspectTaskAddDTO addDTO =  GsonUtils.getDefaultGson().fromJson(content,new TypeToken<InspectTaskAddDTO>(){}.getType());
        /**
         *  调用生成日常审单核查任务
         */
        //19号任务改动，创建任务时就赋值下达人为当前操作人员
        //此入口暂不入参(from lk)。ps:如后面要进行入参czrymc，要从上层方法找答案
        String czryMc = null;
        List<IdVO> retList = dailyService.addDailyBusiness(addDTO, czryMc);
        return retList;
    }

    /**
     * 下达日常审单核查任务
     * @param content
     */
    public String releaseBatchDailyBusiness(String content){
        DailyReleaseBatchDTO dto =  GsonUtils.getDefaultGson().fromJson(content,new TypeToken<DailyReleaseBatchDTO>(){}.getType());
        dailyService.releaseBatchDailyBusiness(dto);
        return TlConstUtil.NOTE_SUCCESS;
    }

    /**
     *  校验登录状态
     * @param content 请求报文数据
     * @return
     */
    public String loginCheck(String content){
        ShzsGlxtLoginInfoDTO dto =  GsonUtils.getDefaultGson().fromJson(content,new TypeToken<ShzsGlxtLoginInfoDTO>(){}.getType());
        String loginName = dto.getLoginName();
        SysUser user = commonService.getCurrentUser();
        if (!user.getCzryDm().toUpperCase().equals(loginName.toUpperCase())){
            throw new BusinessException(ResultCode.NO_LOGIN);
        }
        return TlConstUtil.NOTE_SUCCESS;
    }

}
