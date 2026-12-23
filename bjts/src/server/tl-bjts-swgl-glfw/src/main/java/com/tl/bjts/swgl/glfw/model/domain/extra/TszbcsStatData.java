package com.tl.bjts.swgl.glfw.model.domain.extra;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 描述:退税指标测算统计数据
 * 作者 likun
 * 时间 2020-06-05 12:37
 */
public class TszbcsStatData {
    private Long id;
    private BigDecimal jdtjKsbcke; //可申报出口额
    private BigDecimal jdtjSbcke; //申报出口额
    private BigDecimal jdtjMde; //申报免抵额
    private BigDecimal jdtjTse; //申报退税额
    private String jdtjFlag; //统计标志
    private String note; //备注
    private Date jdtjTime; //统计时间

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getJdtjKsbcke() {
        return jdtjKsbcke;
    }

    public void setJdtjKsbcke(BigDecimal jdtjKsbcke) {
        this.jdtjKsbcke = jdtjKsbcke;
    }

    public BigDecimal getJdtjSbcke() {
        return jdtjSbcke;
    }

    public void setJdtjSbcke(BigDecimal jdtjSbcke) {
        this.jdtjSbcke = jdtjSbcke;
    }

    public BigDecimal getJdtjMde() {
        return jdtjMde;
    }

    public void setJdtjMde(BigDecimal jdtjMde) {
        this.jdtjMde = jdtjMde;
    }

    public BigDecimal getJdtjTse() {
        return jdtjTse;
    }

    public void setJdtjTse(BigDecimal jdtjTse) {
        this.jdtjTse = jdtjTse;
    }

    public String getJdtjFlag() {
        return jdtjFlag;
    }

    public void setJdtjFlag(String jdtjFlag) {
        this.jdtjFlag = jdtjFlag;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public Date getJdtjTime() {
        return jdtjTime;
    }

    public void setJdtjTime(Date jdtjTime) {
        this.jdtjTime = jdtjTime;
    }
}
