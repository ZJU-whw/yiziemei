package com.tl.bjts.swgl.glfw.model.dto;

import com.tl.common.ext.model.BaseListDTO;

import java.util.Date;

public class TktzsqdDTO extends BaseListDTO {
    private String swjg_dm;
    private String qylx_dm;
    private String flglcd;
    private String sbywbdm;
    private String no;
    private String spr;
    private String scr;
    private Date thsrqq; //通知书日期起
    private Date thsrqz; //通知书日期止
    private String qybs; //企业标识
    private String zfbz;

    private String qdbz; //清单标志
    private String qdno; //清单编号
    private Date qd_dateq; //清单生成日期起
    private Date qd_datez; //清单生成日期止

    private String queryType;//查询方式，1：清单查询中的查询， 2：清单生成中的查询
    private String yjflag;//清单操作类型，0：可生成 1：暂缓生成

    public String getZfbz() {
        return zfbz;
    }

    public void setZfbz(String zfbz) {
        this.zfbz = zfbz;
    }

    public String getQueryType() {
        return queryType;
    }

    public void setQueryType(String queryType) {
        this.queryType = queryType;
    }

    public String getSwjg_dm() {
        return swjg_dm;
    }

    public void setSwjg_dm(String swjg_dm) {
        this.swjg_dm = swjg_dm;
    }

    public String getQylx_dm() {
        return qylx_dm;
    }

    public void setQylx_dm(String qylx_dm) {
        this.qylx_dm = qylx_dm;
    }

    public String getFlglcd() {
        return flglcd;
    }

    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd;
    }

    public String getSbywbdm() {
        return sbywbdm;
    }

    public void setSbywbdm(String sbywbdm) {
        this.sbywbdm = sbywbdm;
    }

    public String getNo() {
        return no;
    }

    public void setNo(String no) {
        this.no = no;
    }

    public String getSpr() {
        return spr;
    }

    public void setSpr(String spr) {
        this.spr = spr;
    }

    public String getScr() {
        return scr;
    }

    public void setScr(String scr) {
        this.scr = scr;
    }


    public String getQybs() {
        return qybs;
    }

    public void setQybs(String qybs) {
        this.qybs = qybs;
    }

    public String getQdbz() {
        return qdbz;
    }

    public void setQdbz(String qdbz) {
        this.qdbz = qdbz;
    }

    public String getQdno() {
        return qdno;
    }

    public void setQdno(String qdno) {
        this.qdno = qdno;
    }

    public Date getQd_dateq() {
        return qd_dateq;
    }

    public void setQd_dateq(Date qd_dateq) {
        this.qd_dateq = qd_dateq;
    }

    public Date getQd_datez() {
        return qd_datez;
    }

    public void setQd_datez(Date qd_datez) {
        this.qd_datez = qd_datez;
    }

    public String getYjflag() {
        return yjflag;
    }

    public void setYjflag(String yjflag) {
        this.yjflag = yjflag;
    }

    public Date getThsrqq() {
        return thsrqq;
    }

    public void setThsrqq(Date thsrqq) {
        this.thsrqq = thsrqq;
    }

    public Date getThsrqz() {
        return thsrqz;
    }

    public void setThsrqz(Date thsrqz) {
        this.thsrqz = thsrqz;
    }
}
