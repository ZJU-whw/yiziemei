package com.tl.bjts.swgl.glfw.service;

import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglGyFxdqSwjgModel;
import com.tl.bjts.swgl.glfw.model.dto.fxdq.FxdqCancelDTO;
import com.tl.bjts.swgl.glfw.model.dto.fxdq.FxdqListDTO;
import com.tl.bjts.swgl.glfw.model.dto.fxdq.FxdqSaveDTO;
import com.tl.bjts.swgl.glfw.model.vo.fxdq.DmXzqhQgResponseVo;
import com.tl.bjts.swgl.glfw.model.vo.fxdq.FxdqListVO;

import java.util.List;

/**
 * @author: whg
 * @date: 2022/7/20
 * @description 税务机关自定义：风险地区维护
 */
public interface FxdqService {

    void save(FxdqSaveDTO dto);

    void saveAction(JkglGyFxdqSwjgModel model, Boolean flag);

    /**
     * 获取行政区划代码
     * @return
     */
    List<DmXzqhQgResponseVo> getXzqh();

    List<FxdqListVO> list(FxdqListDTO dto);

    void cancel(FxdqCancelDTO dto);
}
