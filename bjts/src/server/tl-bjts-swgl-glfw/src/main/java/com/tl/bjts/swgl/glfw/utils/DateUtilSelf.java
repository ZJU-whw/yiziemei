package com.tl.bjts.swgl.glfw.utils;

import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.ResultCode;
import javautil.Pair;
import org.apache.commons.lang3.StringUtils;
import org.checkerframework.checker.units.qual.C;
import org.springframework.util.CollectionUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 说明：自定义时间共有类
 * 作者：李坤
 * 时间：3/5/20
 */
public class DateUtilSelf {
    public static  String monthFormat = "%02d"; //月份显示格式 如果月份为1，则展示为01
    public  static List<String>  pattens = new ArrayList<>();

    /**
     * 转化string类型到date
     * @param dateStr
     * @param patterns
     * @return
     */
    public static Date transferString2Date(String dateStr, List<String> patterns) {
        if(!patterns.isEmpty()){
            String pattern = patterns.get(0);
            SimpleDateFormat format = new SimpleDateFormat(pattern);
            format.setLenient(false);
            try {
                return format.parse(dateStr);
            } catch (ParseException e) {
                patterns.remove(0);
                return transferString2Date(dateStr,patterns);
            }
        }
        throw new BusinessException(ResultCode.IMPORT_EXCEL_DATE);
    }

    /**
     * 获取兼容的时间格式
     * @return
     */
    public static List<String> getPattern(){
        if(CollectionUtils.isEmpty(pattens)){
            pattens.add("yyyy-MM-dd");
            pattens.add("yyyy/MM/dd");
            pattens.add("yyyy.MM.dd");
            pattens.add("yyyyMMdd");
        }
        return pattens;
    }

    /**
     * 根据传递的年月下一个月所在的年月
     * @param year  年
     * @param month  月
     * @return  下一个月所在的年月
     */
    public static Pair getNextYm(String year, String month){
        if(StringUtils.isBlank(year) || StringUtils.isBlank(month)){
            return null;
        }

        String nextYear = year;
        String nextMonth =  String.format(monthFormat, Integer.parseInt(month) + 1);
        if(Integer.parseInt(month) == 12){
            nextYear = String.valueOf(Integer.parseInt(year) + 1);
            nextMonth = "01";
        }
        return new Pair(nextYear,nextMonth);
    }

    /**
     * 根据传递的年月获取上一个月所在的年月
     * @param year  年
     * @param month  月
     * @return  上一个月所在的年月
     */
    public static Pair getLastYm(String year, String month){
        if(StringUtils.isBlank(year) || StringUtils.isBlank(month)){
            return null;
        }

        String LastYear = year;
        String LastMonth =  String.format(monthFormat, Integer.parseInt(month) - 1);
        if(Integer.parseInt(month) == 1){
            LastYear = String.valueOf(Integer.parseInt(year) - 1);
            LastMonth = "12";
        }
        return new Pair(LastYear,LastMonth);
    }
}
