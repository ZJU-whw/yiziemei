package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JcfxDmCksptreeModel;
import com.tl.bjts.swgl.glfw.utils.TlTKMapper;
import org.apache.ibatis.annotations.Param;

public interface JcfxDmCksptreeModelMapper extends TlTKMapper<JcfxDmCksptreeModel> {

    String getCkspMcByDm(@Param("ckspDm") String ckspDm);
}