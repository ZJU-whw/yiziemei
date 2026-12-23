package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglGyFxqySwjgModel;
import com.tl.bjts.swgl.glfw.model.dto.fxqy.FxqyCancelDTO;
import com.tl.bjts.swgl.glfw.model.dto.fxqy.FxqyListDTO;
import com.tl.bjts.swgl.glfw.model.vo.fxqy.FxqyListVO;
import com.tl.bjts.swgl.glfw.utils.TlTKMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface JkglGyFxqySwjgModelMapper extends TlTKMapper<JkglGyFxqySwjgModel> {

    /**
     * 风险企业列表查询
     * @param dto
     * @return
     */
    List<FxqyListVO> list(FxqyListDTO dto);

    /**
     * (批量)注销风险企业
     * @param dto
     */
    void cancel(FxqyCancelDTO dto);

    /**
     * 批量插入风险企业
     * @param list
     */
    void insertBatch(@Param("fxqyList") List<JkglGyFxqySwjgModel> list);

    /**
     * 根据企业税号得到企业名称
     * @param qysbh
     * @return
     */
    String getQymcByQysbh(@Param("qysbh") String qysbh);
}