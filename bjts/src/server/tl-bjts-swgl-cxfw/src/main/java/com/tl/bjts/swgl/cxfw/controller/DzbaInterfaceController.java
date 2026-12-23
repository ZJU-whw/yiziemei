package com.tl.bjts.swgl.cxfw.controller;


import com.github.pagehelper.PageHelper;
import com.google.common.collect.ImmutableMap;
import com.google.gson.Gson;
import com.tl.bjts.swgl.cxfw.annotation.InterfaceParam;
import com.tl.bjts.swgl.cxfw.annotation.NeedAuth;
import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.*;
import com.tl.bjts.swgl.cxfw.model.dto.tzapi.*;
import com.tl.bjts.swgl.cxfw.service.IInspectYearService;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.common.ext.exception.TlBusinessException;
import com.tl.common.ext.utils.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;


@RestController
@RequestMapping(value = "/apiService.do")
public class DzbaInterfaceController extends BaseController {
    /**
     * 声明日志
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(DzbaInterfaceController.class);

    @Resource
    IInspectYearService inspectYearService;
    @Resource
    AppProperties appProperties;

    /**
     * 提供给台州税务局查询单证业务接口,不同的业务接口通过定义不同的BizCode区分
     * @param bizMsg
     * @return
     */
    @NeedAuth
    @RequestMapping(params = "method=api.dzba")
    public Object getInterfaceData(@InterfaceParam ApiBizMsg bizMsg) {
        DzReponseData reponseData = new DzReponseData();
        try{
            String bizCode = bizMsg.getBizCode();
            DzapiEnum dzkaInterfaceEnum = DzapiEnum.getByCode(bizCode);
            switch (dzkaInterfaceEnum){
                case JK_0001_NDZXHC: return processJk0001(bizMsg);
                case JK_0002_ZXHCCKYW: return processJk0002(bizMsg);
                case JK_0003_DZXZ: return processJk0003(bizMsg);
                case JK_0004_SDHCTH :return processJk0004(bizMsg);
                case JK_0005_RCSDHCCKYW:return processJk0005(bizMsg);
                case JK_0006_RCSDHCTH :return processJk0006(bizMsg);
                default:
                    return getDefaultReponseData();
            }
        }catch (BusinessException e){
            LOGGER.info("appId:{}-bizCode{},bizId{},接口接收数据异常:{}",bizMsg.getAppId(),bizMsg.getBizCode(),bizMsg.getBizId(),e.getMsg());
            reponseData.setUndefineResultMessage(e.getMsg());
        }catch (TlBusinessException e){
            LOGGER.info("appId:{}-bizCode{},bizId{},接口接收数据异常",bizMsg.getAppId(),bizMsg.getBizCode(),bizMsg.getBizId());
            reponseData.setUndefineResultMessage(e.getMsg());
        }catch (Exception e){
            LOGGER.info("appId:{}-bizCode{},bizId{},接口接收数据异常:",bizMsg.getAppId(),bizMsg.getBizCode(),bizMsg.getBizId());
            LOGGER.error("异常：",e);
            reponseData.setResultCode(DzkaResultCode.UNDEFINED_ERROR);
        }
        return reponseData;
    }

    /**
     * 处理年度专项核查查询业务-JK_0001_NDZXHC
     * @param bizMsg
     * @return
     */
    private DzReponseData processJk0001(ApiBizMsg bizMsg){
        DzReponseData reponseData = new DzReponseData();
        try{
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
            InspectYearQueryDTO yearQueryDTO = new Gson().fromJson(bizMsg.getContent(), InspectYearQueryDTO.class);
            yearQueryDTO.setSwjgdm(bizMsg.getSwjgdm());

            AnnoUtil.checkParam(yearQueryDTO);
            if(yearQueryDTO.getPageSize()>appProperties.getLimitApiPageSize()){
                throw new BusinessException("单页最大数值为500");
            }

            if(isDateRangeExceed365Days(yearQueryDTO.getLxrqQ(),yearQueryDTO.getLxrqZ())){
                throw new BusinessException("立项日期查询区间最大支持365天");
            }

            BaseController proxy=(BaseController) AopContext.currentProxy();

            PageHelper.startPage(yearQueryDTO.getPageNo(), yearQueryDTO.getPageSize());
            List<InspectYearProjectVO> retList = proxy.transferDictCode2Name(inspectYearService.listInspectYearProject(yearQueryDTO));

            //获取列表数据
            reponseData.setResultCode(DzkaResultCode.SUCCESS);
            reponseData.setData(dealPageInfo(retList));

        }finally {
            MultipleDataSourceHolder.clearDBType();
        }

        return reponseData;
    }

