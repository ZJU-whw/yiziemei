package com.tl.bjts.swgl.cxfw.model.enu;

/**
 * @author: Mamf
 * @date: 2025-12-16
 * @description:Excel导出业务类型枚举
 */
public enum BusinessTypeEnum {

    CPDY_LIST("cpdy", "产品电压与目的国电压不匹配列表", "产品电压与目的国电压不匹配列表"),
    PP_MULTI_TYPE("ppMultiType", "同一品牌有两种以上品牌类型列表", "同一品牌有两种以上品牌类型列表"),
    ZLDJ_ABNORMAL("zldjAbnormal", "相同商品规格型号一致 重量单价异常列表", "相同商品规格型号一致 重量单价异常列表"),
    DOUBLE_HEADER("doubleHeader", "双抬头报关列表", "双抬头报关列表"),
    ABNORMAL_LARGE("abnormalLarge", "异常大额报关单列表", "异常大额报关单列表"),
    SPLIT_BILL("splitBill", "同一提单分单报关列表", "同一提单分单报关列表"),
    FOUR_SAME("fourSame", "四同报关单超阈值列表", "四同报关单超阈值列表"),
    SENSITIVE_PORT("sensitivePort", "敏感口岸列表", "敏感口岸列表"),
    WEIGHT_PRICE_DIFF("weightPriceDiff", "重量单价与全省平均单价差异列表", "重量单价与全省平均单价差异列表"),
    THIRD_PARTY_REMITTANCE("thirdPartyRemittance", "第三方收汇列表", "第三方收汇列表"),
    MULTI_SUPPLIER("multiSupplier", "同一个报关单项号匹配多个供应商列表", "同一个报关单项号匹配多个供应商列表"),
    EXPORT_INVOICE_TIME_DIFF("exportInvoiceTimeDiff", "出口时间与进货发票时间相差较大列表", "出口时间与进货发票时间相差较大列表"),

    // ========== 外贸进货类 ==========
    OUT_PROVINCE_SUPPLY("outProvinceSupply", "省外企业供货比例偏高列表", "省外企业供货比例偏高列表"),
    SUPPLY_RATIO_ABNORMAL("supplyRatioAbnormal", "供货企业供货比例异常增大列表", "供货企业供货比例异常增大列表"),
    NEW_SUPPLY_HIGH_RATIO("newSupplyHighRatio", "供货企业成立时间短且供货比例高列表", "供货企业成立时间短且供货比例高列表"),

    // ========== 生产能耗/销售类 ==========
    PER_CAPITA_SALES("perCapitaSales", "人均销售收入变动情况列表", "人均销售收入变动情况列表"),
    UNIT_ENERGY_CONSUMPTION("unitEnergyConsumption", "单位能耗变动情况列表", "单位能耗变动情况列表"),
    ENERGY_SALES_ELASTIC("energySalesElastic", "能耗与销售变动的弹性系数列表", "能耗与销售变动的弹性系数列表"),

    // ========== 报关/运输费用类 ==========
    CUSTOMS_FEE_CHANGE("customsFeeChange", "报关费用变动情况列表", "报关费用变动情况列表"),
    TRANSPORT_FEE_CHANGE("transportFeeChange", "运输费用变动情况列表", "运输费用变动情况列表"),
    TRANSPORT_FEE_ELASTIC("transportFeeElastic", "运输费用变动弹性系数列表", "运输费用变动弹性系数列表"),

    /** 出口敏感商品列表（出口+明细） */
    SENSITIVE_GOODS("sensitiveGoods", "出口敏感商品列表", "出口敏感商品列表"),

    /** 投入产出情况（外销/内销/投入，导出为商品明细分析结果） */
    TRCZ("trcz", "投入产出情况", "投入产出情况"),

    // ========== 日常专项指标类 ==========
    DAILY_SPECIAL_INDEX("dailySpecialIndex", "触发日常专项指标情况列表", "触发日常专项指标情况列表");



    /**
     * 业务类型标识（前端传递）
     */
    private final String type;
    /**
     * Excel sheet名称
     */
    private final String sheetName;
    /**
     * Excel文件前缀
     */
    private final String filePrefix;

    public String getType() {
        return this.type;

    }

    public String getSheetName() {
        return this.sheetName;

    }

    public String getFilePrefix() {
        return this.filePrefix;

    }

    BusinessTypeEnum(String type, String sheetName, String filePrefix) {
        this.type = type;
        this.sheetName = sheetName;
        this.filePrefix = filePrefix;
    }

    /**
     * 根据type获取枚举
     */
    public static BusinessTypeEnum getByType(String type) {
        for (BusinessTypeEnum e : values()) {
            if (e.getType().equals(type)) {
                return e;
            }
        }
        throw new IllegalArgumentException("不支持的导出业务类型：" + type);
    }
}
