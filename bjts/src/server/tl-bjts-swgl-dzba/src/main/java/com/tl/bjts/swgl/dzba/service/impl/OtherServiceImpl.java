package com.tl.bjts.swgl.dzba.service.impl;

import com.google.gson.reflect.TypeToken;
import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.dao.CommonMapper;
import com.tl.bjts.swgl.dzba.dao.OtherMapper;
import com.tl.bjts.swgl.dzba.dao.profile.SbSbxxHzProfileMapper;
import com.tl.bjts.swgl.dzba.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.dzba.datasource.TargetDataSource;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.Enum.AdjustSbxxFileEnum;
import com.tl.bjts.swgl.dzba.model.Enum.DocBusitypeEnum;
import com.tl.bjts.swgl.dzba.model.domain.SbSbxxHzProfile;
import com.tl.bjts.swgl.dzba.model.dto.BjtsBaseDTO;
import com.tl.bjts.swgl.dzba.model.dto.GsHbzlHlvDTO;
import com.tl.bjts.swgl.dzba.model.dto.SbxxFileinfoDTO;
import com.tl.bjts.swgl.dzba.model.vo.qt.GsHbzlHlvVO;
import com.tl.bjts.swgl.dzba.model.vo.qt.SyncFileVO;
import com.tl.bjts.swgl.dzba.service.IOtherService;
import com.tl.bjts.swgl.dzba.utils.DateUtilSelf;
import com.tl.bjts.swgl.dzba.utils.SysConst;
import com.tl.common.ext.exception.TlBusinessException;
import com.tl.common.ext.utils.*;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * @author : likun
 * @description : 其他服务实现类
 * @date : 2024/8/2 15:08
 */
@Service
public class OtherServiceImpl implements IOtherService {
    private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private OtherMapper otherMapper;
    @Autowired
    private SbSbxxHzProfileMapper sbSbxxHzProfileMapper;
    @Autowired
    AppProperties appProperties;
    @Autowired
    private CommonMapper commonMapper;

    @Autowired
    private CommonUtils commonUtils;

    @Qualifier(value = "nonLoadRestTemplate")
    @Autowired
    private RestTemplate restTemplate4Ip;

    @Override
    public List<GsHbzlHlvVO> getGsHbzlHlv(String nsrsbh, String content, String transno) {
        /**
         * 使用特定的税号进行操作
         */
        if (!CommonService.checkNsrsbhSpecial(nsrsbh)) {
            throw new BusinessException(SysConst.NOT_SPECIAL_NSRSBH);
        }
        GsHbzlHlvDTO hlvDTO = GsonUtils.getDefaultGson().fromJson(content,new TypeToken<GsHbzlHlvDTO>(){}.getType());
        if (hlvDTO == null){
            LOGGER.info("流水号={}-获取税务端汇率，请求参数为空");
            throw new TlBusinessException("请求内容不能为空");
        }
        /**
         * 校验
         */
        AnnoUtil.checkParam(hlvDTO);
        List<GsHbzlHlvVO> hlvVOS = new ArrayList<>();
        try {
            String hlYm = hlvDTO.getHlYm();
            hlvVOS = otherMapper.listGsHbzlHlv(hlYm);
            String retStr = null;
            if (!CollectionUtils.isEmpty(hlvVOS)) {
                retStr =  GsonUtils.getDefaultGson().toJson(hlvVOS,new TypeToken<List<GsHbzlHlvVO>>(){}.getType());
            }
            LOGGER.info("流水号={}-获取税务端汇率，税号:{}-请求参数:{}-返回数据:{}",transno,nsrsbh,content,retStr);
        } catch (Exception e) {
            LOGGER.error("流水号={}-获取税务端汇率出错-出错信息:{}",transno,e);
        }
        return hlvVOS;
    }

