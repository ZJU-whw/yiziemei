package com.tl.bjts.swgl.cxfw.controller;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.shiro.authz.annotation.RequiresRoles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.cxfw.annotation.TLParam;
import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.ResultCode;
import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.domain.SysUser;
import com.tl.bjts.swgl.cxfw.model.dto.ajxx.AjxxFlowDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ajxx.AjxxQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ajxx.AjxxSaveDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ajxx.AjxxCdListVO;
import com.tl.bjts.swgl.cxfw.model.vo.ajxx.AjxxGxkListVO;
import com.tl.bjts.swgl.cxfw.service.ExportService;
import com.tl.bjts.swgl.cxfw.service.ajxx.AjxxService;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import com.tl.bjts.swgl.cxfw.utils.TlConst;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;

/**
 * 说明：案件信息共享库控制器（案件信息传递 + 共享库查询），本模块全部接口收敛于此单一入口类
 * 说明：统一以权限 AJGX 鉴权；目标状态由后端按接口功能赋值，前端不提交状态
 * 说明：操作按钮显示由前端按登录层级×状态控制，后端仅返回状态码
 * 作者：Mamf
 * 日期：2026-11-27
 */
@RestController
@RequestMapping("ajxx")
public class AjxxController extends TLBaseController {

    private static final Logger logger = LoggerFactory.getLogger(AjxxController.class);

    /** 默认每页条数 */
    private static final int DEFAULT_PAGE_SIZE = 20;

    @Resource
    private AjxxService ajxxService;

    @Resource
    private CommonService commonService;

    @Resource
    private AppProperties appProperties;

    @Resource
    private ExportService exportService;

    // ==================== 案件信息传递 ====================

    /** 3.1 传递单列表查询 */
    @PostMapping("cd/list")
    public SimpleResult cdList(HttpServletRequest request) throws IOException {
        AjxxQueryDTO dto = getAndCheckParam(request.getInputStream(), AjxxQueryDTO.class);
        fillScope(dto);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        List<AjxxCdListVO> list = ajxxService.queryCdList(dto);
        List rows = super.transferDictCode(list);
        SimpleResult rtn = new SimpleResult();
        rtn.setData(dealPageInfo(rows));
        return rtn;
    }

