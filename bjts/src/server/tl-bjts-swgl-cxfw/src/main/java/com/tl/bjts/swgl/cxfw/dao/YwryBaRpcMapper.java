package com.tl.bjts.swgl.cxfw.dao;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.tl.bjts.swgl.cxfw.model.domain.YwryBaBgLsModel;
import com.tl.bjts.swgl.cxfw.model.domain.YwryBaGdyModel;
import com.tl.bjts.swgl.cxfw.model.domain.YwryBaModel;
import com.tl.bjts.swgl.cxfw.model.domain.YwryBaZjdxModel;
import com.tl.bjts.swgl.cxfw.model.dto.ywly.YwlyBaListQueryDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ywly.YwlyBaCountVO;
import com.tl.bjts.swgl.cxfw.model.vo.ywly.YwlyBaVO;

/**
 * 说明：业务员备案企业端 RPC 业务 Mapper
 * 说明：与 MyBatis Generator 生成的 Mapper 分开存放，避免重新生成时被覆盖
 * 作者：Mamf
 * 日期：2026-11-10
 */
public interface YwryBaRpcMapper {

    // ==================== 主键序列 ====================

    /** 取备案ID序列 */
    BigDecimal nextBaId();

    /** 取证件对象ID序列 */
    BigDecimal nextZjdxId();

    /** 取跟单员ID序列 */
    BigDecimal nextGdyId();

    /** 取变更历史ID序列 */
    BigDecimal nextBglsId();

    // ==================== 备案主体 ====================

    /** 新增备案主体 */
    int insertBa(YwryBaModel model);

    /** 按备案ID查询 */
    YwryBaModel selectBaById(@Param("baId") BigDecimal baId);

    /** 按企业登记序号 + 证件号码查询（本企业判重用） */
    YwryBaModel selectBaByDjxhZjhm(@Param("djxh") String djxh, @Param("zjhm") String zjhm);

    /** 按备案ID集合批量查询（用于批量场景校验记录归属） */
    List<YwryBaModel> selectBaByIds(@Param("baIds") List<BigDecimal> baIds);

    /** 分页查询备案列表（附带跟单员人数与照片张数） */
    List<YwlyBaVO> queryBaList(YwlyBaListQueryDTO dto);

    /** 按筛选条件统计各场景记录数 */
    YwlyBaCountVO querySceneCount(YwlyBaListQueryDTO dto);

    /**
     * 统计当前企业各状态任务数（总体计数）
     * 说明：只按企业范围统计，不受 BA_LIST 的列表筛选条件影响；
     *      各状态口径与 querySceneCount 保持一致（回退申请按「待受理」计）
     */
    YwlyBaCountVO queryCompanyTaskCount(@Param("djxh") String djxh);

    /**
     * 查询单条备案的超期信息（是否超期、超期天数）
     * 说明：口径与列表出参一致，均以数据库 SYSDATE 为基准；非待备任务返回 false / 0
     */
    YwlyBaVO queryOverdueInfo(@Param("baId") BigDecimal baId);

    /**
     * 统计本企业全部备案记录数
     * 说明：正常路径由 querySceneCount 内的标量子查询给出，此方法仅作统计结果为空时的兜底
     */
    int countBaByDjxh(@Param("djxh") String djxh);

    /**
     * 修改备案主体（保存整条），带乐观锁
     * 说明：SQL 层限定 BAZT='0'（未备案），影响行数为0时需区分“状态已变更”与“版本冲突”
     */
    int updateBa(@Param("model") YwryBaModel model, @Param("version") Integer version);

    /**
     * 修改非关键要素（手机号、备注），带乐观锁
     * 说明：SQL 层限定状态取值为合法状态，各备案状态均允许修改非关键要素
     */
    int updateBaNonCritical(@Param("baId") BigDecimal baId, @Param("sjhm") String sjhm,
                             @Param("bz") String bz, @Param("version") Integer version);

    /**
     * 提交备案：状态置待确认、备案次数 +1、记录提交人与提交时间，带乐观锁
     * 说明：SQL 层限定 BAZT='0'（未备案），已提交过的记录不得重复提交
     */
    int updateBaSubmit(@Param("baId") BigDecimal baId, @Param("version") Integer version,
                       @Param("tjr") String tjr);

    /**
     * 删除备案主体
     * 说明：SQL 层限定 BAZT='0' 且 BACS=0 且 CJQD='1'，与 Java 层前置校验双保险
     * 说明：调用方必须校验影响行数，0 行表示记录状态已变更、未被删除
     */
    int deleteBaById(@Param("baId") BigDecimal baId);

    // ==================== 跟单员 ====================

    /** 新增跟单员 */
    int insertGdy(YwryBaGdyModel model);

    /** 按备案ID删除跟单员 */
    int deleteGdyByBaid(@Param("baId") BigDecimal baId);

    /** 按备案ID查询跟单员 */
    List<YwryBaGdyModel> queryGdyList(@Param("baId") BigDecimal baId);

    /** 按备案ID统计跟单员人数 */
    int countGdyByBaid(@Param("baId") BigDecimal baId);

    // ==================== 证件照片 ====================

    /** 新增证件照片记录 */
    int insertZjdx(YwryBaZjdxModel model);

    /** 按备案ID删除证件照片记录 */
    int deleteZjdxByBaid(@Param("baId") BigDecimal baId);

    /** 按备案ID查询证件照片记录 */
    YwryBaZjdxModel selectZjdxByBaid(@Param("baId") BigDecimal baId);

    /** 按证件对象ID查询 */
    YwryBaZjdxModel selectZjdxById(@Param("zjxId") BigDecimal zjxId);

    /** 按备案ID统计证件照片记录数 */
    int countZjdxByBaid(@Param("baId") BigDecimal baId);

    // ==================== 变更历史 ====================

    /** 新增变更历史 */
    int insertBgls(YwryBaBgLsModel model);

    /** 按备案ID查询变更历史（时间倒序） */
    List<YwryBaBgLsModel> queryChangeHistory(@Param("baId") BigDecimal baId);

    /** 查询最近一条企业申请回退记录 */
    YwryBaBgLsModel selectLastReturnApply(@Param("baId") BigDecimal baId);

    /**
     * 查询最近一条提交快照记录（变更历史链的版本锚点）
     * 说明：取同一备案下 BGLX='01' 中 BGLSID 最大的一条，作为「02」「05」「06」行的前驱指针
     */
    YwryBaBgLsModel selectLastSubmitSnapshot(@Param("baId") BigDecimal baId);

    /**
     * 查询最近一条税务侧回退记录（受理回退'03' 或 税务主动回退'05'）
     * 说明：备案状态被打回未备案只可能由这两类记录造成，企业端重新提交时用它确定前驱指针
     */
    YwryBaBgLsModel selectLastReturnRecord(@Param("baId") BigDecimal baId);

    /** 统计待受理的回退申请数 */
    int countPendingReturnApply(@Param("baId") BigDecimal baId);
}
