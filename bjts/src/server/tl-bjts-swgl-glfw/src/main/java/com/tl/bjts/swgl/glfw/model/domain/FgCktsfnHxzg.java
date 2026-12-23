package com.tl.bjts.swgl.glfw.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "FG_CKTSFN_HXZG")
public class FgCktsfnHxzg implements Serializable {
    @Id
    @Column(name = "UUID")
    private String uuid;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "NSRMC")
    private String nsrmc;

    @Column(name = "YZPZXH_CKTS")
    private String yzpzxhCkts;

    @Column(name = "ZSXM_DM")
    private String zsxmDm;

    @Column(name = "SE")
    private BigDecimal se;

    @Column(name = "YZPZXH")
    private String yzpzxh;

    @Column(name = "ZSUUID")
    private String zsuuid;

    @Column(name = "JKQX")
    private Date jkqx;

    @Column(name = "SJYJSE")
    private BigDecimal sjyjse;

    @Column(name = "RKRQ")
    private Date rkrq;

    @Column(name = "RKSE")
    private BigDecimal rkse;

    @Column(name = "OP_DATE")
    private Date opDate;

    @Column(name = "SJTB_DATE")
    private Date sjtbDate;

    @Column(name = "DZJG")
    private String dzjg;

    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "SKSSQQ")
    private Date skssqq;

    @Column(name = "SKSSQZ")
    private Date skssqz;

    @Column(name = "SPUUID")
    private String spuuid;

    @Column(name = "SKSSSWJG_DM")
    private String skssswjgDm;

    @Column(name = "DJXH")
    private BigDecimal djxh;

    @Column(name = "QYHGDM")
    private String qyhgdm;

    @Column(name = "DZSPHM")
    private BigDecimal dzsphm;

    @Column(name = "DZSPMXXH")
    private Integer dzspmxxh;

    @Column(name = "SKSX_DM")
    private String sksxDm;

    @Column(name = "YSKM_DM")
    private String yskmDm;

    @Column(name = "BZ")
    private String bz;

    @Column(name = "JSYJ")
    private BigDecimal jsyj;

    @Column(name = "KJRQ")
    private Date kjrq;

    @Column(name = "SJJE")
    private BigDecimal sjje;

    @Column(name = "XGRQ")
    private Date xgrq;

    private static final long serialVersionUID = 1L;

    /**
     * @return UUID
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * @param uuid
     */
    public void setUuid(String uuid) {
        this.uuid = uuid == null ? null : uuid.trim();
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
     * @return NSRMC
     */
    public String getNsrmc() {
        return nsrmc;
    }

    /**
     * @param nsrmc
     */
    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc == null ? null : nsrmc.trim();
    }

    /**
     * @return YZPZXH_CKTS
     */
    public String getYzpzxhCkts() {
        return yzpzxhCkts;
    }

    /**
     * @param yzpzxhCkts
     */
    public void setYzpzxhCkts(String yzpzxhCkts) {
        this.yzpzxhCkts = yzpzxhCkts == null ? null : yzpzxhCkts.trim();
    }

    /**
     * @return ZSXM_DM
     */
    public String getZsxmDm() {
        return zsxmDm;
    }

    /**
     * @param zsxmDm
     */
    public void setZsxmDm(String zsxmDm) {
        this.zsxmDm = zsxmDm == null ? null : zsxmDm.trim();
    }

    /**
     * @return SE
     */
    public BigDecimal getSe() {
        return se;
    }

    /**
     * @param se
     */
    public void setSe(BigDecimal se) {
        this.se = se;
    }

    /**
     * @return YZPZXH
     */
    public String getYzpzxh() {
        return yzpzxh;
    }

    /**
     * @param yzpzxh
     */
    public void setYzpzxh(String yzpzxh) {
        this.yzpzxh = yzpzxh == null ? null : yzpzxh.trim();
    }

    /**
     * @return ZSUUID
     */
    public String getZsuuid() {
        return zsuuid;
    }

    /**
     * @param zsuuid
     */
    public void setZsuuid(String zsuuid) {
        this.zsuuid = zsuuid == null ? null : zsuuid.trim();
    }

    /**
     * @return JKQX
     */
    public Date getJkqx() {
        return jkqx;
    }

    /**
     * @param jkqx
     */
    public void setJkqx(Date jkqx) {
        this.jkqx = jkqx;
    }

    /**
     * @return SJYJSE
     */
    public BigDecimal getSjyjse() {
        return sjyjse;
    }

    /**
     * @param sjyjse
     */
    public void setSjyjse(BigDecimal sjyjse) {
        this.sjyjse = sjyjse;
    }

    /**
     * @return RKRQ
     */
    public Date getRkrq() {
        return rkrq;
    }

    /**
     * @param rkrq
     */
    public void setRkrq(Date rkrq) {
        this.rkrq = rkrq;
    }

    /**
     * @return RKSE
     */
    public BigDecimal getRkse() {
        return rkse;
    }

    /**
     * @param rkse
     */
    public void setRkse(BigDecimal rkse) {
        this.rkse = rkse;
    }

    /**
     * @return OP_DATE
     */
    public Date getOpDate() {
        return opDate;
    }

    /**
     * @param opDate
     */
    public void setOpDate(Date opDate) {
        this.opDate = opDate;
    }

    /**
     * @return SJTB_DATE
     */
    public Date getSjtbDate() {
        return sjtbDate;
    }

    /**
     * @param sjtbDate
     */
    public void setSjtbDate(Date sjtbDate) {
        this.sjtbDate = sjtbDate;
    }

    /**
     * @return DZJG
     */
    public String getDzjg() {
        return dzjg;
    }

    /**
     * @param dzjg
     */
    public void setDzjg(String dzjg) {
        this.dzjg = dzjg == null ? null : dzjg.trim();
    }

    /**
     * @return SWJG_DM
     */
    public String getSwjgDm() {
        return swjgDm;
    }

    /**
     * @param swjgDm
     */
    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm == null ? null : swjgDm.trim();
    }

    /**
     * @return SKSSQQ
     */
    public Date getSkssqq() {
        return skssqq;
    }

    /**
     * @param skssqq
     */
    public void setSkssqq(Date skssqq) {
        this.skssqq = skssqq;
    }

    /**
     * @return SKSSQZ
     */
    public Date getSkssqz() {
        return skssqz;
    }

    /**
     * @param skssqz
     */
    public void setSkssqz(Date skssqz) {
        this.skssqz = skssqz;
    }

    /**
     * @return SPUUID
     */
    public String getSpuuid() {
        return spuuid;
    }

    /**
     * @param spuuid
     */
    public void setSpuuid(String spuuid) {
        this.spuuid = spuuid == null ? null : spuuid.trim();
    }

    /**
     * @return SKSSSWJG_DM
     */
    public String getSkssswjgDm() {
        return skssswjgDm;
    }

    /**
     * @param skssswjgDm
     */
    public void setSkssswjgDm(String skssswjgDm) {
        this.skssswjgDm = skssswjgDm == null ? null : skssswjgDm.trim();
    }

    /**
     * @return DJXH
     */
    public BigDecimal getDjxh() {
        return djxh;
    }

    /**
     * @param djxh
     */
    public void setDjxh(BigDecimal djxh) {
        this.djxh = djxh;
    }

    /**
     * @return QYHGDM
     */
    public String getQyhgdm() {
        return qyhgdm;
    }

    /**
     * @param qyhgdm
     */
    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm == null ? null : qyhgdm.trim();
    }

    /**
     * @return DZSPHM
     */
    public BigDecimal getDzsphm() {
        return dzsphm;
    }

    /**
     * @param dzsphm
     */
    public void setDzsphm(BigDecimal dzsphm) {
        this.dzsphm = dzsphm;
    }

    /**
     * @return DZSPMXXH
     */
    public Integer getDzspmxxh() {
        return dzspmxxh;
    }

    /**
     * @param dzspmxxh
     */
    public void setDzspmxxh(Integer dzspmxxh) {
        this.dzspmxxh = dzspmxxh;
    }

    /**
     * @return SKSX_DM
     */
    public String getSksxDm() {
        return sksxDm;
    }

    /**
     * @param sksxDm
     */
    public void setSksxDm(String sksxDm) {
        this.sksxDm = sksxDm == null ? null : sksxDm.trim();
    }

    /**
     * @return YSKM_DM
     */
    public String getYskmDm() {
        return yskmDm;
    }

    /**
     * @param yskmDm
     */
    public void setYskmDm(String yskmDm) {
        this.yskmDm = yskmDm == null ? null : yskmDm.trim();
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
     * @return JSYJ
     */
    public BigDecimal getJsyj() {
        return jsyj;
    }

    /**
     * @param jsyj
     */
    public void setJsyj(BigDecimal jsyj) {
        this.jsyj = jsyj;
    }

    /**
     * @return KJRQ
     */
    public Date getKjrq() {
        return kjrq;
    }

    /**
     * @param kjrq
     */
    public void setKjrq(Date kjrq) {
        this.kjrq = kjrq;
    }

    /**
     * @return SJJE
     */
    public BigDecimal getSjje() {
        return sjje;
    }

    /**
     * @param sjje
     */
    public void setSjje(BigDecimal sjje) {
        this.sjje = sjje;
    }

    /**
     * @return XGRQ
     */
    public Date getXgrq() {
        return xgrq;
    }

    /**
     * @param xgrq
     */
    public void setXgrq(Date xgrq) {
        this.xgrq = xgrq;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", uuid=").append(uuid);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", nsrmc=").append(nsrmc);
        sb.append(", yzpzxhCkts=").append(yzpzxhCkts);
        sb.append(", zsxmDm=").append(zsxmDm);
        sb.append(", se=").append(se);
        sb.append(", yzpzxh=").append(yzpzxh);
        sb.append(", zsuuid=").append(zsuuid);
        sb.append(", jkqx=").append(jkqx);
        sb.append(", sjyjse=").append(sjyjse);
        sb.append(", rkrq=").append(rkrq);
        sb.append(", rkse=").append(rkse);
        sb.append(", opDate=").append(opDate);
        sb.append(", sjtbDate=").append(sjtbDate);
        sb.append(", dzjg=").append(dzjg);
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", skssqq=").append(skssqq);
        sb.append(", skssqz=").append(skssqz);
        sb.append(", spuuid=").append(spuuid);
        sb.append(", skssswjgDm=").append(skssswjgDm);
        sb.append(", djxh=").append(djxh);
        sb.append(", qyhgdm=").append(qyhgdm);
        sb.append(", dzsphm=").append(dzsphm);
        sb.append(", dzspmxxh=").append(dzspmxxh);
        sb.append(", sksxDm=").append(sksxDm);
        sb.append(", yskmDm=").append(yskmDm);
        sb.append(", bz=").append(bz);
        sb.append(", jsyj=").append(jsyj);
        sb.append(", kjrq=").append(kjrq);
        sb.append(", sjje=").append(sjje);
        sb.append(", xgrq=").append(xgrq);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}