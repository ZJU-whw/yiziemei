package com.tl.bjts.swgl.glfw.model.vo.notice;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.util.Date;

/**
 * 说明：
 * 作者：李坤
 * 时间：2/15/20
 */
public class QyNoticeExcelProfile {

    @ExcelSetting(colTitleName = "标题",nextColName = "content",width = 40)
    private String title;
    @ExcelSetting(colTitleName = "正文",nextColName = "objval",width = 40)
    private String content;
    @ExcelSetting(colTitleName = "通知对象",nextColName = "release_time",width = 40)
    private String objval;

    @ExcelSetting(colTitleName = "截止时间",nextColName = "exist_upfile")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date valid_time;
    @ExcelSetting(colTitleName = "发布人",nextColName = "release_swjgmc")
    private String release_user;
    @ExcelSetting(colTitleName = "发布日期",nextColName = "valid_time")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date release_time;
    @ExcelSetting(colTitleName = "发布机关",nextColName = "bz")
    private String release_swjgmc;

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getObjval() {
        return objval;
    }

    public void setObjval(String objval) {
        this.objval = objval;
    }

    public Date getRelease_time() {
        return release_time;
    }

    public void setRelease_time(Date release_time) {
        this.release_time = release_time;
    }

    public Date getValid_time() {
        return valid_time;
    }

    public void setValid_time(Date valid_time) {
        this.valid_time = valid_time;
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
}
