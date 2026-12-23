package com.tl.bjts.swgl.cxfw.controller;

import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.dto.nkgl.*;
import com.tl.bjts.swgl.cxfw.model.vo.nkgl.*;
import com.tl.bjts.swgl.cxfw.service.ExportService;
import com.tl.bjts.swgl.cxfw.service.NkglService;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.common.ext.model.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @Author whg
 * @create 2024/3/28 11:02
 * @description：
 */
@RequestMapping("/nkgl")
@RestController
public class NkglController extends TLBaseController{

    private final String callback= "<script>top.tools.info(\"%s\");</script>";

    private String getJsCallback(String message){
        return String.format(callback,message);
    }

    @Autowired
    private NkglService nkglService;

    @Autowired
    private AppProperties appProperties;

    @Autowired
    private ExportService exportService;

    @Autowired
    private CommonService commonService;

    /**
     * 查询内控风险指标
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/zb/config")
    public SimpleResult zbConfig(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        NkglZbConfigDTO dto = getAndCheckParam(request.getInputStream(),NkglZbConfigDTO.class);
        List<NkglZbConfigVO> list = nkglService.zbConfig(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 查询内控风险指标-导出
     * @param data
     * @return
     * @throws IOException
     */
    @PostMapping("/zb/config/export")
    public void zbExport(String data, HttpServletResponse response) throws IOException {
        String filename = "指标配置" + new Date().getTime();
        String reqStr = data.replace("&quot;", "\"");
        NkglZbConfigDTO dto = getAndCheckParam(reqStr,NkglZbConfigDTO.class);
        dto.setPageNo(1);
        dto.setPageSize(appProperties.getExportDataSize().intValue());
        try{
            List<NkglZbConfigVO> list = nkglService.zbConfig(dto);
            exportService.exportExcel(filename,response, list,NkglZbConfigVO.class,null);
        }catch (Exception e){
            String msg = TlUtils.getErrorMsg(e);
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(msg)
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 事前提醒信息查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/sq/query")
    public SimpleResult sqQuery(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        NkglSqQueryDTO dto = getAndCheckParam(request.getInputStream(),NkglSqQueryDTO.class);
        dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
        List<NkglSqQueryVO> list = nkglService.sqQuery(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 事前提醒信息查询-导出
     * @param data
     * @return
     * @throws IOException
     */
    @PostMapping("/sq/query/export")
    public void sqExport(String data, HttpServletResponse response) throws IOException {
        String filename = "事前提醒信息" + new Date().getTime();
        String reqStr = data.replace("&quot;", "\"");
        NkglSqQueryDTO dto = getAndCheckParam(reqStr,NkglSqQueryDTO.class);
        dto.setPageNo(1);
        dto.setPageSize(appProperties.getExportDataSize().intValue());
        try{
            dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
            List<NkglSqQueryVO> list = nkglService.sqQuery(dto);
            exportService.exportExcel(filename,response, list,NkglSqQueryVO.class,null);
        }catch (Exception e){
            String msg = TlUtils.getErrorMsg(e);
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(msg)
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 事中预警信息查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/sz/query")
    public SimpleResult szQuery(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        NkglSzQueryDTO dto = getAndCheckParam(request.getInputStream(),NkglSzQueryDTO.class);
        dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
        List<NkglSzQueryVO> list = nkglService.szQuery(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 事中预警信息查询-导出
     * @param data
     * @return
     * @throws IOException
     */
    @PostMapping("/sz/query/export")
    public void szExport(String data, HttpServletResponse response) throws IOException {
        String filename = "事中预警信息" + new Date().getTime();
        String reqStr = data.replace("&quot;", "\"");
        NkglSzQueryDTO dto = getAndCheckParam(reqStr,NkglSzQueryDTO.class);
        dto.setPageNo(1);
        dto.setPageSize(appProperties.getExportDataSize().intValue());
        try{
            dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
            List<NkglSzQueryVO> list = nkglService.szQuery(dto);
            exportService.exportExcel(filename,response, list,NkglSzQueryVO.class,null);
        }catch (Exception e){
            String msg = TlUtils.getErrorMsg(e);
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(msg)
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 修改事前提醒信息
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/sq/update")
    public SimpleResult sqUpdate(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        NkglSqUpdateDTO dto = getAndCheckParam(request.getInputStream(),NkglSqUpdateDTO.class);
        dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
        dto.setQxry(commonService.getCurrentUser().getCzryMc());
        nkglService.sqUpdate(dto);
        return result;
    }

    /**
     * 查询内控风险指标树形结构
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/zb/tree")
    public SimpleResult zbTree(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        NkglZbTreeVO vo = nkglService.zbTree();
        result.setData(vo);
        return result;
    }

    /**
     * 内控管理成果统计
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/statistic")
    public SimpleResult statistic(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        NkglStatisticDTO dto = getAndCheckParam(request.getInputStream(),NkglStatisticDTO.class);
        //默认统计当前所属税局下的内控信息
        String swjgDm = commonService.getCurrentUser().getSwjgDm();
        //校验所选税务机关是否越权，并获取税务机关范围的前缀
        String swjgPre = TlUtils.getPreSwjgdm(swjgDm);
        List<String> swjgPreList = new ArrayList<>();
        for (String item : dto.getSwjgDm()){
            if (!item.startsWith(swjgPre)){
                throw new BusinessException("所选税务机关范围未授权");
            }else {
                swjgPreList.add(TlUtils.getPreSwjgdm(item));
            }
        }
        dto.setSwjgDmPre(swjgPreList);
        NkglStatisticVO vo = nkglService.statistic(dto);
        result.setData(vo);
        return result;
    }

    /**
     * 查询短信关联业务的业务类型
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/msg/ywlx/dm")
    public SimpleResult msgYwlxDm(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        List<MsgYwlxDmVO> list = nkglService.msgYwlxDm();
        result.setData(list);
        return result;
    }

}
