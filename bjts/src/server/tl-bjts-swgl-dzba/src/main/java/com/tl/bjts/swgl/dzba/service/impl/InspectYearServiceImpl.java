package com.tl.bjts.swgl.dzba.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.github.pagehelper.PageHelper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tl.bjts.swgl.dzba.biz.schedule.CatalogDataAccess;
import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.dao.CommonMapper;
import com.tl.bjts.swgl.dzba.dao.InspectDailyMapper;
import com.tl.bjts.swgl.dzba.dao.InspectMapper;
import com.tl.bjts.swgl.dzba.dao.InspectYearMapper;
import com.tl.bjts.swgl.dzba.dao.catalog.CatalogBaseMapper;
import com.tl.bjts.swgl.dzba.dao.profile.*;
import com.tl.bjts.swgl.dzba.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.ResultCode;
import com.tl.bjts.swgl.dzba.model.SimpleResult;
import com.tl.bjts.swgl.dzba.model.SysUser;
import com.tl.bjts.swgl.dzba.model.domain.*;
import com.tl.bjts.swgl.dzba.model.domain.inspect.InspectBackDB;
import com.tl.bjts.swgl.dzba.model.domain.inspect.InspectBusinessCollect;
import com.tl.bjts.swgl.dzba.model.domain.task.TaskReq;
import com.tl.bjts.swgl.dzba.model.domain.trigger.HgbgdInfo;
import com.tl.bjts.swgl.dzba.model.dto.IdDTO;
import com.tl.bjts.swgl.dzba.model.dto.common.SwjgdmDTO;
import com.tl.bjts.swgl.dzba.model.dto.dm.GbxxDTO;
import com.tl.bjts.swgl.dzba.model.dto.dm.SpdmDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.*;
import com.tl.bjts.swgl.dzba.model.dto.inspect.InspectExamineSingleDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.edit.InspectTaskAddDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.InspectStatSbqDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.InspectTjndV2DTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.InspectTjnyV2DTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.year.*;
import com.tl.bjts.swgl.dzba.model.dto.interchange.NsrsbhDTO;
import com.tl.bjts.swgl.dzba.model.dto.notice.AttachDTO;
import com.tl.bjts.swgl.dzba.model.dto.notice.NoticeDTO;
import com.tl.bjts.swgl.dzba.model.vo.Result;
import com.tl.bjts.swgl.dzba.model.vo.common.SwjgInfo;
import com.tl.bjts.swgl.dzba.model.vo.dm.GbxxVO;
import com.tl.bjts.swgl.dzba.model.vo.dm.HgspVO;
import com.tl.bjts.swgl.dzba.model.vo.file.FileViewPdfVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.InspectFinishPreVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.edit.InspectTaskOpenVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.pdf.InspectPDFMainVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.pdf.InspectPDFSubVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.stat.StatLcxxSimpleVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.year.*;
import com.tl.bjts.swgl.dzba.model.vo.interchange.WlxxVO;
import com.tl.bjts.swgl.dzba.model.vo.stat.*;
import com.tl.bjts.swgl.dzba.service.*;
import com.tl.bjts.swgl.dzba.service.ddoc.PDFService;
import com.tl.bjts.swgl.dzba.utils.*;
import com.tl.bjts.swgl.general.cache.local.RedisCacheManager;
import com.tl.bjts.swgl.general.service.TPCommonService;
import com.tl.bjts.swgl.general.util.TPSysDictTransferDoor;
import com.tl.common.ext.exception.TlBusinessException;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.service.TlExcelService;
import com.tl.common.ext.utils.AnnoUtil;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.GsonUtils;
import com.tl.common.ext.utils.TlBeanUtils;
import com.tl.common.utils.DateTimeUtils;
import com.tl.common.utils.SpringContextUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tk.mybatis.mapper.entity.Example;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * @描述: 年度单证核查服务实现类
 * @作者: likun
 * @时间: 2022/1/28 9:15
 */
@Service
public class InspectYearServiceImpl extends TPSysDictTransferDoor implements IInspectYearService {
    private  final Logger logger = LoggerFactory.getLogger(InspectYearServiceImpl.class);

    private final String callback= "<script>parent.callback(\"%s\", \"%s\");</script>";
    private String getJsCallback(String status,String message){
        return String.format(callback,status,message);
    }

    /**
     *  不支持年度单证核查出口业务数据的业务类型代码
     */
    static List<String> ywlxNotSupportList =  Arrays.asList("TSQY","DWYZ","DWCB","JWTZ","MSD","ZB","WL","HKSP","XLXP",
            "SDQ","BSQ","WZYFJG","JGW","XTHH-XT","XTHH-CJ","HCWX","NZYFJG","HTYSFW","XLXP_01","XLXP_02","GCSB","GJSDQ",
            "XTHH-HH","HXWH");

    public BigDecimal Hundred = new BigDecimal(100);

    /**
     * 2021年度活跃户数 {key=11位税务机关代码，value=活跃户数}
     */
    public static Map sndHs2021Map = new ConcurrentHashMap();

    /**
     *  上年活跃户数{key=权限税务机关， value=List<>}
     */
    public static Map snhyhsMap = new ConcurrentHashMap();

    @Autowired
    private CommonService commonService;
    @Autowired
    InspectYearMapper inspectYearMapper;
    @Autowired
    InspectDailyMapper inspectDailyMapper;
    @Autowired
    InspectProjectProfileMapper inspectProjectProfileMapper;
    @Autowired
    InspectBusinessProfileMapper inspectBusinessProfileMapper;
    @Autowired
    InspectProjectDelProfileMapper inspectProjectDelProfileMapper;
    @Autowired
    InspectIntentionProfileMapper inspectIntentionProfileMapper;
    @Autowired
    private ITaskService taskService;
    @Autowired
    InspectServiceImpl inspectOldService;
    @Autowired
    TPCommonService tpCommonService;
    @Autowired
    InspectDailyServiceImpl dailyService;
    @Autowired
    private CommonMapper commonMapper;
    @Autowired
    InspectMapper inspectMapper;
    @Autowired
    PDFService pdfService;
    @Autowired
    INoticeService noticeService;
    @Autowired
    InspectNoticeProfileMapper noticeProfileMapper;
    @Autowired
    AppProperties appProperties;
    @Autowired
    InspectSummaryProfileMapper summaryProfileMapper;
    @Autowired
    InspectConfigureProfileMapper configureProfileMapper;
    @Autowired
    InspectStoreProfileMapper storeProfileMapper;
    @Autowired
    IFileService fileService;
    @Autowired
    ApplyServiceImpl applyService;
    @Autowired
    YjWlxxService yjWlxxService;

    @Override
    public List<InspectYearProjectVO> listInspectYearProject(InspectYearQueryDTO yearQueryDTO) {
        //设置权限税务机关代码
        if(StringUtils.isBlank(yearQueryDTO.getSwjgdm())){
            yearQueryDTO.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            yearQueryDTO.setSwjgdm(TlUtils.getPreSwjgdm(yearQueryDTO.getSwjgdm()));
        }
        // 年度单证核查立项-查询列表
        List<InspectYearProjectVO> projectVOS =  inspectYearMapper.listInspectYearProject(yearQueryDTO);
        return projectVOS;
    }

    @Override
    public Long countInspectYearProject(InspectYearQueryDTO yearQueryDTO) {
        //设置权限税务机关代码
        if(StringUtils.isBlank(yearQueryDTO.getSwjgdm())){
            yearQueryDTO.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            yearQueryDTO.setSwjgdm(TlUtils.getPreSwjgdm(yearQueryDTO.getSwjgdm()));
        }
        return inspectYearMapper.listInspectYearProject_Stat(yearQueryDTO);
    }

    @Override
    public List<InspectorVO> listInspector(SwjgdmDTO dto) {
        String swjgdm = dto.getSwjgdm();
        // 权限税务机关代码
        String qxdm = TlUtils.getPreSwjgdm(commonService.getQxdm());
        //设置权限税务机关代码
        if(StringUtils.isNotBlank(swjgdm)){
            qxdm = TlUtils.getPreSwjgdm(swjgdm);
        }
        return inspectYearMapper.listInspector(qxdm);
    }

    @Override
    public void assignSingleProject(ProjectAssignSingleDTO dto) {
        /**
         * 执行前置校验
         */
         checkAssignProjectPre(dto.getId());
        // 执行分配的核心逻辑
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        proxy.assignSingleProjectExecutor(dto);
    }

    @Override
    public void assignBatchProject(ProjectAssignBatchDTO dto) {
        String ids = dto.getIds();
        String[] idArr = ids.split(",");

        /**
         *  循环执行单笔分配前置校验
         */
        for (String idStr : idArr){
            checkAssignProjectPre(Long.valueOf(idStr));
        }
        /**
         * 执行批量立项核心逻辑
         */
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        proxy.assignBatchProjectExecutor(idArr,dto.getInspector());
    }

    @Override
    public String approveSingleProject(IdDTO dto) {
        /**
         * 执行前置校验
         */
        InspectProjectProfile projectProfile = checkApproveProjectPre(dto.getId());

        /**
         * 无纸化备案，执行一系列的相关操作，详情见approveProjectExecutor方法的注释
         * 纸质备案，项目状态改为"审核"，项目下的业务状态改为"已审核"，不生成年度单证核查任务
         */
        String balx = projectProfile.getBalx();
        if (TlConsUtilV2.INSPECT_BALX_SZH.equals(balx)){
            // 获取纳税人信息
            Nsrxx nsrxx = commonService.getNsrxx(projectProfile.getNsrsbh());
            if(nsrxx == null){
                throw new BusinessException("管理系统用户表中不存在税号" + projectProfile.getNsrsbh());
            }
            // 生产企业标识
            boolean scqyCheck = TlConstUtil.JSMODE_SC_CODE.equals(nsrxx.getTsjsfs());

            // 年度单证核查业务数据
            List<InspectBusinessProfile> businessProfileList = getIfExistInspectBusinessList(dto.getId());

            /**
             * 校验核查类型范围
             */
            List<ProjectBusinessRangeDTO> rangeDTOS = new ArrayList<>();
            for (InspectBusinessProfile item : businessProfileList) {
                ProjectBusinessRangeDTO  rangeDTO = new ProjectBusinessRangeDTO();
                rangeDTO.setId(item.getProjectId());
                rangeDTO.setRangeSource(item.getRange());
                // 获取校正后的核查类型范围
                String rangeTarget = dailyService.correctingRange(scqyCheck,item.getRange(),item.getYwlxCode(),null, false);
                rangeDTO.setRangeTarget(rangeTarget);
                rangeDTOS.add(rangeDTO);
            }

            // 系统当前时间
            Date currentDate = CommonService.getCurrentTime();

            /**
             *  准备相关的数据
             */
            // 封装通知主表
            NoticeDTO noticeDTO = packageTaxNoticeMain(projectProfile,businessProfileList,nsrxx,currentDate);

            // 税务事项通知书-封装记录表
            InspectNoticeDTO inspectNoticeDTO = packageInspectNotice(projectProfile.getId(),nsrxx,currentDate);

            // 税务事项通知书- 生成文件流
            byte[] noticeByte = generateTaxNoticeByte(dto.getId(),noticeDTO.getContent(),inspectNoticeDTO.getWszgFull(),
                    businessProfileList,nsrxx,currentDate);

            // 税务事项通知书加签盖章
            byte[] noticeSignByte = signFileByte(noticeByte,nsrxx.getSwjgdm());

            // 税务事项通知书-封装通知附件
            AttachDTO attachDTO = packageTaxNoticeAttach(noticeDTO.getNoticeId(),noticeSignByte,currentDate);

            /**
             * 执行立项核心逻辑
             */
            InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
            proxy.approveProjectExecutor(dto.getId(),projectProfile.getNsrsbh(),noticeDTO,attachDTO,inspectNoticeDTO, rangeDTOS, currentDate);
            return null;
        } else {
            // 系统当前时间
            Date currentDate = CommonService.getCurrentTime();
            InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
            proxy.approveProjectZzExecutor(dto.getId(),currentDate);
            return String.format("温馨提醒：企业%s未开通数字化单证备案，请通知企业进行纸质备案，然后在【单证核查审核】模块中进行核查完成操作。",projectProfile.getNsrmc());
        }
    }

    /**
     * 税务事项通知书-通知主表
     * @param projectProfile  年度单证核查项目数据
     * @param businessProfileList 年度单证核查项目下的业务数据
     * @param nsrxx 纳税人信息
     * @param currentDate 当前系统时间
     * @return 通知主表
     */
    public NoticeDTO packageTaxNoticeMain(InspectProjectProfile projectProfile,List<InspectBusinessProfile> businessProfileList,
                                          Nsrxx nsrxx,Date currentDate){
        NoticeDTO noticeDTO = new NoticeDTO();
        //根据税号查询纳税人电子档案号
        // 获取局端bjts同户名前缀
        String dbUserBjts = appProperties.getDbUserBjts();
        BigDecimal nsrdzdah = commonMapper.getNsrdzdahByNsrsbh(projectProfile.getNsrsbh(), dbUserBjts);
        Long noticeId = tpCommonService.nextVal(TlConstUtil.TABLE_FG_NOTICE_QY_MAIN);
        String swjgMc = nsrxx.getSwjgjc();
        noticeDTO.setNoticeId(noticeId);
        noticeDTO.setTitle(TlConstUtil.NOTICE_TITLE_INSPECT_YEAR);
        noticeDTO.setReleaseUser(swjgMc);
        noticeDTO.setReleaseSwjg(swjgMc);
        noticeDTO.setReleaseTime(currentDate);
        noticeDTO.setQybj(TlConstUtil.WHETHER_YES);
        noticeDTO.setNsrdzdahSet(nsrdzdah != null ? nsrdzdah.toString() : null);

        //核查内容
        String deadLine = DateTimeUtils.format(projectProfile.getDeadline(),"yyyy年MM月dd日");
        String andSoOn = businessProfileList.size() > 1 ? "等" : "";
        String content = String.format(TlConsUtilV2.TAX_NOTICE_CONTENT,deadLine,businessProfileList.get(0).getSbnypc(),andSoOn);
        noticeDTO.setContent(content);
        return noticeDTO;
    }

    /**
     * 税务事项通知书-封装记录表
     * @param projectNo  年度单证核查项目序号
     * @param nsrxx 纳税人信息
     * @param currentDate 当前系统时间
     * @return 通知主表
     */
    public InspectNoticeDTO packageInspectNotice(BigDecimal projectNo,Nsrxx nsrxx,Date currentDate){
        InspectNoticeDTO inspectNoticeDTO = new InspectNoticeDTO();

        String nd = String.valueOf(Calendar.getInstance().get(Calendar.YEAR)); //当年前度
        //根据税务机关代码、核查类型、年度，查询最大的编号，如果没有则为0001
        String bh = inspectMapper.selectMaxWsbh(nsrxx.getSwjgdm(),TlConstUtil.INSPECT_NOTICE_WSLX_NDDZHC,nd);
        if(StringUtils.isBlank(bh)){
            bh = TlConstUtil.INSPECT_NOTICE_BH_INIT;
        }else{
            bh = String.format("%04d", Integer.parseInt(bh)+ 1);
        }
        //文书字轨 = 税务机关字轨 + 核查类型
        String zg = nsrxx.getZg() + CommonService.wslxCode2Name(TlConstUtil.INSPECT_NOTICE_WSLX_NDDZHC);

        //完整文号=“文书字轨[文书年度]文书编号号”
        String wszgFull = zg + "[" + nd + "]" + bh + "号";

        inspectNoticeDTO.setId(tpCommonService.nextVal(TlConstUtil.TABLE_EDOC_INSPECT_NOTICE));
        inspectNoticeDTO.setInspectNo(projectNo);
        inspectNoticeDTO.setSwjgDm(nsrxx.getSwjgdm());
        inspectNoticeDTO.setNd(nd);
        inspectNoticeDTO.setWslx(TlConstUtil.INSPECT_NOTICE_WSLX_NDDZHC);

        inspectNoticeDTO.setBh(bh);
        //设置文书字轨：根据税务机关代码和文书类型来产生
        inspectNoticeDTO.setZg(zg);
        inspectNoticeDTO.setCjr(commonService.getCurrentUser().getCzryMc());
        inspectNoticeDTO.setCjsj(currentDate);
        inspectNoticeDTO.setXdr(commonService.getCurrentUser().getCzryMc());
        inspectNoticeDTO.setXdsj(currentDate);
        inspectNoticeDTO.setWszgFull(wszgFull);
        return inspectNoticeDTO;
    }

    /**
     * 税务事项通知书- 生成文件流
     * @param projectNo 年度单证核查项目序号
     * @param content 通知内容
     * @param wszgFull 文书字轨
     * @param businessProfileList 年度单证核查项目下业务数据
     * @param nsrxx 纳税人信息
     * @param currentDate 当前时间
     * @return 税务事项通知书文件流
     */
    public byte[] generateTaxNoticeByte(Long projectNo,String content,String wszgFull,List<InspectBusinessProfile> businessProfileList,Nsrxx nsrxx,Date currentDate){
        //获取通知书首页内容
        InspectPDFMainVO inspectPDFMainVO = new InspectPDFMainVO();
        inspectPDFMainVO.setNsrsbh(nsrxx.getNsrsbh());
        inspectPDFMainVO.setNsrmc(nsrxx.getNsrmc());
        inspectPDFMainVO.setSwjgmc(nsrxx.getSwjgmc());
        inspectPDFMainVO.setXdrq(DateTimeUtils.format(currentDate,"yyyy年MM月dd日"));
        inspectPDFMainVO.setContent(content);
        inspectPDFMainVO.setWszg(wszgFull);

        //获取通知书中的出口报关单清单数据清单
        List<InspectPDFSubVO> inspectPDFSubVOS = new ArrayList<>();
        final int[] xh = {1};
        businessProfileList.stream().forEach(item -> {
            InspectPDFSubVO inspectPDFSubVO = new InspectPDFSubVO();
            BeanUtils.copyProperties(item,inspectPDFSubVO);
            inspectPDFSubVO.setXh( String.valueOf(xh[0]++));
            inspectPDFSubVO.setInspectType(CommonService.inspectTypeCode2Name(TlConstUtil.INSPECT_TYPE_HC));
            inspectPDFSubVO.setSbywzl(CommonService.swywbDm2Name(item.getSbywzl()));
            inspectPDFSubVO.setSbrq(DateTimeUtils.format(item.getSbrq()));
            inspectPDFSubVOS.add(inspectPDFSubVO);
        });
        //生成税务事项通知书的pdf
        byte[] noticeBytes = null;
        try{
            noticeBytes = pdfService.createPdfInspect(inspectPDFMainVO,inspectPDFSubVOS);
        }catch (Exception e){
            logger.error("年度单证核查项目序号{}-立项时生成税务事项通知书出错:{}",projectNo,e);
            throw new BusinessException("生成税务事项通知书出错");
        }
        if (noticeBytes == null){
            throw new BusinessException("无法生成税务事项通知书");
        }
        return noticeBytes;
    }

    /**
     * 文件加签盖章
     * @param fileByte 待加签盖章的字节流
     * @param swjgdm 税务机关代码
     * @return
     */
    public byte[] signFileByte(byte[] fileByte ,String swjgdm){
        // 是否开启文件加签盖章功能，不开启时，直接返回原文件流
        if (TlConstUtil.WHETHER_NO.equals(appProperties.getSignOpen())){
            return fileByte;
        }

        // 待加签盖章的字节流
        byte[] fileSignByte = fileByte;
        String url = appProperties.getSignUrl();
        try{
            Map<String,String> map = new HashMap<>();
            map.put("b64file",SnippetUtils.base64Encode(fileByte));
            map.put("pageIndex",String.valueOf(appProperties.getSignPageIndex()));
            map.put("ulx",String.valueOf(appProperties.getSignUlx()));
            map.put("uly",String.valueOf(appProperties.getSignUly()));
            map.put("swjg_dm",swjgdm);
            map.put("wslx","test"); // 文书类型
            map.put("sealTyp","1"); // 封面类型
            String resp = HttpClientUtils.form(url,map,null);
            if(!org.springframework.util.StringUtils.isEmpty(resp)){
                Result result = new Gson().fromJson(resp,Result.class);
                if (result == null){
                    throw new BusinessException("调用后解析为空");
                }
                logger.info("{}执行文件加签盖章操作，resultCode={}-resultMsg={}",swjgdm,result.getResultCode(),result.getResultMsg());
                // 根据返回代码判断是否解析文件流
                if ("000000".equals(result.getResultCode())){
                    fileSignByte = SnippetUtils.base64Decode(result.getResultObj());
                }
            }else {
                throw new BusinessException("调用后返回内容为空");
            }
        }catch (BusinessException e){
            logger.error("执行{}文件加签盖章操作异常-url={}-swjgdm={}-{}",url,swjgdm,e.getCode(),e.getMsg());
        }catch (Exception e){
            logger.error("执行{}文件加签盖章操作异常-url={}-swjgdm={}-{}",url,swjgdm,e);
        }catch (Throwable t){
            logger.error("执行{}文件加签盖章操作异常-url={}-swjgdm={}",url,swjgdm,t);
        }finally {
            return fileSignByte;
        }
    }

    /**
     * 税务事项通知书-封装通知附件
     * @param noticeId 通知主表id
     * @param noticeBytes 税务事项通知书文件流
     * @param currentDate 当前系统时间
     * @return  通知附件对象
     */
    public AttachDTO packageTaxNoticeAttach(Long noticeId,byte[] noticeBytes,Date currentDate){
        AttachDTO attachDTO = new AttachDTO();
        Long attachId = tpCommonService.nextVal(TlConstUtil.TABLE_FG_NOTICE_QY_ATTACH);
        attachDTO.setAttachId(attachId);
        attachDTO.setNoticeId(noticeId);
        attachDTO.setContent(noticeBytes);
        attachDTO.setFilename("税务事项通知书" + DateTimeUtils.format(currentDate) + TlConstUtil.FILE_SUFFIX_PDF);
        attachDTO.setFilesize(new Long(noticeBytes.length));
        attachDTO.setFiletype(TlConstUtil.FILE_TYPE_PDF);
        return attachDTO;
    }


    @Override
    public void voidSingleProject(IdDTO dto) {
        /**
         * 执行前置校验
         */
        InspectProjectProfile profile = checkVoidProjectPre(dto.getId());
        /**
         * 执行作废核心逻辑
         */
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        proxy.voidProjectExecutor(dto.getId(),profile);
    }

    @Override
    public void voidBatchProject(InspectIdsDTO dto) {
        String ids = dto.getIds();
        String[] idArr = ids.split(",");

        /**
         * 单证核查项目{key=项目序号，value=项目对象}
         */
        Map<String,InspectProjectProfile> inspectProjectMap = new HashMap();

        /**
         *  循环执行单笔作废前置校验
         */
        for (String idStr : idArr){
            InspectProjectProfile projectProfile = checkVoidProjectPre(Long.valueOf(idStr));
            inspectProjectMap.put(idStr,projectProfile);
        }
        /**
         * 执行批量作废核心逻辑
         */
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        proxy.voidBatchProjectExecutor(inspectProjectMap);
    }

    @Override
    public void delSingleProject(IdDTO dto) {
        /**
         * 执行前置校验
         */
         checkDelProjectPre(dto.getId());
        /**
         * 执行删除核心逻辑
         */
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        proxy.delProjectExecutor(dto.getId());
    }

    @Override
    public void delBatchProject(InspectIdsDTO dto) {
        String ids = dto.getIds();
        String[] idArr = ids.split(",");
        /**
         *  循环执行单笔删除前置校验
         */
        for (String idStr : idArr){
            checkDelProjectPre(Long.valueOf(idStr));
        }

        /**
         * 执行批量作废核心逻辑
         */
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        proxy.delBatchProjectExecutor(idArr);

    }

    @Override
    public InspectProjectBaseinfoVO getInspectProjectBaseinfo(IdDTO idDTO) {
        InspectProjectBaseinfoVO baseinfoVO = new InspectProjectBaseinfoVO();
        InspectProjectProfile projectProfile = getIfExistInspectProject(idDTO.getId());
        BeanUtils.copyProperties(projectProfile,baseinfoVO);
        // 处理税务机关代码
        SwjgInfo swjgInfo = commonService.getSwjgInfo(projectProfile.getSwjgdm());
        if (swjgInfo != null){
            baseinfoVO.setSwjgmc(swjgInfo.getSwjgJc());
        }
        // 重新设置业务笔数
        List<InspectBusinessProfile> businessProfileList = getIfExistInspectBusinessList(projectProfile.getId().longValue());
        baseinfoVO.setYwbs(businessProfileList.size());
        // 处理项目状态
        baseinfoVO.setStatusName(projectProfile.getStatus());
        return baseinfoVO;
    }

    @Override
    public List<ProjectBusinessVO> listProjectBusiness(ProjectBusinessQueryDTO dto) {
        getIfExistInspectProject(dto.getId());
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        List<ProjectBusinessVO> businessVOS = inspectYearMapper.listProjectBusiness(dto);
        /**
         * 处理核查类型范围-转换为中文
         * 状态-已退回，如果退回数量大于0，并且状态为已下达，前端展示为已退回
         */
        if (!CollectionUtils.isEmpty(businessVOS)){
            // 获取税号
            String nsrsbh = businessVOS.get(0).getNsrsbh();
            /**
             *  从单证备案登记表中获取审核时间，与申报日期进行比较，用于确定申报日期是否在单证备案开通之前标志
             */
            ApplyProfile applyProfile = applyService.getEdocApplyByNsrsbh(nsrsbh);
            Date applyTime = null;
            if (applyProfile != null) {
                applyTime = applyProfile.getApplyTime();
            }
            Date finalApplyTime = applyTime;
            businessVOS.stream().forEach(item ->{
                //处理核查类型范围，从代码转换为中文
                if (StringUtils.isNotBlank(item.getRange())){
                    item.setRangeName(inspectOldService.transferInspectRange(item.getRange()));
                }
                //如果状态为已下达(已退回),
                if(TlConstUtil.INSPECT_STATUS_RELEASE_YES.equals(item.getStatus())  && item.getBackCount() != null && item.getBackCount() > 0){
                    item.setStatusName(TlConstUtil.INSPECT_STATUS_NAME_BACK);
                }
                //如果状态代码为0，状态中文改为创建
                if(TlConstUtil.INSPECT_STATUS_RELEASE_NOT.equals(item.getStatus())){
                    item.setStatusName(TlConstUtil.INSPECT_STATUS_NAME_CREAT);
                }

                //  判断处理申报日期是否在单证备案开通之前
                Date sbrq = item.getSbrq();
                if (finalApplyTime != null && sbrq != null && sbrq.before(finalApplyTime)) {
                    item.setSbrqBeforeApply(TlConstUtil.WHETHER_YES);
                } else {
                    item.setSbrqBeforeApply(TlConstUtil.WHETHER_NO);
                }
            });
        }
        return businessVOS;
    }

