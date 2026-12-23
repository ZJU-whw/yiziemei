package com.tl.bjts.swgl.cxfw.dao;

import java.util.List;

import com.tl.bjts.swgl.cxfw.model.domain.SysDict;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryQueryHistoryDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryBadrEntPickVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryQueryBaVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryQueryEntVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryQueryHistoryVO;

/**
 * 说明：备案情况查询（税务端第二个菜单）业务 Mapper
 * 说明：与 MyBatis Generator 生成的 Mapper 分开存放，避免重新生成时被覆盖
 * 说明：企业聚合共用片段与菜单一的「按企业筛选」弹框 SQL 均收敛在本 namespace，
 *      避免 MyBatis 跨 namespace include 的解析顺序风险
 * 作者：Mamf
 * 日期：2026-11-11
 */
public interface YwryQueryMapper {

    // ==================== 企业视角 ====================

    /** 企业视角列表查询（一行一家企业，含 6 个汇总数） */
    List<YwryQueryEntVO> queryEntList(YwryQueryDTO dto);

    /** 企业视角列表计数（导出条数校验、留痕条数记录） */
    int countEntList(YwryQueryDTO dto);

    // ==================== 业务员视角 ====================

    /** 业务员视角列表查询（一行一条备案记录） */
    List<YwryQueryBaVO> queryBaList(YwryQueryDTO dto);

    /** 业务员视角列表计数（导出条数校验、留痕条数记录） */
    int countBaList(YwryQueryDTO dto);

    // ==================== 变更历史 ====================

    /** 变更历史版本列表（按提交时间倒序，要素值取自快照 JSON） */
    List<YwryQueryHistoryVO> queryHistoryList(YwryQueryHistoryDTO dto);

    /** 变更总次数：该业务员在本辖区的全部版本数 */
    int countHistoryVersion(YwryQueryHistoryDTO dto);

    /** 关联企业数：该业务员在本辖区备案过的企业户数 */
    int countHistoryEnt(YwryQueryHistoryDTO dto);

    /** 变更历史页「备案企业」下拉 */
    List<YwryQueryBaVO> queryHistoryEntList(YwryQueryHistoryDTO dto);

    // ==================== 下拉字典 ====================

    /** 分类管理等级字典（复用系统既有字典 flglcd） */
    List<SysDict> queryFlgldjDict();

    // ==================== 菜单一的「按企业筛选」弹框 ====================

    /** 按企业聚合待办数（只返回有待办的企业） */
    List<YwryBadrEntPickVO> queryEntPick(YwryQueryDTO dto);
}
