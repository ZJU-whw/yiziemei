package com.tl.bjts.swgl.cxfw.model.dto.atfx;

import com.tl.common.ext.model.BaseListDTO;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @description 案头分析疑点分析参数传输对象
 * @author: Mamf
 * @date: 2025/12/15 11:27
 */
public class AtfxYdfxDTO extends BaseListDTO {

    private String uuid;
    /**
     * 税务机关代码
     */
    private String czrySwjgDm;

    /**
     * 操作人员代码
     */
    private String czryDm;

    /**
     * 日期开始
     */
    private Date dateStart;

    /**
     * 日期结束
     */
    private Date dateEnd;

    private BigDecimal threshold;

    /**
     * 偏差阈值下限（非必填，默认0.6）
     */
    private BigDecimal deviationThreshold;

    /**
     * 美元离岸价阈值下限（非必填，默认50000）
     */
    private BigDecimal amountThreshold;

    /**
     * 分单报关阈值下限（非必填，默认2）
     */
    private Integer splitThreshold;

    /**
     * 四同报关单数量阈值下限（非必填，默认5）
     */
    private Integer fourSameThreshold;

    /**
     * 重量单价与全省平均单价偏差阈值
     * 或 目的国出口额大于收汇额的偏差阈值
     */
    private Double diffThreshold;


    /**
     * 供应商个数阈值下限（非必填，默认3）
     */
    private Integer supplierThreshold;

    /**
     * 出口与进货发票日期差阈值下限（非必填，默认100天）
     */
    private Integer dayThreshold;

    /**
     * 省外供货占比阈值下限（非必填，默认50.0）
     */
    private Double outProvinceThreshold;

    /**
     * 环比增长阈值下限（非必填，默认1.0，对应100%）
     */
    private Double growthThreshold;

    /**
     * 新办类供货企业供货金额占比阈值下限（非必填，默认0.1）
     */
    private Double ratioThreshold;

    /**
     * 新办类供货企业认定期限阈值上限（非必填，默认12）
     */
    private Integer termThreshold;

    /**
     * 能耗与销售变动弹性系数阈值（非必填，默认0.7）
     */
    private Double elasticThreshold;

    private String businessType;

    /**
     * 投入产出情况-数据类型：1外销 2内销 3投入
     */
    private String dataType;

    /**
     * 投入产出情况-商品明细分析勾选的范围值
     * （外销=商品编码前4位；内销/投入=税收分类简称）。为空表示统计全部
     */
    private List<String> selectedCodes;

    public String getDataType() {
        return this.dataType;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }

    public List<String> getSelectedCodes() {
        return this.selectedCodes;
    }

    public void setSelectedCodes(List<String> selectedCodes) {
        this.selectedCodes = selectedCodes;
    }

    public String getCzrySwjgDm() {
        return this.czrySwjgDm;

    }

    public void setCzrySwjgDm(String czrySwjgDm) {
        this.czrySwjgDm = czrySwjgDm;
    }

    public String getBusinessType() {
        return this.businessType;

    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType;
    }

    public Double getElasticThreshold() {
        return this.elasticThreshold;

    }

    public void setElasticThreshold(Double elasticThreshold) {
        this.elasticThreshold = elasticThreshold;
    }

    public Double getRatioThreshold() {
        return this.ratioThreshold;

    }

    public void setRatioThreshold(Double ratioThreshold) {
        this.ratioThreshold = ratioThreshold;
    }

    public Integer getTermThreshold() {
        return this.termThreshold;

    }

    public void setTermThreshold(Integer termThreshold) {
        this.termThreshold = termThreshold;
    }

    public Double getGrowthThreshold() {
        return this.growthThreshold;

    }

    public void setGrowthThreshold(Double growthThreshold) {
        this.growthThreshold = growthThreshold;
    }

    public Date getDateStart() {
        return this.dateStart;

    }

    public void setDateStart(Date dateStart) {
        this.dateStart = dateStart;
    }

    public Date getDateEnd() {
        return this.dateEnd;

    }

    public void setDateEnd(Date dateEnd) {
        this.dateEnd = dateEnd;
    }

    public Double getOutProvinceThreshold() {
        return this.outProvinceThreshold;

    }

    public void setOutProvinceThreshold(Double outProvinceThreshold) {
        this.outProvinceThreshold = outProvinceThreshold;
    }

    public Integer getDayThreshold() {
        return this.dayThreshold;

    }

    public void setDayThreshold(Integer dayThreshold) {
        this.dayThreshold = dayThreshold;
    }

    public Integer getSupplierThreshold() {
        return this.supplierThreshold;

    }

    public void setSupplierThreshold(Integer supplierThreshold) {
        this.supplierThreshold = supplierThreshold;
    }


    public Double getDiffThreshold() {
        return this.diffThreshold;

    }

    public void setDiffThreshold(Double diffThreshold) {
        this.diffThreshold = diffThreshold;
    }

    public Integer getFourSameThreshold() {
        return this.fourSameThreshold;

    }

    public void setFourSameThreshold(Integer fourSameThreshold) {
        this.fourSameThreshold = fourSameThreshold;
    }

    public Integer getSplitThreshold() {
        return this.splitThreshold;

    }

    public void setSplitThreshold(Integer splitThreshold) {
        this.splitThreshold = splitThreshold;
    }

    public BigDecimal getThreshold() {
        return this.threshold;

    }

    public void setThreshold(BigDecimal threshold) {
        this.threshold = threshold;
    }

    public String getCzryDm() {
        return this.czryDm;

    }

    public void setCzryDm(String czryDm) {
        this.czryDm = czryDm;
    }



    public String getUuid() {
        return this.uuid;

    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public BigDecimal getDeviationThreshold() {
        return this.deviationThreshold;

    }

    public void setDeviationThreshold(BigDecimal deviationThreshold) {
        this.deviationThreshold = deviationThreshold;
    }

    public BigDecimal getAmountThreshold() {
        return this.amountThreshold;

    }

    public void setAmountThreshold(BigDecimal amountThreshold) {
        this.amountThreshold = amountThreshold;
    }
}
