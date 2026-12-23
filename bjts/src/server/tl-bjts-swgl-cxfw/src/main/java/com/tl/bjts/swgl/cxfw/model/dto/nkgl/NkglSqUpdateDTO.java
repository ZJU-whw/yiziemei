package com.tl.bjts.swgl.cxfw.model.dto.nkgl;

import com.tl.common.ext.annotation.NotEmpty;

import java.util.Date;

/**
 * @Author whg
 * @create 2024/4/1 14:15
 * @description：
 */
public class NkglSqUpdateDTO {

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
     * 取消原因说明
     */
    @NotEmpty(msg = "取消原因说明不能为空")
    private String qxyysm;

    /**
     * 税务机关代码
     */
    private String swjgDm;

    /**
     * 取消人员
     */
    private String qxry;

    /**
     * 取消时间
     */
    private Date qxsj;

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

    public String getQxyysm() {
        return qxyysm;
    }

    public void setQxyysm(String qxyysm) {
        this.qxyysm = qxyysm;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getQxry() {
        return qxry;
    }

    public void setQxry(String qxry) {
        this.qxry = qxry;
    }

    public Date getQxsj() {
        return qxsj;
    }

    public void setQxsj(Date qxsj) {
        this.qxsj = qxsj;
    }
}
