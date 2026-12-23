package com.tl.bjts.swgl.cxfw.controller;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.cxfw.annotation.OpLog;
import com.tl.bjts.swgl.cxfw.annotation.TLParam;
import com.tl.bjts.swgl.cxfw.biz.OpLogContext;
import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.ResultCode;
import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryQueryHistoryDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryQueryBaVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryQueryEntVO;
import com.tl.bjts.swgl.cxfw.service.ExportService;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import com.tl.bjts.swgl.cxfw.service.ywry.YwryQueryService;
import com.tl.bjts.swgl.cxfw.utils.TlConst;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.common.ext.annotation.ExcelSetting;

/**
 * 说明：备案情况查询（税务端第二个菜单）控制器
 * 说明：查询岗 YWRY_CX 与审核岗 YWRY_CZ 都放行，两个角色看到的页面与数据完全一致
 * 说明：本菜单不做列配置，导出恒为全部固定列，前端不需要传排除列参数
 * 作者：Mamf
 * 日期：2026-11-11
 */
@RestController
@RequestMapping("ywry/query")
public class YwryQueryController extends TLBaseController {

    private static final Logger LOGGER = LoggerFactory.getLogger(YwryQueryController.class);

    /**
     * 操作留痕业务模块标识
     */
    private static final String MODULE = "ywryQuery";

    /**
     * 默认每页条数
     */
    private static final int DEFAULT_PAGE_SIZE = 20;

    @Resource
    private YwryQueryService ywryQueryService;

    @Resource
    private CommonService commonService;

    @Resource
    private ExportService exportService;

    @Resource
    private AppProperties appProperties;

    /**
     * 企业视角列表查询
     */
    @PostMapping("ent/list")
    public SimpleResult entList(HttpServletRequest request) throws IOException {
        YwryQueryDTO dto = getAndCheckParam(request.getInputStream(), YwryQueryDTO.class);
        fillScope(dto);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        List list = super.transferDictCode(ywryQueryService.queryEntList(dto));
        SimpleResult rtn = new SimpleResult();
        rtn.setData(dealPageInfo(list));
        return rtn;
    }

    /**
     * 企业视角总数（企业户数）
     */
    @PostMapping("ent/count")
    public SimpleResult entCount(HttpServletRequest request) throws IOException {
        YwryQueryDTO dto = getParam(request.getInputStream(), YwryQueryDTO.class);
        fillScope(dto);
        SimpleResult rtn = new SimpleResult();
        rtn.setData(buildCount(ywryQueryService.countEntList(dto)));
        return rtn;
    }

    /**
     * 企业视角导出
     */
    @PostMapping("ent/list/export")
    @OpLog(module = MODULE, type = 2, desc = "备案情况查询(企业视角)导出", saveCondition = true, saveCount = true,
            saveExportCols = true)
    public void ywryQueryEntExport(String data, HttpServletRequest request, HttpServletResponse response,
            @TLParam List<String> exual) throws IOException {
        String filename = "备案情况查询(企业视角)" + new Date().getTime();
        String reqStr = data == null ? "" : data.replace("&quot;", "\"");
        YwryQueryDTO dto = getParam(reqStr, YwryQueryDTO.class);
        try {
            fillScope(dto);
            OpLogContext.setCondition(dto);
            int size = ywryQueryService.countEntList(dto);
            checkExportSize(size);
            OpLogContext.setDataCount(size);
            List list = super.transferDictCode(ywryQueryService.queryEntList(dto));
            if (list == null || list.isEmpty()) {
                throw new BusinessException("【备案情况查询】无可导出的数据");
            }
            OpLogContext.setExportCols(resolveExportCols(YwryQueryEntVO.class));
            exportService.exportExcel(filename, response, list, YwryQueryEntVO.class, exual);
        } catch (Exception e) {
            LOGGER.error("备案情况查询(企业视角)导出出错:", e);
            exportService.processErrorResponse(response, TlUtils.getErrorMsg(e));
        }
    }

    /**
     * 业务员视角列表查询
     */
    @PostMapping("ba/list")
    public SimpleResult baList(HttpServletRequest request) throws IOException {
        YwryQueryDTO dto = getAndCheckParam(request.getInputStream(), YwryQueryDTO.class);
        fillScope(dto);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        List list = super.transferDictCode(ywryQueryService.queryBaList(dto));
        SimpleResult rtn = new SimpleResult();
        rtn.setData(dealPageInfo(list));
        return rtn;
    }

    /**
     * 业务员视角总数（备案记录条数）
     */
    @PostMapping("ba/count")
    public SimpleResult baCount(HttpServletRequest request) throws IOException {
        YwryQueryDTO dto = getParam(request.getInputStream(), YwryQueryDTO.class);
        fillScope(dto);
        SimpleResult rtn = new SimpleResult();
        rtn.setData(buildCount(ywryQueryService.countBaList(dto)));
        return rtn;
    }

    /**
     * 业务员视角导出
     */
    @PostMapping("ba/list/export")
    @OpLog(module = MODULE, type = 2, desc = "备案情况查询(业务员视角)导出", saveCondition = true, saveCount = true,
            saveExportCols = true)
    public void ywryQueryBaExport(String data, HttpServletRequest request, HttpServletResponse response,
            @TLParam List<String> exual) throws IOException {
        String filename = "备案情况查询(业务员视角)" + new Date().getTime();
        String reqStr = data == null ? "" : data.replace("&quot;", "\"");
        YwryQueryDTO dto = getParam(reqStr, YwryQueryDTO.class);
        try {
            fillScope(dto);
            OpLogContext.setCondition(dto);
            int size = ywryQueryService.countBaList(dto);
            checkExportSize(size);
            OpLogContext.setDataCount(size);
            List list = super.transferDictCode(ywryQueryService.queryBaList(dto));
            if (list == null || list.isEmpty()) {
                throw new BusinessException("【备案情况查询】无可导出的数据");
            }
            OpLogContext.setExportCols(resolveExportCols(YwryQueryBaVO.class));
            exportService.exportExcel(filename, response, list, YwryQueryBaVO.class, exual);
        } catch (Exception e) {
            LOGGER.error("备案情况查询(业务员视角)导出出错:", e);
            exportService.processErrorResponse(response, TlUtils.getErrorMsg(e));
        }
    }

