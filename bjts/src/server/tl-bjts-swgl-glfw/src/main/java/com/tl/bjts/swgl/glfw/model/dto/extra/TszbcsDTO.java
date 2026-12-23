package com.tl.bjts.swgl.glfw.model.dto.extra;

import com.tl.common.ext.model.BaseListDTO;

/**
 * 描述:退税指标测算的dto
 * 作者 likun
 * 时间 2020-06-04 14:04
 */
public class TszbcsDTO extends BaseListDTO {
    private String swjgdm; //税务机关代码
    private String tjnd; //统计年度
    private String tjyf; //统计月份
    private String qybs; //企业标识
    private String sbbz; //上报标志（前端为上报标志）
    private String zdbz; //重点标志
    private String tsjsfs_dm; //退税计算方式代码

    public String getTjnd() {
        return tjnd;
    }

    public void setTjnd(String tjnd) {
        this.tjnd = tjnd;
    }

    public String getTjyf() {
        return tjyf;
    }

    public void setTjyf(String tjyf) {
        this.tjyf = tjyf;
    }

    public String getQybs() {
        return qybs;
    }

    public void setQybs(String qybs) {
        this.qybs = qybs;
    }

    public String getSbbz() {
        return sbbz;
    }

    public void setSbbz(String sbbz) {
        this.sbbz = sbbz;
    }

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getZdbz() {
        return zdbz;
    }

    public void setZdbz(String zdbz) {
        this.zdbz = zdbz;
    }

    public String getTsjsfs_dm() {
        return tsjsfs_dm;
    }

    public void setTsjsfs_dm(String tsjsfs_dm) {
        this.tsjsfs_dm = tsjsfs_dm;
    }
}
