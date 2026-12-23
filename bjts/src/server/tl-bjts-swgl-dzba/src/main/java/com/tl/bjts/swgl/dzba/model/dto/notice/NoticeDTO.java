package com.tl.bjts.swgl.dzba.model.dto.notice;

import java.util.Date;

/**
 * @描述: 消息通知
 * @作者: likun
 * @时间: 2021/4/1 11:35
 */
public class NoticeDTO {
    private Long noticeId;
    private String title;
    private String content;
    private String releaseUser;
    private String releaseSwjg;
    private Date releaseTime;
    private Date validTime;
    private String swjgdmSet;
    private String nsrdzdahSet;
    private String bz;
    private String qybj;

    public Long getNoticeId() {
        return noticeId;
    }

    public void setNoticeId(Long noticeId) {
        this.noticeId = noticeId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getReleaseUser() {
        return releaseUser;
    }

    public void setReleaseUser(String releaseUser) {
        this.releaseUser = releaseUser;
    }

    public String getReleaseSwjg() {
        return releaseSwjg;
    }

    public void setReleaseSwjg(String releaseSwjg) {
        this.releaseSwjg = releaseSwjg;
    }

    public Date getReleaseTime() {
        return releaseTime;
    }

    public void setReleaseTime(Date releaseTime) {
        this.releaseTime = releaseTime;
    }

    public Date getValidTime() {
        return validTime;
    }

    public void setValidTime(Date validTime) {
        this.validTime = validTime;
    }

    public String getSwjgdmSet() {
        return swjgdmSet;
    }

    public void setSwjgdmSet(String swjgdmSet) {
        this.swjgdmSet = swjgdmSet;
    }

    public String getNsrdzdahSet() {
        return nsrdzdahSet;
    }

    public void setNsrdzdahSet(String nsrdzdahSet) {
        this.nsrdzdahSet = nsrdzdahSet;
    }

    public String getBz() {
        return bz;
    }

    public void setBz(String bz) {
        this.bz = bz;
    }

    public String getQybj() {
        return qybj;
    }

    public void setQybj(String qybj) {
        this.qybj = qybj;
    }
}
