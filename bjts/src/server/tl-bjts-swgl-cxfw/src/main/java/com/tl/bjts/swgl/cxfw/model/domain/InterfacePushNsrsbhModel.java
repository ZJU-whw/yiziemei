package com.tl.bjts.swgl.cxfw.model.domain;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "INTERFACE_PUSH_NSRSBH")
public class InterfacePushNsrsbhModel implements Serializable {
    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "PUSH_TIME")
    private Date pushTime;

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
     * @return PUSH_TIME
     */
    public Date getPushTime() {
        return pushTime;
    }

    /**
     * @param pushTime
     */
    public void setPushTime(Date pushTime) {
        this.pushTime = pushTime;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", pushTime=").append(pushTime);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}