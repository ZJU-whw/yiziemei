package com.tl.bjts.swgl.glfw.utils;

import jxl.*;
import jxl.format.Alignment;
import jxl.format.Border;
import jxl.format.BorderLineStyle;
import jxl.format.VerticalAlignment;
import jxl.read.biff.BiffException;
import jxl.write.*;

import javax.servlet.http.HttpServletResponse;
import java.beans.PropertyDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * @Author：Mamf
 * @Date: 2017/6/30.
 * @Description:
 */
public class JxlExcelUtil {
    /**
     * @param response
     * @param sheetName
     * @param keyMap
     * @param listContent
     * @param methodMap
     * @param columns_widths
     * @return int
     * @Description: 导出excel
     */
    @SuppressWarnings("unchecked")
    public int getExcelStream(HttpServletResponse response, OutputStream os, String sheetName,
                              LinkedHashMap<String, String> keyMap, List<?> listContent, Map<String, String> methodMap, Integer[] columns_widths) throws Exception {
        int flag = 0;
        // 声明工作簿

        WritableWorkbook workbook;
        // 根据传进来的file对象创建可写入的Excel工作薄
        workbook = Workbook.createWorkbook(os);
        // 创建一个工作表
        WritableSheet ws = workbook.createSheet(sheetName, 0);

        SheetSettings ss = ws.getSettings();
        ss.setVerticalFreeze(1);// 冻结表头

        // 设置字体
        WritableFont NormalFont = new WritableFont(WritableFont.ARIAL, 12);
        WritableFont BoldFont = new WritableFont(WritableFont.ARIAL, 12,
                WritableFont.BOLD);

        // 标题居中
        WritableCellFormat titleFormat = new WritableCellFormat(BoldFont);
        titleFormat.setBorder(Border.ALL, BorderLineStyle.THIN); // 线条
        titleFormat.setVerticalAlignment(VerticalAlignment.CENTRE); // 文字垂直对齐
        titleFormat.setAlignment(Alignment.CENTRE); // 文字水平对齐
        titleFormat.setWrap(false); // 文字是否换行

        // 正文居中
        WritableCellFormat contentCenterFormat = new WritableCellFormat(
                NormalFont);
        contentCenterFormat.setBorder(Border.ALL, BorderLineStyle.THIN);
        contentCenterFormat.setVerticalAlignment(VerticalAlignment.CENTRE);
        contentCenterFormat.setAlignment(Alignment.CENTRE);
        contentCenterFormat.setWrap(false);

        // 正文左对齐
        WritableCellFormat contentLeftFormat = new WritableCellFormat(
                NormalFont);
        contentLeftFormat.setBorder(Border.ALL, BorderLineStyle.THIN);
        contentLeftFormat.setVerticalAlignment(VerticalAlignment.CENTRE);
        contentLeftFormat.setAlignment(Alignment.LEFT);
        contentLeftFormat.setWrap(false);

        // 设置标题,标题内容为keyMap中的value值,标题居中粗体显示
        Iterator<?> titleIter = keyMap.entrySet().iterator();
        int titleIndex = 0;
        while (titleIter.hasNext()) {
            Map.Entry<String, String> entry = (Map.Entry<String, String>) titleIter
                    .next();
            //设置列宽
            ws.setColumnView(titleIndex, columns_widths[titleIndex]);

            ws.addCell(new Label(titleIndex++, 0, entry.getValue(),
                    titleFormat));

        }

        // 设置正文内容
        for (int i = 0; i < listContent.size(); i++) {
            Iterator<?> contentIter = keyMap.entrySet().iterator();
            int colIndex = 0;
            while (contentIter.hasNext()) {
                Map.Entry<String, String> entry = (Map.Entry<String, String>) contentIter
                        .next();
                String key = entry.getKey().toString();
                Field field = listContent.get(i).getClass()
                        .getDeclaredField(key);
                field.setAccessible(true);
                Object content = field.get(listContent.get(i));
                String value = "";
                if (null != content) {
                    value = content.toString();
                }
                if (methodMap != null) {
                    String methodName = methodMap.get(key);
                    if (methodName != null) {
                        Method convertMethod = this
                                .getClass()
                                .getDeclaredMethod(methodName, String.class);
                        value = (String) convertMethod.invoke(this, value);
                    }
                }
                ws.addCell(new Label(colIndex++, i + 1, value,
                        contentLeftFormat));
            }

        }

        // 宽度自适应。能够根据内容增加宽度，但对中文的支持不好，如果内容中包含中文，会有部分内容被遮盖
        /*for (int i = 0; i < keyMap.size(); i++) {
            CellView cell = ws.getColumnView(i);
            cell.setAutosize(true); //自动宽度
            cell.setSize(30);//最小宽度
        }*/
        // 写入Exel工作表
        response.setContentType("APPLICATION/OCTET-STREAM");
        response.setHeader("Content-Disposition", "attachment; filename="
                + URLEncoder.encode(sheetName, "UTF-8") + ".xls");
        workbook.write();

        // 关闭Excel工作薄对象
        workbook.close();

        // 关闭流
        os.flush();
        os.close();
        os = null;
        workbook = null;
        flag = 1;


        return flag;
    }


