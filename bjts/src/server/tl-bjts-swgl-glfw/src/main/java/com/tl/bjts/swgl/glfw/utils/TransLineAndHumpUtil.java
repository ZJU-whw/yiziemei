package com.tl.bjts.swgl.glfw.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 下划线形式的字符串与驼峰形式的字符串互转
 */
public class TransLineAndHumpUtil {

    /*public static void main(String[] args) {
        String str = "helloWordTestHe";
        System.out.println(xX2x_x(str));
        String str1 = "hello_Word_tESt_he";
        System.out.println(x_x2xX(str1));
    }*/

    /**
     * 将驼峰转为下划线
     * @param str
     * @return
     */
    public static String hump2Line(String str) {
        Pattern compile = Pattern.compile("[A-Z]");
        Matcher matcher = compile.matcher(str);
        StringBuffer sb = new StringBuffer();
        while(matcher.find()) {
            matcher.appendReplacement(sb,  "_" + matcher.group(0).toLowerCase());
        }
        matcher.appendTail(sb);
        return sb.toString();
    }

    /**
     * 将下划线转为驼峰
     * @param str
     * @return
     */
    public static String line2Hump(String str) {
        str = str.toLowerCase();
        Pattern compile = Pattern.compile("_[a-z]");
        Matcher matcher = compile.matcher(str);
        StringBuffer sb = new StringBuffer();
        while(matcher.find()) {
            matcher.appendReplacement(sb,  matcher.group(0).toUpperCase().replace("_",""));
        }
        matcher.appendTail(sb);
        return sb.toString();
    }
}
