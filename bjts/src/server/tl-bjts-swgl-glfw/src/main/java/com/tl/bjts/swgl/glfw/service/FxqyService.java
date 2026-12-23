package com.tl.bjts.swgl.glfw.service;

import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglGyFxqySwjgModel;
import com.tl.bjts.swgl.glfw.model.dto.fxqy.FxqyCancelDTO;
import com.tl.bjts.swgl.glfw.model.dto.fxqy.FxqyImportDTO;
import com.tl.bjts.swgl.glfw.model.dto.fxqy.FxqyListDTO;
import com.tl.bjts.swgl.glfw.model.dto.fxqy.FxqySaveDTO;
import com.tl.bjts.swgl.glfw.model.vo.fxqy.FxqyListVO;

import java.util.List;

/**
 * @author: whg
 * @date: 2022/7/25
 * @description 税务机关自定义：风险企业维护
 */
public interface FxqyService {

    void save(FxqySaveDTO dto);

    void saveAction(JkglGyFxqySwjgModel model, Boolean flag);

    List<FxqyListVO> list(FxqyListDTO dto);

    void cancel(FxqyCancelDTO dto);

    List<JkglGyFxqySwjgModel> check(List<FxqyImportDTO> list);

    void batchInsert(List<JkglGyFxqySwjgModel> list);
}