    /** 3.2 传递单列表导出 */
    @PostMapping("cd/export")
    public void cdExport(String data, HttpServletResponse response, @TLParam List<String> exual) throws Exception {
        AjxxQueryDTO dto = parseData(data);
        fillScope(dto);
        try {
            List<AjxxCdListVO> list = ajxxService.queryCdList(dto);
            checkExportSize(list.size());
            List rows = super.transferDictCode(list);
            if (CollectionUtils.isEmpty(rows)) {
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportService.exportExcel("案件信息传递", response, rows, AjxxCdListVO.class, exual);
        } catch (BusinessException e) {
            exportService.processErrorResponse(response, e.getMessage());
        }
    }

    /** 3.3 传递单详情 */
    @PostMapping("cd/detail")
    public SimpleResult cdDetail(HttpServletRequest request) throws IOException {
        AjxxFlowDTO dto = getAndCheckParam(request.getInputStream(), AjxxFlowDTO.class);
        // 回填登录人权限机关前缀，SQL 侧做归属托底校验，防止越权查看他机关案件
        dto.setQxdm(commonService.getQxdm());
        SimpleResult rtn = new SimpleResult();
        rtn.setData(super.transferDictCode(ajxxService.detail(dto.getJcajxxuuid(), dto.getQxdm())));
        return rtn;
    }

    /** 3.4 区县局补充保存 */
    @PostMapping("cd/save")
    public SimpleResult cdSave(HttpServletRequest request) throws IOException {
        AjxxSaveDTO dto = getAndCheckParam(request.getInputStream(), AjxxSaveDTO.class);
        fillOperator4Save(dto);
        ajxxService.save(dto);
        return new SimpleResult();
    }

    /** 3.5 区县局上报 */
    @PostMapping("cd/submit")
    public SimpleResult cdSubmit(HttpServletRequest request) throws IOException {
        AjxxSaveDTO dto = getAndCheckParam(request.getInputStream(), AjxxSaveDTO.class);
        fillOperator4Save(dto);
        ajxxService.submit(dto);
        return new SimpleResult();
    }

    /** 3.6 地市局审核-回退 */
    @PostMapping("cd/dsjReturn")
    public SimpleResult dsjReturn(HttpServletRequest request) throws IOException {
        AjxxFlowDTO dto = getAndCheckParam(request.getInputStream(), AjxxFlowDTO.class);
        fillOperator4Flow(dto);
        ajxxService.dsjReturn(dto);
        return new SimpleResult();
    }

    /** 3.7 地市局审核-上报 */
    @PostMapping("cd/dsjSubmit")
    public SimpleResult dsjSubmit(HttpServletRequest request) throws IOException {
        AjxxFlowDTO dto = getAndCheckParam(request.getInputStream(), AjxxFlowDTO.class);
        fillOperator4Flow(dto);
        ajxxService.dsjSubmit(dto);
        return new SimpleResult();
    }

    /** 3.8 省局复核-回退 */
    @PostMapping("cd/sjReturn")
    public SimpleResult sjReturn(HttpServletRequest request) throws IOException {
        AjxxFlowDTO dto = getAndCheckParam(request.getInputStream(), AjxxFlowDTO.class);
        fillOperator4Flow(dto);
        ajxxService.sjReturn(dto);
        return new SimpleResult();
    }

    /** 3.9 省局复核-归档确认 */
    @PostMapping("cd/sjConfirm")
    public SimpleResult sjConfirm(HttpServletRequest request) throws IOException {
        AjxxFlowDTO dto = getAndCheckParam(request.getInputStream(), AjxxFlowDTO.class);
        fillOperator4Flow(dto);
        ajxxService.sjConfirm(dto);
        return new SimpleResult();
    }

    /** 3.10 案件剖析报告-上传 */
    @PostMapping("cd/attach/upload")
    public SimpleResult attachUpload(@RequestParam("jcajxxuuid") String jcajxxuuid,
                                     @RequestParam("file") MultipartFile file) throws Exception {
        requireUuid(jcajxxuuid);
        if (file == null || file.isEmpty()) {
            throw new BusinessException(ResultCode.UPLOAD_FILE_EMPTY);
        }
        // 先于读入内存校验大小与类型，规避大文件 getBytes() 引发 OOM
        checkAttachSizeAndExt(file);
        SysUser user = commonService.getCurrentUser();
        String path = ajxxService.uploadAttach(jcajxxuuid, file.getBytes(), file.getOriginalFilename(),
                commonService.getQxdm(), user.getCzryDm());
        SimpleResult rtn = new SimpleResult();
        Map<String, String> data = new HashMap<String, String>();
        data.put("ajpxbg", path);
        rtn.setData(data);
        return rtn;
    }

    /**
     * 3.11 案件剖析报告-查看
     * 说明：接口地址与入参保持不变，响应改为直接输出 OSS 中的 PDF 文件流，不再返回 JSON 路径
     * 说明：文件名同时给出 filename 与 RFC5987 形式的 filename*，兼容中文名
     */
    @PostMapping("cd/attach/view")
    public void attachView(HttpServletRequest request, HttpServletResponse response) throws IOException {
        AjxxFlowDTO dto = getAndCheckParam(request.getInputStream(), AjxxFlowDTO.class);
        try {
            byte[] data = ajxxService.viewAttach(dto.getJcajxxuuid());
            writePdf(response, data, "案件剖析报告_" + dto.getJcajxxuuid() + ".pdf");
        } catch (Exception e) {
            logger.error("预览PDF报告异常，uuid={}", dto.getJcajxxuuid(), e);
            String msg = TlUtils.getErrorMsg(e);
            TlUtils.processErrorResponse(response,msg);
        }
    }

    /** 3.12 案件剖析报告-删除 */
    @PostMapping("cd/attach/delete")
    public SimpleResult attachDelete(HttpServletRequest request) throws IOException {
        AjxxFlowDTO dto = getAndCheckParam(request.getInputStream(), AjxxFlowDTO.class);
        ajxxService.deleteAttach(dto.getJcajxxuuid(), commonService.getQxdm());
        return new SimpleResult();
    }

    // ==================== 共享库查询 ====================

    /** 3.13 共享库列表查询 */
    @PostMapping("gxk/list")
    public SimpleResult gxkList(HttpServletRequest request) throws IOException {
        AjxxQueryDTO dto = getAndCheckParam(request.getInputStream(), AjxxQueryDTO.class);
        fillScope(dto);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        List<AjxxGxkListVO> list = ajxxService.queryGxkList(dto);
        List rows = super.transferDictCode(list);
        SimpleResult rtn = new SimpleResult();
        rtn.setData(dealPageInfo(rows));
        return rtn;
    }

    /** 3.14 共享库列表导出 */
    @PostMapping("gxk/export")
    public void gxkExport(String data, HttpServletResponse response, @TLParam List<String> exual) throws Exception {
        AjxxQueryDTO dto = parseData(data);
        fillScope(dto);
        try {
            List<AjxxGxkListVO> list = ajxxService.queryGxkList(dto);
            checkExportSize(list.size());
            List rows = super.transferDictCode(list);
            if (CollectionUtils.isEmpty(rows)) {
                throw new BusinessException(ResultCode.EXCEL_ISEMPTY);
            }
            exportService.exportExcel("案件信息共享库", response, rows, AjxxGxkListVO.class, exual);
        } catch (BusinessException e) {
            exportService.processErrorResponse(response, e.getMessage());
        }
    }

    /** 3.15 共享库查看 */
    @PostMapping("gxk/detail")
    public SimpleResult gxkDetail(HttpServletRequest request) throws IOException {
        AjxxFlowDTO dto = getAndCheckParam(request.getInputStream(), AjxxFlowDTO.class);
        // 回填登录人权限机关前缀，SQL 侧做归属托底校验，防止越权查看他机关案件
        dto.setQxdm(commonService.getQxdm());
        SimpleResult rtn = new SimpleResult();
        rtn.setData(super.transferDictCode(ajxxService.detail(dto.getJcajxxuuid(), dto.getQxdm())));
        return rtn;
    }

    // ==================== 公共方法 ====================

    /** 回填权限前缀、机关收窄与分页参数 */
    private void fillScope(AjxxQueryDTO dto) {
        dto.setQxdm(commonService.getQxdm());
        if (dto.getSwjgdm() != null) {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }
        int no = dto.getPageNo() == null || dto.getPageNo() < 1 ? 1 : dto.getPageNo();
        int size = dto.getPageSize() == null || dto.getPageSize() < 1 ? DEFAULT_PAGE_SIZE : dto.getPageSize();
        if (size > appProperties.getLimitApiPageSize()) {
            size = appProperties.getLimitApiPageSize();
        }
        dto.setPageNo(no);
        dto.setPageSize(size);
    }

    private AjxxQueryDTO parseData(String data) {
        String reqStr = data == null ? "{}" : data.replace("&quot;", "\"");
        AjxxQueryDTO dto = getParam(reqStr, AjxxQueryDTO.class);
        return dto == null ? new AjxxQueryDTO() : dto;
    }

    private void fillOperator4Save(AjxxSaveDTO dto) {
        SysUser user = commonService.getCurrentUser();
        dto.setQxdm(commonService.getQxdm());
        if (user != null) {
            dto.setXgrDm(user.getCzryDm());
        }
    }

    private void fillOperator4Flow(AjxxFlowDTO dto) {
        SysUser user = commonService.getCurrentUser();
        dto.setQxdm(commonService.getQxdm());
        if (user != null) {
            dto.setCzrDm(user.getCzryDm());
        }
    }

    private void checkExportSize(int size) {
        Long max = appProperties.getExportDataSize();
        if (max != null && size > max) {
            throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + max + "条导出)");
        }
    }

