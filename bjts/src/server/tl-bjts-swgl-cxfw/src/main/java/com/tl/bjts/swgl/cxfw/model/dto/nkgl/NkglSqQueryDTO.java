package com.tl.bjts.swgl.cxfw.model.dto.nkgl;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.model.BaseListDTO;

/**
 * @Author whg
 * @create 2024/3/29 9:20
 * @description：
 */
public class NkglSqQueryDTO extends BaseListDTO {

    /**
     * 指标编号
     */
    @NotEmpty(msg = "指标编号不能为空")
    private String zbbh;

    /**
     * 取消状态：0-未取消、1-已取消
     */
    private String qxzt;

    /**
     * 创建时间起
     */
    private String cjsjQ;

    /**
     * 创建时间止
     */
    private String cjsjZ;

    /**
     * 税务机关代码
     */
    private String swjgDm;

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

    public String getZbbh() {
        return zbbh;
    }

    public void setZbbh(String zbbh) {
        this.zbbh = zbbh;
    }

    public String getQxzt() {
        return qxzt;
    }

    public void setQxzt(String qxzt) {
        this.qxzt = qxzt;
    }

    public String getCjsjQ() {
        return cjsjQ;
    }

    public void setCjsjQ(String cjsjQ) {
        this.cjsjQ = cjsjQ;
    }

    public String getCjsjZ() {
        return cjsjZ;
    }

    public void setCjsjZ(String cjsjZ) {
        this.cjsjZ = cjsjZ;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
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
}
