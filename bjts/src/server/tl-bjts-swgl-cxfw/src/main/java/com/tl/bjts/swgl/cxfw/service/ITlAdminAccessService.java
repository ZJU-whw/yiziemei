package com.tl.bjts.swgl.cxfw.service;

import com.tl.bjts.swgl.cxfw.model.vo.DmGbcodeVO;
import com.tl.bjts.swgl.cxfw.model.vo.DmSwjgVO;

import java.util.List;
import java.util.Map;

/**
 * @author : sxf
 * @description : tl_admin 数据源处理接口
 * @date : 2025/11/5 16:52
 */
public interface ITlAdminAccessService {

    /**
     * 根据税务机关代码查询税务机关数据
     * @param swjgDmList
     * @return
     */
    List<DmSwjgVO> querySwjgMetaBySwjgDm(List<String> swjgDmList);

    /**
     * 根据税务机关代码查询税务机关数据
     * @param swjgDmList
     * @return key:swjgdm，value：swjgmc
     */
    Map<String, String> querySwjgMcBySwjgDm(List<String> swjgDmList);

    /**
     * 根据代码查询国别地区数据
     * @param dmList
     * @return
     */
    List<DmGbcodeVO> queryGbcodeMetaByDm(List<String> dmList);

    /**
     * 根据代码查询国别地区数据
     * @param dmList
     * @return key:代码，value：中文名
     */
    Map<String, String> queryGbcodeMcByDm(List<String> dmList);

}
