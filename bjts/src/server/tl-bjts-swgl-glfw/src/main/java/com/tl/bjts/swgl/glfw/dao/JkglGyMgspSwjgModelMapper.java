package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglGyMgspSwjgModel;
import com.tl.bjts.swgl.glfw.model.dto.fxdq.FxdqCancelDTO;
import com.tl.bjts.swgl.glfw.model.dto.fxdq.FxdqListDTO;
import com.tl.bjts.swgl.glfw.model.dto.mgsp.MgspCancelDTO;
import com.tl.bjts.swgl.glfw.model.dto.mgsp.MgspListDTO;
import com.tl.bjts.swgl.glfw.model.vo.fxdq.FxdqListVO;
import com.tl.bjts.swgl.glfw.model.vo.mgsp.MgspListVO;
import com.tl.bjts.swgl.glfw.utils.TlTKMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface JkglGyMgspSwjgModelMapper extends TlTKMapper<JkglGyMgspSwjgModel> {

    /**
     * 敏感商品列表查询
     * @param dto
     * @return
     */
    List<MgspListVO> list(MgspListDTO dto);

    /**
     * (批量)注销敏感商品
     * @param dto
     */
    void cancel(MgspCancelDTO dto);

    /**
     * 批量插入敏感商品
     * @param list
     */
    void insertBatch(@Param("mgspList") List<JkglGyMgspSwjgModel> list);
}