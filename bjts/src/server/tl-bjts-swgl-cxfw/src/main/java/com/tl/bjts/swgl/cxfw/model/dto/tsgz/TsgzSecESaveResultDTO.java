package com.tl.bjts.swgl.cxfw.model.dto.tsgz;

import com.tl.common.ext.annotation.NotEmpty;

import java.util.Date;

/**
 * @Author whg
 * @create 2023/10/19 15:43
 * @description：
 */
public class TsgzSecESaveResultDTO {

    /**
     * 内控业务关键字
     */
    @NotEmpty(msg = "内控业务关键字不能为空")
    private String uuid;

    /**
     * 内控指标编号
     */
    @NotEmpty(msg = "内控指标编号不能为空")
    private String nkzbbh;

    /**
     * 内控处理状态（0-未处理，1-已处理-正常，2-已处理-整改）
     */
    @NotEmpty(msg = "内控处理状态不能为空")
    private String nkclzt;

    /**
     * 税务机关代码
     */
    private String swjgDm;

    /**
     * 内控处理说明
     */
    @NotEmpty(msg = "内控处理说明不能为空")
    private String nkclsm;

    /**
     * 内控处理人员
     */
    private String nkclry;

    /**
     * 内控处理时间
     */
    private Date nkclsj;

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getNkzbbh() {
        return nkzbbh;
    }

    public void setNkzbbh(String nkzbbh) {
        this.nkzbbh = nkzbbh;
    }

    public String getNkclzt() {
        return nkclzt;
    }

    public void setNkclzt(String nkclzt) {
        this.nkclzt = nkclzt;
    }

    public String getNkclsm() {
        return nkclsm;
    }

    public void setNkclsm(String nkclsm) {
        this.nkclsm = nkclsm;
    }

    public String getNkclry() {
        return nkclry;
    }

    public void setNkclry(String nkclry) {
        this.nkclry = nkclry;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public Date getNkclsj() {
        return nkclsj;
    }

    public void setNkclsj(Date nkclsj) {
        this.nkclsj = nkclsj;
    }
}
