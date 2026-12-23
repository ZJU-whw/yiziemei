package com.tl.bjts.swgl.cxfw.dao;

import com.tl.bjts.swgl.cxfw.model.dto.nkgl.*;
import com.tl.bjts.swgl.cxfw.model.dto.tsgz.TsgzSecEMxDTO;
import com.tl.bjts.swgl.cxfw.model.vo.nkgl.*;
import com.tl.bjts.swgl.cxfw.model.vo.tsgz.TsgzSecEMxVO;
import com.tl.bjts.swgl.cxfw.model.vo.tsgz.TsgzSecEVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @Author whg
 * @create 2024/3/28 11:05
 * @description：
 */
@Repository
public interface NkglMapper {

    /**
     * 查询风险内控指标代码信息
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
     * 查询风险内控指标信息
     * @return
     */
    List<NkglZbTreeVO> allZbQuery();

    /**
     * 事前明细查询
     * @param dto
     * @return
     */
    List<NkglMxInfo> sqMxQuery(NkglStatisticDTO dto);

    /**
     * 事中明细查询
     * @param dto
     * @return
     */
    List<NkglMxInfo> szMxQuery(NkglStatisticDTO dto);

    /**
     * 事后明细查询
     * @param dto
     * @return
     */
    List<NkglMxInfo> shMxQuery(NkglStatisticDTO dto);

    /**
     * 事前明细统计
     * @param swjgDm
     * @return
     */
    List<TsgzSecEVO> sqMxCount(@Param("swjgDm") String swjgDm, @Param("dataDate")String dataDate);

    /**
     * 事中明细统计
     * @param swjgDm
     * @return
     */
    List<TsgzSecEVO> szMxCount(@Param("swjgDm") String swjgDm, @Param("dataDate")String dataDate);

    /**
     * 获取事前明细
     * @param dto
     * @return
     */
    List<TsgzSecEMxVO> getSqMx(TsgzSecEMxDTO dto);

    /**
     * 获取事中明细
     * @param dto
     * @return
     */
    List<TsgzSecEMxVO> getSzMx(TsgzSecEMxDTO dto);

    /**
     *
     * @return
     */
    List<MsgYwlxDmVO> queryMsgYwlxDm();
}
