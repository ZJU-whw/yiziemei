package com.tl.bjts.swgl.glfw.model.dto.tseyc;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @author ：wanglintao
 * @date ：2024/5/17 15:44
 */
public class TseYcQyQueryDTO{

    public TseYcQyQueryDTO() {
        this.rowNum = 20;
    }

    /**
     * 查询条数
     */
    private Integer rowNum;
    /**
     * 税务机关代码
     */
    private String swjgDm;
    /**
     * 纳税人标识
     */
    @NotEmpty(msg = "纳税人标识不能为空")
    private String nsrbs;

    /**
     * 纳税人识别号
     */
    private String nsrsbh;

    /**
     * 纳税人名称
     */
    private String nsrmc;

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getNsrbs() {
        return nsrbs;
    }

    public void setNsrbs(String nsrbs) {
        this.nsrbs = nsrbs;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public Integer getRowNum() {
        return rowNum;
    }

    public void setRowNum(Integer rowNum) {
        this.rowNum = rowNum;
    }

    @Override
    public String toString() {
        return "TseYcQyQueryDTO{" +
                "rowNum=" + rowNum +
                ", swjgDm='" + swjgDm + '\'' +
                ", nsrbs='" + nsrbs + '\'' +
                ", nsrsbh='" + nsrsbh + '\'' +
                ", nsrmc='" + nsrmc + '\'' +
                '}';
    }
}
