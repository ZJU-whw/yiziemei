package com.tl.bjts.swgl.glfw.service;

import com.tl.bjts.swgl.glfw.model.domain.TlSWJGProfile;
import com.tl.bjts.swgl.glfw.model.vo.common.SysDictVO;

import java.util.List;
import java.util.Map;

/**
 * @Author：Mamf
 * @Date: 2017/7/17.
 * @Description:
 */
public interface SysBaseService {

    //根据上级代码查出下属税务机关代码
    List<TlSWJGProfile> getSwjgxxByParDm(String swjgDm, String swjgBz);

    //获取税务机关信息
    List<TlSWJGProfile> querySwjgState(Map<String,String> map);

    /**
     * 根据字典类型获取字典信息
     * @param map
     * @return
     */
    List<SysDictVO> getDictInfoByDtype(Map<String,Object> map);

}
