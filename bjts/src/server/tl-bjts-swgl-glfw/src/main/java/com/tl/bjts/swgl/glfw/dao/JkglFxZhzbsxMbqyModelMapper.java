package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglFxZhzbsxMbqyModel;
import com.tl.bjts.swgl.glfw.model.dto.xmgl.XmglMbqyylDTO;
import com.tl.bjts.swgl.glfw.model.vo.xmgl.XmglMbqyylVO;
import com.tl.bjts.swgl.glfw.utils.TlTKMapper;

import java.util.List;

public interface JkglFxZhzbsxMbqyModelMapper extends TlTKMapper<JkglFxZhzbsxMbqyModel> {

    /**
     * 获取预览的目标企业的信息
     * @param dto
     * @return
     */
    List<XmglMbqyylVO> mbqyyl(XmglMbqyylDTO dto);
}