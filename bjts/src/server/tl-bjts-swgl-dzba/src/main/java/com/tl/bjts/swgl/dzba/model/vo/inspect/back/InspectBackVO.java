package com.tl.bjts.swgl.dzba.model.vo.inspect.back;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;

/**
 * @描述: 核查任务退回返回对象
 * @作者: likun
 * @时间: 2022/12/14 15:24
 */
public class InspectBackVO {
    private Long id; // 退回记录id(前端隐藏)
    private String returnee; // 退回人
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date backTime; // 退回时间 yyyy-MM-dd HH:mm:ss
    private String backReason; //	退回原因

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReturnee() {
        return returnee;
    }

    public void setReturnee(String returnee) {
        this.returnee = returnee;
    }

    public Date getBackTime() {
        return backTime;
    }

    public void setBackTime(Date backTime) {
        this.backTime = backTime;
    }

    public String getBackReason() {
        return backReason;
    }

    public void setBackReason(String backReason) {
        this.backReason = backReason;
    }

    @Override
    public String toString() {
        return "InspectBackVO{" +
                "id=" + id +
                ", returnee='" + returnee + '\'' +
                ", backTime=" + backTime +
                ", backReason='" + backReason + '\'' +
                '}';
    }
}
