package com.tl.bjts.swgl.cxfw.controller;


import com.google.gson.reflect.TypeToken;
import com.tl.bjts.swgl.cxfw.annotation.TLParam;
import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.ResultCode;
import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.domain.RcglCqwsbDataModel;
import com.tl.bjts.swgl.cxfw.model.domain.SysUser;
import com.tl.bjts.swgl.cxfw.model.dto.cqwsb.CqWsbDTO;
import com.tl.bjts.swgl.cxfw.model.dto.cqwsb.FjUpdateDTO;
import com.tl.bjts.swgl.cxfw.model.vo.cqwsb.DocQueryVO;
import com.tl.bjts.swgl.cxfw.model.vo.cqwsb.ShmxTjVo;
import com.tl.bjts.swgl.cxfw.service.CqwsbService;
import com.tl.bjts.swgl.cxfw.service.ExportService;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import com.tl.bjts.swgl.cxfw.utils.EasyExcelExportUtils;
import com.tl.bjts.swgl.cxfw.utils.TlConst;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.common.ext.utils.StringUtils;
import com.tl.common.ext.utils.TlDateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

/**
 * @description 长期未申报控制器
 * @author: Mamf
 * @date: 2024/7/11 15:16
 */
@RequestMapping("cqwsb")
@RestController
public class CqwsbController extends TLBaseController{

    private static final Logger LOGGER = LoggerFactory.getLogger(CqwsbController.class);

    @Autowired
    CommonService commonService;

    @Autowired
    CqwsbService cqwsbService;

    @Autowired
    ExportService exportService;

    @Autowired
    AppProperties appProperties;