    public int getTemplateExcelStream(HttpServletResponse response, OutputStream os, InputStream  fileInputStream ,String exportFileName,String sheetName,
                                      LinkedHashMap<String, String> keyMap, List<?> listContent, Map<String, String> methodMap) throws Exception {
        int flag = 0;
        // 声明工作簿

        WritableWorkbook workbook;
        // 根据传进来的file对象创建可写入的Excel工作薄
        Workbook wb = Workbook.getWorkbook(fileInputStream);

        WorkbookSettings wbSettings = new WorkbookSettings ();
        wbSettings.setWriteAccess(null);
        workbook = Workbook.createWorkbook(os, wb,wbSettings);
        // 创建一个工作表
        WritableSheet ws = workbook.getSheet(sheetName);

        // 设置字体
        WritableFont NormalFont = new WritableFont(WritableFont.ARIAL, 12);

        WritableCellFormat contentLeftFormat = new WritableCellFormat(
                NormalFont);
        contentLeftFormat.setBorder(Border.ALL, BorderLineStyle.THIN);
        contentLeftFormat.setVerticalAlignment(VerticalAlignment.CENTRE);
        contentLeftFormat.setAlignment(Alignment.LEFT);
        contentLeftFormat.setWrap(false);

        // 设置正文内容
        for (int i = 0; i < listContent.size(); i++) {
            Iterator<?> contentIter = keyMap.entrySet().iterator();
            int colIndex = 0;
            while (contentIter.hasNext()) {
                Map.Entry<String, String> entry = (Map.Entry<String, String>) contentIter
                        .next();
                String key = entry.getKey().toString();
                Field field = listContent.get(i).getClass()
                        .getDeclaredField(key);
                field.setAccessible(true);
                Object content = field.get(listContent.get(i));
                String value = "";
                if (null != content) {
                    value = content.toString();
                }
                if (methodMap != null) {
                    String methodName = methodMap.get(key);
                    if (methodName != null) {
                        Method convertMethod = this
                                .getClass()
                                .getDeclaredMethod(methodName, String.class);
                        value = (String) convertMethod.invoke(this, value);
                    }
                }
                ws.addCell(new Label(colIndex++, i + 2, value,
                        contentLeftFormat));
            }

        }

        // 宽度自适应。能够根据内容增加宽度，但对中文的支持不好，如果内容中包含中文，会有部分内容被遮盖
        /*for (int i = 0; i < keyMap.size(); i++) {
            CellView cell = ws.getColumnView(i);
            cell.setAutosize(true); //自动宽度
            cell.setSize(30);//最小宽度
        }*/
        // 写入Exel工作表
        response.setContentType("APPLICATION/OCTET-STREAM");
        response.setHeader("Content-Disposition", "attachment; filename="
                + URLEncoder.encode(exportFileName, "UTF-8") + ".xls");
        workbook.write();

        // 关闭Excel工作薄对象
        workbook.close();
        wb.close();

        // 关闭流
        os.flush();
        os.close();
        os = null;
        workbook = null;
        flag = 1;


        return flag;
    }


