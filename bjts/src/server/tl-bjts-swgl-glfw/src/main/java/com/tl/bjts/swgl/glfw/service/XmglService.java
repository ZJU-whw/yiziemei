package com.tl.bjts.swgl.glfw.service;

import com.tl.bjts.swgl.glfw.model.dto.xmgl.XmglMbqyylDTO;
import com.tl.bjts.swgl.glfw.model.dto.xmgl.XmglSaveDTO;
import com.tl.bjts.swgl.glfw.model.vo.xmgl.XmglMbqyylVO;

import java.util.List;

/**
 * @author: whg
 * @date: 2022/8/1
 * @description 筛选项目管理
 */
public interface XmglService {

    void save(XmglSaveDTO dto);

    List<XmglMbqyylVO> mbqyyl(XmglMbqyylDTO dto);
}
