package com.tl.bjts.swgl.cxfw.service.impl;


import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.tl.bjts.swgl.cxfw.dao.AtfxGlsjDataTzModelMapper;
import com.tl.bjts.swgl.cxfw.dao.AtfxYdfxYzjlMapper;
import com.tl.bjts.swgl.cxfw.dao.EdocBzdMapper;
import com.tl.bjts.swgl.cxfw.dao.TlAtfxYdfxMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.domain.AtfxGlsjDataTzModel;
import com.tl.bjts.swgl.cxfw.model.domain.AtfxYdfxYzjl;
import com.tl.bjts.swgl.cxfw.model.domain.SysUser;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxYdfxDTO;
import com.tl.bjts.swgl.cxfw.model.enu.AtfxGlsjDataTzTzztEnum;
import com.tl.bjts.swgl.cxfw.model.enu.BusinessTypeEnum;
import com.tl.bjts.swgl.cxfw.model.enu.YesOrNoStrEnum;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.*;
import com.tl.bjts.swgl.cxfw.service.ExportService;
import com.tl.bjts.swgl.cxfw.service.IAtfxGlsjAuthService;
import com.tl.bjts.swgl.cxfw.service.IAtfxYdfxService;
import org.apache.ibatis.session.RowBounds;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * @description 案头分析疑点分析服务类
 * @author: Mamf
 * @date: 2025/12/15 9:08
 */
@Service
public class AtfxYdfxServiceImpl implements IAtfxYdfxService {

    @Resource
    private TlAtfxYdfxMapper tlAtfxYdfxMapper;

    @Resource
    private AtfxGlsjDataTzModelMapper atfxGlsjDataTzModelMapper;

    @Resource
    private IAtfxGlsjAuthService atfxGlsjAuthService;

    @Resource
    private ExportService exportService;

    @Resource
    private AtfxYdfxYzjlMapper atfxYdfxYzjlMapper;

    @Resource
    private EdocBzdMapper edocBzdMapper;

    private static final Logger logger = LoggerFactory.getLogger(AtfxYdfxServiceImpl.class);

    /** 参数JSON序列化：固定日期格式 + 保留null，保证 PARAM_HASH 稳定 */
    private static final Gson PARAM_GSON = new GsonBuilder()
            .setDateFormat("yyyy-MM-dd")
            .serializeNulls()
            .disableHtmlEscaping()
            .create();

    /** 台州市所属税务机关代码前缀（备案单证核查情况AI审单分支判定） */
    private static final String TAIZHOU_SWJG_PREFIX = "13310";

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxCpdyListVO> cpdyList(AtfxYdfxDTO dto) {

        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        //基础校验
        this.checkForQyjbxxMeta(model, dto.getCzryDm());


        // 2. 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        // 3. 调用Mapper查询
        List<AtfxCpdyListVO> list = tlAtfxYdfxMapper.queryCpdyMismatchData(
                model.getDjxh(),
                dto.getDateStart(),
                dto.getDateEnd()
        );

        return list;
    }

    /**
     * 同一品牌有两种以上品牌类型查询（统一DTO入参）
     */
    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxPpListVO> ppMultiTypeList(AtfxYdfxDTO dto) {
        // 固定代码块
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        // 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());

        // 调用Mapper查询
        List<AtfxPpListVO> list = tlAtfxYdfxMapper.queryPpMultiTypeData(
                model.getDjxh(),
                dto.getDateStart(),
                dto.getDateEnd(),dto.getOrderSql()
        );

        return list;
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxZldjAbnormalVO> zldjAbnormalList(AtfxYdfxDTO dto) {

        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        // 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        // 偏差阈值默认20%（0.2）
        Double threshold  = dto.getThreshold() == null ? 0.2 : dto.getThreshold().doubleValue();


        List<AtfxZldjAbnormalVO> list = tlAtfxYdfxMapper.queryZldjAbnormalData(
                model.getDjxh(),
                dto.getDateStart(),
                dto.getDateEnd(),
                threshold
        );

        return list;
    }

    /**
     * 双抬头报关查询方法
     */
    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxDoubleHeaderVO> doubleHeaderList(AtfxYdfxDTO dto) {
        // 固定代码块：通用数据模型查询 + 基础校验
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        // 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        List<AtfxDoubleHeaderVO> list = tlAtfxYdfxMapper.queryDoubleHeaderData(
                model.getDjxh(),
                dto.getDateStart(),
                dto.getDateEnd()
        );

        return list;
    }

