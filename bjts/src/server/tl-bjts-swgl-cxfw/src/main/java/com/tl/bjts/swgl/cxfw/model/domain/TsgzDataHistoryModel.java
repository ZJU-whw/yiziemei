package com.tl.bjts.swgl.cxfw.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "TSGZ_DATA_HISTORY")
public class TsgzDataHistoryModel implements Serializable {
    @Column(name = "DATA_DATE")
    private String dataDate;

    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "AREA")
    private String area;

    @Column(name = "SCREEN_LEVEL")
    private String screenLevel;

    @Column(name = "TABLE_SEQ")
    private Integer tableSeq;

    @Column(name = "UPTIME")
    private Date uptime;

    @Column(name = "REMARK")
    private String remark;

    @Column(name = "CONTENT")
    private String content;

    private static final long serialVersionUID = 1L;

    /**
     * @return DATA_DATE
     */
    public String getDataDate() {
        return dataDate;
    }

    /**
     * @param dataDate
     */
    public void setDataDate(String dataDate) {
        this.dataDate = dataDate == null ? null : dataDate.trim();
    }

    /**
     * @return SWJG_DM
     */
    public String getSwjgDm() {
        return swjgDm;
    }

    /**
     * @param swjgDm
     */
    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm == null ? null : swjgDm.trim();
    }

    /**
     * @return AREA
     */
    public String getArea() {
        return area;
    }

    /**
     * @param area
     */
    public void setArea(String area) {
        this.area = area == null ? null : area.trim();
    }

    /**
     * @return SCREEN_LEVEL
     */
    public String getScreenLevel() {
        return screenLevel;
    }

    /**
     * @param screenLevel
     */
    public void setScreenLevel(String screenLevel) {
        this.screenLevel = screenLevel == null ? null : screenLevel.trim();
    }

    /**
     * @return TABLE_SEQ
     */
    public Integer getTableSeq() {
        return tableSeq;
    }

    /**
     * @param tableSeq
     */
    public void setTableSeq(Integer tableSeq) {
        this.tableSeq = tableSeq;
    }

    /**
     * @return UPTIME
     */
    public Date getUptime() {
        return uptime;
    }

    /**
     * @param uptime
     */
    public void setUptime(Date uptime) {
        this.uptime = uptime;
    }

    /**
     * @return REMARK
     */
    public String getRemark() {
        return remark;
    }

    /**
     * @param remark
     */
    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

    /**
     * @return CONTENT
     */
    public String getContent() {
        return content;
    }

    /**
     * @param content
     */
    public void setContent(String content) {
        this.content = content == null ? null : content.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", dataDate=").append(dataDate);
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", area=").append(area);
        sb.append(", screenLevel=").append(screenLevel);
        sb.append(", tableSeq=").append(tableSeq);
        sb.append(", uptime=").append(uptime);
        sb.append(", remark=").append(remark);
        sb.append(", content=").append(content);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}