    /**
     * 业务员明细（单条备案完整信息）
     */
    @PostMapping("ba/detail")
    public SimpleResult baDetail(HttpServletRequest request) throws IOException {
        YwryQueryDTO dto = getParam(request.getInputStream(), YwryQueryDTO.class);
        fillScope(dto);
        if (dto.getBaId() == null) {
            throw new BusinessException("【备案ID】不能为空");
        }
        SimpleResult rtn = new SimpleResult();
        rtn.setData(super.transferDictCode(ywryQueryService.detail(dto.getBaId(), dto.getQxdm())));
        return rtn;
    }

    /**
     * 变更历史版本列表
     */
    @PostMapping("history/list")
    public SimpleResult historyList(HttpServletRequest request) throws IOException {
        YwryQueryHistoryDTO dto = getParam(request.getInputStream(), YwryQueryHistoryDTO.class);
        fillHistoryScope(dto);
        if (isBlank(dto.getZjhm())) {
            throw new BusinessException("【证件号码】不能为空");
        }
        Map<String, Object> data = ywryQueryService.queryHistory(dto);
        Object rows = data.get("rows");
        if (rows instanceof List) {
            data.put("rows", super.transferDictCode((List) rows));
        }
        SimpleResult rtn = new SimpleResult();
        rtn.setData(data);
        return rtn;
    }

    /**
     * 变更历史页「备案企业」下拉
     */
    @PostMapping("history/ent")
    public SimpleResult historyEnt(HttpServletRequest request) throws IOException {
        YwryQueryHistoryDTO dto = getParam(request.getInputStream(), YwryQueryHistoryDTO.class);
        fillHistoryScope(dto);
        if (isBlank(dto.getZjhm())) {
            throw new BusinessException("【证件号码】不能为空");
        }
        SimpleResult rtn = new SimpleResult();
        rtn.setData(ywryQueryService.queryHistoryEntList(dto));
        return rtn;
    }

    /**
     * 分类管理等级下拉
     */
    @PostMapping("flgldj")
    public SimpleResult flgldj(HttpServletRequest request) throws IOException {
        SimpleResult rtn = new SimpleResult();
        rtn.setData(ywryQueryService.queryFlgldj());
        return rtn;
    }

    // ==================== 公共方法 ====================

    /**
     * 回填辖区代码与分页参数
     */
    private void fillScope(YwryQueryDTO dto) {
        dto.setQxdm(commonService.getQxdm());
        if(dto.getSwjgdm() != null){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }
        int pageNo = dto.getPageNo() == null || dto.getPageNo() < 1 ? 1 : dto.getPageNo();
        int pageSize = dto.getPageSize() == null || dto.getPageSize() < 1 ? DEFAULT_PAGE_SIZE : dto.getPageSize();
        if (pageSize > appProperties.getLimitApiPageSize()) {
            pageSize = appProperties.getLimitApiPageSize();
        }
        dto.setPageNo(pageNo);
        dto.setPageSize(pageSize);
    }

    /**
     * 回填辖区代码
     */
    private void fillHistoryScope(YwryQueryHistoryDTO dto) {
        dto.setQxdm(commonService.getQxdm());
    }

    /**
     * 构造计数返回体
     */
    private Map<String, Object> buildCount(int count) {
        Map<String, Object> data = new LinkedHashMap<String, Object>();
        data.put("count", Long.valueOf(count));
        return data;
    }

    /**
     * 导出条数上限校验
     */
    private void checkExportSize(int size) {
        long limit = appProperties.getYwryExportDataSize();
        if (size > limit) {
            throw new BusinessException(ResultCode.EXCEL_TOO_MANY.getMsg() + "(支持最大" + limit + "条导出)");
        }
    }

    /**
     * 推导本次实际导出的列，用于操作留痕
     * 说明：本页不做列配置，导出列恒为 @ExcelSetting 标注的全部列，
     *      这里按注解的 isFirst -> nextColName 链推导列顺序，链断裂时按声明顺序兜底补齐
     */
    private List<String> resolveExportCols(Class<?> clazz) {
        List<String> cols = new ArrayList<String>();
        Map<String, String> nextCols = new HashMap<String, String>();
        for (Field field : clazz.getDeclaredFields()) {
            ExcelSetting setting = field.getAnnotation(ExcelSetting.class);
            if (setting == null) {
                continue;
            }
            String next = setting.nextColName();
            if (next != null && next.trim().length() > 0) {
                nextCols.put(field.getName(), next.trim());
            }
            if (setting.isFirst()) {
                String current = field.getName();
                while (current != null && !cols.contains(current)) {
                    cols.add(current);
                    current = nextCols.get(current);
                }
                break;
            }
        }
        for (Field field : clazz.getDeclaredFields()) {
            if (field.getAnnotation(ExcelSetting.class) == null) {
                continue;
            }
            if (!cols.contains(field.getName())) {
                cols.add(field.getName());
            }
        }
        return cols;
    }

    /**
     * 取分页结果总记录数，非分页列表取实际条数
     */
    private int totalCount(List list) {
        if (list instanceof com.github.pagehelper.Page) {
            return (int) ((com.github.pagehelper.Page) list).getTotal();
        }
        return list == null ? 0 : list.size();
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
