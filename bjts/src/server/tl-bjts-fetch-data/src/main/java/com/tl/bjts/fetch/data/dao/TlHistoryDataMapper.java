package com.tl.bjts.fetch.data.dao;

import org.apache.ibatis.session.RowBounds;

import java.util.List;
import java.util.Map;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-05-29
 * 描述：     历史数据查询类dao 此处只用作查询 均使用统一的方法名
 *           为了到达通用的效果 均使用通用的 Map作为返回结果
 */
public interface TlHistoryDataMapper {

    List<Map> selectHisMx(Map paramMap);

    Map selectHisMxStat(Map paramMap);

    List<Map> selectSbmxls(Map paramMap, RowBounds rowBounds);
    List<Map> selectSbmxls(Map paramMap);

    Map selectSbmxlsStat(Map paramMap);
}
