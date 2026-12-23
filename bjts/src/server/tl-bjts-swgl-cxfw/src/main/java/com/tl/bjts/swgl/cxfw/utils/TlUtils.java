package com.tl.bjts.swgl.cxfw.utils;


import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.common.ext.exception.TlBusinessException;
import org.apache.commons.lang3.StringUtils;

import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @Author：Mamf
 * @Date: 2017/7/18.
 * @Description:
 */
public class TlUtils {

    public static final String ATFX_DICT_FIELD_FLAG = "DICT";
    public static final String ATFX_DATATIME_FIELD_FLAG = "TIME";
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5',
            '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    //数字对应的汉字
    private static final String[] CHINESE_NUM = {"一", "二", "三", "四", "五", "六", "七", "八", "九"};
    //单位
    private static final String[] CHINESE_UNIT = {"", "十", "百", "千", "万", "十", "百", "千", "亿", "十", "百", "千", "万亿"};

    public static String readNullToEmpty(Object o){
        if(o==null){
            return "";
        }else{
            return (String)o;
        }
    }

    /**
     * 加密文件
     */
    public static String getMd5ByFile(File file) {
        String value = null;
        FileInputStream fin = null;
        try {
            fin = new FileInputStream(file);
            byte[] bytes = new byte[1024];
            int nums = 0;
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");

            while ((nums = fin.read(bytes)) > 0 ){
                messageDigest.update(bytes,0,nums);
            }
            value = getFormattedText(messageDigest.digest());
            value = value.toUpperCase();
            return value;
        } catch (FileNotFoundException e1) {
            e1.printStackTrace();
        }catch (IOException e){

        }catch (NoSuchAlgorithmException e){

        }finally {
            if (fin != null){

                try {
                    fin.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }

    /**
     * Takes the raw bytes from the digest and formats them correct.
     *
     * @param bytes the raw bytes from the digest.
     * @return the formatted bytes.
     */
    private static String getFormattedText(byte[] bytes) {
        int len = bytes.length;
        StringBuilder buf = new StringBuilder(len * 2);
        // 把密文转换成十六进制的字符串形式
        for (int j = 0; j < len; j++) {
            buf.append(HEX_DIGITS[(bytes[j] >> 4) & 0x0f]);
            buf.append(HEX_DIGITS[bytes[j] & 0x0f]);
        }
        return buf.toString();
    }




    // 保存文件
    public static File saveFile(String newsRootPath, String filename,

                                InputStream fis) {
         File file = null;
        try {
            File newsFileRoot  = new File(newsRootPath);
            if (!newsFileRoot.exists()) {
                newsFileRoot.mkdirs();
            }
            file = new File(newsRootPath + filename);
            FileOutputStream fos = new FileOutputStream(file);
            byte[] buf = new byte[1024];
            int len = 0;
            while ((len = fis.read(buf)) > 0) {
                fos.write(buf, 0, len);
            }
            if (fis != null)
                fis.close();
            if (fos != null)
                fos.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return file;
    }




    public static String getPreSwjgdm(String swjgDm){
        if (swjgDm==null||swjgDm.equals("")){
            return "";
        }
        while("00".equals(swjgDm.substring(swjgDm.length()-2,swjgDm.length()))){
            swjgDm=swjgDm.substring(0,swjgDm.length()-2);
        }
        return swjgDm;
    }



    public static Date parseString2Date(String dateStr,String pattern) throws ParseException {
        if(StringUtils.isBlank(dateStr)){
            return null;
        }
        SimpleDateFormat format = new SimpleDateFormat(pattern);
        return format.parse(dateStr);
    }

    public static String formatDate2String(Date date, String pattern){
        SimpleDateFormat format = new SimpleDateFormat(pattern);
        return format.format(date);
    }

    /*
  批次格式：xx
   */
    public static String dealSbpc(String sbpc) {
        sbpc = getSbpc(Integer.parseInt(sbpc));
        return sbpc;
    }

    /** 生成2位sbpc
     * 1.序号小于100，转换为"01"、"02"之类的格式
     * 2.超过100时，转换为"A1"，"A2"之类的格式。数据的前两位从10到35分别转换为A到Z。
     * @param xh 序号
     * @return  2位sbpc
     */
    public static String getSbpc(int xh) {
        DecimalFormat sbpcDecimalFormat = new DecimalFormat("00"); // 申报表序号数值格式化。
        String sbpc;
        if (xh < 100) { // 小于100时，转换为"01"、"02"之类的格式
            sbpc = sbpcDecimalFormat.format(xh);
        } else { // 超过100时，转换为"A1"，"A2"之类的格式。数据的前两位从10到35分别转换为A到Z。
            int pre2 = xh / 10 - 10;
            char c = (char) ('A' + pre2);
            DecimalFormat df = new DecimalFormat("0");
            sbpc = c + df.format(xh % 10);
        }
        return sbpc;
    }

    public static Object getter(Object obj, String att) {
        try {
            Method met = obj.getClass().getMethod("get" + initStr(att)); // 得到setter方法
            return met.invoke(obj);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void setter(Object obj, String att, Object value, Class<?> type) {
        try {
            Method met = obj.getClass().getMethod("set" + initStr(att), type);    // 得到setter方法
            met.invoke(obj, value); // 设置setter的内容
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //获取一个类及其父类的所有字段
    public static Field[] getAllFields(Object object){
        Class clazz = object.getClass();
        List<Field> fieldList = new ArrayList<>();
        while (clazz != null){
            fieldList.addAll(new ArrayList<>(Arrays.asList(clazz.getDeclaredFields())));
            clazz = clazz.getSuperclass();
        }
        Field[] fields = new Field[fieldList.size()];
        fieldList.toArray(fields);
        return fields;
    }

    public static String initStr(String attr) {
        return Character.toUpperCase(attr.charAt(0)) + attr.substring(1);
    }

    // 对指定字段的集合进行排序
    public static <T>void getSortList(List<T> list, String orderSql){
        String var1[]=orderSql.split(",");
        int order=var1[1].equals("asc")?1:-1;
        Collections.sort(list, new Comparator<T>() {
            @Override
            public int compare(T o1, T o2) {
                Object obj1;
                Object obj2;
                Field[] fields = getAllFields(o1);
                for (Field field : fields) {
                    if (field.getName().equals(var1[0])){
                        obj1=getter(o1,field.getName());
                        obj2=getter(o2,field.getName());
                        if (obj1==null&&obj2==null){
                            return 0;
                        }
                        if (obj1==null){
                            return -order;
                        }
                        if (obj2==null){
                            return order;
                        }
                        if (obj1 instanceof Long){
                            if ((long)obj1>(long)obj2){
                                return order;
                            }
                            if ((long)obj1==(long)obj2){
                                return 0;
                            }
                        }else if(obj1 instanceof  Date){
                            if (((Date) obj1).getTime()>((Date) obj2).getTime()){
                                return order;
                            }
                            if (((Date) obj1).getTime()==((Date) obj2).getTime()){
                                return 0;
                            }
                        }
                        return -order;
                    }
                }
                return -order;
            }
        });
    }


    public static String base64Encode(byte[] data){
        Base64.Encoder encoder = Base64.getEncoder();
        //编码
        return encoder.encodeToString(data);

    }

    /**
     * 获取异常或业务异常的错误信息
     * @param e
     * @return
     */
    public static String getErrorMsg(Exception e){
        String msg = "";
        if(e instanceof BusinessException){
            BusinessException businessException = (BusinessException) e;
            msg = businessException.getMsg();
        }else {
            msg = e.getMessage();
        }
        return msg;
    }

    public static String convertToCh(int number) {
        //将输入数字转换为字符串
        String result = String.valueOf(number);
        //将该字符串分割为数组存放
        char[] ch = result.toCharArray();
        //结果 字符串
        String str = "";
        int length = ch.length;
        for (int i = 0; i < length; i++) {
            int c = (int) ch[i] - 48;
            if (c != 0) {
                str += CHINESE_NUM[c - 1] + CHINESE_UNIT[length - i - 1];
            }
        }
        if (str.startsWith("一十")){
            str = str.substring(1);
        }
        return str;
    }

    /**
     * 判断字符串中是否包含中文
     *
     * @param str 待校验字符串
     * @return 是否为中文
     * @warn 不能校验是否为中文标点符号
     */
    public static final Pattern chinese_p = Pattern.compile("[\u4e00-\u9fa5]");
    public static boolean isContainsChinese(String str) {
        if (str == null) { return false; }
        Matcher m = chinese_p.matcher(str);
        return m.find();
    }

    /**
     * LocalDate转Date
     * @param localDate
     * @return
     */
    public static Date localDate2Date(LocalDate localDate){
        if (null == localDate){
            return null;
        }
        return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    /**
     * 获取最后一天
     * @return
     */
    public static Date getFirstDay(int tsgzYear){
        if(tsgzYear == 0){
            return new Date();
        }
        LocalDate localDate = LocalDate.of(tsgzYear,1,1);
        return TlUtils.localDate2Date(localDate);
    }

    /**
     * 获取最后一天
     * @return
     */
    public static Date getLastDay(int tsgzYear){
        if(tsgzYear == 0){
            return new Date();
        }
        LocalDate localDate = LocalDate.of(tsgzYear,12,31);
        return TlUtils.localDate2Date(localDate);
    }

    /**
     * 获取某月的最后一天
     * @return
     */
    public static LocalDate getLastDayOfMonth(LocalDate localDate){
        LocalDate lastDay = LocalDate.of(localDate.getYear(),localDate.getMonthValue(),localDate.lengthOfMonth());
        return lastDay;
    }

    /**
     * 获取某月的最后一天
     * @return
     */
    public static LocalDate getLastDayOfMonth(Date date){
        LocalDate localDate = date2LocalDate(date);
        LocalDate lastDay = getLastDayOfMonth(localDate);
        return lastDay;
    }

    /**
     * Date转LocalDate
     * @param date
     * @return
     */
    public static LocalDate date2LocalDate(Date date){
        Instant instant = date.toInstant();
        ZoneId zoneId = ZoneId.systemDefault();
        LocalDate localDate = instant.atZone(zoneId).toLocalDate();
        return localDate;
    }

    public static boolean isNumeric(String str) {
        // 该正则表达式可以匹配所有的数字 包括负数
        Pattern pattern = Pattern.compile("-?[0-9]+\\.?[0-9]*");
        String bigStr;
        try {
            bigStr = new BigDecimal(str).toString();
        } catch (Exception e) {
            return false;//异常 说明包含非数字。
        }
        Matcher isNum = pattern.matcher(bigStr); // matcher是全匹配
        if (!isNum.matches()) {
            return false;
        }
        return true;
    }

    /**
     * 进项发票货物名称分离税收分类名称
     * @param xmmc
     * @return
     */
    public static String jxfpHwmcSplitSsflmc(String xmmc){
        if (xmmc != null && xmmc.startsWith("*")) {
            // 使用正则表达式匹配格式 *税收分类名称*货物名称
            String pattern = "^\\*[^\\*]+\\*(.*)$";
            java.util.regex.Pattern r = java.util.regex.Pattern.compile(pattern);
            java.util.regex.Matcher m = r.matcher(xmmc);
            if (m.find()) {
                // 提取货物名称部分
                xmmc = m.group(1);
            }
        }
        return xmmc;
    }

    /**
     * 设置BigDecimal的精度和四舍五入
     * @param decimal
     * @return
     */
    public static String setScaleLocal(BigDecimal decimal){
        if (null == decimal){
            return null;
        }
        BigDecimal bigDecimal = decimal.setScale(2, RoundingMode.HALF_UP);
        NumberFormat numberFormat = NumberFormat.getNumberInstance(Locale.CHINA);
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        // 格式化为字符串
        return numberFormat.format(bigDecimal);
    }

    /**
     * yyyyMM转化为yyyy季度(例：202510 -》20254)
     * @param ny
     * @return
     */
    public static String buildNjByNy(String ny) {
        String year = ny.substring(0, 4);
        BigDecimal y = new BigDecimal(ny.substring(4));
        int yInt = y.intValue();
        String j = "";
        if (yInt < 4) {
            j = "1";
        } else if (yInt < 7) {
            j = "2";
        } else if (yInt < 10) {
            j = "3";
        } else {
            j = "4";
        }

        return year + j;
    }

    /**
     * 获取异常或业务异常的错误信息
     * @param e
     * @return
     */
    public static String getErrorMsgV2(Exception e){
        String msg = "";
        if (e instanceof BusinessException) {
            msg = ((BusinessException) e).getMsg();
        } else if (e instanceof TlBusinessException) {
            String m1 = ((TlBusinessException) e).getMsg();
            String m2 = ((TlBusinessException) e).getSubMsg();
            if (org.apache.commons.lang3.StringUtils.isNotBlank(m1)) {
                msg = m1;
            }
            if (org.apache.commons.lang3.StringUtils.isNotBlank(m2)) {
                msg += (org.apache.commons.lang3.StringUtils.isBlank(msg) ? m2 : ("," + m2));
            }
        } else {
            msg = e.getMessage();
        }
        return msg;
    }

    /**
     * 获取第一个非空非null值
     * @param arr
     * @param <T>
     * @return
     */
    @SafeVarargs
    public static <T> T getFirstNotNon(T... arr) {
        for (T t1 : arr) {
            if (null == t1) {
                continue;
            }
            if (t1 instanceof String) {
                if (StringUtils.isBlank(((String) t1))) {
                    continue;
                }
            }
            return t1;
        }
        return null;
    }

    public static void processErrorResponse(HttpServletResponse response, String msg) throws IOException {
        response.setContentType("text/html");
        response.getOutputStream().print(new String(getJsCallback(msg)
                .getBytes("UTF-8"),"iso8859-1"));
        response.getOutputStream().flush();
        response.getOutputStream().close();
    }

    private static final String callback= "<script>top.tools.info(\"%s\");</script>";

    private static String getJsCallback(String message){
        return String.format(callback,message);
    }

}
