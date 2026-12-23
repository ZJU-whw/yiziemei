package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglGyFxdqSwjgModel;
import com.tl.bjts.swgl.glfw.model.dto.fxdq.FxdqCancelDTO;
import com.tl.bjts.swgl.glfw.model.dto.fxdq.FxdqListDTO;
import com.tl.bjts.swgl.glfw.model.vo.fxdq.FxdqListVO;
import com.tl.bjts.swgl.glfw.utils.TlTKMapper;

import java.util.List;

public interface JkglGyFxdqSwjgModelMapper extends TlTKMapper<JkglGyFxdqSwjgModel> {

    /**
     * 风险地区列表查询
     * @param dto
     * @return
     */
    List<FxdqListVO> list(FxdqListDTO dto);

    /**
     * (批量)注销风险地区
     * @param dto
     */
    void cancel(FxdqCancelDTO dto);
}