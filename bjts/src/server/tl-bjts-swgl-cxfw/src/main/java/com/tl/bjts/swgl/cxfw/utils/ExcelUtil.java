package com.tl.bjts.swgl.cxfw.utils;

import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.ResultCode;
import com.tl.common.ext.annotation.ExcelSetting;
import com.tl.common.ext.exception.TlBusinessException;
import com.tl.common.ext.utils.StringUtils;
import com.tl.common.ext.utils.TlBeanUtils;
import com.tl.common.ext.utils.*;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import javax.servlet.http.HttpServletResponse;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.text.DecimalFormat;
import java.util.*;

/**
 * @author sxf
 */
public class ExcelUtil {

    /**
     * copy from com.tl.common.ext.utils.PoiUtils
     * 进行略微修改
     * @param is
     * @param fileName
     * @param clazz
     * @param randomCol
     * @param checkParam
     * @param <T>
     * @return
     * @throws Exception
     */
    public static <T> List<T> readExcel(InputStream is, String fileName, Class<T> clazz, boolean randomCol, boolean checkParam) throws Exception {
        Workbook hssfWorkbook = null;
        if (fileName.endsWith("xlsx")) {
            hssfWorkbook = new XSSFWorkbook(is);
        } else if (fileName.endsWith("xls")) {
            hssfWorkbook = new HSSFWorkbook(is);
        }

        Map<Integer, PoiUtils.Dpyz> indexMap = new HashMap();
        Map<String, PoiUtils.Dpyz> titleMap = new HashMap();
        Field[] fields = com.tl.common.ext.utils.TlBeanUtils.getAllFields(clazz);
        Field[] t;
        int numSheet;
        String sheetName;
        if (randomCol) {
            t = fields;
            int var9 = fields.length;

            for(numSheet = 0; numSheet < var9; ++numSheet) {
                Field field = t[numSheet];
                sheetName = field.getName();
                ExcelSetting excelSetting = (ExcelSetting)field.getAnnotation(ExcelSetting.class);
                if (excelSetting != null) {
                    String colName = excelSetting.colTitleName();
                    titleMap.put(colName, new PoiUtils.Dpyz(sheetName, colName, field.getType(), excelSetting));
                }
            }
        } else {
            indexMap = getColumnsOrder(clazz, (List)null);
        }

        t = null;
        List<T> list = new ArrayList();

        for(numSheet = 0; numSheet < ((Workbook)hssfWorkbook).getNumberOfSheets(); ++numSheet) {
            Sheet hssfSheet;
            int rowNum;
            if (randomCol) {
                hssfSheet = ((Workbook)hssfWorkbook).getSheetAt(numSheet);
                Row titleRow = hssfSheet.getRow(0);
                indexMap = new HashMap();

                for(rowNum = 0; rowNum < titleRow.getLastCellNum(); ++rowNum) {
                    Cell titleCell = titleRow.getCell(rowNum);
                    if (titleCell != null) {
                        String titleValue = titleCell.getStringCellValue();
                        if (!StringUtils.isEmpty(titleValue) && titleValue.startsWith("*")){
                            titleValue = titleValue.replace("*","");
                        }
                        PoiUtils.Dpyz dpyz = (PoiUtils.Dpyz)titleMap.get(titleValue);
                        if (dpyz != null) {
                            ((Map)indexMap).put(rowNum, dpyz);
                        }
                    }
                }
            }

            hssfSheet = ((Workbook)hssfWorkbook).getSheetAt(numSheet);
            sheetName = hssfSheet.getSheetName();
            if (hssfSheet != null) {
                for(rowNum = 1; rowNum <= hssfSheet.getLastRowNum(); ++rowNum) {
                    Row hssfRow = hssfSheet.getRow(rowNum);
                    if (hssfRow != null) {
                        Iterator<Map.Entry<Integer, PoiUtils.Dpyz>> iterator = ((Map)indexMap).entrySet().iterator();
                        Object t1 = clazz.newInstance();

                        while(iterator.hasNext()) {
                            Integer index = 0;

                            try {
                                Map.Entry<Integer, PoiUtils.Dpyz> next = (Map.Entry)iterator.next();
                                index = (Integer)next.getKey();
                                PoiUtils.Dpyz value = (PoiUtils.Dpyz)next.getValue();
                                String fieldName = value.getName();
                                Class aClass = value.getClazz();
                                Cell cell = hssfRow.getCell(index);
                                if (cell != null) {
                                    CellType cellType = cell.getCellType();
                                    String cellStr = "";
                                    if (CellType.NUMERIC == cellType) {
                                        if (isCellDateFormatted(cell)) {
                                            Date dateCellValue = cell.getDateCellValue();
                                            cellStr = TlDateUtils.format(dateCellValue, value.getExcelSetting().datePattern());
                                        } else {
                                            DecimalFormat df = new DecimalFormat();
                                            //设置最大小数位
                                            df.setMaximumFractionDigits(100);
                                            //避免千分位的时候又出现“,”
                                            df.setGroupingUsed(false);
                                            df.setDecimalSeparatorAlwaysShown(false);
                                            cellStr = df.format(cell.getNumericCellValue());
                                        }
                                    }

                                    if (CellType.STRING == cellType) {
                                        cellStr = cell.getStringCellValue();
                                    }

                                    Object cellValue = null;
                                    if (aClass == String.class) {
                                        cellValue = cellStr;
                                    } else if (aClass == Date.class) {
                                        cellValue = TlDateUtils.parseString2Date(cellStr, value.getExcelSetting().datePattern());
                                    } else if (aClass == BigDecimal.class) {
                                        if (cellStr != null && !"".equals(cellStr)) {
                                            cellValue = new BigDecimal(cellStr);
                                        }
                                        //空不赋默认值
                                        /*else {
                                            cellValue = BigDecimal.ZERO;
                                        }*/
                                    } else if (aClass == Integer.class) {
                                        if(!StringUtils.isEmpty(cellStr)){
                                            cellValue = Integer.valueOf(cellStr);
                                        }
                                    } else if (aClass == Long.class) {
                                        cellValue = Long.valueOf(cellStr);
                                    } else if (aClass == Short.class) {
                                        cellValue = Short.valueOf(cellStr);
                                    } else if (aClass == Double.class) {
                                        cellValue = Double.valueOf(cellStr);
                                    } else if (aClass == Float.class) {
                                        cellValue = Float.valueOf(cellStr);
                                    }

                                    com.tl.common.ext.utils.TlBeanUtils.setter(t1, fieldName, cellValue, aClass);
                                }
                            } catch (Exception var27) {
                                throw new TlBusinessException(501, "EXCEL内容有误", String.format("【%s】页,第%s行,第%s列,数据有误，请检查核对", sheetName, rowNum + 1, excelColIndexToStr(index + 1), var27.getMessage()));
                            }
                        }

                        try {
                            if (checkParam) {
                                AnnoUtil.checkParam(t1);
                            }
                        } catch (TlBusinessException var26) {
                            throw new TlBusinessException(501, "EXCEL内容有误", String.format("【%s】页,第%s行,%s,请检查核对", sheetName, rowNum + 1, var26.getSubMsg()));
                        }

                        list.add((T) t1);
                    }
                }
            }
        }

        return list;
    }


