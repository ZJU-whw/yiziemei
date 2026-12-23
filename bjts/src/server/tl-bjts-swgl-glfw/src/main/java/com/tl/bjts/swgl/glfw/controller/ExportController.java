package com.tl.bjts.swgl.glfw.controller;

import com.tl.bjts.swgl.glfw.conf.AppProperties;
import com.tl.bjts.swgl.glfw.dao.ShfhfzMapper;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.ResultCode;
import com.tl.bjts.swgl.glfw.model.domain.*;
import com.tl.bjts.swgl.glfw.model.dto.*;
import com.tl.bjts.swgl.glfw.model.dto.cdgl.CdsqzhcxDTO;
import com.tl.bjts.swgl.glfw.model.dto.extra.TszbcsDTO;
import com.tl.bjts.swgl.glfw.model.dto.flglpdzb.FlglpdzbDTO;
import com.tl.bjts.swgl.glfw.model.dto.fxdq.FxdqListDTO;
import com.tl.bjts.swgl.glfw.model.dto.fxqy.FxqyListDTO;
import com.tl.bjts.swgl.glfw.model.dto.mgsp.MgspListDTO;
import com.tl.bjts.swgl.glfw.model.dto.notice.NoticeListDTO;
import com.tl.bjts.swgl.glfw.model.dto.shfhfz.fztsqyqd.FztsqyqdDTO;
import com.tl.bjts.swgl.glfw.model.dto.tseyc.TseYcQueryLogDTO;
import com.tl.bjts.swgl.glfw.model.dto.tseyc.TseYcQyBsjgQueryDTO;
import com.tl.bjts.swgl.glfw.model.dto.tseyc.TseYcQyBsztQueryDTO;
import com.tl.bjts.swgl.glfw.model.dto.tseyc.TseYcZdqyPageDTO;
import com.tl.bjts.swgl.glfw.model.dto.xtrz.XtczrzDTO;
import com.tl.bjts.swgl.glfw.model.dto.xtrz.XttbrzDTO;
import com.tl.bjts.swgl.glfw.model.vo.*;
import com.tl.bjts.swgl.glfw.model.vo.JkmZbgl.JkmYcffMxVo;
import com.tl.bjts.swgl.glfw.model.vo.JkmZbgl.NsrJkmVo;
import com.tl.bjts.swgl.glfw.model.vo.cdgl.CdsqzhcxVO;
import com.tl.bjts.swgl.glfw.model.vo.extra.*;
import com.tl.bjts.swgl.glfw.model.vo.flglpdzb.FlglpdzbDtbhtxVO;
import com.tl.bjts.swgl.glfw.model.vo.flglpdzb.FlglpdzbJcxxtjVO;
import com.tl.bjts.swgl.glfw.model.vo.fxdq.FxdqListVO;
import com.tl.bjts.swgl.glfw.model.vo.fxqy.FxqyListVO;
import com.tl.bjts.swgl.glfw.model.vo.mgsp.MgspListVO;
import com.tl.bjts.swgl.glfw.model.vo.notice.NoticeListVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.fztsqyqd.GwcxxgVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.fztsqyqd.QyqdmxVO;
import com.tl.bjts.swgl.glfw.model.vo.tseyc.TseYcQueryLogVO;
import com.tl.bjts.swgl.glfw.model.vo.tseyc.TseYcQyBsjgQueryVO;
import com.tl.bjts.swgl.glfw.model.vo.tseyc.TseYcQyBsztQueryVO;
import com.tl.bjts.swgl.glfw.model.vo.tseyc.TseYcZdqyVO;
import com.tl.bjts.swgl.glfw.model.vo.xtrz.XtczrzVO;
import com.tl.bjts.swgl.glfw.model.vo.xtrz.XttbrzVO;
import com.tl.bjts.swgl.glfw.model.vo.ywyba.FxywyExcelVo;
import com.tl.bjts.swgl.glfw.model.vo.ywyba.YwybaVo;
import com.tl.bjts.swgl.glfw.service.*;
import com.tl.bjts.swgl.glfw.service.impl.CommonService;
import com.tl.bjts.swgl.glfw.service.impl.JkmZbglServiceImpl;
import com.tl.bjts.swgl.glfw.service.impl.YwyBashServiceImpl;
import com.tl.bjts.swgl.glfw.utils.JxlExcelUtil;
import com.tl.bjts.swgl.glfw.utils.PerConst;
import com.tl.bjts.swgl.glfw.utils.TlConstUtil;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import com.tl.common.ext.model.BaseListDTO;
import com.tl.common.ext.utils.BaseController;
import com.tl.common.ext.utils.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;

