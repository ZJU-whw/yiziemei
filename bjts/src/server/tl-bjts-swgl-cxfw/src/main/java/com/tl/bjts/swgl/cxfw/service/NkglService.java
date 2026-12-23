package com.tl.bjts.swgl.cxfw.service;

import com.tl.bjts.swgl.cxfw.model.dto.nkgl.*;
import com.tl.bjts.swgl.cxfw.model.vo.nkgl.*;

import java.util.List;

/**
 * @Author whg
 * @create 2024/3/28 11:04
 * @description：
 */
public interface NkglService {

    /**
     * 查询内控风险指标
     * @param dto
     * @return
     */
    List<NkglZbConfigVO> zbConfig(NkglZbConfigDTO dto);

    /**
     * 事前提醒信息查询
     * @param dto
     * @return
     */
    List<NkglSqQueryVO> sqQuery(NkglSqQueryDTO dto);

    /**
     * 事中预警信息查询
     * @param dto
     * @return
     */
    List<NkglSzQueryVO> szQuery(NkglSzQueryDTO dto);

    /**
     * 修改事前提醒信息
     * @param dto
     */
    void sqUpdate(NkglSqUpdateDTO dto);

    /**
     * 查询内控风险指标树形结构
     * @return
     */
    NkglZbTreeVO zbTree();

    /**
     * 内控管理成果统计
     * @param dto
     * @return
     */
    NkglStatisticVO statistic(NkglStatisticDTO dto);

    /**
     * 查询短信关联业务的业务类型
     * @return
     */
    List<MsgYwlxDmVO> msgYwlxDm();
}
