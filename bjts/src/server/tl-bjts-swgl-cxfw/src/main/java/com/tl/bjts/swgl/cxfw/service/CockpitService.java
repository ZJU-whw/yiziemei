package com.tl.bjts.swgl.cxfw.service;

import com.tl.bjts.swgl.cxfw.model.dto.cockpit.CockpitDTO;
import com.tl.bjts.swgl.cxfw.model.vo.cockpit.*;

import java.util.List;

/**
 * @Author whg
 * @create 2022/12/16 10:55
 * @description：
 */
public interface CockpitService {

    /**
     * 查询办理出口退（免）税情况
     * @param dto
     * @return
     */
    CockpitMapVO mapData(CockpitDTO dto);

    /**
     * 查询出口退税申报情况
     * @return
     */
    CockpitSbInfoVO sbInfo(CockpitDTO dto);

    /**
     * 查询出口退税单笔业务办理进度
     * @return
     */
    List<CockpitHandleProVO> handlePro(CockpitDTO dto);

    /**
     * 查询三三智检风险预警信息
     * @return
     */
    CockpitYjInfoVO yjInfo(CockpitDTO dto);

    /**
     * 查询出口企业退免税排名
     * @return
     */
    List<CockpitRankInfoVO> rankInfo(CockpitDTO dto);

    /**
     * 查询数字化单证备案信息
     * @return
     */
    CockpitDzbaInfoVO dzbaInfo(CockpitDTO dto);

    /**
     * 查询海关出口情况分类统计信息
     * @param dto
     * @return
     */
    List<CockpitHgckInfoSpVO> hgckInfo(CockpitDTO dto);

    /**
     * 出口退税申报总体情况下钻信息
     * @param dto
     * @return
     */
    CockpitSbInfoXzVO sbInfoXz(CockpitDTO dto);

    /**
     * 出口退税办理进度下钻信息
     * @param dto
     * @return
     */
    List<CockpitHandleProXzVO> handleProXz(CockpitDTO dto);

    /**
     * 出口企业退免税排名下钻信息
     * @param dto
     * @return
     */
    List<CockpitRankInfoVO> rankInfoXz(CockpitDTO dto);

    /**
     * 海关出口情况分类统计下钻信息
     * @param dto
     * @return
     */
    CockpitHgckInfoXzVO hgckInfoXz(CockpitDTO dto);

    /**
     * 查询函调情况
     * @param dto
     * @return
     */
    CockpitHdInfoVO hdInfo(CockpitDTO dto);

    /**
     * 查询逾期情况
     * @param dto
     * @return
     */
    CockpitHdInfoVO yqInfo(CockpitDTO dto);

    /**
     * 查询函调情况下钻信息
     * @param dto
     * @return
     */
    List<CockpitHdInfoXzVO> hdInfoXz(CockpitDTO dto,List<CockpitHdInfoXzVO> yqList);

    /**
     * 查询逾期情况下钻信息
     * @param dto
     * @return
     */
    List<CockpitHdInfoXzVO> yqInfoXz(CockpitDTO dto);



}
