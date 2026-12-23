package com.tl.bjts.swgl.glfw.model.vo.notice;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;
import com.tl.common.ext.model.BaseListDTO;

import java.util.Date;

/**
 * 说明：
 * 作者：李坤
 * 时间：2/15/20
 */
public class NoticeListVO  {
    private Long id;
    @ExcelSetting(colTitleName = "序号",nextColName = "title",isFirst = true)
    private String xh;
    @ExcelSetting(colTitleName = "标题",nextColName = "notitype",width = 130)
    private String title;
    @ExcelSetting(colTitleName = "类型",nextColName = "objval")
    @Dict("notitype")
    private String notitype;
    @ExcelSetting(colTitleName = "通知对象",nextColName = "release_time",width = 150)
    private String objval;
    @ExcelSetting(colTitleName = "发布日期",nextColName = "valid_time")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date release_time;
    @ExcelSetting(colTitleName = "截止时间",nextColName = "exist_upfile")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date valid_time;
    @ExcelSetting(colTitleName = "附件",nextColName = "cs_flag")
    @Dict("yw_num")
    private String exist_upfile;
    @ExcelSetting(colTitleName = "抄送",nextColName = "release_user")
    @Dict("yw_num")
    private String cs_flag;
    @ExcelSetting(colTitleName = "发布人",nextColName = "release_swjgmc")
    private String release_user;
    @ExcelSetting(colTitleName = "发布机关",nextColName = "bz")
    private String release_swjgmc;
    @ExcelSetting(colTitleName = "备注",isLast = true)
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

    public String getNotitype() {
        return notitype;
    }

    public void setNotitype(String notitype) {
        this.notitype = notitype;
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

    public String getExist_upfile() {
        return exist_upfile;
    }

    public void setExist_upfile(String exist_upfile) {
        this.exist_upfile = exist_upfile;
    }

    public String getRelease_user() {
        return release_user;
    }

    public void setRelease_user(String release_user) {
        this.release_user = release_user;
    }

    public String getBz() {
        return bz;
    }

    public void setBz(String bz) {
        this.bz = bz;
    }

    public String getCs_flag() {
        return cs_flag;
    }

    public void setCs_flag(String cs_flag) {
        this.cs_flag = cs_flag;
    }

    public String getRelease_swjgmc() {
        return release_swjgmc;
    }

    public void setRelease_swjgmc(String release_swjgmc) {
        this.release_swjgmc = release_swjgmc;
    }
}
