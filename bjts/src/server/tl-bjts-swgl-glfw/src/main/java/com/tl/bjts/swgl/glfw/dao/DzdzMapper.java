package com.tl.bjts.swgl.glfw.dao;

import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Map;

@Repository
public interface DzdzMapper {
    /**
     * 退税指标测算-上月的专票销项税额
     * @param paramMap
     * @return
     */
    BigDecimal getSykpXxse4Tszbcs(Map paramMap);

    /**
     * 退税指标测算-上月的专票进项税额
     * @param paramMap
     * @return
     */
    BigDecimal getSykpJxse4Tszbcs(Map paramMap);

    /**
     * 退税指标测算-所属期为上月的已认证抵扣税额
     * @param paramMap
     * @return
     */
    BigDecimal getSykpRzdk4Tszbcs(Map paramMap);

}