    public static Map<Integer, PoiUtils.Dpyz> getColumnsOrder(Class clazz, List<String> excludeNames) {
        Map<Integer, PoiUtils.Dpyz> indexMap = new LinkedHashMap();
        Field[] fields = TlBeanUtils.getAllFields(clazz);
        String firstColumn = "";
        Map<String, PoiUtils.Dpyz> itemLinkedMap = new HashMap();
        Field[] var6 = fields;
        int var7 = fields.length;

        int var8;
        for(var8 = 0; var8 < var7; ++var8) {
            Field field = var6[var8];
            String fieldName = field.getName();
            if (excludeNames == null || !excludeNames.contains(fieldName)) {
                ExcelSetting excelSetting = (ExcelSetting)field.getAnnotation(ExcelSetting.class);
                if (excelSetting != null && !excelSetting.isFatherTitle()) {
                    boolean first = excelSetting.isFirst();
                    String colTitleName = excelSetting.colTitleName();
                    String next = excelSetting.nextColName();
                    if (first) {
                        firstColumn = fieldName;
                    }

                    itemLinkedMap.put(fieldName, new PoiUtils.Dpyz(next, colTitleName, field.getType(), excelSetting));
                }
            }
        }

        String next = firstColumn;
        boolean gogogo = true;
        var8 = 0;

        while(gogogo) {
            PoiUtils.Dpyz dpyz = (PoiUtils.Dpyz)itemLinkedMap.get(next);
            if (dpyz == null) {
                gogogo = false;
            } else {
                indexMap.put(var8++, new PoiUtils.Dpyz(next, dpyz.getTitleName(), dpyz.getClazz(), dpyz.getExcelSetting()));
                next = dpyz.getName();
            }
        }

        return indexMap;
    }