    /**
     * 依职权处理列表
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("yzqcl/list")
    public SimpleResult yzqclList(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        CqWsbDTO dto =getParam(request.getInputStream(), CqWsbDTO.class);
        dto.setQxdm(commonService.getQxdm());
        if(!StringUtils.isEmpty(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }
        commonService.setPageParam(dto);
        List list = super.transferDictCode(cqwsbService.queryYzqclList(dto));
        rtn.setData(dealPageInfo(list));
        return rtn;
    }

    /**
     * 依职权处理已处理列表
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("yzqcl/ycl/list")
    public SimpleResult yzqclYclList(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        CqWsbDTO dto =getParam(request.getInputStream(), CqWsbDTO.class);
        dto.setQxdm(commonService.getQxdm());
        if(!StringUtils.isEmpty(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }
        commonService.setPageParam(dto);
        List list = super.transferDictCode(cqwsbService.queryYzqclYclList(dto));
        rtn.setData(dealPageInfo(list));
        return rtn;
    }

    /**
     * 依职权处理
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("yzqcl/submit")
    public SimpleResult yzqcl(HttpServletRequest request) throws IOException {
        SimpleResult rtn = new SimpleResult();
        CqWsbDTO dto =getParam(request.getInputStream(), CqWsbDTO.class);
        cqwsbService.submitYzqcl(dto.getCkpzs(),dto.getZmtbz(),commonService.getCurrentUser());
        return rtn;
    }

    /**
     * 审核明细列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("shmx/list")
    public SimpleResult shmxList(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        CqWsbDTO dto =getParam(request.getInputStream(), CqWsbDTO.class);
        dto.setQxdm(commonService.getQxdm());
        if(!StringUtils.isEmpty(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }
        commonService.setPageParam(dto);
        List list = super.transferDictCode(cqwsbService.queryShmxList(dto));
        rtn.setData(dealPageInfo(list));
        return rtn;
    }

    /**
     * 审核明细查询列表导出
     * @param data
     * @param request
     * @param response
     * @throws IOException
     */
    @PostMapping("shmx/list/export")
    public void shmxListExport(String data, HttpServletRequest request, HttpServletResponse response, @TLParam List<String> exual) throws IOException {
        String filename = "审核明细查询" + new Date().getTime();
        String reqStr = data.replace("&quot;", "\"");
        CqWsbDTO dto =getParam(reqStr, CqWsbDTO.class);
        try{
            dto.setQxdm(commonService.getQxdm());
            if(!StringUtils.isEmpty(dto.getSwjgdm())){
                dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
            }
            int size = cqwsbService.countShmxList(dto);
            if(size>appProperties.getCqwsbExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getCqwsbExportDataSize() + "条导出)");
            }

            List list = super.transferDictCode(cqwsbService.queryShmxList(dto));
            exportService.exportExcel(filename,response, list, RcglCqwsbDataModel.class,exual);
        }catch (Exception e){
            String msg = TlUtils.getErrorMsg(e);
            exportService.processErrorResponse(response,msg);
        }
    }

    /**
     * 待审核明细列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("wsh/shmx/list")
    public SimpleResult wshShmxList(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        CqWsbDTO dto =getParam(request.getInputStream(), CqWsbDTO.class);
        dto.setQxdm(commonService.getQxdm());
        if(!StringUtils.isEmpty(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }
        commonService.setPageParam(dto);
        List list = super.transferDictCode(cqwsbService.queryWshShmxList(dto));
        rtn.setData(dealPageInfo(list));
        return rtn;
    }

    /**
     * 待审核明细列表查询导出
     * @param data
     * @param request
     * @param response
     * @throws IOException
     */
    @PostMapping("wsh/shmx/list/export")
    public void cqwsbMxshDsh(String data, HttpServletRequest request, HttpServletResponse response, @TLParam List<String> exual) throws IOException {
        String filename = "长期未申报待审核业务处理_" + new Date().getTime();
        String reqStr = data.replace("&quot;", "\"");
        CqWsbDTO dto =getParam(reqStr, CqWsbDTO.class);
        try{
            dto.setQxdm(commonService.getQxdm());
            if(!StringUtils.isEmpty(dto.getSwjgdm())){
                dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
            }
            int size = cqwsbService.countWshShmxList(dto);
            if(size>appProperties.getCqwsbExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getCqwsbExportDataSize() + "条导出)");
            }

            List list = super.transferDictCode(cqwsbService.queryWshShmxList(dto));
            exportService.exportExcel(filename,response, list, RcglCqwsbDataModel.class,exual);
        }catch (Exception e){
            String msg = TlUtils.getErrorMsg(e);
            exportService.processErrorResponse(response,msg);
        }
    }


    /**
     * 审核查询回退日志
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("shmx/htrz/list")
    public SimpleResult shmxHtrzList(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        CqWsbDTO dto =getParam(request.getInputStream(), CqWsbDTO.class);
        dto.setQxdm(commonService.getQxdm());
        if(!StringUtils.isEmpty(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }
        commonService.setPageParam(dto);
        List list = super.transferDictCode(cqwsbService.queryShmxHtrzList(dto));
        rtn.setData(dealPageInfo(list));
        return rtn;
    }

    /**
     * 审核提交
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("shmx/submit")
    public SimpleResult submitShmx(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        RcglCqwsbDataModel dto =getParam(request.getInputStream(), RcglCqwsbDataModel.class);
        cqwsbService.submitShmx(dto,commonService.getCurrentUser());
        return rtn;
    }

    /**
     * 单条机审
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("shmx/submit/js")
    public SimpleResult submitShmxJs(HttpServletRequest request) throws IOException {
        LOGGER.info("【人工发起机审请求...】");
        SimpleResult rtn = new SimpleResult();
        RcglCqwsbDataModel dto =getParam(request.getInputStream(), RcglCqwsbDataModel.class);
        String lockId = cqwsbService.lockCqwsbZdshTask(dto.getDjxh(),dto.getCkbgdh());
        LOGGER.info("【锁定任务】-DJXH:{}-CKBGDH:{}",dto.getDjxh(),dto.getCkbgdh());
        cqwsbService.executeCqwsbZdshTask4Single(lockId,dto.getDjxh(),dto.getCkbgdh());
        LOGGER.info("【完成机审】-DJXH:{}-CKBGDH:{}",dto.getDjxh(),dto.getCkbgdh());
        return rtn;
    }

    /**
     * 批量审核提交
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("shmx/submit/multi")
    public SimpleResult submitShmxMulti(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        List<RcglCqwsbDataModel> dataModels = getParam(request.getInputStream(), new TypeToken<List<RcglCqwsbDataModel>>() {
        }.getType());
        cqwsbService.submitShmxMultiProcess(dataModels,commonService.getCurrentUser());
        return rtn;
    }


    /**
     * 审核统计
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("shmx/tj/list")
    public SimpleResult shmxTjList(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        CqWsbDTO dto =getParam(request.getInputStream(), CqWsbDTO.class);
        commonService.setPageParam(dto);
        rtn.setData(dealPageInfo(cqwsbService.queryShmxTjList(dto,commonService.getCurrentUser())));

        return rtn;
    }

    /**
     * 审核统计导出
     * @param data
     * @param request
     * @param response
     * @throws IOException
     */
    @PostMapping("shmx/tj/list/export")
    public void shmxTjListExport(String data, HttpServletRequest request, HttpServletResponse response, @TLParam List<String> exual) throws IOException {
        String filename = "审核明细统计" + new Date().getTime();
        String reqStr = data.replace("&quot;", "\"");
        CqWsbDTO dto =getParam(reqStr, CqWsbDTO.class);
        try{
            dto.setQxdm(commonService.getQxdm());

            int size = cqwsbService.countShmxTjList(dto,commonService.getCurrentUser());
            if(size>appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }

            List list = super.transferDictCode(cqwsbService.queryShmxTjList(dto,commonService.getCurrentUser()));
            exportService.exportExcel(filename,response, list, ShmxTjVo.class,exual);
        }catch (Exception e){
            LOGGER.error("导出出错:",e);
            String msg = TlUtils.getErrorMsg(e);
            exportService.processErrorResponse(response,msg);
        }
    }

    /**
     * "不适用出口退免税政策出口明细结果表"查询统计
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("bsyck/tj/list")
    public SimpleResult bsyckTjList(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        CqWsbDTO dto =getParam(request.getInputStream(), CqWsbDTO.class);
        commonService.setPageParam(dto);
        rtn.setData(dealPageInfo(cqwsbService.queryBsyckTjList(dto,commonService.getCurrentUser())));

        return rtn;
    }


    @PostMapping("bsyck/tj/list/export")
    public void exportBsyckTjExcel(String data, HttpServletResponse response) throws IOException {
        String reqStr = data.replace("&quot;", "\"");
        CqWsbDTO dto = getParam(reqStr, CqWsbDTO.class);

        SysUser currentUser = commonService.getCurrentUser();
        try {

            int days = TlDateUtils.differentDaysByDate(
                    TlDateUtils.parseString2Date(dto.getFqsjQ(),"yyyy-MM-dd"),
                    TlDateUtils.parseString2Date(dto.getFqsjZ(),"yyyy-MM-dd"));

            if(days>31){
                throw new BusinessException("查询日期区间不能超过31天！");
            }

            // 2. 查询数据（保持原有逻辑）
            dto.setType(TlConst.MX_QUERY_QYFZ);
            List<Map> groupByData = cqwsbService.queryBsyckTjList(dto, currentUser);
            dto.setType(TlConst.MX_QUERY);
            List<Map> detailData = cqwsbService.queryBsyckTjList(dto, currentUser);

            // 3. 配置响应头
            EasyExcelExportUtils.setExcelResponseHeader(response, "不适用出口退免税政策出口明细");

            // 4. 写入Excel
            EasyExcelExportUtils.writeMultiSheetExcel(response, groupByData, detailData);

        } catch (Exception e) {
            LOGGER.error("下载Excel异常：",e);
            String msg = TlUtils.getErrorMsg(e);
            exportService.processErrorResponse(response, msg);
        }
    }

    /**
     *
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("yddm/list")
    public SimpleResult ydList(HttpServletRequest request) {

        SimpleResult rtn = new SimpleResult();
        rtn.setData(cqwsbService.queryJsydList());

        return rtn;
    }


    /**
     *  查询附件列表
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("doc/list")
    public SimpleResult listSbxxDoc(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        CqWsbDTO dto = getAndCheckParam(request.getInputStream(), CqWsbDTO.class);
        if(StringUtils.isEmpty(dto.getNsrsbh()) && StringUtils.isEmpty(dto.getQybs())){
            throw new BusinessException(ResultCode.REQ_FORMAT_ERROR);
        }
        commonService.setPageParam(dto);
        //获取列表数据
        List<DocQueryVO> retList = cqwsbService.listFjDocList(dto);
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     *  修改附件调阅次数和锁定状态
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("doc/status/update")
    public SimpleResult lockDocFile(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        FjUpdateDTO dto = getAndCheckParam(request.getInputStream(), FjUpdateDTO.class);
        cqwsbService.updateStatus(dto);
        return rtn;
    }
}
