package com.tl.bjts.swgl.cxfw.controller;


import com.google.gson.Gson;
import com.tl.bjts.swgl.cxfw.annotation.TLParam;
import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.ResultCode;
import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.domain.RcglSdqyModel;
import com.tl.bjts.swgl.cxfw.model.dto.rcgl.SdqyDTO;
import com.tl.bjts.swgl.cxfw.model.dto.rcgl.SdqyUpdateDTO;
import com.tl.bjts.swgl.cxfw.model.vo.GlxtBbShxtDjxxVO;
import com.tl.bjts.swgl.cxfw.service.ExportService;
import com.tl.bjts.swgl.cxfw.service.RcglService;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import com.tl.bjts.swgl.cxfw.utils.JxlExcelUtil;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

/**
 * 日常管理试点企业控制器
 */
@RequestMapping("sdqy")
@RestController
public class RcglSdqyController extends TLBaseController {


    @Autowired
    CommonService commonService;

    @Autowired
    ExportService exportService;

    @Autowired
    RcglService rcglService;

    @Autowired
    AppProperties appProperties;

    /**
     * 查询试点企业
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("list")
    public SimpleResult querySdqyList(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        SdqyDTO dto =getParam(request.getInputStream(), SdqyDTO.class);
        String qxdm = commonService.getQxdm();
        if(qxdm.length()<=5){
            dto.setQxdm(qxdm);
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }else {
            dto.setQxdm(commonService.getCurrentUser().getSwjgDm());
        }
        commonService.setPageParam(dto);
        rtn.setData(dealPageInfo(rcglService.querySdqyList(dto)));
        return rtn;
    }


    /**
     * 查询试点企业
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("update")
    public SimpleResult updteSdqyList(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        SdqyUpdateDTO dto =getParam(request.getInputStream(), SdqyUpdateDTO.class);
        String qxdm = commonService.getQxdm();
        if(qxdm.length()<=5){
            throw new BusinessException(ResultCode.PERMISSION_DENIED);
        }
        rcglService.updteSdqyList(dto);
        return rtn;
    }


    /**
     * 新增试点企业
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("add")
    public SimpleResult addSdqyList(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        RcglSdqyModel sdqyModel =getParam(request.getInputStream(), RcglSdqyModel.class);
        String qxdm = commonService.getQxdm();
        if(qxdm.length()<=5){
            throw new BusinessException(ResultCode.PERMISSION_DENIED);
        }
        sdqyModel.setSwjgdm(commonService.getCurrentUser().getSwjgDm());
        sdqyModel.setCjr(commonService.getCurrentUser().getCzryMc());
        rcglService.saveSdqy(sdqyModel);
        return rtn;
    }



    /**
     * 试点企业模板导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("template")
    public void fxqyTemplate(String data, HttpServletRequest request, HttpServletResponse response ) throws Exception {
        String filename =("试点企业维护导入模板");
        LinkedHashMap<String, String> keyMap = new LinkedHashMap<>();
        String sheetName="sheet1";
        String templateName="SdqyTemplate.xls";

        String templatePath = "template" + File.separator + templateName ;
        ClassPathResource resource = new ClassPathResource(templatePath);
        InputStream stream = resource.getInputStream();

        // 设置调用的方法名
        Map<String, String> methodMap = new HashMap<>();
        JxlExcelUtil jxlExcelUtil = new JxlExcelUtil();
        ServletOutputStream out = response.getOutputStream();
        try {
            jxlExcelUtil.getTemplateExcelStream(response, out,stream, filename, sheetName,keyMap,
                    new ArrayList<>(), methodMap);
        } catch (Exception e) {
            String msg = TlUtils.getErrorMsg(e);
            exportService.processErrorResponse(response,msg);
        }
    }

    /**
     * 试点企业列表导入
     * @param file
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("/import")
    public void listImport(@RequestParam("file") MultipartFile file,
                           HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        SimpleResult rtn=new SimpleResult();
        List<RcglSdqyModel> list = checkAndGetExcel(file,RcglSdqyModel.class);

        //保存数据
        rcglService.saveSdqyList(list,commonService.getCurrentUser());
        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().print(new Gson().toJson(rtn));
    }

    /**
     * 查询本级配置风险商品列表导出
     * @param data
     * @param request
     * @param response
     * @throws IOException
     */
    @PostMapping("/list/export")
    public void fxglFxsp(String data, HttpServletRequest request, HttpServletResponse response, @TLParam List<String> exual) throws IOException {
        String filename = "试点企业名单导出" + new Date().getTime();
        String reqStr = data.replace("&quot;", "\"");
        SdqyDTO dto =getParam(reqStr, SdqyDTO.class);
        try{
            String qxdm = commonService.getQxdm();
            if(qxdm.length()<=5){
                dto.setQxdm(qxdm);
            }else {
                dto.setQxdm(commonService.getCurrentUser().getSwjgDm());
            }
            dto.setSwjgdm(qxdm);
            List list = rcglService.querySdqyList(dto);
            exportService.exportExcel(filename,response, list, RcglSdqyModel.class,exual);
        }catch (Exception e){
            String msg = TlUtils.getErrorMsg(e);
            exportService.processErrorResponse(response,msg);
        }
    }

    /**
     * 查询9810预退税企业
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("list/ytsqy")
    public SimpleResult query9810YtsList(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult();
        SdqyDTO dto =getParam(request.getInputStream(), SdqyDTO.class);
        String qxdm = commonService.getQxdm();
        if(qxdm.length()<=5){
            dto.setQxdm(qxdm);
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }else {
            dto.setQxdm(commonService.getCurrentUser().getSwjgDm());
        }
        commonService.setPageParam(dto);
        rtn.setData(dealPageInfo(rcglService.query9810YtsList(dto)));
        return rtn;
    }

    @PostMapping("list/ytsqy/export")
    public void fxglFxsp(String data, HttpServletRequest request, HttpServletResponse response) throws IOException {
        String filename = "9810预退税企业导出" + new Date().getTime();
        String reqStr = data.replace("&quot;", "\"");
        SdqyDTO dto =getParam(reqStr, SdqyDTO.class);
        try{
            String qxdm = commonService.getQxdm();
            if(qxdm.length()<=5){
                dto.setQxdm(qxdm);
                dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
            }else {
                dto.setQxdm(commonService.getCurrentUser().getSwjgDm());
            }
            List list = rcglService.query9810YtsList(dto);
            if (list.size() > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            exportService.exportExcel(filename,response, list, GlxtBbShxtDjxxVO.class,null);
        }catch (Exception e){
            String msg = TlUtils.getErrorMsg(e);
            exportService.processErrorResponse(response,msg);
        }
    }


}