    private void requireUuid(String uuid) {
        if (uuid == null || uuid.trim().isEmpty()) {
            throw new BusinessException("【传递单主键】不能为空");
        }
    }

    /**
     * 附件上传前置校验：大小上限 + 扩展名白名单
     * 说明：上限与白名单由 Nacos 配置(ajxxAttachMaxSizeMb/ajxxAttachAllowExt)控制，默认 20MB / docx,pdf
     */
    private void checkAttachSizeAndExt(MultipartFile file) {
        int maxMb = appProperties.getAjxxAttachMaxSizeMb();
        long max = (long) maxMb * 1024 * 1024;
        if (file.getSize() > max) {
            throw new BusinessException("案件剖析报告大小不能超过" + maxMb + "MB");
        }
        String originalName = file.getOriginalFilename();
        String ext = (originalName == null || originalName.lastIndexOf('.') < 0)
                ? "" : originalName.substring(originalName.lastIndexOf('.') + 1).toLowerCase();
        if ("doc".equals(ext)) {
            throw new BusinessException("暂不支持 .doc（旧版 Word）格式，请另存为 .docx 或导出为 PDF 后再上传");
        }
        String allow = appProperties.getAjxxAttachAllowExt();
        boolean ok = false;
        if (allow != null) {
            for (String a : allow.split(",")) {
                if (a.trim().equalsIgnoreCase(ext)) {
                    ok = true;
                    break;
                }
            }
        }
        if (!ok) {
            throw new BusinessException("案件剖析报告仅支持 " + allow + " 格式");
        }
    }

    /**
     * 将 PDF 字节流写入响应体
     * 说明：Content-Disposition 用 inline，支持前端内嵌预览；需要强制下载时前端自行 blob 化即可
     */
    private void writePdf(HttpServletResponse response, byte[] data, String fileName) throws IOException {
        String encoded = URLEncoder.encode(fileName, "UTF-8").replace("+", "%20");
        response.setContentType("application/pdf");
        response.setContentLength(data.length);
        response.setHeader("Content-Disposition", "inline; filename=\"" + encoded + "\"; filename*=UTF-8''" + encoded);
        response.getOutputStream().write(data);
        response.getOutputStream().flush();
    }
}
