package com.tl.bjts.swgl.glfw.model.vo.notice;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;

/**
 * 说明：二级查询 通知主表
 * 作者：李坤
 * 时间：2/15/20
 */
public class NoticeMainVO {
    private String notitype;
    private String title;
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date valid_time;
    private String objval;
    private String objvalMc;
    private String content;
    private String bz;

    public String getNotitype() {
        return notitype;
    }

    public void setNotitype(String notitype) {
        this.notitype = notitype;
    }

    public Date getValid_time() {
        return valid_time;
    }

    public void setValid_time(Date valid_time) {
        this.valid_time = valid_time;
    }

    public String getObjval() {
        return objval;
    }

    public void setObjval(String objval) {
        this.objval = objval;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getBz() {
        return bz;
    }

    public void setBz(String bz) {
        this.bz = bz;
    }

    public String getObjvalMc() {
        return objvalMc;
    }

    public void setObjvalMc(String objvalMc) {
        this.objvalMc = objvalMc;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
