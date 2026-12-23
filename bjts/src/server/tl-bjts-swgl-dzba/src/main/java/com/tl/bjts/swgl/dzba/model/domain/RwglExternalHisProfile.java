package com.tl.bjts.swgl.dzba.model.domain;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "RWGL_EXTERNAL_HIS")
public class RwglExternalHisProfile implements Serializable {
    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "TASK_TYPE")
    private String taskType;

    @Column(name = "TASK_NAME")
    private String taskName;

    @Column(name = "TASK_HASH")
    private String taskHash;

    @Column(name = "TASK_STATUS")
    private String taskStatus;

    @Column(name = "TQBZ")
    private String tqbz;

    @Column(name = "TQSJ")
    private Date tqsj;

    @Column(name = "TQCS")
    private Integer tqcs;

    @Column(name = "REQ_COUNT")
    private Integer reqCount;

    @Column(name = "LAST_TIME")
    private Date lastTime;

    @Column(name = "CREAT_TIME")
    private Date creatTime;

    @Column(name = "UPDATE_TIME")
    private Date updateTime;

    @Column(name = "FIRST_TIME")
    private Date firstTime;

    @Column(name = "FETCH_FLAG")
    private String fetchFlag;

    @Column(name = "NOTE")
    private String note;

    @Column(name = "BUSIKEY")
    private String busikey;

    @Column(name = "TASK_REQ")
    private String taskReq;

    @Column(name = "TASK_RES")
    private String taskRes;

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
     * @return TASK_TYPE
     */
    public String getTaskType() {
        return taskType;
    }

    /**
     * @param taskType
     */
    public void setTaskType(String taskType) {
        this.taskType = taskType == null ? null : taskType.trim();
    }

    /**
     * @return TASK_NAME
     */
    public String getTaskName() {
        return taskName;
    }

    /**
     * @param taskName
     */
    public void setTaskName(String taskName) {
        this.taskName = taskName == null ? null : taskName.trim();
    }

    /**
     * @return TASK_HASH
     */
    public String getTaskHash() {
        return taskHash;
    }

    /**
     * @param taskHash
     */
    public void setTaskHash(String taskHash) {
        this.taskHash = taskHash == null ? null : taskHash.trim();
    }

    /**
     * @return TASK_STATUS
     */
    public String getTaskStatus() {
        return taskStatus;
    }

    /**
     * @param taskStatus
     */
    public void setTaskStatus(String taskStatus) {
        this.taskStatus = taskStatus == null ? null : taskStatus.trim();
    }

    /**
     * @return TQBZ
     */
    public String getTqbz() {
        return tqbz;
    }

    /**
     * @param tqbz
     */
    public void setTqbz(String tqbz) {
        this.tqbz = tqbz == null ? null : tqbz.trim();
    }

    /**
     * @return TQSJ
     */
    public Date getTqsj() {
        return tqsj;
    }

    /**
     * @param tqsj
     */
    public void setTqsj(Date tqsj) {
        this.tqsj = tqsj;
    }

    /**
     * @return TQCS
     */
    public Integer getTqcs() {
        return tqcs;
    }

    /**
     * @param tqcs
     */
    public void setTqcs(Integer tqcs) {
        this.tqcs = tqcs;
    }

    /**
     * @return REQ_COUNT
     */
    public Integer getReqCount() {
        return reqCount;
    }

    /**
     * @param reqCount
     */
    public void setReqCount(Integer reqCount) {
        this.reqCount = reqCount;
    }

    /**
     * @return LAST_TIME
     */
    public Date getLastTime() {
        return lastTime;
    }

    /**
     * @param lastTime
     */
    public void setLastTime(Date lastTime) {
        this.lastTime = lastTime;
    }

    /**
     * @return CREAT_TIME
     */
    public Date getCreatTime() {
        return creatTime;
    }

    /**
     * @param creatTime
     */
    public void setCreatTime(Date creatTime) {
        this.creatTime = creatTime;
    }

    /**
     * @return UPDATE_TIME
     */
    public Date getUpdateTime() {
        return updateTime;
    }

    /**
     * @param updateTime
     */
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    /**
     * @return FIRST_TIME
     */
    public Date getFirstTime() {
        return firstTime;
    }

    /**
     * @param firstTime
     */
    public void setFirstTime(Date firstTime) {
        this.firstTime = firstTime;
    }

    /**
     * @return FETCH_FLAG
     */
    public String getFetchFlag() {
        return fetchFlag;
    }

    /**
     * @param fetchFlag
     */
    public void setFetchFlag(String fetchFlag) {
        this.fetchFlag = fetchFlag == null ? null : fetchFlag.trim();
    }

    /**
     * @return NOTE
     */
    public String getNote() {
        return note;
    }

    /**
     * @param note
     */
    public void setNote(String note) {
        this.note = note == null ? null : note.trim();
    }

    /**
     * @return BUSIKEY
     */
    public String getBusikey() {
        return busikey;
    }

    /**
     * @param busikey
     */
    public void setBusikey(String busikey) {
        this.busikey = busikey == null ? null : busikey.trim();
    }

    /**
     * @return TASK_REQ
     */
    public String getTaskReq() {
        return taskReq;
    }

    /**
     * @param taskReq
     */
    public void setTaskReq(String taskReq) {
        this.taskReq = taskReq == null ? null : taskReq.trim();
    }

    /**
     * @return TASK_RES
     */
    public String getTaskRes() {
        return taskRes;
    }

    /**
     * @param taskRes
     */
    public void setTaskRes(String taskRes) {
        this.taskRes = taskRes == null ? null : taskRes.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", taskType=").append(taskType);
        sb.append(", taskName=").append(taskName);
        sb.append(", taskHash=").append(taskHash);
        sb.append(", taskStatus=").append(taskStatus);
        sb.append(", tqbz=").append(tqbz);
        sb.append(", tqsj=").append(tqsj);
        sb.append(", tqcs=").append(tqcs);
        sb.append(", reqCount=").append(reqCount);
        sb.append(", lastTime=").append(lastTime);
        sb.append(", creatTime=").append(creatTime);
        sb.append(", updateTime=").append(updateTime);
        sb.append(", firstTime=").append(firstTime);
        sb.append(", fetchFlag=").append(fetchFlag);
        sb.append(", note=").append(note);
        sb.append(", busikey=").append(busikey);
        sb.append(", taskReq=").append(taskReq);
        sb.append(", taskRes=").append(taskRes);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}