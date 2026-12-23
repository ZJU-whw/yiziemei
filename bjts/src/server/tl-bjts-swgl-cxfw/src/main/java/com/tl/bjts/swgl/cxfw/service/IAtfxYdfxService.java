package com.tl.bjts.swgl.cxfw.service;

import com.tl.bjts.swgl.cxfw.model.domain.AtfxGlsjDataTzModel;
import com.tl.bjts.swgl.cxfw.model.domain.SysUser;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxYdfxDTO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

public interface IAtfxYdfxService {

    /**
     * 查询产品电压与目的国电压不匹配列表
     * @param dto 查询条件（统一DTO）
     * @return 结果列表
     */
    List<AtfxCpdyListVO> cpdyList(AtfxYdfxDTO dto);

    /**
     * 查询同一品牌有两种以上品牌类型列表
     * @param dto 查询条件（统一DTO）
     * @return 结果列表
     */
    List<AtfxPpListVO> ppMultiTypeList(AtfxYdfxDTO dto);

    /**
     * 查询相同商品规格型号一致 重量单价异常列表
     * @param dto 查询条件
     * @return 结果列表
     */
    List<AtfxZldjAbnormalVO> zldjAbnormalList(AtfxYdfxDTO dto);

    /**
     * 查询双抬头报关列表
     * @param dto 查询条件
     * @return 结果列表
     */
    List<AtfxDoubleHeaderVO> doubleHeaderList(AtfxYdfxDTO dto);

    /**
     * 查询异常大额报关单列表
     * @param dto 查询条件
     * @return 结果列表
     */
    List<AtfxAbnormalLargeVO> abnormalLargeList(AtfxYdfxDTO dto);

    /**
     * 查询同一提单分单报关列表
     * @param dto 查询条件
     * @return 结果列表
     */
    List<AtfxSplitBillVO> splitBillList(AtfxYdfxDTO dto);


    /**
     * 查询四同报关单超阈值列表
     * @param dto 查询条件
     * @return 结果列表
     */
    List<AtfxFourSameVO> fourSameList(AtfxYdfxDTO dto);

    /**
     * 查询敏感口岸列表
     * @param dto 查询条件
     * @return 结果列表
     */
    List<AtfxSensitivePortVO> sensitivePortList(AtfxYdfxDTO dto);

    /**
     * 查询重量单价与全省平均单价差异列表
     * @param dto 查询条件
     * @return 结果列表
     */
    List<AtfxWeightPriceDiffVO> weightPriceDiffList(AtfxYdfxDTO dto);

    /**
     * 查询第三方收汇列表
     * @param dto 查询条件
     * @return 结果列表
     */
    List<AtfxThirdPartyRemittanceVO> thirdPartyRemittanceList(AtfxYdfxDTO dto);

    /**
     * 查询同一个报关单项号匹配多个供应商列表
     * @param dto 查询条件
     * @return 结果列表
     */
    List<AtfxMultiSupplierVO> multiSupplierList(AtfxYdfxDTO dto);

    /**
     * 查询出口时间与进货发票时间相差较大列表
     * @param dto 查询条件
     * @return 结果列表
     */
    List<AtfxExportInvoiceTimeDiffVO> exportInvoiceTimeDiffList(AtfxYdfxDTO dto);

    /**
     * 查询省外企业供货比例偏高列表
     * @param dto 查询条件
     * @return 结果列表
     */
    List<AtfxOutProvinceSupplyVO> outProvinceSupplyList(AtfxYdfxDTO dto);

    /**
     * 查询供货企业供货比例异常增大列表
     * @param dto 查询条件
     * @return 结果列表
     */
    List<AtfxSupplyRatioAbnormalVO> supplyRatioAbnormalList(AtfxYdfxDTO dto);

    /**
     * 查询供货企业成立时间短且供货比例高列表
     * @param dto 查询条件
     * @return 结果列表
     */
    List<AtfxNewSupplyHighRatioVO> newSupplyHighRatioList(AtfxYdfxDTO dto);

    /**
     * 查询人均销售收入变动情况列表
     * @param dto 查询条件
     * @return 结果列表
     */
    List<AtfxPerCapitaSalesVO> perCapitaSalesList(AtfxYdfxDTO dto);

    /**
     * 查询单位能耗变动情况列表
     * @param dto 查询条件
     * @return 结果列表
     */
    List<AtfxUnitEnergyConsumptionVO> unitEnergyConsumptionList(AtfxYdfxDTO dto);

