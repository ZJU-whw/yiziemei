package com.tl.bjts.swgl.dzba.utils;

import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.ResultCode;
import javautil.Pair;
import javautil.ResultException;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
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
    public static String simple = "yyyyMM";
    public static String YM = "yyyy-MM";
    public static String standard = "yyyy-MM-dd";
    public static String cnFormat = "yyyy年MM月dd日";
    public static String FULL = "yyyy-MM-dd HH:mm:ss";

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

    /**
     *  字符串转日期
     * @param date
     * @param pattern
     * @return
     */
    public static Date strToDate(String date, String pattern) {
        try {
            return new Date(strToDateTime(date, pattern).getTime());
        } catch (Exception var3) {
            throw new ResultException("100", "您好，日期需要符合yyyy-MM-dd格式(年月日之间以短横线隔开)，请检查！您输入的日期为【" + date + "】");
        }
    }
    public static Date strToDateTime(String date, String pattern) {
        try {
            if(date == null) {
                return null;
            } else {
                SimpleDateFormat sdf = new SimpleDateFormat(pattern);
                return sdf.parse(date);
            }
        } catch (Exception var3) {
            var3.printStackTrace();
            return null;
        }
    }

    /**
     *  日期格式化
     * @param date 日期
     * @param patt 日期格式
     * @return 格式化后的日期字符串形式
     */
    public static String format(Date date,String patt){
        if (date == null){
            return null;
        }
        SimpleDateFormat sdf = new SimpleDateFormat(patt);
        return sdf.format(date);
    }

    /**
     * 获取某月的最后一天 如2021-12结果为2021-12-31
     * @param year 年份
     * @param month 月份
     * @return 年月日（yyyy-MM-dd）
     */
    public static String getLastday(String year,String month){
        LocalDate firstDayOfCurrentDate = LocalDate.of(Integer.parseInt(year), Integer.parseInt(month), 1);
        LocalDate lastDayOfCurrentDate = firstDayOfCurrentDate.with(TemporalAdjusters.lastDayOfMonth());
        return lastDayOfCurrentDate.toString();
    }

    /**
     *  获取某月的最后一天 如2021-12结果为2021-12-31
     * @param ym  年月  （yyyy-MM）
     * @return  年月日（yyyy-MM-dd）
     */
    public static String getLastday(String ym){
        if (StringUtils.isBlank(ym)){
            return null;
        }
        String[] ymArr = ym.split("-");
        String year = ymArr[0];
        String month = ymArr[1];
        return getLastday(year,month);
    }

    /**
     *  获取某月的第一天 如2021-12结果为2021-12-01
     * @param ym  年月  （yyyy-MM）
     * @return  年月日（yyyy-MM-dd）
     */
    public static String getFirstday(String ym){
        if (StringUtils.isBlank(ym)){
            return null;
        }
        return ym + "-01" ;
    }


}
