package com.tl.bjts.swgl.dzba.model.dto.tseyc;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @Author whg
 * @create 2024/5/10 10:03
 * @description：
 */
public class SaveTseYcDTO {

    /**
     * 纳税人电子档案号
     */
    private Long nsrdzdah;

    /**
     * 统计年度
     */
    private String tjnd;

    /**
     * 统计月份
     */
    private String tjyf;

    /**
     * 预测退税额
     */
    private BigDecimal ycTse;

    /**
     * 预测免抵额
     */
    private BigDecimal ycMde;

    /**
     * 备注
     */
    private String note;

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 当前时间
     */
    private Date currTime;

    public Long getNsrdzdah() {
        return nsrdzdah;
    }

    public void setNsrdzdah(Long nsrdzdah) {
        this.nsrdzdah = nsrdzdah;
    }

    public String getTjnd() {
        return tjnd;
    }

    public void setTjnd(String tjnd) {
        this.tjnd = tjnd;
    }

    public String getTjyf() {
        return tjyf;
    }

    public void setTjyf(String tjyf) {
        this.tjyf = tjyf;
    }

    public BigDecimal getYcTse() {
        return ycTse;
    }

    public void setYcTse(BigDecimal ycTse) {
        this.ycTse = ycTse;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getCurrTime() {
        return currTime;
    }

    public void setCurrTime(Date currTime) {
        this.currTime = currTime;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public BigDecimal getYcMde() {
        return ycMde;
    }

    public void setYcMde(BigDecimal ycMde) {
        this.ycMde = ycMde;
    }
}
