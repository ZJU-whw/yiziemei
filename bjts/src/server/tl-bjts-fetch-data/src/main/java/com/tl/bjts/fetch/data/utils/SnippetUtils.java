package com.tl.bjts.fetch.data.utils;

import com.tl.common.ext.utils.TlDateUtils;
import com.tl.common.utils.DateTimeUtils;
import oracle.sql.TIMESTAMP;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;

import java.io.UnsupportedEncodingException;
import java.util.*;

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
	 * Map中key值大写转小写(转换date至String)
	 * @param orgMap
	 * @return
	 */
	public static Map<String, Object> transformUpperCaseV2(Map<String, Object> orgMap) {
		Map<String, Object> resultMap = new HashMap<>();
		if (orgMap == null || orgMap.isEmpty()) {
			return null;
		}
		Set<String> keySet = orgMap.keySet();
		for (String key : keySet) {
			String newKey = key.toLowerCase();

			Object o = orgMap.get(key);
			if (o instanceof Date){
				resultMap.put(newKey, TlDateUtils.format((Date)o,"yyyy-MM-dd"));
			}else if(o instanceof TIMESTAMP){

			}else {
				resultMap.put(newKey, o);
			}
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
			return resultList;
		}
		for(Map map : list){
			resultList.add(transformUpperCase(map));
		}

		return  resultList;
	}

	/**
	 * 使用UTF-8编码表进行截取字符串，一个汉字对应三个负数，一个英文字符对应一个正数
	 * 截取字符串长度
	 * @param str
	 * @param subLen
	 * @return
	 */
	public static String cutStringByU8(String str, int subLen) {
		if(StringUtils.isBlank(str)){
			return null;
		}
		String subStr = "";
		try {
			int byteEndIndex = Math.min(str.length(), subLen);
			int byteLen = 0;
			do {
				// 将要截取的子串长度减1，此处切记用 byteEndIndex--，而不是 --byteEndIndex
				subStr = str.substring(0, byteEndIndex--);
				// 更新subStr转为UTF-8的byte[]的长度
				byteLen = subStr.getBytes("UTF-8").length;
				// 只要byteLen大于最初想要截取的子串的值，则继续循环
			} while (byteLen > subLen);
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		return subStr;
	}

	//transno规则 时间（14位长度） + 6位随机数
	public static String getTransNo() {
		String dateTime = DateTimeUtils.format(new Date(),"yyyyMMddHHmmss");
		return dateTime + RandomStringUtils.randomNumeric(6);
	}

}