    /**
     * @param response
     * @param sheetName
     * @param keyMap
     * @param mapContent key为sheetName,value为数据内容
     * @param methodMap
     * @param widths 有几个sheet页就传几个数组进来
     * @return int
     * @Description: 导出excel
     */
    public WritableWorkbook getMultiExcelStream(HttpServletResponse response, OutputStream os, String[] sheetName,
                                           LinkedHashMap<String, String> keyMap, Map<String,List<?>> mapContent, Map<String, String> methodMap, Integer[] ...widths) throws Exception {
        // 声明工作簿

        WritableWorkbook workbook;
        // 根据传进来的file对象创建可写入的Excel工作薄
        workbook = Workbook.createWorkbook(os);
        // 创建一个工作表
        int sheetNum = sheetName.length;
        for(int st=0;st<sheetNum;st++){
            WritableSheet ws = workbook.createSheet(sheetName[st], st);
            List<?> listContent=mapContent.get(sheetName[st]);
            Integer[] columns_widths=widths[st];


            SheetSettings ss = ws.getSettings();
            ss.setVerticalFreeze(1);// 冻结表头

            // 设置字体
            WritableFont NormalFont = new WritableFont(WritableFont.ARIAL, 12);
            WritableFont ContentFont = new WritableFont(WritableFont.ARIAL, 10);
            WritableFont BoldFont = new WritableFont(WritableFont.ARIAL, 12,
                    WritableFont.BOLD);

            // 标题居中
            WritableCellFormat titleFormat = new WritableCellFormat(BoldFont,NumberFormats.TEXT);
            titleFormat.setBorder(Border.ALL, BorderLineStyle.THIN); // 线条
            titleFormat.setVerticalAlignment(VerticalAlignment.CENTRE); // 文字垂直对齐
            titleFormat.setAlignment(Alignment.CENTRE); // 文字水平对齐
            titleFormat.setWrap(false); // 文字是否换行

            // 正文居中
            WritableCellFormat contentCenterFormat = new WritableCellFormat(
                    NormalFont);
            contentCenterFormat.setBorder(Border.ALL, BorderLineStyle.THIN);
            contentCenterFormat.setVerticalAlignment(VerticalAlignment.CENTRE);
            contentCenterFormat.setAlignment(Alignment.CENTRE);
            contentCenterFormat.setWrap(false);

            // 正文左对齐
            WritableCellFormat contentLeftFormat = new WritableCellFormat(
                    ContentFont,NumberFormats.TEXT);
            contentLeftFormat.setBorder(Border.ALL, BorderLineStyle.THIN);
            contentLeftFormat.setVerticalAlignment(VerticalAlignment.CENTRE);
            contentLeftFormat.setAlignment(Alignment.LEFT);
            contentLeftFormat.setWrap(false);

            // 设置标题,标题内容为keyMap中的value值,标题居中粗体显示
            Iterator<?> titleIter = keyMap.entrySet().iterator();
            int titleIndex = 0;
            while (titleIter.hasNext()) {
                Map.Entry<String, String> entry = (Map.Entry<String, String>) titleIter
                        .next();
                //设置列宽
                ws.setColumnView(titleIndex, columns_widths[titleIndex]);

                ws.addCell(new Label(titleIndex++, 0, entry.getValue(),
                        titleFormat));

            }

            // 设置正文内容
            for (int i = 0; i < listContent.size(); i++) {
                Iterator<?> contentIter = keyMap.entrySet().iterator();
                int colIndex = 0;
                while (contentIter.hasNext()) {
                    Map.Entry<String, String> entry = (Map.Entry<String, String>) contentIter
                            .next();
                    String key = entry.getKey().toString();
                    Field field = getField(listContent.get(i),key);

                    field.setAccessible(true);
//                Object content = field.get(listContent.get(i));
//                String value = "";
//                if (null != content) {
//                    value = content.toString();
//                }
                    Object obj=listContent.get(i);
                    Class clazz = obj.getClass();
                    PropertyDescriptor pd = new PropertyDescriptor(field.getName(),
                            clazz);
                    Method getMethod = pd.getReadMethod();//获得get方法
                    Object content = getMethod.invoke(obj);//执行get方法返回一个Object
                    if (methodMap != null) {
                        String methodName = methodMap.get(key);
                        if (methodName != null) {
                            Method convertMethod = this
                                    .getClass()
                                    .getDeclaredMethod(methodName, Object.class);
                            content = convertMethod.invoke(this, content);
                        }
                    }
                    ws.addCell(new Label(colIndex++, i + 1, content==null?"":content.toString(),
                            contentLeftFormat));
                }

            }

            // 宽度自适应。能够根据内容增加宽度，但对中文的支持不好，如果内容中包含中文，会有部分内容被遮盖
            /*for (int i = 0; i < keyMap.size(); i++) {
                CellView cell = ws.getColumnView(i);
                cell.setAutosize(true); //自动宽度
                cell.setSize(30);//最小宽度
            }*/
        }

        return workbook;
    }

