package com.tl.bjts.swgl.cxfw.model.dto.tsgz;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.model.BaseListDTO;

/**
 * @Author whg
 * @create 2023/10/19 10:08
 * @description：
 */
public class TsgzSecEClMxDTO extends BaseListDTO {

    /**
     * 税务机关代码
     */
    private String swjgDm;

    /**
     * 指标编号
     */
    @NotEmpty(msg = "指标编号不能为空")
    private String zbbh;

    /**
     * 内控处理状态
     */
    private String nkclzt;

    /**
     * 内控指标类别
     */
    private String nkzblb;

    /**
     * 内控指标编号
     */
    private String nkzbbh;

    /**
     * 统计年份
     */
    private String dataDate;

    /**
     * 发生时间起，格式yyyy-MM-dd
     */
    private String fssjQ;

    /**
     * 发生时间止，格式yyyy-MM-dd
     */
    private String fssjZ;

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getZbbh() {
        return zbbh;
    }

    public void setZbbh(String zbbh) {
        this.zbbh = zbbh;
    }

    public String getNkclzt() {
        return nkclzt;
    }

    public void setNkclzt(String nkclzt) {
        this.nkclzt = nkclzt;
    }

    public String getNkzblb() {
        return nkzblb;
    }

    public void setNkzblb(String nkzblb) {
        this.nkzblb = nkzblb;
    }

    public String getNkzbbh() {
        return nkzbbh;
    }

    public void setNkzbbh(String nkzbbh) {
        this.nkzbbh = nkzbbh;
    }

    public String getDataDate() {
        return dataDate;
    }

    public void setDataDate(String dataDate) {
        this.dataDate = dataDate;
    }

    public String getFssjQ() {
        return fssjQ;
    }

    public void setFssjQ(String fssjQ) {
        this.fssjQ = fssjQ;
    }

    public String getFssjZ() {
        return fssjZ;
    }

    public void setFssjZ(String fssjZ) {
        this.fssjZ = fssjZ;
    }
}
