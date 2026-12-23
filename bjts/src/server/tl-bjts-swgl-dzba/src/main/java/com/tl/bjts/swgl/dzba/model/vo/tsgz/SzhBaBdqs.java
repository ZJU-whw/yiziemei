package com.tl.bjts.swgl.dzba.model.vo.tsgz;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;

/**
 * @描述: 数字化单证备案-备案变动趋势
 * @作者: likun
 * @时间: 2021/6/30 14:29
 */
public class SzhBaBdqs {
    /**
     * 以下用于接口返回
     */
    private Integer xh; // 序号
    private Integer cntDy; // 当月批次数
    private BigDecimal tseDy; //当月退免税额
    private Integer cntLj; //累计批次数
    private BigDecimal tseLj; //累计退免税额
    private String ny;//年月

    /**
     * 以下用于查询数据库中返回
     */
    @JsonIgnore
    private Integer cnt;
    @JsonIgnore
    private BigDecimal tse;

    public Integer getXh() {
        return xh;
    }

    public void setXh(Integer xh) {
        this.xh = xh;
    }

    public Integer getCntDy() {
        return cntDy;
    }

    public void setCntDy(Integer cntDy) {
        this.cntDy = cntDy;
    }

    public BigDecimal getTseDy() {
        return tseDy;
    }

    public void setTseDy(BigDecimal tseDy) {
        this.tseDy = tseDy;
    }

    public Integer getCntLj() {
        return cntLj;
    }

    public void setCntLj(Integer cntLj) {
        this.cntLj = cntLj;
    }

    public BigDecimal getTseLj() {
        return tseLj;
    }

    public void setTseLj(BigDecimal tseLj) {
        this.tseLj = tseLj;
    }

    public Integer getCnt() {
        return cnt;
    }

    public void setCnt(Integer cnt) {
        this.cnt = cnt;
    }

    public BigDecimal getTse() {
        return tse;
    }

    public void setTse(BigDecimal tse) {
        this.tse = tse;
    }

    public String getNy() {
        return ny;
    }

    public void setNy(String ny) {
        this.ny = ny;
    }
}
