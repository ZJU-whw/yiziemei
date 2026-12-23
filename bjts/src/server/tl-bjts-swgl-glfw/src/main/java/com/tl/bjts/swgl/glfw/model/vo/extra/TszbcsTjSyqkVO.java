package com.tl.bjts.swgl.glfw.model.vo.extra;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @描述: 退税指标测算统计-使用情况
 * @作者: likun
 * @时间: 2021/2/20 14:57
 */
public class TszbcsTjSyqkVO {
    private String swjgdm;
    @ExcelSetting(colTitleName = "退税机关",width = 40,isFirst=true)
    private String swjgmc;
    //申报户数
    @ExcelSetting(colTitleName = "申报户数")
    private Integer sbhs;
    //使用户数
    @ExcelSetting(colTitleName = "使用户数")
    private Integer syhs;
    //使用户数占比
    @ExcelSetting(colTitleName = "使用户数占比")
    private BigDecimal syhszb;
    //退税额合计
    @ExcelSetting(colTitleName = "企业填报退税额合计(万元)",width = 25,isLast = true)
    private BigDecimal tsehj;

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public Integer getSbhs() {
        return sbhs;
    }

    public void setSbhs(Integer sbhs) {
        this.sbhs = sbhs;
    }

    public Integer getSyhs() {
        return syhs;
    }

    public void setSyhs(Integer syhs) {
        this.syhs = syhs;
    }

    public BigDecimal getSyhszb() {
        return syhszb;
    }

    public void setSyhszb(BigDecimal syhszb) {
        this.syhszb = syhszb;
    }

    public BigDecimal getTsehj() {
        return tsehj;
    }

    public void setTsehj(BigDecimal tsehj) {
        this.tsehj = tsehj;
    }
}
