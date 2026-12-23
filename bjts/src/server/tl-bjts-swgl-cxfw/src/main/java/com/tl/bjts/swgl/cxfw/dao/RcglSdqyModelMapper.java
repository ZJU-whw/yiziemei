package com.tl.bjts.swgl.cxfw.dao;

import com.tl.bjts.swgl.cxfw.model.domain.RcglSdqyModel;
import com.tl.bjts.swgl.cxfw.model.dto.rcgl.SdqyDTO;
import com.tl.bjts.swgl.cxfw.model.vo.GlxtBbShxtDjxxVO;
import com.tl.bjts.swgl.cxfw.utils.TlTkMapper;

import java.util.List;

public interface RcglSdqyModelMapper extends TlTkMapper<RcglSdqyModel> {
    List<GlxtBbShxtDjxxVO> query9810YtsList(SdqyDTO dto);
}