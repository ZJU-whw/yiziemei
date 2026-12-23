package com.tl.bjts.swgl.dzba.model.domain.trigger;

import java.util.Date;

/**
 * @描述: 产生备案任务的触发数据对象
 * @作者: likun
 * @时间: 2021/3/18 18:20
 */
public class RecordTriggerLock {
    private Long sbid;
    private String tqbz;
    private Date tqsj;
    private String type;//触发类型
    private Integer tqcs; // 提取次数
    private String bz; // 备注
    private String currentTqbz;

    public Long getSbid() {
        return sbid;
    }

    public void setSbid(Long sbid) {
        this.sbid = sbid;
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getTqcs() {
        return tqcs;
    }

    public void setTqcs(Integer tqcs) {
        this.tqcs = tqcs;
    }

    public String getBz() {
        return bz;
    }

    public void setBz(String bz) {
        this.bz = bz;
    }

    public String getCurrentTqbz() {
        return currentTqbz;
    }

    public void setCurrentTqbz(String currentTqbz) {
        this.currentTqbz = currentTqbz;
    }
}