    /**
     * 异常大额报关单查询方法
     */
    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxAbnormalLargeVO> abnormalLargeList(AtfxYdfxDTO dto) {
        // 固定代码块：通用数据模型查询 + 基础校验
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        // 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        // 默认阈值：偏差阈值下限60%（0.6）、美元离岸价阈值下限5万美元（50000）
        Double deviationThreshold = dto.getDeviationThreshold() == null ? 0.6 : dto.getDeviationThreshold().doubleValue();
        Double amountThreshold = dto.getAmountThreshold() == null ? 50000.0 : dto.getAmountThreshold().doubleValue();

        // 调用Mapper查询（djxh从model获取）
        List<AtfxAbnormalLargeVO> list = tlAtfxYdfxMapper.queryAbnormalLargeData(
                model.getDjxh(),
                dto.getDateStart(),
                dto.getDateEnd(),
                deviationThreshold,
                amountThreshold
        );

        return list;
    }

    /**
     * 同一提单分单报关查询方法
     */
    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxSplitBillVO> splitBillList(AtfxYdfxDTO dto) {
        // 固定代码块：通用数据模型查询 + 基础校验
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        // 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        // 默认阈值：分单报关阈值下限2个
        Integer splitThreshold = dto.getSplitThreshold() == null ? 2 : dto.getSplitThreshold();

        // 调用Mapper查询（djxh从model获取）
        List<AtfxSplitBillVO> list = tlAtfxYdfxMapper.querySplitBillData(
                model.getDjxh(),
                dto.getDateStart(),
                dto.getDateEnd(),
                splitThreshold
        );

        return list;
    }

    /**
     * 四同报关单超阈值查询方法
     */
    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxFourSameVO> fourSameList(AtfxYdfxDTO dto) {
        // 固定代码块：通用数据模型查询 + 基础校验
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        // 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        // 默认阈值：四同报关单数量阈值下限5个
        Integer fourSameThreshold = dto.getFourSameThreshold() == null ? 5 : dto.getFourSameThreshold();


        // 调用Mapper查询（djxh从model获取）
        List<AtfxFourSameVO> list = tlAtfxYdfxMapper.queryFourSameData(
                model.getDjxh(),
                dto.getDateStart(),
                dto.getDateEnd(),
                fourSameThreshold
        );

        return list;
    }

    /**
     * 敏感口岸查询方法
     */
    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxSensitivePortVO> sensitivePortList(AtfxYdfxDTO dto) {
        // 固定代码块：通用数据模型查询 + 基础校验
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        // 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        // 调用Mapper查询（djxh从model获取）
        List<AtfxSensitivePortVO> list = tlAtfxYdfxMapper.querySensitivePortData(
                model.getDjxh(),
                dto.getDateStart(),
                dto.getDateEnd()
        );

        return list;
    }

    /**
     * 重量单价与全省平均单价差异查询方法
     */
    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxWeightPriceDiffVO> weightPriceDiffList(AtfxYdfxDTO dto) {
        // 固定代码块：通用数据模型查询 + 基础校验
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        // 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        // 默认阈值：上下偏差阈值50%（0.5）
        Double diffThreshold = dto.getDiffThreshold() == null ? 0.5 : dto.getDiffThreshold();

        // 调用Mapper查询（djxh从model获取）
        List<AtfxWeightPriceDiffVO> list = tlAtfxYdfxMapper.queryWeightPriceDiffData(
                model.getDjxh(),
                dto.getDateStart(),
                dto.getDateEnd(),
                diffThreshold
        );

        return list;
    }

    /**
     * 第三方收汇查询方法
     */
    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxThirdPartyRemittanceVO> thirdPartyRemittanceList(AtfxYdfxDTO dto) {
        // 固定代码块：通用数据模型查询 + 基础校验
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        // 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        // 默认阈值：偏差阈值下限50%（0.5）
        Double diffThreshold = dto.getDiffThreshold() == null ? 0.5 : dto.getDiffThreshold();

        // 调用Mapper查询（djxh从model获取）
        List<AtfxThirdPartyRemittanceVO> list = tlAtfxYdfxMapper.queryThirdPartyRemittanceData(
                model.getDjxh(),
                dto.getDateStart(),
                dto.getDateEnd(),
                dto.getDateStart(),
                dto.getDateEnd(),
                diffThreshold
        );

        return list;
    }

