package com.tl.bjts.swgl.cxfw.dao;

import com.tl.bjts.swgl.cxfw.model.dto.cockpit.CockpitDTO;
import com.tl.bjts.swgl.cxfw.model.vo.cockpit.*;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @Author whg
 * @create 2022/12/16 10:57
 * @description：
 */
@Repository
public interface CockpitMapper {

    /**
     * 查询各地区退调库数据
     * @param dto
     * @return
     */
    List<CockpitMapDataVO> mapData(CockpitDTO dto);

    /**
     * 查询办理出口退（免）税情况
     * @param dto
     * @return
     */
    List<CockpitTitleDataVO> titleData(CockpitDTO dto);

    /**
     * 查询出口退税申报情况
     * @param dto
     * @return
     */
    CockpitSbInfoVO sbInfo(CockpitDTO dto);

    /**
     * 查询出口退免税办理进度
     * @param dto
     * @return
     */
    List<CockpitHandleProVO> handlePro(CockpitDTO dto);

    /**
     * 查询三三智检健康码信息
     * @param dto
     * @return
     */
    CockpitYjInfoVO jkmInfo(CockpitDTO dto);

    /**
     * 查询三三智检预警信息
     * @param dto
     * @return
     */
    List<Long> yjInfo(CockpitDTO dto);

    /**
     * 查询出口企业退免税排名
     * @param dto
     * @return
     */
    List<CockpitRankInfoVO> rankInfo(CockpitDTO dto);

    /**
     * 查询数字化单证备案信息：开通户数、申报户数
     * @param dto
     * @return
     */
    CockpitDzbaInfoVO dzbaInfoOne(CockpitDTO dto);

    /**
     * 查询数字化单证备案信息：备案户数
     * @param dto
     * @return
     */
    CockpitDzbaInfoVO dzbaInfoTwo(CockpitDTO dto);

    /**
     * 查询数字化单证备案信息：核查笔数、核查退税额、问题笔数、问题退税额
     * @param dto
     * @return
     */
    CockpitDzbaInfoVO dzbaInfoThree(CockpitDTO dto);

    /**
     * 查询海关出口情况分类统计信息
     * @param dto
     * @return
     */
    List<CockpitHgckInfoVO> hgckInfo(CockpitDTO dto);

    /**
     * 查询申报情况
     * @param dto
     * @return
     */
    List<CockpitSbInfoSbVO> sbInfoSb(CockpitDTO dto);

    /**
     * 查询备案情况
     * @param dto
     * @return
     */
    CockpitSbInfoBaVO sbInfoBa(CockpitDTO dto);

    /**
     * 出口退税办理进度：分分类管理等级
     * @param dto
     * @return
     */
    List<CockpitHandleProItemVO> handleProFl(CockpitDTO dto);

    /**
     * 出口退税办理进度：分地区
     * @param dto
     * @return
     */
    List<CockpitHandleProItemVO> handleProDq(CockpitDTO dto);

    /**
     * 出口企业退免税排名下钻信息
     * @param dto
     * @return
     */
    List<CockpitRankInfoXzVO> rankInfoXz(CockpitDTO dto);

    /**
     * 查询分商品出口退税统计信息
     * @param dto
     * @return
     */
    List<CockpitHgckInfoSpVO> hgckInfoSp(CockpitDTO dto);

    /**
     * 查询分贸易方式出口退税统计信息
     * @param dto
     * @return
     */
    List<CockpitHgckInfoMyVO> hgckInfoMy(CockpitDTO dto);

    /**
     * 查询分分类管理等级出口退税信息
     * @param dto
     * @return
     */
    List<CockpitHgckInfoFlVO> hgckInfoFl(CockpitDTO dto);

    /**
     * 查询分口岸出口退税统计信息
     * @param dto
     * @return
     */
    List<CockpitHgckInfoKaVO> hgckInfoKa(CockpitDTO dto);

    /**
     * 查询分地区出口退税统计信息
     * @param dto
     * @return
     */
    List<CockpitHgckInfoDqVO> hgckInfoDq(CockpitDTO dto);

    /**
     * 查询分组织出口退税统计信息
     * @param dto
     * @return
     */
    List<CockpitHgckInfoZzVO> hgckInfoZz(CockpitDTO dto);

    /**
     * 查询分国别出口退税统计信息
     * @param dto
     * @return
     */
    List<CockpitHgckInfoGbVO> hgckInfoGb(CockpitDTO dto);

    /**
     * 查询分跨境电商出口退税统计信息
     * @param dto
     * @return
     */
    List<CockpitHgckInfoDsVO> hgckInfoDs(CockpitDTO dto);

    /**
     * 单笔业务办理进度下钻查询
     * @param dto
     * @return
     */
    List<CockpitHandleProXzVO> handleProXz(CockpitDTO dto);

    /**
     * 查询函调信息（客户端）
     * @param dto
     * @return
     */
    CockpitHdInfoVO hdInfoCli(CockpitDTO dto);

    /**
     * 查询函调信息（服务端）
     * @param dto
     * @return
     */
    CockpitHdInfoVO hdInfoSer(CockpitDTO dto);

    /**
     * 即将逾期的未复（接收）函份数
     * @param dto
     * @return
     */
    CockpitHdInfoVO hdInfoYq(CockpitDTO dto);

    /**
     * 查询需要截取的税务机关代码位数
     * @param dto
     * @return
     */
    int getSubNum(CockpitDTO dto);

    /**
     * 查询函调信息（客户端）（下钻）
     * @param dto
     * @return
     */
    List<CockpitHdInfoXzVO> hdInfoCliXz(CockpitDTO dto);

    /**
     * 查询函调信息（服务端）（下钻）
     * @param dto
     * @return
     */
    List<CockpitHdInfoXzVO> hdInfoSerXz(CockpitDTO dto);

    /**
     * 即将逾期的未复（接收）函份数（下钻）
     * @param dto
     * @return
     */
    List<CockpitHdInfoXzVO> hdInfoYqXz(CockpitDTO dto);
}
