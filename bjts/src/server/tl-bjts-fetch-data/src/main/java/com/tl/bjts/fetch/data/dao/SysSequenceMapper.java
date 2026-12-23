package com.tl.bjts.fetch.data.dao;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface SysSequenceMapper {


    Long selectCurvalue(String tblname);//获取主键

    int insert(@Param("tblname") String tblname, @Param("curvalue") Long curvalue); //新增序列

    int updateToNextVal(@Param("tblname") String tblname, @Param("curvalue") Long curvalue);
}
