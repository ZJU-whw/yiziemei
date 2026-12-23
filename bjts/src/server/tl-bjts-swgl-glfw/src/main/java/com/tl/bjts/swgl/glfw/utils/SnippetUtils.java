package com.tl.bjts.swgl.glfw.utils;

import com.tl.bjts.swgl.glfw.exception.BusinessException;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * map中key大写转小写
 */
public class SnippetUtils {
	/**
	 * Map中key值大写转小写
	 * @param orgMap
	 * @return
	 */
    public static Map<String, Object> transformUpperCase(Map<String, Object> orgMap) {
		Map<String, Object> resultMap = new HashMap<>();
		if (orgMap == null || orgMap.isEmpty()) {
			return null;
		}
		Set<String> keySet = orgMap.keySet();
		for (String key : keySet) {
			String newKey = key.toLowerCase();
			resultMap.put(newKey, orgMap.get(key));
		}

		return resultMap;
	}

	/**
	 * List<Map> 元素map中key值大写转小写
	 * @param list
	 * @return
	 */
	public static  List<Map<String, Object>>  transformUpperCase4List(List<Map<String, Object>> list) {
		List<Map<String, Object>> resultList = new ArrayList<>();
		if (CollectionUtils.isEmpty(list)) {
			return null;
		}
		for(Map map : list){
			resultList.add(transformUpperCase(map));
		}

		return  resultList;
	}

	/**
	 * 转换中文状态下的标点字符到英文状态
	 * @param reqStr
	 * @return
	 */
	public static String transferChinese2English(String reqStr){
		String[] regs = { "！", "，", "。", "；", "!", ",", ".", ";" };
		for ( int i = 0; i < regs.length / 2; i++ )
		{
			reqStr = reqStr.replaceAll (regs[i], regs[i + regs.length / 2]);
		}
		return reqStr;
	}

	/**
	 * 获取中文或英文字节长度
	 * @param text
	 * @return
	 */
	public static int getLength(String text)  {
		if (StringUtils.isBlank(text)) {
			return 0;
		}
		try {
			text = new String(text.getBytes(), "GBK");
		} catch (UnsupportedEncodingException e) {
			throw new BusinessException("获取长度出错");
		}
		int currentLength = 0;
		for (char c : text.toCharArray()) {
			currentLength += String.valueOf(c).getBytes().length;
		}
		return currentLength;
	}

	/**
	 * 截取指定长度的字符串
	 * @param source
	 * @param length
	 * @return
	 */
	public static String getStrByLength(String source,int length){
		if(StringUtils.isBlank(source)){
			return null;
		}
		return getLength(source) > length ? source.substring(0,length) : source;
	}

	/**
	 * 校验长度
	 * @param checkStr 校验的字符串
	 * @param showName 显示的提示信息
	 * @param maxLength 最大的长度
	 */
	public static void checkLength(String checkStr,String showName,int maxLength){
		if(StringUtils.isBlank(checkStr)){
			return ;
		}
		if(getLength(checkStr) > maxLength){
			throw new BusinessException( showName + "长度不能超过" + maxLength + "位。");
		}
	}

	/**
	 * 判断数组中是包含某个元素
	 * @param arr 数组
	 * @param targetValue  元素
	 * @return
	 */
	public static boolean judgeArrContainElement(String[] arr,String targetValue){
		for(String s:arr){
			if(s.equals(targetValue))
				return true;
		}
		return false;
	}

	/**
	 * 将毫秒转为分和秒
	 * @param time
	 * @return
	 */
	public static String formattime(long time){
		String min= (time/(1000*60))+"";
		String second= (time%(1000*60)/1000)+"";
		if(min.length()<2){
			min=0+min;
		}
		if(second.length()<2){
			second=0+second;
		}
		return min+"分"+second + "秒";
	}

	/**
	 * 提取中文
	 * @param str 要处理的带中文的字符串
	 * @return 中文
	 */
	public static String pickupChineseChar(String str){
		if(StringUtils.isBlank(str)){
			return "";
		}
		String regex = "[^\u4e00-\u9fa5]";
		return str.replaceAll(regex, "");
	}

	/**
	 * 使用正则表达式提取中括号中的内容
	 * @param msg
	 * @return
	 */
	public static String extractMessageByRegular(String msg){
		if(StringUtils.isBlank(msg)){
			return "";
		}

		List<String> list=new ArrayList<String>();
		Pattern p = Pattern.compile("(\\[[^\\]]*\\])");
		Matcher m = p.matcher(msg);
		while(m.find()){
			list.add(m.group().substring(1, m.group().length()-1));
		}
		if(CollectionUtils.isEmpty(list)){
			return "";
		}
		return list.get(0);
	}

	/**元转万元且四舍五入取整*/
	public static String getNumberWan(BigDecimal value) {
		// 转换为万元（除以10000）
		BigDecimal decimal = value.divide(new BigDecimal("10000"));
		// 保留两位小数
		DecimalFormat formater = new DecimalFormat("0");
		// 四舍五入
		formater.setRoundingMode(RoundingMode.HALF_UP);

		// 格式化完成之后得出结果
		String rs = formater.format(decimal);
		return rs;
	}

}