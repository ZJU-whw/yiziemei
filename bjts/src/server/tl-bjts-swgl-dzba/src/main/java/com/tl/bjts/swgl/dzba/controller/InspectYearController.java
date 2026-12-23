package com.tl.bjts.swgl.dzba.controller;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.dzba.model.ResultCode;
import com.tl.bjts.swgl.dzba.model.SimpleResult;
import com.tl.bjts.swgl.dzba.model.dto.IdDTO;
import com.tl.bjts.swgl.dzba.model.dto.common.SwjgdmDTO;
import com.tl.bjts.swgl.dzba.model.dto.dm.GbxxDTO;
import com.tl.bjts.swgl.dzba.model.dto.dm.SpdmDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.*;
import com.tl.bjts.swgl.dzba.model.dto.inspect.edit.InspectTaskAddDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.year.*;
import com.tl.bjts.swgl.dzba.model.dto.interchange.NsrsbhDTO;
import com.tl.bjts.swgl.dzba.model.vo.dm.GbxxVO;
import com.tl.bjts.swgl.dzba.model.vo.dm.HgspVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.edit.InspectTaskOpenVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.year.*;
import com.tl.bjts.swgl.dzba.service.IInspectYearService;
import com.tl.bjts.swgl.dzba.utils.TlConsUtilV2;
import com.tl.common.ext.utils.BaseController;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;

/**
 * @描述: 年度单证核查控制器
 * @作者: likun
 * @时间: 2022/2/16 17:35
 */
@RestController
@RequestMapping("inspect/year")
public class InspectYearController extends TLBaseController{
    @Autowired
    IInspectYearService yearService;

