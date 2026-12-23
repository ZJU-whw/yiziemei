package com.tl.bjts.swgl.glfw.model.dto.tseyc;

import com.tl.common.ext.annotation.NotEmpty;

import java.math.BigDecimal;

/**
 * @author ：wanglintao
 * @date ：2024/5/17 10:03
 */
public class TseYcZdqyDeleteDTO {

    private BigDecimal nsrdzdah;

    /**
     * 税务机关代码
     */
    private String swjgDm;

    /**
     * 纳税人识别号
     */
    @NotEmpty(msg = "纳税人识别号不能为空")
    private String nsrsbh;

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
        return "TseYcZdqyDeleteDTO{" +
                "nsrdzdah=" + nsrdzdah +
                ", swjgDm='" + swjgDm + '\'' +
                ", nsrsbh='" + nsrsbh + '\'' +
                '}';
    }
}
