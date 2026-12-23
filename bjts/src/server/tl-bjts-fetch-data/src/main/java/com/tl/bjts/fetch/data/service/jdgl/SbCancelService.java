package com.tl.bjts.fetch.data.service.jdgl;

import com.tl.bjts.fetch.data.model.jdgl.dto.SbCancelDto;

/**
 * 说明： 撤单申报主线表接口
 * 作者：李坤
 * 时间：2/23/20
 */
public interface SbCancelService {
    /**
     * 处理申报撤单主表
     * @param dto
     */
    public void dealSbCancel(SbCancelDto dto);
}
