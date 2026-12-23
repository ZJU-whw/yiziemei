package com.tl.bjts.swgl.cxfw.model.dto.nkgl;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.model.BaseListDTO;

/**
 * @Author whg
 * @create 2024/3/29 9:20
 * @description：
 */
public class NkglSzQueryDTO extends BaseListDTO {

    /**
     * 指标编号
     */
    @NotEmpty(msg = "指标编号不能为空")
    private String zbbh;

    /**
     * 触发时间起
     */
    private String cfsjQ;

    /**
     * 触发时间止
     */
    private String cfsjZ;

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

    /**
     * 处理动作：0-忽略、1-中断
     */
    private String cldz;

    public String getZbbh() {
        return zbbh;
    }

    public void setZbbh(String zbbh) {
        this.zbbh = zbbh;
    }

    public String getCfsjQ() {
        return cfsjQ;
    }

    public void setCfsjQ(String cfsjQ) {
        this.cfsjQ = cfsjQ;
    }

    public String getCfsjZ() {
        return cfsjZ;
    }

    public void setCfsjZ(String cfsjZ) {
        this.cfsjZ = cfsjZ;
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

    public String getCldz() {
        return cldz;
    }

    public void setCldz(String cldz) {
        this.cldz = cldz;
    }
}
