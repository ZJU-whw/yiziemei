package com.tl.bjts.swgl.dzba.controller;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.ResultCode;
import com.tl.bjts.swgl.dzba.model.SimpleResult;
import com.tl.bjts.swgl.dzba.model.domain.ExamineBusinessProfile;
import com.tl.bjts.swgl.dzba.model.domain.TreeNode;
import com.tl.bjts.swgl.dzba.model.dto.apply.ApplyNotQueryDTO;
import com.tl.bjts.swgl.dzba.model.dto.apply.ApplyQueryDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.InspectQueryDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.InspectReviewQueryDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.daily.InspectDailyQueryDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.*;
import com.tl.bjts.swgl.dzba.model.dto.inspect.year.InspectYearQueryDTO;
import com.tl.bjts.swgl.dzba.model.dto.record.RecordQueryDTO;
import com.tl.bjts.swgl.dzba.model.dto.record.SdhcQueryDTO;
import com.tl.bjts.swgl.dzba.model.vo.apply.ApplyNotQueryVO;
import com.tl.bjts.swgl.dzba.model.vo.apply.ApplyQueryVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.InspectQueryVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.InspectReviewQueryVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.daily.InspectDailyQueryVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.stat.InspectDistrictStatVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.stat.InspectSeparateStatVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.stat.InspectTaskStatVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.year.InspectYearProjectVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.year.InspectYearQueryVO;
import com.tl.bjts.swgl.dzba.model.vo.record.RecordQueryVO;
import com.tl.bjts.swgl.dzba.model.vo.stat.*;
import com.tl.bjts.swgl.dzba.service.*;
import com.tl.bjts.swgl.dzba.service.impl.CommonService;
import com.tl.bjts.swgl.dzba.utils.DateUtilSelf;
import com.tl.bjts.swgl.dzba.utils.TlConsUtilV2;
import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import com.tl.bjts.swgl.dzba.utils.TlUtils;
import com.tl.bjts.swgl.general.cache.local.RedisCacheManager;
import com.tl.common.ext.service.TlExcelService;
import com.tl.common.ext.utils.BaseController;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.utils.DateTimeUtils;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@RequestMapping("export")
@RestController
public class ExportController extends BaseController {
    private final String callback= "<script>top.tools.info(\"%s\");</script>";
    private String getJsCallback(String message){
        return String.format(callback,message);
    }
    @Autowired
    IApplyService applyService;
    @Autowired
    IRecordService recordService;
    @Autowired
    IInspectService inspectService;
    @Autowired
    AppProperties appProperties;
    @Autowired
    CommonService commonService;
    @Autowired
    IInspectDailyService dailyService;
    @Autowired
    IInspectYearService yearService;

