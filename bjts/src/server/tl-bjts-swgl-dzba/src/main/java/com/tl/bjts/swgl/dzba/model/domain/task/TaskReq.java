package com.tl.bjts.swgl.dzba.model.domain.task;

/**
 * @描述: 任务请求报文（自定义封装）
 * @作者: likun
 * @时间: 2021/3/17 14:43
 */
public class TaskReq {
    private String tblname; //数据库表名
    private Long mainid; //对应表名的主键
    private Long sbid; //申报id
    private String busikey;//业务主键
    private String taskType;//任务类型

    public String getTblname() {
        return tblname;
    }

    public void setTblname(String tblname) {
        this.tblname = tblname;
    }

    public Long getMainid() {
        return mainid;
    }

    public void setMainid(Long mainid) {
        this.mainid = mainid;
    }

    public Long getSbid() {
        return sbid;
    }

    public void setSbid(Long sbid) {
        this.sbid = sbid;
    }

    public String getBusikey() {
        return busikey;
    }

    public void setBusikey(String busikey) {
        this.busikey = busikey;
    }

    public String getTaskType() {
        return taskType;
    }

    public void setTaskType(String taskType) {
        this.taskType = taskType;
    }
}
