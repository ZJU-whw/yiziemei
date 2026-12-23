package com.tl.bjts.swgl.cxfw.service.impl;

import com.tl.bjts.swgl.cxfw.dao.TlFxglMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.ResultCode;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.DynamicQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.FieldInfo;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.TableInfo;
import com.tl.common.ext.utils.StringUtils;
import org.springframework.stereotype.Service;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.*;
import java.util.List;
/**
 * @description 案头分析Excel 导出 Service
 * @author: Mamf
 * @date: 2025/11/10 17:43
 */


@Service
public class AtfxExcelExportService {

    private static final Logger logger = LoggerFactory.getLogger(AtfxExcelExportService.class);

    @Autowired
    private TlFxglMapper tlFxglMapper;

    @Autowired
    private DynamicSqlCommonService dynamicSqlCommonService;

    /**
     * 复用公共SQL逻辑，专注Excel导出功能
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void exportDynmicDataList(DynamicQueryDTO dto, HttpServletResponse response) {
        String tableName = dto.getTableName().toUpperCase();
        String djxh = dto.getDjxh();
        if(StringUtils.isEmpty(djxh)){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        try {
            // 1. 调用公共方法：表名校验（获取表信息用于后续文件名）
            List<TableInfo> validTables = dynamicSqlCommonService.validateTableName(tableName);

            // 2. 调用公共方法：字段校验
            List<FieldInfo> fieldInfos = dynamicSqlCommonService.validateQueryFields(tableName, dto.getSelParamList());

            // 3. 调用公共方法：构建动态SQL（TABLE_TYPE=5 的内联视图需带表配置取XML片段SQL）
            TableInfo tableInfo = validTables.stream()
                    .filter(t -> t.getTableName().equals(tableName))
                    .findFirst().orElse(null);
            String finalSql = dynamicSqlCommonService.buildDynamicSql(dto, fieldInfos, tableInfo);


            if(tableInfo != null && DynamicSqlCommonService.TABLE_TYPE_INLINE_VIEW.equals(tableInfo.getTableType())) {
                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
            }
            // 5. 执行查询
            List<Map<String, Object>> dataList = tlFxglMapper.selectDataWithCodeTranslate(finalSql);
            if (CollectionUtils.isEmpty(dataList)) {
                logger.warn("表{}_djxh{}无符合条件数据，导出空Excel", tableName, djxh);
            }

            // 6. Excel专属逻辑：构建表头
            List<String> fieldOrderList=new ArrayList<>();
            List<List<String>> excelHeaders = buildExcelHeaders(fieldInfos,fieldOrderList);

            // 7. Excel专属逻辑：配置响应头+写入Excel
            setExcelResponseHeader(response, tableName, validTables, djxh);
            writeExcelToResponse(response.getOutputStream(), excelHeaders, dataList,fieldOrderList);

        } catch (IllegalArgumentException | BusinessException e) {
            logger.error("Excel导出参数异常", e);
            throw e;
        } catch (Exception e) {
            logger.error("Excel导出系统异常", e);
            throw new BusinessException("Excel导出失败，请联系管理员");
        }
    }

    /**
     * Excel专属：构建表头（含代码表翻译字段）
     */
    private List<List<String>> buildExcelHeaders(List<FieldInfo> fieldInfos, List<String> fieldOrderList) {
        List<List<String>> headers = new ArrayList<>();
        // 原字段中文表头
        for (FieldInfo field : fieldInfos) {
            headers.add(Collections.singletonList(field.getFieldCname()));
            fieldOrderList.add(field.getFieldName());
        }
        return headers;
    }

    /**
     * Excel专属：配置下载响应头
     */
    private void setExcelResponseHeader(HttpServletResponse response, String tableName, List<TableInfo> validTables, String djxh) throws IOException {
        String chineseTableName = tableName;
        Optional<TableInfo> tableOpt = validTables.stream()
                .filter(t -> t.getTableName().equals(tableName))
                .findFirst();
        if (tableOpt.isPresent()) {
            chineseTableName = tableOpt.get().getTableCname();
        }
        String fileName = URLEncoder.encode(chineseTableName + "_" + djxh + "_数据导出", "UTF-8");
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("UTF-8");
        response.setHeader("Content-Disposition", "attachment; filename*=UTF-8''" + fileName + ".xlsx");
    }

    /**
     * Excel专属：写入响应流
     */
    private void writeExcelToResponse(OutputStream outputStream, List<List<String>> headers, List<Map<String, Object>> dataList, List<String> fieldOrderList) {
        try {
            EasyExcel.write(outputStream)
                    .head(headers)
                    .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
                    .sheet("数据导出")
                    .doWrite(convertDataForExcel(dataList,fieldOrderList));
        } finally {
            try {
                outputStream.flush();
                outputStream.close();
            } catch (IOException e) {
                logger.error("关闭Excel输出流异常", e);
            }
        }
    }

    /**
     * Excel专属：数据格式转换
     */
    private List<List<Object>> convertDataForExcel(List<Map<String, Object>> dataList, List<String> fieldOrderList) {
        List<List<Object>> excelData = new ArrayList<>();
        if (dataList == null || dataList.isEmpty()) {
            return excelData;
        }

        for (Map<String, Object> dataMap : dataList) {
            List<Object> rowData = new ArrayList<>();
            // 关键：按表头对应的字段名顺序逐个取值
            for (String fieldName : fieldOrderList) {
                //若Map中无该字段（值为null），则填充空字符串，确保单元格数量与表头一致
                Object value = dataMap.getOrDefault(fieldName, "");
                rowData.add(value == null ? "" : value);
            }
            excelData.add(rowData);
        }
        return excelData;
    }
}
