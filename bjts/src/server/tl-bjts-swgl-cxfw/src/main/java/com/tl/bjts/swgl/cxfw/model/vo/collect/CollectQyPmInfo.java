package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/7 10:51
 * @description：子屏-退免税办理情况-企业排名
 */
public class CollectQyPmInfo {

    /**
     * 税务机关代码
     */
    @ExcelSetting(colTitleName = "税务机关代码",isFirst = true)
    private String swjgDm;
    /**
     * 地区
     */
    @ExcelSetting(colTitleName = "地区")
    private String area;
    /**
     * 登记序号
     */
    @ExcelSetting(colTitleName = "登记序号")
    private String djxh;
    /**
     * 纳税人名称
     */
    @ExcelSetting(colTitleName = "纳税人名称")
    private String nsrmc;
    /**
     * 纳税人识别号
     */
    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh;
    /**
     * 本年退税额
     */
    @ExcelSetting(colTitleName = "本年退税额")
    private BigDecimal bntse;
    /**
     * 本年免抵额
     */
    @ExcelSetting(colTitleName = "本年免抵额")
    private BigDecimal bnmde;
    /**
     * 本年返纳额
     */
    @ExcelSetting(colTitleName = "本年返纳额")
    private BigDecimal bnfne;
    /**
     * 上年退税额
     */
    @ExcelSetting(colTitleName = "上年退税额")
    private BigDecimal sntse;
    /**
     * 上年免抵额
     */
    @ExcelSetting(colTitleName = "上年免抵额")
    private BigDecimal snmde;
    /**
     * 上年返纳额
     */
    @ExcelSetting(colTitleName = "上年返纳额")
    private BigDecimal snfne;

    /**
     * 排名
     */
    @ExcelSetting(colTitleName = "排名")
    private Integer pm;

    public Integer getPm() {
        return pm;
    }

    public void setPm(Integer pm) {
        this.pm = pm;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public BigDecimal getBntse() {
        return bntse;
    }

    public void setBntse(BigDecimal bntse) {
        this.bntse = bntse;
    }

    public BigDecimal getBnmde() {
        return bnmde;
    }

    public void setBnmde(BigDecimal bnmde) {
        this.bnmde = bnmde;
    }

    public BigDecimal getBnfne() {
        return bnfne;
    }

    public void setBnfne(BigDecimal bnfne) {
        this.bnfne = bnfne;
    }

    public BigDecimal getSntse() {
        return sntse;
    }

    public void setSntse(BigDecimal sntse) {
        this.sntse = sntse;
    }

    public BigDecimal getSnmde() {
        return snmde;
    }

    public void setSnmde(BigDecimal snmde) {
        this.snmde = snmde;
    }

    public BigDecimal getSnfne() {
        return snfne;
    }

    public void setSnfne(BigDecimal snfne) {
        this.snfne = snfne;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }
}
