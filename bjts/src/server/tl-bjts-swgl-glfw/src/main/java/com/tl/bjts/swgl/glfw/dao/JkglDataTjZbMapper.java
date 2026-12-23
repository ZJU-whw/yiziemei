package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglDataTjZb;
import com.tl.bjts.swgl.glfw.model.dto.zbdata.ZbDataDTO;
import com.tl.bjts.swgl.glfw.model.dto.zbdata.ZbDataResultListDTO;
import com.tl.bjts.swgl.glfw.model.vo.zbdata.ZbDataZbxxVO;
import com.tl.bjts.swgl.glfw.utils.TlTKMapper;

import java.util.List;

public interface JkglDataTjZbMapper extends TlTKMapper<JkglDataTjZb> {

    List<ZbDataZbxxVO> getZbxx(ZbDataResultListDTO dto);
}