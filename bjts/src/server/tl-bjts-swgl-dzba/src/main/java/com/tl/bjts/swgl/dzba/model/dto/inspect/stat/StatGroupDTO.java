package com.tl.bjts.swgl.dzba.model.dto.inspect.stat;

import java.util.Date;
import java.util.List;

/**
 * @描述: 日常审单核查情况统计分组请求对象
 * @作者: likun
 * @时间: 2022/12/12 15:36
 */
public class StatGroupDTO {
    /**
     *  权限税务机关代码
     */
    private String qxdm;
    /**
     *  统计年月起
     */
    private Date timeStart;
    /**
     *  统计年月止
     */
    private Date timeEnd;
    /**
     *  下达人
     */
    private String releaser;
    /**
     *  按照月度分组（不为空的时候进行分组）
     */
    private String groupByMonth;
    /**
     *  按照下达人分组（不为空的时候进行分组）
     */
    private String groupByReleaser;

    public String getQxdm() {
        return qxdm;
    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    public Date getTimeStart() {
        return timeStart;
    }

    public void setTimeStart(Date timeStart) {
        this.timeStart = timeStart;
    }

    public Date getTimeEnd() {
        return timeEnd;
    }

    public void setTimeEnd(Date timeEnd) {
        this.timeEnd = timeEnd;
    }

    public String getReleaser() {
        return releaser;
    }

    public void setReleaser(String releaser) {
        this.releaser = releaser;
    }

    public String getGroupByMonth() {
        return groupByMonth;
    }

    public void setGroupByMonth(String groupByMonth) {
        this.groupByMonth = groupByMonth;
    }

    public String getGroupByReleaser() {
        return groupByReleaser;
    }

    public void setGroupByReleaser(String groupByReleaser) {
        this.groupByReleaser = groupByReleaser;
    }

    @Override
    public String toString() {
        return "StatGroupDTO{" +
                "qxdm='" + qxdm + '\'' +
                ", timeStart=" + timeStart +
                ", timeEnd=" + timeEnd +
                ", releaser='" + releaser + '\'' +
                ", groupByMonth='" + groupByMonth + '\'' +
                ", groupByReleaser='" + groupByReleaser + '\'' +
                '}';
    }
}