    /**
     * 开通数字化单证备案企业查询
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("apply")
    public void applyExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="开通数字化单证备案企业查询";
        String reqStr = data.replace("&quot;", "\"");
        ApplyQueryDTO dto = getParam(reqStr, ApplyQueryDTO.class);
        try {
            if (applyService.queryApplyCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<ApplyQueryVO> retList=proxy.transferDictCode2Name(applyService.queryApplyList(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            TlExcelService.exportExcel(filename,response, retList,ApplyQueryVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 未开通数字化单证备案企业查询
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("apply/not")
    public void applyNotExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="未开通数字化单证备案企业查询";
        String reqStr = data.replace("&quot;", "\"");
        ApplyNotQueryDTO dto = getParam(reqStr, ApplyNotQueryDTO.class);
        try {
            // 从redis中获取
//            try{
//                retList= RedisCacheManager.intance().getCache(TlConstUtil.CACHE_APPLY_NOT).getObject(new Gson().toJson(dto),new TypeToken<List<ApplyNotQueryVO>>(){}.getType());
//            }catch (Exception e){
//
//            }
            // 牵涉到分页，不能使用redis缓存
            List<ApplyNotQueryVO> retList=proxy.transferDictCode2Name(applyService.listApplyNot(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            TlExcelService.exportExcel(filename,response, retList,ApplyNotQueryVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 单证备案情况查询导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("record")
//    @RequiresPermissions(PerConst.F_DZZMRZCX_DC)
    public void recordExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="单证备案情况查询";
        String reqStr = data.replace("&quot;", "\"");
        RecordQueryDTO dto = getParam(reqStr, RecordQueryDTO.class);
        try {
            if (recordService.queryRecordCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<RecordQueryVO> retList=proxy.transferDictCode2Name(recordService.queryRecordList(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            TlExcelService.exportExcel(filename,response, retList,RecordQueryVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 单证备案情况查询导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("sdhc")
    public void sdhcExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="审单核查情况查询";
        String reqStr = data.replace("&quot;", "\"");
        SdhcQueryDTO dto = getParam(reqStr, SdhcQueryDTO.class);
        try {
            List<ExamineBusinessProfile> retList=proxy.transferDictCode2Name(recordService.querySdhcList(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            if (retList.size() > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            TlExcelService.exportExcel(filename,response, retList,ExamineBusinessProfile.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 单证核查管理导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("inspect")
//    @RequiresPermissions(PerConst.F_DZZMRZCX_DC)
    public void inspectExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="单证核查管理";
        String reqStr = data.replace("&quot;", "\"");
        InspectQueryDTO dto = getParam(reqStr, InspectQueryDTO.class);
        try {
            if (inspectService.queryInspectCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<InspectQueryVO> retList=proxy.transferDictCode2Name(inspectService.queryInspectList(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            TlExcelService.exportExcel(filename,response, retList,InspectQueryVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 单证核查情况查询导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("inspect/review")
    public void inspectReviewExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="单证核查情况查询";
        String reqStr = data.replace("&quot;", "\"");
        InspectReviewQueryDTO dto = getParam(reqStr, InspectReviewQueryDTO.class);
        try {
            if (inspectService.queryInspectReviewCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<InspectReviewQueryVO> retList=proxy.transferDictCode2Name(inspectService.queryInspectReviewList(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            TlExcelService.exportExcel(filename,response, retList,InspectReviewQueryVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 单证核查结果分类统计导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("inspect/stat")
    public void inspectStatExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="单证核查结果分类统计";
        String reqStr = data.replace("&quot;", "\"");
        InspectTaskStatDTO dto = getParam(reqStr, InspectTaskStatDTO.class);
        try {
            List<InspectTaskStatVO> retList=proxy.transferDictCode2Name(inspectService.queryInspectStatList(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            TlExcelService.exportExcel(filename,response, retList,InspectTaskStatVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 单证核查结果分户统计导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("inspect/stat/separate")
    public void inspectStatSeparateExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="单证核查结果分户统计";
        String reqStr = data.replace("&quot;", "\"");
        InspectSeparateStatDTO dto = getParam(reqStr, InspectSeparateStatDTO.class);
        try {
            List<InspectSeparateStatVO> retList=proxy.transferDictCode2Name(inspectService.queryInspectSeparateStatList(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            TlExcelService.exportExcel(filename,response, retList,InspectSeparateStatVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 各地区单证备案情况统计导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("inspect/stat/district")
    public void inspectStatDistrictExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="各地区单证备案情况统计";
        try {
            //获取登录人的税务机关代码
            String sjSwjgDm = commonService.getCurrentUser().getSwjgDm();
            List<InspectDistrictStatVO> retList = null;
            // 从redis中获取
            try{
                retList = RedisCacheManager.intance().getCache(TlConstUtil.CACHE_DISTRICT_STAT).getObject(sjSwjgDm,new TypeToken<List<InspectDistrictStatVO>>(){}.getType());
            }catch (Exception e){

            }
            if(retList == null || CollectionUtils.isEmpty(retList)){
                //获取列表数据
                 retList = inspectService.queryInspectDistrictStatList();
                if(CollectionUtils.isEmpty(retList)){
                    throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
                }
            }
            TlExcelService.exportExcel(filename,response, retList,InspectDistrictStatVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 日常审单查询-导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("inspect/daily/query")
    public void inspectDailyQueryExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="日常审单查询";
        String reqStr = data.replace("&quot;", "\"");
        InspectDailyQueryDTO dto = getParam(reqStr, InspectDailyQueryDTO.class);
        try {
            if (dailyService.countInspectDailyQuery(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<InspectDailyQueryVO> retList=proxy.transferDictCode2Name(dailyService.listInspectDailyQuery(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            TlExcelService.exportExcel(filename,response, retList,InspectDailyQueryVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     *  年度单证核查-立项-导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("inspect/year/project")
    public void inspectYearProjectExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="年度单证核查立项";
        String reqStr = data.replace("&quot;", "\"");
        InspectYearQueryDTO dto = getParam(reqStr, InspectYearQueryDTO.class);
        try {
            if (yearService.countInspectYearProject(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<InspectYearProjectVO> retList=proxy.transferDictCode2Name(yearService.listInspectYearProject(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            TlExcelService.exportExcel(filename,response, retList,InspectYearProjectVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     *  年度单证核查-审核-导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("inspect/year/examine")
    public void inspectYearExamineExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="年度单证核查审核";
        String reqStr = data.replace("&quot;", "\"");
        InspectYearQueryDTO dto = getParam(reqStr, InspectYearQueryDTO.class);
        dto.setQueryType(TlConsUtilV2.INSPECT_YEAR_QUERY_SH);
        try {
            if (yearService.countInspectYearQuery(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<InspectYearQueryVO> retList=proxy.transferDictCode2Name(yearService.listInspectYearQuery(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            TlExcelService.exportExcel(filename,response, retList,InspectYearQueryVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 日常审单核查情况统计导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("stat/inspect/daily")
    public void statInspectDailyExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="日常审单核查情况统计";
        String reqStr = data.replace("&quot;", "\"");
        InspectStatV2DTO dto = getParam(reqStr, InspectStatV2DTO.class);
        try {
            List<StatInspectDailyVO> retList= dailyService.statInspectDaily(dto);
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            TlExcelService.exportExcel(filename,response, retList,StatInspectDailyVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 日常审单核查情况统计导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("stat/inspect/daily/month")
    public void statInspectDailyMonthExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="审单核查情况(月度)统计";
        String reqStr = data.replace("&quot;", "\"");
        InspectStatV2DTO dto = getParam(reqStr, InspectStatV2DTO.class);
        try {
            StatInspectDailyMonthVO vo= dailyService.statInspectDailyMonth(dto);
            if(vo == null || CollectionUtils.isEmpty(vo.getStatData())){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            TlExcelService.exportExcel(filename,response, vo.getStatData(),StatInspectDailyMonthVO.StatData.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 日常审单核查情况(分户)统计
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("stat/inspect/daily/separate")
    public void statInspectDailySeparateExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="日常审单核查情况(分户)统计";
        String reqStr = data.replace("&quot;", "\"");
        InspectStatV2DTO dto = getAndCheckParam(reqStr, InspectStatV2DTO.class);
        try {
            List<StatInspectDailySepVO> retList= proxy.transferDictCode2Name(dailyService.statInspectDailySeparate(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            TlExcelService.exportExcel(filename,response, retList,StatInspectDailySepVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 年度单证核查工作考核统计
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("stat/inspect/year")
    public void statInspectYearExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="年度单证核查工作考核统计";
        String reqStr = data.replace("&quot;", "\"");
        InspectTjndV2DTO dto = getAndCheckParam(reqStr, InspectTjndV2DTO.class);
        try {
            List<StatInspectYearVO> retList = null;
            // 从redis中获取
            try{
                retList= RedisCacheManager.intance().getCache(TlConstUtil.CACHE_INSPECT_YEAR_STAT).getObject(new Gson().toJson(dto),new TypeToken<List<StatInspectYearVO>>(){}.getType());
            }catch (Exception e){

            }
            if(retList == null || CollectionUtils.isEmpty(retList)){
                 retList = yearService.statInspectYear(dto);
                if(CollectionUtils.isEmpty(retList)){
                    throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
                }
            }
            TlExcelService.exportExcel(filename,response, retList,StatInspectYearVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 单证备案推广情况统计
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("stat/inspect/spread")
    public void statInspectSpreadExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="单证备案推广情况统计";
        String reqStr = data.replace("&quot;", "\"");
        InspectTjnyV2DTO dto = getAndCheckParam(reqStr, InspectTjnyV2DTO.class);
        try {
            List<StatInspectSpreadVO> retList= null;
            // 从redis中获取
            try{
                retList= RedisCacheManager.intance().getCache(TlConstUtil.CACHE_SPREAD_STAT).getObject(new Gson().toJson(dto),new TypeToken<List<StatInspectSpreadVO>>(){}.getType());
            }catch (Exception e){

            }
            if(retList == null || CollectionUtils.isEmpty(retList)){
                retList = yearService.statInspectSpread(dto);
                if(CollectionUtils.isEmpty(retList)){
                    throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
                }
            }
            TlExcelService.exportExcel(filename,response, retList,StatInspectSpreadVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 备案单证数字化管理成果统计
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("stat/inspect/outcome")
    public void statInspectOutcomeExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="备案单证数字化管理成果统计";
        String reqStr = data.replace("&quot;", "\"");
        InspectStatSbqDTO dto = getAndCheckParam(reqStr, InspectStatSbqDTO.class);
        try {
            List<StatInspectOutcomeVO> retList= null;
            // 从redis中获取
            try{
                retList= RedisCacheManager.intance().getCache(TlConstUtil.CACHE_SPREAD_STAT).getObject(new Gson().toJson(dto),new TypeToken<List<StatInspectOutcomeVO>>(){}.getType());
            }catch (Exception e){

            }
            if(retList == null || CollectionUtils.isEmpty(retList)){
                retList = yearService.statInspectOutcome(dto);
                if(CollectionUtils.isEmpty(retList)){
                    throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
                }
            }
            TlExcelService.exportExcel(filename,response, retList,StatInspectOutcomeVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 备案单证数字化管理情况分析
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("stat/inspect/analysis")
    public void statInspectAnalysisExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="备案单证数字化管理情况分析";
        String reqStr = data.replace("&quot;", "\"");
        InspectStatSbqDTO dto = getAndCheckParam(reqStr, InspectStatSbqDTO.class);
        try {
            List<StatInspectAnalysisVO> retList= null;
            // 从redis中获取
            try{
                retList= RedisCacheManager.intance().getCache(TlConstUtil.CACHE_SPREAD_STAT).getObject(new Gson().toJson(dto),new TypeToken<List<StatInspectAnalysisVO>>(){}.getType());
            }catch (Exception e){

            }
            if(retList == null || CollectionUtils.isEmpty(retList)){
                retList = yearService.statInspectAnalysis(dto);
                if(CollectionUtils.isEmpty(retList)){
                    throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
                }
            }
            TlExcelService.exportExcel(filename,response, retList,StatInspectAnalysisVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     *  获取税务机关树
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("readtree")
    public SimpleResult readjson(HttpServletRequest request) throws Exception {
        SimpleResult result=new SimpleResult();
        List<TreeNode> list=new ArrayList<>();
        String qxSwjg=commonService.getQxdm();
        Map dto =getParam(request.getInputStream(), Map.class);
        //获取税务机关树的类型(前端如果不传递该值，默认为4级树节点，例如税务所等)
        String nodeType = TlConstUtil.SWJG_TREE_FOUR;
        if(dto != null){
            nodeType = (String)dto.get("nodeType");
        }

        String[] var1=qxSwjg.split(",");
        if (var1.length>1){
            for (int i=0;i<var1.length;i++){
                list.addAll(commonService.getTsjgTree(TlUtils.getPreSwjgdm(var1[i]),nodeType));
            }
        }else {
            list=commonService.getTsjgTree(TlUtils.getPreSwjgdm(qxSwjg),nodeType);
        }
        result.setData(list);
        return result;
    }

}