    @Override
    public void adjustSbxxHzAndDocFileinfo(String nsrsbh, String content, String transno) {
        if (StringUtils.isBlank(content)) {
            LOGGER.error("[transno:{},nsrsbh:{}]调整申报信息汇总和文件信息表,缺少请求内容", transno, nsrsbh);
            throw new BusinessException("请求体中缺少内容信息");
        }
        SbxxFileinfoDTO dto = GsonUtils.getDefaultGson().fromJson(content,new TypeToken<SbxxFileinfoDTO>(){}.getType());
        if (dto == null) {
            LOGGER.error("[transno:{},nsrsbh:{}调整申报信息汇总和文件信息表,请求内容不能为空", transno, nsrsbh);
            throw new TlBusinessException("请求内容不能为空");
        }
        LOGGER.info("流水号:{},nsrsbh:{}-调整申报信息汇总和文件信息表-请求参数:{}", transno, nsrsbh, content);
        String dbUserBjts = appProperties.getDbUserBjts();
        BigDecimal nsrdzdahBig = commonMapper.getNsrdzdahByNsrsbh(nsrsbh, dbUserBjts);
        if (nsrdzdahBig == null) {
            LOGGER.error("transno->{},nsrsbh->{},从gs_dj_cktmsdab中获取信息为空：", transno, nsrsbh);
            throw new BusinessException(String.format("在税务局端不存在%s用户对应的纳税人电子档案号", nsrsbh));
        }
        OtherServiceImpl proxy = (OtherServiceImpl) AopContext.currentProxy();
        Long nsrdzdah = nsrdzdahBig.longValue();
        SbSbxxHzProfile sbxxHz = proxy.getSbSbxxHzProfile(nsrdzdah, dto.getSbywDm(), dto.getSssq(), Integer.valueOf(dto.getSbpc()));
        if (sbxxHz == null) {
            LOGGER.error("流水号:{},nsrsbh:{}-调整申报信息汇总和文件信息表-未查询到申报汇总表信息", transno, dto.getNsrsbh());
            return;
        }
        if (StringUtils.isNotBlank(dto.getLcslid())) {
            sbxxHz.setLcslid(dto.getLcslid());
        }
        /**
         *  调整类型
         *  1、正式申报时，如果存在附件信息，则通过特色应用通道与局端交互，修改局端申报汇总表的申报状态为申报成功，doc_fileinfo表中的busitype从sbxx_temp修改为sbxx
         *  2、切换更新所属期批次时，如果存在附件信息，则通过特色应用通道与局端交互，修改局端申报汇总表的所属期批次，同时doc_fileinfo表中的busitype修改为sbxx_temp
         *  3、申报汇总表退回时，如果存在附件信息，则通过特色应用通道与局端交互，修改局端申报汇总表的申报状态为退回，同时doc_fileinfo表中的busitype从sbxx修改为sbxx_temp
         */
        String adjustType = dto.getAdjustType();
        if (Objects.equals(AdjustSbxxFileEnum.正式申报.getCode(), adjustType)) {
            proxy.adjustSbxxHzAndDocFileinfoForZssb(nsrdzdah, sbxxHz, dto);
        } else if (Objects.equals(AdjustSbxxFileEnum.切换批次.getCode(), adjustType)) {
            /**
             *  判断是否存在目标所属期批次，不存在时直接调整该批次为目标批次，否则把文件信息调整到目标所属期批次下
             */
            SbSbxxHzProfile sbxxHzAdjust = proxy.getSbSbxxHzProfile(nsrdzdah, dto.getSbywDm(), dto.getAdjustSssq(), Integer.valueOf(dto.getAdjustSbpc()));
            if (sbxxHzAdjust == null) {
                proxy.adjustSbxxHzAndDocFileinfoForQhpc1(nsrdzdah, sbxxHz, dto);
            } else {
                proxy.adjustSbxxHzAndDocFileinfoForQhpc2(nsrdzdah, sbxxHzAdjust, dto, sbxxHz.getId());
            }
        } else if (Objects.equals(AdjustSbxxFileEnum.申报退回.getCode(), adjustType)) {
            proxy.adjustSbxxHzAndDocFileinfoForSbth(nsrdzdah, sbxxHz);
        }
        LOGGER.info("流水号:{},nsrsbh:{}-调整申报信息汇总和文件信息表结束", transno, nsrsbh);
    }

