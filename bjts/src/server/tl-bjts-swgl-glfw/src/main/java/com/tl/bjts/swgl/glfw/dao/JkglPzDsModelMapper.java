package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.domain.JkglPzDsModel;
import com.tl.bjts.swgl.glfw.utils.TlTKMapper;

import java.util.List;

public interface JkglPzDsModelMapper extends TlTKMapper<JkglPzDsModel> {

    List<JkglPzDsModel> queryDsIdAndName();
}