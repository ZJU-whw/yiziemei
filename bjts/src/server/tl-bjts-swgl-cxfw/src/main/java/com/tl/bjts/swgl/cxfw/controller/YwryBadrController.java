package com.tl.bjts.swgl.cxfw.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresRoles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.cxfw.annotation.OpLog;
import com.tl.bjts.swgl.cxfw.annotation.TLParam;
import com.tl.bjts.swgl.cxfw.biz.OpLogContext;
import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.ResultCode;
import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.domain.SysCfgTableColumn;
import com.tl.bjts.swgl.cxfw.model.domain.SysUser;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryBadrDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryBadrHandleDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryQueryDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryBadrListVO;
import com.tl.bjts.swgl.cxfw.service.ExportService;
import com.tl.bjts.swgl.cxfw.service.impl.BasisService;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import com.tl.bjts.swgl.cxfw.service.ywry.YwryBadrService;
import com.tl.bjts.swgl.cxfw.utils.TlConst;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;

/**
 * 说明：备案确认管理（税务端待办工作台）控制器
 * 说明：查询与导出需 YWRY_CX 角色，办理类操作需 YWRY_CZ 角色
 * 说明：导出方法名 ywrybadrExport 即列配置 tcode，须与 SYS_CFG_TABLE_COLUMN.T_CODE 一致
 * 作者：Mamf
 * 日期：2026-11-11
 */
@RestController
@RequestMapping("ywry/badr")
public class YwryBadrController extends TLBaseController {

    private static final Logger LOGGER = LoggerFactory.getLogger(YwryBadrController.class);

    /**
     * 列配置 tcode，与导出方法名保持一致
     */
    private static final String TCODE = "ywrybadrExport";

    /**
     * 操作留痕业务模块标识
     */
    private static final String MODULE = "ywryBadr";

    /**
     * 默认每页条数
     */
    private static final int DEFAULT_PAGE_SIZE = 20;

    @Resource
    private YwryBadrService ywryBadrService;

    @Resource
    private CommonService commonService;

    @Resource
    private BasisService basisService;

    @Resource
    private ExportService exportService;

    @Resource
    private AppProperties appProperties;

    /**
     * 分组待办计数：待确认 / 待回退申请 / 待备任务 / 全部
     */
    @PostMapping("count")
    public SimpleResult count(HttpServletRequest request) throws IOException {
        YwryBadrDTO dto = getParam(request.getInputStream(), YwryBadrDTO.class);
        fillScope(dto);
        SimpleResult rtn = new SimpleResult();
        rtn.setData(ywryBadrService.countGroup(dto));
        return rtn;
    }

    /**
     * 待办列表查询
     */
    @PostMapping("list")
    public SimpleResult list(HttpServletRequest request) throws IOException {
        YwryBadrDTO dto = getAndCheckParam(request.getInputStream(), YwryBadrDTO.class);
        fillScope(dto);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        List list = super.transferDictCode(ywryBadrService.queryList(dto));
        SimpleResult rtn = new SimpleResult();
        rtn.setData(dealPageInfo(list));
        return rtn;
    }

    /**
     * 确认弹窗详情
     */
    @PostMapping("detail")
    public SimpleResult detail(HttpServletRequest request) throws IOException {
        YwryBadrDTO dto = getParam(request.getInputStream(), YwryBadrDTO.class);
        fillScope(dto);
        if (dto.getBaId() == null) {
            throw new BusinessException("【备案ID】不能为空");
        }
        YwryBadrListVO vo = ywryBadrService.detail(dto.getBaId(), dto.getQxdm());
        if (vo == null) {
            throw new BusinessException("未查询到备案记录，或该记录不在当前主管退税机关辖区范围内");
        }
        SimpleResult rtn = new SimpleResult();
        rtn.setData(super.transferDictCode(vo));
        return rtn;
    }

