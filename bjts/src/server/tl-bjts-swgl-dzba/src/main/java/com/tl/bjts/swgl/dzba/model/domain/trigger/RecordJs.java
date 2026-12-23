package com.tl.bjts.swgl.dzba.model.domain.trigger;

import java.util.Date;

/**
 * @描述: 从金三获取的数据
 * @作者: likun
 * @时间: 2021/6/4 20:14
 */
public class RecordJs {
    private String sbywzl;
    private String sssq;
    private String sbpc;
    private Date sbrq;
    private Date slrq;
    // 流程实例id
    private String lcslid;
    public String getSbywzl() {
        return sbywzl;
    }

    public void setSbywzl(String sbywzl) {
        this.sbywzl = sbywzl;
    }

    public String getSssq() {
        return sssq;
    }

    public void setSssq(String sssq) {
        this.sssq = sssq;
    }

    public String getSbpc() {
        return sbpc;
    }

    public void setSbpc(String sbpc) {
        this.sbpc = sbpc;
    }

    public Date getSbrq() {
        return sbrq;
    }

    public void setSbrq(Date sbrq) {
        this.sbrq = sbrq;
    }

    public Date getSlrq() {
        return slrq;
    }

    public void setSlrq(Date slrq) {
        this.slrq = slrq;
    }

    public String getLcslid() {
        return lcslid;
    }

    public void setLcslid(String lcslid) {
        this.lcslid = lcslid;
    }

    @Override
    public String toString() {
        return "RecordJs{" +
                "sbywzl='" + sbywzl + '\'' +
                ", sssq='" + sssq + '\'' +
                ", sbpc='" + sbpc + '\'' +
                ", sbrq=" + sbrq +
                ", slrq=" + slrq +
                ", lcslid='" + lcslid + '\'' +
                '}';
    }
}
