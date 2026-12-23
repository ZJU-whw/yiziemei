package com.tl.bjts.swgl.glfw.model.dto.tseyc;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.RegexCheck;
import com.tl.common.ext.model.BaseListDTO;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2024/5/10 16:19
 * @description：
 */
public class TseYcQyBsjgQueryDTO extends BaseListDTO {

    /**
     * 税务机关代码
     */
    private String swjgDm;

    /**
     * 纳税人标识
     */
    private String nsrbs;

    /**
     * 纳税人识别号
     */
    private String nsrsbh;

    /**
     * 纳税人名称
     */
    private String nsrmc;

    /**
     * 年月：yyyyMM
     */
    @RegexCheck(pattern = "^(\\d{4})(\\d{2})$")
    private String tjny;

    /**
     * 退税计算方式：1-生产、2-外贸
     */
    private String tsjsfs;

    /**
     * 企业重点标志：Y-是，N-否
     */
    private String zdbz;

    /**
     * 误差额（范围起始值）
     */
    private BigDecimal wceS;

    /**
     * 误差额（范围终止值）
     */
    private BigDecimal wceE;

    /**
     * 误差率（范围起始值）
     */
    private BigDecimal wclvS;

    /**
     * 误差率（范围终止值）
     */
    private BigDecimal wclvE;

    /**
     * 报送来源 ：bsly    1-易税云单证备案  2-老电局便捷退税
     */
    @NotEmpty
    private String bsly;

    public String getBsly() {
        return this.bsly;

    }

    public void setBsly(String bsly) {
        this.bsly = bsly;
    }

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

    public String getTjny() {
        return tjny;
    }

    public void setTjny(String tjny) {
        this.tjny = tjny;
    }

    public String getTsjsfs() {
        return tsjsfs;
    }

    public void setTsjsfs(String tsjsfs) {
        this.tsjsfs = tsjsfs;
    }

    public String getZdbz() {
        return zdbz;
    }

    public void setZdbz(String zdbz) {
        this.zdbz = zdbz;
    }

    public BigDecimal getWceS() {
        return wceS;
    }

    public void setWceS(BigDecimal wceS) {
        this.wceS = wceS;
    }

    public BigDecimal getWceE() {
        return wceE;
    }

    public void setWceE(BigDecimal wceE) {
        this.wceE = wceE;
    }

    public BigDecimal getWclvS() {
        return wclvS;
    }

    public void setWclvS(BigDecimal wclvS) {
        this.wclvS = wclvS;
    }

    public BigDecimal getWclvE() {
        return wclvE;
    }

    public void setWclvE(BigDecimal wclvE) {
        this.wclvE = wclvE;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