import static com.tl.bjts.swgl.glfw.utils.TlConst.EXCEL_MAX_NUM;

/**
 * @Author whg
 * @create 2024/5/10 16:49
 * @description：
 */
@RequestMapping("export")
@RestController
public class ExportController extends BaseController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ExportController.class);

    private static final String CALLBACK = "<script>top.tools.info(\"%s\");</script>";

    /**
     * hashmap初始容量
     */
    private static final int HASH_MAP_INIT_SIZE = 16;

    private String getJsCallback(String message){
        return String.format(CALLBACK,message);
    }

    @Autowired
    QuerySerivce querySerivce;
    @Autowired
    ExportService exportExcelService;

    @Autowired
    AppProperties appProperties;


    @Autowired
    private CktsfnService cktsfnService;

    @Autowired
    XtrzService xtrzService;

    @Autowired
    FlglpdzbService flglpdzbService;

    @Autowired
    NoticeService noticeService;

    @Autowired
    CdService cdService;

    @Autowired
    CommonService commonService;

    @Autowired
    ShfhfzMapper shfhfzMapper;

    @Autowired
    ExtraService extraService;
    @Autowired
    TktzsService tktzsService;

    @Autowired
    YwyBashServiceImpl ywyBashService;

    @Autowired
    JkmZbglServiceImpl jkmZbglService;

    @Autowired
    FxdqService fxdqService;

    @Autowired
    MgspService mgspService;

    @Autowired
    FxqyService fxqyService;

    @Autowired
    private TseYcService tseYcService;

    /**
     * 电子证明日志查询导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("dzzmrzqd")
    @RequiresPermissions(PerConst.F_DZZMRZCX_DC)
    public void dzzmrzcx(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="电子证明日志查询";
        String reqStr = data.replace("&quot;", "\"");
        DzzmrzcxDTO dto = getParam(reqStr, DzzmrzcxDTO.class);
        try {
            if (querySerivce.queryDzzmrzCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<DzzmrzcxVO> retList=proxy.transferDictCode2Name(querySerivce.queryDzzmrz(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,DzzmrzcxVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 收入退还书清单导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("srthsqd")
    @RequiresPermissions(logical= Logical.OR,value={PerConst.F_SRTHSQD_DC,PerConst.F_SRTHSQD_SC_DC})
    public void srthsqd(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="收入退还书清单";
        String reqStr = data.replace("&quot;", "\"");
        SrthsqdDTO dto = getParam(reqStr, SrthsqdDTO.class);
        try {
            if (querySerivce.querySrthsqdCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<SrthsqdVO> retList=proxy.transferDictCode2Name(querySerivce.querySrthsqd(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,SrthsqdVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 调库通知书清单导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("tktzsqd")
    @RequiresPermissions(logical= Logical.OR,value={PerConst.F_TKTZSQD_DC,PerConst.F_TKTZSQD_SC_DC})
    public void tktzsqd(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="调库通知书清单";
        String reqStr = data.replace("&quot;", "\"");
        TktzsqdDTO dto = getParam(reqStr, TktzsqdDTO.class);
        try {
            if (tktzsService.queryTktzsqdCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<TktzsqdVO> retList=proxy.transferDictCode2Name(tktzsService.queryTktzsqd(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,TktzsqdVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 业务员备案-导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("ywybaqd")
    @RequiresPermissions(PerConst.F_YWYBACX_DC)
    public void ywybaqd(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="业务员备案";
        String reqStr = data.replace("&quot;", "\"");
        YwybaDTO dto = getParam(reqStr, YwybaDTO.class);
        try {
            if (querySerivce.queryYwybaCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<YwybaVO> retList=proxy.transferDictCode2Name(querySerivce.queryYwyba(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,YwybaVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 业务员备案结果-导出
     * @param data
     * @param request
     * @param response
     * @throws Exception 异常
     */
    @PostMapping("ywybajgb")
    public void ywybaJgb(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="业务员备案";
        String reqStr = data.replace("&quot;", "\"");
        YwyBashDTO dto = getParam(reqStr, YwyBashDTO.class);
        dto.setPageNo(1);
        dto.setPageSize(EXCEL_MAX_NUM);
        try {
            List<YwybaVo> retList=proxy.transferDictCode2Name(ywyBashService.queryYwybaJgbList(dto));
            retList = ywyBashService.translateYwy(retList);
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,YwybaVo.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 撤单综合查询-导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("cdzhcxqd")
    @RequiresPermissions(PerConst.F_CDSQZHCX_DC)
    public void cdzhcxqd(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="撤单综合查询";
        String reqStr = data.replace("&quot;", "\"");
        CdsqzhcxDTO dto = getParam(reqStr, CdsqzhcxDTO.class);
        try {
            List<CdsqzhcxVO> retList=proxy.transferDictCode2Name(cdService.queryCdsqzhcx(dto));
            exportExcelService.exportExcel(filename,response, retList,CdsqzhcxVO.class);
        }catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 不良企业信息查询
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("blqyxxcxqd")
    @RequiresPermissions(PerConst.F_BLQYXXCX_DC)
    public void blqyxxcx(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="不良企业信息查询";
        String reqStr = data.replace("&quot;", "\"");
        BlqyxxcxDTO dto =getParam(reqStr, BlqyxxcxDTO.class);
        if(dto==null){
            dto=new BlqyxxcxDTO();
        }
        try {
            if (querySerivce.queryBlqyxxwhMxCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<BlqyxxwhMxVO> retList= proxy.transferDictCode2Name(querySerivce.queryBlqyxxwhMx(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,BlqyxxwhMxVO.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 返纳信息查询（征管）-查询
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("fnxxcx4zg")
    @RequiresPermissions(PerConst.F_TSFNCXZG_DC)
    public void fnxxcx4zg(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="返纳信息查询（征管）查询";
        String reqStr = data.replace("&quot;", "\"");
        FnxxcxDTO dto = getParam(reqStr, FnxxcxDTO.class);
        try {
            if (cktsfnService.queryFnxxcx4zgCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<Fnxxcx4zgCxVO> retList = proxy.transferDictCode2Name(cktsfnService.queryFnxxcx4zg(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,Fnxxcx4zgCxVO.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 返纳信息查询（出口）-查询
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("fnxxcx4ck")
    @RequiresPermissions(PerConst.F_TSFNCXCK_DC)
    public void fnxxcx4ck(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="返纳信息查询（出口）查询";
        String reqStr = data.replace("&quot;", "\"");
        FnxxcxDTO dto = getParam(reqStr, FnxxcxDTO.class);
        try {
            if (cktsfnService.queryFnxxcx4ckCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<Fnxxcx4ckVO> retList = proxy.transferDictCode2Name(cktsfnService.queryFnxxcx4ck(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,Fnxxcx4ckVO.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 出口退税返纳对账-查询
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("fnxxcx4dz")
    @RequiresPermissions(PerConst.F_CKTSFNDZ_DC)
    public void cktsfndz(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="出口退税返纳对账查询";
        String reqStr = data.replace("&quot;", "\"");
        FnxxcxDTO dto = getParam(reqStr, FnxxcxDTO.class);
        try {
            if (cktsfnService.queryFnDzCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<CktsfndzCxVO> retList = proxy.transferDictCode2Name(cktsfnService.queryFnDz(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,CktsfndzCxVO.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 系统操作日志查询
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("xtczrz")
    @RequiresPermissions(PerConst.F_XTCZRZ_DC)
    public void xtczrz(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="系统操作日志查询";
        String reqStr = data.replace("&quot;", "\"");
        XtczrzDTO dto =getParam(reqStr, XtczrzDTO.class);
        try {
            if (xtrzService.queryXtczrzCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<XtczrzVO> retList = proxy.transferDictCode2Name(xtrzService.queryXtczrz(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,XtczrzVO.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 系统同步日志查询
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("xttbrz")
    @RequiresPermissions(PerConst.F_XTTBRZ_DC)
    public void xttbrz(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="系统同步日志查询";
        String reqStr = data.replace("&quot;", "\"");
        XttbrzDTO dto =getParam(reqStr, XttbrzDTO.class);
        try {
            if (xtrzService.queryXttbrzCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<XttbrzVO> retList = proxy.transferDictCode2Name(xtrzService.queryXttbrz(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,XttbrzVO.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 分类管理评定指标-基础信息统计-查询
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("flglpdzb/jcxxtj")
    @RequiresPermissions(PerConst.F_FLGLPD_JCXXTJ_DC)
    public void flglpdzbJcxxtj(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="分类管理评定指标-基础信息统计";
        String reqStr = data.replace("&quot;", "\"");
        FlglpdzbDTO dto =getParam(reqStr, FlglpdzbDTO.class);
        try {
            if (flglpdzbService.queryJcxxtjCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<FlglpdzbJcxxtjVO> retList = proxy.transferDictCode2Name(flglpdzbService.queryJcxxtj(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,FlglpdzbJcxxtjVO.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 分类管理评定指标-动态提醒查询-查询
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("flglpdzb/dttxcx")
    @RequiresPermissions(PerConst.F_FLGLPD_DTTXCX_DC)
    public void flglpdzbDttxcx(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="分类管理评定指标-动态提醒查询";
        String reqStr = data.replace("&quot;", "\"");
        FlglpdzbDTO dto =getParam(reqStr, FlglpdzbDTO.class);
        try {
            if (flglpdzbService.queryDtbhtxCount(dto) > appProperties.getExportDataSize()){
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + appProperties.getExportDataSize() + "条导出)");
            }
            List<FlglpdzbDtbhtxVO> retList = proxy.transferDictCode2Name(flglpdzbService.queryDtbhtx(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,FlglpdzbDtbhtxVO.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 通知管理-税务历史通知查询-导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("tzgl/swlstzcx")
    @RequiresPermissions(PerConst.F_SWLSTZCX_DC)
    public void swlstzcx(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="税务历史通知查询";
        String reqStr = data.replace("&quot;", "\"");
        NoticeListDTO dto =getParam(reqStr, NoticeListDTO.class);
        try {
            dto.setQybj(TlConstUtil.NOTICE_QYBJ_FB);
            List<NoticeListVO> retList = proxy.transferDictCode2Name(noticeService.querySwlstzFirst(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,NoticeListVO.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 通知管理-税务历史通知查询-导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("tzgl/qylstzcx")
    @RequiresPermissions(PerConst.F_QYLSTZCX_DC)
    public void qylstzcx(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="企业历史通知查询";
        String reqStr = data.replace("&quot;", "\"");
        NoticeListDTO dto =getParam(reqStr, NoticeListDTO.class);
        try {
            dto.setQybj(TlConstUtil.NOTICE_QYBJ_FB);
            List<NoticeListVO> retList = proxy.transferDictCode2Name(noticeService.queryQylstzFirst(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,NoticeListVO.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 分组推送企业清单维护-导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("fztsqyqd")
    @RequiresPermissions(PerConst.F_FZTSQYQD_DC)
    public void fztsqyqd(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="分组推送企业清单维护";
        String reqStr = data.replace("&quot;", "\"");
        FztsqyqdDTO dto =getParam(reqStr, FztsqyqdDTO.class);
        try {
            String swjgdm = commonService.getCurrentUser().getSwjgDm();
            dto.setSwjg_dm(swjgdm);
            List<QyqdmxVO> mx = proxy.transferDictCode2Name(shfhfzMapper.fztsqyqdSelect(dto));
            if(CollectionUtils.isEmpty(mx)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, mx,QyqdmxVO.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 分组推送岗位查询和修改-导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("fztscxxg")
    @RequiresPermissions(PerConst.F_FZTSGWDH_DC)
    public void fztscxxg(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="分组推送岗位查询和修改";
        String reqStr = data.replace("&quot;", "\"");
        FztsqyqdDTO dto =getParam(reqStr, FztsqyqdDTO.class);
        try {
            String swjgdm = commonService.getCurrentUser().getSwjgDm();
            dto.setSwjg_dm(swjgdm);
            List<QyqdmxVO> mx = proxy.transferDictCode2Name(shfhfzMapper.fztscxxgSelect(dto));
            List<GwcxxgVO> list = new ArrayList<>();
            for(QyqdmxVO vo :mx){
                GwcxxgVO gwcxxgVO = new GwcxxgVO();
                BeanUtils.copyProperties(vo,gwcxxgVO);
                list.add(gwcxxgVO);
            }
            if(CollectionUtils.isEmpty(list)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, list,GwcxxgVO.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 退税指标测算调表-查询列表导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("tszbcs/cx/list")
    @RequiresPermissions(PerConst.F_TSZBCS_CX_DC)
    public void tszbcsCxList(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="退税指标测算调表列表查询";
        String reqStr = data.replace("&quot;", "\"");
        TszbcsDTO dto =getParam(reqStr, TszbcsDTO.class);
        try {
            if (StringUtils.isBlank(dto.getTjnd())){
                throw new BusinessException("请输入【年份】");
            }
            if(StringUtils.isBlank(dto.getTjyf())  &&  StringUtils.isBlank(dto.getQybs())){
                throw new BusinessException("查询条件【月份】和【企业标识】不能同时为空");
            }
            //添加用户的权限税务机关
            if (StringUtils.isBlank(dto.getSwjgdm())){
                dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
            }else {
                dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
            }
            //获取列表数据
            List<TszbcsListVO> retList= proxy.transferDictCode2Name(extraService.queryTszbcsList(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,TszbcsListVO.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 退税指标测算调表-查询上报状态导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("tszbcs/cx/sbzt")
    @RequiresPermissions(PerConst.F_TSZBCS_SBZT_DC)
    public void tszbcsCxSbzt(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        String filename="退税指标测算调表上报状态查询";
        String reqStr = data.replace("&quot;", "\"");
        TszbcsDTO dto =getParam(reqStr, TszbcsDTO.class);
        try {
            if (StringUtils.isBlank(dto.getTjnd())){
                throw new BusinessException("查询条件【年份】不能为空");
            }
            if(StringUtils.isBlank(dto.getTjyf())){
                throw new BusinessException("查询条件【月份】不能为空");
            }
            //添加用户的权限税务机关
            if (StringUtils.isBlank(dto.getSwjgdm())){
                dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
            }else {
                dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
            }
            //获取列表数据
            List<TszbcsSbztVO> retList= proxy.transferDictCode2Name(extraService.queryTszbcsSbzt(dto));
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,TszbcsSbztVO.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 退退税指标测算调表-订单变动情况统计-导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("tszbcs/tj/ddbdqk")
    @RequiresPermissions(PerConst.F_TSZBCS_TJ4DDBD_DC)
    public void tszbcsTjDdbdqk(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="退退税指标测算调表-订单变动情况统计";
        String reqStr = data.replace("&quot;", "\"");
        TszbcsDTO dto =getParam(reqStr, TszbcsDTO.class);
        try {
            if (StringUtils.isBlank(dto.getTjnd())){
                throw new BusinessException("查询条件【统计年度】不能为空");
            }
            //添加用户的权限税务机关
            if (StringUtils.isBlank(dto.getSwjgdm())){
                dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
            }else {
                dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
            }
            //获取列表数据
            List<TszbcsTjDdbdVO> retList= extraService.statTszbcsDdbz(dto);
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,TszbcsTjDdbdVO.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 退税指标测算调表-退税需求情况统计-导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("tszbcs/tj/tsxqqk")
    @RequiresPermissions(PerConst.F_TSZBCS_TJ4TSXQ_DC)
    public void tszbcsTjTsxqqk(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="退税指标测算调表-退税需求情况统计";
        String reqStr = data.replace("&quot;", "\"");
        TszbcsDTO dto =getParam(reqStr, TszbcsDTO.class);
        try {
            if (StringUtils.isBlank(dto.getTjnd())){
                throw new BusinessException("查询条件【统计年度】不能为空");
            }
            //添加用户的权限税务机关
            if (StringUtils.isBlank(dto.getSwjgdm())){
                dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
            }else {
                dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
            }
            //获取列表数据
            List<TszbcsTjTsxqVO> retList= extraService.statTszbcsTsxq(dto);
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,TszbcsTjTsxqVO.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 退税指标测算调表-使用情况统计-导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("tszbcs/tj/syqk")
    @RequiresPermissions(PerConst.F_TSZBCS_SYQK_DC)
    public void tszbcsTjSyqk(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="退税指标测算调表-使用情况统计";
        String reqStr = data.replace("&quot;", "\"");
        TszbcsDTO dto =getParam(reqStr, TszbcsDTO.class);
        try {
            if (StringUtils.isBlank(dto.getTjnd())){
                throw new BusinessException("查询条件【统计年度】不能为空");
            }
            if(StringUtils.isBlank(dto.getTjyf())){
                throw new BusinessException("查询条件【月份】不能为空");
            }
            //添加用户的权限税务机关
            if (StringUtils.isBlank(dto.getSwjgdm())){
                dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
            }else {
                dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
            }
            //获取列表数据
            List<TszbcsTjSyqkVO> retList= extraService.statTszbcsSyqk(dto);
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList,TszbcsTjSyqkVO.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }



    @PostMapping("fxqymc/template")
    public void qyxxFxwymcTemplate(String data, HttpServletRequest request, HttpServletResponse response ) throws Exception {
        String filename="风险业务员维护导入模板";
        List<FxywyExcelVo> list=new ArrayList();
        FxywyExcelVo vo=new FxywyExcelVo();
        vo.setZjhm("33048119880901XXXX");
        vo.setXm("张三");
        vo.setFxlx("1");
        vo.setFxqkms("描述信息内容");
        list.add(vo);
        try {
            exportExcelService.exportExcel(filename,response, list,FxywyExcelVo.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getWriter().print(e.getMsg());
        }
    }


    /**
     * 指标数据源-导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("zbgl/ds")
    public void zbglDsExcel(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="指标数据源"+System.currentTimeMillis();
        String reqStr = data.replace("&quot;", "\"");
        BaseListDTO dto =getParam(reqStr, BaseListDTO.class);
        dto.setPageNo(1);
        dto.setPageSize(EXCEL_MAX_NUM);
        try {
            //获取列表数据
            List list = jkmZbglService.queryZbyList(dto);
            list = jkmZbglService.translateDs(list);
            if(CollectionUtils.isEmpty(list)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, list,JkglPzDsModel.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 指标数据表-导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("zbgl/tbl")
    public void zbglTblExcel(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="指标数据源表"+System.currentTimeMillis();
        String reqStr = data.replace("&quot;", "\"");
        TblListDTO dto =getParam(reqStr, TblListDTO.class);
        dto.setPageNo(1);
        dto.setPageSize(EXCEL_MAX_NUM);
        try {
            //获取列表数据
            List list = jkmZbglService.queryTblList(dto);
            list = jkmZbglService.translateTbl(list);
            if(CollectionUtils.isEmpty(list)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, list,JkglPzTblModel.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }


    /**
     * 指标数据项-导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("zbgl/field")
    public void zbglFieldExcel(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="指标数据项"+System.currentTimeMillis();
        String reqStr = data.replace("&quot;", "\"");
        JkglZbglDTO dto =getParam(reqStr, JkglZbglDTO.class);
        dto.setPageNo(1);
        dto.setPageSize(EXCEL_MAX_NUM);
        try {
            //获取列表数据
            List retList= jkmZbglService.queryFieldList(dto);
            retList = jkmZbglService.translateField(retList);
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList, JkglPzMetaModel.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }


    /**
     * 指标元配置-导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("zbgl/zbu")
    public void zbglZbuExcel(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="指标元"+System.currentTimeMillis();
        String reqStr = data.replace("&quot;", "\"");
        JkglZbglDTO dto =getParam(reqStr, JkglZbglDTO.class);
        dto.setPageNo(1);
        dto.setPageSize(EXCEL_MAX_NUM);
        try {
            //获取列表数据
            List retList= jkmZbglService.queryZbuList(dto);
            retList = jkmZbglService.translateZbu(retList);
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList, JkglPzZbuModel.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 指标-导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("zbgl/zb")
    public void zbglZbExcel(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="指标"+System.currentTimeMillis();
        String reqStr = data.replace("&quot;", "\"");
        JkglZbglDTO dto =getParam(reqStr, JkglZbglDTO.class);
        dto.setPageNo(1);
        dto.setPageSize(EXCEL_MAX_NUM);
        try {
            //获取列表数据
            List retList= jkmZbglService.queryZbList(dto);
            retList = jkmZbglService.translateZb(retList);
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList, JkglPzZbModel.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 企业健康码查询-导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("zbgl/jkm")
    public void zbglQyjkmExcel(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="企业健康码"+System.currentTimeMillis();
        String reqStr = data.replace("&quot;", "\"");
        JkglZbglDTO dto =getParam(reqStr, JkglZbglDTO.class);
        dto.setPageNo(1);
        dto.setPageSize(EXCEL_MAX_NUM);
        try {
            //获取列表数据
            List retList= jkmZbglService.queryQyjkmList(dto);
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList, NsrJkmVo.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }


    /**
     * 企业健康码赋分明细-导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("zbgl/jkm/mx")
    public void zbglQyjkmMxExcel(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="健康码指标赋分明细"+System.currentTimeMillis();
        String reqStr = data.replace("&quot;", "\"");
        JkglZbglDTO dto =getParam(reqStr, JkglZbglDTO.class);
        try {
            //获取列表数据
            List retList= jkmZbglService.queryQyjkmMxList(dto);
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList, JkmYcffMxVo.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 历史健康码明细- 导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("zbgl/jkm/history")
    public void qyjkmHistoryExcel(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="历史健康码明细"+System.currentTimeMillis();
        String reqStr = data.replace("&quot;", "\"");
        JkglZbglDTO dto =getParam(reqStr, JkglZbglDTO.class);
        try {
            //获取列表数据
            List retList= jkmZbglService.queryQyjkmHistoryList(dto);
            if(CollectionUtils.isEmpty(retList)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, retList, NsrJkmVo.class);
        } catch (BusinessException e) {
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 自定义风险地区列表导出
     * @param data
     * @param request
     * @param response
     * @return
     */
    @PostMapping("/fxdq/list")
    public void fxdqListExcel(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="风险地区"+System.currentTimeMillis();
        String reqStr = data.replace("&quot;", "\"");
        FxdqListDTO dto =getParam(reqStr, FxdqListDTO.class);
        dto.setPageNo(1);
        dto.setPageSize(EXCEL_MAX_NUM);
        try{
            List<FxdqListVO> list = fxdqService.list(dto);
            if(CollectionUtils.isEmpty(list)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, list, FxdqListVO.class);
        }catch (Exception e){
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 自定义敏感商品列表导出
     * @param data
     * @param request
     * @param response
     * @return
     */
    @PostMapping("/mgsp/list")
    public void mgspListExcel(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="敏感商品"+System.currentTimeMillis();
        String reqStr = data.replace("&quot;", "\"");
        MgspListDTO dto =getParam(reqStr, MgspListDTO.class);
        dto.setPageNo(1);
        dto.setPageSize(EXCEL_MAX_NUM);
        try{
            List<MgspListVO> list = mgspService.list(dto);
            if(CollectionUtils.isEmpty(list)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, list, MgspListVO.class);
        }catch (Exception e){
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 自定义风险企业列表导出
     * @param data
     * @param request
     * @param response
     * @return
     */
    @PostMapping("/fxqy/list")
    public void fxqyListExcel(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="风险企业"+System.currentTimeMillis();
        String reqStr = data.replace("&quot;", "\"");
        FxqyListDTO dto =getParam(reqStr, FxqyListDTO.class);
        dto.setPageNo(1);
        dto.setPageSize(EXCEL_MAX_NUM);
        try{
            List<FxqyListVO> list = fxqyService.list(dto);
            if(CollectionUtils.isEmpty(list)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, list, FxqyListVO.class);
        }catch (Exception e){
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 敏感商品模板导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("mgsp/template")
    public void mgspTemplate(String data, HttpServletRequest request, HttpServletResponse response ) throws Exception {
        String filename =("敏感商品维护导入模板");
        LinkedHashMap<String, String> keyMap = new LinkedHashMap<>();
        String sheetName="sheet1";
        String templateName="MgspTemplate.xls";

        String templatePath = "template" + File.separator + templateName ;
        ClassPathResource resource = new ClassPathResource(templatePath);
        InputStream stream = resource.getInputStream();

        // 设置调用的方法名
        Map<String, String> methodMap = new HashMap<>(HASH_MAP_INIT_SIZE);
        JxlExcelUtil jxlExcelUtil = new JxlExcelUtil();
        ServletOutputStream out = response.getOutputStream();
        try {
            jxlExcelUtil.getTemplateExcelStream(response, out,stream, filename, sheetName,keyMap,
                    new ArrayList<>(), methodMap);
        } catch (Exception e) {
            LOGGER.error("导出模板发生异常",e);
            response.setContentType("text/html");
            out.print(new String(getJsCallback("导出模板发生异常")
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            out.flush();
            out.close();
        }
    }

    /**
     * 风险企业模板导出
     * @param data
     * @param request
     * @param response
     * @throws Exception
     */
    @PostMapping("fxqy/template")
    public void fxqyTemplate(String data, HttpServletRequest request, HttpServletResponse response ) throws Exception {
        String filename =("风险企业维护导入模板");
        LinkedHashMap<String, String> keyMap = new LinkedHashMap<>();
        String sheetName="sheet1";
        String templateName="FxqyTemplate.xls";

        String templatePath = "template" + File.separator + templateName ;
        ClassPathResource resource = new ClassPathResource(templatePath);
        InputStream stream = resource.getInputStream();

        // 设置调用的方法名
        Map<String, String> methodMap = new HashMap<>(HASH_MAP_INIT_SIZE);
        JxlExcelUtil jxlExcelUtil = new JxlExcelUtil();
        ServletOutputStream out = response.getOutputStream();
        try {
            jxlExcelUtil.getTemplateExcelStream(response, out,stream, filename, sheetName,keyMap,
                    new ArrayList<>(), methodMap);
        } catch (Exception e) {
            LOGGER.error("导出模板发生异常",e);
            response.setContentType("text/html");
            out.print(new String(getJsCallback("导出模板发生异常")
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            out.flush();
            out.close();
        }
    }


    /**
     * 退税额预测不符接单日志导出
     * @param data
     * @param request
     * @param response
     * @return
     */
    @PostMapping("/tseyc/log")
    public void tseYcLogExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="退税额预测不符接单日志"+System.currentTimeMillis();
        String reqStr = data.replace("&quot;", "\"");
        TseYcQueryLogDTO dto =getParam(reqStr, TseYcQueryLogDTO.class);
        dto.setPageNo(1);
        dto.setPageSize(EXCEL_MAX_NUM);
        if (StringUtils.isEmpty(dto.getSwjgDm())){
            dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
        }
        try{
            List<TseYcQueryLogVO> list = tseYcService.queryLog(dto);
            if(CollectionUtils.isEmpty(list)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, list, TseYcQueryLogVO.class);
        }catch (Exception e){
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 退税预测企业报送状态导出
     * @param data
     * @param request
     * @param response
     * @return
     */
    @PostMapping("/tseyc/bszt")
    public void tseYcBsztExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="退税预测企业报送状态"+System.currentTimeMillis();
        String reqStr = data.replace("&quot;", "\"");
        TseYcQyBsztQueryDTO dto = getAndCheckParam(reqStr,TseYcQyBsztQueryDTO.class);
        if("1".equals(dto.getBsly())){
            filename = "(易税云单证备案)"+filename;
        }else {
            filename = "(老电局便捷退税)"+filename;
        }
        dto.setPageNo(1);
        dto.setPageSize(EXCEL_MAX_NUM);
        if (StringUtils.isEmpty(dto.getSwjgDm())){
            dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
        }
        try{
            List<TseYcQyBsztQueryVO> list = tseYcService.qyBsztQuery(dto);
            if(CollectionUtils.isEmpty(list)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, list, TseYcQyBsztQueryVO.class);
        }catch (Exception e){
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    /**
     * 退税预测企业报送结果导出
     * @param data
     * @param request
     * @param response
     * @return
     */
    @PostMapping("/tseyc/bsjg")
    public void tseYcBsjgExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="退税预测企业报送结果"+System.currentTimeMillis();
        String reqStr = data.replace("&quot;", "\"");
        TseYcQyBsjgQueryDTO dto = getAndCheckParam(reqStr,TseYcQyBsjgQueryDTO.class);
        if("1".equals(dto.getBsly())){
            filename = "(易税云单证备案)"+filename;
        }else {
            filename = "(老电局便捷退税)"+filename;
        }
        dto.setPageNo(1);
        dto.setPageSize(EXCEL_MAX_NUM);
        if (StringUtils.isEmpty(dto.getSwjgDm())){
            dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
        }
        try{
            List<TseYcQyBsjgQueryVO> list = tseYcService.qyBsjgQuery(dto);
            if(CollectionUtils.isEmpty(list)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            TseYcQyBsjgQueryVO hj = tseYcService.qyBsjgStat(dto);
            hj.setTjny("合计");
            list.add(hj);
            exportExcelService.exportExcel(filename,response, list, TseYcQyBsjgQueryVO.class);
        }catch (Exception e){
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }

    @PostMapping("/tseyc/zdqy")
    public void tseycZdqyExport(String data, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String filename="退税预测重点企业名册_"+System.currentTimeMillis();
        String reqStr = data.replace("&quot;", "\"");
        TseYcZdqyPageDTO dto =getParam(reqStr, TseYcZdqyPageDTO.class);
        dto.setPageNo(1);
        dto.setPageSize(EXCEL_MAX_NUM);
        if (StringUtils.isEmpty(dto.getSwjgDm())){
            dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
        }
        try{
            List<TseYcZdqyVO> list = tseYcService.pageZdqy(dto);
            if(CollectionUtils.isEmpty(list)){
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportExcelService.exportExcel(filename,response, list, TseYcZdqyVO.class);
        }catch (Exception e){
            response.setContentType("text/html");
            response.getOutputStream().print(new String(getJsCallback(e.getMessage())
                    .getBytes(StandardCharsets.UTF_8),StandardCharsets.ISO_8859_1));
            response.getOutputStream().flush();
            response.getOutputStream().close();
        }
    }
}
