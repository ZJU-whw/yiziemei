package com.tl.bjts.swgl.cxfw.model.dto.fxgl;

import com.tl.common.ext.model.BaseListDTO;

import java.math.BigDecimal;

/**
 * @description 风险商品查询参数对象
 * @author: Mamf
 * @date: 2024/7/12 10:51
 */
public class FxgysQueryDTO extends BaseListDTO{

    private String fwlx; //（1进货电子信息2申报进货明细3同时适用）

    private String gzmc;

    private String ghdqdm;

    private String ghqysh;

    private String ghqymc;

    private String spdm;

    private String spmc;

    private String qxdm;

    private BigDecimal id;

    public BigDecimal getId() {
        return this.id;

    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getQxdm() {
        return this.qxdm;

    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    public String getFwlx() {
        return this.fwlx;

    }

    public void setFwlx(String fwlx) {
        this.fwlx = fwlx;
    }

    public String getGzmc() {
        return this.gzmc;

    }

    public void setGzmc(String gzmc) {
        this.gzmc = gzmc;
    }

    public String getGhdqdm() {
        return this.ghdqdm;

    }

    public void setGhdqdm(String ghdqdm) {
        this.ghdqdm = ghdqdm;
    }

    public String getGhqysh() {
        return this.ghqysh;

    }

    public void setGhqysh(String ghqysh) {
        this.ghqysh = ghqysh;
    }

    public String getGhqymc() {
        return this.ghqymc;

    }

    public void setGhqymc(String ghqymc) {
        this.ghqymc = ghqymc;
    }

    public String getSpdm() {
        return this.spdm;

    }

    public void setSpdm(String spdm) {
        this.spdm = spdm;
    }

    public String getSpmc() {
        return this.spmc;

    }

    public void setSpmc(String spmc) {
        this.spmc = spmc;
    }
}
