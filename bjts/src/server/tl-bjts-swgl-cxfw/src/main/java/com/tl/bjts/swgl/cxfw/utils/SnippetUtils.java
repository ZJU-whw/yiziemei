package com.tl.bjts.swgl.cxfw.utils;

import org.apache.commons.collections.CollectionUtils;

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

}