    @Override
    public SyncFileVO syncFile(BjtsBaseDTO dto) {
        try {
            SyncFileVO vo = commonUtils.rpc(dto,appProperties.getManagerUrl() + SysConst.MANAGER_INTERCHANGE_URL,SyncFileVO.class,restTemplate4Ip);
            return vo;
        } catch (TlBusinessException e) {
            LOGGER.error("流水号:{},nsrsbh:{}-同步文件出错-错误信息:{}", dto.getTransno(), dto.getNsrsbh(), e.getMsg() + "-" + e.getSubMsg());
            throw e;
        } catch (BusinessException e) {
            LOGGER.error("流水号:{},nsrsbh:{}-同步文件出错-错误信息:{}", dto.getTransno(), dto.getNsrsbh(), e.getMsg());
            throw e;
        } catch (Exception e) {
            LOGGER.error("流水号:{},nsrsbh:{}-同步文件出错-错误信息:{}", dto.getTransno(), dto.getNsrsbh(), e);
            throw new BusinessException("同步文件错误");
        }
    }


    /**
     *  正式申报时，如果存在附件信息，则通过特色应用通道与局端交互，修改局端申报汇总表的申报状态为申报成功，doc_fileinfo表中的busitype从sbxx_temp修改为sbxx
     * @param nsrdzdah 纳税人电子档案号
     * @param sbxxHz 申报信息汇总数据
     * @param dto 请求体
     */
    @Transactional(rollbackFor = Exception.class)
    public void adjustSbxxHzAndDocFileinfoForZssb(Long nsrdzdah, SbSbxxHzProfile sbxxHz, SbxxFileinfoDTO dto) {
        sbxxHz.setSbztDm(SysConst.SBZTDM_DEFAULT);
        sbxxHz.setSbrq(TlDateUtils.parseString2Date(dto.getSbrq(), DateUtilSelf.standard));
        sbxxHz.setXgrq(new Date());
        otherMapper.updateSbSbxxHz(sbxxHz);
        updateDocfileinfoBusitype(nsrdzdah, DocBusitypeEnum.SBXX_TEMP.getCode(), DocBusitypeEnum.SBXX.getCode(), sbxxHz.getId());
    }

    /**
     * 切换更新所属期批次时，如果存在附件信息，则通过特色应用通道与局端交互，修改局端申报汇总表的所属期批次，同时doc_fileinfo表中的busitype修改为sbxx_temp
     * 切换的所属期批次不存在时直接调整该批次为目标批次，否则把文件信息调整到目标所属期批次下
     * @param nsrdzdah 纳税人电子档案号
     * @param sbxxHz 申报信息汇总数据
     * @param dto 请求体
     */
    @Transactional(rollbackFor = Exception.class)
    public void adjustSbxxHzAndDocFileinfoForQhpc1(Long nsrdzdah, SbSbxxHzProfile sbxxHz, SbxxFileinfoDTO dto) {
        sbxxHz.setSbztDm(dto.getSbztDm());
        sbxxHz.setSssq(dto.getAdjustSssq());
        sbxxHz.setSbpc(Integer.valueOf(dto.getAdjustSbpc()));
        sbxxHz.setSbrq(TlDateUtils.parseString2Date(dto.getSbrq(), DateUtilSelf.standard));
        sbxxHz.setXgrq(new Date());
        otherMapper.updateSbSbxxHz(sbxxHz);
        updateDocfileinfoBusitype(nsrdzdah, DocBusitypeEnum.SBXX.getCode(), DocBusitypeEnum.SBXX_TEMP.getCode(), sbxxHz.getId());
    }