    /**
     * 年度单证核查立项-查询
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("project/list")
    public SimpleResult listInspectYearProject(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        InspectYearQueryDTO dto = getParam(request.getInputStream(), InspectYearQueryDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表数据
        List<InspectYearProjectVO> retList = proxy.transferDictCode2Name(yearService.listInspectYearProject(dto));
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     * 年度单证核查立项-获取审核人员列表
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("project/inspector/list")
    public SimpleResult listInspector(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        SwjgdmDTO dto = getAndCheckParam(request.getInputStream(), SwjgdmDTO.class);
        //获取列表数据
        List<InspectorVO> retList = yearService.listInspector(dto);
        rtn.setData(retList);
        return rtn;
    }

    /**
     *  年度单证核查立项-单笔分配
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("project/assign/single")
    public SimpleResult assignSingleProject(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        ProjectAssignSingleDTO dto = getAndCheckParam(request.getInputStream(), ProjectAssignSingleDTO.class);
        yearService.assignSingleProject(dto);
        return rtn;
    }

    /**
     *  年度单证核查立项-批量分配
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("project/assign/batch")
    public SimpleResult assignBatchProject(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        ProjectAssignBatchDTO dto = getAndCheckParam(request.getInputStream(), ProjectAssignBatchDTO.class);
        yearService.assignBatchProject(dto);
        return rtn;
    }

    /**
     *  年度单证核查立项-单笔立项
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("project/approve/single")
    public SimpleResult approveSingleProject(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        IdDTO dto = getAndCheckParam(request.getInputStream(), IdDTO.class);
        String retDesc = yearService.approveSingleProject(dto);
        rtn.setData(retDesc);
        return rtn;
    }

    /**
     *  年度单证核查立项-单笔作废
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("project/void/single")
    public SimpleResult voidSingleProject(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        IdDTO dto = getAndCheckParam(request.getInputStream(), IdDTO.class);
        yearService.voidSingleProject(dto);
        return rtn;
    }

    /**
     *  年度单证核查立项-批量作废
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("project/void/batch")
    public SimpleResult voidBatchProject(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectIdsDTO dto = getAndCheckParam(request.getInputStream(), InspectIdsDTO.class);
        yearService.voidBatchProject(dto);
        return rtn;
    }

    /**
     *  年度单证核查立项-单笔删除
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("project/del/single")
    public SimpleResult delSingleProject(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        IdDTO dto = getAndCheckParam(request.getInputStream(), IdDTO.class);
        yearService.delSingleProject(dto);
        return rtn;
    }

    /**
     *  年度单证核查立项-批量删除
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("project/del/batch")
    public SimpleResult delBatchProject(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectIdsDTO dto = getAndCheckParam(request.getInputStream(), InspectIdsDTO.class);
        yearService.delBatchProject(dto);
        return rtn;
    }

    /**
     * 获取年度单证核查项目-基础信息
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("project/baseinfo")
    public SimpleResult getInspectProjectBaseinfo(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        IdDTO dto = getAndCheckParam(request.getInputStream(), IdDTO.class);

        //获取年度单证核查项目-基础信息
        InspectProjectBaseinfoVO baseinfoVO = proxy.transferDictCode2Name(yearService.getInspectProjectBaseinfo(dto));
        rtn.setData(baseinfoVO);
        return rtn;
    }

    /**
     * 获取年度单证核查项目-出口业务信息列表
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("project/business/list")
    public SimpleResult listProjectBusiness(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        ProjectBusinessQueryDTO dto = getAndCheckParam(request.getInputStream(), ProjectBusinessQueryDTO.class);
        List<ProjectBusinessVO> retList = proxy.transferDictCode2Name(yearService.listProjectBusiness(dto));
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     * 根据税号获取年度核查基础信息
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("project/add/baseinfo")
    public SimpleResult getProjectBaseinfo4Add(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        NsrsbhDTO dto = getAndCheckParam(request.getInputStream(), NsrsbhDTO.class);
        ProjectBaseinfoAddVO baseinfoVO = proxy.transferDictCode2Name(yearService.getProjectBaseinfo4Add(dto));
        rtn.setData(baseinfoVO);
        return rtn;
    }

    /**
     * 生成年度核查项目，并抽取业务数据
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("project/business/add")
    public SimpleResult addProjectAndBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        ProjectBusinessAddDTO dto = getAndCheckParam(request.getInputStream(), ProjectBusinessAddDTO.class);
        ProjectBusinessAddVO data = yearService.addProjectAndBusiness(dto);
        rtn.setData(data);
        return rtn;
    }

    /**
     *  添加年度单证核查业务
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/add")
    public SimpleResult addYearBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectTaskAddDTO dto = getAndCheckParam(request.getInputStream(), InspectTaskAddDTO.class);
        yearService.addYearBusiness(dto);
        return rtn;
    }

    /**
     *  年度单证核查-查看业务信息
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/view")
    public SimpleResult viewInspectBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        IdDTO dto = getAndCheckParam(request.getInputStream(), IdDTO.class);
        InspectTaskOpenVO data = yearService.viewInspectBusiness(dto);
        rtn.setData(data);
        return rtn;
    }

    /**
     *  年度单证核查-保存业务信息
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/save")
    public SimpleResult saveDailyBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectBusinessSaveDTO dto = getAndCheckParam(request.getInputStream(), InspectBusinessSaveDTO.class);
        yearService.saveInspectBusiness(dto);
        return rtn;
    }

    /**
     *  年度单证核查出口业务数据-单笔删除
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/del/single")
    public SimpleResult delSingleInspectBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        IdDTO dto = getAndCheckParam(request.getInputStream(), IdDTO.class);
        yearService.delSingleInspectBusiness(dto);
        return rtn;
    }

    /**
     *  年度单证核查出口业务数据-批量删除
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/del/batch")
    public SimpleResult delBatcheInspectBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectIdsDTO dto = getAndCheckParam(request.getInputStream(), InspectIdsDTO.class);
        yearService.delBatchInspectBusiness(dto);
        return rtn;
    }

    /**
     *  年度单证核查出口业务数据-单笔退回
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/back/single")
    public SimpleResult backSingleInspectBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectBackSingleDTO dto = getAndCheckParam(request.getInputStream(), InspectBackSingleDTO.class);
        yearService.backSingleInspectBusiness(dto);
        return rtn;
    }

    /**
     *  年度单证核查出口业务数据-批量退回
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/back/batch")
    public SimpleResult backBatchInspectBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectBackBatchDTO dto = getAndCheckParam(request.getInputStream(), InspectBackBatchDTO.class);
        yearService.backBatchInspectBusiness(dto);
        return rtn;
    }

    /**
     *  年度单证核查-审核前置-获取相关的信息
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/examine/single/pre")
    public SimpleResult examineSinglePreInspectBusiness(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        IdDTO dto = getAndCheckParam(request.getInputStream(), IdDTO.class);
        rtn.setData(proxy.transferDictCode2Name(yearService.getExamineBusinessPre(dto)));
        return rtn;
    }

    /**
     *  年度单证核查-单笔审核
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/examine/single")
    public SimpleResult examineSingleInspectBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectExamineSingleDTO dto = getAndCheckParam(request.getInputStream(), InspectExamineSingleDTO.class);
        yearService.examineSingleInspectBusiness(dto);
        return rtn;
    }

    /**
     *  年度单证核查-批量审核
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/examine/batch")
    public SimpleResult examineBatchInspectBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectExamineBatchDTO dto = getAndCheckParam(request.getInputStream(), InspectExamineBatchDTO.class);
        yearService.examineBatchInspectBusiness(dto);
        return rtn;
    }

    /**
     *  年度单证核查-审核撤销
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/examine/revoke/single")
    public SimpleResult examineRevokeSingleDailyBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        IdDTO dto = getAndCheckParam(request.getInputStream(), IdDTO.class);
        yearService.examineRevokeSingleInspectBusiness(dto);
        return rtn;
    }

    /**
     * 年度单证核查审核-查询
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("examine/list")
    public SimpleResult listInspectYearExamine(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        InspectYearQueryDTO dto = getAndCheckParam(request.getInputStream(), InspectYearQueryDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        dto.setQueryType(TlConsUtilV2.INSPECT_YEAR_QUERY_SH);
        //获取列表数据
        List<InspectYearQueryVO> retList = proxy.transferDictCode2Name(yearService.listInspectYearQuery(dto));
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     * 年度单证核查复核-查询
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("review/list")
    public SimpleResult listInspectYearReview(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        InspectYearQueryDTO dto = getAndCheckParam(request.getInputStream(), InspectYearQueryDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        dto.setQueryType(TlConsUtilV2.INSPECT_YEAR_QUERY_FH);
        //获取列表数据
        List<InspectYearQueryVO> retList = proxy.transferDictCode2Name(yearService.listInspectYearQuery(dto));
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     * 年度单证核查审核-核查完成前置服务
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("examine/inspect/pre")
    public SimpleResult projectExaminePre(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectIdsDTO dto = getAndCheckParam(request.getInputStream(), InspectIdsDTO.class);
        ProjectExaminePreVO data = yearService.projectExaminePre(dto);
        rtn.setData(data);
        return rtn;
    }

    /**
         * 年度单证核查审核-单笔核查完成
         *  @param request
         *  @return
         *  @throws Exception
         */
        @PostMapping("examine/inspect/single")
        public SimpleResult projectExamineSingle(HttpServletRequest request) throws Exception {
            SimpleResult rtn = new SimpleResult();
            ProjectExamineSingleDTO dto = getAndCheckParam(request.getInputStream(), ProjectExamineSingleDTO.class);
            yearService.projectExamineSingle(dto);
            return rtn;
    }

