package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglDataBgqModel;
import com.tl.bjts.swgl.glfw.model.dto.zbdata.ZbDataResultListDTO;
import com.tl.bjts.swgl.glfw.model.vo.zbdata.ZbDataResultListVO;
import com.tl.bjts.swgl.glfw.model.vo.zbdata.ZbDataVO;
import com.tl.bjts.swgl.glfw.utils.TlTKMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface JkglDataBgqModelMapper extends TlTKMapper<JkglDataBgqModel> {

    List<ZbDataResultListVO> getResultList(ZbDataResultListDTO dto);

    List<ZbDataVO> getAllColumnInfo(@Param("tableName") String tableName);
}