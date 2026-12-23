package com.tl.bjts.fetch.data.dao;


import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * Created by THINK on 2019/6/6.
 */
@Repository
public interface TlHistoryMxDataMapper {

    String selectCpcodeByQyhgdm(String qyhgdm);

    String selectLcsxDmFromGT3Config(@Param("lcid") String lcid);

    String selectSbywDmFromGT3Config(@Param("lcsx_dm") String lcsx_dm);

    List<Map<String,String>> getGt3Tbls(@Param("sbywdm") String sbywdm);

    Long selectDjxh(Map parampMap);
}
