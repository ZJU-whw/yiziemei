package com.tl.bjts.swgl.cxfw.controller;

import com.tl.bjts.swgl.cxfw.annotation.TLParam;
import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.ResultCode;
import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.TreeNode;
import com.tl.bjts.swgl.cxfw.model.dto.*;
import com.tl.bjts.swgl.cxfw.model.dto.hdsj.FhcxDTO;
import com.tl.bjts.swgl.cxfw.model.dto.hdsj.JshshDTO;
import com.tl.bjts.swgl.cxfw.model.vo.*;
import com.tl.bjts.swgl.cxfw.model.vo.hdsjvo.FhxxVO;
import com.tl.bjts.swgl.cxfw.model.vo.hdsjvo.HdzbrwVo;
import com.tl.bjts.swgl.cxfw.model.vo.hdsjvo.JshshVO;
import com.tl.bjts.swgl.cxfw.model.vo.sbxxvo.SbxxFirstVO;
import com.tl.bjts.swgl.cxfw.service.ExportService;
import com.tl.bjts.swgl.cxfw.service.SbQueryService;
import com.tl.bjts.swgl.cxfw.service.impl.BasisService;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import com.tl.bjts.swgl.cxfw.service.impl.ZbrwService;
import com.tl.bjts.swgl.cxfw.utils.PerConst;
import com.tl.bjts.swgl.cxfw.utils.TlConst;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.common.ext.utils.BaseController;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.StringUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.Collections;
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
    SbQueryService sbQueryService;
    @Autowired
    ExportService exportExcelService;

    @Autowired
    BasisService basisService;

    @Autowired
    AppProperties appProperties;

    @Autowired
    CommonService commonService;

    @Autowired
    ZbrwService zbrwService;

    /**
     * 企业基础信息导出
     * @param data
     * @param request
     * @param response
     * @param exual
     * @throws Exception
     */
    @PostMapping("qyxx")
    @RequiresPermissions(PerConst.F_QYXXCX_DC)
    public void qyxx(String data, HttpServletRequest request, HttpServletResponse response,@TLParam List<String> exual) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="企业基础信息查询";
        String reqStr = data.replace("&quot;", "\"");
        QyxxDTO dto = getParam(reqStr, QyxxDTO.class);
        if(dto==null){
            dto=new QyxxDTO();
        }
        try {
            if (basisService.queryQyxxCount(dto)>appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<QyBasisInfoVo> retList= proxy.transferDictCode2Name(basisService.queryQyxx(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,QyBasisInfoVo.class,exual);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 生产企业申报数据导出
     * @param data
     * @param request
     * @param response
     * @param exual
     * @throws Exception
     */
    @PostMapping("scqysbxxcx")
    @RequiresPermissions(PerConst.F_SCQYSBCX_DC)
    public void scqysbxxcx(String data, HttpServletRequest request, HttpServletResponse response , @TLParam List<String> exual) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="生产企业申报信息查询";
        String reqStr = data.replace("&quot;", "\"");
        SbxxDTO dto = getParam(reqStr, SbxxDTO.class);
        if(dto==null){
            dto=new SbxxDTO();
        }
        try {
            dto.setSbxxcxType(TlConst.SBXXCX_SCQY);
            if (sbQueryService.querySbxxCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<SbxxFirstVO> retList=proxy.transferDictCode2Name(sbQueryService.querySbxxFirst(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,SbxxFirstVO.class,exual);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 外贸企业申报数据导出
     * @param data
     * @param request
     * @param response
     * @param exual
     * @throws Exception
     */
    @PostMapping("wmqysbxxcx")
    @RequiresPermissions(PerConst.F_WMQYSBCX_DC)
    public void wmqysbxxcx(String data, HttpServletRequest request, HttpServletResponse response , @TLParam List<String> exual) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="外贸企业申报信息查询";
        String reqStr = data.replace("&quot;", "\"");
        SbxxDTO dto = getParam(reqStr, SbxxDTO.class);
        try {
            dto.setSbxxcxType(TlConst.SBXXCX_WMQY);
            if (sbQueryService.querySbxxCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<SbxxFirstVO> retList = proxy.transferDictCode2Name(sbQueryService.querySbxxFirst(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,SbxxFirstVO.class,exual);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 其他业务申报信息查询导出
     * @param data
     * @param request
     * @param response
     * @param exual
     * @throws Exception
     */
    @PostMapping("gjzyhwcx")
    @RequiresPermissions(PerConst.F_GJZYHWSBCX_DC)
    public void gjzyhwcx(String data, HttpServletRequest request, HttpServletResponse response , @TLParam List<String> exual) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="购进自用货物退税申报信息查询";
        String reqStr = data.replace("&quot;", "\"");
        SbxxDTO dto = getParam(reqStr, SbxxDTO.class);
        try {
            dto.setSbxxcxType(TlConst.SBXXCX_QTQY);
            if (sbQueryService.querySbxxCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<SbxxFirstVO> retList = proxy.transferDictCode2Name(sbQueryService.querySbxxFirst(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,SbxxFirstVO.class,exual);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 外综服企业申报导出
     * @param data
     * @param request
     * @param response
     * @param exual
     * @throws Exception
     */
    @PostMapping("wzfqysbcx")
    @RequiresPermissions(PerConst.F_WZFQYSBCX_DC)
    public void wzfqysbcx(String data, HttpServletRequest request, HttpServletResponse response , @TLParam List<String> exual) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="外综服企业申报查询";
        String reqStr = data.replace("&quot;", "\"");
        SbxxDTO dto = getParam(reqStr, SbxxDTO.class);
        try {
            dto.setSbxxcxType(TlConst.SBXXCX_WZFQY);
            if (sbQueryService.querySbxxCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<SbxxFirstVO> retList = proxy.transferDictCode2Name(sbQueryService.querySbxxFirst(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,SbxxFirstVO.class,exual);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 服务贸易申报数据导出
     * @param data
     * @param request
     * @param response
     * @param exual
     * @throws Exception
     */
    @PostMapping("fwmysbcx")
    @RequiresPermissions(PerConst.F_FWMYSBCX_DC)
    public void fwmysbcx(String data, HttpServletRequest request, HttpServletResponse response , @TLParam List<String> exual) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="服务贸易申报查询";
        String reqStr = data.replace("&quot;", "\"");
        SbxxDTO dto = getParam(reqStr, SbxxDTO.class);
        try {
            dto.setSbxxcxType(TlConst.SBXXCX_FWMYQY);
            if (sbQueryService.querySbxxCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<SbxxFirstVO> retList = proxy.transferDictCode2Name(sbQueryService.querySbxxFirst(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,SbxxFirstVO.class,exual);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    @PostMapping("zkskcx")
    @RequiresPermissions(PerConst.F_ZKSKQKCX_DC)
    public void zkskcx(String data, HttpServletRequest request, HttpServletResponse response , @TLParam List<String> exual) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="暂扣税款情况查询";
        String reqStr = data.replace("&quot;", "\"");
        ZktsDTO dto = getParam(reqStr, ZktsDTO.class);
        try {
            if (sbQueryService.zkskcxStat(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<ZktsVo> retList = proxy.transferDictCode2Name(sbQueryService.zkskcx(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,ZktsVo.class,exual);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }
    @PostMapping("bytscx")
    @RequiresPermissions(PerConst.F_BYTSQKCX_DC)
    public void bytscx(String data, HttpServletRequest request, HttpServletResponse response , @TLParam List<String> exual) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="不予退税情况查询";
        String reqStr = data.replace("&quot;", "\"");
        ZktsDTO dto = getParam(reqStr, ZktsDTO.class);
        try {
            if (sbQueryService.bytscxStat(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<BytsVo> retList = proxy.transferDictCode2Name(sbQueryService.bytscx(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,BytsVo.class,exual);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    @PostMapping("jljgcx")
    @RequiresPermissions(PerConst.F_JLJGSCHXCX_DC)
    public void jljgcx(String data, HttpServletRequest request, HttpServletResponse response , @TLParam List<String> exual) throws Exception {

        String filename="进料加工手册核销查询";
        String reqStr = data.replace("&quot;", "\"");
        LljgzmDTO dto = getParam(reqStr, LljgzmDTO.class);
        try {
            if (sbQueryService.jljgcxStat(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<JljgMxVO> retList = sbQueryService.jljgcx(dto);
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,JljgMxVO.class,exual);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    @PostMapping("lljgzmcx")
    @RequiresPermissions(PerConst.F_LLJGZMHXCX_DC)
    public void lljgzmcx(String data, HttpServletRequest request, HttpServletResponse response , @TLParam List<String> exual) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="来料加工证明核销查询";
        String reqStr = data.replace("&quot;", "\"");
        LljgzmDTO dto = getParam(reqStr, LljgzmDTO.class);
        if(dto==null){
            dto=new LljgzmDTO();
        }
        try {
            if (sbQueryService.lljgzmcxStat(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<LljgzmVo> retList = proxy.transferDictCode2Name(sbQueryService.lljgzmcx(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,LljgzmVo.class,exual);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 出口返纳情况查询-导出
     * @param data
     * @param request
     * @param response
     * @param exual
     * @throws Exception
     */
    @PostMapping("cktsfncx")
    @RequiresPermissions(PerConst.F_CKTSFNQKCX_DC)
    public void fnqkcx(String data, HttpServletRequest request, HttpServletResponse response , @TLParam List<String> exual) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="出口退税返纳情况查询";
        String reqStr = data.replace("&quot;", "\"");
        FnqkcxDTO dto =getParam(reqStr, FnqkcxDTO.class);
        try {
            if (basisService.queryFnqkcxStat(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<FnqkcxVO> retList = proxy.transferDictCode2Name(basisService.queryFnqkcx(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,FnqkcxVO.class,exual);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 未申报报关单导出
     * @param data
     * @param request
     * @param response
     * @param exual
     * @throws Exception
     */
    @PostMapping("wsbbgdcx")
    @RequiresPermissions(PerConst.F_WSBBGDCX_DC)
    public void wsbbgdcx(String data, HttpServletRequest request, HttpServletResponse response , @TLParam List<String> exual) throws Exception {
        String filename="未申报报关单导出";
        String reqStr = data.replace("&quot;", "\"");
        WsbbgdCxDTO dto =getParam(reqStr, WsbbgdCxDTO.class);
        try {
            if (sbQueryService.queryWsbbgdStat(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<WsbbgdVO> retList=sbQueryService.queryWsbbgd(dto);
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,WsbbgdVO.class,exual);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    @PostMapping("readtree")
    public SimpleResult readjson(HttpServletRequest request) throws Exception {
        SimpleResult result=new SimpleResult();
        List<TreeNode> list=new ArrayList<>();
        String qxSwjg=commonService.getQxdm();
        Map dto =getParam(request.getInputStream(), Map.class);
        if(dto!=null){
            String qxdm = (String)dto.get("qxdm");
            if(!StringUtils.isEmpty(qxdm)){
                qxSwjg=qxdm;
            }
        }
        //获取税务机关树的类型(前端如果不传递该值，默认为4级树节点，例如税务所等)
        String nodeType = TlConst.SWJG_TREE_FOUR;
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

    /**
     * 发函查询 导出
     * @param data
     * @param request
     * @param response
     * @param exual
     * @throws Exception
     */
    @PostMapping("fhcx")
    @RequiresPermissions(PerConst.F_FHCX_DC)
    public void fhcx(String data, HttpServletRequest request, HttpServletResponse response , @TLParam List<String> exual) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="发函查询";
        String reqStr = data.replace("&quot;", "\"");
        FhcxDTO dto =getParam(reqStr, FhcxDTO.class);
        try {
            if (sbQueryService.queryFhcxStat(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<FhxxVO> retList = proxy.transferDictCode2Name(sbQueryService.queryFhcxList(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,FhxxVO.class,exual);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 接收核实函查询 导出
     * @param data
     * @param request
     * @param response
     * @param exual
     * @throws Exception
     */
    @PostMapping("jshshcx")
    @RequiresPermissions(PerConst.F_JSHSHCX_DC)
    public void jshshcx(String data, HttpServletRequest request, HttpServletResponse response , @TLParam List<String> exual) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="接收核实函查询";
        String reqStr = data.replace("&quot;", "\"");
        JshshDTO dto =getParam(reqStr, JshshDTO.class);
        try {
            if (sbQueryService.queryJshshStat(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<JshshVO> retList = proxy.transferDictCode2Name(sbQueryService.queryJshshList(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,JshshVO.class,exual);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 出口退税办理情况查询 导出
     * @param data
     * @param request
     * @param response
     * @param exual
     * @throws Exception
     */
    @PostMapping("blqkcx")
//    @RequiresPermissions(PerConst.F_CKTSBLQKCX_DC)
    public void blqkcx(String data, HttpServletRequest request, HttpServletResponse response , @TLParam List<String> exual) throws Exception {
        String filename="办理情况查询";
        String reqStr = data.replace("&quot;", "\"");
        BlqkcxListDTO dto =getParam(reqStr, BlqkcxListDTO.class);
        try {
            if (sbQueryService.queryBlqkcxStat(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<BlqkcxVO> retList = sbQueryService.queryBlqkcxList(dto);
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,BlqkcxVO.class,exual);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 超期即将超期办理业务查询 导出
     * @param data
     * @param request
     * @param response
     * @param exual
     * @throws Exception
     */
    @PostMapping("exceed")
//    @RequiresPermissions(PerConst.F_CQJQCQCX_DC)
    public void exceedYwbl(String data, HttpServletRequest request, HttpServletResponse response , @TLParam List<String> exual) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="超期即将超期办理业务查询";
        String reqStr = data.replace("&quot;", "\"");
        ExceedDTO dto =getParam(reqStr, ExceedDTO.class);
        try {
            if (sbQueryService.queryExceedStat(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<ExceedVO> retList =  proxy.transferDictCode2Name(sbQueryService.queryExceedList(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,ExceedVO.class,exual);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }


    /**
     * 生产企业申报数据导出
     * @param data
     * @param request
     * @param response
     * @param exual
     * @throws Exception
     */
    @PostMapping("hdzbrwcx")
   // @RequiresPermissions(PerConst.F_HDZBRWCX_DC)
    public void hdzbrwcx(String data, HttpServletRequest request, HttpServletResponse response , @TLParam List<String> exual) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="函调在办任务信息查询";
        String reqStr = data.replace("&quot;", "\"");
        FhcxDTO dto = getParam(reqStr, FhcxDTO.class);
        if(dto==null){
            dto=new FhcxDTO();
        }
        try {
            if (sbQueryService.queryHdzbrwcxCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<HdzbrwVo> retList=proxy.transferDictCode2Name(sbQueryService.queryHdzbrwcx(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,HdzbrwVo.class,exual);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }


    /**
     * 在办任务数据导出
     * @param data
     * @param request
     * @param response
     * @param exual
     * @throws Exception
     */
    @PostMapping("jszbrw")
    public void jszbrwcx(String data, HttpServletRequest request, HttpServletResponse response , @TLParam List<String> exual) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="在办任务信息查询信息";
        String reqStr = data.replace("&quot;", "\"");
        ZbrwCxDTO dto = getParam(reqStr, ZbrwCxDTO.class);
        if(dto==null){
            dto=new ZbrwCxDTO();
        }
        try {

            dto.setQxdm(commonService.getQxdm());

            List<ZbrwVo> retList=proxy.transferDictCode2Name(zbrwService.queryZbrwList(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,ZbrwVo.class,exual);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes("UTF-8"),"iso8859-1"));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }




}