    public static boolean isCellDateFormatted(Cell cell) {
        if (cell == null) {
            return false;
        } else {
            boolean bDate = false;
            double d = cell.getNumericCellValue();
            if (DateUtil.isValidExcelDate(d)) {
                CellStyle style = cell.getCellStyle();
                if (style == null) {
                    return false;
                }

                int i = style.getDataFormat();
                String f = style.getDataFormatString();
                f = f.replaceAll("[\"|']", "").replaceAll("[年|月|日|时|分|秒|毫秒|微秒]", "");
                bDate = DateUtil.isADateFormat(i, f);
            }

            return bDate;
        }
    }

    public static String excelColIndexToStr(int columnIndex) {
        if (columnIndex <= 0) {
            return null;
        } else {
            String columnStr = "";
            --columnIndex;

            do {
                if (columnStr.length() > 0) {
                    --columnIndex;
                }

                columnStr = (char)(columnIndex % 26 + 65) + columnStr;
                columnIndex = (columnIndex - columnIndex % 26) / 26;
            } while(columnIndex > 0);

            return columnStr;
        }
    }

    /**
     * 获取excel的数据
     * @param is  excel输入流
     * @param fileName 文件名
     * @return list格式返回，元素是excel行数据，以map格式存储，map的key=excel表头，value=excel表格内容
     * @throws Exception
     */
    public static List<Map<String,Object>> getExcelAllData(InputStream is, String fileName) throws Exception{
        Workbook sheets = null;
        if (fileName.endsWith("xlsx")) {
            sheets = new XSSFWorkbook(is);
        } else if (fileName.endsWith("xls")) {
            sheets = new HSSFWorkbook(is);
        }
        // 获取第一个表单Sheet
        Sheet sheetAt = (Sheet)sheets.getSheetAt(0);
        //默认第一行为标题行，i = 0
        Row titleRow = sheetAt.getRow(0);
        if (titleRow == null) {
            throw new BusinessException(ResultCode.UPLOAD_FILE_EMPTY);
        }
        List<Map<String,Object>> mapList = new ArrayList<>();
        // 循环获取每一行数据
        for (int i = 1; i < sheetAt.getPhysicalNumberOfRows(); i++) {
            Row row = sheetAt.getRow(i);
            // 读取每一列内容
            LinkedHashMap<String,Object> map = new LinkedHashMap<>();
            for (int index = 0; index < row.getPhysicalNumberOfCells(); index++) {
                Cell titleCell = titleRow.getCell(index);
                Cell cell = row.getCell(index);
                cell.setCellType(CellType.STRING);
                //表头数据
                String titleName = titleCell.getStringCellValue();
                //单元格内容
                String valueName = cell.getStringCellValue();
                //每一行的数据
                map.put(titleName,valueName);
            }
            mapList.add(map);
        }
        return mapList;
    }

    /**
     *  获取excel表头数据
     * @param is  excel输入流
     * @param fileName 文件名
     * @return excel的列名 放入在list中
     * @throws Exception
     */
    public static List<String> getExcelTitle(InputStream is, String fileName) throws Exception{
        Workbook sheets = null;
        if (fileName.endsWith("xlsx")) {
            sheets = new XSSFWorkbook(is);
        } else if (fileName.endsWith("xls")) {
            sheets = new HSSFWorkbook(is);
        }
        // 获取第一个表单Sheet
        Sheet sheetAt = (Sheet)sheets.getSheetAt(0);
        //默认第一行为标题行，i = 0
        Row titleRow = sheetAt.getRow(0);
        if (titleRow == null) {
            throw new BusinessException(ResultCode.UPLOAD_FILE_EMPTY);
        }
        List<String> titleList = new ArrayList<>();
        // 循环获取excel头行数据
        for (int index = 0; index < titleRow.getPhysicalNumberOfCells(); index++) {
            Cell titleCell = titleRow.getCell(index);
            //表头数据
            String titleName = titleCell.getStringCellValue();
            titleList.add(titleName);
        }
        return titleList;
    }


