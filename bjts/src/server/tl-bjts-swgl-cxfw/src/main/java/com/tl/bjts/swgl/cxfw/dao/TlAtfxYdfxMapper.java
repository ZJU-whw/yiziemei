package com.tl.bjts.swgl.cxfw.dao;

import com.tl.bjts.swgl.cxfw.model.vo.atfx.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface TlAtfxYdfxMapper {

    /**
     * 查询产品电压与目的国电压不匹配数据
     * @param djxh 电机型号
     * @param ckrqStart 出口日期开始
     * @param ckrqEnd 出口日期结束
     * @return 匹配结果列表
     */
    List<AtfxCpdyListVO> queryCpdyMismatchData(
            @Param("djxh") String djxh,
            @Param("ckrqStart") Date ckrqStart,
            @Param("ckrqEnd") Date ckrqEnd
    );


    /**
     * 查询同一品牌有两种以上品牌类型数据
     * @param djxh
     * @param ckrqStart 出口日期开始
     * @param ckrqEnd 出口日期结束
     * @param orderSql
     * @return 匹配结果列表
     */
    List<AtfxPpListVO> queryPpMultiTypeData(
            @Param("djxh") String djxh,
            @Param("ckrqStart") Date ckrqStart,
            @Param("ckrqEnd") Date ckrqEnd,
            @Param("orderSql") String orderSql);

    /**
     * 查询相同商品规格型号一致 重量单价异常数据
     * @param djxh 电机型号（从model获取）
     * @param ckrqStart 出口日期开始
     * @param ckrqEnd 出口日期结束
     * @param threshold 上下偏差阈值（默认0.2）
     * @return 匹配结果列表
     */
    List<AtfxZldjAbnormalVO> queryZldjAbnormalData(
            @Param("djxh") String djxh,
            @Param("ckrqStart") Date ckrqStart,
            @Param("ckrqEnd") Date ckrqEnd,
            @Param("threshold") Double threshold
    );

    /**
     * 查询双抬头报关数据
     * @param djxh 电机型号（从model获取）
     * @param ckrqStart 出口日期开始
     * @param ckrqEnd 出口日期结束
     * @return 匹配结果列表
     */
    List<AtfxDoubleHeaderVO> queryDoubleHeaderData(
            @Param("djxh") String djxh,
            @Param("ckrqStart") Date ckrqStart,
            @Param("ckrqEnd") Date ckrqEnd
    );


    /**
     * 查询异常大额报关单数据
     * @param djxh 电机型号（从model获取）
     * @param ckrqStart 出口日期开始
     * @param ckrqEnd 出口日期结束
     * @param deviationThreshold 偏差阈值下限（默认0.6）
     * @param amountThreshold 美元离岸价阈值下限（默认50000）
     * @return 匹配结果列表
     */
    List<AtfxAbnormalLargeVO> queryAbnormalLargeData(
            @Param("djxh") String djxh,
            @Param("ckrqStart") Date ckrqStart,
            @Param("ckrqEnd") Date ckrqEnd,
            @Param("deviationThreshold") Double deviationThreshold,
            @Param("amountThreshold") Double amountThreshold
    );

    /**
     * 查询同一提单分单报关数据
     * @param djxh 电机型号（从model获取）
     * @param ckrqStart 出口日期开始
     * @param ckrqEnd 出口日期结束
     * @param splitThreshold 分单报关阈值下限（默认2）
     * @return 匹配结果列表
     */
    List<AtfxSplitBillVO> querySplitBillData(
            @Param("djxh") String djxh,
            @Param("ckrqStart") Date ckrqStart,
            @Param("ckrqEnd") Date ckrqEnd,
            @Param("splitThreshold") Integer splitThreshold
    );

    /**
     * 查询四同报关单超阈值数据
     * @param djxh 电机型号（从model获取）
     * @param ckrqStart 出口日期开始
     * @param ckrqEnd 出口日期结束
     * @param fourSameThreshold 四同报关单数量阈值下限（默认5）
     * @return 匹配结果列表
     */
    List<AtfxFourSameVO> queryFourSameData(
            @Param("djxh") String djxh,
            @Param("ckrqStart") Date ckrqStart,
            @Param("ckrqEnd") Date ckrqEnd,
            @Param("fourSameThreshold") Integer fourSameThreshold
    );

    /**
     * 查询敏感口岸数据
     * @param djxh 电机型号（从model获取）
     * @param ckrqStart 出口日期开始
     * @param ckrqEnd 出口日期结束
     * @return 匹配结果列表
     */
    List<AtfxSensitivePortVO> querySensitivePortData(
            @Param("djxh") String djxh,
            @Param("ckrqStart") Date ckrqStart,
            @Param("ckrqEnd") Date ckrqEnd
    );

    /**
     * 查询重量单价与全省平均单价差异数据
     * @param djxh 电机型号（从model获取）
     * @param ckrqStart 出口日期开始
     * @param ckrqEnd 出口日期结束
     * @param diffThreshold 上下偏差阈值（默认0.5）
     * @return 匹配结果列表
     */
    List<AtfxWeightPriceDiffVO> queryWeightPriceDiffData(
            @Param("djxh") String djxh,
            @Param("ckrqStart") Date ckrqStart,
            @Param("ckrqEnd") Date ckrqEnd,
            @Param("diffThreshold") Double diffThreshold
    );

    /**
     * 查询第三方收汇数据
     * @param djxh 电机型号（从model获取）
     * @param ckrqStart 出口日期开始
     * @param ckrqEnd 出口日期结束
     * @param shrqStart 收汇日期开始
     * @param shrqEnd 收汇日期结束
     * @param diffThreshold 偏差阈值下限（默认0.5）
     * @return 匹配结果列表
     */
    List<AtfxThirdPartyRemittanceVO> queryThirdPartyRemittanceData(
            @Param("djxh") String djxh,
            @Param("ckrqStart") Date ckrqStart,
            @Param("ckrqEnd") Date ckrqEnd,
            @Param("shrqStart") Date shrqStart,
            @Param("shrqEnd") Date shrqEnd,
            @Param("diffThreshold") Double diffThreshold
    );

    /**
     * 查询同一个报关单项号匹配多个供应商数据
     * @param djxh 电机型号（从model获取）
     * @param ckrqStart 出口日期开始
     * @param ckrqEnd 出口日期结束
     * @param supplierThreshold 供应商个数阈值下限（默认3）
     * @return 匹配结果列表
     */
    List<AtfxMultiSupplierVO> queryMultiSupplierData(
            @Param("djxh") String djxh,
            @Param("ckrqStart") Date ckrqStart,
            @Param("ckrqEnd") Date ckrqEnd,
            @Param("supplierThreshold") Integer supplierThreshold
    );

    /**
     * 查询出口时间与进货发票时间相差较大数据
     * @param djxh 电机型号（从model获取）
     * @param ckrqStart 出口日期开始
     * @param ckrqEnd 出口日期结束
     * @param dayThreshold 出口与开票日期差阈值下限（默认100天）
     * @return 匹配结果列表
     */
    List<AtfxExportInvoiceTimeDiffVO> queryExportInvoiceTimeDiffData(
            @Param("djxh") String djxh,
            @Param("ckrqStart") Date ckrqStart,
            @Param("ckrqEnd") Date ckrqEnd,
            @Param("dayThreshold") Integer dayThreshold
    );

    /**
     * 查询省外企业供货比例偏高数据
     * @param djxh 电机型号（从model获取）
     * @param kprqStart 开票日期开始
     * @param kprqEnd 开票日期结束
     * @param outProvinceThreshold 省外供货占比阈值下限（默认50%）
     * @return 匹配结果列表
     */
    List<AtfxOutProvinceSupplyVO> queryOutProvinceSupplyData(
            @Param("djxh") String djxh,
            @Param("kprqStart") Date kprqStart,
            @Param("kprqEnd") Date kprqEnd,
            @Param("outProvinceThreshold") Double outProvinceThreshold
    );

    /**
     * 查询供货企业供货比例异常增大数据
     * @param djxh 电机型号（从model获取）
     * @param startDate 开票日期开始（用于环比计算）
     * @param endDate 开票日期结束
     * @param growthThreshold 环比增长阈值下限（默认100%，传1.0）
     * @param amountThreshold 本期供货金额阈值下限（默认50万，传500000）
     * @return 匹配结果列表
     */
    List<AtfxSupplyRatioAbnormalVO> querySupplyRatioAbnormalData(
            @Param("djxh") String djxh,
            @Param("startDate") Date startDate,
            @Param("endDate") Date endDate,
            @Param("growthThreshold") Double growthThreshold,
            @Param("amountThreshold") Double amountThreshold
    );

    /**
     * 查询供货企业成立时间短且供货比例高数据
     * @param djxh 电机型号（从model获取）
     * @param kprqStart 开票日期开始
     * @param kprqEnd 开票日期结束
     * @param ratioThreshold 新办企业供货占比阈值下限（默认0.1，对应10%）
     * @param termThreshold 新办企业认定期限阈值上限（默认12个月）
     * @return 匹配结果列表
     */
    List<AtfxNewSupplyHighRatioVO> queryNewSupplyHighRatioData(
            @Param("djxh") String djxh,
            @Param("kprqStart") Date kprqStart,
            @Param("kprqEnd") Date kprqEnd,
            @Param("ratioThreshold") Double ratioThreshold,
            @Param("termThreshold") Integer termThreshold
    );

    /**
     * 查询人均销售收入变动情况数据
     * @param djxh 电机型号（从model获取）
     * @return 匹配结果列表
     */
    List<AtfxPerCapitaSalesVO> queryPerCapitaSalesData(
            @Param("djxh") String djxh
    );

    /**
     * 查询单位能耗变动情况数据
     * @param djxh 电机型号（从model获取）
     * @return 匹配结果列表
     */
    List<AtfxUnitEnergyConsumptionVO> queryUnitEnergyConsumptionData(
            @Param("djxh") String djxh
    );

    /**
     * 查询能耗与销售变动的弹性系数数据
     * @param djxh 电机型号（从model获取）
     * @param elasticThreshold 弹性系数阈值（默认0.7）
     * @return 匹配结果列表
     */
    List<AtfxEnergySalesElasticVO> queryEnergySalesElasticData(
            @Param("djxh") String djxh,
            @Param("elasticThreshold") Double elasticThreshold
    );

    /**
     * 查询报关费用变动情况数据
     * @param djxh 电机型号（从model获取）
     * @param diffThreshold 变化率差异阈值下限（默认10.0）
     * @return 匹配结果列表
     */
    List<AtfxCustomsFeeChangeVO> queryCustomsFeeChangeData(
            @Param("djxh") String djxh,
            @Param("diffThreshold") Double diffThreshold
    );

    /**
     * 查询运输费用变动情况数据
     * @param djxh 电机型号（从model获取）
     * @return 匹配结果列表
     */
    List<AtfxTransportFeeChangeVO> queryTransportFeeChangeData(
            @Param("djxh") String djxh
    );

    /**
     * 查询运输费用变动弹性系数数据
     * @param djxh 电机型号（从model获取）
     * @param elasticThreshold 弹性系数阈值（默认0.7）
     * @return 匹配结果列表
     */
    List<AtfxTransportFeeElasticVO> queryTransportFeeElasticData(
            @Param("djxh") String djxh,
            @Param("elasticThreshold") Double elasticThreshold
    );

    /**
     * 查询出口敏感商品数据
     * @param djxh 登记序号
     * @param ckrqStart 出口日期开始
     * @param ckrqEnd 出口日期结束
     * @return 敏感商品列表
     */
    List<AtfxSensitiveGoodsVO> querySensitiveGoodsData(
            @Param("djxh") String djxh,
            @Param("ckrqStart") Date ckrqStart,
            @Param("ckrqEnd") Date ckrqEnd
    );

    /**
     * 查询触发日常专项指标情况数据
     * @param djxh 登记序号
     * @param smrqStart 扫描日期开始
     * @param smrqEnd 扫描日期结束
     * @return 匹配结果列表·
     */
    List<AtfxDailySpecialIndexVO> queryDailySpecialIndexData(
            @Param("djxh") String djxh,
            @Param("smrqStart") Date smrqStart,
            @Param("smrqEnd") Date smrqEnd
    );

    // ================= 投入产出情况=================

    /** 外销-商品类别分析（表 ATFX_CK_YS_CKDZXX，按商品编码前4位聚合） */
    List<AtfxTrczWxCategoryVO> queryTrczWxCategory(
            @Param("djxh") String djxh,
            @Param("startDate") Date startDate,
            @Param("endDate") Date endDate
    );

    /** 外销-商品明细分析（selectedCodes 为空则统计全部商品编码前4位） */
    List<AtfxTrczWxDetailVO> queryTrczWxDetail(
            @Param("djxh") String djxh,
            @Param("startDate") Date startDate,
            @Param("endDate") Date endDate,
            @Param("selectedCodes") List<String> selectedCodes
    );

    /** 内销-商品类别分析（表 ATFX_FP_YS_XSFPXX，按税收分类简称聚合） */
    List<AtfxTrczNxCategoryVO> queryTrczNxCategory(
            @Param("djxh") String djxh,
            @Param("startDate") Date startDate,
            @Param("endDate") Date endDate
    );

    /** 内销-商品明细分析（selectedCodes 为空则统计全部税收分类简称） */
    List<AtfxTrczNxDetailVO> queryTrczNxDetail(
            @Param("djxh") String djxh,
            @Param("startDate") Date startDate,
            @Param("endDate") Date endDate,
            @Param("selectedCodes") List<String> selectedCodes
    );

    /** 投入-商品类别分析（表 ATFX_FP_YS_JHFPXX，按税收分类简称聚合） */
    List<AtfxTrczNxCategoryVO> queryTrczTrCategory(
            @Param("djxh") String djxh,
            @Param("startDate") Date startDate,
            @Param("endDate") Date endDate
    );

    /** 投入-商品明细分析（selectedCodes 为空则统计全部税收分类简称） */
    List<AtfxTrczNxDetailVO> queryTrczTrDetail(
            @Param("djxh") String djxh,
            @Param("startDate") Date startDate,
            @Param("endDate") Date endDate,
            @Param("selectedCodes") List<String> selectedCodes
    );

    // ================= 触发异地核查疑点情况（需求8，hx_ckts 表）=================

    /**
     * 触发异地核查疑点批次数：gcb(过程表)+jgb(结果表) 合并后按 所属期(ssq)+批次(sbpc) 去重计数
     * 异地核查疑点指标口径固定为 ydbh in ('A2013','A2015')
     *
     * @param djxh 登记序号
     * @return 触发批次数（聚合恒有一行，未触发时为 0）
     */
    Long selectYdhcPcs(@Param("djxh") String djxh);

    /**
     * 触发异地核查疑点-涉及供货企业具体情况（数据源表 hx_ckts.ckts_ty_fkhcdghqymd_jgb，按 trim(lcslid)=登记序号）
     * 指标(次数)、综合得分范围在 SQL 内拼接为字符串透出
     *
     * @param djxh 登记序号
     * @return 供货企业明细列表（一般一行，保留 List 结构）
     */
    List<AtfxYdhcQyVO> selectYdhcQyList(@Param("djxh") String djxh);
}