    private  boolean isDateRangeExceed365Days(Date start, Date end) {
        long diffInMillis = end.getTime() - start.getTime();
        long diffInDays = diffInMillis / (24 * 60 * 60 * 1000);
        return diffInDays > 364;
    }


    /**
     * 专项核查出口业务清单-JK_0002_ZXHCCKYW
     * @param bizMsg
     * @return
     */
    private DzReponseData processJk0002(ApiBizMsg bizMsg){
        DzReponseData reponseData = new DzReponseData();
        try{
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
            ProjectBusinessQueryDTO yearQueryDTO = GsonUtils.getDefaultGson().fromJson(bizMsg.getContent(), ProjectBusinessQueryDTO.class);
            yearQueryDTO.setSwjgdm(TlUtils.getPreSwjgdm(bizMsg.getSwjgdm()));
            if(!StringUtils.isEmpty(yearQueryDTO.getReportTime())){
                yearQueryDTO.setReportTimeDate(processReportTime(yearQueryDTO.getReportTime()));
            }
            AnnoUtil.checkParam(yearQueryDTO);
            if(yearQueryDTO.getPageSize()>appProperties.getLimitApiPageSize()){
                throw new BusinessException("单页最大数值为500");
            }

            BaseController proxy=(BaseController) AopContext.currentProxy();

            PageHelper.startPage(yearQueryDTO.getPageNo(), yearQueryDTO.getPageSize());
            List<ProjectBusinessVO> retList = proxy.transferDictCode2Name(inspectYearService.listProjectBusiness(yearQueryDTO));

            //获取列表数据
            reponseData.setResultCode(DzkaResultCode.SUCCESS);
            reponseData.setData(dealPageInfo(retList));

        }finally {
            MultipleDataSourceHolder.clearDBType();
        }

        return reponseData;
    }

    /**
     * DZXZ:单证下载清单
     * @param bizMsg
     * @return
     */
    private DzReponseData processJk0003(ApiBizMsg bizMsg){
        DzReponseData reponseData = new DzReponseData();
        try{
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
            DocIdDTO docDTO = new Gson().fromJson(bizMsg.getContent(), DocIdDTO.class);
            docDTO.setSwjgdm(bizMsg.getSwjgdm());

            AnnoUtil.checkParam(docDTO);

            String fileBase64 = inspectYearService.getBase64Docfile(docDTO);
            //获取列表数据
            reponseData.setResultCode(DzkaResultCode.SUCCESS);
            reponseData.setData(ImmutableMap.of("file",fileBase64));
        }finally {
            MultipleDataSourceHolder.clearDBType();
        }
        return reponseData;
    }

    /**
     * JK_0004_SDHCTH:审单核查退回操作
     * @param bizMsg
     * @return
     */
    private DzReponseData processJk0004(ApiBizMsg bizMsg){
        DzReponseData reponseData = new DzReponseData();
        try{
            SdhcthDTO sdhcthDTO = new Gson().fromJson(bizMsg.getContent(), SdhcthDTO.class);
            sdhcthDTO.setSwjgdm(bizMsg.getSwjgdm());
            AnnoUtil.checkParam(sdhcthDTO);

            Long bussid = inspectYearService.getBussIdByNsrEntryId(sdhcthDTO.getId(),sdhcthDTO.getNsrsbh(),sdhcthDTO.getEntryId(),bizMsg.getSwjgdm());
            inspectYearService.doRpcDzbaInspectBackYear(sdhcthDTO,bussid);
            reponseData.setResultCode(DzkaResultCode.SUCCESS);
        }finally {
            MultipleDataSourceHolder.clearDBType();
        }
        return reponseData;
    }