    /**
     * 年度单证核查审核-核查完成(批量-多条)-前置-校验
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("examine/inspect/batch/check")
    public SimpleResult projectExamineBatchCheck(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectIdsDTO dto = getAndCheckParam(request.getInputStream(), InspectIdsDTO.class);
        rtn.setData(yearService.projectExamineBatchCheck(dto));
        return rtn;
    }

    /**
     * 年度单证核查审核-批量核查完成
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("examine/inspect/batch")
    public SimpleResult projectExamineBatch(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        ProjectExamineBatchDTO dto = getAndCheckParam(request.getInputStream(), ProjectExamineBatchDTO.class);
        yearService.projectExamineBatch(dto);
        return rtn;
    }

    /**
     * 年度单证核查审核-单笔发放
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("examine/issue/single")
    public SimpleResult projectIssueSingle(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        ProjectIssueSingleDTO dto = getAndCheckParam(request.getInputStream(), ProjectIssueSingleDTO.class);
        yearService.projectIssueSingle(dto);
        return rtn;
    }

    /**
     * 年度单证核查审核-批量发放
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("examine/issue/batch")
    public SimpleResult projectIssueBatch(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        ProjectIssueBatchDTO dto = getAndCheckParam(request.getInputStream(), ProjectIssueBatchDTO.class);
        yearService.projectIssueBatch(dto);
        return rtn;
    }

    /**
     * 年度单证核查复核-单笔复核完成
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("review/inspect/single")
    public SimpleResult projectReviewSingle(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        ProjectReviewSingleDTO dto = getAndCheckParam(request.getInputStream(), ProjectReviewSingleDTO.class);
        yearService.projectReviewSingle(dto);
        return rtn;
    }

    /**
     * 年度单证核查复核-批量复核完成
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("review/inspect/batch")
    public SimpleResult projectReviewBatch(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        ProjectReviewBatchDTO dto = getAndCheckParam(request.getInputStream(), ProjectReviewBatchDTO.class);
        yearService.projectReviewBatch(dto);
        return rtn;
    }

    /**
     * 年度单证核查复核-单笔退回
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("review/back/single")
    public SimpleResult projectReviewBackSingle(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        ProjectReviewSingleDTO dto = getAndCheckParam(request.getInputStream(), ProjectReviewSingleDTO.class);
        yearService.projectReviewBackSingle(dto);
        return rtn;
    }

    /**
     * 年度单证核查复核-批量退回
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("review/back/batch")
    public SimpleResult projectReviewBackBatch(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        ProjectReviewBatchDTO dto = getAndCheckParam(request.getInputStream(), ProjectReviewBatchDTO.class);
        yearService.projectReviewBackBatch(dto);
        return rtn;
    }

    /**
     * 查看税务事项通知书
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("project/file/view")
    public SimpleResult projectFileView(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        ProjectFileViewDTO dto = getAndCheckParam(request.getInputStream(), ProjectFileViewDTO.class);
        rtn.setData(yearService.projectFileView(dto));
        return rtn;
    }

    /**
     *  下载项目立项模板文件
     * @param data
     * @param request
     * @param response
     * @throws IOException
     */
    @PostMapping("project/approve/download")
    public void projectApproveDownload(String data,HttpServletRequest request, HttpServletResponse response) throws IOException {
        yearService.projectApproveDownload(response);
    }


