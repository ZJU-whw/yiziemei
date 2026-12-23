package com.tl.bjts.swgl.cxfw.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "YWRY_BA")
public class YwryBaModel implements Serializable {
    @Id
    @Column(name = "BAID")
    private BigDecimal baid;

    @Column(name = "DJXH")
    private String djxh;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "QYMC")
    private String qymc;

    @Column(name = "SWJGDM")
    private String swjgdm;

    @Column(name = "YWYXM")
    private String ywyxm;

    @Column(name = "ZJLX")
    private String zjlx;

    @Column(name = "ZJHM")
    private String zjhm;

    @Column(name = "SJHM")
    private String sjhm;

    @Column(name = "GZRQKS")
    private Date gzrqKs;

    @Column(name = "GZRQJZ")
    private Date gzrqJz;

    @Column(name = "YWYZT")
    private String ywyzt;

    @Column(name = "ZYCKCP")
    private String zyckcp;

    @Column(name = "HTQTBZ")
    private String htqtbz;

    @Column(name = "SJJFBZ")
    private String sjjfbz;

    @Column(name = "GZZFBZ")
    private String gzzfbz;

    @Column(name = "YWYLY")
    private String ywyly;

    @Column(name = "QTLYSM")
    private String qtlysm;

    @Column(name = "BAZT")
    private String bazt;

    @Column(name = "BACS")
    private Integer bacs;

    @Column(name = "CJQD")
    private String cjqd;

    @Column(name = "BASJ")
    private Date basj;

    @Column(name = "RWJZSJ")
    private Date rwjzsj;

    @Column(name = "DBTS")
    private String dbts;

    @Column(name = "QYGLLX")
    private String qygllx;

    @Column(name = "TJR")
    private String tjr;

    @Column(name = "TJ_SJ")
    private Date tjSj;

    @Column(name = "QRR")
    private String qrr;

    @Column(name = "QR_SJ")
    private Date qrSj;

    @Column(name = "HTR")
    private String htr;

    @Column(name = "HT_SJ")
    private Date htSj;

    @Column(name = "HTYY")
    private String htyy;

    @Column(name = "BZ")
    private String bz;

    @Column(name = "VERSION")
    private Integer version;

    @Column(name = "CJSJ")
    private Date cjsj;

    @Column(name = "GXSJ")
    private Date gxsj;

    private static final long serialVersionUID = 1L;

    /**
     * @return BAID
     */
    public BigDecimal getBaid() {
        return baid;
    }

    /**
     * @param baid
     */
    public void setBaid(BigDecimal baid) {
        this.baid = baid;
    }

    /**
     * @return DJXH
     */
    public String getDjxh() {
        return djxh;
    }

    /**
     * @param djxh
     */
    public void setDjxh(String djxh) {
        this.djxh = djxh == null ? null : djxh.trim();
    }

    /**
     * @return NSRSBH
     */
    public String getNsrsbh() {
        return nsrsbh;
    }

    /**
     * @param nsrsbh
     */
    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh == null ? null : nsrsbh.trim();
    }

    /**
     * @return QYMC
     */
    public String getQymc() {
        return qymc;
    }

    /**
     * @param qymc
     */
    public void setQymc(String qymc) {
        this.qymc = qymc == null ? null : qymc.trim();
    }

    /**
     * @return SWJGDM
     */
    public String getSwjgdm() {
        return swjgdm;
    }

    /**
     * @param swjgdm
     */
    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm == null ? null : swjgdm.trim();
    }

    /**
     * @return YWYXM
     */
    public String getYwyxm() {
        return ywyxm;
    }

    /**
     * @param ywyxm
     */
    public void setYwyxm(String ywyxm) {
        this.ywyxm = ywyxm == null ? null : ywyxm.trim();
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
     * @return SJHM
     */
    public String getSjhm() {
        return sjhm;
    }

    /**
     * @param sjhm
     */
    public void setSjhm(String sjhm) {
        this.sjhm = sjhm == null ? null : sjhm.trim();
    }

    /**
     * @return GZRQKS
     */
    public Date getGzrqKs() {
        return gzrqKs;
    }

    /**
     * @param gzrqKs
     */
    public void setGzrqKs(Date gzrqKs) {
        this.gzrqKs = gzrqKs;
    }

    /**
     * @return GZRQJZ
     */
    public Date getGzrqJz() {
        return gzrqJz;
    }

    /**
     * @param gzrqJz
     */
    public void setGzrqJz(Date gzrqJz) {
        this.gzrqJz = gzrqJz;
    }

    /**
     * @return YWYZT
     */
    public String getYwyzt() {
        return ywyzt;
    }

    /**
     * @param ywyzt
     */
    public void setYwyzt(String ywyzt) {
        this.ywyzt = ywyzt == null ? null : ywyzt.trim();
    }

    /**
     * @return ZYCKCP
     */
    public String getZyckcp() {
        return zyckcp;
    }

    /**
     * @param zyckcp
     */
    public void setZyckcp(String zyckcp) {
        this.zyckcp = zyckcp == null ? null : zyckcp.trim();
    }

    /**
     * @return HTQTBZ
     */
    public String getHtqtbz() {
        return htqtbz;
    }

    /**
     * @param htqtbz
     */
    public void setHtqtbz(String htqtbz) {
        this.htqtbz = htqtbz == null ? null : htqtbz.trim();
    }

    /**
     * @return SJJFBZ
     */
    public String getSjjfbz() {
        return sjjfbz;
    }

    /**
     * @param sjjfbz
     */
    public void setSjjfbz(String sjjfbz) {
        this.sjjfbz = sjjfbz == null ? null : sjjfbz.trim();
    }

    /**
     * @return GZZFBZ
     */
    public String getGzzfbz() {
        return gzzfbz;
    }

    /**
     * @param gzzfbz
     */
    public void setGzzfbz(String gzzfbz) {
        this.gzzfbz = gzzfbz == null ? null : gzzfbz.trim();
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
     * @return QTLYSM
     */
    public String getQtlysm() {
        return qtlysm;
    }

    /**
     * @param qtlysm
     */
    public void setQtlysm(String qtlysm) {
        this.qtlysm = qtlysm == null ? null : qtlysm.trim();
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
     * @return BACS
     */
    public Integer getBacs() {
        return bacs;
    }

    /**
     * @param bacs
     */
    public void setBacs(Integer bacs) {
        this.bacs = bacs;
    }

    /**
     * @return CJQD
     */
    public String getCjqd() {
        return cjqd;
    }

    /**
     * @param cjqd
     */
    public void setCjqd(String cjqd) {
        this.cjqd = cjqd == null ? null : cjqd.trim();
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
     * @return RWJZSJ
     */
    public Date getRwjzsj() {
        return rwjzsj;
    }

    /**
     * @param rwjzsj
     */
    public void setRwjzsj(Date rwjzsj) {
        this.rwjzsj = rwjzsj;
    }

    /**
     * @return DBTS
     */
    public String getDbts() {
        return dbts;
    }

    /**
     * @param dbts
     */
    public void setDbts(String dbts) {
        this.dbts = dbts == null ? null : dbts.trim();
    }

    /**
     * @return QYGLLX
     */
    public String getQygllx() {
        return qygllx;
    }

    /**
     * @param qygllx
     */
    public void setQygllx(String qygllx) {
        this.qygllx = qygllx == null ? null : qygllx.trim();
    }

    /**
     * @return TJR
     */
    public String getTjr() {
        return tjr;
    }

    /**
     * @param tjr
     */
    public void setTjr(String tjr) {
        this.tjr = tjr == null ? null : tjr.trim();
    }

    /**
     * @return TJ_SJ
     */
    public Date getTjSj() {
        return tjSj;
    }

    /**
     * @param tjSj
     */
    public void setTjSj(Date tjSj) {
        this.tjSj = tjSj;
    }

    /**
     * @return QRR
     */
    public String getQrr() {
        return qrr;
    }

    /**
     * @param qrr
     */
    public void setQrr(String qrr) {
        this.qrr = qrr == null ? null : qrr.trim();
    }

    /**
     * @return QR_SJ
     */
    public Date getQrSj() {
        return qrSj;
    }

    /**
     * @param qrSj
     */
    public void setQrSj(Date qrSj) {
        this.qrSj = qrSj;
    }

    /**
     * @return HTR
     */
    public String getHtr() {
        return htr;
    }

    /**
     * @param htr
     */
    public void setHtr(String htr) {
        this.htr = htr == null ? null : htr.trim();
    }

    /**
     * @return HT_SJ
     */
    public Date getHtSj() {
        return htSj;
    }

    /**
     * @param htSj
     */
    public void setHtSj(Date htSj) {
        this.htSj = htSj;
    }

    /**
     * @return HTYY
     */
    public String getHtyy() {
        return htyy;
    }

    /**
     * @param htyy
     */
    public void setHtyy(String htyy) {
        this.htyy = htyy == null ? null : htyy.trim();
    }

    /**
     * @return BZ
     */
    public String getBz() {
        return bz;
    }

    /**
     * @param bz
     */
    public void setBz(String bz) {
        this.bz = bz == null ? null : bz.trim();
    }

    /**
     * @return VERSION
     */
    public Integer getVersion() {
        return version;
    }

    /**
     * @param version
     */
    public void setVersion(Integer version) {
        this.version = version;
    }

    /**
     * @return CJSJ
     */
    public Date getCjsj() {
        return cjsj;
    }

    /**
     * @param cjsj
     */
    public void setCjsj(Date cjsj) {
        this.cjsj = cjsj;
    }

    /**
     * @return GXSJ
     */
    public Date getGxsj() {
        return gxsj;
    }

    /**
     * @param gxsj
     */
    public void setGxsj(Date gxsj) {
        this.gxsj = gxsj;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", baid=").append(baid);
        sb.append(", djxh=").append(djxh);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", qymc=").append(qymc);
        sb.append(", swjgdm=").append(swjgdm);
        sb.append(", ywyxm=").append(ywyxm);
        sb.append(", zjlx=").append(zjlx);
        sb.append(", zjhm=").append(zjhm);
        sb.append(", sjhm=").append(sjhm);
        sb.append(", gzrqKs=").append(gzrqKs);
        sb.append(", gzrqJz=").append(gzrqJz);
        sb.append(", ywyzt=").append(ywyzt);
        sb.append(", zyckcp=").append(zyckcp);
        sb.append(", htqtbz=").append(htqtbz);
        sb.append(", sjjfbz=").append(sjjfbz);
        sb.append(", gzzfbz=").append(gzzfbz);
        sb.append(", ywyly=").append(ywyly);
        sb.append(", qtlysm=").append(qtlysm);
        sb.append(", bazt=").append(bazt);
        sb.append(", bacs=").append(bacs);
        sb.append(", cjqd=").append(cjqd);
        sb.append(", basj=").append(basj);
        sb.append(", rwjzsj=").append(rwjzsj);
        sb.append(", dbts=").append(dbts);
        sb.append(", qygllx=").append(qygllx);
        sb.append(", tjr=").append(tjr);
        sb.append(", tjSj=").append(tjSj);
        sb.append(", qrr=").append(qrr);
        sb.append(", qrSj=").append(qrSj);
        sb.append(", htr=").append(htr);
        sb.append(", htSj=").append(htSj);
        sb.append(", htyy=").append(htyy);
        sb.append(", bz=").append(bz);
        sb.append(", version=").append(version);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", gxsj=").append(gxsj);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}