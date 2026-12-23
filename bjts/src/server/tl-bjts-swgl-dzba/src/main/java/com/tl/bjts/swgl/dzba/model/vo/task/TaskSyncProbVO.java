package com.tl.bjts.swgl.dzba.model.vo.task;

/**
 * @描述: 探测获取同步任务返回vo
 * @作者: likun
 * @时间: 2022/4/25 17:28
 */
public class TaskSyncProbVO {
    private String recordFlag; // 同步备案任务标志
    private String inspectFlag; // 同步老版单证核查标志
    private String dailyFlag; // 同步日常审单核查标志
    private String yearFlag; // 同步年度单证核查标志

    public String getRecordFlag() {
        return recordFlag;
    }

    public void setRecordFlag(String recordFlag) {
        this.recordFlag = recordFlag;
    }

    public String getInspectFlag() {
        return inspectFlag;
    }

    public void setInspectFlag(String inspectFlag) {
        this.inspectFlag = inspectFlag;
    }

    public String getDailyFlag() {
        return dailyFlag;
    }

    public void setDailyFlag(String dailyFlag) {
        this.dailyFlag = dailyFlag;
    }

    public String getYearFlag() {
        return yearFlag;
    }

    public void setYearFlag(String yearFlag) {
        this.yearFlag = yearFlag;
    }
}
