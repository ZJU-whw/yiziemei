package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.domain.JkglPzTblModel;
import com.tl.bjts.swgl.glfw.utils.TlTKMapper;

import java.util.List;

public interface JkglPzTblModelMapper extends TlTKMapper<JkglPzTblModel> {

    /**
     * 查询指标表配置列表
     * @param param
     * @return
     */
    List<JkglPzTblModel> queryTblList(JkglPzTblModel param);

    /**
     * 查询指标表名和中文名
     * @return
     */
    List<JkglPzTblModel> queryTblName(JkglPzTblModel dto);
}