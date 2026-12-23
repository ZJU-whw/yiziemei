package com.tl.bjts.swgl.dzba.model.bo;

import java.util.Date;

/**
 * @author : likun
 * @description : 金三中出口退税业务办理信息业务对象
 * @date : 2024/7/9 15:21
 */
public class CktsTyYwblxxBO {
    // 登记序号
    private String djxh;
    // 流程税务事项代码
    private String lcswsxDm;
    // 所属期
    private String ssq;
    // 申报批次
    private String sbpc;
    // 作废标志
    private String zfbz;
    // 作废日期
    private Date zfrq;
    // 申报业务种类
    private String sbywzl;
    // 流程启动时间
    private Date qdsj;
    // 流程受理id
    private String lcslid;
    // 申报年月批次 例如202410-001
    private String sbnypc;
    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getLcswsxDm() {
        return lcswsxDm;
    }

    public void setLcswsxDm(String lcswsxDm) {
        this.lcswsxDm = lcswsxDm;
    }

    public String getSsq() {
        return ssq;
    }

    public void setSsq(String ssq) {
        this.ssq = ssq;
    }

    public String getSbpc() {
        return sbpc;
    }

    public void setSbpc(String sbpc) {
        this.sbpc = sbpc;
    }

    public String getZfbz() {
        return zfbz;
    }

    public void setZfbz(String zfbz) {
        this.zfbz = zfbz;
    }

    public Date getZfrq() {
        return zfrq;
    }

    public void setZfrq(Date zfrq) {
        this.zfrq = zfrq;
    }

    public String getSbywzl() {
        return sbywzl;
    }

    public void setSbywzl(String sbywzl) {
        this.sbywzl = sbywzl;
    }

    public Date getQdsj() {
        return qdsj;
    }

    public void setQdsj(Date qdsj) {
        this.qdsj = qdsj;
    }

    public String getLcslid() {
        return lcslid;
    }

    public void setLcslid(String lcslid) {
        this.lcslid = lcslid;
    }

    public String getSbnypc() {
        return sbnypc;
    }

    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc;
    }

    @Override
    public String toString() {
        return "CktsTyYwblxxBO{" +
                "djxh='" + djxh + '\'' +
                ", lcswsxDm='" + lcswsxDm + '\'' +
                ", ssq='" + ssq + '\'' +
                ", sbpc='" + sbpc + '\'' +
                ", zfbz='" + zfbz + '\'' +
                ", zfrq=" + zfrq +
                ", sbywzl='" + sbywzl + '\'' +
                ", qdsj=" + qdsj +
                ", lcslid='" + lcslid + '\'' +
                ", sbnypc='" + sbnypc + '\'' +
                '}';
    }
}
