package com.tl.bjts.swgl.glfw.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "YWY_BAXX_JGB")
public class YwyBaxxJgb implements Serializable {

    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "DJXH")
    private BigDecimal djxh;

    @Column(name = "ZJLX")
    private String zjlx;

    @Column(name = "ZJHM")
    private String zjhm;

    @Column(name = "XM")
    private String xm;

    @Column(name = "SEX")
    private String sex;

    @Column(name = "PHONE")
    private String phone;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "GZRQ_Q")
    private Date gzrqQ;

    @Column(name = "GZRQ_Z")
    private Date gzrqZ;

    @Column(name = "CKCPFW")
    private String ckcpfw;

    @Column(name = "SFQDLDHT")
    private String sfqdldht;

    @Column(name = "SFDJSB")
    private String sfdjsb;

    @Column(name = "YWYLY")
    private String ywyly;

    @Column(name = "QTLYMS")
    private String qtlyms;

    @Column(name = "ZJ_HASH")
    private String zjHash;

    @Column(name = "ZFBZ")
    private String zfbz;

    @Column(name = "ZFSJ")
    private Date zfsj;

    @Column(name = "CR_TIME")
    private Date crTime;

    @Column(name = "UP_TIME")
    private Date upTime;

    @Column(name = "QRBZ")
    private String qrbz;

    @Column(name = "BAZT")
    private String bazt;

    @Column(name = "TJSJ")
    private Date tjsj;

    @Column(name = "BASJ")
    private Date basj;

    @Column(name = "THSJ")
    private Date thsj;

    @Column(name = "THYY")
    private String thyy;

    @Column(name = "QRR_DM")
    private String qrrDm;

    @Column(name = "QRSJ")
    private Date qrsj;

    private static final long serialVersionUID = 1L;

    /**
     * @return ID
     */
    public BigDecimal getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getDjxh() {
        return this.djxh;

    }

    public void setDjxh(BigDecimal djxh) {
        this.djxh = djxh;
    }

    /**
     * @return ZJLX
     */
    public String getZjlx() {
        return zjlx;
    }

    /**
     * @param zjlx
     */
    public void setZjlx(String zjlx) {
        this.zjlx = zjlx == null ? null : zjlx.trim();
    }

    /**
     * @return ZJHM
     */
    public String getZjhm() {
        return zjhm;
    }

    /**
     * @param zjhm
     */
    public void setZjhm(String zjhm) {
        this.zjhm = zjhm == null ? null : zjhm.trim();
    }

    /**
     * @return XM
     */
    public String getXm() {
        return xm;
    }

    /**
     * @param xm
     */
    public void setXm(String xm) {
        this.xm = xm == null ? null : xm.trim();
    }

    /**
     * @return SEX
     */
    public String getSex() {
        return sex;
    }

    /**
     * @param sex
     */
    public void setSex(String sex) {
        this.sex = sex == null ? null : sex.trim();
    }

    /**
     * @return PHONE
     */
    public String getPhone() {
        return phone;
    }

    /**
     * @param phone
     */
    public void setPhone(String phone) {
        this.phone = phone == null ? null : phone.trim();
    }

    /**
     * @return STATUS
     */
    public String getStatus() {
        return status;
    }

    /**
     * @param status
     */
    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
    }

    /**
     * @return GZRQ_Q
     */
    public Date getGzrqQ() {
        return gzrqQ;
    }

    /**
     * @param gzrqQ
     */
    public void setGzrqQ(Date gzrqQ) {
        this.gzrqQ = gzrqQ;
    }

    /**
     * @return GZRQ_Z
     */
    public Date getGzrqZ() {
        return gzrqZ;
    }

    /**
     * @param gzrqZ
     */
    public void setGzrqZ(Date gzrqZ) {
        this.gzrqZ = gzrqZ;
    }

    /**
     * @return CKCPFW
     */
    public String getCkcpfw() {
        return ckcpfw;
    }

    /**
     * @param ckcpfw
     */
    public void setCkcpfw(String ckcpfw) {
        this.ckcpfw = ckcpfw == null ? null : ckcpfw.trim();
    }

    /**
     * @return SFQDLDHT
     */
    public String getSfqdldht() {
        return sfqdldht;
    }

    /**
     * @param sfqdldht
     */
    public void setSfqdldht(String sfqdldht) {
        this.sfqdldht = sfqdldht == null ? null : sfqdldht.trim();
    }

    /**
     * @return SFDJSB
     */
    public String getSfdjsb() {
        return sfdjsb;
    }

    /**
     * @param sfdjsb
     */
    public void setSfdjsb(String sfdjsb) {
        this.sfdjsb = sfdjsb == null ? null : sfdjsb.trim();
    }

    /**
     * @return YWYLY
     */
    public String getYwyly() {
        return ywyly;
    }

    /**
     * @param ywyly
     */
    public void setYwyly(String ywyly) {
        this.ywyly = ywyly == null ? null : ywyly.trim();
    }

    /**
     * @return QTLYMS
     */
    public String getQtlyms() {
        return qtlyms;
    }

    /**
     * @param qtlyms
     */
    public void setQtlyms(String qtlyms) {
        this.qtlyms = qtlyms == null ? null : qtlyms.trim();
    }

    /**
     * @return ZJ_HASH
     */
    public String getZjHash() {
        return zjHash;
    }

    /**
     * @param zjHash
     */
    public void setZjHash(String zjHash) {
        this.zjHash = zjHash == null ? null : zjHash.trim();
    }

    /**
     * @return ZFBZ
     */
    public String getZfbz() {
        return zfbz;
    }

    /**
     * @param zfbz
     */
    public void setZfbz(String zfbz) {
        this.zfbz = zfbz == null ? null : zfbz.trim();
    }

    /**
     * @return ZFSJ
     */
    public Date getZfsj() {
        return zfsj;
    }

    /**
     * @param zfsj
     */
    public void setZfsj(Date zfsj) {
        this.zfsj = zfsj;
    }

    /**
     * @return CR_TIME
     */
    public Date getCrTime() {
        return crTime;
    }

    /**
     * @param crTime
     */
    public void setCrTime(Date crTime) {
        this.crTime = crTime;
    }

    /**
     * @return UP_TIME
     */
    public Date getUpTime() {
        return upTime;
    }

    /**
     * @param upTime
     */
    public void setUpTime(Date upTime) {
        this.upTime = upTime;
    }

    /**
     * @return QRBZ
     */
    public String getQrbz() {
        return qrbz;
    }

    /**
     * @param qrbz
     */
    public void setQrbz(String qrbz) {
        this.qrbz = qrbz == null ? null : qrbz.trim();
    }

    /**
     * @return BAZT
     */
    public String getBazt() {
        return bazt;
    }

    /**
     * @param bazt
     */
    public void setBazt(String bazt) {
        this.bazt = bazt == null ? null : bazt.trim();
    }

    /**
     * @return TJSJ
     */
    public Date getTjsj() {
        return tjsj;
    }

    /**
     * @param tjsj
     */
    public void setTjsj(Date tjsj) {
        this.tjsj = tjsj;
    }

    /**
     * @return BASJ
     */
    public Date getBasj() {
        return basj;
    }

    /**
     * @param basj
     */
    public void setBasj(Date basj) {
        this.basj = basj;
    }

    /**
     * @return THSJ
     */
    public Date getThsj() {
        return thsj;
    }

    /**
     * @param thsj
     */
    public void setThsj(Date thsj) {
        this.thsj = thsj;
    }

    /**
     * @return THYY
     */
    public String getThyy() {
        return thyy;
    }

    /**
     * @param thyy
     */
    public void setThyy(String thyy) {
        this.thyy = thyy == null ? null : thyy.trim();
    }

    /**
     * @return QRR_DM
     */
    public String getQrrDm() {
        return qrrDm;
    }

    /**
     * @param qrrDm
     */
    public void setQrrDm(String qrrDm) {
        this.qrrDm = qrrDm == null ? null : qrrDm.trim();
    }

    /**
     * @return QRSJ
     */
    public Date getQrsj() {
        return qrsj;
    }

    /**
     * @param qrsj
     */
    public void setQrsj(Date qrsj) {
        this.qrsj = qrsj;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", djxh=").append(djxh);
        sb.append(", zjlx=").append(zjlx);
        sb.append(", zjhm=").append(zjhm);
        sb.append(", xm=").append(xm);
        sb.append(", sex=").append(sex);
        sb.append(", phone=").append(phone);
        sb.append(", status=").append(status);
        sb.append(", gzrqQ=").append(gzrqQ);
        sb.append(", gzrqZ=").append(gzrqZ);
        sb.append(", ckcpfw=").append(ckcpfw);
        sb.append(", sfqdldht=").append(sfqdldht);
        sb.append(", sfdjsb=").append(sfdjsb);
        sb.append(", ywyly=").append(ywyly);
        sb.append(", qtlyms=").append(qtlyms);
        sb.append(", zjHash=").append(zjHash);
        sb.append(", zfbz=").append(zfbz);
        sb.append(", zfsj=").append(zfsj);
        sb.append(", crTime=").append(crTime);
        sb.append(", upTime=").append(upTime);
        sb.append(", qrbz=").append(qrbz);
        sb.append(", bazt=").append(bazt);
        sb.append(", tjsj=").append(tjsj);
        sb.append(", basj=").append(basj);
        sb.append(", thsj=").append(thsj);
        sb.append(", thyy=").append(thyy);
        sb.append(", qrrDm=").append(qrrDm);
        sb.append(", qrsj=").append(qrsj);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}