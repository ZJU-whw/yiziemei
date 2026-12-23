package com.tl.bjts.swgl.cxfw.model.domain;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "INTERFACE_ENTERPRISE_RECORD")
public class EnterpriseRecordModel implements Serializable {
    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "NAME")
    private String name;

    @Column(name = "SCC")
    private String scc;

    @Column(name = "RGDATE")
    private Date rgdate;

    @Column(name = "PUSHTIME")
    private Date pushtime;

    @Column(name = "BIZID")
    private String bizid;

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
     * @return RGDATE
     */
    public Date getRgdate() {
        return rgdate;
    }

    /**
     * @param rgdate
     */
    public void setRgdate(Date rgdate) {
        this.rgdate = rgdate;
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

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", name=").append(name);
        sb.append(", scc=").append(scc);
        sb.append(", rgdate=").append(rgdate);
        sb.append(", pushtime=").append(pushtime);
        sb.append(", bizid=").append(bizid);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}