    @Override
    public ProjectBaseinfoAddVO getProjectBaseinfo4Add(NsrsbhDTO dto) {
        ProjectBaseinfoAddVO baseinfoVO = new ProjectBaseinfoAddVO();
        Nsrxx nsrxx = commonService.getNsrxxByQybs(dto.getNsrsbh());
        BeanUtils.copyProperties(nsrxx,baseinfoVO);
        baseinfoVO.setFlglcd(nsrxx.getGllb());
        // 企业规模
        String qygm = getQygmByDjxh(nsrxx.getDjxh());
        baseinfoVO.setQygm(qygm);
        baseinfoVO.setQygmName(qygm);

        //操作人联系人电话(税局操作人电话)
        baseinfoVO.setLxdh(inspectOldService.getCzryLxdh(commonService.getCurrentUser().getCzryDm()));

        /**
         * 从单证核查项目意向关系表中根据税号获取意向商品代码、意向贸易国家及地区、FOB价起点
         * 如果获取不到，nsrshb='0'(代表通用)，再次获取
         */
        InspectIntentionProfile profile = new InspectIntentionProfile();
        profile.setNsrsbh(dto.getNsrsbh());
        InspectIntentionProfile retProfile = inspectIntentionProfileMapper.selectOne(profile);
        if (retProfile == null){
            profile.setNsrsbh("0");
            retProfile = inspectIntentionProfileMapper.selectOne(profile);
        }
        if (retProfile != null){
            // todo
            BeanUtils.copyProperties(retProfile,baseinfoVO);
            if (StringUtils.isNotBlank(retProfile.getSpdm())){
                List<HgspVO> hgspVOS = GsonUtils.getDefaultGson().fromJson(retProfile.getSpdm(),new TypeToken<List<HgspVO>>(){}.getType());
                baseinfoVO.setSpdmxx(hgspVOS);
            }
            if (StringUtils.isNotBlank(retProfile.getMygjdq())){
                List<GbxxVO> gbxxVOS = GsonUtils.getDefaultGson().fromJson(retProfile.getMygjdq(),new TypeToken<List<GbxxVO>>(){}.getType());
                baseinfoVO.setMygjdqxx(gbxxVOS);
            }
        }

        /**
         *  如果单证核查项目意向关系表没有数据，则根据税务机关代码从参数配置表中获取
         */
        List<HgspVO> hgspVOS = baseinfoVO.getSpdmxx();
        if (hgspVOS == null && CollectionUtils.isEmpty(hgspVOS)){
            String spdm = getConfigureValue(nsrxx.getSwjgdm(), TlConsUtilV2.INSPECT_CONFIG_SPDM);
            if (StringUtils.isNotBlank(spdm)){
                hgspVOS = GsonUtils.getDefaultGson().fromJson(spdm,new TypeToken<List<HgspVO>>(){}.getType());
                baseinfoVO.setSpdmxx(hgspVOS);
            }
        }

        List<GbxxVO> gbxxVOS = baseinfoVO.getMygjdqxx();
        if (gbxxVOS == null && CollectionUtils.isEmpty(gbxxVOS)){
            String mygjdq = getConfigureValue(nsrxx.getSwjgdm(), TlConsUtilV2.INSPECT_CONFIG_MYJDQMZ);
            if (StringUtils.isNotBlank(mygjdq)){
                gbxxVOS = GsonUtils.getDefaultGson().fromJson(mygjdq,new TypeToken<List<GbxxVO>>(){}.getType());
                baseinfoVO.setMygjdqxx(gbxxVOS);
            }
        }

        BigDecimal fobqd =  baseinfoVO.getFobqd();
        if (fobqd == null){
            String fobqdStr = getConfigureValue(nsrxx.getSwjgdm(), TlConsUtilV2.INSPECT_CONFIG_FOBQD);
            if (StringUtils.isNotBlank(fobqdStr)){
                baseinfoVO.setFobqd(new BigDecimal(fobqdStr));
            }
        }

        // 处理出口业务抽查比例
        String ckywccbl = getConfigureValue(nsrxx.getSwjgdm(), TlConsUtilV2.INSPECT_CONFIG_CKYWCCBL);
        if (StringUtils.isNotBlank(ckywccbl)){
            List<YwccblVO> ywccblVOS = GsonUtils.getDefaultGson().fromJson(ckywccbl,new TypeToken<List<YwccblVO>>(){}.getType());
            baseinfoVO.setYwccblxx(ywccblVOS);
        } else {
            baseinfoVO.setYwccblxx(listDefaultYwccbl());
        }

        baseinfoVO.setNsrsbh(dto.getNsrsbh());
        return baseinfoVO;
    }

    /**
     *  根据登记序号获取企业规模
     *  从tl_tssh.jcfx_nsr_badj表中获取企业国米数据
     *   A: 大(年出口1亿美元及以上)
         B: 中+(年出口5千万美元及以上)
         C: 中-(年出口1千万美元及以上)
         D: 小(年出口1百万美元及以上)
         E: 微(年出口1百万美元以下)
     * @param djxh 登记序号
     * @return 企业规模
     */
    public String getQygmByDjxh(String djxh){
        if (StringUtils.isBlank(djxh)){
            return null;
        }
        //  局端tssh用户前缀
        String dbUserTssh = appProperties.getDbUserTssh();
        String qygm = inspectYearMapper.getQygmByDjxh(djxh, dbUserTssh);
        return qygm;
    }

    @Override
    public ProjectBusinessAddVO addProjectAndBusiness(ProjectBusinessAddDTO dto) {

        checkIsSingleWlhc(dto.getRange());

        // 获取用户信息
        Nsrxx nsrxx = commonService.getNsrxxByQybs(dto.getNsrsbh());
        /**
         * 抽取业务数据前置校验
         */
        checkAddProjectBusinessBefore(dto, nsrxx);

        // 核查汇总数据
        InspectSummaryProfile summaryProfile = new InspectSummaryProfile();

        // 抽取年度单证核查业务数据(重要逻辑)
        List<InspectBusinessCollect>  businessCollects = collectInspectBusiness(dto,nsrxx,summaryProfile);
        if (CollectionUtils.isEmpty(businessCollects)){
            throw new BusinessException("未抽取到业务数据");
        }

        /**
         * 抽取业务数据后置校验
         */
        // 生产企业标识
        boolean scqyCheck = TlConstUtil.JSMODE_SC_CODE.equals(nsrxx.getTsjsfs());
        checkAddProjectBusinessAfter(dto.getNsrsbh(),businessCollects, scqyCheck,dto.getRange());

        //  执行新增项目以及项目业务
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        Long projectId = proxy.addProjectAndBusinessExecutor(nsrxx,dto,businessCollects,summaryProfile);

        // 返回前端核查的简单统计-包含申报年月批次数、业务笔数
        return addProjectAndBusinessShow(businessCollects,projectId,nsrxx);
    }

