package com.tl.bjts.swgl.glfw.model.dto.tseyc;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.RegexCheck;

import java.math.BigDecimal;

/**
 * @author ：wanglintao
 * @date ：2024/5/17 9:33
 */
public class TseYcZdqyUpdateDTO {

    private BigDecimal nsrdzdah;

    /**
     * 启用标记
     */
    @NotEmpty(msg = "启用标记不能为空")
    @RegexCheck(pattern = "^(Y|N)$",msg = "启用标记不正确")
    private String qybj;
    /**
     * 重点户标志
     */
    @NotEmpty(msg = "重点户标志不能为空")
    @RegexCheck(pattern = "^(Y|N)$",msg = "重点户标志不正确")
    private String zdhbz;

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

    public String getQybj() {
        return qybj;
    }

    public void setQybj(String qybj) {
        this.qybj = qybj;
    }

    public String getZdhbz() {
        return zdhbz;
    }

    public void setZdhbz(String zdhbz) {
        this.zdhbz = zdhbz;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    @Override
    public String toString() {
        return "TseYcZdqyUpdateDTO{" +
                "nsrdzdah=" + nsrdzdah +
                ", qybj='" + qybj + '\'' +
                ", zdhbz='" + zdhbz + '\'' +
                ", nsrsbh='" + nsrsbh + '\'' +
                '}';
    }
}
