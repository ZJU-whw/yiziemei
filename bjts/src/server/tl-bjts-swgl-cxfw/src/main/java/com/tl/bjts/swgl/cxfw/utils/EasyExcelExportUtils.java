package com.tl.bjts.swgl.cxfw.utils;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.*;

/**
 * 复用成功导出逻辑的工具类（基于 List<List<Object>> 格式）
 */
public class EasyExcelExportUtils {

    private static final Logger logger = LoggerFactory.getLogger(EasyExcelExportUtils.class);

    /**
     * 配置Excel下载响应头（复用成功代码）
     */
    public static void setExcelResponseHeader(HttpServletResponse response, String fileName) throws IOException {
        response.reset();
        String encodedFileName = URLEncoder.encode(fileName, "UTF-8").replace("\\+", "%20");
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("UTF-8");
        response.setHeader("Content-Disposition", "attachment; filename*=UTF-8''" + encodedFileName + ".xlsx");
        response.setHeader("Cache-Control", "no-cache");
        response.setHeader("Pragma", "no-cache");
    }

    /**
     * 构建Excel表头（汇总/明细分开）
     */
    public static List<List<String>> buildHeaders(String type) {
        List<List<String>> headers = new ArrayList<>();
        // 汇总数据表头（匹配你之前的字段）
        if ("summary".equals(type)) {
            String[] headerNames = {
                    "税务机关代码", "税务机关名称", "纳税人识别号", "企业海关代码", "纳税人名称",
                    "户数", "记录条数", "成交总价", "其中建议征税户数", "其中建议征税记录条数",
                    "其中建议征税成交总价", "其中建议免税户数", "其中建议免税记录条数", "其中建议免税成交总价"
            };
            for (String name : headerNames) {
                headers.add(Collections.singletonList(name));
            }
        }
        // 明细数据表头
        else if ("detail".equals(type)) {
            String[] headerNames = {
                    "税务机关代码", "税务机关名称", "纳税人识别号", "企业海关代码", "纳税人名称",
                    "出口报关单号/代理证明号", "出口日期", "出口商品代码", "出口商品名称", "监管方式代码",
                    "海关成交方式代码", "海关计量单位代码", "成交海关货币数字代码", "出口数量", "成交总价",
                    "美元离岸价", "征免税建议代码", "不适用出口退（免）税政策传递原因代码", "录入人代码", "录入日期"
            };
            for (String name : headerNames) {
                headers.add(Collections.singletonList(name));
            }
        }
        return headers;
    }

    /**
     * 获取字段顺序列表（匹配表头）
     */
    public static List<String> getFieldOrderList(String type) {
        List<String> fieldOrderList = new ArrayList<>();
        if ("summary".equals(type)) {
            fieldOrderList.addAll(Arrays.asList(
                    "SWJGDM", "SWJGJC", "NSRSBH", "HGQY_DM", "NSRMC",
                    "HS", "ZS", "CJZJ", "JYZSHS", "JYZSZS",
                    "JYZSCJZJ", "JYMSHS", "JYMSZS", "JYMSCJZJ"
            ));
        } else if ("detail".equals(type)) {
            fieldOrderList.addAll(Arrays.asList(
                    "SWJGDM", "SWJGJC", "NSRSBH", "HGQY_DM", "NSRMC",
                    "CKPZHM", "CKRQ", "CKSP_DM", "CKSP_MC", "JGFS_DM",
                    "HGCJFS_DM", "HGJLDW_DM", "CJHGHBSZ_DM", "CKSL", "CJZJ",
                    "MYLAJ", "ZMSJY_DM", "BSYCKTMSZCCDYY_DM", "LRR_DM", "LRRQQ"
            ));
        }
        return fieldOrderList;
    }

    /**
     * 转换Map数据为Excel需要的List<List<Object>>（复用成功代码逻辑）
     */
    public static List<List<Object>> convertDataForExcel(List<Map> dataList, List<String> fieldOrderList) {
        List<List<Object>> excelData = new ArrayList<>();
        if (dataList == null || dataList.isEmpty()) {
            return excelData;
        }
        for (Map dataMap : dataList) {
            List<Object> rowData = new ArrayList<>();
            for (String fieldName : fieldOrderList) {
                Object value = dataMap.getOrDefault(fieldName, "");
                rowData.add(value == null ? "" : value);
            }
            excelData.add(rowData);
        }
        return excelData;
    }

    /**
     * 写入多Sheet Excel
     */
    public static void writeMultiSheetExcel(HttpServletResponse response,
                                            List<Map> summaryData,
                                            List<Map> detailData) throws IOException {
        OutputStream outputStream = response.getOutputStream();
        try {
            // 构建Excel写入器
            EasyExcel.write(outputStream)
                    .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy()) // 列宽自适应
                    .build()
                    // 写入汇总Sheet
                    .write(convertDataForExcel(summaryData, getFieldOrderList("summary")),
                            EasyExcel.writerSheet(0, "分组统计").head(buildHeaders("summary")).build())
                    // 写入明细Sheet
                    .write(convertDataForExcel(detailData, getFieldOrderList("detail")),
                            EasyExcel.writerSheet(1, "明细数据").head(buildHeaders("detail")).build())
                    // 完成写入
                    .finish();

            outputStream.flush();
        } finally {
            if (outputStream != null) {
                outputStream.close();
            }
        }
    }
}