package com.tl.bjts.swgl.dzba.model.vo.interchange;


import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.Transient;
import java.util.Date;

/**
 * @描述: 物流信息VO（来自CKLLFX_DATA_BGDWL表）
 * @作者: likun
 * @时间: 2026/9/21
 */
public class WlxxVO {

    private String bgdhgbh; // 出口报关单号（18位）
    private String cph; // 车牌号
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date qyrq; // 起运日
    private String qyd; // 起运地
    private String qydXzqh; // 起运地行政企划
    private String wllx; // 运输方式
    private String wldh; // 物流单号
    private String cpysCode; // 车牌颜色代码
    private String cpysName; // 车牌颜色名称

    @Transient
    private String djxh; // 登记序号

    @Transient
    private String wlxxlyBz; // 物流信息来源标志

    @Transient
    private String wlxxlyDm; // 物流信息来源代码

    @Transient
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date sjgxsj;

    private static final long serialVersionUID = 1L;

    public String getWlxxlyDm() {
        return this.wlxxlyDm;

    }

    public void setWlxxlyDm(String wlxxlyDm) {
        this.wlxxlyDm = wlxxlyDm;
    }

    public Date getSjgxsj() {
        return this.sjgxsj;

    }

    public void setSjgxsj(Date sjgxsj) {
        this.sjgxsj = sjgxsj;
    }

    public String getDjxh() {
        return this.djxh;

    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getWlxxlyBz() {
        return this.wlxxlyBz;

    }

    public void setWlxxlyBz(String wlxxlyBz) {
        this.wlxxlyBz = wlxxlyBz;
    }

    public String getCpysName() {
        return this.cpysName;

    }

    public void setCpysName(String cpysName) {
        this.cpysName = cpysName;
    }

    public String getQydXzqh() {
        return this.qydXzqh;

    }

    public void setQydXzqh(String qydXzqh) {
        this.qydXzqh = qydXzqh;
    }

    public String getBgdhgbh() {
        return this.bgdhgbh;

    }

    public void setBgdhgbh(String bgdhgbh) {
        this.bgdhgbh = bgdhgbh;
    }

    public String getCph() {
        return this.cph;

    }

    public void setCph(String cph) {
        this.cph = cph;
    }

    public Date getQyrq() {
        return this.qyrq;

    }

    public void setQyrq(Date qyrq) {
        this.qyrq = qyrq;
    }

    public String getQyd() {
        return this.qyd;

    }

    public void setQyd(String qyd) {
        this.qyd = qyd;
    }

    public String getWllx() {
        return this.wllx;

    }

    public void setWllx(String wllx) {
        this.wllx = wllx;
    }

    public String getWldh() {
        return this.wldh;

    }

    public void setWldh(String wldh) {
        this.wldh = wldh;
    }

    public String getCpysCode() {
        return this.cpysCode;

    }

    public void setCpysCode(String cpysCode) {
        this.cpysCode = cpysCode;
    }
}
