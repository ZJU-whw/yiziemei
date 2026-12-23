package com.tl.bjts.swgl.dzba.model.dto.interchange;

import java.util.Date;
import java.util.List;

/**
 * @描述: 同步历史单证备案任务
 * @作者: likun
 * @时间: 2021/4/15 11:13
 */
public class RecordTaskSyncDTO {
    private String nsrsbh;
    private String first;//是否首次
    private Date syncTimeStart;
    private Date syncTimeEnd;
    private List<String> busikeyList; //业务主键列表

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public Date getSyncTimeStart() {
        return syncTimeStart;
    }

    public void setSyncTimeStart(Date syncTimeStart) {
        this.syncTimeStart = syncTimeStart;
    }

    public Date getSyncTimeEnd() {
        return syncTimeEnd;
    }

    public void setSyncTimeEnd(Date syncTimeEnd) {
        this.syncTimeEnd = syncTimeEnd;
    }

    public String getFirst() {
        return first;
    }

    public void setFirst(String first) {
        this.first = first;
    }

    public List<String> getBusikeyList() {
        return busikeyList;
    }

    public void setBusikeyList(List<String> busikeyList) {
        this.busikeyList = busikeyList;
    }
}
