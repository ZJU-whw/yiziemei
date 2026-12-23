package com.tl.bjts.swgl.cxfw.dao;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.tl.bjts.swgl.cxfw.model.domain.YwryBaZjdxModel;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryBadrDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryBadrCountVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryBadrEntVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryBadrListVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryDaStatVO;

/**
 * 说明：备案确认管理（税务端待办工作台）业务 Mapper
 * 说明：与 MyBatis Generator 生成的 Mapper 分开存放，避免重新生成时被覆盖
 * 作者：Mamf
 * 日期：2026-11-11
 */
public interface YwryBadrMapper {

    // ==================== 查询 ====================

    /** 待办列表查询 */
    List<YwryBadrListVO> queryBadrList(YwryBadrDTO dto);

    /** 待办列表计数（导出条数校验、留痕条数记录） */
    int countBadrList(YwryBadrDTO dto);

    /** 分组待办计数（忽略分组本身，按各组条件分别统计） */
    YwryBadrCountVO queryGroupCount(YwryBadrDTO dto);

    /** 确认弹窗详情（按备案ID，带辖区过滤） */
    YwryBadrListVO queryBadrDetail(@Param("baId") BigDecimal baId, @Param("qxdm") String qxdm);

    /** 关联企业清单（按业务员证件号码归集，带辖区过滤） */
    List<YwryBadrEntVO> queryEntList(@Param("zjhm") String zjhm, @Param("qxdm") String qxdm);

    /** 证件照片记录（按备案ID取最新一条有效记录；辖区校验由调用方先行完成） */
    YwryBaZjdxModel queryBaPhotoByBaid(@Param("baId") BigDecimal baId);

    // ==================== 办理动作 ====================

    /** 确认备案：状态置已备案，记录确认人与确认时间，带乐观锁 */
    int updateBaConfirm(@Param("baId") BigDecimal baId, @Param("version") Integer version,
                        @Param("qrr") String qrr);

    /** 税务主动回退：状态置未备案，记录回退人与回退原因，带乐观锁 */
    int updateBaReturn(@Param("baId") BigDecimal baId, @Param("version") Integer version,
                       @Param("htr") String htr, @Param("htyy") String htyy);

    /** 受理回退申请：回退申请状态置已受理，记录处理人与处理时间 */
    int updateBglsAccept(@Param("bglsId") BigDecimal bglsId, @Param("clr") String clr);

    /** 驳回回退申请：回退申请状态置已驳回，记录处理人与驳回原因 */
    int updateBglsReject(@Param("bglsId") BigDecimal bglsId, @Param("clr") String clr,
                         @Param("bhyy") String bhyy);

    // ==================== 档案统计 ====================

    /** 统计指定证件号码的业务员档案数据 */
    YwryDaStatVO queryYwryDaStat(@Param("zjhm") String zjhm);

    /** 游标分页取待统计的证件号码集合 */
    List<String> queryDistinctZjhmPage(@Param("lastZjhm") String lastZjhm, @Param("limit") int limit);

    /** 插入或更新业务员档案统计（含最早工作日期起/首次备案时间/最近变更时间/是否跨地市/首笔业务日期/最近业务日期） */
    int upsertYwryDa(@Param("zjhm") String zjhm, @Param("ywyxm") String ywyxm,
                     @Param("zjlx") String zjlx, @Param("glqysl") Integer glqysl,
                     @Param("sygsl") Integer sygsl, @Param("ybgsl") Integer ybgsl,
                     @Param("fxmksl") Integer fxmksl, @Param("zugzksj") Date zugzksj,
                     @Param("sfbasj") Date sfbasj, @Param("zjbgsj") Date zjbgsj,
                     @Param("sbywsj") Date sbywsj, @Param("zjywsj") Date zjywsj,
                     @Param("sfcds") String sfcds);

    int selectSygls(@Param("djxh") BigDecimal djxh, @Param("zjhm") String zjhm);
}
