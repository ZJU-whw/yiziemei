package com.tl.bjts.swgl.dzba.model.dto.inspect;

import com.tl.bjts.swgl.dzba.model.dto.QueryBaseDTO;

import java.util.Date;

/**
 * @描述: 核查任务dto
 * @作者: likun
 * @时间: 2021/3/12 16:52
 */
public class InspectQueryDTO extends QueryBaseDTO {
    private String status; // 任务状态
    private Date releaseStart; // 下达日期起
    private Date releaseEnd; // 下达日期止
    private Date reportStart; // 上报日期起
    private Date reportEnd; // 上报日期止
    private Date inspectStart;  // 核查日期起
    private Date inspectEnd;// 核查日期止
    private String sfyq; // 是否逾期
    private String releaser; // 下达人
    private String sbywzl; // 申报业务种类
    private String sbnypc; // 申报年月批次
    private String entryId; // 报关单号
    // 局端tssh用户前缀
    private String dbUserTssh;

    /**
     *  单证齐全标志
     *  Y-已齐全 N-未齐全
     */
    private String dzqqbz;
    /**
     *  电子税务局特色应用标志  Y-是  其他不是
     *  主要用于查询排除状态为未下达的任务
     */
    private String dzswjTsglFlag;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getReleaseStart() {
        return releaseStart;
    }

    public void setReleaseStart(Date releaseStart) {
        this.releaseStart = releaseStart;
    }

    public Date getReleaseEnd() {
        return releaseEnd;
    }

    public void setReleaseEnd(Date releaseEnd) {
        this.releaseEnd = releaseEnd;
    }

    public Date getReportStart() {
        return reportStart;
    }

    public void setReportStart(Date reportStart) {
        this.reportStart = reportStart;
    }

    public Date getReportEnd() {
        return reportEnd;
    }

    public void setReportEnd(Date reportEnd) {
        this.reportEnd = reportEnd;
    }

    public Date getInspectStart() {
        return inspectStart;
    }

    public void setInspectStart(Date inspectStart) {
        this.inspectStart = inspectStart;
    }

    public Date getInspectEnd() {
        return inspectEnd;
    }

    public void setInspectEnd(Date inspectEnd) {
        this.inspectEnd = inspectEnd;
    }

    public String getSfyq() {
        return sfyq;
    }

    public void setSfyq(String sfyq) {
        this.sfyq = sfyq;
    }

    public String getReleaser() {
        return releaser;
    }

    public void setReleaser(String releaser) {
        this.releaser = releaser;
    }

    public String getSbywzl() {
        return sbywzl;
    }

    public void setSbywzl(String sbywzl) {
        this.sbywzl = sbywzl;
    }

    public String getSbnypc() {
        return sbnypc;
    }

    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public String getDbUserTssh() {
        return dbUserTssh;
    }

    public void setDbUserTssh(String dbUserTssh) {
        this.dbUserTssh = dbUserTssh;
    }

    public String getDzqqbz() {
        return dzqqbz;
    }

    public void setDzqqbz(String dzqqbz) {
        this.dzqqbz = dzqqbz;
    }

    public String getDzswjTsglFlag() {
        return dzswjTsglFlag;
    }

    public void setDzswjTsglFlag(String dzswjTsglFlag) {
        this.dzswjTsglFlag = dzswjTsglFlag;
    }
}
