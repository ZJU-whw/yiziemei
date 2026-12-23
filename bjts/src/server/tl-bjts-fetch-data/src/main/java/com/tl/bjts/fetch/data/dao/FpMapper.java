package com.tl.bjts.fetch.data.dao;


import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;


@Repository
public interface FpMapper {

    Map<String,Object> selectFpMainDzxxcxb(Map<String, Object> paramMap);

    /**
     * 数电版
     * @param paramMap
     * @return
     */
    Map<String,Object> selectFpMainDzxxcxb4Sd(Map<String, Object> paramMap);

    List<Map<String,Object>> selectFpMxDzxxcxb(Map<String, Object> paramMap);

    /**
     * 数电版
     * @param paramMap
     * @return
     */
    List<Map<String,Object>> selectFpMxDzxxcxb4Sd(Map<String, Object> paramMap);

    List<Map<String,Object>> selectFprzThird(Map dzdzParamMap);
}