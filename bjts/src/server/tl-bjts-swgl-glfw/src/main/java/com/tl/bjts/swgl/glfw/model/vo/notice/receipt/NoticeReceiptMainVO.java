package com.tl.bjts.swgl.glfw.model.vo.notice.receipt;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;

/**
 * 说明：通知提醒-主表
 * 作者：李坤
 * 时间：2/18/20
 */
public class NoticeReceiptMainVO {
    private String id;
    private String title;
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date release_time;
    private String release_user;
    private String release_swjgmc;
    private String content;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Date getRelease_time() {
        return release_time;
    }

    public void setRelease_time(Date release_time) {
        this.release_time = release_time;
    }

    public String getRelease_user() {
        return release_user;
    }

    public void setRelease_user(String release_user) {
        this.release_user = release_user;
    }

    public String getRelease_swjgmc() {
        return release_swjgmc;
    }

    public void setRelease_swjgmc(String release_swjgmc) {
        this.release_swjgmc = release_swjgmc;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