    public void closeAndFlusH(HttpServletResponse response, OutputStream out,String fileName,WritableWorkbook workbook) throws Exception{

        response.setContentType("APPLICATION/OCTET-STREAM");
        response.setHeader("Content-Disposition", "attachment; filename="
                + URLEncoder.encode(fileName, "UTF-8") + ".xls");
        // 写入Exel工作表
        workbook.write();
        // 关闭Excel工作薄对象
        workbook.close();
        // 关闭流
        out.flush();
        out.close();
    }


    /**
     * 支持当前对象及直接父类属性查询
     * @param propName
     * @return
     */
    private Field getField(Object obj,String propName) throws NoSuchFieldException {
        Field field;
        try {
            field = obj.getClass().getDeclaredField(propName);
        } catch (NoSuchFieldException e) {
            field = obj.getClass().getSuperclass().getDeclaredField(propName);
        }
        return field;
    }

    public static List getDataFromExcel(InputStream in) throws IOException, BiffException {
        List list = new ArrayList();
        //获取Excel文件对象
        Workbook rwb = Workbook.getWorkbook(in);
        //获取文件的指定工作表 默认的第一个
        Sheet sheet = rwb.getSheet(0);
        //行数(表头的目录不需要，从1开始)
        for (int i = 0; i < sheet.getRows(); i++) {
            //创建一个数组 用来存储每一列的值
            String[] str = new String[sheet.getColumns()];
            Cell cell = null;
            //列数
            for (int j = 0; j < sheet.getColumns(); j++) {
                //获取第i行，第j列的值
                cell = sheet.getCell(j, i);
                if (cell.getType() == CellType.DATE) {
                    DateCell dc = (DateCell) cell;
                    Date date = dc.getDate();
                    str[j] = TlUtils.formatDate2String(date, "yyyy-MM-dd");
                } else {
                    str[j] = cell.getContents();
                }
            }
            //把刚获取的列存入list
            list.add(str);
        }
        return list;

    }


    private String sbztDmConverter(String value) {
        if ("2A".equals(value)) {
            return "自动接单";
        } else {
            return "待人工接单";
        }
    }


    private String zzsSbztConverter(String value) {
        if ("1".equals(value)) {
            return "已导入审核系统";
        } else if ("0".equals(value)) {
            return "已导入金三";
        } else {
            return "";
        }
    }

    private String lxConverter(String value) {

        if ("1".equals(value)) {
            return "报关单";
        } else if ("2".equals(value)) {
            return "进项发票";
        } else {
            return "";
        }
    }

    private String sbpcConverter(String value) {
        return TlUtils.dealSbpc(value);
    }

    private String dateConverter(Object o){
        if(o==null){
            return "";
        }

        Date date=(Date)o;
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
        String format = sdf.format(date);

        if(format.startsWith("1900")){
            return "";
        }else {
            return format;
        }
    }

    private String booleanConverter(Object o){
        if(o==null){
            return "";
        }

        if("1".equals(o.toString())){
            return "是";
        }else if("0".equals(o.toString())){
            return "否";
        }

        return "";
    }

}
