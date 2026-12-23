package com.tl.bjts.swgl.cxfw.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "MSG_PUSH_PLAN")
public class MsgPushPlanModel implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "USERID")
    private BigDecimal userid;

    @Column(name = "CONTENT")
    private String content;

    @Column(name = "SEND_TYPE")
    private String sendType;

    @Column(name = "SEND_TARG")
    private String sendTarg;

    @Column(name = "CRTIME")
    private Date crtime;

    @Column(name = "UPTIME")
    private Date uptime;

    @Column(name = "PLAN_FLAG")
    private String planFlag;

    @Column(name = "SEND_TIME")
    private Date sendTime;

    @Column(name = "TSCS")
    private Long tscs;

    @Column(name = "IS_REPLY")
    private String isReply;

    @Column(name = "REPLY_TIME")
    private Date replyTime;

    @Column(name = "QYBZ")
    private String qybz;

    @Column(name = "FETCH_LOCK")
    private String fetchLock;

    @Column(name = "PLAN_TAG")
    private String planTag;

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

    /**
     * @return USERID
     */
    public BigDecimal getUserid() {
        return userid;
    }

    /**
     * @param userid
     */
    public void setUserid(BigDecimal userid) {
        this.userid = userid;
    }

    /**
     * @return CONTENT
     */
    public String getContent() {
        return content;
    }

    /**
     * @param content
     */
    public void setContent(String content) {
        this.content = content == null ? null : content.trim();
    }

    /**
     * @return SEND_TYPE
     */
    public String getSendType() {
        return sendType;
    }

    /**
     * @param sendType
     */
    public void setSendType(String sendType) {
        this.sendType = sendType == null ? null : sendType.trim();
    }

    /**
     * @return SEND_TARG
     */
    public String getSendTarg() {
        return sendTarg;
    }

    /**
     * @param sendTarg
     */
    public void setSendTarg(String sendTarg) {
        this.sendTarg = sendTarg == null ? null : sendTarg.trim();
    }

    /**
     * @return CRTIME
     */
    public Date getCrtime() {
        return crtime;
    }

    /**
     * @param crtime
     */
    public void setCrtime(Date crtime) {
        this.crtime = crtime;
    }

    /**
     * @return UPTIME
     */
    public Date getUptime() {
        return uptime;
    }

    /**
     * @param uptime
     */
    public void setUptime(Date uptime) {
        this.uptime = uptime;
    }

    /**
     * @return PLAN_FLAG
     */
    public String getPlanFlag() {
        return planFlag;
    }

    /**
     * @param planFlag
     */
    public void setPlanFlag(String planFlag) {
        this.planFlag = planFlag == null ? null : planFlag.trim();
    }

    /**
     * @return SEND_TIME
     */
    public Date getSendTime() {
        return sendTime;
    }

    /**
     * @param sendTime
     */
    public void setSendTime(Date sendTime) {
        this.sendTime = sendTime;
    }

    /**
     * @return TSCS
     */
    public Long getTscs() {
        return tscs;
    }

    /**
     * @param tscs
     */
    public void setTscs(Long tscs) {
        this.tscs = tscs;
    }

    /**
     * @return IS_REPLY
     */
    public String getIsReply() {
        return isReply;
    }

    /**
     * @param isReply
     */
    public void setIsReply(String isReply) {
        this.isReply = isReply == null ? null : isReply.trim();
    }

    /**
     * @return REPLY_TIME
     */
    public Date getReplyTime() {
        return replyTime;
    }

    /**
     * @param replyTime
     */
    public void setReplyTime(Date replyTime) {
        this.replyTime = replyTime;
    }

    /**
     * @return QYBZ
     */
    public String getQybz() {
        return qybz;
    }

    /**
     * @param qybz
     */
    public void setQybz(String qybz) {
        this.qybz = qybz == null ? null : qybz.trim();
    }

    /**
     * @return FETCH_LOCK
     */
    public String getFetchLock() {
        return fetchLock;
    }

    /**
     * @param fetchLock
     */
    public void setFetchLock(String fetchLock) {
        this.fetchLock = fetchLock == null ? null : fetchLock.trim();
    }

    /**
     * @return PLAN_TAG
     */
    public String getPlanTag() {
        return planTag;
    }

    /**
     * @param planTag
     */
    public void setPlanTag(String planTag) {
        this.planTag = planTag == null ? null : planTag.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", userid=").append(userid);
        sb.append(", content=").append(content);
        sb.append(", sendType=").append(sendType);
        sb.append(", sendTarg=").append(sendTarg);
        sb.append(", crtime=").append(crtime);
        sb.append(", uptime=").append(uptime);
        sb.append(", planFlag=").append(planFlag);
        sb.append(", sendTime=").append(sendTime);
        sb.append(", tscs=").append(tscs);
        sb.append(", isReply=").append(isReply);
        sb.append(", replyTime=").append(replyTime);
        sb.append(", qybz=").append(qybz);
        sb.append(", fetchLock=").append(fetchLock);
        sb.append(", planTag=").append(planTag);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}