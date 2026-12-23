package com.tl.bjts.swgl.dzba.model.domain.task;

import java.util.Date;

/**
 * @描述: 锁定任务对象
 * @作者: likun
 * @时间: 2021/3/9 19:11
 */
public class TaskLock {
    private Long id;
    private String tqbz;
    private Date tqsj;
    private String currentTqbz;
    private String taskType;
    private String taskStatus;
    private String taskReq;
    private Integer tqcs;//提取次数
    private String nsrsbh;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTqbz() {
        return tqbz;
    }

    public void setTqbz(String tqbz) {
        this.tqbz = tqbz;
    }

    public Date getTqsj() {
        return tqsj;
    }

    public void setTqsj(Date tqsj) {
        this.tqsj = tqsj;
    }

    public String getCurrentTqbz() {
        return currentTqbz;
    }

    public void setCurrentTqbz(String currentTqbz) {
        this.currentTqbz = currentTqbz;
    }

    public String getTaskType() {
        return taskType;
    }

    public void setTaskType(String taskType) {
        this.taskType = taskType;
    }

    public String getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(String taskStatus) {
        this.taskStatus = taskStatus;
    }

    public String getTaskReq() {
        return taskReq;
    }

    public void setTaskReq(String taskReq) {
        this.taskReq = taskReq;
    }

    public Integer getTqcs() {
        return tqcs;
    }

    public void setTqcs(Integer tqcs) {
        this.tqcs = tqcs;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }
}
