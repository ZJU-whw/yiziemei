package com.tl.bjts.swgl.cxfw.service.ywry;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ywry.YwryQueryHistoryDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryBadrListVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryQueryBaVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywry.YwryQueryEntVO;

/**
 * 说明：备案情况查询（税务端第二个菜单）业务服务
 * 说明：本菜单纯查询，无任何写操作；两个视角的查询条件不叠加
 * 说明：数据源均为 TL_TSSH，由实现类上的 @TargetDataSource 切换
 * 作者：Mamf
 * 日期：2026-11-11
 */
public interface YwryQueryService {

    /**
     * 企业视角列表查询（一行一家企业，含 6 个汇总数）
     */
    List<YwryQueryEntVO> queryEntList(YwryQueryDTO dto);

    /**
     * 企业视角列表计数（企业户数，导出上限校验与留痕条数）
     */
    int countEntList(YwryQueryDTO dto);

    /**
     * 业务员视角列表查询（一行一条备案记录）
     */
    List<YwryQueryBaVO> queryBaList(YwryQueryDTO dto);

    /**
     * 业务员视角列表计数（备案记录条数，导出上限校验与留痕条数）
     */
    int countBaList(YwryQueryDTO dto);

    /**
     * 业务员明细（单条备案完整信息，复用菜单一的明细查询）
     */
    YwryBadrListVO detail(BigDecimal baId, String qxdm);

    /**
     * 变更历史版本列表
     * 说明：返回业务员姓名、证件号码、变更总次数、关联企业数与版本行数组
     */
    Map<String, Object> queryHistory(YwryQueryHistoryDTO dto);

    /**
     * 变更历史页「备案企业」下拉
     */
    List<YwryQueryBaVO> queryHistoryEntList(YwryQueryHistoryDTO dto);

    /**
     * 分类管理等级下拉（code / name）
     */
    List<Map<String, String>> queryFlgldj();
}
