package com.tl.bjts.fetch.data.dao.scmdts;

import com.tl.bjts.fetch.data.dao.TlHistoryDataMapper;
import org.springframework.stereotype.Repository;

import java.util.Map;


@Repository
public interface SbMdtsHzbMapper extends TlHistoryDataMapper {

    /**
     * 上年末汇总表，主要为了取上年末6C：mdtjse_zzs；25C：bdmdse_zzs。
     * @param parammap
     * @return
     */
    Map<String, Object> selectBySssq4Snm(Map parammap);

    /**
     * 上期汇总表，主要为了取结转数据23：BDDJE_SQ；30：MDTDJE_SQ
     * @param parammap
     * @return
     */
    Map<String, Object> selectBySssq4Sq(Map parammap);

    /**
     * 通过属期范围统计产生上期累计数据。
     * @param parammap
     * @return
     */
    Map<String, Object> selectBySssqFw(Map parammap);

}