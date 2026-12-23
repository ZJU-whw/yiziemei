package com.tl.bjts.swgl.glfw.model.vo.notice.receipt;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;

import java.util.Date;

/**
 * 说明：通知提醒-通知列表
 * 作者：李坤
 * 时间：2/18/20
 */
public class NoticeReceiptListVO {
    private Long id;
    private String xh;
    private String title;
    private String content;
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date release_time;
    private String release_user;
    private String release_swjgmc;
    @Dict("yw_num")
    private String exist_upfile;
    private String bz;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getXh() {
        return xh;
    }

    public void setXh(String xh) {
        this.xh = xh;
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

    public String getExist_upfile() {
        return exist_upfile;
    }

    public void setExist_upfile(String exist_upfile) {
        this.exist_upfile = exist_upfile;
    }

    public String getBz() {
        return bz;
    }

    public void setBz(String bz) {
        this.bz = bz;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