    /**
     * 同一个报关单项号匹配多个供应商查询方法
     */
    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxMultiSupplierVO> multiSupplierList(AtfxYdfxDTO dto) {
        // 固定代码块：通用数据模型查询 + 基础校验
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        // 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        // 默认阈值：供应商个数阈值下限3个
        Integer supplierThreshold = dto.getSupplierThreshold() == null ? 3 : dto.getSupplierThreshold();

        // 调用Mapper查询（djxh从model获取）
        List<AtfxMultiSupplierVO> list = tlAtfxYdfxMapper.queryMultiSupplierData(
                model.getDjxh(),
                dto.getDateStart(),
                dto.getDateEnd(),
                supplierThreshold
        );

        return list;
    }

    /**
     * 出口时间与进货发票时间相差较大查询方法
     */
    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxExportInvoiceTimeDiffVO> exportInvoiceTimeDiffList(AtfxYdfxDTO dto) {
        // 固定代码块：通用数据模型查询 + 基础校验
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        // 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        Integer dayThreshold =dto.getDayThreshold() == null ? 100 : dto.getDayThreshold();

        // 调用Mapper查询（djxh从model获取）
        List<AtfxExportInvoiceTimeDiffVO> list = tlAtfxYdfxMapper.queryExportInvoiceTimeDiffData(
                model.getDjxh(),
                dto.getDateStart(),
                dto.getDateEnd(),
                dayThreshold
        );

        return list;
    }

    /**
     * 省外企业供货比例偏高查询方法
     */
    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxOutProvinceSupplyVO> outProvinceSupplyList(AtfxYdfxDTO dto) {
        // 固定代码块：通用数据模型查询 + 基础校验
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        // 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        // 默认阈值：省外供货占比阈值下限50%（0.5，SQL中按百分比处理则传50）
        Double outProvinceThreshold = dto.getOutProvinceThreshold() == null ? 50.0 : dto.getOutProvinceThreshold()*100;

        // 调用Mapper查询（djxh从model获取）
        List<AtfxOutProvinceSupplyVO> list = tlAtfxYdfxMapper.queryOutProvinceSupplyData(
                model.getDjxh(),
                dto.getDateStart(),
                dto.getDateEnd(),
                outProvinceThreshold
        );

        return list;
    }

    /**
     * 供货企业供货比例异常增大查询方法
     */
    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxSupplyRatioAbnormalVO> supplyRatioAbnormalList(AtfxYdfxDTO dto) {
        // 固定代码块：通用数据模型查询 + 基础校验
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        // 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        // 默认阈值：环比增长100%（1.0）、本期金额50万（500000.0）
        Double growthThreshold = dto.getGrowthThreshold() == null ? 1.0 : dto.getGrowthThreshold();
        Double amountThreshold = dto.getAmountThreshold() == null ? 500000.0 : dto.getAmountThreshold().doubleValue();


        // 调用Mapper查询（djxh从model获取）
        List<AtfxSupplyRatioAbnormalVO> list = tlAtfxYdfxMapper.querySupplyRatioAbnormalData(
                model.getDjxh(),
                dto.getDateStart(),
                dto.getDateEnd(),
                growthThreshold,
                amountThreshold
        );

        return list;
    }

    /**
     * 供货企业成立时间短且供货比例高查询方法
     */
    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxNewSupplyHighRatioVO> newSupplyHighRatioList(AtfxYdfxDTO dto) {
        // 固定代码块：通用数据模型查询 + 基础校验
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        // 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        // 默认阈值：占比10%（0.1）、认定期限12个月
        Double ratioThreshold = dto.getRatioThreshold() == null ? 0.1 : dto.getRatioThreshold();
        Integer termThreshold = dto.getTermThreshold() == null ? 12 : dto.getTermThreshold();


        List<AtfxNewSupplyHighRatioVO> list = tlAtfxYdfxMapper.queryNewSupplyHighRatioData(
                model.getDjxh(),
                dto.getDateStart(),
                dto.getDateEnd(),
                ratioThreshold,
                termThreshold
        );

        return list;
    }

    /**
     * 人均销售收入变动情况查询方法
     */
    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxPerCapitaSalesVO> perCapitaSalesList(AtfxYdfxDTO dto) {
        // 固定代码块：通用数据模型查询 + 基础校验
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        // 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        // 调用Mapper查询（djxh从model获取）
        List<AtfxPerCapitaSalesVO> list = tlAtfxYdfxMapper.queryPerCapitaSalesData(
                model.getDjxh()
        );

        return list;
    }