    /**
     * JK_0005_RCSDHCCKYW:日常审单核查查询
     * @param bizMsg
     * @return
     */
    private DzReponseData processJk0005(ApiBizMsg bizMsg){
        DzReponseData reponseData = new DzReponseData();
        try{
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
            BusinessQueryDTO businessQueryDTO = GsonUtils.getDefaultGson().fromJson(bizMsg.getContent(), BusinessQueryDTO.class);
            businessQueryDTO.setSwjgdm(TlUtils.getPreSwjgdm(bizMsg.getSwjgdm()));
            if(!StringUtils.isEmpty(businessQueryDTO.getReportTime())){
                businessQueryDTO.setReportTimeDate(processReportTime(businessQueryDTO.getReportTime()));
            }
            AnnoUtil.checkParam(businessQueryDTO);
            if(businessQueryDTO.getPageSize()>appProperties.getLimitApiPageSize()){
                throw new BusinessException("单页最大数值为500");
            }

            BaseController proxy=(BaseController) AopContext.currentProxy();

            PageHelper.startPage(businessQueryDTO.getPageNo(), businessQueryDTO.getPageSize());
            List<ProjectBusinessVO> retList = proxy.transferDictCode2Name(inspectYearService.listInspectDailyQuery(businessQueryDTO));

            //获取列表数据
            reponseData.setResultCode(DzkaResultCode.SUCCESS);
            reponseData.setData(dealPageInfo(retList));

        }finally {
            MultipleDataSourceHolder.clearDBType();
        }
        return reponseData;
    }

    /**
     * JK_0006_RCSDHCTH:日常审单核查退回
     * @param bizMsg
     * @return
     */
    private DzReponseData processJk0006(ApiBizMsg bizMsg){
        DzReponseData reponseData = new DzReponseData();
        try{

            LOGGER.info("appId:{}-bizCode{},bizId{},接口接收数据:",bizMsg.getAppId(),bizMsg.getBizCode(),bizMsg.getContent());

            RcSdhcthDTO sdhcthDTO = new Gson().fromJson(bizMsg.getContent(), RcSdhcthDTO.class);
            sdhcthDTO.setSwjgdm(bizMsg.getSwjgdm());
            AnnoUtil.checkParam(sdhcthDTO);

            Long bussid = sdhcthDTO.getId();

            //校验接口调用回退业务数据的访问权限（数据有效性）
            BusinessQueryDTO businessQueryDTO  =  new BusinessQueryDTO();
            businessQueryDTO.setBussid(bussid);
            businessQueryDTO.setSwjgdm(TlUtils.getPreSwjgdm(bizMsg.getSwjgdm()));
            inspectYearService.checkRcSdhcth(businessQueryDTO);

            inspectYearService.doRpcDzbaInspectBack(sdhcthDTO,bussid);
            reponseData.setResultCode(DzkaResultCode.SUCCESS);
        }finally {
            MultipleDataSourceHolder.clearDBType();
        }
        return reponseData;
    }

    private Date processReportTime(String reportTime) {
        Date date = TlDateUtils.parseString2Date(reportTime, "yyyy-MM-dd HH:mm:ss");
        if(date==null){
            throw new BusinessException("上报时间格式错误！");
        }else {
            return date;
        }
    }


    private DzReponseData getDefaultReponseData() {
        DzReponseData reponseData = new DzReponseData();
        reponseData.setUndefineResultMessage("BizCode代码不存在");
        return reponseData;
    }

}
