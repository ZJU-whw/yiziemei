package com.tl.bjts.fetch.data.model.vo.fwzx;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 说明：关单助手的报关单表现层对象
 * 作者：李坤
 * 时间：3/20/20
 */
public class GdzsBgdVO {
    private String hgbgdh; //报关单号
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date ckrq; //出口日期
    private String bgdflag; //报关单状态  0：待处理  1：可申报  2：已申报 3:已完成

    public String getHgbgdh() {
        return hgbgdh;
    }

    public void setHgbgdh(String hgbgdh) {
        this.hgbgdh = hgbgdh;
    }

    public Date getCkrq() {
        return ckrq;
    }

    public void setCkrq(Date ckrq) {
        this.ckrq = ckrq;
    }

    public String getBgdflag() {
        return bgdflag;
    }

    public void setBgdflag(String bgdflag) {
        this.bgdflag = bgdflag;
    }

}
