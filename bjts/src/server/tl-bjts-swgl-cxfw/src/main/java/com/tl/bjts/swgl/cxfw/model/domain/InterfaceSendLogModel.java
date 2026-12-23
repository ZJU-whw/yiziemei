package com.tl.bjts.swgl.cxfw.model.domain;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "INTERFACE_SEND_LOG")
public class InterfaceSendLogModel implements Serializable {
    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "BIZCODE")
    private String bizcode;

    @Column(name = "APPID")
    private String appid;

    @Column(name = "BIZID")
    private String bizid;

    @Column(name = "TIMESTAMP")
    private String timestamp;

    @Column(name = "SIGN")
    private String sign;

    @Column(name = "REQTIME")
    private Date reqtime;

    @Column(name = "RSPTIME")
    private Date rsptime;

    @Column(name = "CLBZ")
    private String clbz;

    @Column(name = "CLIENT_IP")
    private String clientIp;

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
     * @return BIZCODE
     */
    public String getBizcode() {
        return bizcode;
    }

    /**
     * @param bizcode
     */
    public void setBizcode(String bizcode) {
        this.bizcode = bizcode == null ? null : bizcode.trim();
    }

    /**
     * @return APPID
     */
    public String getAppid() {
        return appid;
    }

    /**
     * @param appid
     */
    public void setAppid(String appid) {
        this.appid = appid == null ? null : appid.trim();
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
     * @return TIMESTAMP
     */
    public String getTimestamp() {
        return timestamp;
    }

    /**
     * @param timestamp
     */
    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp == null ? null : timestamp.trim();
    }

    /**
     * @return SIGN
     */
    public String getSign() {
        return sign;
    }

    /**
     * @param sign
     */
    public void setSign(String sign) {
        this.sign = sign == null ? null : sign.trim();
    }

    /**
     * @return REQTIME
     */
    public Date getReqtime() {
        return reqtime;
    }

    /**
     * @param reqtime
     */
    public void setReqtime(Date reqtime) {
        this.reqtime = reqtime;
    }

    /**
     * @return RSPTIME
     */
    public Date getRsptime() {
        return rsptime;
    }

    /**
     * @param rsptime
     */
    public void setRsptime(Date rsptime) {
        this.rsptime = rsptime;
    }

    /**
     * @return CLBZ
     */
    public String getClbz() {
        return clbz;
    }

    /**
     * @param clbz
     */
    public void setClbz(String clbz) {
        this.clbz = clbz == null ? null : clbz.trim();
    }

    /**
     * @return CLIENT_IP
     */
    public String getClientIp() {
        return clientIp;
    }

    /**
     * @param clientIp
     */
    public void setClientIp(String clientIp) {
        this.clientIp = clientIp == null ? null : clientIp.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", bizcode=").append(bizcode);
        sb.append(", appid=").append(appid);
        sb.append(", bizid=").append(bizid);
        sb.append(", timestamp=").append(timestamp);
        sb.append(", sign=").append(sign);
        sb.append(", reqtime=").append(reqtime);
        sb.append(", rsptime=").append(rsptime);
        sb.append(", clbz=").append(clbz);
        sb.append(", clientIp=").append(clientIp);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}