    /**
     * 证件照片查看：返回 Base64 图片内容
     * 说明：照片存于 OSS，服务端读取后以 Base64 返回，前端用 data 协议渲染
     */
    @PostMapping("photo")
    public SimpleResult photo(HttpServletRequest request) throws IOException {
        YwryBadrDTO dto = getParam(request.getInputStream(), YwryBadrDTO.class);
        fillScope(dto);
        if (dto.getBaId() == null) {
            throw new BusinessException("【备案ID】不能为空");
        }
        SimpleResult rtn = new SimpleResult();
        rtn.setData(ywryBadrService.photo(dto.getBaId(), dto.getQxdm()));
        return rtn;
    }

    /**
     * 关联企业清单（按业务员证件号码归集）
     */
    @PostMapping("entlist")
    public SimpleResult entlist(HttpServletRequest request) throws IOException {
        YwryBadrDTO dto = getAndCheckParam(request.getInputStream(), YwryBadrDTO.class);
        fillScope(dto);
        if (isBlank(dto.getZjhm())) {
            throw new BusinessException("【证件号码】不能为空");
        }
        SimpleResult rtn = new SimpleResult();
        rtn.setData(ywryBadrService.entList(dto.getZjhm(), dto.getQxdm()));
        return rtn;
    }

    /**
     * 按企业筛选弹框：按企业聚合待确认 / 待回退 / 待备任务三个待办数
     * 说明：弹框属辅助检索，不写操作日志
     */
    @PostMapping("entpick")
    public SimpleResult entpick(HttpServletRequest request) throws IOException {
        YwryQueryDTO dto = getAndCheckParam(request.getInputStream(), YwryQueryDTO.class);
        fillScope(dto);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        List list = ywryBadrService.entPick(dto);
        SimpleResult rtn = new SimpleResult();
        rtn.setData(dealPageInfo(list));
        return rtn;
    }

    /**
     * 确认备案
     */
    @PostMapping("confirm")
    @RequiresRoles(TlConst.ROLE_YWRY_HANDLE)
    public SimpleResult confirm(HttpServletRequest request) throws IOException {
        YwryBadrHandleDTO dto = getParam(request.getInputStream(), YwryBadrHandleDTO.class);
        fillHandle(dto);
        SimpleResult rtn = new SimpleResult();
        rtn.setData(ywryBadrService.confirm(dto));
        return rtn;
    }

    /**
     * 税务主动回退
     */
    @PostMapping("return")
    @RequiresRoles(TlConst.ROLE_YWRY_HANDLE)
    public SimpleResult returnBa(HttpServletRequest request) throws IOException {
        YwryBadrHandleDTO dto = getParam(request.getInputStream(), YwryBadrHandleDTO.class);
        fillHandle(dto);
        SimpleResult rtn = new SimpleResult();
        rtn.setData(ywryBadrService.returnBa(dto));
        return rtn;
    }

    /**
     * 受理企业回退申请
     * 说明：须传回退原因 htyy，缺失时报【回退原因】不能为空
     */
    @PostMapping("accept")
    @RequiresRoles(TlConst.ROLE_YWRY_HANDLE)
    public SimpleResult accept(HttpServletRequest request) throws IOException {
        YwryBadrHandleDTO dto = getParam(request.getInputStream(), YwryBadrHandleDTO.class);
        fillHandle(dto);
        SimpleResult rtn = new SimpleResult();
        rtn.setData(ywryBadrService.accept(dto));
        return rtn;
    }

    /**
     * 驳回企业回退申请
     */
    @PostMapping("reject")
    @RequiresRoles(TlConst.ROLE_YWRY_HANDLE)
    public SimpleResult reject(HttpServletRequest request) throws IOException {
        YwryBadrHandleDTO dto = getParam(request.getInputStream(), YwryBadrHandleDTO.class);
        fillHandle(dto);
        SimpleResult rtn = new SimpleResult();
        rtn.setData(ywryBadrService.reject(dto));
        return rtn;
    }