    /**
     * 查询能耗与销售变动的弹性系数列表
     * @param dto 查询条件
     * @return 结果列表
     */
    List<AtfxEnergySalesElasticVO> energySalesElasticList(AtfxYdfxDTO dto);

    /**
     * 查询报关费用变动情况列表
     * @param dto 查询条件
     * @return 结果列表
     */
    List<AtfxCustomsFeeChangeVO> customsFeeChangeList(AtfxYdfxDTO dto);

    /**
     * 查询运输费用变动情况列表
     * @param dto 查询条件
     * @return 结果列表
     */
    List<AtfxTransportFeeChangeVO> transportFeeChangeList(AtfxYdfxDTO dto);

    /**
     * 查询运输费用变动弹性系数列表
     * @param dto 查询条件
     * @return 结果列表
     */
    List<AtfxTransportFeeElasticVO> transportFeeElasticList(AtfxYdfxDTO dto);

    /**
     * 查询出口敏感商品列表（出口+明细）
     * @param dto 查询条件
     * @return 结果列表
     */
    List<AtfxSensitiveGoodsVO> sensitiveGoodsList(AtfxYdfxDTO dto);

    /**
     * 查询触发日常专项指标情况列表
     * @param dto 查询条件
     * @return 结果列表
     */
    List<AtfxDailySpecialIndexVO> dailySpecialIndexList(AtfxYdfxDTO dto);

    /**
     * 疑点分析Excel明细导出
     * @param dto
     * @param response
     * @param currentUser
     */
    void exportExcelByType(AtfxYdfxDTO dto, HttpServletResponse response, SysUser currentUser) throws Exception;

    /**
     * 记录某指标本次查询的参数与分析期、返回记录数到阈值记录表（参数无变化则不更新）
     * <p>businessType 由 Controller 按固定端点传入（取自 BusinessTypeEnum.xxx.getType()），前端无需传该值
     *
     * @param dto          查询条件（含 uuid、分析期、各阈值）
     * @param businessType 指标代码（来自 BusinessTypeEnum.type）
     * @param pageResult   查询返回的分页结果（用于取总记录数）
     */
    void recordYzjl(AtfxYdfxDTO dto, String businessType, List<?> pageResult);

    /**
     * 查询某台账下全部指标的最近一次记录（参数JSON + 记录数），供前端回填与菜单计数
     */
    List<AtfxYdfxYzjlVO> getLastParams(AtfxYdfxDTO dto);

    /**
     * 投入产出情况-商品类别分析（按 dataType 路由外销/内销/投入）
     */
    List<?> trczCategory(AtfxYdfxDTO dto);

    /**
     * 投入产出情况-商品明细分析（selectedCodes 为空则统计全部）
     */
    List<?> trczDetail(AtfxYdfxDTO dto);

    /**
     * 疑点分析-台账鉴权公共方法（TLTSSH 数据源）：校验通过才允许查 EDOC/hx_ckts 等外部数据。
     * bzdHc 与 ydhcqk 共用；后续新增同模式的"鉴权+取 model"需求直接复用本方法，无需新增重复实现
     *
     * @param dto 查询条件（含 uuid、czryDm）
     * @return 台账模型（含 djxh / nsrsbh / qySwjgDm）
     */
    AtfxGlsjDataTzModel getYdfxQyjbxx(AtfxYdfxDTO dto);

    /**
     * 备案单证核查情况-EDOC 数据统计与判定标识组装（JDGL 数据源，须由 Controller 独立调用，
     * 与 getYdfxQyjbxx 分属不同数据源，同类自调 @TargetDataSource 不生效）
     *
     * @param model 台账模型（getYdfxQyjbxx 返回）
     * @return 结构化核查结果（数值+判定标识，文案由前端组装）
     */
    AtfxBzdHcVO buildBzdHcVO(AtfxGlsjDataTzModel model);

    /**
     * 触发异地核查疑点情况-hx_ckts 数据统计与结构化组装（JSXT 数据源，须由 Controller 独立调用，
     * 与 getYdfxQyjbxx 分属不同数据源，同类自调 @TargetDataSource 不生效）
     * <p>未触发时 hasYdhc=false、qyList=null；触发时返回涉及供货企业列表（指标(次数)、综合得分范围为拼接串，
     * 文案由前端组装）。不分页、不导出、不记录阈值
     *
     * @param model 台账模型（getYdfxQyjbxx 返回）
     * @return 结构化结果
     */
    AtfxYdhcVO buildYdhcVO(AtfxGlsjDataTzModel model);
}
