package com.tl.bjts.swgl.cxfw.dao;

import java.math.BigDecimal;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.tl.bjts.swgl.cxfw.model.domain.YwryFxmkLsModel;
import com.tl.bjts.swgl.cxfw.model.domain.YwryFxmkModel;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.FxmkQueryDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryFxmkListVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryFxmkLookupVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryFxmkLsVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryFxmkRowVO;

/**
 * 说明：风险名库（税务端第四个菜单）Mapper
 * 说明：与 MyBatis Generator 生成的实体 Mapper 分开存放，避免重新生成时被覆盖
 * 说明：FXMK 查询的有效判定、列映射与菜单三 tab2 保持同一口径
 * 作者：Mamf
 * 日期：2026-11-11
 */
public interface YwryFxmkMapper {

    /** 名库列表：按证件号码归并，仅「本机关已备案业务员」入列 */
    List<YwryFxmkListVO> queryFxmkPersonList(FxmkQueryDTO dto);

    /** 展开明细：按证件号码批量查询各自名下全部名库记录（含全部有效状态、含异地录入） */
    List<YwryFxmkRowVO> queryFxmkRowsByZjhmList(@Param("zjhmList") List<String> zjhmList);

    /** 录入弹窗带出：按证件号码返回本辖区已备案企业清单（一行一企业） */
    List<YwryFxmkLookupVO> lookupBaByZjhm(@Param("zjhm") String zjhm, @Param("qxdm") String qxdm);

    /** 按风险记录ID查询名库记录（用于修改/撤销前的状态校验与快照） */
    YwryFxmkModel selectFxmkById(@Param("fxmkid") BigDecimal fxmkid, @Param("swjgDm") String swjgDm);

    /** 名库主键序列 */
    BigDecimal nextFxmkId();

    /** 名库留痕主键序列 */
    BigDecimal nextLsId();

    /** 新增名库记录 */
    int insertFxmk(YwryFxmkModel model);

    /** 修改名库记录（仅有效记录，全字段更新） */
    int updateFxmk(YwryFxmkModel model);

    /** 解除/撤销：FXZT 置 3，落解除原因/时间/操作人 */
    int updateFxmkRelease(@Param("fxmkid") BigDecimal fxmkid, @Param("jcyy") String jcyy,
                          @Param("jcyxr") String jcyxr);

    /** 写操作留痕 */
    int insertFxmkLs(YwryFxmkLsModel model);

    /** 历史留痕：按证件号码查询全部名库记录的留痕，按记录分组、组内按操作时间正序 */
    List<YwryFxmkLsVO> queryFxmkLsByZjhm(@Param("zjhm") String zjhm);

    /** 取已过期但仍标有效（FXZT='1' 且 FXJSRQ < 当日）的记录对应证件号码，供期满任务先取后刷 */
    List<String> selectOverdueFxmkZjhm();

    /** 期满自动退出：将过期有效记录 FXZT 由 1 置 4，返回更新条数 */
    int expireOverdueFxmk();
}
