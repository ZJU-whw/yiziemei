package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.domain.JkglPzMetaModel;
import com.tl.bjts.swgl.glfw.utils.TlTKMapper;

import java.util.List;

public interface JkglPzMetaModelMapper extends TlTKMapper<JkglPzMetaModel> {

    /**
     * 查询指标项配置列表
     * @param param
     * @return
     */
    List<JkglPzMetaModel> queryMetaList(JkglPzMetaModel param);

    List<JkglPzMetaModel> queryFieldName(JkglPzMetaModel param);
}