package com.tl.bjts.swgl.dzba.model.vo.tsgz;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;

/**
 * @描述: 数字化单证备案-基础信息
 * @作者: likun
 * @时间: 2021/6/30 11:46
 */
public class SzhJcxx {
    private Integer djhs; //企业登记总户数
    private Integer cntYb; //累计已备案批次
    private BigDecimal tseYb; //退免税额
    private Integer cntZb; //在备批次
    private BigDecimal tseZb; //在备退税额

    private Integer ckqyhs; //出口企业户数
    private BigDecimal tseBnlj;//本年累计退（免）税额

    /**
     * 以下用于查询数据库中返回
     */
    @JsonIgnore
    private BigDecimal tstkBnlj; //本年实际累计办理的退税退库数
    @JsonIgnore
    private BigDecimal mdtkBnlj; //本年实际累计办理的免抵调库数

    public Integer getDjhs() {
        return djhs;
    }

    public void setDjhs(Integer djhs) {
        this.djhs = djhs;
    }

    public Integer getCntYb() {
        return cntYb;
    }

    public void setCntYb(Integer cntYb) {
        this.cntYb = cntYb;
    }

    public BigDecimal getTseYb() {
        return tseYb;
    }

    public void setTseYb(BigDecimal tseYb) {
        this.tseYb = tseYb;
    }

    public Integer getCntZb() {
        return cntZb;
    }

    public void setCntZb(Integer cntZb) {
        this.cntZb = cntZb;
    }

    public BigDecimal getTseZb() {
        return tseZb;
    }

    public void setTseZb(BigDecimal tseZb) {
        this.tseZb = tseZb;
    }

    public Integer getCkqyhs() {
        return ckqyhs;
    }

    public void setCkqyhs(Integer ckqyhs) {
        this.ckqyhs = ckqyhs;
    }

    public BigDecimal getTseBnlj() {
        return tseBnlj;
    }

    public void setTseBnlj(BigDecimal tseBnlj) {
        this.tseBnlj = tseBnlj;
    }

    public BigDecimal getTstkBnlj() {
        return tstkBnlj;
    }

    public void setTstkBnlj(BigDecimal tstkBnlj) {
        this.tstkBnlj = tstkBnlj;
    }

    public BigDecimal getMdtkBnlj() {
        return mdtkBnlj;
    }

    public void setMdtkBnlj(BigDecimal mdtkBnlj) {
        this.mdtkBnlj = mdtkBnlj;
    }
}