    public static int exportTemplateExcelStream4Poi(HttpServletResponse response, OutputStream os, InputStream fileInputStream , String exportFileName,
                                             List<String> fnameCols, List listContent,  int startCol, int startRow) throws Exception {
        int flag;
        // 声明工作簿

        HSSFWorkbook workbook = new HSSFWorkbook(fileInputStream);
        // 创建一个工作表
        HSSFSheet ws = workbook.getSheetAt(0);
        ws.setForceFormulaRecalculation(true);


        int rowIndex = startRow-1;
        HSSFCell cell4Style;
        for (int i = 0; i < listContent.size(); i++) {
            int colIndex = startCol-1;

            HSSFCell cell;
            for (String fname:fnameCols) {
                HSSFRow wsRow = ws.getRow(rowIndex + i);
                if(wsRow == null){
                    wsRow = ws.createRow(rowIndex + i);
                }
                cell = wsRow.getCell(colIndex);
                if (Objects.isNull(cell)) {
                    cell = wsRow.createCell(colIndex);

                    cell4Style =  ws.getRow(rowIndex+1).getCell(colIndex);//获取第二行数据，然后进行复制格式
                    cell.setCellStyle(getPreferredCellStyle(cell4Style));
                }

                String value="";
                if("xh".equals(fname)){
                    value=(i+1)+"";
                }else if("sfwchc".equals(fname)){
                    value="是";
                }else {
                    Object obj = listContent.get(i);
                    Class<?> clazz = obj.getClass();
                    Field field = clazz.getDeclaredField(fname);
                    field.setAccessible(true);
                    Object cotent = field.get(obj);
                    if(cotent!=null){
                        value=cotent.toString();
                    }
                }

                if(CellType.STRING==cell.getCellType()
                        && cell.getStringCellValue().contains("[-]")){
                    value="";
                }
                if(CellType.BLANK==cell.getCellType()
                        || CellType.NUMERIC==cell.getCellType()){
                    boolean b = TlUtils.isNumeric(value);
                    if(b && !"shxyno".equals(fname)){
                        if(cell.getCellStyle()!=null){
                            HSSFRow row = ws.getRow(rowIndex + i);
                            HSSFCell rowCell = row.createCell(colIndex);
                            rowCell.setCellStyle(cell.getCellStyle());
                            rowCell.setCellValue(Double.parseDouble(value));
                        }

                    }else{

                        if(cell.getCellStyle()!=null){
                            HSSFRow row = ws.getRow(rowIndex + i );
                            HSSFCell rowCell = row.createCell(colIndex);
                            rowCell.setCellStyle(cell.getCellStyle());
                            rowCell.setCellValue(value);
                        }else{
                            HSSFRow row = ws.getRow(rowIndex + i );
                            HSSFCell rowCell = row.createCell(colIndex);
                            rowCell.setCellValue(value);
                        }

                    }
                }else if(CellType.STRING==cell.getCellType()){
                    HSSFRow row = ws.getRow(rowIndex + i );
                    HSSFCell rowCell = row.createCell(colIndex);
                    rowCell.setCellStyle(cell.getCellStyle());
                    rowCell.setCellValue(value);
                }else if(CellType.FORMULA==cell.getCellType()){
                    String formula = cell.getCellFormula();
                    formula=formula.replace(startRow+"",rowIndex + i+1+"");

                    HSSFRow row = ws.getRow(rowIndex + i );
                    HSSFCell rowCell = row.createCell(colIndex);
                    if(cell.getCellStyle()!=null){
                        rowCell.setCellStyle(cell.getCellStyle());
                    }
                    rowCell.setCellFormula(formula);

                }

                colIndex++;

            }

        }

        // 写入Exel工作表
        response.setContentType("APPLICATION/OCTET-STREAM");
        response.setHeader("Content-Disposition", "attachment; filename="
                + URLEncoder.encode(exportFileName, "UTF-8") + ".xls");

        workbook.write(os);

        // 关闭Excel工作薄对象
        os.flush();
        os.close();

        flag = 1;

        return flag;
    }

    private static CellStyle getPreferredCellStyle(org.apache.poi.ss.usermodel.Cell cell) {
        CellStyle cellStyle = cell.getCellStyle();
        if (cellStyle.getIndex() == 0) cellStyle = cell.getRow().getRowStyle();
        if (cellStyle == null) cellStyle = cell.getSheet().getColumnStyle(cell.getColumnIndex());
        if (cellStyle == null) cellStyle = cell.getCellStyle();
        return cellStyle;
    }

}