    /**
     * 年度单证核查-创建项目和项目业务数据，返回前端展示简单说明，包含申报年月批次数和业务数
     * @param businessCollects 抽取的业务数据
     * @param projectId 项目序号
     * @param nsrxx 纳税人信息
     * @return
     */
    public ProjectBusinessAddVO addProjectAndBusinessShow(List<InspectBusinessCollect>  businessCollects,Long projectId, Nsrxx nsrxx){
        ProjectBusinessAddVO vo = new ProjectBusinessAddVO();
        //申报年月批次去重
        List<String> sbnypcStrList = businessCollects.stream().map(InspectBusinessCollect :: getSbnypc).distinct().collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(sbnypcStrList)){
            vo.setSbnypcs(sbnypcStrList.size());
        }
        vo.setYwbs(businessCollects.size());
        vo.setProjectId(projectId);
        vo.setNsrsbh(nsrxx.getNsrsbh() + "(" + nsrxx.getNsrmc() + ")");
        return vo;
    }

    @Override
    public void addYearBusiness(InspectTaskAddDTO dto) {

        checkIsSingleWlhc(dto.getRange());

        Long projectId = dto.getProjectId();
        if (projectId == null){
            throw new BusinessException("【项目序号】不能为空");
        }
        // 税号
        String nsrsbh = dto.getNsrsbh();
        // 核查类型范围(以逗号隔开)
        String range = dto.getRange();
        // 出口业务明细数据
        List<InspectTaskAddDTO.AvailableAddDTO> availableAddDTOS = dto.getInspectDatas();

        // 根据税号获取纳税人信息
        Nsrxx nsrxx = commonService.getNsrxxByQybs(nsrsbh);

        /**
         *  前置校验
         *  1、请求参数非空，最大长度
         *  2、校验年度单证核查业务的唯一性（项目序号+申报业务种类代码+申报年月批次+报关单号）
         *  3、判断并生成报关单主表数据(edoc_entry_main)
         */
        for (InspectTaskAddDTO.AvailableAddDTO  availableAddDTO : availableAddDTOS){
            try{
                // 校验请求参数非空，最大长度
                AnnoUtil.checkParam(availableAddDTO);
            }catch (TlBusinessException te){
                throw new BusinessException(String.format("报关单号【%s】的%s",availableAddDTO.getEntryId(),te.getSubMsg()));
            }

            // 校验年度单证核查业务的唯一性（项目序号+申报业务种类代码+申报年月批次+报关单号）
            checkUnique4InspectBusiness(nsrsbh,projectId,availableAddDTO.getSbywzl(),availableAddDTO.getSbnypc(),availableAddDTO.getEntryId());

            //判断并生成报关单主表数据(edoc_entry_main)
            inspectOldService.checkExistEntryMain(nsrsbh,availableAddDTO.getEntryId(),availableAddDTO.getSbywzl(),availableAddDTO.getSbnypc(),
                    false,TlConstUtil.WHETHER_NO,TlConstUtil.WHETHER_NO);
        }

        // 生产企业标识
        boolean scqyCheck = TlConstUtil.JSMODE_SC_CODE.equals(nsrxx.getTsjsfs());
        /**
         * 校正核查类型范围，并把结果写入到核查数据中
         */
        for (InspectTaskAddDTO.AvailableAddDTO  availableAddDTO : availableAddDTOS){
            String targetRange = dailyService.correctingRange(scqyCheck,range,availableAddDTO.getYwlxCode(),null,  false);
            if (StringUtils.isNotBlank(targetRange)){
                availableAddDTO.setRange(targetRange);
            }else {
                dto.setRange(range);
            }
            availableAddDTO.setQtxgzlMsg(dto.getQtxgzlMsg());
            availableAddDTO.setHwysdlclMsg(dto.getHwysdlclMsg());
        }

        /**
         *  调用生成年度单证核查业务数据
         */
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        proxy.addYearBusinessExecutor(availableAddDTOS,projectId);
    }

    private void checkIsSingleWlhc(String range){
        if(StringUtils.isNotBlank(range)){
            String[] split = range.split(",");
            if(split.length==1 && split[0].equals(TlConstUtil.DZLX_WLXX)){
                throw new BusinessException("仅勾选【物流信息】核查项的情况下，需同时勾选其他单证类型");
            }
        }
    }

    @Override
    public InspectTaskOpenVO viewInspectBusiness(IdDTO dto) {
        InspectTaskOpenVO taskOpenVO = new InspectTaskOpenVO();
        // 年度单证核查业务序号
        Long id = dto.getId();
        InspectBusinessProfile profileRequest = new InspectBusinessProfile();
        profileRequest.setId(BigDecimal.valueOf(id));
        InspectBusinessProfile profileResponse = inspectBusinessProfileMapper.selectByPrimaryKey(id);
        if (profileResponse == null){
            throw new BusinessException(String.format("序号%s不存在年度单证核查业务",id));
        }

        InspectProjectProfile projectProfileReq = new InspectProjectProfile();
        projectProfileReq.setId(profileResponse.getProjectId());
        InspectProjectProfile projectProfileRet = inspectProjectProfileMapper.selectByPrimaryKey(projectProfileReq);
        if (projectProfileRet == null){
            throw new BusinessException(String.format("不存在项目序号%s的项目，请检查。",profileResponse.getProjectId()));
        }

        String nsrsbh = projectProfileRet.getNsrsbh();
        //根据企业标识查询用户信息
        Nsrxx nsrxx = commonService.getNsrxxByQybs(nsrsbh);
        InspectTaskOpenVO.InspectOpenNsrxxVO nsrxxVO = new InspectTaskOpenVO().new InspectOpenNsrxxVO();
        BeanUtils.copyProperties(nsrxx,nsrxxVO);

        // 校正联系人信息(联系人、联系电话、经营地址)
        inspectOldService.correctLxrInfo(nsrxx);

        //退税计算方式代码转中文
        nsrxxVO.setTsjsfsName(commonService.tsjsfs2Name(nsrxxVO.getTsjsfs()));
        nsrxxVO.setLxr(nsrxx.getLxr());
        nsrxxVO.setLxrDh(nsrxx.getLxrDh());
        nsrxxVO.setJydz(nsrxx.getJydz());
        taskOpenVO.setNsrxx(nsrxxVO);

        // 处理核查单证类型范围
        taskOpenVO.setRange(profileResponse.getRange());

        //处理出口业务数据
        InspectTaskOpenVO.InspectOpenBusinessVO businessVO = new InspectTaskOpenVO().new InspectOpenBusinessVO();
        businessVO.setSbnypc(profileResponse.getSbnypc());
        businessVO.setTmse(profileResponse.getSe());
        businessVO.setEntryId(profileResponse.getEntryId());
        // 处理出口业务数据中的报关单数据
        HgbgdInfo hgbgdInfo = dailyService.getHgbgdInfo(nsrsbh,nsrxx.getDjxh(),profileResponse.getEntryId());
        if (hgbgdInfo != null){
            // todo
            BeanUtils.copyProperties(hgbgdInfo,businessVO);
        }
        taskOpenVO.setBusiness(businessVO);

        // 处理额外消息（审核结果、审核意见、备注）
        InspectTaskOpenVO.InspectOpenExtraVO extraVO = new InspectTaskOpenVO().new InspectOpenExtraVO();
        extraVO.setNote(profileResponse.getNote());
        extraVO.setExamineResult(CommonService.examineResultCode2Name(profileResponse.getExamineResult()));
        extraVO.setExamineNote(profileResponse.getExamineNote());
        extraVO.setBalx(projectProfileRet.getBalx());
        extraVO.setQtxgzlMsg(profileResponse.getQtxgzlMsg());
        extraVO.setHwysdlclMsg(profileResponse.getHwysdlclMsg());
        taskOpenVO.setExtra(extraVO);

        if(StringUtils.isNotBlank(profileResponse.getRange()) && profileResponse.getRange().contains(TlConstUtil.DZLX_WLXX)){
            taskOpenVO.setWlxxVO(yjWlxxService.getWlxx(nsrxx.getDjxh(),profileResponse.getEntryId()));
        }

        return taskOpenVO;
    }

    @Override
    @Transactional
    public int saveInspectBusiness(InspectBusinessSaveDTO dto) {

        checkIsSingleWlhc(dto.getRange());

        InspectBusinessProfile profile = new InspectBusinessProfile();
        profile.setId(BigDecimal.valueOf(dto.getId()));
        profile.setRange(dto.getRange());
        profile.setNote(dto.getNote());
        profile.setQtxgzlMsg(StringUtils.trimToEmpty(dto.getQtxgzlMsg()));
        profile.setHwysdlclMsg(StringUtils.trimToEmpty(dto.getHwysdlclMsg()));
        return inspectBusinessProfileMapper.updateByPrimaryKeySelective(profile);
    }

    @Override
    public void delSingleInspectBusiness(IdDTO dto) {
        /**
         *  前置校验
         */
        InspectBusinessProfile businessProfile = checkDelInspectBusinessPre(dto.getId());

        /**
         * 年度单证核查业务-删除执行者
         */
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        proxy.delInspectBusinessExecutor(dto.getId(),businessProfile.getProjectId().longValue());
    }

    @Override
    public void delBatchInspectBusiness(InspectIdsDTO dto) {
        String ids = dto.getIds();
        String[] idArr = ids.split(",");

        Long projectId = null;
        /**
         *  循环执行单笔删除前置校验
         */
        for (String idStr : idArr){
            InspectBusinessProfile businessProfile = checkDelInspectBusinessPre(Long.valueOf(idStr));
            projectId = businessProfile.getProjectId().longValue();
        }

        /**
         * 年度单证核查业务-批量删除执行者
         */
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        proxy.delBatchInspectBusinessExecutor(idArr,projectId);
    }

    @Override
    public void backSingleInspectBusiness(InspectBackSingleDTO dto) {
        /**
         * 执行前置校验
         */
        InspectProjectProfile profile = checkBackInspectBusinessPre(dto.getId());

        // 校验是否存在年度单证核查业务
        InspectBusinessProfile businessProfile = getIfExistInspectBusiness(dto.getId());

        /**
         *  生成核查任务退税数据
         *  2022-12-14  likun
         */
        InspectBackDB backDB = dailyService.generateInspectBackInfo(profile.getNsrsbh(), businessProfile.getEntryId(), TlConsUtilV2.HCLX_YEAR, dto.getId(), dto.getBackReason());
        // 执行退回的核心逻辑
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        proxy.backInspectBusinessExecutor(dto,profile.getNsrsbh(), backDB);

    }

    @Override
    public void backBatchInspectBusiness(InspectBackBatchDTO dto) {
        String ids = dto.getIds();
        String[] idArr = ids.split(",");

        // 税号，执行批量退回的时候，操作的是同一家企业
        String nsrsbh = null;

        /**
         *  循环执行单笔退回前置校验
         */
        for (String idStr : idArr){
            InspectProjectProfile profile = checkBackInspectBusinessPre(Long.valueOf(idStr));
            nsrsbh = profile.getNsrsbh();
        }

        /**
         *  执行批量退回
         */
        dto.setNsrsbh(nsrsbh);
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        proxy.backBatchInspectBusinessExecutor(idArr,dto);
    }

    @Override
    public InspectFinishPreVO getExamineBusinessPre(IdDTO dto) {
        InspectBusinessProfile profile = getIfExistInspectBusiness(dto.getId());
        InspectProjectProfile projectProfile = getIfExistInspectProject(profile.getProjectId().longValue());

        String nsrsbh = projectProfile.getNsrsbh();
        String entryId = profile.getEntryId();

        // 获取年度单证核查信息
        InspectFinishPreVO finishPreMainVO = new InspectFinishPreVO();
        BeanUtils.copyProperties(profile,finishPreMainVO);
        finishPreMainVO.setTmse(profile.getSe());
        finishPreMainVO.setSbywzl(CommonService.swywbDm2Name(finishPreMainVO.getSbywzl()));

        // 处理企业相关信息(退税计算方式、分类管理)
        Nsrxx nsrxx = commonService.getNsrxxByQybs(nsrsbh);
        // todo
        BeanUtils.copyProperties(nsrxx,finishPreMainVO);

        //审核意见
        String resultState = finishPreMainVO.getResultState();

        //如果审核意见为空，则从单证文件表中获取核查意见备注信息,以分号隔开
        if(StringUtils.isBlank(resultState)){
            //如果审核意见为空，则从单证文件表中获取核查意见备注信息,以分号隔开
            if(StringUtils.isBlank(resultState)){
                resultState = dailyService.getResultStateFromDzzs(nsrsbh,entryId);
            }
        }
        //赋值审核意见（1.0版本）
        finishPreMainVO.setResultState(resultState);
        //赋值审核意见（2.0版本）
        finishPreMainVO.setExamineNote(resultState);

        //处理出口业务数据(报关单)
        HgbgdInfo hgbgdInfo = dailyService.getHgbgdInfo(nsrsbh,nsrxx.getDjxh(),entryId);
        if (hgbgdInfo != null){
            BeanUtils.copyProperties(hgbgdInfo,finishPreMainVO);
        }

        if(profile.getRange().contains(TlConstUtil.DZLX_WLXX)){
            finishPreMainVO.setWlxxVO(yjWlxxService.getWlxx(nsrxx.getDjxh(),entryId));
            finishPreMainVO.setDjxh(nsrxx.getDjxh());
        }

        return finishPreMainVO;
    }

    @Override
    public void examineSingleInspectBusiness(InspectExamineSingleDTO singleDTO) {
        /**
         *  执行审核的前置校验
         */
        checkExamineInspectBusinessPre(singleDTO.getId());

        // 处理相关的参数，包含审核人，审核时间
        singleDTO.setExaminer(commonService.getCurrentUser().getCzryMc());
        singleDTO.setExamineTime(CommonService.getCurrentTime());

        /**
         * 执行审核
         */
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        proxy.examineInspectBusinessExecutor(singleDTO);
    }

    @Override
    public void examineBatchInspectBusiness(InspectExamineBatchDTO dto) {
        String ids = dto.getIds();
        String[] idArr = ids.split(",");

        /**
         *  循环执行单笔审核前置校验
         */
        for (String idStr : idArr){
            checkExamineInspectBusinessPre(Long.valueOf(idStr));
        }
        // 执行批量审核的核心逻辑
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        proxy.examineBatchDailyBusinessExecutor(idArr,dto);
    }

    @Override
    public void examineRevokeSingleInspectBusiness(IdDTO dto) {
        /**
         *  审核撤销前置校验
         */
        InspectBusinessProfile profile = checkExamineRevokeInspectBusinessPre(dto.getId());

        // 执行退回的核心逻辑
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        proxy.examineRevokeInspectBusinessExecutor(dto,profile);

    }

    @Override
    public List<InspectYearQueryVO> listInspectYearQuery(InspectYearQueryDTO yearQueryDTO) {
        //设置权限税务机关代码
        if(StringUtils.isBlank(yearQueryDTO.getSwjgdm())){
            yearQueryDTO.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            yearQueryDTO.setSwjgdm(TlUtils.getPreSwjgdm(yearQueryDTO.getSwjgdm()));
        }
        // 单证核查审核时，审核人设置为登陆人
        if (TlConsUtilV2.INSPECT_YEAR_QUERY_SH.equals(yearQueryDTO.getQueryType())){
            yearQueryDTO.setInspectorQuery(commonService.getCurrentUser().getCzryMc());
        }
        // 单证核查复核时，复核人设置为登陆人
        if (TlConsUtilV2.INSPECT_YEAR_QUERY_FH.equals(yearQueryDTO.getQueryType())){
            yearQueryDTO.setReviewerQuery(commonService.getCurrentUser().getCzryMc());
        }
        // 年度单证核查审核-查询列表
        List<InspectYearQueryVO> examineVOS =  inspectYearMapper.listInspectYearQuery(yearQueryDTO);

        // 修正业务笔数
        for (InspectYearQueryVO queryVO : examineVOS){
            InspectBusinessProfile businessRequest = new InspectBusinessProfile();
            businessRequest.setProjectId(BigDecimal.valueOf(queryVO.getId()));
            int ywbs = inspectBusinessProfileMapper.selectCount(businessRequest);
            if (queryVO.getYwbs().intValue() == ywbs){
                continue;
            }else {
                queryVO.setYwbs(ywbs);
                InspectProjectProfile projectProfile = new InspectProjectProfile();
                projectProfile.setId(BigDecimal.valueOf(queryVO.getId()));
                projectProfile.setYwbs(ywbs);
                inspectProjectProfileMapper.updateByPrimaryKeySelective(projectProfile);
            }
        }
        return examineVOS;
    }

    @Override
    public Long countInspectYearQuery(InspectYearQueryDTO yearQueryDTO) {
        //设置权限税务机关代码
        if(StringUtils.isBlank(yearQueryDTO.getSwjgdm())){
            yearQueryDTO.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            yearQueryDTO.setSwjgdm(TlUtils.getPreSwjgdm(yearQueryDTO.getSwjgdm()));
        }
        // 单证核查审核时，审核人设置位登陆人
        if (TlConsUtilV2.INSPECT_YEAR_QUERY_SH.equals(yearQueryDTO.getQueryType())){
            yearQueryDTO.setInspector(commonService.getCurrentUser().getCzryMc());
        }
        // 单证核查复核时，复核人设置位登陆人
        if (TlConsUtilV2.INSPECT_YEAR_QUERY_FH.equals(yearQueryDTO.getQueryType())){
            yearQueryDTO.setReviewer(commonService.getCurrentUser().getCzryMc());
        }
        return inspectYearMapper.listInspectYearQuery_Stat(yearQueryDTO);
    }

    @Override
    public void projectExamineSingle(ProjectExamineSingleDTO singleDTO) {
        /**
         * 执行前置校验
         */
        InspectProjectProfile projectProfile = checkProjectExaminePre(singleDTO.getId());

        /**
         *  执行核查完成逻辑
         */
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        singleDTO.setInspectTime(CommonService.getCurrentTime());
        singleDTO.setBalx(projectProfile.getBalx());
        proxy.projectExamineSingleExecutor(singleDTO);
    }

    @Override
    public ProjectExaminePreVO projectExaminePre(InspectIdsDTO dto) {
        String ids = dto.getIds();
        String[] idArr = ids.split(",");
        /**
         *  循环执行单笔核查完成前置校验
         */
        for (String idStr : idArr){
            checkProjectExaminePre(Long.valueOf(idStr));
        }
        // 存在核查有问题的出口业务的项目序号
        List<String> problemProjectIds = new ArrayList<>();

        // 存在整改后合格的项目序号
        List <String> backProjectIds = new ArrayList<>();

        // 是否操作单条数据
        Boolean isSingle = true;

        // 批量核查完成
        // 校验是否存在核查有问题的出口业务数据
        if (idArr.length > 1){
            isSingle = false;
        } else if (idArr.length == 1){ // 单笔核查完成
            if (existInspectExamineProblem(Long.valueOf(idArr[0]))){ // 存在有问题的业务
                problemProjectIds.add(idArr[0]);
            }else {
                if (existInspectExamineBack(Long.valueOf(idArr[0]))){ // 存在未发现问题并且有过退回记录的业务
                    backProjectIds.add(idArr[0]);
                }
            }
        }


        ProjectExaminePreVO examinePreVO = new ProjectExaminePreVO();
        // 项目结论
        String projectResult = TlConsUtilV2.PROJECT_RESULT_HG;

        // 如果是单笔操作，并且存在有问题的出口业务数据,项目结论设置为不合格，同时设置不合格的业务数和退税额
        if (isSingle  && !CollectionUtils.isEmpty(problemProjectIds)){
            // 项目结论为不合格
            projectResult = TlConsUtilV2.PROJECT_RESULT_BHG;
            // 不合格的业务数和退税额
            BigDecimal problemSe = BigDecimal.ZERO;
            Integer problemNum = 0;
            // 不合格的业务明细
            List<ProjectExaminePreVO.ExamineBusinessVO> businessVOS = new ArrayList<>();

            InspectBusinessProfile profile = new InspectBusinessProfile();
            profile.setProjectId(new BigDecimal(problemProjectIds.get(0)));
            profile.setExamineResult(TlConsUtilV2.EXAMINE_RESULT_FAILURE);
            List<InspectBusinessProfile> retList = inspectBusinessProfileMapper.select(profile);
            if (retList != null && !CollectionUtils.isEmpty(retList)){
                for (InspectBusinessProfile item : retList){
                    ProjectExaminePreVO.ExamineBusinessVO businessVO = new ProjectExaminePreVO().new ExamineBusinessVO();
                    if (item.getSe() != null){
                        problemSe = problemSe.add(item.getSe());
                    }

                    BeanUtils.copyProperties(item,businessVO);
                    businessVO.setId(item.getId().longValue());
                    businessVO.setSbywzl(CommonService.swywbDm2Name(item.getSbywzl()));
                    businessVO.setExamineResult(CommonService.examineResultCode2Name(item.getExamineResult()));
                    businessVOS.add(businessVO);
                }
                problemNum = retList.size();
            }

            examinePreVO.setProblemNum(problemNum);
            examinePreVO.setProblemSe(problemSe);
            examinePreVO.setProblemDatas(businessVOS);

            // 如果是单笔操作，并且未发现问题和有过退回记录的业务，项目结论设置为整改后合格
        } else if (isSingle  && !CollectionUtils.isEmpty(backProjectIds)){
            projectResult = TlConsUtilV2.PROJECT_RESULT_ZGHHG;
        }

        // 核查完成时间
        String inspectTime = DateUtilSelf.format(CommonService.getCurrentTime(),DateUtilSelf.cnFormat);
        examinePreVO.setProjectResult(projectResult);
        examinePreVO.setInspectTime(inspectTime);
        return examinePreVO;
    }

    @Override
    public String projectExamineBatchCheck(InspectIdsDTO dto) {
        String ids = dto.getIds();
        String[] idArr = ids.split(",");
        // 存在核查有问题的出口业务的项目序号
        List<String> problemProjectIds = new ArrayList<>();

        // 校验是否存在核查有问题的出口业务数据
        for (String idStr : idArr){
            if (existInspectExamineProblem(Long.valueOf(idStr))){
                problemProjectIds.add(idStr);
            }
        }
        if (!CollectionUtils.isEmpty(problemProjectIds)){
           return problemProjectIds.stream().collect(Collectors.joining(","));
        }
       return null;
    }

    /**
     *  年度单证核查项目是否包含有问题的业务
     * @param projectId 项目序号
     * @return  true:包含有问题的业务  false:不包含有问题的业务
     */
    public Boolean existInspectExamineProblem(Long projectId){
        InspectBusinessProfile profile = new InspectBusinessProfile();
        profile.setProjectId(BigDecimal.valueOf(projectId));
        profile.setExamineResult(TlConsUtilV2.EXAMINE_RESULT_FAILURE);
        List<InspectBusinessProfile> retList = inspectBusinessProfileMapper.select(profile);
        return retList != null && !CollectionUtils.isEmpty(retList);
    }

    /**
     *  年度单证核查项目是否包含未发现问题并且有过退回记录的业务数据
     * @param projectId 项目序号
     * @return  true:未发现问题并且有过退回记录的业务  false:不包含未发现问题并且有过退回记录的业务数据
     */
    public Boolean existInspectExamineBack(Long projectId){
        InspectBusinessProfile profile = new InspectBusinessProfile();
        profile.setProjectId(BigDecimal.valueOf(projectId));
        profile.setExamineResult(TlConsUtilV2.EXAMINE_RESULT_SUCCESS);
        profile.setBackCount(1);
        List<InspectBusinessProfile> retList = inspectBusinessProfileMapper.select(profile);
        return retList != null && !CollectionUtils.isEmpty(retList);
    }

    @Override
    public void projectExamineBatch(ProjectExamineBatchDTO batchDTO) {
        String ids = batchDTO.getIds();
        String[] idArr = ids.split(",");

        // 批量发放的参数
        List<ProjectExamineSingleDTO> examineSingleDTOS = new ArrayList<>();
        Date currentDate = CommonService.getCurrentTime();

        /**
         *  循环执行单笔核查完成前置校验，并组装批量核查完成参数
         *  如果勾选的项目存在有问题的业务，则不处理
         *  如果勾选的项目存在正常但是退回的业务数据，核查的项目结论设置为整改后合格
         */
        for (String idStr : idArr){
            InspectProjectProfile projectProfile = checkProjectExaminePre(Long.valueOf(idStr));

            String projectResult = TlConsUtilV2.PROJECT_RESULT_HG;
            // 如果存在项目下有问题的业务，则不处理
            if (existInspectExamineProblem(Long.parseLong(idStr))){
                continue;
            } else if (existInspectExamineBack(Long.parseLong(idStr))){
                projectResult = TlConsUtilV2.PROJECT_RESULT_ZGHHG;
            }

            ProjectExamineSingleDTO singleDTO = new ProjectExamineSingleDTO();
            singleDTO.setId(Long.valueOf(idStr));
            singleDTO.setProjectResult(projectResult);
            singleDTO.setInspectNote(batchDTO.getInspectNote());
            singleDTO.setInspectTime(currentDate);
            singleDTO.setBalx(projectProfile.getBalx());
            examineSingleDTOS.add(singleDTO);
        }

        /**
         *  执行批量核查完成逻辑
         */
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        proxy.projectExamineBatchExecutor(examineSingleDTOS);
    }

    @Override
    public void projectIssueSingle(ProjectIssueSingleDTO singleDTO) {
        /**
         * 执行前置校验
         */
        InspectProjectProfile projectProfile = checkProjectIssuePre(singleDTO.getId());

        // 处理相关的参数，包含发放信息、项目报告等
        singleDTO.setNsrsbh(projectProfile.getNsrsbh());
        singleDTO.setIssuer(commonService.getCurrentUser().getCzryMc());
        singleDTO.setIssueTime(CommonService.getCurrentTime());

        /**
         *  执行发放逻辑
         */
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        proxy.projectIssueSingleExecutor(singleDTO);
    }

    @Override
    public void projectIssueBatch(ProjectIssueBatchDTO batchDTO) {
        String ids = batchDTO.getIds();
        String[] idArr = ids.split(",");

        Date currentTime = CommonService.getCurrentTime(); // 当前时间
        String issuer = commonService.getCurrentUser().getCzryMc(); // 发放人为当前登录人

        // 批量发放的参数
        List<ProjectIssueSingleDTO> issueSingleDTOS = new ArrayList<>();

        /**
         *  循环执行单笔发放前置校验,并设置相关的信息，包含发放信息等
         */
        for (String idStr : idArr){
            InspectProjectProfile projectProfile = checkProjectIssuePre(Long.valueOf(idStr));
            ProjectIssueSingleDTO singleDTO = new ProjectIssueSingleDTO();
            singleDTO.setId(Long.valueOf(idStr));
            singleDTO.setNsrsbh(projectProfile.getNsrsbh());
            singleDTO.setIssuer(issuer);
            singleDTO.setIssueTime(currentTime);
            issueSingleDTOS.add(singleDTO);
        }

        /**
         *  执行批量发放逻辑
         */
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        proxy.projectIssueBatchExecutor(issueSingleDTOS);
    }

    @Override
    public void projectReviewSingle(ProjectReviewSingleDTO singleDTO) {
        /**
         *  复核完成前置校验
         */
        checkProjectReviewPre(singleDTO.getId());

        // 处理相关的参数
        Date currentTime = CommonService.getCurrentTime(); // 当前时间
        String reviewer = commonService.getCurrentUser().getCzryMc(); // 复核人为当前登录人
        singleDTO.setReviewer(reviewer);
        singleDTO.setReviewTime(currentTime);
        /**
         *  执行复核完成逻辑
         */
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        proxy.projectReviewSingleExecutor(singleDTO);
    }

    @Override
    public void projectReviewBatch(ProjectReviewBatchDTO batchDTO) {
        String ids = batchDTO.getIds();
        String[] idArr = ids.split(",");

        Date currentTime = CommonService.getCurrentTime(); // 当前时间
        String reviewer = commonService.getCurrentUser().getCzryMc(); // 复核人为当前登录人

        // 批量发放的参数
        List<ProjectReviewSingleDTO> reviewSingleDTOS = new ArrayList<>();

        /**
         *  循环执行单笔复核完成前置校验,并设置相关的信息，包含复核信息等
         */
        for (String idStr : idArr){
            checkProjectReviewPre(Long.valueOf(idStr));
            ProjectReviewSingleDTO singleDTO = new ProjectReviewSingleDTO();
            singleDTO.setId(Long.valueOf(idStr));
            singleDTO.setReviewer(reviewer);
            singleDTO.setReviewTime(currentTime);
            singleDTO.setReviewNote(batchDTO.getReviewNote());
            reviewSingleDTOS.add(singleDTO);
        }

        /**
         *  执行批量复核完成逻辑
         */
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        proxy.projectReviewBatchExecutor(reviewSingleDTOS);
    }

    @Override
    public void projectReviewBackSingle(ProjectReviewSingleDTO singleDTO) {
        /**
         *  退回前置校验
         */
        checkProjectReviewBackPre(singleDTO.getId(),singleDTO.getReviewNote());
        /**
         *  执行退回逻辑
         */
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        proxy.projectReviewBackSingleExecutor(singleDTO);

    }

    @Override
    public void projectReviewBackBatch(ProjectReviewBatchDTO batchDTO) {
        String ids = batchDTO.getIds();
        String[] idArr = ids.split(",");

        /**
         *  循环执行单笔退回校验
         */
        for (String idStr : idArr){
            checkProjectReviewBackPre(Long.valueOf(idStr),batchDTO.getReviewNote());
        }

        /**
         *  执行批量退回逻辑
         */
        InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
        proxy.projectReviewBackBatchExecutor(idArr,batchDTO.getReviewNote());
    }

    @Override
    public FileViewPdfVO projectFileView(ProjectFileViewDTO dto) {
        return  fileService.getStoreFileUrl(dto.getType(),dto.getId());
    }

    @Override
    public void projectApproveDownload(HttpServletResponse response) throws IOException {
        String filename =("年度单证核查立项导入模板");
        LinkedHashMap<String, String> keyMap = new LinkedHashMap<>();

        String sheetName="sheet1";
        String templateName="InspectYearTemplate.xls";

        String templatePath = "template" + File.separator + templateName ;
        ClassPathResource resource = new ClassPathResource(templatePath);
        InputStream stream = resource.getInputStream();

        // 设置调用的方法名
        Map<String, String> methodMap = new HashMap<String, String>();
        // 方法可以在JxlExcelUtils定义，会根据名字进行调用，可以用来处理一些数据，如decode之类的功能
        JxlExcelUtil jxlExcelUtil = new JxlExcelUtil();
        ServletOutputStream out = response.getOutputStream();
        try {
            jxlExcelUtil.getTemplateExcelStream(response, out,stream, filename, sheetName,keyMap,
                    new ArrayList<>(), methodMap);
        } catch (Exception e) {
            logger.error("导出模板发生异常",e);
            response.setContentType("text/html");
            out.print(new String(getJsCallback("", "导出模板发生异常")
                    .getBytes(StandardCharsets.UTF_8),"iso8859-1"));
            out.flush();
            out.close();
        }
    }

    @Override
    public List <ProjectBusinessAddVO> projectImportExcel(InputStream in) {
        try {
            //调用excel通用导入方法，获取excel转化后的Java对象列表数据
            List<ProjectExcelOriginalDTO> originalDTOS = TlExcelService.getDataFromExcel(in,ProjectExcelOriginalDTO.class);
            if (CollectionUtils.isEmpty(originalDTOS)){
                throw new BusinessException(ResultCode.EXCEL_IMPORT_ISEMPTY);
            }
            // 立项年度，当前年度的上一年
            String year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR) - 1);

            // 生成项目和业务数据的dto列表
            List<ProjectBusinessAddDTO> projectBusinessAddDTOS = new ArrayList<>();

            /**
             *  循环进行前置校验
             *  是否存在重复的税号
             */
            Map nsrsbhRepeatMap = new HashMap(); // 已经存在的纳税人识别号
            for (ProjectExcelOriginalDTO originalDTO : originalDTOS){
                if (nsrsbhRepeatMap.containsKey(originalDTO.getNsrsbh())){
                    throw new BusinessException(String.format("excel中已经存在%s的行数据，不能重复，请检查",originalDTO.getNsrsbh()));
                }
                Nsrxx nsrxx = commonService.getNsrxxByQybs(originalDTO.getNsrsbh());
                ProjectBusinessAddDTO businessAddDTO = new ProjectBusinessAddDTO();
                BeanUtils.copyProperties(originalDTO,businessAddDTO);
                businessAddDTO.setYear(year);
                // 设置企业规模
                String qygm = getQygmByDjxh(nsrxx.getDjxh());
                businessAddDTO.setQygm(qygm);

                // 处理意向商品代码
                String spdm = originalDTO.getSpdm();
                List<HgspVO> spdmxx = new ArrayList<>();
                if (StringUtils.isNotBlank(spdm)){
                    //中文逗号转换为英文逗号
                    spdm = spdm.replace("，", ",");
                    //全角转半角
                    spdm = SnippetUtils.transferFullPart(spdm);
                    String[] spdmArr = spdm.split(",");
                    for (String item : spdmArr){
                        HgspVO hgspVO = new HgspVO();
                        hgspVO.setSpdm(item);
                        spdmxx.add(hgspVO);
                    }
                }

                // 处理敏感贸易国
                String mygjdq = originalDTO.getMygjdq();
                List<GbxxVO> mygjdqxx = new ArrayList<>();
                if (StringUtils.isNotBlank(mygjdq)){
                    //中文逗号转换为英文逗号
                    mygjdq = mygjdq.replace("，", ",");
                    //全角转半角
                    mygjdq = SnippetUtils.transferFullPart(mygjdq);
                    String[] mygjdqrr = mygjdq.split(",");
                    for (String item : mygjdqrr){
                        GbxxVO gbxxVO = new GbxxVO();
                        gbxxVO.setGbCode(item);
                        gbxxVO.setGbName(item);
                        mygjdqxx.add(gbxxVO);
                    }
                }

                // 处理业务抽查比例，使用用户导入excel中的值
                BigDecimal ywccbl = originalDTO.getYwccbl();
                List<YwccblVO> ywccblVOS = new ArrayList<>();
                YwccblVO ywccblVO = new YwccblVO();
                ywccblVO.setXh(1);
                ywccblVO.setRange("1-100000");
                ywccblVO.setYwccbl(ywccbl);
                ywccblVOS.add(ywccblVO);

                businessAddDTO.setSpdmxx(spdmxx);
                businessAddDTO.setMygjdqxx(mygjdqxx);
                businessAddDTO.setYwccblxx(ywccblVOS);

                /**
                 * 抽取业务数据前置校验
                 */
                checkAddProjectBusinessBefore(businessAddDTO, nsrxx);
                nsrsbhRepeatMap.put(originalDTO.getNsrsbh(),originalDTO.getNsrsbh());
                projectBusinessAddDTOS.add(businessAddDTO);
            }

            //  批量处理excel的对象
            List<ProjectExcelCollectDTO> excelCollectDTOS = new ArrayList<>();

            /**
             *  循环处理处理导入的excel业务数据,组装成导入excel转换对象
             */
            for (ProjectBusinessAddDTO businessAddDTO : projectBusinessAddDTOS){
                // 导入excel转换对象
                ProjectExcelCollectDTO excelCollectDTO = new ProjectExcelCollectDTO();
                Nsrxx nsrxx = commonService.getNsrxxByQybs(businessAddDTO.getNsrsbh());

                // 核查汇总数据
                InspectSummaryProfile summaryProfile = new InspectSummaryProfile();

                // 抽取年度单证核查业务数据(重要逻辑)
                List<InspectBusinessCollect>  businessCollects = collectInspectBusiness(businessAddDTO,nsrxx,summaryProfile);
                if (CollectionUtils.isEmpty(businessCollects)) {
                    throw new BusinessException(String.format("%s在立项年度%s未抽取到业务数据。",businessAddDTO.getNsrsbh(),year));
                }
                /**
                 * 抽取业务数据后置校验
                 */
                // 生产企业标识
                boolean scqyCheck = TlConstUtil.JSMODE_SC_CODE.equals(nsrxx.getTsjsfs());
                checkAddProjectBusinessAfter(businessAddDTO.getNsrsbh(),businessCollects, scqyCheck, businessAddDTO.getRange());

                excelCollectDTO.setNsrxx(nsrxx);
                excelCollectDTO.setBusinessAddDTO(businessAddDTO);
                excelCollectDTO.setBusinessCollectList(businessCollects);
                excelCollectDTO.setSummary(summaryProfile);
                excelCollectDTOS.add(excelCollectDTO);
            }

            if (CollectionUtils.isEmpty(excelCollectDTOS)){
                throw new BusinessException("导入的业务数据为空");
            }
            //  批量执行执行新增项目以及项目业务
            InspectYearServiceImpl proxy= (InspectYearServiceImpl) AopContext.currentProxy();
            return proxy.addProjectAndBusinessBatchExecutor(excelCollectDTOS);
        }catch (TlBusinessException e){
            logger.error("年度单证核查项目导入excel出错-code-{}-msg={}", e.getCode(),e.getMsg());
            throw e;
        }catch (BusinessException e){
            logger.error("年度单证核查项目导入excel出错-code-{}-msg={}", e.getCode(),e.getMsg());
            throw e;
        }catch (Exception e){
            logger.error("年度单证核查项目导入excel出错-{}", e);
            throw new BusinessException("导入excel出错");
        }
    }

    @Override
    public List<HgspVO> listHgsp(SpdmDTO spdmDTO) {
        // 获取局端bjts同户名前缀
        String dbUserBjts = appProperties.getDbUserBjts();
        return inspectYearMapper.listHgsp(spdmDTO.getSpdm(), dbUserBjts);
    }

    @Override
    public GbxxVO getGbxx(GbxxDTO gbxxDTO) {
        return inspectYearMapper.getGbInfo(gbxxDTO.getGbxx());
    }

    @Override
    public List<InspectConfigureVO> listConfigure() {
        List<InspectConfigureVO> inspectConfigureVOS = new ArrayList<>();

        // 根据税务机关获取参数配置信息
        String swjgdm = commonService.getCurrentUser().getSwjgDm();
        Example example = new Example(InspectConfigureProfile.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("swjgdm", swjgdm);
        example.setOrderByClause("CONFIG_TYPE");
        List<InspectConfigureProfile> profiles = configureProfileMapper.selectByExample(example);
        if (!CollectionUtils.isEmpty(profiles)){
            for (InspectConfigureProfile item : profiles){
                InspectConfigureVO configureVO = new InspectConfigureVO();
                String configType = item.getConfigType();
                String configValue = item.getConfigValue();
                configureVO.setId(item.getId().longValue());
                configureVO.setConfigType(configType);
                configureVO.setConfigTypeName(CommonService.configCode2Name(configType));
                //  出口业务抽查比例
                if (TlConsUtilV2.INSPECT_CONFIG_CKYWCCBL.equals(configType)){
                    if (StringUtils.isNotBlank(configValue)){
                        List<YwccblVO> ywccblVOS = GsonUtils.getDefaultGson().fromJson(configValue,new TypeToken<List<YwccblVO>>(){}.getType());
                        configureVO.setConfigValue(ywccblVOS);
                    }
                } else if (TlConsUtilV2.INSPECT_CONFIG_ZDYWCCS.equals(configType)){ // 最大抽查业务数
                    if (StringUtils.isNotBlank(configValue)){
                        configureVO.setConfigValue(new BigDecimal(configValue).longValue());
                    }
                } else if (TlConsUtilV2.INSPECT_CONFIG_SPDM.equals(configType)){ // 意向商品代码
                    if (StringUtils.isNotBlank(configValue)){
                        List<HgspVO> hgspVOS = GsonUtils.getDefaultGson().fromJson(configValue,new TypeToken<List<HgspVO>>(){}.getType());
                        configureVO.setConfigValue(hgspVOS);
                    }
                } else if (TlConsUtilV2.INSPECT_CONFIG_MYJDQMZ.equals(configType)){ // 敏感贸易国
                    if (StringUtils.isNotBlank(configValue)){
                        List<GbxxVO> gbxxVOS = GsonUtils.getDefaultGson().fromJson(configValue,new TypeToken<List<GbxxVO>>(){}.getType());
                        configureVO.setConfigValue(gbxxVOS);
                    }
                }else if (TlConsUtilV2.INSPECT_CONFIG_FOBQD.equals(configType)){
                    if (StringUtils.isNotBlank(configValue)){
                        configureVO.setConfigValue(new BigDecimal(configValue));
                    }
                }
                inspectConfigureVOS.add(configureVO);
            }
        } else {
            //  出口业务抽查比例
            InspectConfigureVO configureCkywccblVO = new InspectConfigureVO();
            configureCkywccblVO.setConfigType(TlConsUtilV2.INSPECT_CONFIG_CKYWCCBL);
            configureCkywccblVO.setConfigTypeName(CommonService.configCode2Name(TlConsUtilV2.INSPECT_CONFIG_CKYWCCBL));
            configureCkywccblVO.setConfigValue(listDefaultYwccbl());
            inspectConfigureVOS.add(configureCkywccblVO);

            //  最大业务抽查数
            InspectConfigureVO configureZdywccsVO = new InspectConfigureVO();
            configureZdywccsVO.setConfigType(TlConsUtilV2.INSPECT_CONFIG_ZDYWCCS);
            configureZdywccsVO.setConfigTypeName(CommonService.configCode2Name(TlConsUtilV2.INSPECT_CONFIG_ZDYWCCS));
            configureZdywccsVO.setConfigValue(appProperties.getMaxYwbsCollect());
            inspectConfigureVOS.add(configureZdywccsVO);

            //  fob价起点
            InspectConfigureVO configureFobqdVO = new InspectConfigureVO();
            configureFobqdVO.setConfigType(TlConsUtilV2.INSPECT_CONFIG_FOBQD);
            configureFobqdVO.setConfigTypeName(CommonService.configCode2Name(TlConsUtilV2.INSPECT_CONFIG_FOBQD));
            configureFobqdVO.setConfigValue(appProperties.getFobqd());
            inspectConfigureVOS.add(configureFobqdVO);

            //  意向商品代码
            InspectConfigureVO configureSpdmVO = new InspectConfigureVO();
            configureSpdmVO.setConfigType(TlConsUtilV2.INSPECT_CONFIG_SPDM);
            configureSpdmVO.setConfigTypeName(CommonService.configCode2Name(TlConsUtilV2.INSPECT_CONFIG_SPDM));
            configureSpdmVO.setConfigValue(new ArrayList<>());
            inspectConfigureVOS.add(configureSpdmVO);

            //  敏感贸易国家及地区
            InspectConfigureVO configureMyjdqmzVO = new InspectConfigureVO();
            configureMyjdqmzVO.setConfigType(TlConsUtilV2.INSPECT_CONFIG_MYJDQMZ);
            configureMyjdqmzVO.setConfigTypeName(CommonService.configCode2Name(TlConsUtilV2.INSPECT_CONFIG_MYJDQMZ));
            configureMyjdqmzVO.setConfigValue(new ArrayList<>());
            inspectConfigureVOS.add(configureMyjdqmzVO);
        }
        return inspectConfigureVOS;
    }

    @Override
    public void saveConfigure(InspectConfigureDTO dto) {
        List<InspectConfigureDTO.ConfigrueDTO> configrueDTOS = dto.getConfigData();
        Date currentDate = CommonService.getCurrentTime();
        for (InspectConfigureDTO.ConfigrueDTO configrueDTO : configrueDTOS){
            if (configrueDTO == null){
                continue;
            }
            Long id = configrueDTO.getId();
            String configType = configrueDTO.getConfigType();
            Object configValueDTO = configrueDTO.getConfigValue();
            String configValue = null;

            if (TlConsUtilV2.INSPECT_CONFIG_CKYWCCBL.equals(configType)){
                if (configValueDTO instanceof List ){
                    List<YwccblVO> ywccblVOS = (List<YwccblVO>)configValueDTO;
                    configValue =  GsonUtils.getDefaultGson().toJson(ywccblVOS);
                }
            } else  if (TlConsUtilV2.INSPECT_CONFIG_ZDYWCCS.equals(configType)){
                configValue = configValueDTO.toString();
            }else  if (TlConsUtilV2.INSPECT_CONFIG_SPDM.equals(configType)){
                if (configValueDTO instanceof List ){
                    List<HgspVO> hgspVOS = (List<HgspVO>)configValueDTO;
                    configValue =  GsonUtils.getDefaultGson().toJson(hgspVOS);
                }
            }else  if (TlConsUtilV2.INSPECT_CONFIG_MYJDQMZ.equals(configType)){
                if (configValueDTO instanceof List ){
                    List<GbxxDTO> gbxxDTOS = (List<GbxxDTO>)configValueDTO;
                    configValue =  GsonUtils.getDefaultGson().toJson(gbxxDTOS);
                }
            }else  if (TlConsUtilV2.INSPECT_CONFIG_FOBQD.equals(configType)){
                configValue = configValueDTO.toString();
            }
            InspectConfigureProfile profile = new InspectConfigureProfile();
            profile.setSwjgdm( commonService.getCurrentUser().getSwjgDm());
            profile.setConfigType(configType);
            profile.setConfigValue(configValue);
            if (id == null){
                profile.setId(BigDecimal.valueOf(tpCommonService.nextVal(TlConstUtil.TABLE_INSPECT_CONFIGURE)));
                profile.setCjsj(currentDate);
                configureProfileMapper.insertSelective(profile);
            } else {
                profile.setId(BigDecimal.valueOf(id));
                profile.setXgsj(currentDate);
                configureProfileMapper.updateByPrimaryKeySelective(profile);
            }
        }
    }

    @Override
    public List<StatInspectYearVO> statInspectYear(InspectTjndV2DTO dto) throws ParseException {
        List<StatInspectYearVO> inspectYearVOS = new ArrayList<>();
        //获取税务机关代码
        String sjSwjgDm = dto.getSwjgdm();
        // 统计年度
        String tjnd = dto.getTjnd();
        // 根据统计年度计算出统计开始时间和截止时间
        Date timeStart = DateUtils.parseDate(tjnd + "-01-01",DateUtilSelf.standard);
        Date timeEnd = DateUtils.parseDate(tjnd + "-12-31",DateUtilSelf.standard);

        // 根据税务机关代码，查询下述的所有税务机关列表
        List<SwjgInfo> swjgInfos = commonMapper.selectSwjgBySjDm(sjSwjgDm);
        if(CollectionUtils.isEmpty(swjgInfos)){
            // 最末级的税务机关代码
            swjgInfos = new ArrayList<>();
            SwjgInfo swjgInfo = commonMapper.selectSwjgBySwjgdm(sjSwjgDm);
            swjgInfos.add(swjgInfo);
        }

        if(CollectionUtils.isEmpty(swjgInfos)){
            return null;
        }
        // 获取局端bjts同户名前缀
        String dbUserBjts = appProperties.getDbUserBjts();
        //  局端tssh用户前缀
        String dbUserTssh = appProperties.getDbUserTssh();
        // 按税务机关循环处理
        swjgInfos.stream().forEach(swjgInfo -> {
            StatInspectYearVO inspectYearVO = new StatInspectYearVO();

            String swjgdm = swjgInfo.getSwjgDm();
            String qxdm = TlUtils.getPreSwjgdm(swjgdm);
            // 根据税务机关代码从tl_tssh.ckts_lc_sbxx获取总申报户数
            int zsbHs = inspectYearMapper.countAllSbHs(qxdm,timeStart,timeEnd, dbUserTssh);
            // 获取某个权限税务机关下的单证备案登记户数
            int szhDjhs = inspectMapper.countDjhsBySwjgdm(qxdm,timeStart,timeEnd, dbUserTssh).intValue();

            // 统计项目相关信息
            StatInspectYearVO project = inspectYearMapper.statInspectProject(qxdm,timeStart,timeEnd);
            BeanUtils.copyProperties(project,inspectYearVO);

            // 统计项目下业务信息
            StatInspectYearVO business = inspectYearMapper.statInspectBusiness(qxdm,timeStart,timeEnd);
            inspectYearVO.setYwzbsCcqk(business.getYwzbsCcqk());
            inspectYearVO.setHctgbsCcqk(business.getHctgbsCcqk());
            inspectYearVO.setZghtgbsCcqk(business.getZghtgbsCcqk());
            inspectYearVO.setBhgywbsCcqk(business.getBhgywbsCcqk());

            // 处理总抽查率 (抽查企业合计/申报总户数 *100)
            BigDecimal zcclv = null;
            if (zsbHs > 0){
                zcclv = new BigDecimal(project.getHjCchs()).divide(new BigDecimal(zsbHs),2, RoundingMode.HALF_UP).multiply(Hundred);
            }

            // 单证备案企业合格率(合格企业户数/抽查企业合计*100)
            BigDecimal hglv = null;
            if (project.getHjCchs() > 0){
                hglv = new BigDecimal(project.getHjHghs()).divide(new BigDecimal(project.getHjCchs()),2, RoundingMode.HALF_UP).multiply(Hundred);
            }
            inspectYearVO.setSwjgdm(swjgdm);
            inspectYearVO.setSwjgmc(swjgInfo.getSwjgJc());
            inspectYearVO.setZsbHs(zsbHs);
            inspectYearVO.setSzhDjhs(szhDjhs);
            inspectYearVO.setZcclv(zcclv);
            inspectYearVO.setHglv(hglv);
            inspectYearVOS.add(inspectYearVO);
        });
        /**
         * 缓存登录人所属税务机关代码下的各地区单证备案情况统计信息,有效期2小时
         * 原因：查询数据库牵涉到金三，统计时间会比较长。在导出excel的时候，需要再次查询数据库，由于前端没有等待框效果，用户可能多次点击导出，增加服务器的压力，造成一些未知的错误。
         * 解决方案：采用redis缓存的方式，把查询的结果缓存起来，供导出excel的时候使用
         */
        RedisCacheManager.intance().getCache(TlConstUtil.CACHE_INSPECT_YEAR_STAT,7200).putObject(new Gson().toJson(dto), inspectYearVOS,new TypeToken<List<StatInspectYearVO>>(){}.getType());
        return inspectYearVOS;
    }

    @Override
    @Deprecated
    public List<StatInspectSpreadVO> statInspectSpread(InspectTjnyV2DTO dto) throws ParseException {
        List<StatInspectSpreadVO> inspectSpreadVOS = new ArrayList<>();
        //获取税务机关代码
        String sjSwjgDm = dto.getSwjgdm();
        // 统计年月 (yyyy-MM)
        String tjnyStartStr = dto.getTjnyStart();
        String tjnyEndStr = dto.getTjnyEnd();

        // 根据统计年度计算出统计开始时间和截止时间
        Date tjnyStart = DateUtils.parseDate(DateUtilSelf.getFirstday(tjnyStartStr),DateUtilSelf.standard);
        Date tjnyEnd = DateUtils.parseDate(DateUtilSelf.getLastday(tjnyEndStr),DateUtilSelf.standard);

        // 根据税务机关代码，查询下述的所有税务机关列表
        List<SwjgInfo> swjgInfos = commonMapper.selectSwjgBySjDm(sjSwjgDm);
        if(CollectionUtils.isEmpty(swjgInfos)){
            // 最末级的税务机关代码
            swjgInfos = new ArrayList<>();
            SwjgInfo swjgInfo = commonMapper.selectSwjgBySwjgdm(sjSwjgDm);
            swjgInfos.add(swjgInfo);
        }

        if(CollectionUtils.isEmpty(swjgInfos)){
            return null;
        }

        // 获取2021年的时间，用于统计2021年的活跃户数
        Date timeStart2021 = DateUtils.parseDate("2022-01-01",DateUtilSelf.standard);
        Date timeEnd2021 = DateUtils.parseDate("2022-12-31",DateUtilSelf.standard);
        // 获取局端bjts同户名前缀
        String dbUserBjts = appProperties.getDbUserBjts();
        //  局端tssh用户前缀
        String dbUserTssh = appProperties.getDbUserTssh();
        // 按税务机关循环处理
        swjgInfos.stream().forEach(swjgInfo -> {
            String swjgdm = swjgInfo.getSwjgDm();
            String qxdm = TlUtils.getPreSwjgdm(swjgdm);
            // 1、2022年度出口企业数
            // 根据税务机关代码从tl_tssh.ckts_lc_sbxx获取总申报户数
            Integer ckqyhsSnd =  (Integer) sndHs2021Map.get(swjgdm);
            if (ckqyhsSnd == null){
                 ckqyhsSnd = inspectYearMapper.countAllSbHs(qxdm,timeStart2021,timeEnd2021, dbUserTssh);
                 sndHs2021Map.put(swjgdm,ckqyhsSnd);
            }

            /**
             *  2、总开通户数
             */
            Integer szhDjhsZs = inspectMapper.countDjhsBySwjgdm(qxdm,null,null, dbUserTssh).intValue();

            /**
             * 3、总开通比例 3=2/1
             */
            BigDecimal ktbl21 = null;
            if (ckqyhsSnd > 0){
                ktbl21 = new BigDecimal(szhDjhsZs).divide(new BigDecimal(ckqyhsSnd),4, RoundingMode.HALF_UP).multiply(Hundred);
            }
            if (ktbl21 != null){
                if (ktbl21.compareTo(new BigDecimal(100)) > 0){
                    ktbl21 = new BigDecimal(100);
                }
            }

            /**
             * 4、已备案户数
             */
            Integer ybaHs = inspectYearMapper.statYbaZhs(qxdm,null,null, dbUserBjts);

            /**
             * 5、已备案户与总开通户占比 5=4/2
             */
            BigDecimal ktbl42 = null;
            if (szhDjhsZs > 0){
                ktbl42 = new BigDecimal(ybaHs).divide(new BigDecimal(szhDjhsZs),4, RoundingMode.HALF_UP).multiply(Hundred);
            }
            if (ktbl42 != null){
                if (ktbl42.compareTo(new BigDecimal(100)) > 0){
                    ktbl42 = new BigDecimal(100);
                }
            }

            /**
             *  6、统计期内开通户数
             *  获取某个权限税务机关下的单证备案登记户数(统计年月区间内)
             */
            Integer szhDjhs = inspectMapper.countDjhsBySwjgdm(qxdm,tjnyStart,tjnyEnd, dbUserTssh).intValue();

            // 	7、总申报批次数
            StatLcxxSimpleVO lcxxSimpleVO = inspectYearMapper.statLcxxSimple(qxdm,tjnyStart,tjnyEnd, dbUserTssh);
            Integer sbpcZs = lcxxSimpleVO.getSbpcs();

            // 获取备案批次数信息(申报日期大于等于企业开通日期当前月第一天)
            StatRecordInfoVO pcsVO =  inspectYearMapper.statRecordPcs(qxdm,tjnyStart,tjnyEnd, dbUserBjts);

            // 获取备案业务笔数信息(申报日期大于等于企业开通日期当前月第一天)
            StatRecordInfoVO ywbsVO =  inspectYearMapper.statRecordYwbs(qxdm,tjnyStart,tjnyEnd, dbUserBjts);

            // 8、待备案批次数
            Integer dbaPcs = pcsVO.getBaRwpcs();

            // 9、已备案批次数
            Integer ybaPcs = pcsVO.getBaWcpcs();

            /**
             * 10、已备案与总申报批次占比 10=9/7
             */
            BigDecimal babl97 = null;
            if (sbpcZs > 0){
                babl97 = new BigDecimal(ybaPcs).divide(new BigDecimal(sbpcZs),4, RoundingMode.HALF_UP).multiply(Hundred);
            }
            if (babl97 != null){
                if (babl97.compareTo(new BigDecimal(100)) > 0){
                    babl97 = new BigDecimal(100);
                }
            }

            /**
             * 11、已备案与待备案批次占比 11=9/8
             */
            BigDecimal babl98 = null;
            if (dbaPcs > 0){
                babl98 = new BigDecimal(ybaPcs).divide(new BigDecimal(dbaPcs),4, RoundingMode.HALF_UP).multiply(Hundred);
            }
            if (babl98 != null){
                if (babl98.compareTo(new BigDecimal(100)) > 0){
                    babl98 = new BigDecimal(100);
                }
            }

            // 12、待备案业务数
            Integer dbaYws = ywbsVO.getBaCkyws();

            // 13、已备案业务数
            Integer ybaYws = ywbsVO.getBaWcyws();

            //14、已备案业务占比 14=13/12
            BigDecimal ybaYwZb = null;
            if (dbaYws > 0){
                ybaYwZb = new BigDecimal(ybaYws).divide(new BigDecimal(dbaYws),4, RoundingMode.HALF_UP).multiply(Hundred);
            }
            if (ybaYwZb != null){
                if (ybaYwZb.compareTo(new BigDecimal(100)) > 0){
                    ybaYwZb = new BigDecimal(100);
                }
            }

            // 获取备案退免税额信息(申报日期大于等于企业开通日期当前月第一天)
            StatRecordInfoVO seVO =  inspectYearMapper.statRecordSe(qxdm,tjnyStart,tjnyEnd, dbUserBjts);

            // 15、申报退免税额
            BigDecimal sbTmse = lcxxSimpleVO.getSbtmse();

            // 16、待备案退免税额
            BigDecimal dbaTmse = seVO.getBaRwse();

            // 17、已备案退免税额
            BigDecimal ybaTmse = seVO.getBaWcse();

            // 18、已备案与总申报退免税额占比 18=17/15
            BigDecimal tmseZb1715 = null;
            if (sbTmse.compareTo(BigDecimal.ZERO) != 0){
                tmseZb1715 = ybaTmse.divide(sbTmse,4, RoundingMode.HALF_UP).multiply(Hundred);
            }
            if (tmseZb1715 != null){
                if (tmseZb1715.compareTo(new BigDecimal(100)) > 0){
                    tmseZb1715 = new BigDecimal(100);
                }
            }

            // 19、已备案与待备案退免税额占比 19=17/16
            BigDecimal tmseZb1716 = null;
            if (dbaTmse.compareTo(BigDecimal.ZERO) != 0){
                tmseZb1716 = ybaTmse.divide(dbaTmse,4, RoundingMode.HALF_UP).multiply(Hundred);
            }
            if (tmseZb1716 != null){
                if (tmseZb1716.compareTo(new BigDecimal(100)) > 0){
                    tmseZb1716 = new BigDecimal(100);
                }
            }

            // 20、获取单证份数
            Integer baDzfs = seVO.getDzfs();

            StatInspectSpreadVO inspectSpreadVO = new StatInspectSpreadVO();
            inspectSpreadVO.setSwjgdm(swjgdm);
            inspectSpreadVO.setDistrict(swjgInfo.getSwjgSx());
            inspectSpreadVO.setCkqyhsSnd(ckqyhsSnd);
            inspectSpreadVO.setSzhDjhsZs(szhDjhsZs);
            inspectSpreadVO.setKtbl21(ktbl21);
            inspectSpreadVO.setYbaHs(ybaHs);
            inspectSpreadVO.setKtbl42(ktbl42);
            inspectSpreadVO.setSzhDjhs(szhDjhs);
            inspectSpreadVO.setSbpcZs(sbpcZs);
            inspectSpreadVO.setDbaPcs(dbaPcs);
            inspectSpreadVO.setYbaPcs(ybaPcs);
            inspectSpreadVO.setBabl97(babl97);
            inspectSpreadVO.setBabl98(babl98);
            inspectSpreadVO.setDbaYws(dbaYws);
            inspectSpreadVO.setYbaYws(ybaYws);
            inspectSpreadVO.setYbaYwZb(ybaYwZb);
            inspectSpreadVO.setSbTmse(sbTmse);
            inspectSpreadVO.setDbaTmse(dbaTmse);
            inspectSpreadVO.setYbaTmse(ybaTmse);
            inspectSpreadVO.setTmseZb1715(tmseZb1715);
            inspectSpreadVO.setTmseZb1716(tmseZb1716);
            inspectSpreadVO.setBaDzfs(baDzfs);
            inspectSpreadVOS.add(inspectSpreadVO);
        });

        /**
         * 加入合计信息
         */
        addInspectSpreadTotal(inspectSpreadVOS);

        /**
         * 缓存登录人所属税务机关代码下的各地区单证备案情况统计信息,有效期2小时
         * 原因：查询数据库牵涉到金三，统计时间会比较长。在导出excel的时候，需要再次查询数据库，由于前端没有等待框效果，用户可能多次点击导出，增加服务器的压力，造成一些未知的错误。
         * 解决方案：采用redis缓存的方式，把查询的结果缓存起来，供导出excel的时候使用
         */
        RedisCacheManager.intance().getCache(TlConstUtil.CACHE_SPREAD_STAT,7200).putObject(new Gson().toJson(dto), inspectSpreadVOS,new TypeToken<List<StatInspectSpreadVO>>(){}.getType());
        return inspectSpreadVOS;
    }

    @Override
    public List<StatInspectOutcomeVO> statInspectOutcome(InspectStatSbqDTO dto) throws ParseException {
        // 税务机关代码
        String swjgdm = dto.getSwjgdm();
        // 权限税务机关
        String qxdm = TlUtils.getPreSwjgdm(swjgdm);
        // 根据税务机关前几位分组的税务机关长度
        int preLengthGroupSwjgdm = getPreLengthGroupSwjgdm(qxdm);
        // 获取下级税务机关信息，不存在时获取本身税务机关信息
        List<SwjgInfo> swjgInfos = getSwjgInfoChildren(swjgdm);
        //  局端tssh用户前缀
        String dbUserTssh = appProperties.getDbUserTssh();
        /**
         * 上年活跃户数(当前未注销,上年申报过免抵退、免退税业务)
         *  由于该值针对某个权限税务机关是个固定的值，没必要每次从库中查询，这里放在缓存中
         */
        List<StatInspectOutcomeVO> snhyhsOutcomeList =  (List<StatInspectOutcomeVO>) snhyhsMap.get(qxdm);
        if (snhyhsOutcomeList == null || CollectionUtils.isEmpty(snhyhsOutcomeList)){
            snhyhsOutcomeList = inspectYearMapper.getSnhyhsOutcome(qxdm,preLengthGroupSwjgdm, dbUserTssh);
            if (!CollectionUtils.isEmpty(snhyhsOutcomeList)) {
                snhyhsMap.put(qxdm,snhyhsOutcomeList);
            }
        }

        /**
         * 开通备案户数
         */
        List<StatInspectOutcomeVO> ktbahsOutcomeList =  inspectYearMapper.getKtbahsOutcome(qxdm,preLengthGroupSwjgdm, dbUserTssh);

        /**
         * 备案情况(本年新增备案情况、累计备案情况)
         */
        List<StatInspectOutcomeVO> baqkOutcomeList =  inspectYearMapper.getBaqkOutcome(qxdm,preLengthGroupSwjgdm, dbUserTssh);

        // 返回列表
        List<StatInspectOutcomeVO> retList = new ArrayList<>();
        for (SwjgInfo swjgInfo : swjgInfos) {
            StatInspectOutcomeVO inspectOutcomeVO = new StatInspectOutcomeVO();
            inspectOutcomeVO.setSwjgdm(swjgInfo.getSwjgDm());
            inspectOutcomeVO.setDistrict(swjgInfo.getSwjgSx());
            // 处理上年活跃户数
            if (!CollectionUtils.isEmpty(snhyhsOutcomeList)) {
                StatInspectOutcomeVO snhyhsVO = snhyhsOutcomeList.stream().filter((item) -> item.getQxdm().equals(swjgInfo.getQxdm())).findFirst().orElse(null);
                if (snhyhsVO != null) {
                    TlBeanUtils.copyPropertiesIgnoreNull(snhyhsVO, inspectOutcomeVO);
                }
            }

            // 处理开通备案户数
            if (!CollectionUtils.isEmpty(ktbahsOutcomeList)) {
                StatInspectOutcomeVO ktbahsVO = ktbahsOutcomeList.stream().filter((item) -> item.getQxdm().equals(swjgInfo.getQxdm())).findFirst().orElse(null);
                if (ktbahsVO != null) {
                    TlBeanUtils.copyPropertiesIgnoreNull(ktbahsVO, inspectOutcomeVO);
                }
            }

            // 处理备案情况(本年新增备案情况、累计备案情况)
            if (!CollectionUtils.isEmpty(baqkOutcomeList)) {
                StatInspectOutcomeVO baqkVO = baqkOutcomeList.stream().filter((item) -> item.getQxdm().equals(swjgInfo.getQxdm())).findFirst().orElse(null);
                if (baqkVO != null) {
                    TlBeanUtils.copyPropertiesIgnoreNull(baqkVO, inspectOutcomeVO);
                }
            }
            // 如果为空转为零
            transferInspectOutcomeNullToZero(inspectOutcomeVO);
            retList.add(inspectOutcomeVO);
        }
        /**
         *  加入合计
         */
        addInspectOutcomeTotal(retList);
        /**
         * 缓存登录人所属税务机关代码下的各地区备案单证数字化成果统计信息,有效期2小时
         * 原因：统计时间会比较长。在导出excel的时候，需要再次查询数据库，由于前端没有等待框效果，用户可能多次点击导出，增加服务器的压力，造成一些未知的错误。
         * 解决方案：采用redis缓存的方式，把查询的结果缓存起来，供导出excel的时候使用
         */
        RedisCacheManager.intance().getCache(TlConstUtil.CACHE_OUTCOME_STAT,7200).putObject(new Gson().toJson(dto), retList,new TypeToken<List<StatInspectOutcomeVO>>(){}.getType());
        return retList;
    }

    @Override
    public List<StatInspectAnalysisVO> statInspectAnalysis(InspectStatSbqDTO dto) throws ParseException {
        // 税务机关代码
        String swjgdm = dto.getSwjgdm();
        // 申报期起
        String sbqq = dto.getSbqq();
        // 申报期止
        String sbqz = dto.getSbqz();
        if (StringUtils.isBlank(sbqq) || StringUtils.isBlank(sbqz)) {
            throw new BusinessException("申报期起止不能为空");
        }

        // 根据统计年度计算出统计开始时间和截止时间
        Date sbqqDate = DateUtils.parseDate(DateUtilSelf.getFirstday(sbqq),DateUtilSelf.standard);
        Date sbqzDate = DateUtils.parseDate(DateUtilSelf.getLastday(sbqz),DateUtilSelf.standard);

        // 权限税务机关
        String qxdm = TlUtils.getPreSwjgdm(swjgdm);
        // 根据税务机关前几位分组的税务机关长度
        int preLengthGroupSwjgdm = getPreLengthGroupSwjgdm(qxdm);
        // 获取下级税务机关信息，不存在时获取本身税务机关信息
        List<SwjgInfo> swjgInfos = getSwjgInfoChildren(swjgdm);
        //  局端tssh用户前缀
        String dbUserTssh = appProperties.getDbUserTssh();

        List<StatInspectAnalysisVO> analysisList =  inspectYearMapper.getInspectAnalysis(qxdm,preLengthGroupSwjgdm, sbqqDate, sbqzDate, dbUserTssh);

        // 返回数据
        List<StatInspectAnalysisVO> retList = new ArrayList<>();
        for (SwjgInfo swjgInfo : swjgInfos) {
            StatInspectAnalysisVO inspectAnalysisVO = new StatInspectAnalysisVO();
            inspectAnalysisVO.setSwjgdm(swjgInfo.getSwjgDm());
            inspectAnalysisVO.setDistrict(swjgInfo.getSwjgSx());
            if (!CollectionUtils.isEmpty(analysisList)) {
                StatInspectAnalysisVO analysisVO = analysisList.stream().filter((item) -> item.getQxdm().equals(swjgInfo.getQxdm())).findFirst().orElse(null);
                if (analysisVO != null) {
                    TlBeanUtils.copyPropertiesIgnoreNull(analysisVO, inspectAnalysisVO);
                }
            }
            transferInspectAnalysisNullToZero(inspectAnalysisVO);
            retList.add(inspectAnalysisVO);
        }

        /**
         * 加入合计
         */
        addInspectAnalysisTotal(retList);
        /**
         * 缓存登录人所属税务机关代码下的备案单证数字化情况分析信息,有效期2小时
         * 原因：统计时间会比较长。在导出excel的时候，需要再次查询数据库，由于前端没有等待框效果，用户可能多次点击导出，增加服务器的压力，造成一些未知的错误。
         * 解决方案：采用redis缓存的方式，把查询的结果缓存起来，供导出excel的时候使用
         */
        RedisCacheManager.intance().getCache(TlConstUtil.CACHE_ANALYSIS_STAT,7200).putObject(new Gson().toJson(dto), retList,new TypeToken<List<StatInspectAnalysisVO>>(){}.getType());
        return retList;
    }

    @Override
    public String queryYearProjectListForTsgl(String nsrsbh, String content) {
        Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
        if (nsrxx == null) {
            throw new BusinessException(String.format("不存在税号%s,请核对", nsrsbh));
        }
        InspectYearQueryDTO dto = GsonUtils.getDefaultGson().fromJson(content, InspectYearQueryDTO.class);
        if (dto == null) {
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        // 设置税号
        dto.setNsrsbh(nsrsbh);
        // 设置税务机关代码
        dto.setSwjgdm(TlUtils.getPreSwjgdm(nsrxx.getSwjgdm()));
        //电子税务局特色应用标志 排除创建的项目
        dto.setDzswjTsglFlag(TlConstUtil.WHETHER_YES);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());

        // 年度单证核查-查询列表
        List<InspectYearQueryVO> retList =  inspectYearMapper.listInspectYearQuery(dto);
//        if (CollectionUtils.isEmpty(retList)) {
//            return GsonUtilsSelf.getDefaultGson().toJson(new SimpleResult<>());
//        }
        InspectYearServiceImpl proxy=(InspectYearServiceImpl) AopContext.currentProxy();
        PageInfo pageInfo = TlUtils.dealPageInfo(proxy.transferDictCode2Name(retList));
        return GsonUtilsSelf.getDefaultGson().toJson(pageInfo);
    }

    @Override
    public String queryYearBusinessListForTsgl(String nsrsbh, String content) {
        Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
        if (nsrxx == null) {
            throw new BusinessException(String.format("不存在税号%s,请核对", nsrsbh));
        }
        ProjectBusinessQueryDTO dto = GsonUtils.getDefaultGson().fromJson(content, ProjectBusinessQueryDTO.class);
        if (dto == null) {
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }

        //电子税务局特色应用标志 排除创建的项目
        dto.setDzswjTsglFlag(TlConstUtil.WHETHER_YES);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());

        // 获取年度单证核查项目-出口业务信息列表
        List<ProjectBusinessVO> retList = inspectYearMapper.listProjectBusiness(dto);
//        if (CollectionUtils.isEmpty(retList)) {
//            return GsonUtilsSelf.getDefaultGson().toJson(new SimpleResult<>());
//        }
        /**
         * 调整状态，如果是已下达调整为未处理，存在退回数量时，调整为已退回
         * 处理核查类型范围，从代码转换为中文
         */
        if (CollUtil.isNotEmpty(retList)) {
            retList.stream().forEach( item ->{
                //如果状态为已下达（修改为未处理，存在退回数量时调整为已退回）
                if (TlConstUtil.INSPECT_STATUS_RELEASE_YES.equals(item.getStatus()) ) {
                    if (item.getBackCount() != null && item.getBackCount() > 0) {
                        item.setStatusName(TlConstUtil.INSPECT_STATUS_NAME_BACK);
                    } else {
                        item.setStatusName(TlConstUtil.INSPECT_STATUS_NAME_RELEASE_YES_TSGL);
                    }
                }
                //处理核查类型范围，从代码转换为中文
                if (StringUtils.isNotBlank(item.getRange())){
                    item.setRangeName(inspectOldService.transferInspectRange(item.getRange()));
                }
            });
        }

        InspectYearServiceImpl proxy=(InspectYearServiceImpl) AopContext.currentProxy();
        PageInfo pageInfo = TlUtils.dealPageInfo(proxy.transferDictCode2Name(retList));
        return GsonUtilsSelf.getDefaultGson().toJson(pageInfo);
    }

    @Override
    public String getProjectFile(String nsrsbh, String content) {
        ProjectFileViewDTO dto = GsonUtils.getDefaultGson().fromJson(content, ProjectFileViewDTO.class);
        if (dto == null || dto.getProjectId() == null || StringUtils.isBlank(dto.getType())) {
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        FileViewPdfVO pdfVo = fileService.getStoreFileUrl(dto.getType(), dto.getProjectId());
        if (pdfVo == null) {
            logger.info("[nsrsbh:{}, projectId:{}]从电子税务局特色应用查看税务事项通知书失败:不存在文件", nsrsbh, dto.getProjectId());
            throw new BusinessException("不存在税务事项通知书");
        }
        return pdfVo.getFileStream();
    }

    @Override
    public String getRangeByInspectNo(Long inspectNo) {
        InspectBusinessProfile query = new InspectBusinessProfile();
        query.setId(new BigDecimal(inspectNo));
        InspectBusinessProfile result = inspectBusinessProfileMapper.selectByPrimaryKey(query);
        return result != null ? result.getRange() : null;
    }

    /**
     *  获取根据税务机关前几位分组的税务机关长度
     *  如果税务权限代码长度为3位，代表浙江省税务局，根据其下属的税务机关代码前5位进行分组
     *  如果税务权限代码长度为5位，代表市税务局，根据其下属的税务机关代码前7位进行分组
     *  如果税务权限代码长度为7位，代表区县税务局，根据其本身的税务机关代码前7位进行分组
     * @param qxdm 税务权限代码，例如：浙江省税务局为133，杭州市税务局为13301
     * @return
     */
    public int getPreLengthGroupSwjgdm(String qxdm) {
        // 权限代码长度
        int qxdmLength = qxdm.length();
        if (qxdmLength == 3) {
            return 5;
        } else if (qxdmLength == 5 || qxdmLength ==7) {
            return 7;
        }
        return 7;
    }

    /**
     *  获取下级税务机关信息，不存在时获取本身税务机关信息
     * @param sjSwjgDm 上级税务机关代码
     * @return
     */
    public List<SwjgInfo> getSwjgInfoChildren(String sjSwjgDm) {
        // 根据税务机关代码，查询下述的所有税务机关列表
        List<SwjgInfo> swjgInfos = commonMapper.selectSwjgBySjDm(sjSwjgDm);
        if(CollectionUtils.isEmpty(swjgInfos)){
            // 最末级的税务机关代码
            swjgInfos = new ArrayList<>();
            SwjgInfo swjgInfo = commonMapper.selectSwjgBySwjgdm(sjSwjgDm);
            swjgInfos.add(swjgInfo);
        }

        if(CollectionUtils.isEmpty(swjgInfos)){
            return null;
        }
        swjgInfos.stream().forEach(swjgInfo -> {
            String qxdm = TlUtils.getPreSwjgdm(swjgInfo.getSwjgDm());
            swjgInfo.setQxdm(qxdm);
        });
        return swjgInfos;
    }

    /**
     *  转换备案单证数字化管理成果统计表中的字段空值为0
     * @param inspectOutcomeVO
     */
    public void transferInspectOutcomeNullToZero(StatInspectOutcomeVO inspectOutcomeVO) {
        inspectOutcomeVO.setSnhyhs(inspectOutcomeVO.getSnhyhs() == null ? 0 : inspectOutcomeVO.getSnhyhs());
        inspectOutcomeVO.setBnxzKtbahs(inspectOutcomeVO.getBnxzKtbahs() == null ? 0 : inspectOutcomeVO.getBnxzKtbahs());
        inspectOutcomeVO.setLjKtbahs(inspectOutcomeVO.getLjKtbahs() == null ? 0 : inspectOutcomeVO.getLjKtbahs());
        inspectOutcomeVO.setYzxKtbahs(inspectOutcomeVO.getYzxKtbahs() == null ? 0 : inspectOutcomeVO.getYzxKtbahs());
        inspectOutcomeVO.setHsBnxzba(inspectOutcomeVO.getHsBnxzba() == null ? 0 : inspectOutcomeVO.getHsBnxzba());
        inspectOutcomeVO.setPcsBnxzba(inspectOutcomeVO.getPcsBnxzba() == null ? 0 : inspectOutcomeVO.getPcsBnxzba());
        inspectOutcomeVO.setYwbsBnxzba(inspectOutcomeVO.getYwbsBnxzba() == null ? 0 : inspectOutcomeVO.getYwbsBnxzba());
        inspectOutcomeVO.setDzfsBnxzba(inspectOutcomeVO.getDzfsBnxzba() == null ? 0 : inspectOutcomeVO.getDzfsBnxzba());
        inspectOutcomeVO.setTmseBnxzba(inspectOutcomeVO.getTmseBnxzba() == null ? BigDecimal.ZERO : inspectOutcomeVO.getTmseBnxzba());
        inspectOutcomeVO.setHsLjba(inspectOutcomeVO.getHsLjba() == null ? 0 : inspectOutcomeVO.getHsLjba());
        inspectOutcomeVO.setPcsLjba(inspectOutcomeVO.getPcsLjba() == null ? 0 : inspectOutcomeVO.getPcsLjba());
        inspectOutcomeVO.setYwbsLjba(inspectOutcomeVO.getYwbsLjba() == null ? 0 : inspectOutcomeVO.getYwbsLjba());
        inspectOutcomeVO.setDzfsLjba(inspectOutcomeVO.getDzfsLjba() == null ? 0 : inspectOutcomeVO.getDzfsLjba());
        inspectOutcomeVO.setTmseLjba(inspectOutcomeVO.getTmseLjba() == null ? BigDecimal.ZERO : inspectOutcomeVO.getTmseLjba());
    }

    /**
     *  转换备案单证数字化管理分析情况表中的字段空值为0
     * @param inspectAnalysisVO
     */
    public void transferInspectAnalysisNullToZero(StatInspectAnalysisVO inspectAnalysisVO) {
        inspectAnalysisVO.setZsbsHstj(inspectAnalysisVO.getZsbsHstj() == null ? 0 : inspectAnalysisVO.getZsbsHstj());
        inspectAnalysisVO.setZsYktHstj(inspectAnalysisVO.getZsYktHstj() == null ? 0 : inspectAnalysisVO.getZsYktHstj());
        inspectAnalysisVO.setYbaYktHstj(inspectAnalysisVO.getYbaYktHstj() == null ? 0 : inspectAnalysisVO.getYbaYktHstj());
        inspectAnalysisVO.setWbaYktHstj(inspectAnalysisVO.getWbaYktHstj() == null ? 0 : inspectAnalysisVO.getWbaYktHstj());
        inspectAnalysisVO.setCqbaYktHstj(inspectAnalysisVO.getCqbaYktHstj() == null ? 0 : inspectAnalysisVO.getCqbaYktHstj());
        inspectAnalysisVO.setWktsHstj(inspectAnalysisVO.getWktsHstj() == null ? 0 : inspectAnalysisVO.getWktsHstj());
        inspectAnalysisVO.setZsbsPcstj(inspectAnalysisVO.getZsbsPcstj() == null ? 0 : inspectAnalysisVO.getZsbsPcstj());
        inspectAnalysisVO.setYbasPcstj(inspectAnalysisVO.getYbasPcstj() == null ? 0 : inspectAnalysisVO.getYbasPcstj());
        inspectAnalysisVO.setZcbaPcstj(inspectAnalysisVO.getZcbaPcstj() == null ? 0 : inspectAnalysisVO.getZcbaPcstj());
        inspectAnalysisVO.setCqbaPcstj(inspectAnalysisVO.getCqbaPcstj() == null ? 0 : inspectAnalysisVO.getCqbaPcstj());
        inspectAnalysisVO.setWbaPcstj(inspectAnalysisVO.getWbaPcstj() == null ? 0 : inspectAnalysisVO.getWbaPcstj());
        inspectAnalysisVO.setYbasYwstj(inspectAnalysisVO.getYbasYwstj() == null ? 0 : inspectAnalysisVO.getYbasYwstj());
        inspectAnalysisVO.setZcbaYwstj(inspectAnalysisVO.getZcbaYwstj() == null ? 0 : inspectAnalysisVO.getZcbaYwstj());
        inspectAnalysisVO.setCqbaYwstj(inspectAnalysisVO.getCqbaYwstj() == null ? 0 : inspectAnalysisVO.getCqbaYwstj());
        inspectAnalysisVO.setWbaYwstj(inspectAnalysisVO.getWbaYwstj() == null ? 0 : inspectAnalysisVO.getWbaYwstj());
        inspectAnalysisVO.setYbasTmsetj(inspectAnalysisVO.getYbasTmsetj() == null ? BigDecimal.ZERO : inspectAnalysisVO.getYbasTmsetj());
        inspectAnalysisVO.setZcbaTmsetj(inspectAnalysisVO.getZcbaTmsetj() == null ? BigDecimal.ZERO : inspectAnalysisVO.getZcbaTmsetj());
        inspectAnalysisVO.setCqbaTmsetj(inspectAnalysisVO.getCqbaTmsetj() == null ? BigDecimal.ZERO : inspectAnalysisVO.getCqbaTmsetj());
        inspectAnalysisVO.setWbaTmsetj(inspectAnalysisVO.getWbaTmsetj() == null ? BigDecimal.ZERO : inspectAnalysisVO.getWbaTmsetj());
        inspectAnalysisVO.setBaDzfs(inspectAnalysisVO.getBaDzfs() == null ? 0 : inspectAnalysisVO.getBaDzfs());
    }

    /**
     *  备案单证数字化成果统计加入合计信息
     * @param inspectOutcomeVOS
     */
    public void addInspectOutcomeTotal( List<StatInspectOutcomeVO> inspectOutcomeVOS){
        // 1、上年活跃户数
        Integer snhyhs = inspectOutcomeVOS.stream().mapToInt(StatInspectOutcomeVO :: getSnhyhs).sum();
        // 2、本年新增-开通备案户数
        Integer bnxzKtbahs = inspectOutcomeVOS.stream().mapToInt(StatInspectOutcomeVO :: getBnxzKtbahs).sum();
        // 3、累计开通-开通备案户数
        Integer ljKtbahs = inspectOutcomeVOS.stream().mapToInt(StatInspectOutcomeVO :: getLjKtbahs).sum();
        // 4、其中已注销-开通备案户数
        Integer yzxKtbahs = inspectOutcomeVOS.stream().mapToInt(StatInspectOutcomeVO :: getYzxKtbahs).sum();
        // 5、户数-本年新增备案情况
        Integer hsBnxzba = inspectOutcomeVOS.stream().mapToInt(StatInspectOutcomeVO :: getHsBnxzba).sum();
        // 6、批次数-本年新增备案情况
        Integer pcsBnxzba = inspectOutcomeVOS.stream().mapToInt(StatInspectOutcomeVO :: getPcsBnxzba).sum();
        // 7、业务笔数-本年新增备案情况
        Integer ywbsBnxzba = inspectOutcomeVOS.stream().mapToInt(StatInspectOutcomeVO :: getYwbsBnxzba).sum();
        // 8、单证份数-本年新增备案情况
        Integer dzfsBnxzba = inspectOutcomeVOS.stream().mapToInt(StatInspectOutcomeVO :: getDzfsBnxzba).sum();
        // 9、退免税额-本年新增备案情况
        BigDecimal tmseBnxzba = inspectOutcomeVOS.stream().map(StatInspectOutcomeVO :: getTmseBnxzba).reduce(BigDecimal.ZERO,BigDecimal :: add);
        // 10、户数-累计备案情况
        Integer hsLjba = inspectOutcomeVOS.stream().mapToInt(StatInspectOutcomeVO :: getHsLjba).sum();
        // 11、批次数-累计备案情况
        Integer pcsLjba = inspectOutcomeVOS.stream().mapToInt(StatInspectOutcomeVO :: getPcsLjba).sum();
        // 12、业务笔数-累计备案情况
        Integer ywbsLjba = inspectOutcomeVOS.stream().mapToInt(StatInspectOutcomeVO :: getYwbsLjba).sum();
        // 13、单证份数-累计备案情况
        Integer dzfsLjba = inspectOutcomeVOS.stream().mapToInt(StatInspectOutcomeVO :: getDzfsLjba).sum();
        // 14、退免税额-累计备案情况
        BigDecimal tmseLjba = inspectOutcomeVOS.stream().map(StatInspectOutcomeVO :: getTmseLjba).reduce(BigDecimal.ZERO,BigDecimal :: add);

        StatInspectOutcomeVO totalOutcomeVO = new StatInspectOutcomeVO();
        totalOutcomeVO.setSwjgdm(null);
        totalOutcomeVO.setDistrict("合计");
        totalOutcomeVO.setSnhyhs(snhyhs);
        totalOutcomeVO.setBnxzKtbahs(bnxzKtbahs);
        totalOutcomeVO.setLjKtbahs(ljKtbahs);
        totalOutcomeVO.setYzxKtbahs(yzxKtbahs);
        totalOutcomeVO.setHsBnxzba(hsBnxzba);
        totalOutcomeVO.setPcsBnxzba(pcsBnxzba);
        totalOutcomeVO.setYwbsBnxzba(ywbsBnxzba);
        totalOutcomeVO.setDzfsBnxzba(dzfsBnxzba);
        totalOutcomeVO.setTmseBnxzba(tmseBnxzba);
        totalOutcomeVO.setHsLjba(hsLjba);
        totalOutcomeVO.setPcsLjba(pcsLjba);
        totalOutcomeVO.setYwbsLjba(ywbsLjba);
        totalOutcomeVO.setDzfsLjba(dzfsLjba);
        totalOutcomeVO.setTmseLjba(tmseLjba);
        inspectOutcomeVOS.add(totalOutcomeVO);
    }

    /**
     *  备案单证数字化成果统计加入合计信息
     * @param inspectAnalysisVOS
     */
    public void addInspectAnalysisTotal( List<StatInspectAnalysisVO> inspectAnalysisVOS){
        //  1、总申报数-户数统计
        Integer zsbsHstj = inspectAnalysisVOS.stream().mapToInt(StatInspectAnalysisVO :: getZsbsHstj).sum();
        // 2、总数-已开通-户数统计
        Integer zsYktHstj = inspectAnalysisVOS.stream().mapToInt(StatInspectAnalysisVO :: getZsYktHstj).sum();
        // 2.1 、存在备案-已开通-户数统计
        Integer ybaYktHstj = inspectAnalysisVOS.stream().mapToInt(StatInspectAnalysisVO :: getYbaYktHstj).sum();
        // 3、存在未备案-已开通-户数统计
        Integer wbaYktHstj = inspectAnalysisVOS.stream().mapToInt(StatInspectAnalysisVO :: getWbaYktHstj).sum();
        // 4、存在超期备案-已开通-户数统计
        Integer cqbaYktHstj = inspectAnalysisVOS.stream().mapToInt(StatInspectAnalysisVO :: getCqbaYktHstj).sum();
        // 5、未开通数-户数统计
        Integer wktsHstj = inspectAnalysisVOS.stream().mapToInt(StatInspectAnalysisVO :: getWktsHstj).sum();
        // 6、总申报数-批次数统计
        Integer zsbsPcstj = inspectAnalysisVOS.stream().mapToInt(StatInspectAnalysisVO :: getZsbsPcstj).sum();
        // 7、应备案数-批次数统计
        Integer ybasPcstj = inspectAnalysisVOS.stream().mapToInt(StatInspectAnalysisVO :: getYbasPcstj).sum();
        // 8、正常备案-其中-批次数统计
        Integer zcbaPcstj = inspectAnalysisVOS.stream().mapToInt(StatInspectAnalysisVO :: getZcbaPcstj).sum();
        // 9、超期备案-其中-批次数统计
        Integer cqbaPcstj = inspectAnalysisVOS.stream().mapToInt(StatInspectAnalysisVO :: getCqbaPcstj).sum();
        // 10、未备案-其中-批次数统计
        Integer wbaPcstj = inspectAnalysisVOS.stream().mapToInt(StatInspectAnalysisVO :: getWbaPcstj).sum();
        // 11、应备案数-业务数统计
        Integer ybasYwstj = inspectAnalysisVOS.stream().mapToInt(StatInspectAnalysisVO :: getYbasYwstj).sum();
        // 12、正常备案-其中-业务数统计
        Integer zcbaYwstj = inspectAnalysisVOS.stream().mapToInt(StatInspectAnalysisVO :: getZcbaYwstj).sum();
        // 13、超期备案-其中-业务数统计
        Integer cqbaYwstj = inspectAnalysisVOS.stream().mapToInt(StatInspectAnalysisVO :: getCqbaYwstj).sum();
        // 14、未备案-其中-业务数统计
        Integer wbaYwstj = inspectAnalysisVOS.stream().mapToInt(StatInspectAnalysisVO :: getWbaYwstj).sum();
        // 15、应备案数-退免税额统计
        BigDecimal ybasTmsetj = inspectAnalysisVOS.stream().map(StatInspectAnalysisVO :: getYbasTmsetj).reduce(BigDecimal.ZERO,BigDecimal :: add);
        // 16、正常备案-其中-退免税额统计
        BigDecimal zcbaTmsetj = inspectAnalysisVOS.stream().map(StatInspectAnalysisVO :: getZcbaTmsetj).reduce(BigDecimal.ZERO,BigDecimal :: add);
        // 17、超期备案-其中-退免税额统计
        BigDecimal cqbaTmsetj = inspectAnalysisVOS.stream().map(StatInspectAnalysisVO :: getCqbaTmsetj).reduce(BigDecimal.ZERO,BigDecimal :: add);
        // 18、未备案-其中-退免税额统计
        BigDecimal wbaTmsetj = inspectAnalysisVOS.stream().map(StatInspectAnalysisVO :: getWbaTmsetj).reduce(BigDecimal.ZERO,BigDecimal :: add);
        // 19、备案单证份数
        Integer baDzfs = inspectAnalysisVOS.stream().mapToInt(StatInspectAnalysisVO :: getBaDzfs).sum();

        StatInspectAnalysisVO totalAnalysisVO = new StatInspectAnalysisVO();
        totalAnalysisVO.setSwjgdm(null);
        totalAnalysisVO.setDistrict("合计");
        totalAnalysisVO.setZsbsHstj(zsbsHstj);
        totalAnalysisVO.setZsYktHstj(zsYktHstj);
        totalAnalysisVO.setYbaYktHstj(ybaYktHstj);
        totalAnalysisVO.setWbaYktHstj(wbaYktHstj);
        totalAnalysisVO.setCqbaYktHstj(cqbaYktHstj);
        totalAnalysisVO.setWktsHstj(wktsHstj);
        totalAnalysisVO.setZsbsPcstj(zsbsPcstj);
        totalAnalysisVO.setYbasPcstj(ybasPcstj);
        totalAnalysisVO.setZcbaPcstj(zcbaPcstj);
        totalAnalysisVO.setCqbaPcstj(cqbaPcstj);
        totalAnalysisVO.setWbaPcstj(wbaPcstj);
        totalAnalysisVO.setYbasYwstj(ybasYwstj);
        totalAnalysisVO.setZcbaYwstj(zcbaYwstj);
        totalAnalysisVO.setCqbaYwstj(cqbaYwstj);
        totalAnalysisVO.setWbaYwstj(wbaYwstj);
        totalAnalysisVO.setYbasTmsetj(ybasTmsetj);
        totalAnalysisVO.setZcbaTmsetj(zcbaTmsetj);
        totalAnalysisVO.setCqbaTmsetj(cqbaTmsetj);
        totalAnalysisVO.setWbaTmsetj(wbaTmsetj);
        totalAnalysisVO.setBaDzfs(baDzfs);
        inspectAnalysisVOS.add(totalAnalysisVO);
    }

    /**
     *  备案单证数字化推广情况统计加入合计信息
     * @param inspectSpreadVOS
     */
    public void addInspectSpreadTotal( List<StatInspectSpreadVO> inspectSpreadVOS){
        //  1、2021年度出口企业数
        Integer ckqyhsSnd = inspectSpreadVOS.stream().mapToInt(StatInspectSpreadVO:: getCkqyhsSnd).sum();

        // 2、总开通户数
        Integer szhDjhsZs = inspectSpreadVOS.stream().mapToInt(StatInspectSpreadVO:: getSzhDjhsZs).sum();

        /**
         * 3、总开通比例 3=2/1
         */
        BigDecimal ktbl21 = null;
        if (ckqyhsSnd > 0){
            ktbl21 = new BigDecimal(szhDjhsZs).divide(new BigDecimal(ckqyhsSnd),4, RoundingMode.HALF_UP).multiply(Hundred);
        }
        if (ktbl21 != null){
            if (ktbl21.compareTo(new BigDecimal(100)) > 0){
                ktbl21 = new BigDecimal(100);
            }
        }

        // 4、已备案户数
        Integer ybaHs = inspectSpreadVOS.stream().mapToInt(StatInspectSpreadVO:: getYbaHs).sum();

        /**
         * 5、已备案户与总开通户占比 5=4/2
         */
        BigDecimal ktbl42 = null;
        if (szhDjhsZs > 0){
            ktbl42 = new BigDecimal(ybaHs).divide(new BigDecimal(szhDjhsZs),4, RoundingMode.HALF_UP).multiply(Hundred);
        }
        if (ktbl42 != null){
            if (ktbl42.compareTo(new BigDecimal(100)) > 0){
                ktbl42 = new BigDecimal(100);
            }
        }
        // 6、统计期内开通户数
        Integer szhDjhs = inspectSpreadVOS.stream().mapToInt(StatInspectSpreadVO:: getSzhDjhs).sum();
        // 7、总申报批次数
        Integer sbpcZs = inspectSpreadVOS.stream().mapToInt(StatInspectSpreadVO:: getSbpcZs).sum();
        // 8、待备案批次数
        Integer dbaPcs = inspectSpreadVOS.stream().mapToInt(StatInspectSpreadVO:: getDbaPcs).sum();
        // 9、已备案批次数
        Integer ybaPcs = inspectSpreadVOS.stream().mapToInt(StatInspectSpreadVO:: getYbaPcs).sum();
        /**
         * 10、已备案与总申报批次占比 10=9/7
         */
        BigDecimal babl97 = null;
        if (sbpcZs > 0){
            babl97 = new BigDecimal(ybaPcs).divide(new BigDecimal(sbpcZs),4, RoundingMode.HALF_UP).multiply(Hundred);
        }
        if (babl97 != null){
            if (babl97.compareTo(new BigDecimal(100)) > 0){
                babl97 = new BigDecimal(100);
            }
        }

        /**
         * 11、已备案与待备案批次占比 11=9/8
         */
        BigDecimal babl98 = null;
        if (dbaPcs > 0){
            babl98 = new BigDecimal(ybaPcs).divide(new BigDecimal(dbaPcs),4, RoundingMode.HALF_UP).multiply(Hundred);
        }
        if (babl98 != null){
            if (babl98.compareTo(new BigDecimal(100)) > 0){
                babl98 = new BigDecimal(100);
            }
        }

        // 12、待备案业务数
        Integer dbaYws = inspectSpreadVOS.stream().mapToInt(StatInspectSpreadVO:: getDbaYws).sum();
        // 13、已备案业务数
        Integer ybaYws = inspectSpreadVOS.stream().mapToInt(StatInspectSpreadVO:: getYbaYws).sum();
        //14、已备案业务占比 14=13/12
        BigDecimal ybaYwZb = null;
        if (dbaYws > 0){
            ybaYwZb = new BigDecimal(ybaYws).divide(new BigDecimal(dbaYws),4, RoundingMode.HALF_UP).multiply(Hundred);
        }
        if (ybaYwZb != null){
            if (ybaYwZb.compareTo(new BigDecimal(100)) > 0){
                ybaYwZb = new BigDecimal(100);
            }
        }

        // 15、申报退免税额
        BigDecimal sbTmse = inspectSpreadVOS.stream().map(StatInspectSpreadVO:: getSbTmse).reduce(BigDecimal.ZERO,BigDecimal :: add);

        // 16、待备案退免税额
        BigDecimal dbaTmse =  inspectSpreadVOS.stream().map(StatInspectSpreadVO:: getDbaTmse).reduce(BigDecimal.ZERO,BigDecimal :: add);

        // 17、已备案退免税额
        BigDecimal ybaTmse =  inspectSpreadVOS.stream().map(StatInspectSpreadVO:: getYbaTmse).reduce(BigDecimal.ZERO,BigDecimal :: add);

        // 18、已备案与总申报退免税额占比 18=17/15
        BigDecimal tmseZb1715 = null;
        if (sbTmse.compareTo(BigDecimal.ZERO) != 0){
            tmseZb1715 = ybaTmse.divide(sbTmse,4, RoundingMode.HALF_UP).multiply(Hundred);
        }
        if (tmseZb1715 != null){
            if (tmseZb1715.compareTo(new BigDecimal(100)) > 0){
                tmseZb1715 = new BigDecimal(100);
            }
        }

        // 19、已备案与待备案退免税额占比 19=17/16
        BigDecimal tmseZb1716 = null;
        if (dbaTmse.compareTo(BigDecimal.ZERO) != 0){
            tmseZb1716 = ybaTmse.divide(dbaTmse,4, RoundingMode.HALF_UP).multiply(Hundred);
        }
        if (tmseZb1716 != null){
            if (tmseZb1716.compareTo(new BigDecimal(100)) > 0){
                tmseZb1716 = new BigDecimal(100);
            }
        }
        // 20、备案单证份数
        Integer baDzfs = inspectSpreadVOS.stream().mapToInt(StatInspectSpreadVO:: getBaDzfs).sum();

        StatInspectSpreadVO inspectSpreadStatVO = new StatInspectSpreadVO();
        inspectSpreadStatVO.setSwjgdm(null);
        inspectSpreadStatVO.setDistrict("合计");
        inspectSpreadStatVO.setCkqyhsSnd(ckqyhsSnd);
        inspectSpreadStatVO.setSzhDjhsZs(szhDjhsZs);
        inspectSpreadStatVO.setKtbl21(ktbl21);
        inspectSpreadStatVO.setYbaHs(ybaHs);
        inspectSpreadStatVO.setKtbl42(ktbl42);
        inspectSpreadStatVO.setSzhDjhs(szhDjhs);
        inspectSpreadStatVO.setSbpcZs(sbpcZs);
        inspectSpreadStatVO.setDbaPcs(dbaPcs);
        inspectSpreadStatVO.setYbaPcs(ybaPcs);
        inspectSpreadStatVO.setBabl97(babl97);
        inspectSpreadStatVO.setBabl98(babl98);
        inspectSpreadStatVO.setDbaYws(dbaYws);
        inspectSpreadStatVO.setYbaYws(ybaYws);
        inspectSpreadStatVO.setYbaYwZb(ybaYwZb);
        inspectSpreadStatVO.setSbTmse(sbTmse);
        inspectSpreadStatVO.setDbaTmse(dbaTmse);
        inspectSpreadStatVO.setYbaTmse(ybaTmse);
        inspectSpreadStatVO.setTmseZb1715(tmseZb1715);
        inspectSpreadStatVO.setTmseZb1716(tmseZb1716);
        inspectSpreadStatVO.setBaDzfs(baDzfs);
        inspectSpreadVOS.add(inspectSpreadStatVO);
    }

    /**
     *  业务抽查比例默认值
     * @return
     */
    public List<YwccblVO> listDefaultYwccbl(){
        List<YwccblVO> ywccblVOS = new ArrayList<>();
        YwccblVO vo1 = new YwccblVO();
        vo1.setXh(1);
        vo1.setRange("1-99");
        vo1.setYwccbl(BigDecimal.valueOf(15));
        ywccblVOS.add(vo1);
        YwccblVO vo2 = new YwccblVO();
        vo2.setXh(2);
        vo2.setRange("100-499");
        vo2.setYwccbl(BigDecimal.valueOf(10));
        ywccblVOS.add(vo2);
        YwccblVO vo3 = new YwccblVO();
        vo3.setXh(3);
        vo3.setRange("500-999");
        vo3.setYwccbl(BigDecimal.valueOf(5));
        ywccblVOS.add(vo3);
        YwccblVO vo4 = new YwccblVO();
        vo4.setXh(4);
        vo4.setRange("1000-4999");
        vo4.setYwccbl(BigDecimal.valueOf(3));
        ywccblVOS.add(vo4);
        YwccblVO vo5 = new YwccblVO();
        vo5.setXh(5);
        vo5.setRange("5000-以上");
        vo5.setYwccbl(BigDecimal.valueOf(1));
        ywccblVOS.add(vo5);
        return ywccblVOS;
    }

    /**
     * 年度单证核查审核-前置校验
     * 1、年度单证核查项目是否存在，不存在时，直接抛出错误
     * 2、项目状态非"审核"状态，不能点击核查完成
     * 3、下属所有的出口业务必须全部处于已审核状态
     * @param projectId 年度单证核查项目序号
     */
    public InspectProjectProfile checkProjectExaminePre(Long projectId){
        // 校验是否存在年度单证核查业务
        InspectProjectProfile projectProfile = getIfExistInspectProject(projectId);

        // 项目状态非"审核"状态，不能点击核查完成
        if (!TlConsUtilV2.PROJECT_STATUS_SH.equals(projectProfile.getStatus())){
            throw new BusinessException(String.format("项目序号%s状态不是【审核】，不允许核查完成，请检查",projectId));
        }

        // 下属所有的出口业务必须全部处于已审核状态
        List<InspectBusinessProfile> businessProfileList = getIfExistInspectBusinessList(projectId);
        Boolean allExamineFlag = true; // 所有的业务已审核标志，默认为true
        for (InspectBusinessProfile businessProfile : businessProfileList){
            if (!TlConstUtil.INSPECT_STATUS_VERITY.equals(businessProfile.getStatus())){
                allExamineFlag = false;
                break;
            }
        }
        if (!allExamineFlag){
            throw new BusinessException(String.format("项目序号%s下的业务数据需要全部已审核才允许核查完成，请检查",projectId));
        }
        return projectProfile;
    }

    /**
     * 年度单证核查审核-发放前置校验
     * 1、年度单证核查项目是否存在，不存在时，直接抛出错误
     * 2、项目状态非"发放"状态，不能点击发放
     * 3、下属所有的出口业务必须全部处于已审核状态
     * @param projectId 年度单证核查项目序号
     */
    public InspectProjectProfile checkProjectIssuePre(Long projectId){
        // 校验是否存在年度单证核查业务
        InspectProjectProfile projectProfile = getIfExistInspectProject(projectId);

        // 项目状态非"发放"状态，不能点击发放
        if (!TlConsUtilV2.PROJECT_STATUS_FF.equals(projectProfile.getStatus())){
            throw new BusinessException(String.format("项目序号%s状态不是【发放】，不允许发放，请检查",projectId));
        }

        // 下属所有的出口业务必须全部处于已审核状态
        List<InspectBusinessProfile> businessProfileList = getIfExistInspectBusinessList(projectId);
        Boolean allExamineFlag = true; // 所有的业务已审核标志，默认为true
        for (InspectBusinessProfile businessProfile : businessProfileList){
            if (!TlConstUtil.INSPECT_STATUS_VERITY.equals(businessProfile.getStatus())){
                allExamineFlag = false;
                break;
            }
        }
        if (!allExamineFlag){
            throw new BusinessException(String.format("项目序号%s下的业务数据需要全部已审核才允许发放，请检查",projectId));
        }

        return projectProfile;
    }

    /**
     * 年度单证核查复核-复核完成前置校验
     * 1、年度单证核查项目是否存在，不存在时，直接抛出错误
     * 2、项目状态非"复核"状态，不能点击复核完成
     * 3、校验是否存在业务数据
     * @param projectId 年度单证核查项目序号
     */
    public InspectProjectProfile checkProjectReviewPre(Long projectId){
        // 校验是否存在年度单证核查业务
        InspectProjectProfile projectProfile = getIfExistInspectProject(projectId);

        // 项目状态非"复核"状态，不能点击复核完成
        if (!TlConsUtilV2.PROJECT_STATUS_FH.equals(projectProfile.getStatus())){
            throw new BusinessException(String.format("项目序号%s状态不是【复核】，不允许复核完成，请检查",projectId));
        }

        // 校验是否存在业务数据
        getIfExistInspectBusinessList(projectId);
        return projectProfile;
    }

    /**
     * 年度单证核查复核-退回前置校验
     * 1、年度单证核查项目是否存在，不存在时，直接抛出错误
     * 2、复核意见不能为空
     * 3、项目状态非"复核"状态，不能点击退回
     * 4、校验是否存在业务数据
     * @param projectId 年度单证核查项目序号
     * @param reviewNote 复核意见
     */
    public InspectProjectProfile checkProjectReviewBackPre(Long projectId,String reviewNote){
        // 校验是否存在年度单证核查业务
        InspectProjectProfile projectProfile = getIfExistInspectProject(projectId);

        if (StringUtils.isBlank(reviewNote)){
            throw new BusinessException("【复核意见】不能为空");
        }

        // 项目状态非"复核"状态，不能点击退回
        if (!TlConsUtilV2.PROJECT_STATUS_FH.equals(projectProfile.getStatus())){
            throw new BusinessException(String.format("项目序号%s状态不是【复核】，不允许退回，请检查",projectId));
        }

        // 校验是否存在业务数据
        getIfExistInspectBusinessList(projectId);
        return projectProfile;
    }

    /**
     * 年度单证核查出口业务-删除前置校验
     * 1、年度单证核查项目是否存在，不存在时，直接抛出错误
     * 2、年度单证核查业务是否存在，不存在时，直接抛出错误
     * 3、当项目业务状态为创建时，允许删除
     * @param id {年度单证核查项目序号}
     */
    public InspectBusinessProfile checkDelInspectBusinessPre(Long id){
        // 校验是否存在年度单证核查业务
        InspectBusinessProfile businessProfile = getIfExistInspectBusiness(id);

        // 校验是否存在年度单证核查项目
        InspectProjectProfile projectProfile = getIfExistInspectProject(businessProfile.getProjectId().longValue());

        // 项目状态不是"创建"，不允许删除
        if (!TlConsUtilV2.PROJECT_STATUS_CJ.equals(projectProfile.getStatus())){
            throw new BusinessException(String.format("序号%s所在的项目(项目序号%s)状态不是【创建】，不允许删除，请检查",id,projectProfile.getId()));
        }
        return businessProfile;
    }

    /**
     * 年度单证核查出口业务-退回前置校验
     * 1、年度单证核查项目是否存在，不存在时，直接抛出错误
     * 2、当项目状态为审核时并且项目业务状态为已上报时，允许退回，其他不允许
     * 3、只允许期补正一次(即退回次数不能大于1)
     * @param id {年度单证核查项目序号}
     */
    public InspectProjectProfile checkBackInspectBusinessPre(Long id){
        // 校验是否存在年度单证核查业务
        InspectBusinessProfile businessProfile = getIfExistInspectBusiness(id);

        InspectProjectProfile projectProfile = getIfExistInspectProject(businessProfile.getProjectId().longValue());

        // 当项目状态为审核并且项目业务状态为已上报时，允许退回，其他不允许
        if (!TlConsUtilV2.PROJECT_STATUS_SH.equals(projectProfile.getStatus()) || !TlConstUtil.INSPECT_STATUS_REPORT.equals(businessProfile.getStatus())){
            throw new BusinessException(String.format("序号%s的状态为【已上报】，并且所在的项目(项目序号%s)状态为【审核】才允许退回，请检查",id,projectProfile.getId()));
        }
        // 只允许期补正一次(即退回次数不能大于1)
        if (businessProfile.getBackCount() >= 1){
            throw new BusinessException(String.format("序号%s曾经退回过，只允许退回一次，请检查。",id));
        }

        return projectProfile;
    }

    /**
     * 年度单证核查-审核前置校验
     * 1、校验年度单证核查业务是否存在，不存在时，直接抛出错误
     * 2、状态非"已上报"，不允许退回
     * @param id 年度单证核查业务序号
     */
    public InspectBusinessProfile checkExamineInspectBusinessPre(Long id){
        // 校验年度单证核查业务是否存在
        InspectBusinessProfile businessProfile = getIfExistInspectBusiness(id);
        // 状态非"已上报"，不允许审核
        if (!TlConstUtil.INSPECT_STATUS_REPORT.equals(businessProfile.getStatus())){
            throw new BusinessException(String.format("序号%s的状态不是【已上报】，不允许审核，请检查",id));
        }
        return businessProfile;
    }

    /**
     * 年度单证核查-审核撤销前置校验
     * 1、校验年度单证核查任务是否存在，不存在时，直接抛出错误
     * 2、纸质备案的用户，不允许审核撤销
     * 3、状态非"已审核"，不允许审核撤销
     * @param id 年度单证核查业务序号
     */
    public InspectBusinessProfile checkExamineRevokeInspectBusinessPre(Long id){
        // 校验是否存在日常审单核查任务
        InspectBusinessProfile businessProfile = getIfExistInspectBusiness(id);
        InspectProjectProfile projectProfile = getIfExistInspectProject(businessProfile.getProjectId().longValue());
        if (TlConsUtilV2.INSPECT_BALX_ZZ.equals(projectProfile.getBalx())){
            throw new BusinessException(String.format("税号%s是纸质备案企业，不允许审核撤销。",projectProfile.getNsrsbh()));
        }
        // 状态非"已审核"，不允许审核撤销
        if (!TlConstUtil.INSPECT_STATUS_VERITY.equals(businessProfile.getStatus()) || !TlConsUtilV2.PROJECT_STATUS_SH.equals(projectProfile.getStatus())){
            throw new BusinessException(String.format("序号%s的状态需要为【已审核】，并且所在的项目(项目序号%s)状态为【审核】，才允许审核撤销，请检查",id,projectProfile.getId()));
        }
        return businessProfile;
    }


    /**
     *  年度单证核查业务-删除执行者
     *  删除年度单证核查业务数据
     * @param id 年度单证核查业务序号
     * @param projectId 年度单证核查项目序号
     */
    @Transactional
    public void delInspectBusinessExecutor(Long id, Long projectId){
        InspectBusinessProfile businessProfile = new InspectBusinessProfile();
        businessProfile.setId(BigDecimal.valueOf(id));
        inspectBusinessProfileMapper.deleteByPrimaryKey(businessProfile);

        // 根据projectId查询业务的笔数，然后回写到项目表中
        updateInspectProjectYwbs(projectId);
    }

    /**
     *  年度单证核查业务-批量删除执行者
     * @param idArr 年度单证核查业务序号数组
     */
    @Transactional
    public void delBatchInspectBusinessExecutor(String[] idArr, Long projectId){
        /**
         *  循环执行单笔删除
         */
        for (String idStr : idArr){
            delInspectBusinessExecutor(Long.valueOf(idStr),projectId);
        }
    }

    /**
     *  日常审单核查-作废核心处理
     * 1、任务状态改为“已下达”，同时备注写入退回原因、退回次数加1,、清空上报时间
     * 2、生成年度单证核查退回的线程池任务，交给线程池服务处理，待企业端获取
     * @param dto InspectBackSingleDTO
     * @param nsrsbh 税号
     * @param inspectBackDB 退回记录数据
     */
    @Transactional
    public void backInspectBusinessExecutor(InspectBackSingleDTO dto,String nsrsbh, InspectBackDB inspectBackDB){

        /**
         * 任务状态改为“已下达”，同时备注写入退回原因、清空上报时间
         * 特别注意：因为已下达和已退回使用了相同的status=1
         * 返回前端为了好区分，这里需要根据status=1和back_count确定显示的中文名，
         * 当back_count=0时，显示已下达，当back_count>0时，显示已退回
         * 本质上退回是下达的一种形式
         */
        InspectBusinessProfile update = new InspectBusinessProfile();
        update.setId(new BigDecimal(dto.getId()));
        //退回次数
        update.setStatus(TlConstUtil.INSPECT_STATUS_RELEASE_YES);
        update.setBackCount(1); //退回次数
        update.setBackReason(dto.getBackReason()); // 退回原因
        update.setReportTime(null); //上报时间清空
        inspectYearMapper.updateBackByPrimaryKey(update);

        //生成核查任务退回的线程池任务，交给线程池服务处理
        //组装任务请求报文{tblname:edoc_inspect_business,mainid:id,taskType:016}
        TaskReq taskReq = new TaskReq();
        taskReq.setTblname(TlConstUtil.TABLE_INSPECT_BUSINESS);
        taskReq.setMainid(dto.getId());
        taskReq.setTaskType(TlConstUtil.TASKTYPE_INSPECT_YEAR_BACK);
        taskService.taskPush(TlConstUtil.TASK_INSPECT_YEAR_BACK_GENERATE,nsrsbh, GsonUtils.getDefaultGson().toJson(taskReq));

        /**
         *  记录退回数据
         */
        dailyService.insertInspectBack(inspectBackDB);
    }

    /**
     *  年度单证核查业务-批量退回执行者
     * @param idArr 年度单证核查业务序号数组
     * @param dto {退回原因}
     */
    @Transactional
    public void backBatchInspectBusinessExecutor(String[] idArr,InspectBackBatchDTO dto){
        /**
         *  循环执行单笔删除
         */
        for (String idStr : idArr){
            InspectBackSingleDTO backSingleDTO = new InspectBackSingleDTO();
            backSingleDTO.setId(Long.valueOf(idStr));
            backSingleDTO.setBackReason(dto.getBackReason());

            // 校验是否存在年度单证核查业务
            InspectBusinessProfile businessProfile = getIfExistInspectBusiness(Long.valueOf(idStr));
            /**
             *  生成核查任务退税数据
             *  2022-12-14  likun
             */
            InspectBackDB backDB = dailyService.generateInspectBackInfo(dto.getNsrsbh(), businessProfile.getEntryId(), TlConsUtilV2.HCLX_YEAR, Long.valueOf(idStr), dto.getBackReason());
            backInspectBusinessExecutor(backSingleDTO,dto.getNsrsbh(), backDB);
        }
    }

    /**
     *  年度单证核查-审核核心处理
     * 1、修改状态为已审核、填入审核信息（审核人，审核时间、审核结论、审核意见）
     * @param dto InspectExamineSingleDTO
     */
    @Transactional
    public void examineInspectBusinessExecutor(InspectExamineSingleDTO dto){
        InspectBusinessProfile update = new InspectBusinessProfile();
        update.setId(new BigDecimal(dto.getId()));
        update.setStatus(TlConstUtil.INSPECT_STATUS_VERITY);
        update.setExaminer(dto.getExaminer()); //审核人
        update.setExamineTime(dto.getExamineTime()); //审核时间
        update.setExamineResult(dto.getExamineResult()); // 审核结论
        update.setExamineNote(dto.getExamineNote()); // 审核意见
        inspectBusinessProfileMapper.updateByPrimaryKeySelective(update);
    }

    /**
     *  年度单证核查-批量审核核心处理
     *  调用单笔审核
     * @param idArr {年度单证核查业务序号数组}
     * @param batchDTO 批量审核dto
     */
    @Transactional
    public void examineBatchDailyBusinessExecutor(String[] idArr,InspectExamineBatchDTO batchDTO){
        // 审核人
        String examiner = commonService.getCurrentUser().getCzryMc();
        // 审核时间
        Date examineTime = CommonService.getCurrentTime();
        /**
         *  循环执行单笔审核结束
         */
        for (String idStr : idArr){
            InspectExamineSingleDTO examineSingleDTO = new InspectExamineSingleDTO();
            examineSingleDTO.setId(Long.valueOf(idStr));
            examineSingleDTO.setExamineNote(batchDTO.getExamineNote());
            examineSingleDTO.setExamineResult(batchDTO.getExamineResult());
            examineSingleDTO.setExaminer(examiner);
            examineSingleDTO.setExamineTime(examineTime);
            examineInspectBusinessExecutor(examineSingleDTO);
        }
    }

    /**
     *  年度单证核查-审核撤销核心处理
     * 1、修改状态为已上报、清空年度单证核查业务表的审核结论、审核意见、审核人、审核时间
     * @param dto InspectExamineSingleDTO
     */
    @Transactional
    public void examineRevokeInspectBusinessExecutor(IdDTO dto,InspectBusinessProfile profile){
        InspectBusinessProfile update = new InspectBusinessProfile();

        BeanUtils.copyProperties(profile,update);
        update.setId(new BigDecimal(dto.getId()));
        update.setStatus(TlConstUtil.INSPECT_STATUS_REPORT);
        update.setExamineResult(null);
        update.setExaminer(null);
        update.setExamineTime(null);
        update.setExamineNote(null);
        inspectBusinessProfileMapper.updateByPrimaryKey(update);
    }

    /**
     * 年度单证核查审核-单笔核查完成
     * 回写核查完成日期、置项目结论、写入核查意见，
     * 如果备案类型为数字化备案，项目状态修改为复核，如果为纸质备案，项目状态修改为结案
     * @param singleDTO  {核查结论、核查意见}
     */
    @Transactional
    public void projectExamineSingleExecutor(ProjectExamineSingleDTO singleDTO){
        InspectProjectProfile projectProfile = new InspectProjectProfile();
        projectProfile.setId(BigDecimal.valueOf(singleDTO.getId()));
        projectProfile.setProjectResult(singleDTO.getProjectResult());
        projectProfile.setInspectNote(singleDTO.getInspectNote());
        projectProfile.setInspectTime(singleDTO.getInspectTime());
        if (TlConsUtilV2.INSPECT_BALX_SZH.equals(singleDTO.getBalx())){
            projectProfile.setStatus(TlConsUtilV2.PROJECT_STATUS_FH); // 项目状态改为复核
        } else {
            projectProfile.setStatus(TlConsUtilV2.PROJECT_STATUS_JA); // 项目状态改为结案
        }
        inspectProjectProfileMapper.updateByPrimaryKeySelective(projectProfile);
    }

    /**
     *  年度单证核查审核-批量核查完成
     *  执行单笔核查完成
     * @param examineSingleDTOS 单笔核查完成列表参数
     */
    @Transactional
    public void projectExamineBatchExecutor( List<ProjectExamineSingleDTO> examineSingleDTOS){
        /**
         *  循环执行单笔核查完成
         */
        for (ProjectExamineSingleDTO singleDTO : examineSingleDTOS){
            projectExamineSingleExecutor(singleDTO);
        }
    }

    /**
     * 年度单证核查审核-单笔发放
     * 1、回写发放人、发放日期、置项目状态为结案
     * 2、生成发放结果任务，交由线城市处理，待企业端获取
     * @param singleDTO  {核查意见}
     */
    @Transactional
    public void projectIssueSingleExecutor(ProjectIssueSingleDTO singleDTO){
        /**
         * 回写发放人、发放日期、项目报告，置项目状态为结案
         */
        InspectProjectProfile projectProfile = new InspectProjectProfile();
        projectProfile.setId(BigDecimal.valueOf(singleDTO.getId()));
        projectProfile.setIssuer(singleDTO.getIssuer());
        projectProfile.setIssueTime(singleDTO.getIssueTime());
        projectProfile.setStatus(TlConsUtilV2.PROJECT_STATUS_JA); // 项目状态改为结案
        inspectProjectProfileMapper.updateByPrimaryKeySelective(projectProfile);

        /**
         * 生成发放结果任务，交由任务线程池服务处理，待企业端获取
         */
        //组装任务请求报文{tblname:edoc_inspect_project,mainid:项目序号,taskType:017}
        TaskReq taskReq = new TaskReq();
        taskReq.setTblname(TlConstUtil.TABLE_INSPECT_PROJECT);
        taskReq.setMainid(singleDTO.getId());
        taskReq.setTaskType(TlConstUtil.TASKTYPE_INSPECT_YEAR_ISSUE);
        taskService.taskPush(TlConstUtil.TASK_INSPECT_YEAR_ISSUE_GENERATE,singleDTO.getNsrsbh(), GsonUtils.getDefaultGson().toJson(taskReq));
    }

    /**
     * 年度单证核查审核-批量发放
     *  调用单笔发放
     * @param issueSingleDTOS
     */
    @Transactional
    public void projectIssueBatchExecutor(List<ProjectIssueSingleDTO> issueSingleDTOS){
        for (ProjectIssueSingleDTO issueSingleDTO : issueSingleDTOS){
            projectIssueSingleExecutor(issueSingleDTO);
        }
    }

    /**
     * 年度单证核查审核-单笔复核完成
     * 1、回写复核人、复核日期、复核意见（复核完成时，可为空），项目的状态置为发放
     * @param singleDTO  {复核意见}
     */
    @Transactional
    public void projectReviewSingleExecutor(ProjectReviewSingleDTO singleDTO){
        InspectProjectProfile projectProfile = new InspectProjectProfile();
        projectProfile.setId(BigDecimal.valueOf(singleDTO.getId()));
        projectProfile.setReviewer(singleDTO.getReviewer());
        projectProfile.setReviewTime(singleDTO.getReviewTime());
        projectProfile.setReviewNote(singleDTO.getReviewNote());
        projectProfile.setStatus(TlConsUtilV2.PROJECT_STATUS_FF); // 项目状态改为发放
        inspectProjectProfileMapper.updateByPrimaryKeySelective(projectProfile);
    }

    /**
     * 年度单证核查复核-批量复核完成
     *  调用单笔复核完成
     * @param reviewSingleDTOS
     */
    @Transactional
    public void projectReviewBatchExecutor(List<ProjectReviewSingleDTO> reviewSingleDTOS){
        for (ProjectReviewSingleDTO reviewSingleDTO : reviewSingleDTOS){
            projectReviewSingleExecutor(reviewSingleDTO);
        }
    }

    /**
     * 年度单证核查审核-单笔退回
     * 1、回写复核意见，项目的状态置为审核
     * @param singleDTO  {复核意见}
     */
    @Transactional
    public void projectReviewBackSingleExecutor(ProjectReviewSingleDTO singleDTO){
        InspectProjectProfile projectProfile = new InspectProjectProfile();
        projectProfile.setId(BigDecimal.valueOf(singleDTO.getId()));
        projectProfile.setReviewNote(singleDTO.getReviewNote());
        projectProfile.setStatus(TlConsUtilV2.PROJECT_STATUS_SH); // 项目状态改为审核
        inspectProjectProfileMapper.updateByPrimaryKeySelective(projectProfile);
    }

    /**
     * 年度单证核查审核-批量退回
     * 1、回写复核意见，项目的状态置为审核
     * @param idArr  项目序号数组
     * @param reviewNote  复核意见
     */
    @Transactional
    public void projectReviewBackBatchExecutor(String[] idArr, String reviewNote){
          for (String idStr : idArr){
              ProjectReviewSingleDTO singleDTO = new ProjectReviewSingleDTO();
              singleDTO.setId(Long.valueOf(idStr));
              singleDTO.setReviewNote(reviewNote);
              projectReviewBackSingleExecutor(singleDTO);
          }
    }

    /**
     * 校验年度单证核查业务的唯一性（项目序号+申报业务种类代码+申报年月批次+报关单号）
     * @param nsrsbh 税号
     * @param projectId 项目序号
     * @param sbywzl 申报业务种类
     * @param sbnypc 申报年月批次
     * @param entryId 报关单号
     */
    public void checkUnique4InspectBusiness(String nsrsbh,Long projectId,String sbywzl,String sbnypc,String entryId){
        InspectBusinessProfile request = new InspectBusinessProfile();
        request.setProjectId(BigDecimal.valueOf(projectId));
        request.setSbywzl(sbywzl);
        request.setSbnypc(sbnypc);
        request.setEntryId(entryId);
        InspectBusinessProfile response = inspectBusinessProfileMapper.selectOne(request);
        if (response != null){
            throw new BusinessException(String.format("%s的申报年月批次%s中的报关单%s，在年度单证核查业务中已经存在(序号为%s)，不允许重复添加，请检查。",nsrsbh,sbnypc,entryId,response.getId()));
        }
    }

    /**
     * 生成年度单证核查业务数据
     * @param inspectDatas 出口业务明细数据
     * @param projectId 项目序号
     * @return
     */
    @Transactional
    public void addYearBusinessExecutor(List<InspectTaskAddDTO.AvailableAddDTO> inspectDatas, Long projectId) {
        // 当前时间(数据库时间)
        Date currentDate = CommonService.getCurrentTime();
        inspectDatas.stream().forEach(item -> {
            // 年度单证核查业务序号
            Long id = tpCommonService.nextVal(TlConstUtil.TABLE_INSPECT_BUSINESS);
            InspectBusinessProfile profile = new InspectBusinessProfile();
            BeanUtils.copyProperties(item,profile);
            profile.setId(BigDecimal.valueOf(id));
            profile.setProjectId(BigDecimal.valueOf(projectId));
            profile.setStatus(TlConstUtil.INSPECT_STATUS_RELEASE_NOT); // 状态：未下达（创建）
            profile.setCjsj(currentDate);
            profile.setXgsj(currentDate); // 修改时间
            profile.setQtxgzlMsg(StringUtils.trimToEmpty(item.getQtxgzlMsg()));
            profile.setHwysdlclMsg(StringUtils.trimToEmpty(item.getHwysdlclMsg()));
            inspectBusinessProfileMapper.insertSelective(profile);
        });

        // 根据projectId查询业务的笔数，然后回写到项目表中
        updateInspectProjectYwbs(projectId);
    }

    /**
     * 更新单证单证核查项目的业务笔数
     * @param projectId 项目序号
     */
    public void updateInspectProjectYwbs(Long projectId){
        // 根据projectId查询业务的笔数，然后回写到项目表中
        InspectBusinessProfile businessProfile = new InspectBusinessProfile();
        businessProfile.setProjectId(BigDecimal.valueOf(projectId));
        // 业务笔数
        int ywbs = inspectBusinessProfileMapper.selectCount(businessProfile);
        // 根据项目序号更新业务笔数
        InspectProjectProfile projectProfile = new InspectProjectProfile();
        projectProfile.setId(BigDecimal.valueOf(projectId));
        projectProfile.setYwbs(ywbs);
        inspectProjectProfileMapper.updateByPrimaryKeySelective(projectProfile);
    }

    /**
     * 校验生成年度核查项目的前置校验
     * 1、根据税号+立项年度判断是否存在项目数据，如果存在，直接返回
     * 2、最大抽取的业务数的设置(优先读取参数配置表，如果没有采用nacos配置)
     * 3、校验审核人的合规性
     * 4、校验意向商品代码,意向贸易国家及地区合规性
     * 5、FOB价起点的设置(优先使用用户输入，不存在时，使用nacos默认值)
     * 6、项目期限如果为空(来自excel导入)，取值nacos配置值
     * 7、如果核查单证类型范围(来自excel导入)，取数据库必备单证类型范围
     * 8、设置联系人，如果用户输入为空，则从用户表中获取
     * 9、处理备案类型
     * @param dto ProjectBusinessAddDTO
     * @param nsrxx 纳税人信息
     */
    public void checkAddProjectBusinessBefore(ProjectBusinessAddDTO dto, Nsrxx nsrxx){
        // 1、根据税号+立项年度判断是否存在项目数据，如果存在，直接返回
        String nsrsbh = dto.getNsrsbh();
        String swjgdm = nsrxx.getSwjgdm();
        String year = dto.getYear();
        InspectProjectProfile projectProfileReq = new InspectProjectProfile();
        projectProfileReq.setNsrsbh(nsrsbh);
        projectProfileReq.setYear(year);
        InspectProjectProfile projectProfileRet = inspectProjectProfileMapper.selectOne(projectProfileReq);
        if (projectProfileRet != null){
            throw new BusinessException(String.format("已经存在税号%s在备案年度%s的项目，项目序号是%s,不允许再次创建，请检查。",nsrsbh,year,projectProfileRet.getId()));
        }

        // 2、最大抽取的业务数的设置(优先读取参数配置表，如果没有采用nacos配置)
        String maxYwbs = getConfigureValue(swjgdm,TlConsUtilV2.INSPECT_CONFIG_ZDYWCCS);
        if (StringUtils.isNotBlank(maxYwbs)){
            dto.setMaxYwbsCollect(new BigDecimal(maxYwbs).intValue());
        }else {
            dto.setMaxYwbsCollect(appProperties.getMaxYwbsCollect());
        }

        // 3、校验审核人的合规性
        String dlrSwjgdm = commonService.getCurrentUser().getSwjgDm(); // 登录人的税务机关代码
        int countInspector = inspectYearMapper.countInspector(TlUtils.getPreSwjgdm(dlrSwjgdm),dto.getInspector());
        if (countInspector == 0){
            throw new BusinessException(String.format("税号%s所在行的审核人员【%s】不存在或不具有审核角色岗，请检查。",nsrsbh,dto.getInspector()));
        }

        // 4、校验意向商品代码
        List<HgspVO> spdmxx = dto.getSpdmxx();
        if (!CollectionUtils.isEmpty(spdmxx)){
            // 获取局端bjts同户名前缀
            String dbUserBjts = appProperties.getDbUserBjts();
            for (HgspVO item : spdmxx){
                HgspVO hgspVO = inspectYearMapper.getHgsp(item.getSpdm(), dbUserBjts);
                if (hgspVO == null){
                    throw new BusinessException(String.format("%s对应的意向商品代码%s不符合规范(不存在或不在有效期),请检查。",nsrsbh,item.getSpdm()));
                }
                item.setSpdm(hgspVO.getSpdm());
                item.setSpmc(hgspVO.getSpmc());
            }
        }

        // 校验敏感贸易国家及地区合规性
        List<GbxxVO> mygjdqxx = dto.getMygjdqxx();
        if (!CollectionUtils.isEmpty(mygjdqxx)){
            for (GbxxVO item : mygjdqxx){
                GbxxVO gbInfo = inspectYearMapper.getGbInfo(item.getGbCode());
                if (gbInfo == null){
                    throw new BusinessException(String.format("%s对应的敏感贸易国及地区%s不符合规范,请检查。",nsrsbh,item.getGbCode()));
                }
                item.setGbCode(gbInfo.getGbCode());
                item.setGbName(gbInfo.getGbName());
            }
        }

        // 5、FOB价起点的设置(优先使用用户输入，如果没有采用nacos配置)
        BigDecimal fobqd = dto.getFobqd();
        if (fobqd == null){
            fobqd = BigDecimal.ZERO;
        }
        dto.setFobqd(fobqd);

        // 6、项目期限如果为空(来自excel导入)，取值nacos配置值
        if (dto.getDeadline() == null){
            dto.setDeadline(org.apache.commons.lang3.time.DateUtils.addDays(CommonService.getCurrentTime(), appProperties.getDeadLineDays4Year()));
        }
        // 7、如果核查单证类型范围(来自excel导入)，取数据库必备单证类型范围
        if (StringUtils.isBlank(dto.getRange())){
            // 是否必要(0:必备  1:市县区必备 2:非必备)
            List<CatalogIndexRange> rangeList = commonMapper.indexRangeTemplateList(swjgdm);
            List<CatalogIndexRange> rangeFilterList = rangeList.stream().filter((CatalogIndexRange info) ->
                    (TlConstUtil.INSPECT_NEEDFLAG_YES.equals(info.getEdocFlag())
                            || TlConstUtil.INSPECT_NEEDFLAG_CITY_YES.equals(info.getEdocFlag())) ).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(rangeFilterList)){
                List<String> rangeStrList = new ArrayList<>();
                for (CatalogIndexRange indexRange : rangeFilterList){
                    rangeStrList.add(indexRange.getEdocType());
                }
                if (!CollectionUtils.isEmpty(rangeStrList)){
                    dto.setRange(rangeStrList.stream().collect(Collectors.joining(",")));
                }
            }
        }

        // 8、如果联系人电话为空，则从用户表中获取，然后赋值
        if (StringUtils.isBlank(dto.getLxdh())){
            String lxrdh = commonMapper.getCzryLxdh(commonService.getCurrentUser().getCzryDm());
            if (StringUtils.isNotBlank(lxrdh)){
                dto.setLxdh(lxrdh);
            }
        }

        /**
         * 9、处理备案类型 （0-数字化备案 1-纸质备案）
         *  如果在单证备案登记表中，则为数字化备案，否则为纸质备案
         */
        ApplyProfile  applyProfileRes = applyService.getEdocApplyByNsrsbh(nsrxx.getNsrsbh());
        if(applyProfileRes != null){
            nsrxx.setBalx(TlConsUtilV2.INSPECT_BALX_SZH);
        }else {
            nsrxx.setBalx(TlConsUtilV2.INSPECT_BALX_ZZ);
        }
    }

    /**
     * 校验生成年度核查项目的后置校验
     * 判断是否存在报关单业务数据(edoc_entry_main)，如果不存在生成
     * 校正核查类型范围
     * @param nsrsbh 纳税人识别号
     * @param businessCollects 已抽取到业务数据
     * @param scqyCheck 是否生产企业
     * @param rangeSource 核查类型范围
     */
    public void checkAddProjectBusinessAfter(String nsrsbh,List<InspectBusinessCollect>  businessCollects,
        Boolean scqyCheck,String rangeSource){
        businessCollects.stream().forEach(businessCollect ->{
            // 判断并生成报关单业务数据
            inspectOldService.checkExistEntryMain(nsrsbh,businessCollect.getEntryId(),businessCollect.getSbywzl(),businessCollect.getSbnypc(),
                    true,TlConstUtil.WHETHER_NO,TlConstUtil.WHETHER_NO);
        });

        /**
         * 校正核查类型范围，并把结校正后的数据写入到InspectBusinessCollect中，后续生成业务表的时候，如果该值不为空则使用
         */
        if (StringUtils.isBlank(rangeSource)){
            return;
        }
        for (InspectBusinessCollect  collect : businessCollects){
            // 出口合同（0103）和委托报关单据（0105）剔除标志，默认校正核查类型范围的时候不剔除
            Boolean ckhtWtbgdjDelCheck = false;
            // 如果报关单的退税申报日期在启用日期T之前，则出口合同（0103）和委托报关单据（0105)非必备，进行剔除操作
            if (collect.getSbrq() == null || collect.getSbrq().before(DateUtilSelf.strToDate(appProperties.getUseNewDzbaVersionDate(),DateUtilSelf.standard))){
                ckhtWtbgdjDelCheck = true;
            }

            String targetRange = dailyService.correctingRange(scqyCheck,rangeSource,collect.getYwlxCode(),null, ckhtWtbgdjDelCheck);
            if (StringUtils.isNotBlank(targetRange)){
                collect.setRange(targetRange);
            }else {
                collect.setRange(rangeSource);
            }
        }
    }

    /**
     *  根据税务机关代码和配置类型获取配置值
     * @param swjgdm 税务机关代码
     * @param configType 配置类型
     * @return
     */
    public String getConfigureValue(String swjgdm, String configType){
        if (StringUtils.isBlank(swjgdm) || StringUtils.isBlank(configType)){
            return null;
        }

        InspectConfigureProfile profileRequest = new InspectConfigureProfile();
        profileRequest.setSwjgdm(swjgdm);
        profileRequest.setConfigType(configType);
        InspectConfigureProfile profileResponse = configureProfileMapper.selectOne(profileRequest);
        if (profileResponse ==  null){
            return null;
        }
        return  profileResponse.getConfigValue();
    }

    /**
     *  根据税务机关代码和配置类型获取配置扩展值
     * @param swjgdm 税务机关代码
     * @param configType 配置类型
     * @return
     */
    public String getConfigureExtend(String swjgdm, String configType){
        if (StringUtils.isBlank(swjgdm) || StringUtils.isBlank(configType)){
            return null;
        }

        InspectConfigureProfile profileRequest = new InspectConfigureProfile();
        profileRequest.setSwjgdm(swjgdm);
        profileRequest.setConfigType(configType);
        InspectConfigureProfile profileResponse = configureProfileMapper.selectOne(profileRequest);
        if (profileResponse ==  null){
            return null;
        }
        return  profileResponse.getConfigExtend();
    }

    /**
     *  抽取年度单证核查业务数据
     *  1、查询18位报关单原始业务数据
     *  2、18位报关单原始数据转换为符合查询请求的全部业务数据
     *  3、剔除所有出口业务类型中,包含视同出口或修理修配的出口业务
     *  4、抽取符合"商品代码、贸易国、FOB起点”"的业务数据
     *  5、随机抽取满足抽查比例的业务数据
     *  6、生成年度单证核查汇总数据
     * @param dto ProjectBusinessAddDTO
     * @param nsrxx 纳税人信息
     * @param summaryProfile 核查汇总数据
     * @return  List<InspectBusinessCollect>
     */
    public List<InspectBusinessCollect> collectInspectBusiness(ProjectBusinessAddDTO dto,Nsrxx nsrxx,InspectSummaryProfile summaryProfile){
        // 流水号，用于记录日志
        String transno = String.valueOf(System.nanoTime());
        logger.info("抽取数据服务:流水号{}-操作人{}-税号{}-年度{}的业务数据-开始",transno,commonService.getCurrentUser().getCzryMc(),nsrxx.getNsrsbh(),dto.getYear());

        List<InspectBusinessCollect> businessTarget = new ArrayList<>();
        // 生产企业标志
        Boolean scqybz = TlConstUtil.JSMODE_SC_CODE.equals(nsrxx.getTsjsfs());
        String nsrsbh = dto.getNsrsbh();
        String year = dto.getYear();

        // 1、查询18位报关单原始业务数据
        List<InspectBusinessCollect> businessOriginalList = queryBusinessOriginalList(nsrxx.getDjxh(),year,scqybz);
        if (CollectionUtils.isEmpty(businessOriginalList)){
            throw new BusinessException(String.format("%s在立项年度%s不存在出口业务数据，请检查。",nsrsbh,year));
        }

        // 2、18位报关单原始数据转换为符合查询请求的全部业务数据
        List<InspectBusinessCollect> businessAllList = transferBusinessAllList(businessOriginalList,scqybz);
        if (CollectionUtils.isEmpty(businessAllList)){
            throw new BusinessException(String.format("%s在立项年度%s不存在出口业务数据，请检查。",nsrsbh,year));
        }
        logger.info("流水号{}-抽取到符合查询请求的业务数{}条",transno,businessAllList.size());

        // 3、剔除所有出口业务类型中,包含视同出口或修理修配的出口业务
        List<InspectBusinessCollect> businessFitYwlxList = eliminateBusinessList(businessAllList);
        if (CollectionUtils.isEmpty(businessFitYwlxList)){
            throw new BusinessException(String.format("%s在立项年度%s不存在符合单证备案出口业务数据，请检查。",nsrsbh,year));
        }
        logger.info("流水号{}剔除出口业务类型不符合的业务，剩余符合{}条",transno,businessFitYwlxList.size());
        //	4、抽取符合"商品代码、贸易国、FOB起点”"的业务数据
        // 同时满足符合的业务"商品代码、贸易国、FOB起点"的出口业务数据
        List<InspectBusinessCollect> businessAllFitList = new ArrayList<>();
        // 满足符合的业务"商品代码、贸易国、FOB起点"的出口业务数据的其中两项
        List<InspectBusinessCollect> businessFitTwoList = new ArrayList<>();
        // 满足符合的业务"商品代码、贸易国、FOB起点"的出口业务数据的其中一项
        List<InspectBusinessCollect> businessFitOneList = new ArrayList<>();
        // 都不满足服务"商品代码、贸易国、FOB起点”"的业务数据
        List<InspectBusinessCollect> businessNotFitList = new ArrayList<>();
        collectBusinessFitList(dto,businessFitYwlxList,businessAllFitList,businessFitTwoList,businessFitOneList,businessNotFitList);
        logger.info("流水号{}-同时符合商品代码、贸易国、FOB起点的业务数据{}条",transno,businessAllFitList.size());
        logger.info("流水号{}-符合其中两项的业务数据{}条",transno,businessFitTwoList.size());
        logger.info("流水号{}-符合其中一项的业务数据{}条",transno,businessFitOneList.size());
        logger.info("流水号{}-都不符合的业务数据{}条",transno,businessNotFitList.size());
        // 5、随机抽取满足抽查比例的业务数据
        // 业务抽查数，如果业务抽查数大于最大抽取业务数,则使用最大抽查业务数
        List<YwccblVO> ywccblVOS = dto.getYwccblxx();
        int allSize = businessAllList.size();
        int ywbsCollect = SnippetUtils.calculateCost(allSize,getYwccblViaRange(allSize,ywccblVOS));
        // 如果业务抽查数据大于最大抽取业务数,则使用最大抽查业务数
        if (ywbsCollect > dto.getMaxYwbsCollect()){
            ywbsCollect = dto.getMaxYwbsCollect();
        }
        logger.info("流水号{}-抽取业务总数{}笔-抽取业务比例范围-{}-计算后的抽取数{}笔-最大抽取业务数{}笔",
                transno,allSize,GsonUtils.getDefaultGson().toJson(ywccblVOS),ywbsCollect,dto.getMaxYwbsCollect());
        businessTarget = collectBusinessRandom(businessAllFitList,businessFitTwoList,businessFitOneList,businessNotFitList,ywbsCollect);
        if (CollectionUtils.isEmpty(businessTarget)){
            throw new BusinessException(String.format("%s在立项年度%s抽取不到符合单证备案出口业务数据，请检查。",nsrsbh,year));
        }
        if (businessTarget.size() < ywbsCollect){
            throw new BusinessException(String.format("%s在立项年度%s抽取到符合备案的业务数据%s笔，小于抽取业务数%s笔，请减小抽查比例。",nsrsbh,year,businessTarget.size(),ywbsCollect));
        }
        logger.info("流水号{}-抽取的业务数据结束-数据{}",transno,GsonUtils.getDefaultGson().toJson(businessTarget));
        // 6、生成年度单证核查汇总数据
        generateInspectSummary(summaryProfile,nsrxx,year,dto.getQygm(),businessAllList);
        return businessTarget;
    }

    /**
     *  根据总数和抽取业务比例范围获取实际的业务抽查比例
     *
     * @param total 抽取业务总数
     * @param ywccblVOS
     * @return
     */
    public BigDecimal getYwccblViaRange(int total,List<YwccblVO> ywccblVOS){
        BigDecimal ywccbl = BigDecimal.ZERO;
        for (YwccblVO ywccblVO : ywccblVOS){
            String range = ywccblVO.getRange();
            String[] rangeArr = range.split(TlConstUtil.IDENTIFIER_ROD);
            String rangeFirst = rangeArr[0];
            String rangeLast = rangeArr[1];
            int numberStart = Integer.valueOf(rangeFirst);
            // 最后一个抽取比例，例如5000-以上，此时需要虚拟化最大上限，这里设置为100000
            if (rangeArr[1].equals("以上")){
                rangeLast = "100000";
            }
            int numberEnd = Integer.valueOf(rangeLast);

            if ( total > numberStart && total <= numberEnd  ){
                ywccbl = ywccblVO.getYwccbl();
                break;
            }
        }
        return  ywccbl;
    }

    /**
     *  查询18位报关单原始业务数据
     * @param djxh 登记序号
     * @param year 立项年度
     * @param scyqbz 生产企业标志 true:生产 false:外贸
     * @return 18位报关单数据
     */
    public List<InspectBusinessCollect> queryBusinessOriginalList(String djxh, String year, Boolean scyqbz){
        // 申报业务表
        String sbywbDm = TlConstUtil.SBYWBDM_WM_MTS;
        // 生产企业
        if (scyqbz){
            sbywbDm =  TlConstUtil.SBYWBDM_SC_MDT;
        }
        SbywbEnum sbbdmEnum = SbywbEnum.getMapperNameBySbbdm(sbywbDm);
        if (sbbdmEnum == null){
            throw new BusinessException(ResultCode.VALID_SBBDM);
        }
        String mapperName = sbbdmEnum.getMapperName();
        CatalogBaseMapper catalogBaseMapper = (CatalogBaseMapper)SpringContextUtil.getBean(mapperName);

        /**
         *  查询立项年度所有的原始业务数据
         *  1、生产免抵退(不重复的18位报关单数据，满足所有合规的数据)
         *  2、外贸免退税(重复的18位报关单数据，不满足所有合规的数据，需要在下面的程序中做处理)
         */
        List<InspectBusinessCollect> businessOriginalList = ((CatalogDataAccess) SpringContextUtil.getBean("catalogDataAccess")).listAllEntryIdByYear(djxh,year,catalogBaseMapper);
        return businessOriginalList;
    }

    /**
     * 18位报关单原始数据转换为符合查询请求的全部业务数据
     *  1、生产企业全部业务数据等于原始业务数据
     *  2、外贸时对抽取的原始业务数据处理
     *    RN1=1时，产生一份新18位报关单，取出口明细及报关单属性, ywlxCode,spdm列表清空后加入本行、se重置为本行值,je重置为0，
     *    RN1>1时(ywlxCode,spdm列表加入本行，se累加）
     *    RN2=1时，je累加
     * @param businessOriginalList 18位报关单原始业务数据
     * @param scqybz 生产企业标志
     * @return 18位报关单全部业务数据
     */
    public List<InspectBusinessCollect> transferBusinessAllList(List<InspectBusinessCollect> businessOriginalList, Boolean scqybz){
        List<InspectBusinessCollect> businessAllList = new ArrayList<>();
        if (scqybz){
            businessAllList =  businessOriginalList;
        } else {
            // 18位报关单出口业务{key=18位报关单号，value:出口业务}
            LinkedHashMap <String,InspectBusinessCollect> businessMap = new LinkedHashMap ();
            List<String> ywlxCodeList = new ArrayList<>();
            List<String> spdmList = new ArrayList<>();
            for (InspectBusinessCollect item : businessOriginalList){
                // 分析一下执行逻辑
                String entryId = item.getEntryId();
                InspectBusinessCollect businessCollect = null;
                if (item.getRN1() == 1){
                    businessCollect = new InspectBusinessCollect();
                    BeanUtils.copyProperties(item,businessCollect);
                    businessCollect.setJe(BigDecimal.ZERO);

                    ywlxCodeList.clear();
                    if (StringUtils.isNotBlank(item.getYwlxCode())){
                        ywlxCodeList.add(item.getYwlxCode());
                    }

                    spdmList.clear();
                    if (StringUtils.isNotBlank(item.getSpdm())){
                        spdmList.add(item.getSpdm());
                    }
                } else {
                    businessCollect = businessMap.get(entryId);
                    if (businessCollect == null){
                        continue;
                    }
                    if (item.getRN1() > 1) {
                        // 税额叠加
                        businessCollect.setSe(businessCollect.getSe().add(item.getSe()));

                        if (StringUtils.isNotBlank(item.getYwlxCode())){
                            // 存在新的业务类型加入
                            if (!ywlxCodeList.contains(item.getYwlxCode())){
                                ywlxCodeList.add(item.getYwlxCode());
                                // 出口业务类型
                                if(!CollectionUtils.isEmpty(ywlxCodeList)){
                                    //去重
                                    List<String> ywlxCodeStrList = ywlxCodeList.stream().distinct().collect(Collectors.toList());
                                    if(!CollectionUtils.isEmpty(ywlxCodeStrList)){
                                        //以逗号隔开
                                        businessCollect.setYwlxCode( SnippetUtils.cutStringByU8(ywlxCodeStrList.stream().collect(Collectors.joining(",")),TlConstUtil.MAX_LENGTH_30));
                                    }
                                }
                            }
                        }

                        if (StringUtils.isNotBlank(item.getSpdm())){
                            // 存在新的商品代码加入
                            if (!spdmList.contains(item.getSpdm())){
                                spdmList.add(item.getSpdm());
                                // 出口业务类型
                                if(!CollectionUtils.isEmpty(spdmList)){
                                    //去重
                                    List<String> spdmStrList = spdmList.stream().distinct().collect(Collectors.toList());
                                    if(!CollectionUtils.isEmpty(spdmStrList)){
                                        //以逗号隔开
                                        businessCollect.setSpdm(spdmStrList.stream().collect(Collectors.joining(",")));
                                    }
                                }
                            }
                        }
                    }
                }
                //  RN2=1时（je累加）
                if (item.getRN2() == 1){
                    // FOB美元离岸价叠加
                    businessCollect.setJe(businessCollect.getJe().add(item.getJe()));
                }
                businessMap.put(entryId,businessCollect);
            }

            // 处理18位报关单出口业务
            if (!businessMap.isEmpty()){
                for (Map.Entry<String, InspectBusinessCollect> entry : businessMap.entrySet()) {
                    businessAllList.add(entry.getValue());
                }
            }
        }
        return businessAllList;
    }

    /**
     *  剔除所有出口业务类型中,包含视同出口或修理修配的出口业务
     * @param businessAllList 全部业务数据
     * @return 满足单证备案出口业务类型的数据
     */
    public List<InspectBusinessCollect> eliminateBusinessList(List<InspectBusinessCollect> businessAllList){
        List<InspectBusinessCollect> businessFitYwlxList = new ArrayList<>();
        /**
         *  剔除所有出口业务中视同出口或修理修配等不执行单证备案政策的业务类型
         */
        for (InspectBusinessCollect item : businessAllList){
            if (StringUtils.isBlank(item.getYwlxCode())){
                businessFitYwlxList.add(item);
                continue;
            }
            //（false:存在交集，不符合备案  true:没有交集，符合备案）
            Boolean disJointFlag = Collections.disjoint(ywlxNotSupportList,Arrays.asList(item.getYwlxCode().split(",")));
            // 存在交集
            if (!disJointFlag){
                continue;
            }else { // 不存在交集
                businessFitYwlxList.add(item);
            }
        }
        return businessFitYwlxList;
    }

    /**
     *  抽取符合"商品代码、贸易国、FOB起点”"的业务数据
     * @param dto ProjectBusinessAddDTO
     * @param businessFitYwlxList 满足单证备案出口业务类型的数据
     * @param businessAllFitList  同时满足符合的业务"商品代码、贸易国、FOB起点"的出口业务数据
     * @param businessFitTwoList  满足符合的业务"商品代码、贸易国、FOB起点"的出口业务数据的其中两项
     * @param businessFitOneList  满足符合的业务"商品代码、贸易国、FOB起点"的出口业务数据的其中一项
     * @param businessNotFitList  都不满足服务"商品代码、贸易国、FOB起点”"的业务数据
     */
    public void collectBusinessFitList(ProjectBusinessAddDTO dto,List<InspectBusinessCollect> businessFitYwlxList,
                                       List<InspectBusinessCollect> businessAllFitList, List<InspectBusinessCollect> businessFitTwoList,
                                       List<InspectBusinessCollect> businessFitOneList,
                                       List<InspectBusinessCollect> businessNotFitList){
        // 抽查意向商品代码
        List<String> spdmTargetList = new ArrayList<>();
        // 抽查意向贸易国家地区
        List<String> mygjdqTargetList = new ArrayList<>();
        //抽查意向fob价起点
        BigDecimal fobqd = dto.getFobqd();

        if (!CollectionUtils.isEmpty(dto.getSpdmxx())){
           for (HgspVO hgspVO : dto.getSpdmxx()){
               spdmTargetList.add(hgspVO.getSpdm());
           }
        }

        if (!CollectionUtils.isEmpty(dto.getMygjdqxx())){
            for (GbxxVO gbxxVO : dto.getMygjdqxx()){
                mygjdqTargetList.add(gbxxVO.getGbCode());
            }
        }
        if (fobqd == null){
            fobqd = BigDecimal.ZERO;
        }
        for (InspectBusinessCollect item : businessFitYwlxList){
            Boolean spdmFit = false; // 满足商品代码标志
            Boolean mygdqmzFit = false; // 满足贸易国家及地区标志
            Boolean fobqdFit = false; // 满足fob价起点标志

            // 存在意向的商品代码
            if (StringUtils.isNotBlank(item.getSpdm()) && !CollectionUtils.isEmpty(spdmTargetList)){
                if (!Collections.disjoint(spdmTargetList,Arrays.asList(item.getSpdm().split(",")))) {
                    spdmFit = true;
                }
            }
            // 如果用户没有填入意向商品代码，则默认所有的商品代码都满足
            if (CollectionUtils.isEmpty(spdmTargetList)){
                spdmFit = true;
            }

            // 存在敏感贸易国家及地区
            if (StringUtils.isNotBlank(item.getMygdqsz()) && !CollectionUtils.isEmpty(mygjdqTargetList)){
                if (!Collections.disjoint(mygjdqTargetList,Arrays.asList(item.getMygdqsz().split(",")))) {
                    mygdqmzFit = true;
                }
            }
            // 如果用户没有填入敏感贸易国家及地区，则默认所有的贸易国家及地区都满足
            if (CollectionUtils.isEmpty(mygjdqTargetList)){
                mygdqmzFit = true;
            }

            // 存在意向的fob价起点
            if (item.getJe().compareTo(fobqd) >= 0){
                fobqdFit = true;
            }

            if (!spdmFit && !mygdqmzFit &&  !fobqdFit){ // 都不满足
                businessNotFitList.add(item);
            } else if ((spdmFit && !mygdqmzFit && !fobqdFit) ||
                    (!spdmFit && mygdqmzFit && !fobqdFit) ||
                    (!spdmFit && !mygdqmzFit && fobqdFit)){ // 满足其中一项
                businessFitOneList.add(item);
            } else if ((spdmFit && mygdqmzFit && !fobqdFit) ||
                    (spdmFit && !mygdqmzFit && fobqdFit) ||
                    (!spdmFit && mygdqmzFit && fobqdFit)){ // 满足其中两项
                businessFitTwoList.add(item);
            } else if (spdmFit && mygdqmzFit &&  fobqdFit){ // 都满足
                businessAllFitList.add(item);
            }
        }
    }

    /**
     *  随机抽取满足抽查比例的业务数据
     * @param businessAllFitList  同时满足符合的业务"商品代码、贸易国、FOB起点"的出口业务数据
     * @param businessFitTwoList  满足符合的业务"商品代码、贸易国、FOB起点"的出口业务数据的其中两项
     * @param businessFitOneList  满足符合的业务"商品代码、贸易国、FOB起点"的出口业务数据的其中一项
     * @param businessNotFitList 同时不满足符合的业务"商品代码、贸易国、FOB起点"的出口业务数据
     * @param ywbsCollect 业务抽查比例
     * @return
     */
    public List<InspectBusinessCollect> collectBusinessRandom(List<InspectBusinessCollect> businessAllFitList,List<InspectBusinessCollect> businessFitTwoList,
                                                              List<InspectBusinessCollect> businessFitOneList,List<InspectBusinessCollect> businessNotFitList,
                                                              int ywbsCollect){
        // 待抽取的业务数据
        List<InspectBusinessCollect> businessFitList =  new ArrayList<>();

        // 首先如果同时满足符合的业务不为空，加入待抽取的业务数据
        if (!CollectionUtils.isEmpty(businessAllFitList)){
            businessFitList.addAll(businessAllFitList);
        }

        // 如果待抽取的业务数据为空或者数量小于抽查数量，则加入满足两项的数据
        if (CollectionUtils.isEmpty(businessFitList) || (businessFitList.size() < ywbsCollect)){
            if (!CollectionUtils.isEmpty(businessFitTwoList) ){
                if ((businessFitList.size() + businessFitTwoList.size()) < ywbsCollect){
                    businessFitList.addAll(businessFitTwoList);
                } else {
                    businessFitList.addAll( SnippetUtils.createRandomList(businessFitTwoList,ywbsCollect - businessFitList.size()));
                }
            }
        }
        // 如果待抽取的业务数据为空或者数量小于抽查数量，则加入满足一项的数据
        if (CollectionUtils.isEmpty(businessFitList) || (businessFitList.size() < ywbsCollect)){
            if (!CollectionUtils.isEmpty(businessFitOneList)){
                if ((businessFitList.size() + businessFitOneList.size()) < ywbsCollect){
                    businessFitList.addAll(businessFitOneList);
                } else {
                    businessFitList.addAll( SnippetUtils.createRandomList(businessFitOneList,ywbsCollect - businessFitList.size()));
                }
            }
        }
        // 如果待抽取的业务数据为空或者数量小于抽查数量，则加入都不满足的数据
        if (CollectionUtils.isEmpty(businessFitList) || (businessFitList.size() < ywbsCollect)){
            if (!CollectionUtils.isEmpty(businessNotFitList)){
                if ((businessFitList.size() + businessNotFitList.size()) < ywbsCollect){
                    businessFitList.addAll(businessNotFitList);
                } else {
                    businessFitList.addAll( SnippetUtils.createRandomList(businessNotFitList,ywbsCollect - businessFitList.size()));
                }
            }
        }

        // 待抽取的业务数据大于抽查数目，随机抽查指定的数目
        if (businessFitList.size() > ywbsCollect){
            return  SnippetUtils.createRandomList(businessFitList,ywbsCollect);
        } else {
            return businessFitList;
        }
    }

    /**
     *  生成年度单证核查汇总数据
     * @param summaryProfile 年度单证核查汇总数据
     * @param nsrxx 纳税人信息
     * @param year 立项年度
     * @param qygm 企业规模
     * @param businessAllList 全部业务数据
     */
    public void generateInspectSummary(InspectSummaryProfile summaryProfile,Nsrxx nsrxx,String year,String qygm,List<InspectBusinessCollect> businessAllList){
        summaryProfile.setNsrsbh(nsrxx.getNsrsbh());
        summaryProfile.setYear(year);
        summaryProfile.setSwjgdm(nsrxx.getSwjgdm());
        summaryProfile.setQylx(nsrxx.getQylx());
        summaryProfile.setQygm(qygm);
        summaryProfile.setBgdCount(businessAllList.size());
        summaryProfile.setJeTotal(businessAllList.stream().map(InspectBusinessCollect :: getJe).reduce(BigDecimal.ZERO,BigDecimal :: add));
        summaryProfile.setSeTotal(businessAllList.stream().map(InspectBusinessCollect :: getSe).reduce(BigDecimal.ZERO,BigDecimal :: add));
        List<String> sbnypcStrList = businessAllList.stream().map(InspectBusinessCollect:: getSbnypc).distinct().collect(Collectors.toList());
        summaryProfile.setSbpcCount(sbnypcStrList.size());
    }

    /**
     *  执行新增项目以及项目业务
     *  1、新增核查项目
     *  2、新增核查业务数据
     *  3、执行或更新意向表数据
     *  4、新增或修改核查汇总数据
     * @param nsrxx 纳税人信息
     * @param businessAddDTO ProjectBusinessAddDTO
     * @param businessCollects 业务数据
     * @param summaryProfile 核查汇总数据
     */
    @Transactional
    public Long addProjectAndBusinessExecutor(Nsrxx nsrxx,ProjectBusinessAddDTO businessAddDTO,
                                              List<InspectBusinessCollect> businessCollects,InspectSummaryProfile summaryProfile){
        Date currentDate = CommonService.getCurrentTime();
        SysUser sysUser = commonService.getCurrentUser();

        // 新增项目表数据
        InspectProjectProfile projectProfile = new InspectProjectProfile();
        Long projectId = tpCommonService.nextVal(TlConstUtil.TABLE_INSPECT_PROJECT);
        projectProfile.setId(BigDecimal.valueOf(projectId));
        BeanUtils.copyProperties(nsrxx,projectProfile);
        BeanUtils.copyProperties(businessAddDTO,projectProfile);
        projectProfile.setSource(TlConsUtilV2.PROJECT_SOURCE_APPOINT);
        projectProfile.setStatus(TlConsUtilV2.PROJECT_STATUS_CJ);
        projectProfile.setYwbs(businessCollects.size());
        projectProfile.setCjsj(currentDate);
        projectProfile.setXgsj(currentDate);
        projectProfile.setLxr(sysUser.getCzryMc());
        inspectProjectProfileMapper.insertSelective(projectProfile);

        // 新增项目表业务数据
        businessCollects.stream().forEach(businessCollect ->{
            InspectBusinessProfile businessProfile = new InspectBusinessProfile();
            businessProfile.setId(BigDecimal.valueOf(tpCommonService.nextVal(TlConstUtil.TABLE_INSPECT_BUSINESS)));
            businessProfile.setProjectId(BigDecimal.valueOf(projectId));
            businessProfile.setStatus(TlConstUtil.INSPECT_STATUS_RELEASE_NOT); // 新建
            businessProfile.setCjsj(currentDate);
            businessProfile.setXgsj(currentDate);
            BeanUtils.copyProperties(businessCollect,businessProfile);
            /**
             *  核查类型范围
             */
            businessProfile.setRange(StringUtils.isNotBlank(businessCollect.getRange()) ? businessCollect.getRange() : businessAddDTO.getRange());
            businessProfile.setQtxgzlMsg(businessAddDTO.getQtxgzlMsg());
            businessProfile.setHwysdlclMsg(businessAddDTO.getHwysdlclMsg());
            inspectBusinessProfileMapper.insertSelective(businessProfile);
        });

        // 新增或更新意向表数据
        InspectIntentionProfile intentionProfileReq = new InspectIntentionProfile();
        intentionProfileReq.setNsrsbh(businessAddDTO.getNsrsbh());
        InspectIntentionProfile intentionProfileRes = inspectIntentionProfileMapper.selectOne(intentionProfileReq);
        intentionProfileReq.setSpdm(GsonUtils.getDefaultGson().toJson(businessAddDTO.getSpdmxx()));
        intentionProfileReq.setMygjdq(GsonUtils.getDefaultGson().toJson(businessAddDTO.getMygjdqxx()));
        if (intentionProfileRes == null){
            BeanUtils.copyProperties(businessAddDTO,intentionProfileReq);
            intentionProfileReq.setId(BigDecimal.valueOf(tpCommonService.nextVal(TlConstUtil.TABLE_INSPECT_INTENTION)));
            intentionProfileReq.setCjsj(currentDate);
            intentionProfileReq.setXgsj(currentDate);
            inspectIntentionProfileMapper.insertSelective(intentionProfileReq);
        } else {
            intentionProfileReq.setId(intentionProfileRes.getId());
            BeanUtils.copyProperties(businessAddDTO,intentionProfileReq);
            intentionProfileReq.setXgsj(currentDate);
            inspectIntentionProfileMapper.updateByPrimaryKeySelective(intentionProfileReq);
        }

        // 新增或更新核查汇总数据
        InspectSummaryProfile summaryQuery = new InspectSummaryProfile();
        summaryQuery.setNsrsbh(summaryProfile.getNsrsbh());
        summaryQuery.setYear(summaryProfile.getYear());
        InspectSummaryProfile summaryOne = summaryProfileMapper.selectOne(summaryQuery);
        summaryProfile.setXgsj(currentDate);
        if (summaryOne == null){
            summaryProfile.setId(BigDecimal.valueOf(tpCommonService.nextVal(TlConstUtil.TABLE_INSPECT_SUMMARY)));
            summaryProfile.setCjsj(currentDate);
            summaryProfileMapper.insertSelective(summaryProfile);
        } else {
            summaryProfile.setId(summaryOne.getId());
            summaryProfileMapper.updateByPrimaryKeySelective(summaryProfile);
        }

        // 更新操作员的联系电话信息
        if (StringUtils.isNotBlank(businessAddDTO.getLxdh())){
            commonMapper.updateCzryLxdh(sysUser.getCzryDm(),businessAddDTO.getLxdh());
        }
        return projectId;
    }

    /**
     *  执行新增项目以及项目业务-批量操作
     * @param excelCollectDTOS List<ProjectExcelCollectDTO> 导入excel转换对象
     */
    @Transactional
    public List <ProjectBusinessAddVO> addProjectAndBusinessBatchExecutor( List<ProjectExcelCollectDTO> excelCollectDTOS){
        List <ProjectBusinessAddVO> businessAddVOS = new ArrayList<>();
        for (ProjectExcelCollectDTO dto :excelCollectDTOS ){
            Long projectId = addProjectAndBusinessExecutor(dto.getNsrxx(), dto.getBusinessAddDTO(), dto.getBusinessCollectList(), dto.getSummary());
            // 返回前端核查的简单统计-包含申报年月批次数、业务笔数
            ProjectBusinessAddVO businessAddVO = addProjectAndBusinessShow(dto.getBusinessCollectList(),projectId,dto.getNsrxx());
            businessAddVOS.add(businessAddVO);
        }
        return businessAddVOS;
    }

    /**
     * 年度单证核查立项-分配前置校验
     * 1、年度单证核查项目是否存在，不存在时，直接抛出错误
     * 2、状态是"结案"，不允许分配
     * @param id {年度单证核查项目序号}
     */
    public InspectProjectProfile checkAssignProjectPre(Long id){
        // 校验是否存在日常审单核查任务
        InspectProjectProfile ret = getIfExistInspectProject(id);
        // 状态是"结案"，不允许分配
        if (TlConsUtilV2.PROJECT_STATUS_JA.equals(ret.getStatus())){
            throw new BusinessException(String.format("项目序号%s的状态是【结案】，不允许分配，请检查",id));
        }
        return ret;
    }

    /**
     * 年度单证核查立项-立项前置校验
     * 1、年度单证核查项目是否存在，不存在时，直接抛出错误
     * 2、状态非"创建"，不允许立项
     * 3、审核人不可为空
     * 4、下属出口业务数量不可为空
     * @param id {年度单证核查项目序号}
     */
    public InspectProjectProfile checkApproveProjectPre(Long id){
        // 校验是否存在日常审单核查任务
        InspectProjectProfile projectProfile = getIfExistInspectProject(id);
        // 状态非"创建"，不允许立项
        if (!TlConsUtilV2.PROJECT_STATUS_CJ.equals(projectProfile.getStatus())){
            throw new BusinessException(String.format("项目序号%s的状态不是【创建】，不允许立项，请检查",id));
        }
        // 审核人不可为空
        if (StringUtils.isBlank(projectProfile.getInspector())){
            throw new BusinessException(String.format("项目序号%s的【审核人】不能为空,请检查",id));
        }
        // 下属出口业务数量不可为空
        List<InspectBusinessProfile> businessProfileList = getIfExistInspectBusinessList(id);
        if (businessProfileList.size() > appProperties.getMaxYwbsApprove()){
            throw new BusinessException(String.format("项目序号%s下共有{}笔业务，超过立项允许的最大业务笔数{}笔,请检查",id,businessProfileList.size(),appProperties.getMaxYwbsApprove()));
        }
        return projectProfile;
    }

    /**
     * 年度单证核查立项-作废前置校验
     * 1、年度单证核查项目是否存在，不存在时，直接抛出错误
     * 2、状态非"审核"，不允许作废
     * @param id {年度单证核查项目序号}
     */
    public InspectProjectProfile checkVoidProjectPre(Long id){
        // 校验是否存在日常审单核查任务
        InspectProjectProfile ret = getIfExistInspectProject(id);
        // 状态非"审核"，不允许作废
        if (!TlConsUtilV2.PROJECT_STATUS_SH.equals(ret.getStatus())){
            throw new BusinessException(String.format("项目序号%s的状态不是【审核】，不允许作废，请检查",id));
        }
        return ret;
    }

    /**
     * 年度单证核查立项-删除前置校验
     * 1、年度单证核查项目是否存在，不存在时，直接抛出错误
     * 2、状态非"创建"，不允许删除
     * @param id {年度单证核查项目序号}
     */
    public InspectProjectProfile checkDelProjectPre(Long id){
        // 校验是否存在日常审单核查任务
        InspectProjectProfile ret = getIfExistInspectProject(id);
        // 状态非"创建"，不允许删除
        if (!TlConsUtilV2.PROJECT_STATUS_CJ.equals(ret.getStatus())){
            throw new BusinessException(String.format("项目序号%s的状态不是【创建】，不允许删除，请检查",id));
        }
        return ret;
    }

    /**
     *  年度单证核查立项-分配核心处理
     * 1、修改edoc_inspect_project表中的inspector
     * @param dto ProjectAssignSingleDTO
     */
    @Transactional
    public void assignSingleProjectExecutor(ProjectAssignSingleDTO dto){
        InspectProjectProfile projectProfile = new InspectProjectProfile();
        projectProfile.setId(BigDecimal.valueOf(dto.getId()));
        projectProfile.setInspector(dto.getInspector());
        inspectProjectProfileMapper.updateByPrimaryKeySelective(projectProfile);
    }

    /**
     * 年度单证核查立项-批量分配执行者
     * @param idArr  年度单证核查项目序号数组
     * @param inspector 审核人
     */
    @Transactional
    public void assignBatchProjectExecutor(String[] idArr, String inspector){
        /**
         *  循环执行单笔分配
         */
        for (String idStr : idArr){
            ProjectAssignSingleDTO singleDTO = new ProjectAssignSingleDTO();
            singleDTO.setId(Long.valueOf(idStr));
            singleDTO.setInspector(inspector);
            assignSingleProjectExecutor(singleDTO);
        }
    }

    /**
     *  年度单证核查立项-立项核心处理
     *  1、年度单证核查项目状态设置为审核、写入立项日期
     *  2、税务事项通知书写入单证备案存储大对象表，如果已经存在，则先删除
     *  3、年度单证核查出口业务表的状态改为已下达、写入下达时间、下达人
     *  4、出口业务表，更新校正后的核查类型范围
     *  5、向电子税务局发送通知及其附件
     *  6、写入税务事项通知书记录表,如果存在核查序号的文件，则先删除
     *  7、生成线程池任务交(年度单证核查任务)由线程池服务处理，待企业端获取
     * @param projectNo 年度单证核查项目序号
     * @param nsrsbh 税号
     * @param noticeDTO 通知主表对象
     * @param attachDTO 通知附件对象
     * @param inspectNoticeDTO 税务事项通知书记录对象
     * @param rangeDTOS 校正核查类型范围后的业务dto
     * @param currentDate 当前时间
     */
    @Transactional
    public void approveProjectExecutor(Long projectNo,String nsrsbh,NoticeDTO noticeDTO,AttachDTO attachDTO,
                                       InspectNoticeDTO inspectNoticeDTO ,List<ProjectBusinessRangeDTO> rangeDTOS,Date currentDate){

        // 年度单证核查项目表中写入税务事项通知书内容（base64编码）
        String taxNotice = org.apache.commons.codec.binary.Base64.encodeBase64String(attachDTO.getContent());
        //base64后可能存在双引号，需要做替换空格处理，否则反序列化时会出问题
        taxNotice = taxNotice.replaceAll("\"\"","");

        // 1、年度单证核查项目状态设置为审核、写入立项日期、税务事项通知书
        InspectProjectProfile projectProfile = new InspectProjectProfile();
        projectProfile.setId(BigDecimal.valueOf(projectNo));
        projectProfile.setStatus(TlConsUtilV2.PROJECT_STATUS_SH);
        projectProfile.setApproveTime(currentDate);
        inspectProjectProfileMapper.updateByPrimaryKeySelective(projectProfile);

        // 2、税务事项通知书写入单证备案存储大对象表，如果已经存在，则先删除
        InspectStoreProfile storeProfile = new InspectStoreProfile();
        storeProfile.setType(TlConsUtilV2.INSPECT_STORE_SWSXTZS);
        storeProfile.setMainid(BigDecimal.valueOf(projectNo));
        storeProfileMapper.delete(storeProfile);
        storeProfile.setId(BigDecimal.valueOf(tpCommonService.nextVal(TlConstUtil.TABLE_INSPECT_STORE)));
        storeProfile.setRecord(taxNotice);
        storeProfile.setCjsj(currentDate);
        storeProfileMapper.insertSelective(storeProfile);

        // 3、单证核查出口业务表的状态改为已下达、写入下达时间、下达人
        InspectBusinessProfile businessProfile = new InspectBusinessProfile();
        Example example = new Example(InspectBusinessProfile.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("projectId",BigDecimal.valueOf(projectNo));
        businessProfile.setStatus(TlConstUtil.INSPECT_STATUS_RELEASE_YES);
        businessProfile.setReleaser(commonService.getCurrentUser().getCzryMc());
        businessProfile.setReleaseTime(currentDate);
        inspectBusinessProfileMapper.updateByExampleSelective(businessProfile,example);

        // 4、出口业务表，如果校正后核查类型范围发生变化，则进行更新
        if (!CollectionUtils.isEmpty(rangeDTOS)){
            for (ProjectBusinessRangeDTO item : rangeDTOS) {
                String rangeSource = item.getRangeSource();
                String rangeTarget = item.getRangeTarget();
                if (StringUtils.isNotBlank(rangeSource) && StringUtils.isNotBlank(rangeTarget) && !rangeSource.equals(rangeTarget)){
                    InspectBusinessProfile businessRangeUpdate = new InspectBusinessProfile();
                    businessRangeUpdate.setId(item.getId());
                    businessRangeUpdate.setRange(rangeTarget);
                    inspectBusinessProfileMapper.updateByPrimaryKeySelective(businessRangeUpdate);
                }
            }
        }

        //5、向电子税务局发送通知及其附件
        noticeService.publishNotice2Yun(noticeDTO);
        noticeService.publishAttach2Yun(attachDTO);

        //6、写入税务事项通知书记录表,如果存在核查序号的文件，则先删除
        InspectNoticeProfile noticeProfileDel = new InspectNoticeProfile();
        noticeProfileDel.setInspectNo(BigDecimal.valueOf(projectNo));
        noticeProfileDel.setWslx(TlConstUtil.INSPECT_NOTICE_WSLX_NDDZHC);
        noticeProfileMapper.delete(noticeProfileDel);

        InspectNoticeProfile noticeProfile = new InspectNoticeProfile();
        BeanUtils.copyProperties(inspectNoticeDTO,noticeProfile);
        noticeProfile.setNoticeid(noticeDTO.getNoticeId());
        noticeProfile.setAttachid(attachDTO.getAttachId());
        noticeProfileMapper.insertSelective(noticeProfile);

        // 7、生成线程池任务交(年度单证核查任务)由线程池服务处理，待企业端获取
        //组装任务请求报文{tblname:edoc_inspect_project,mainid:项目序号,tasktype:014}
        TaskReq taskReq = new TaskReq();
        taskReq.setTblname(TlConstUtil.TABLE_INSPECT_PROJECT);
        taskReq.setMainid(projectNo);
        taskReq.setTaskType(TlConstUtil.TASKTYPE_TASK_INSPECT_YEAR);
        taskService.taskPush(TlConstUtil.TASK_INSPECT_YEAR_GENERATE,nsrsbh, GsonUtils.getDefaultGson().toJson(taskReq));
    }

    /**
     *  年度单证核查立项-立项核心处理(针对纸质备案)
     *  1、年度单证核查项目状态设置为审核、写入立项日期
     *  2、项目下业务状态设置为已审核
     *  3、不生成年度单证核查任务
     * @param projectNo 年度单证核查项目序号
     * @param currentDate 当前时间
     */
    @Transactional
    public void approveProjectZzExecutor(Long projectNo,Date currentDate){

        // 1、年度单证核查项目状态设置为审核、写入立项日期
        InspectProjectProfile projectProfile = new InspectProjectProfile();
        projectProfile.setId(BigDecimal.valueOf(projectNo));
        projectProfile.setStatus(TlConsUtilV2.PROJECT_STATUS_SH);
        projectProfile.setApproveTime(currentDate);
        inspectProjectProfileMapper.updateByPrimaryKeySelective(projectProfile);

        // 2、项目下业务状态设置为已审核
        InspectBusinessProfile businessProfile = new InspectBusinessProfile();
        Example example = new Example(InspectBusinessProfile.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("projectId",BigDecimal.valueOf(projectNo));
        businessProfile.setStatus(TlConstUtil.INSPECT_STATUS_VERITY);
        businessProfile.setXgsj(currentDate);
        inspectBusinessProfileMapper.updateByExampleSelective(businessProfile,example);
    }

    /**
     *  年度单证核查立项-作废核心处理
     * 1、删除项目表(edoc_inspect_project)，并把项目表数据迁移到项目作废表中，同时设置该表的作废信息(作废人、作废时间、作废标志)
     * 2、删除项目下的出口业务数据(edoc_inspect_business)
     * 3、数字化备案时，生成线程池任务(年度单证核查作废的任务)交由线程池服务处理，待企业端获取
     * @param id  年度单证核查项目序号
     * @param profile  InspectProjectProfile
     */
    @Transactional
    public void voidProjectExecutor(Long id,InspectProjectProfile profile){
        // 1、删除项目表，并把项目表数据迁移到项目作废表中，同时设置该表的作废信息(作废人、作废时间、作废标志)
        InspectProjectProfile delete = new InspectProjectProfile();
        delete.setId(BigDecimal.valueOf(id));
        inspectProjectProfileMapper.deleteByPrimaryKey(delete);

        InspectProjectDelProfile projectDelProfile = new InspectProjectDelProfile();
        BeanUtils.copyProperties(profile,projectDelProfile);
        InspectProjectDelProfile projectDelProfileRet = inspectProjectDelProfileMapper.selectByPrimaryKey(projectDelProfile);
        projectDelProfile.setVoider(commonService.getCurrentUser().getCzryMc());
        projectDelProfile.setVoidFlag(TlConsUtilV2.VOID_FLAG_YZF);
        projectDelProfile.setVoidTime(CommonService.getCurrentTime());
        if (projectDelProfileRet == null){
            inspectProjectDelProfileMapper.insertSelective(projectDelProfile);
        } else {
            inspectProjectDelProfileMapper.updateByPrimaryKeySelective(projectDelProfile);
        }

        // 2、删除项目下的出口业务数据(edoc_inspect_business)
        InspectBusinessProfile businessProfile = new InspectBusinessProfile();
        businessProfile.setProjectId(BigDecimal.valueOf(id));
        inspectBusinessProfileMapper.delete(businessProfile);

        // 3、数字化备案时，生成线程池任务交由线程池服务处理，待企业端获取
        //生成任务,交给线程池服务处理
        if (TlConsUtilV2.INSPECT_BALX_SZH.equals(profile.getBalx())){
            //组装任务请求报文{tblname:edoc_inspect_project,mainid:项目序号,tasktype:015}
            TaskReq taskReq = new TaskReq();
            taskReq.setTblname(TlConstUtil.TABLE_INSPECT_PROJECT);
            taskReq.setMainid(id);
            taskReq.setTaskType(TlConstUtil.TASKTYPE_INSPECT_YEAR_WITHDRAW);
            //生成核查任务
            taskService.taskPush(TlConstUtil.TASK_INSPECT_YEAR_WITHDRAW_GENERATE,profile.getNsrsbh(), GsonUtils.getDefaultGson().toJson(taskReq));
        }
    }

    /**
     * 年度单证核查立项-批量作废执行者
     * @param inspectProjectMap  单证核查项目{key=项目序号，value=项目对象}
     */
    @Transactional
    public void voidBatchProjectExecutor( Map<String,InspectProjectProfile> inspectProjectMap){
        /**
         *  循环执行单笔作废
         */
        for (Map.Entry<String, InspectProjectProfile> entry : inspectProjectMap.entrySet()) {
            // 年度单证核查项目序号
            Long id = Long.valueOf(entry.getKey());
            // 项目对象
            InspectProjectProfile projectProfile = entry.getValue();
            voidProjectExecutor(id,projectProfile);
        }
    }

    /**
     *  年度单证核查立项-删除核心处理
     * 1、删除项目表，同时删除下属的出口业务信息
     * @param id  年度单证核查项目序号
     */
    @Transactional
    public void delProjectExecutor(Long id){
        // 1、删除项目表，同时删除下属的出口业务信息
        InspectProjectProfile delete = new InspectProjectProfile();
        delete.setId(BigDecimal.valueOf(id));
        inspectProjectProfileMapper.deleteByPrimaryKey(delete);

        InspectBusinessProfile businessProfile = new InspectBusinessProfile();
        businessProfile.setProjectId(BigDecimal.valueOf(id));
        inspectBusinessProfileMapper.delete(businessProfile);
    }

    /**
     *  年度单证核查立项-删除核心处理
     *  调用单笔删除方法
     * @param idArr  年度单证核查项目序号数组
     */
    @Transactional
    public void delBatchProjectExecutor(String[] idArr){
        /**
         *  循环执行单笔删除
         */
        for (String idStr : idArr){
            delProjectExecutor(Long.valueOf(idStr));
        }
    }

    /**
     * 校验是否存在年度单证核查项目，存在时返回
     * @param id 年度单证核查项目序号
     * @return 年度单证核查项目
     */
    public InspectProjectProfile getIfExistInspectProject(Long id){
        InspectProjectProfile profileRequest = new InspectProjectProfile();
        profileRequest.setId(new BigDecimal(id));
        InspectProjectProfile profileResponse = inspectProjectProfileMapper.selectByPrimaryKey(profileRequest);
        if (profileResponse == null){
            throw new BusinessException(String.format("项目序号%s不存在年度单证核查项目，请检查",id));
        }
        return profileResponse;
    }

    /**
     * 校验是否存在年度单证核查业务，存在时返回
     * @param id 年度单证核查业务序号
     * @return 年度单证核查业务
     */
    public InspectBusinessProfile getIfExistInspectBusiness(Long id){
        InspectBusinessProfile profileRequest = new InspectBusinessProfile();
        profileRequest.setId(new BigDecimal(id));
        InspectBusinessProfile profileResponse = inspectBusinessProfileMapper.selectByPrimaryKey(profileRequest);
        if (profileResponse == null){
            throw new BusinessException(String.format("序号%s不存在年度单证核查业务数据，请检查",id));
        }
        return profileResponse;
    }

    /**
     * 校验是否存在年度单证核查业务，存在时返回
     * @param projectId 年度单证核查项目序号
     * @return 年度单证核查业务
     */
    public List<InspectBusinessProfile> getIfExistInspectBusinessList(Long projectId){
        InspectBusinessProfile businessRequest = new InspectBusinessProfile();
        businessRequest.setProjectId(BigDecimal.valueOf(projectId));
        List<InspectBusinessProfile> businessProfileList = inspectBusinessProfileMapper.select(businessRequest);
        if (CollectionUtils.isEmpty(businessProfileList)){
            throw new BusinessException(String.format("项目序号%s没有出口业务，请检查",projectId));
        }
        return businessProfileList;
    }
}
