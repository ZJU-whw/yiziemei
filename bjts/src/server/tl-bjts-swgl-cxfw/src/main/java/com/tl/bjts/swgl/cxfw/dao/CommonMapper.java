package com.tl.bjts.swgl.cxfw.dao;

import com.tl.bjts.swgl.cxfw.model.UserInfo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CommonMapper {

    Long selectCurvalue(@Param("schema") String schema, @Param("tblname") String tblname);//获取主键

    int insert(@Param("schema") String schema, @Param("tblname") String tblname, @Param("curvalue") Long curvalue); //新增序列

    int updateToNextVal(@Param("schema") String schema, @Param("tblname") String tblname, @Param("curvalue") Long curvalue);

    /**
     *  获取用户信息
     * @param nsrsbh 纳税人势必好
     * @return
     */
    UserInfo getNsrxxByNsrsbh(@Param("nsrsbh") String nsrsbh);


}