package com.tl.bjts.swgl.glfw.model.dto.notice;

import com.tl.common.ext.model.BaseListDTO;

/**
 * 说明：查询通知的数据传输对象
 * 作者：李坤
 * 时间：2/15/20
 */
public class NoticeListDTO extends BaseListDTO {
    private String notitype;
    private String title;
    private String objval;
    private String sfdq;
    private String exist_upfile;
    private String release_user;
    private String release_swjgdm;
    private String release_timeq;
    private String release_timez;
    private String bz;

    private String qybj;//启用标记(0.编辑，1.发布，2.撤销)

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

    public String getSfdq() {
        return sfdq;
    }

    public void setSfdq(String sfdq) {
        this.sfdq = sfdq;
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

    public String getRelease_swjgdm() {
        return release_swjgdm;
    }

    public void setRelease_swjgdm(String release_swjgdm) {
        this.release_swjgdm = release_swjgdm;
    }

    public String getRelease_timeq() {
        return release_timeq;
    }

    public void setRelease_timeq(String release_timeq) {
        this.release_timeq = release_timeq;
    }

    public String getRelease_timez() {
        return release_timez;
    }

    public void setRelease_timez(String release_timez) {
        this.release_timez = release_timez;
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
