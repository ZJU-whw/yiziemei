package com.tl.bjts.swgl.dzba.model.vo.stat;

import java.math.BigDecimal;

/**
 * @描述: 备案信息vo对象，包含退免税额、业务笔数
 * @作者: likun
 * @时间: 2022/3/3 18:24
 */
public class StatRecordInfoVO {
    private BigDecimal baWcse; // 备案完成税额
    private BigDecimal baRwse; // 备案任务税额
    private Integer baCkyws; // 备案出口业务总笔数
    private Integer baWcyws; // 备案完成业务数
    private Integer dzfs; // 单证份数
    private Integer baRwpcs; // 备案任务批次数
    private Integer baWcpcs; // 备案完成批次数

    public Integer getBaCkyws() {
        return baCkyws;
    }

    public void setBaCkyws(Integer baCkyws) {
        this.baCkyws = baCkyws;
    }

    public BigDecimal getBaWcse() {
        return baWcse;
    }

    public void setBaWcse(BigDecimal baWcse) {
        this.baWcse = baWcse;
    }

    public BigDecimal getBaRwse() {
        return baRwse;
    }

    public void setBaRwse(BigDecimal baRwse) {
        this.baRwse = baRwse;
    }

    public Integer getDzfs() {
        return dzfs;
    }

    public void setDzfs(Integer dzfs) {
        this.dzfs = dzfs;
    }

    public Integer getBaWcyws() {
        return baWcyws;
    }

    public void setBaWcyws(Integer baWcyws) {
        this.baWcyws = baWcyws;
    }

    public Integer getBaRwpcs() {
        return baRwpcs;
    }

    public void setBaRwpcs(Integer baRwpcs) {
        this.baRwpcs = baRwpcs;
    }

    public Integer getBaWcpcs() {
        return baWcpcs;
    }

    public void setBaWcpcs(Integer baWcpcs) {
        this.baWcpcs = baWcpcs;
    }
}
