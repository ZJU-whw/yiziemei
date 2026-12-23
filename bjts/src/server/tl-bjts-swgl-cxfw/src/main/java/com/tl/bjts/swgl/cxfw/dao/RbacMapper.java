package com.tl.bjts.swgl.cxfw.dao;

import com.tl.bjts.swgl.cxfw.model.vo.sbxxvo.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RbacMapper {

    SbBaisVO queryBaisinfo(@Param("lcslid") String lcslid);


    Long selectCurvalue(String tblname);//获取主键

    int insert(@Param("tblname") String tblname, @Param("curvalue") Long curvalue); //新增序列

    int updateToNextVal(@Param("tblname") String tblname, @Param("curvalue") Long curvalue);

    /**
     * 根据社会信用代码获取登记序号
     * @param shxyno  社会信用代码
     * @return 登记序号
     */
    String getDjxhByShxyno(String shxyno);

    /**
     * 获取税务机关接单分组列表信息
     * @param swjgdm 税务机关代码
     * @return
     */
    List<SwjgJdGroupVO> querySwjgGroupList(String swjgdm);

    /**
     * 获取税务机关接单分组列表信息（传入上级）
     * @param swjgdmSj 税务机关代码（上级）
     * @return
     */
    List<SwjgJdGroupVO> querySwjgGroupBySjList(String swjgdmSj);

    /**
     * 根据操作人员代码查询操作人员名称
     * @param czryDm
     * @param swjgdm
     * @return
     */
    String selectCzryMc(@Param("czryDm") String czryDm, @Param("swjgdm") String swjgdm);
}
