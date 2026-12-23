package com.tl.bjts.swgl.glfw.dao;


import com.tl.bjts.swgl.glfw.model.vo.TbsjVo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.Map;


@Repository
public interface RbacMapper {


    Long selectCurvalue(String tblname);//获取主键

    int insert(@Param("tblname") String tblname, @Param("curvalue") Long curvalue); //新增序列

    int updateToNextVal(@Param("tblname") String tblname, @Param("curvalue") Long curvalue);

    int insertDbsj(TbsjVo param); //插入同步表数据

    Integer getSndLjlgywsbByCpcode(Map paramMap);
}