    /**
     * 切换更新所属期批次时，如果存在附件信息，则通过特色应用通道与局端交互，修改局端申报汇总表的所属期批次，同时doc_fileinfo表中的busitype修改为sbxx_temp
     * 切换的所属期批次不存在时直接调整该批次为目标批次，否则把文件信息调整到目标所属期批次下
     * @param nsrdzdah 纳税人电子档案号
     * @param sbxxHzAdjust 申报信息汇总数据
     * @param dto 请求体
     * @param busiKeyOld 旧的业务主键
     */
    @Transactional(rollbackFor = Exception.class)
    public void adjustSbxxHzAndDocFileinfoForQhpc2(Long nsrdzdah, SbSbxxHzProfile sbxxHzAdjust, SbxxFileinfoDTO dto, Long busiKeyOld) {
        sbxxHzAdjust.setSbztDm(dto.getSbztDm());
        sbxxHzAdjust.setSbrq(TlDateUtils.parseString2Date(dto.getSbrq(), DateUtilSelf.standard));
        sbxxHzAdjust.setXgrq(new Date());
        sbxxHzAdjust.setLcslid(dto.getLcslid());
        otherMapper.updateSbSbxxHz(sbxxHzAdjust);
        // 已经存在所属期批次（目标批次）的情况下，修改doc_fileinfo表中的busikey为目标批次
        otherMapper.updateDocfileinfoBusiKey(nsrdzdah, DocBusitypeEnum.SBXX_TEMP.getCode(), sbxxHzAdjust.getId(), busiKeyOld);
    }

    /**
     * 申报汇总表退回时，如果存在附件信息，则通过特色应用通道与局端交互，修改局端申报汇总表的申报状态为退回，同时doc_fileinfo表中的busitype从sbxx修改为sbxx_temp
     * @param nsrdzdah 纳税人电子档案号
     * @param sbxxHz 申报信息汇总数据
     */
    @Transactional(rollbackFor = Exception.class)
    public void adjustSbxxHzAndDocFileinfoForSbth(Long nsrdzdah, SbSbxxHzProfile sbxxHz) {
        sbxxHz.setSbztDm(SysConst.SBZTDM_TH);
        sbxxHz.setSbrq(null);
        sbxxHz.setXgrq(new Date());
        otherMapper.updateSbSbxxHz(sbxxHz);
        updateDocfileinfoBusitype(nsrdzdah, DocBusitypeEnum.SBXX.getCode(), DocBusitypeEnum.SBXX_TEMP.getCode(), sbxxHz.getId());
    }

    /**
     *  根据nsrdzdah、sbywbDm、sssq、sbpc查询申报汇总表
     * @param nsrdzdah 纳税人电子档案号
     * @param sbywbDm 申报业务表代码
     * @param sssq 所属时期
     * @param sbpc 申报批次
     * @return 申报汇总表信息
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHZS)
    public SbSbxxHzProfile getSbSbxxHzProfile(Long nsrdzdah, String sbywbDm, String sssq, Integer sbpc) {
        SbSbxxHzProfile query = new SbSbxxHzProfile();
        query.setNsrdzdah(new BigDecimal(nsrdzdah));
        query.setSbywbDm(sbywbDm);
        query.setSssq(sssq);
        query.setSbpc(sbpc);
        query.setQybj(SysConst.YES);
        List<SbSbxxHzProfile> sbxxHzList = sbSbxxHzProfileMapper.select(query);
        if (CollectionUtils.isEmpty(sbxxHzList)) {
            return null;
        } else {
            return sbxxHzList.get(0);
        }
    }

    /**
     *  更新文件信息业务类型
     * @param nsrdzdah 纳税人电子档案号
     * @param busiTypeOld 旧的业务类型
     * @param busiTypeNew 新的业务类型
     * @param busiKey 业务主键
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    public void updateDocfileinfoBusitype(Long nsrdzdah, String busiTypeOld, String busiTypeNew, Long busiKey) {
         otherMapper.updateDocfileinfoBusitype(nsrdzdah, busiTypeOld, busiTypeNew, busiKey);
    }
}