    /**
     * 单位能耗变动情况查询方法
     */
    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxUnitEnergyConsumptionVO> unitEnergyConsumptionList(AtfxYdfxDTO dto) {
        // 固定代码块：通用数据模型查询 + 基础校验
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        // 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        // 调用Mapper查询（djxh从model获取）
        List<AtfxUnitEnergyConsumptionVO> list = tlAtfxYdfxMapper.queryUnitEnergyConsumptionData(
                model.getDjxh()
        );

        return list;
    }

    /**
     * 能耗与销售变动的弹性系数查询方法
     */
    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxEnergySalesElasticVO> energySalesElasticList(AtfxYdfxDTO dto) {
        // 固定代码块：通用数据模型查询 + 基础校验
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        // 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        // 默认阈值：能耗与销售变动弹性系数0.7
        Double elasticThreshold =  dto.getElasticThreshold() == null ? 0.7 : dto.getElasticThreshold();


        // 调用Mapper查询（djxh从model获取）
        List<AtfxEnergySalesElasticVO> list = tlAtfxYdfxMapper.queryEnergySalesElasticData(
                model.getDjxh(),
                elasticThreshold
        );

        return list;
    }

    /**
     * 报关费用变动情况查询方法
     */
    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxCustomsFeeChangeVO> customsFeeChangeList(AtfxYdfxDTO dto) {
        // 固定代码块：通用数据模型查询 + 基础校验
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        // 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        // 默认阈值：变化率差异阈值下限10%（10.0）
        Double diffThreshold = dto.getDiffThreshold() == null ? 10.0 : dto.getDiffThreshold();

        // 调用Mapper查询（djxh从model获取）
        List<AtfxCustomsFeeChangeVO> list = tlAtfxYdfxMapper.queryCustomsFeeChangeData(
                model.getDjxh(),
                diffThreshold
        );

        return list;
    }

    /**
     * 运输费用变动情况查询方法
     */
    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxTransportFeeChangeVO> transportFeeChangeList(AtfxYdfxDTO dto) {
        // 固定代码块：通用数据模型查询 + 基础校验
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        // 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        // 调用Mapper查询（djxh从model获取）
        List<AtfxTransportFeeChangeVO> list = tlAtfxYdfxMapper.queryTransportFeeChangeData(
                model.getDjxh()
        );

        return list;
    }

    /**
     * 运输费用变动弹性系数查询方法
     */
    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxTransportFeeElasticVO> transportFeeElasticList(AtfxYdfxDTO dto) {
        // 固定代码块：通用数据模型查询 + 基础校验
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        // 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        // 默认阈值：运输费用变动弹性系数0.7
        Double elasticThreshold = dto.getElasticThreshold() == null ? 0.7 : dto.getElasticThreshold();


        // 调用Mapper查询（djxh从model获取）
        List<AtfxTransportFeeElasticVO> list = tlAtfxYdfxMapper.queryTransportFeeElasticData(
                model.getDjxh(),
                elasticThreshold
        );

        return list;
    }

    /**
     * 触发日常专项指标情况查询方法
     */
    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxDailySpecialIndexVO> dailySpecialIndexList(AtfxYdfxDTO dto) {
        // 固定代码块：通用数据模型查询 + 基础校验
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        // 分页处理
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        // 调用Mapper查询
        List<AtfxDailySpecialIndexVO> list = tlAtfxYdfxMapper.queryDailySpecialIndexData(
                model.getDjxh(), // 从通用模型获取登记序号
                dto.getDateStart(),
                dto.getDateEnd()
        );

        return list;
    }


