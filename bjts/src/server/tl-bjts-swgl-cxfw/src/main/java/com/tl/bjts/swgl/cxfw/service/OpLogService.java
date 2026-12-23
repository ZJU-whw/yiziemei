package com.tl.bjts.swgl.cxfw.service;

import com.tl.bjts.swgl.cxfw.model.dto.common.OpLogDTO;

/**
 * 说明：操作留痕服务
 * 说明：留痕写入失败不得影响业务，须由调用方兜底捕获异常
 * 作者：Mamf
 * 日期：2026-11-11
 */
public interface OpLogService {

    /**
     * 保存操作留痕记录
     */
    void save(OpLogDTO dto);
}
