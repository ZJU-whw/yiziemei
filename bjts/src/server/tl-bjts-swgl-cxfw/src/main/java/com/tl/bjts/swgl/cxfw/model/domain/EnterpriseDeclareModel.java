package com.tl.bjts.swgl.cxfw.model.domain;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "INTERFACE_ENTERPRISE_DECLARE")
public class EnterpriseDeclareModel implements Serializable {
    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "NAME")
    private String name;

    @Column(name = "SCC")
    private String scc;

    @Column(name = "DECLAREDATE")
    private Date declaredate;

    @Column(name = "GOODINFO")
    private String goodinfo;

    @Column(name = "PUSHTIME")
    private Date pushtime;

    @Column(name = "BIZID")
    private String bizid;

    @Column(name = "JGBZ")
    private String jgbz;

    private static final long serialVersionUID = 1L;

    /**
     * @return ID
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return NAME
     */
    public String getName() {
        return name;
    }

    /**
     * @param name
     */
    public void setName(String name) {
        this.name = name == null ? null : name.trim();
    }

    /**
     * @return SCC
     */
    public String getScc() {
        return scc;
    }

    /**
     * @param scc
     */
    public void setScc(String scc) {
        this.scc = scc == null ? null : scc.trim();
    }

    /**
     * @return DECLAREDATE
     */
    public Date getDeclaredate() {
        return declaredate;
    }

    /**
     * @param declaredate
     */
    public void setDeclaredate(Date declaredate) {
        this.declaredate = declaredate;
    }

    /**
     * @return GOODINFO
     */
    public String getGoodinfo() {
        return goodinfo;
    }

    /**
     * @param goodinfo
     */
    public void setGoodinfo(String goodinfo) {
        this.goodinfo = goodinfo == null ? null : goodinfo.trim();
    }

    /**
     * @return PUSHTIME
     */
    public Date getPushtime() {
        return pushtime;
    }

    /**
     * @param pushtime
     */
    public void setPushtime(Date pushtime) {
        this.pushtime = pushtime;
    }

    /**
     * @return BIZID
     */
    public String getBizid() {
        return bizid;
    }

    /**
     * @param bizid
     */
    public void setBizid(String bizid) {
        this.bizid = bizid == null ? null : bizid.trim();
    }

    /**
     * @return JGBZ
     */
    public String getJgbz() {
        return jgbz;
    }

    /**
     * @param jgbz
     */
    public void setJgbz(String jgbz) {
        this.jgbz = jgbz == null ? null : jgbz.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", name=").append(name);
        sb.append(", scc=").append(scc);
        sb.append(", declaredate=").append(declaredate);
        sb.append(", goodinfo=").append(goodinfo);
        sb.append(", pushtime=").append(pushtime);
        sb.append(", bizid=").append(bizid);
        sb.append(", jgbz=").append(jgbz);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}