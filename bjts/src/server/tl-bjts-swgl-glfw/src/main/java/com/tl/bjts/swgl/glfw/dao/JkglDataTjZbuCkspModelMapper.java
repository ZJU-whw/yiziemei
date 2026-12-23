package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglDataTjZbuCkspModel;
import com.tl.bjts.swgl.glfw.model.dto.zbdata.ZbDataResultListDTO;
import com.tl.bjts.swgl.glfw.model.vo.zbdata.ZbDataCkspVO;
import com.tl.bjts.swgl.glfw.utils.TlTKMapper;

import java.util.List;

public interface JkglDataTjZbuCkspModelMapper extends TlTKMapper<JkglDataTjZbuCkspModel> {

    List<ZbDataCkspVO> getCkspxx(ZbDataResultListDTO dto);
}