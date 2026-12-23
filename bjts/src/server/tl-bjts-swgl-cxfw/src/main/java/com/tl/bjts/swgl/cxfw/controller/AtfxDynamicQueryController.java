package com.tl.bjts.swgl.cxfw.controller;

import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.DynamicQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.TableGroupVO;
import com.tl.bjts.swgl.cxfw.service.ExportService;
import com.tl.bjts.swgl.cxfw.service.impl.AtfxExcelExportService;
import com.tl.bjts.swgl.cxfw.service.impl.TableFieldService;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.common.ext.utils.BaseController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * @description 案头分析动态查询控制器
 * @author: Mamf
 * @date: 2025/11/5 11:13
 */
@RequestMapping("atfx")
@RestController
public class AtfxDynamicQueryController extends BaseController {

    @Resource
    private TableFieldService tableFieldService;
    @Resource
    private AtfxExcelExportService excelExportService;
    @Resource
    ExportService exportService;


    /**
     * 返回所有表的树形结构（包含表信息及字段配置）
     * 传入企业类型码 qylx（1=生产，2=外贸）时过滤非当前类型专属菜单；为空时返回全部
     */
    @PostMapping("/query/tables")
    public SimpleResult getAllTables(HttpServletRequest request) throws IOException {
        SimpleResult<List<TableGroupVO>> rtn = new SimpleResult<>();
        String qylx = null;
        DynamicQueryDTO dto = getParam(request.getInputStream(), DynamicQueryDTO.class);
        if (dto != null) {
            qylx = dto.getQylx();
        }
        List<TableGroupVO> tableGroupVOS = tableFieldService.getAllTableGroup(qylx);
        rtn.setData(tableGroupVOS);
        return rtn;
    }


    /**
     * 根据表名查询对应的数据
     */
    @PostMapping("/query/table/data")
    public SimpleResult getTableData(HttpServletRequest request) throws IOException {

        SimpleResult rtn = new SimpleResult<>();
        DynamicQueryDTO dto =getParam(request.getInputStream(), DynamicQueryDTO.class);
        List<Map<String, Object>> list = tableFieldService.getDynamicDataList(dto);
        rtn.setData(dealPageInfo(list));
        return rtn;
    }

    /**
     * Excel导出接口
     */
    @PostMapping("/dynamic/export/excel")
    public void exportExcel(String data, HttpServletResponse response) throws IOException {
        String reqStr = data.replace("&quot;", "\"");
        DynamicQueryDTO dto = getParam(reqStr, DynamicQueryDTO.class);
        try {
            excelExportService.exportDynmicDataList(dto, response);
        } catch (Exception e) {
            String msg = TlUtils.getErrorMsg(e);
            exportService.processErrorResponse(response,msg);
        }
    }
}
