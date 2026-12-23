package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglDataTjZbuCkgbModel;
import com.tl.bjts.swgl.glfw.model.dto.zbdata.ZbDataDTO;
import com.tl.bjts.swgl.glfw.model.dto.zbdata.ZbDataResultListDTO;
import com.tl.bjts.swgl.glfw.model.vo.zbdata.ZbDataCkgbVO;
import com.tl.bjts.swgl.glfw.utils.TlTKMapper;

import java.util.List;

public interface JkglDataTjZbuCkgbModelMapper extends TlTKMapper<JkglDataTjZbuCkgbModel> {

    List<ZbDataCkgbVO> getCkgbxx(ZbDataResultListDTO dto);
}