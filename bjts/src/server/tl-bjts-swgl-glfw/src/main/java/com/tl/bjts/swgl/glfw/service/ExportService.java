package com.tl.bjts.swgl.glfw.service;


import com.tl.common.ext.annotation.ExcelSetting;
import com.tl.common.ext.annotation.NotNull;
import com.tl.common.ext.utils.PoiUtils;
import com.tl.common.ext.utils.TlBeanUtils;
import com.tl.common.ext.utils.TlDateUtils;
import jxl.*;
import jxl.read.biff.BiffException;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class ExportService {

    public <T> T exportExcel(String filename,HttpServletResponse response, List<T> retList,Class<T> clazz) throws Exception {

        ServletOutputStream outputStream = getOutput(response, filename);

        PoiUtils.createExcelSingleSheet(outputStream, "sheet", retList, clazz, getExcelHead(clazz),false);
        // 关闭流
        outputStream.flush();
        outputStream.close();
        return retList.get(0);
    }


    public <T> T exportExcel(String filename,HttpServletResponse response, List<T> retList,Class<T> clazz,List<String> exual) throws Exception {

        ServletOutputStream outputStream = getOutput(response, filename);
        PoiUtils.createExcelSingleSheet(outputStream, "sheet", retList, clazz, exual,false);
        // 关闭流
        outputStream.flush();
        outputStream.close();
        return retList.get(0);
    }

    public <T> T exportOrderExcel(String filename,HttpServletResponse response, List<T> retList,Class<T> clazz,List<String> exual) throws Exception {

        ServletOutputStream outputStream = getOutput(response, filename);
        PoiUtils.createExcelSingleSheet(outputStream, "sheet", retList, clazz, exual,true);
        // 关闭流
        outputStream.flush();
        outputStream.close();
        return retList.get(0);
    }

    private ServletOutputStream getOutput(HttpServletResponse response,String filename) throws Exception{
        ServletOutputStream outputStream = response.getOutputStream();
        String fileName = filename+ TlDateUtils.format(new Date(), "yyyyMMdd");
        response.setContentType("APPLICATION/OCTET-STREAM");
        response.setHeader("Content-Disposition", "attachment; filename="
                + URLEncoder.encode(fileName, "UTF-8") + ".xls");
        return outputStream;
    }

    private List<String> getExcelHead(Class c){
        List<String>  excelString =new ArrayList<>();
        Field[] fields = TlBeanUtils.getAllFields(c);
        Field[] var2 = fields;
        int var3 = fields.length;
        ExcelSetting excelSetting;
        for(int var4 = 0; var4 < var3; ++var4) {
            Field field = var2[var4];
             excelSetting = (ExcelSetting)field.getAnnotation(ExcelSetting.class);
             if (excelSetting==null){
                 excelString.add(field.getName());
             }
        }
        return excelString;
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
                    str[j] = TlDateUtils.format(dc.getDate(), "yyyy-MM-dd");
                } else {
                    str[j] = excludeIllegalCode(cell.getContents());
                }

            }
            //判断excel是否结束
            if(isFinished(str)){
                break;
            }
            //把刚获取的列存入list
            list.add(str);
        }
        return list;
    }

    /**
     * excel是否结束
     * @param excelDataArr
     * @return 是否 结束标志 true/false
     */
    private static boolean isFinished(String[] excelDataArr){
        boolean isFinished = false;//默认没有结束
        for(int i = 0; i < excelDataArr.length; i++){
            //如果有一列数据不为空跳出循环，表示excel数据没有结束
            if(StringUtils.isNotBlank(excelDataArr[i])){
                break;
            }
            //如果最后一列为空，代表次行所有列都没有数据，excel数据已经结束
            if((i == excelDataArr.length-1) && StringUtils.isBlank(excelDataArr[i]) ){
                isFinished =  true;
            }
        }

        return isFinished;
    }

    private static final String IllegalCodeRegex = "[\\u007f-\\u009f]|\\u00ad|[\\u0483-\\u0489]|[\\u0559-\\u055a]|\\u058a|[\\u0591-\\u05bd]|\\u05bf|[\\u05c1-\\u05c2]|[\\u05c4-\\u05c7]|[\\u0606-\\u060a]|[\\u063b-\\u063f]|\\u0674|[\\u06e5-\\u06e6]|\\u070f|[\\u076e-\\u077f]|\\u0a51|\\u0a75|\\u0b44|[\\u0b62-\\u0b63]|[\\u0c62-\\u0c63]|[\\u0ce2-\\u0ce3]|[\\u0d62-\\u0d63]|\\u135f|[\\u200b-\\u200f]|[\\u2028-\\u202e]|\\u2044|\\u2071|[\\uf701-\\uf70e]|[\\uf710-\\uf71a]|\\ufb1e|[\\ufc5e-\\ufc62]|\\ufeff|\\ufffc";


    //排除非法字符
    public static String excludeIllegalCode(String src){
        if( null == src || "".equals(src)){
            return "";
        }
        java.util.regex.Pattern pattern = Pattern.compile(IllegalCodeRegex);
        Matcher matcher = pattern.matcher(src);
        return matcher.replaceAll("");
    }
}
