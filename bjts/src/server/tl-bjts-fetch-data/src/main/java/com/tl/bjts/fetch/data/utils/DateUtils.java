
package com.tl.bjts.fetch.data.utils;

import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.text.DateFormat;
import java.util.regex.Pattern;

public class DateUtils {

	/** 完整时间 yyyy-MM-dd HH:mm:ss */
	public static final String SIMPLE    = "yyyy-MM-dd HH:mm:ss";

	/** 完整时间 yyyy-MM-dd */
	public static final String YMD   = "yyyy-MM-dd";

	/** 年月日时分秒(无下划线) yyyyMMddHHmmss */
	public static final String dtLong                  = "yyMMddHHmmSSS"; //yyyyMMddHHmmss

	/** 完整时间 yyyy-MM-dd HH:mm:ss */
	public static final String simple                  = "yyyy-MM-dd HH:mm:ss";

	/** 年月日(无下划线) yyyyMMdd */
	public static final String dtShort                 = "yyyyMMdd";
	public static  final String P="^(?:(((Jan(uary)?|Ma(r(ch)?|y)|Jul(y)?|Aug(ust)?|Oct(ober)?|Dec(ember)?)\\ 31)|((Jan(uary)?|Ma(r(ch)?|y)|Apr(il)?|Ju((ly?)|(ne?))|Aug(ust)?|Oct(ober)?|(Sep|Nov|Dec)(ember)?)\\ (0?[1-9]|([12]\\d)|30))|(Feb(ruary)?\\ (0?[1-9]|1\\d|2[0-8]|(29(?=,\\ ((1[6-9]|[2-9]\\d)(0[48]|[2468][048]|[13579][26])|((16|[2468][048]|[3579][26])00)))))))\\,\\ ((1[6-9]|[2-9]\\d)\\d{2}))";


	/**
	 * 返回系统当前时间(精确到毫秒),作为一个唯一的订单编号
	 * @return
	 *      以yyyyMMddHHmmss为格式的当前系统时间
	 */
	public  static String getTimeUUID(){
		Date date=new Date();
		DateFormat df=new SimpleDateFormat(dtLong);
		return df.format(date) + getThree();
	}

	/**
	 * 获取系统当前日期(精确到毫秒)，格式：yyyy-MM-dd HH:mm:ss
	 * @return
	 */
	public  static String getDateFormatter(){
		Date date=new Date();
		DateFormat df=new SimpleDateFormat(simple);
		return df.format(date);
	}

	/**
	 * 获取系统当期年月日(精确到天)，格式：yyyyMMdd
	 * @return
	 */
	public static String getDate(){
		Date date=new Date();
		DateFormat df=new SimpleDateFormat(dtShort);
		return df.format(date);
	}

	/**
	 * 产生随机的三位数
	 * @return
	 */
	public static String getThree(){
		Random rad=new Random();
		return rad.nextInt(1000)+"";
	}

	public static String format(Date date){
		SimpleDateFormat sdf = new SimpleDateFormat(SIMPLE);
		return sdf.format(date);
	}

	public static String dateToString(Date data, String formatType) {
		return new SimpleDateFormat(formatType).format(data);
	}

	/**
	 * 获取指定月的前一月（年）或后一月（年）
	 * @param addYear
	 * @param addMonth
	 * @param addDate
	 * @return 输入的时期格式为yyyy-MM-dd，输出的日期格式为yyyy-MM-dd
	 * @throws Exception
	 */
	public static Date getTime(Date sourceDate, int addYear, int addMonth,
							   int addDate,String format) throws Exception {
		try {
			Calendar cal = Calendar.getInstance();
			cal.setTime(sourceDate);
			cal.add(Calendar.YEAR, addYear);
			cal.add(Calendar.MONTH, addMonth);
			cal.add(Calendar.DATE, addDate);

			SimpleDateFormat returnSdf = new SimpleDateFormat(
					format);
			String dateTmp = returnSdf.format(cal.getTime());
			Date returnDate = returnSdf.parse(dateTmp);
			return returnDate;
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception(e.getMessage());
		}
	}





	public static int diffSeconds(Date now,Date sbsj){
		return (int) ((now.getTime() - sbsj.getTime())/1000);
	}

	/**
	 * 获取指定月份的天数
	 *
	 * @param date
	 *            日期
	 * @param pattern
	 * @return
	 * @throws ParseException
	 */
	public static String getDaysCount(String date, String pattern)
			throws ParseException {
		SimpleDateFormat sdf = new SimpleDateFormat(pattern);
		Calendar calendar = new GregorianCalendar();
		Date date1 = sdf.parse(date);
		calendar.setTime(date1); // 放入你的日期
		return String.valueOf(calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
	}


	// 将Map 中所有匹配mm dd,yyyy格式类型符串转化成转成Data类型
	// 解决插入时，时间类型转换
	public static Map<String,Object> str2Date4English(Map var1){
		Pattern r = Pattern.compile(P);
		Iterator<Map.Entry> iterator=var1.entrySet().iterator();
		while (iterator.hasNext()){
			Map.Entry entry=iterator.next();
			if(entry.getValue()==null){
				continue;
			}
			String value=entry.getValue().toString();
			if (r.matcher(value).find()){
				var1.put(entry.getKey(),str2Date4English(value));
			}
		}
		return var1;
	}
	public  static Date str2Date4English(String str) {
		SimpleDateFormat sdf = new SimpleDateFormat("MMM d, yyyy ", Locale.ENGLISH);
		if (str == null)
			return null;
		try {
			return sdf.parse(str);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return null;
	}

	public static java.util.Date strToDateTime(String date, String pattern)
	{
		try {
			if (date == null) {
				return null;
			} else {
				SimpleDateFormat sdf = new SimpleDateFormat(pattern);
				return sdf.parse(date);
			}
		}catch (Exception e){
			e.printStackTrace();
		}
		return null;
	}
}
