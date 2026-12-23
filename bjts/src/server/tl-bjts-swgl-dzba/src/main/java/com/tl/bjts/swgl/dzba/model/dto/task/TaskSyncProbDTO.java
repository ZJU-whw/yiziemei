package com.tl.bjts.swgl.dzba.model.dto.task;

import java.util.List;

/**
 * @描述: 探测获取同步任务dto
 * @作者: likun
 * @时间: 2022/4/25 17:23
 */
public class TaskSyncProbDTO {
    // 税号
    private String nsrsbh;
    // 同步类型 1: 同步备案任务； 2:老版单证核查； 3:日常审单核查； 4:年度单证核查； 空：全部返回
    private String syncFlag;

    /**
     *  任务类型集合
     */
    private List<String> typeList;

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getSyncFlag() {
        return syncFlag;
    }

    public void setSyncFlag(String syncFlag) {
        this.syncFlag = syncFlag;
    }

    public List<String> getTypeList() {
        return typeList;
    }

    public void setTypeList(List<String> typeList) {
        this.typeList = typeList;
    }

    @Override
    public String toString() {
        return "TaskSyncProbDTO{" +
                "nsrsbh='" + nsrsbh + '\'' +
                ", syncFlag='" + syncFlag + '\'' +
                '}';
    }
}
