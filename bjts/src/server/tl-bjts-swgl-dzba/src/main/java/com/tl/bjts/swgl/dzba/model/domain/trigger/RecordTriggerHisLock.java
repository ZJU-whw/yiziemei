package com.tl.bjts.swgl.dzba.model.domain.trigger;

import java.util.Date;

/**
 * @描述: 产生备案任务的触发数据对象(从金三获取))
 * @作者: likun
 * @时间: 2021/6/4 18:56
 */
public class RecordTriggerHisLock {
    private String busikey; //业务主键，命名规则（djxh_sssq_sbpc）
    private String tqbz;
    private Date tqsj;
    private Integer tqcs;//提取次数
    private String sjly; // 数据来源
    private String currentTqbz;
    // 流程实例iD
    private String lcslid;

    public String getBusikey() {
        return busikey;
    }

    public void setBusikey(String busikey) {
        this.busikey = busikey;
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

    public Integer getTqcs() {
        return tqcs;
    }

    public void setTqcs(Integer tqcs) {
        this.tqcs = tqcs;
    }

    public String getSjly() {
        return sjly;
    }

    public void setSjly(String sjly) {
        this.sjly = sjly;
    }

    public String getCurrentTqbz() {
        return currentTqbz;
    }

    public void setCurrentTqbz(String currentTqbz) {
        this.currentTqbz = currentTqbz;
    }

    public String getLcslid() {
        return lcslid;
    }

    public void setLcslid(String lcslid) {
        this.lcslid = lcslid;
    }
}
