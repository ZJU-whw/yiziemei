package com.tl.bjts.swgl.dzba.utils;


import com.github.pagehelper.Page;
import com.tl.common.ext.model.PageInfo;
import org.apache.commons.lang3.StringUtils;

import java.io.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * @Author：Mamf
 * @Date: 2017/7/18.
 * @Description:
 */
public class TlUtils {

    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5',
            '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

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
        while("00".equals(swjgDm.substring(swjgDm.length()-2))){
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
        String[] var1 =orderSql.split(",");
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

    public static String base64Encode(String data) {
        // 1. 处理 null 输入
        if (data == null) {
            return null;
        }
        // 2. 将字符串转为UTF-8字节数组
        byte[] dataBytes = data.getBytes(StandardCharsets.UTF_8);
        // 3. 调用已有的 byte[] 方法完成编码
        return base64Encode(dataBytes);
    }


    /**
     * 将List集合 分割成等长的集合
     * 用于报关单循环打印多页的情况
     * @param resList
     * @param count
     * @param <T>
     * @return
     */
    public static <T> List<List<T>> split(List<T> resList, int count) {
        if (resList == null || count < 1)
            return null;
        List<List<T>> ret = new ArrayList<List<T>>();
        int size = resList.size();
        if (size <= count) {
            // 数据量不足count指定的大小
            ret.add(resList);
        } else {
            int pre = size / count;
            int last = size % count;
            // 前面pre个集合，每个大小都是count个元素
            for (int i = 0; i < pre; i++) {
                List<T> itemList = new ArrayList<T>();
                for (int j = 0; j < count; j++) {
                    itemList.add(resList.get(i * count + j));
                }
                ret.add(itemList);
            }
            // last的进行处理
            if (last > 0) {
                List<T> itemList = new ArrayList<T>();
                for (int i = 0; i < last; i++) {
                    itemList.add(resList.get(pre * count + i));
                }
                ret.add(itemList);
            }
        }
        return ret;
    }

    public static PageInfo dealPageInfo(List list) {
        PageInfo<List> pageInfo = new PageInfo();
        if(list != null && !list.isEmpty()) {
            Page page = (Page)list;
            com.github.pagehelper.PageInfo pi = page.toPageInfo();
            pageInfo.setPage(Integer.valueOf(pi.getPageNum())); // 当前页号
            pageInfo.setRecords((int)pi.getTotal()); // 总记录数
            pageInfo.setCount(Long.valueOf(pi.getTotal()));
            pageInfo.setTotal(Integer.valueOf(pi.getPages())); // 总页数
            pageInfo.setRows(pi.getList());

        } else {
            pageInfo.setPage(Integer.valueOf(1));
            pageInfo.setRecords(Integer.valueOf(0));
            pageInfo.setTotal(Integer.valueOf(0));
            pageInfo.setCount(Long.valueOf(0L));
            pageInfo.setRows(new ArrayList());
        }

        return pageInfo;
    }

    /**
     *  字节流转换为Kb
     * @param filesize
     * @return
     */
    public static String convertBytesToKB(Long filesize) {
        if (filesize == null) {
            return null;
        }
        double kb = (double)filesize / 1024;
        return String.format("%.2f KB", kb);
    }

    /**------------------------- inner-file copy start -------------------------*/

    /*
     * @Description: base64解码
     * @param  [content]
     * @return  byte[]
     */
    public static byte[] base64Decode(String content){
        Base64.Decoder decoder = Base64.getDecoder();
        //解码
        return decoder.decode(content);
    }

    /**
     * InputStream 转 byte数组
     * @param input
     * @return
     * @throws IOException
     */
    public static byte[] toByteArray(InputStream input){
        byte[] bytes = null;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            byte[] buffer = new byte[4096];
            int n = 0;
            while (-1 != (n = input.read(buffer))) {
                output.write(buffer, 0, n);
            }
            bytes = output.toByteArray();
        }catch (Exception e){
            e.printStackTrace();
        }
        return bytes;
    }

    /**------------------------- inner-file copy end -------------------------*/


    public static String base64Decode2String(String content){
        Base64.Decoder decoder = Base64.getDecoder();
        //解码
        byte[] decode = decoder.decode(content);
        return new String(decode, StandardCharsets.UTF_8);
    }

    public static boolean judgeArrContainElement(String[] arr, String targetValue) {
        String[] var2 = arr;
        int var3 = arr.length;

        for(int var4 = 0; var4 < var3; ++var4) {
            String s = var2[var4];
            if (s.equals(targetValue)) {
                return true;
            }
        }

        return false;
    }

}
