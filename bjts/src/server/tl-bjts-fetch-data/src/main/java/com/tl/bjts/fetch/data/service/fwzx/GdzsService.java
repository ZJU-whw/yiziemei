package com.tl.bjts.fetch.data.service.fwzx;

import com.tl.bjts.fetch.data.model.dto.fwzx.GdzsBgdInnerDTO;
import com.tl.bjts.fetch.data.model.vo.fwzx.GdzsBgdVO;

import java.util.List;

/**
 * 说明：关单助手服务接口
 * 作者：李坤
 * 时间：3/20/20
 */
public interface GdzsService {
    /**
     * 校验核准可退税的报关单和出口日期
     * @param dto
     * @return
     */
    List<GdzsBgdVO> gdzsBgdKsb(String qyhgdm,List<GdzsBgdInnerDTO> dto);

}