    /**
     * 待办列表导出
     * 说明：方法名即列配置 tcode，前端 basis/columprofile 需传相同 tcode
     */
    @PostMapping("list/export")
    @OpLog(module = MODULE, type = 2, desc = "备案确认管理导出", saveCondition = true, saveCount = true,
            saveExportCols = true)
    public void ywrybadrExport(String data, HttpServletRequest request, HttpServletResponse response,
            @TLParam List<String> exual) throws IOException {
        String filename = "备案确认管理" + new Date().getTime();
        String reqStr = data == null ? "" : data.replace("&quot;", "\"");
        YwryBadrDTO dto = getParam(reqStr, YwryBadrDTO.class);
        try {
            fillScope(dto);
            OpLogContext.setCondition(dto);
            int size = ywryBadrService.countList(dto);
            if (size > appProperties.getYwryExportDataSize()) {
                throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg()
                        + "(支持最大" + appProperties.getYwryExportDataSize() + "条导出)");
            }
            OpLogContext.setDataCount(size);
            List list = super.transferDictCode(ywryBadrService.queryList(dto));
            if (list == null || list.isEmpty()) {
                throw new BusinessException("【备案确认管理】无可导出的数据");
            }
            OpLogContext.setExportCols(resolveExportCols(exual));
            exportService.exportExcel(filename, response, list, YwryBadrListVO.class, exual);
        } catch (Exception e) {
            LOGGER.error("备案确认管理导出出错:", e);
            exportService.processErrorResponse(response, TlUtils.getErrorMsg(e));
        }
    }

    /**
     * 回填辖区代码与分页参数
     */
    private void fillScope(YwryBadrDTO dto) {
        dto.setQxdm(commonService.getQxdm());
        if(dto.getSwjgdm() != null){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }
        int[] page = resolvePage(dto.getPageNo(), dto.getPageSize());
        dto.setPageNo(page[0]);
        dto.setPageSize(page[1]);
    }

    /**
     * 回填辖区代码与分页参数（企业筛选弹框用）
     */
    private void fillScope(YwryQueryDTO dto) {
        dto.setQxdm(commonService.getQxdm());
        if(dto.getSwjgdm() != null){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }
        int[] page = resolvePage(dto.getPageNo(), dto.getPageSize());
        dto.setPageNo(page[0]);
        dto.setPageSize(page[1]);
    }

    /**
     * 计算分页参数：页码默认 1，每页条数默认 20 且受接口上限约束
     */
    private int[] resolvePage(Integer pageNo, Integer pageSize) {
        int no = pageNo == null || pageNo < 1 ? 1 : pageNo;
        int size = pageSize == null || pageSize < 1 ? DEFAULT_PAGE_SIZE : pageSize;
        if (size > appProperties.getLimitApiPageSize()) {
            size = appProperties.getLimitApiPageSize();
        }
        return new int[] {no, size};
    }

    /**
     * 回填辖区代码与操作人信息
     */
    private void fillHandle(YwryBadrHandleDTO dto) {
        SysUser user = commonService.getCurrentUser();
        dto.setQxdm(commonService.getQxdm());
        if (user != null) {
            dto.setCzryDm(user.getCzryDm());
            dto.setCzryMc(user.getCzryMc());
            dto.setSwjgDm(user.getSwjgDm());
        }
    }

    /**
     * 计算本次实际导出的列，用于操作留痕
     * 说明：exual 中为被排除的列，实际导出列 = 全部有效列 - 排除列
     */
    private List<String> resolveExportCols(List<String> exual) {
        List<String> cols = new ArrayList<String>();
        List<SysCfgTableColumn> columns = basisService.getUserTableColumn(TCODE);
        if (columns == null) {
            return cols;
        }
        for (SysCfgTableColumn column : columns) {
            String code = column.getT_c_code();
            if (code == null || (exual != null && exual.contains(code))) {
                continue;
            }
            cols.add(code);
        }
        return cols;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
