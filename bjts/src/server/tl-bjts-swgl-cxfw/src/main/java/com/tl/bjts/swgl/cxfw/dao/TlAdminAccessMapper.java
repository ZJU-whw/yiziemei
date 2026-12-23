package com.tl.bjts.swgl.cxfw.dao;

import com.tl.bjts.swgl.cxfw.model.vo.DmGbcodeVO;
import com.tl.bjts.swgl.cxfw.model.vo.DmSwjgVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author : sxf
 * @description : tl_admin 数据源处理mapper
 * @date : 2025/11/5 16:53
 */
@Repository
public interface TlAdminAccessMapper {

    /**
     * 根据税务机关代码查询税务机关数据
     * @param swjgDmList
     * @return
     */
    List<DmSwjgVO> querySwjgMetaBySwjgDm(@Param("swjgDmList") List<String> swjgDmList);

    /**
     * 根据代码查询国别地区数据
     * @param dmList
     * @return
     */
    List<DmGbcodeVO> queryGbcodeMetaByDm(@Param("dmList") List<String> dmList);


}