    /**
     * 导入年度单证核查项目
     * @param file
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("project/approve/importExcel")
    public SimpleResult projectImportExcel(@RequestParam("file") MultipartFile file, HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        String fileName = file.getOriginalFilename();
        if (!fileName.endsWith(".xls")) {
            rtn.setResultCode(ResultCode.ERROR_FILE_TYPE);
            return rtn;
        }
        List <ProjectBusinessAddVO> retList = yearService.projectImportExcel(file.getInputStream());
        rtn.setData(retList);
        return rtn;
    }

    /**
     *  获取海关商品信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("dm/hgsp/list")
    public SimpleResult listHgsp(HttpServletRequest request) throws IOException {
        SimpleResult rtn = new SimpleResult();
        SpdmDTO dto = getAndCheckParam(request.getInputStream(), SpdmDTO.class);
        List<HgspVO> retList = yearService.listHgsp(dto);
        rtn.setData(retList);
        return rtn;
    }

    /**
     *  获取国别信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("dm/gbxx/get")
    public SimpleResult getGbxx(HttpServletRequest request) throws IOException {
        SimpleResult rtn = new SimpleResult();
        GbxxDTO dto = getAndCheckParam(request.getInputStream(), GbxxDTO.class);
        GbxxVO gbxxVO = yearService.getGbxx(dto);
        rtn.setData(gbxxVO);
        return rtn;
    }

    /**
     *  年度单证核查-参数配置-查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("configure/list")
    public SimpleResult listConfigure(HttpServletRequest request) throws IOException {
        SimpleResult rtn = new SimpleResult();
        List<InspectConfigureVO> retList = yearService.listConfigure();
        rtn.setData(retList);
        return rtn;
    }

    /**
     *  年度单证核查-参数配置-查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("configure/save")
    public SimpleResult saveConfigure(HttpServletRequest request) throws IOException {
        SimpleResult rtn = new SimpleResult();
        InspectConfigureDTO dto = getAndCheckParam(request.getInputStream(), InspectConfigureDTO.class);
        yearService.saveConfigure(dto);
        return rtn;
    }

}
