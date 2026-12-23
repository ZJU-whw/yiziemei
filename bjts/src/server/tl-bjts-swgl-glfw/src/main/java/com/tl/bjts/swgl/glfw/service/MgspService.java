package com.tl.bjts.swgl.glfw.service;

import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglGyMgspSwjgModel;
import com.tl.bjts.swgl.glfw.model.dto.mgsp.MgspCancelDTO;
import com.tl.bjts.swgl.glfw.model.dto.mgsp.MgspImportDTO;
import com.tl.bjts.swgl.glfw.model.dto.mgsp.MgspListDTO;
import com.tl.bjts.swgl.glfw.model.dto.mgsp.MgspSaveDTO;
import com.tl.bjts.swgl.glfw.model.vo.mgsp.MgspListVO;

import java.util.List;

/**
 * @author: whg
 * @date: 2022/7/21
 * @description 税务机关自定义：敏感商品维护
 */
public interface MgspService {

    void save(MgspSaveDTO dto);

    void saveAction(JkglGyMgspSwjgModel model, Boolean flag);

    List<MgspListVO> list(MgspListDTO dto);

    void cancel(MgspCancelDTO dto);

    List<JkglGyMgspSwjgModel> check(List<MgspImportDTO> list);

    void batchInsert(List<JkglGyMgspSwjgModel> list);
}
