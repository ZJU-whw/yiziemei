package com.tl.bjts.swgl.glfw.model.dto.tseyc;

import com.tl.common.ext.annotation.NotEmpty;

import java.math.BigDecimal;

/**
 * @author ：wanglintao
 * @date ：2024/5/16 17:05
 */
public class TseYcZdqyAddDTO {
    /**
     * 纳税人名称
     */
    @NotEmpty(msg = "纳税人名称不能为空")
    private String nsrmc;
    /**
     * 纳税人电子档案号
     */
    private BigDecimal nsrdzdah;

    /**
     * 纳税人识别号
     */
    @NotEmpty(msg = "纳税人识别号不能为空")
    private String nsrsbh;

    /**
     * 税务机关代码
     */
    private String swjgDm;

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public BigDecimal getNsrdzdah() {
        return nsrdzdah;
    }

    public void setNsrdzdah(BigDecimal nsrdzdah) {
        this.nsrdzdah = nsrdzdah;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    @Override
    public String toString() {
        return "TseYcZdqyAddDTO{" +
                "nsrmc='" + nsrmc + '\'' +
                ", nsrdzdah=" + nsrdzdah +
                ", nsrsbh='" + nsrsbh + '\'' +
                ", swjgDm='" + swjgDm + '\'' +
                '}';
    }
}
