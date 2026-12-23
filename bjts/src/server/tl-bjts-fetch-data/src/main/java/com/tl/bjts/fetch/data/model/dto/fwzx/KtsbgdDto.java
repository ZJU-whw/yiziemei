package com.tl.bjts.fetch.data.model.dto.fwzx;

import java.util.Date;

/**
 * 说明：可退税报关单请求个体
 * 作者：李坤
 * 时间：1/9/19
 */
public class KtsbgdDto {
    private String nsrdzdah;//纳税人电子档案号
    private int period;//获取数据的周期（天数）
    private String nsrsbh;
    private String djxh;//等级序号
    private String transno;//流水号
    private Date timeF; //查询可退税报关单的入库起始时间

    public String getNsrdzdah() {
        return nsrdzdah;
    }

    public void setNsrdzdah(String nsrdzdah) {
        this.nsrdzdah = nsrdzdah;
    }

    public int getPeriod() {
        return period;
    }

    public void setPeriod(int period) {
        this.period = period;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getTransno() {
        return transno;
    }

    public void setTransno(String transno) {
        this.transno = transno;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public Date getTimeF() {
        return timeF;
    }

    public void setTimeF(Date timeF) {
        this.timeF = timeF;
    }
}
