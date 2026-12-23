package com.tl.bjts.swgl.cxfw.service;

import com.tl.bjts.swgl.cxfw.model.domain.RcglSdqyModel;
import com.tl.bjts.swgl.cxfw.model.domain.SysUser;
import com.tl.bjts.swgl.cxfw.model.dto.rcgl.SdqyDTO;
import com.tl.bjts.swgl.cxfw.model.dto.rcgl.SdqyUpdateDTO;
import com.tl.bjts.swgl.cxfw.model.vo.GlxtBbShxtDjxxVO;

import java.util.List;

public interface RcglService {
    List querySdqyList(SdqyDTO dto);

    void updteSdqyList(SdqyUpdateDTO dto);

    void saveSdqyList(List<RcglSdqyModel> list, SysUser currentUser);

    void saveSdqy(RcglSdqyModel sdqyModel);

    List<GlxtBbShxtDjxxVO> query9810YtsList(SdqyDTO dto);
}
