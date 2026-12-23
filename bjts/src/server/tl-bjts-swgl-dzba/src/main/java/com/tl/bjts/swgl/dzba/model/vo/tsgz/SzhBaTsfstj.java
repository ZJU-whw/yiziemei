package com.tl.bjts.swgl.dzba.model.vo.tsgz;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;

/**
 * @描述: 数字化单证备案-备案按退税方式统计
 * @作者: likun
 * @时间: 2021/6/30 14:27
 */
public class SzhBaTsfstj {
    /**
     * 以下用于接口返回
     */
    private Integer cntYbSc; // 已备批次数(生产)
    private BigDecimal tseYbSc; // 已备案退免税额(生产)
    private Integer cntYbWm; //已备批次数(外贸)
    private BigDecimal tseYbWm; //已备案退免税额(外贸)


    /**
     * 以下用于查询数据库中返回
     */
    @JsonIgnore
    private String tsjsfsDm;
    @JsonIgnore
    private Integer cnt;
    @JsonIgnore
    private BigDecimal tse;

    public Integer getCntYbSc() {
        return cntYbSc;
    }

    public void setCntYbSc(Integer cntYbSc) {
        this.cntYbSc = cntYbSc;
    }

    public BigDecimal getTseYbSc() {
        return tseYbSc;
    }

    public void setTseYbSc(BigDecimal tseYbSc) {
        this.tseYbSc = tseYbSc;
    }

    public Integer getCntYbWm() {
        return cntYbWm;
    }

    public void setCntYbWm(Integer cntYbWm) {
        this.cntYbWm = cntYbWm;
    }

    public BigDecimal getTseYbWm() {
        return tseYbWm;
    }

    public void setTseYbWm(BigDecimal tseYbWm) {
        this.tseYbWm = tseYbWm;
    }

    public String getTsjsfsDm() {
        return tsjsfsDm;
    }

    public void setTsjsfsDm(String tsjsfsDm) {
        this.tsjsfsDm = tsjsfsDm;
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
}