    /**
     * 出口敏感商品查询方法
     */
    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxSensitiveGoodsVO> sensitiveGoodsList(AtfxYdfxDTO dto) {
        // 固定代码块：通用数据模型查询 + 基础校验
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());

        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(),dto.getOrderSql());

        // 调用Mapper查询（djxh从model获取）
        List<AtfxSensitiveGoodsVO> list = tlAtfxYdfxMapper.querySensitiveGoodsData(
                model.getDjxh(),
                dto.getDateStart(),
                dto.getDateEnd()
        );

        return list;
    }



    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void exportExcelByType(AtfxYdfxDTO dto, HttpServletResponse response, SysUser currentUser) throws Exception {

        dto.setPageNo(1);
        dto.setPageSize(RowBounds.NO_ROW_LIMIT);
        // 填充操作人税务机关代码
        dto.setCzryDm(currentUser.getCzryDm());
        // 获取业务类型枚举
        BusinessTypeEnum businessType = BusinessTypeEnum.getByType(dto.getBusinessType());

        // 根据业务类型路由到对应查询逻辑（导出时不分页）
        switch (businessType) {
            // ========== 报关单/产品信息异常类 ==========
            case CPDY_LIST:
                List<AtfxCpdyListVO> cpdyList = cpdyList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, cpdyList, AtfxCpdyListVO.class, null);
                break;
            case PP_MULTI_TYPE:
                List<AtfxPpListVO> ppMultiTypeList = ppMultiTypeList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, ppMultiTypeList, AtfxPpListVO.class, null);
                break;
            case ZLDJ_ABNORMAL:
                List<AtfxZldjAbnormalVO> zldjAbnormalList = zldjAbnormalList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, zldjAbnormalList, AtfxZldjAbnormalVO.class, null);
                break;
            case DOUBLE_HEADER:
                List<AtfxDoubleHeaderVO> doubleHeaderList = doubleHeaderList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, doubleHeaderList, AtfxDoubleHeaderVO.class, null);
                break;
            case ABNORMAL_LARGE:
                List<AtfxAbnormalLargeVO> abnormalLargeList = abnormalLargeList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, abnormalLargeList, AtfxAbnormalLargeVO.class, null);
                break;
            case SPLIT_BILL:
                List<AtfxSplitBillVO> splitBillList = splitBillList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, splitBillList, AtfxSplitBillVO.class, null);
                break;
            case FOUR_SAME:
                List<AtfxFourSameVO> fourSameList = fourSameList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, fourSameList, AtfxFourSameVO.class, null);
                break;
            case SENSITIVE_PORT:
                List<AtfxSensitivePortVO> sensitivePortList = sensitivePortList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, sensitivePortList, AtfxSensitivePortVO.class, null);
                break;
            case WEIGHT_PRICE_DIFF:
                List<AtfxWeightPriceDiffVO> weightPriceDiffList = weightPriceDiffList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, weightPriceDiffList, AtfxWeightPriceDiffVO.class, null);
                break;
            case THIRD_PARTY_REMITTANCE:
                List<AtfxThirdPartyRemittanceVO> thirdPartyRemittanceList = thirdPartyRemittanceList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, thirdPartyRemittanceList, AtfxThirdPartyRemittanceVO.class, null);
                break;
            case MULTI_SUPPLIER:
                List<AtfxMultiSupplierVO> multiSupplierList = multiSupplierList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, multiSupplierList, AtfxMultiSupplierVO.class, null);
                break;
            case EXPORT_INVOICE_TIME_DIFF:
                List<AtfxExportInvoiceTimeDiffVO> exportInvoiceTimeDiffList = exportInvoiceTimeDiffList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, exportInvoiceTimeDiffList, AtfxExportInvoiceTimeDiffVO.class, null);
                break;

            // ========== 外贸进货类 ==========
            case OUT_PROVINCE_SUPPLY:
                List<AtfxOutProvinceSupplyVO> outProvinceList = outProvinceSupplyList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, outProvinceList, AtfxOutProvinceSupplyVO.class, null);
                break;
            case SUPPLY_RATIO_ABNORMAL:
                List<AtfxSupplyRatioAbnormalVO> supplyRatioAbnormalList = supplyRatioAbnormalList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, supplyRatioAbnormalList, AtfxSupplyRatioAbnormalVO.class, null);
                break;
            case NEW_SUPPLY_HIGH_RATIO:
                List<AtfxNewSupplyHighRatioVO> newSupplyHighRatioList = newSupplyHighRatioList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, newSupplyHighRatioList, AtfxNewSupplyHighRatioVO.class, null);
                break;

            // ========== 生产能耗/销售类 ==========
            case PER_CAPITA_SALES:
                List<AtfxPerCapitaSalesVO> perCapitaSalesList = perCapitaSalesList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, perCapitaSalesList, AtfxPerCapitaSalesVO.class, null);
                break;
            case UNIT_ENERGY_CONSUMPTION:
                List<AtfxUnitEnergyConsumptionVO> unitEnergyConsumptionList = unitEnergyConsumptionList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, unitEnergyConsumptionList, AtfxUnitEnergyConsumptionVO.class, null);
                break;
            case ENERGY_SALES_ELASTIC:
                List<AtfxEnergySalesElasticVO> energySalesElasticList = energySalesElasticList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, energySalesElasticList, AtfxEnergySalesElasticVO.class, null);
                break;

            // ========== 报关/运输费用类 ==========
            case CUSTOMS_FEE_CHANGE:
                List<AtfxCustomsFeeChangeVO> customsFeeChangeList = customsFeeChangeList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, customsFeeChangeList, AtfxCustomsFeeChangeVO.class, null);
                break;
            case TRANSPORT_FEE_CHANGE:
                List<AtfxTransportFeeChangeVO> transportFeeChangeList = transportFeeChangeList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, transportFeeChangeList, AtfxTransportFeeChangeVO.class, null);
                break;
            case TRANSPORT_FEE_ELASTIC:
                List<AtfxTransportFeeElasticVO> transportFeeElasticList = transportFeeElasticList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, transportFeeElasticList, AtfxTransportFeeElasticVO.class, null);
                break;
            case DAILY_SPECIAL_INDEX:
                List<AtfxDailySpecialIndexVO> dailySpecialIndexList = dailySpecialIndexList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, dailySpecialIndexList, AtfxDailySpecialIndexVO.class, null);
                break;
            case SENSITIVE_GOODS:
                List<AtfxSensitiveGoodsVO> sensitiveGoodsList = sensitiveGoodsList(dto);
                exportService.exportExcel(businessType.getFilePrefix() + "_" + new Date().getTime(),
                        response, sensitiveGoodsList, AtfxSensitiveGoodsVO.class, null);
                break;
            case TRCZ:
                // 投入产出情况：导出「商品明细分析」结果，按 dataType 选择外销/内销/投入
                AtfxGlsjDataTzModel trczModel = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
                this.checkForQyjbxxMeta(trczModel, dto.getCzryDm());
                String trczDjxh = trczModel.getDjxh();
                String trczFileName = businessType.getFilePrefix() + "_" + new Date().getTime();
                if ("2".equals(dto.getDataType())) {
                    List<AtfxTrczNxDetailVO> trczNxDetail = tlAtfxYdfxMapper.queryTrczNxDetail(trczDjxh, dto.getDateStart(), dto.getDateEnd(), dto.getSelectedCodes());
                    exportService.exportExcel(trczFileName, response, trczNxDetail, AtfxTrczNxDetailVO.class, null);
                } else if ("3".equals(dto.getDataType())) {
                    List<AtfxTrczNxDetailVO> trczTrDetail = tlAtfxYdfxMapper.queryTrczTrDetail(trczDjxh, dto.getDateStart(), dto.getDateEnd(), dto.getSelectedCodes());
                    exportService.exportExcel(trczFileName, response, trczTrDetail, AtfxTrczNxDetailVO.class, null);
                } else {
                    List<AtfxTrczWxDetailVO> trczWxDetail = tlAtfxYdfxMapper.queryTrczWxDetail(trczDjxh, dto.getDateStart(), dto.getDateEnd(), dto.getSelectedCodes());
                    exportService.exportExcel(trczFileName, response, trczWxDetail, AtfxTrczWxDetailVO.class, null);
                }
                break;
            default:
                throw new IllegalArgumentException("不支持的导出业务类型");
        }
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void recordYzjl(AtfxYdfxDTO dto, String businessType, List<?> pageResult) {
        // businessType 由 Controller 按固定端点从 BusinessTypeEnum 取码传入；为空时回退入参中的值
        String bt = (businessType != null && !businessType.isEmpty())
                ? businessType : (dto == null ? null : dto.getBusinessType());
        try {
            if (dto == null || dto.getUuid() == null || bt == null || bt.isEmpty()) {
                return;
            }
            long total = 0L;
            if (pageResult instanceof Page) {
                total = ((Page<?>) pageResult).getTotal();
            } else if (pageResult != null) {
                total = pageResult.size();
            }
            String paramJson = buildParamJson(dto);
            String hash = DigestUtils.md5DigestAsHex(paramJson.getBytes(StandardCharsets.UTF_8));
            Date now = new Date();
            AtfxYdfxYzjl m = new AtfxYdfxYzjl();
            m.setId(UUID.randomUUID().toString().replace("-", ""));
            m.setUuid(dto.getUuid());
            m.setBusinessType(bt);
            m.setDateStart(dto.getDateStart());
            m.setDateEnd(dto.getDateEnd());
            m.setParamJson(paramJson);
            m.setParamHash(hash);
            m.setLastCount(total);
            m.setCzryDm(dto.getCzryDm());
            m.setCreateTime(now);
            m.setUpdateTime(now);
            atfxYdfxYzjlMapper.mergeYzjl(m);
        } catch (Exception e) {
            logger.error("疑点分析阈值记录保存失败, uuid={}, businessType={}",
                    dto == null ? null : dto.getUuid(), bt, e);
        }
    }

    /** 仅序列化分析相关参数（排除分页/操作人等易变字段），用于 PARAM_JSON 与 PARAM_HASH */
    private String buildParamJson(AtfxYdfxDTO dto) {
        Map<String, Object> p = new LinkedHashMap<>();
        p.put("dateStart", dto.getDateStart());
        p.put("dateEnd", dto.getDateEnd());
        p.put("threshold", dto.getThreshold());
        p.put("deviationThreshold", dto.getDeviationThreshold());
        p.put("amountThreshold", dto.getAmountThreshold());
        p.put("splitThreshold", dto.getSplitThreshold());
        p.put("fourSameThreshold", dto.getFourSameThreshold());
        p.put("diffThreshold", dto.getDiffThreshold());
        p.put("supplierThreshold", dto.getSupplierThreshold());
        p.put("dayThreshold", dto.getDayThreshold());
        p.put("outProvinceThreshold", dto.getOutProvinceThreshold());
        p.put("growthThreshold", dto.getGrowthThreshold());
        p.put("ratioThreshold", dto.getRatioThreshold());
        p.put("termThreshold", dto.getTermThreshold());
        p.put("elasticThreshold", dto.getElasticThreshold());
        p.put("dataType", dto.getDataType());
        p.put("selectedCodes", dto.getSelectedCodes());
        return PARAM_GSON.toJson(p);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<AtfxYdfxYzjlVO> getLastParams(AtfxYdfxDTO dto) {
        if(StringUtils.isEmpty(dto.getUuid())){
            throw new BusinessException("UUID不能为空");
        }
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());
        return atfxYdfxYzjlMapper.selectByUuid(dto.getUuid());
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<?> trczCategory(AtfxYdfxDTO dto) {
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(), dto.getOrderSql());
        String djxh = model.getDjxh();
        String dt = dto.getDataType();
        if ("2".equals(dt)) {
            return tlAtfxYdfxMapper.queryTrczNxCategory(djxh, dto.getDateStart(), dto.getDateEnd());
        } else if ("3".equals(dt)) {
            return tlAtfxYdfxMapper.queryTrczTrCategory(djxh, dto.getDateStart(), dto.getDateEnd());
        }
        return tlAtfxYdfxMapper.queryTrczWxCategory(djxh, dto.getDateStart(), dto.getDateEnd());
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<?> trczDetail(AtfxYdfxDTO dto) {
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize(), dto.getOrderSql());
        String djxh = model.getDjxh();
        String dt = dto.getDataType();
        if ("2".equals(dt)) {
            return tlAtfxYdfxMapper.queryTrczNxDetail(djxh, dto.getDateStart(), dto.getDateEnd(), dto.getSelectedCodes());
        } else if ("3".equals(dt)) {
            return tlAtfxYdfxMapper.queryTrczTrDetail(djxh, dto.getDateStart(), dto.getDateEnd(), dto.getSelectedCodes());
        }
        return tlAtfxYdfxMapper.queryTrczWxDetail(djxh, dto.getDateStart(), dto.getDateEnd(), dto.getSelectedCodes());
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public AtfxGlsjDataTzModel getYdfxQyjbxx(AtfxYdfxDTO dto) {
        // 疑点分析-台账鉴权公共方法：bzdHc 与 ydhcqk 均先调本方法取 model，再调对应统计方法（分属不同数据源，Controller 顺序调用）
        if (StringUtils.isEmpty(dto.getUuid())) {
            throw new BusinessException("UUID不能为空");
        }
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        this.checkForQyjbxxMeta(model, dto.getCzryDm());
        return model;
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public AtfxBzdHcVO buildBzdHcVO(AtfxGlsjDataTzModel model) {
        AtfxBzdHcVO vo = new AtfxBzdHcVO();
        String nsrsbh = model.getNsrsbh();

        // 1.是否开通数字化备案单证：未开通则后续统计不查询，其余标识保持 null
        String ktsj = edocBzdMapper.selectKtsj(nsrsbh);
        vo.setOpened(ktsj != null);
        vo.setKtsj(ktsj);
        boolean taizhou = model.getQySwjgDm() != null && model.getQySwjgDm().startsWith(TAIZHOU_SWJG_PREFIX);
        vo.setTaizhouQy(taizhou);
        if (ktsj == null) {
            return vo;
        }

        // 2.备案任务下发及完成统计
        BzdBaTaskVO baTask = edocBzdMapper.selectBaTask(nsrsbh);
        boolean hasBaTask = baTask != null && baTask.getXfPcs() != null && baTask.getXfPcs() > 0;
        vo.setHasBaTask(hasBaTask);
        vo.setBaTask(hasBaTask ? baTask : null);

        // 3.日常审单核查统计
        BzdHcStatVO rcHc = edocBzdMapper.selectRcHc(nsrsbh);
        boolean hasRcHc = rcHc != null && rcHc.getHcYwbs() != null && rcHc.getHcYwbs() > 0;
        vo.setHasRcHc(hasRcHc);
        vo.setRcHc(hasRcHc ? rcHc : null);

        // 4.年度审单核查统计
        BzdHcStatVO ndHc = edocBzdMapper.selectNdHc(nsrsbh);
        boolean hasNdHc = ndHc != null && ndHc.getHcYwbs() != null && ndHc.getHcYwbs() > 0;
        vo.setHasNdHc(hasNdHc);
        vo.setNdHc(hasNdHc ? ndHc : null);

        // 5.问题业务判定：日常+年度问题笔数合计>0 且税务机关为台州市所属才触发AI审单
        long wtYwbs = (hasRcHc && rcHc.getWtYwbs() != null ? rcHc.getWtYwbs() : 0L)
                + (hasNdHc && ndHc.getWtYwbs() != null ? ndHc.getWtYwbs() : 0L);
        vo.setHasWtYw(wtYwbs > 0);
        boolean needAi = wtYwbs > 0 && taizhou;
        vo.setNeedAiReview(needAi);
        if (needAi) {
            vo.setAiSdhc(this.invokeAiSdhc(nsrsbh, rcHc, ndHc));
        }
        return vo;
    }

    /**
     * AI审单结果获取：实现方案未定，预留方法入口，当前恒返回 null
     * TODO 待AI审单方案确定后接入（可参考 BizjyService 的 triggerAiCompare/getAiReviewBundle）
     */
    private Object invokeAiSdhc(String nsrsbh, BzdHcStatVO rcHc, BzdHcStatVO ndHc) {
        return null;
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JSXT)
    public AtfxYdhcVO buildYdhcVO(AtfxGlsjDataTzModel model) {
        // 异地核查疑点相关表位于 hx_ckts，走 JSXT 数据源；台账鉴权取 djxh 已在 getYdfxQyjbxx(TLTSSH) 完成，两步须由 Controller 独立调用（同类自调注解不生效）
        AtfxYdhcVO vo = new AtfxYdhcVO();
        String djxh = model.getDjxh();

        // 1.触发异地核查疑点批次数（聚合恒有一行，未触发为 0）
        Long ydhcPcs = tlAtfxYdfxMapper.selectYdhcPcs(djxh);
        boolean hasYdhc = ydhcPcs != null && ydhcPcs > 0;
        vo.setHasYdhc(hasYdhc);
        vo.setYdhcPcs(ydhcPcs == null ? 0L : ydhcPcs);
        if (!hasYdhc) {
            // 未触发：前端展示"该出口企业尚未触发异地核查疑点。"，不再查询供货企业明细
            return vo;
        }

        // 2.涉及供货企业具体情况
        vo.setQyList(tlAtfxYdfxMapper.selectYdhcQyList(djxh));
        return vo;
    }

    private void setExcelExportHeader(HttpServletResponse response, String fileName) {
        response.setContentType("APPLICATION/OCTET-STREAM");
        response.setHeader("Content-Disposition", "attachment; filename="
                +fileName + ".xlsx");
    }

    private void checkForQyjbxxMeta(AtfxGlsjDataTzModel model, String czryDm) {
        //存在性校验
        if (null ==  model) {
            throw new BusinessException("数据不存在");
        }

        //状态校验
        if (!AtfxGlsjDataTzTzztEnum.CK_LIST.contains(model.getTzzt())) {
            throw new BusinessException("当前数据状态不允许查看");
        }

        //通用校验
        SysUser user = new SysUser();
        user.setCzryDm(czryDm);
        String ckFlag = atfxGlsjAuthService.atfxtzAuthCk(model, user);
        if (!Objects.equals(YesOrNoStrEnum.是.getCode(),ckFlag)) {
            throw new BusinessException("当前数据不允许查看");
        }

    }
}
