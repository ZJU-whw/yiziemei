package com.tl.bjts.swgl.cxfw.model.dto.fxgl;

import com.tl.common.ext.model.BaseListDTO;

/**
 * @description 风险商品查询参数对象
 * @author: Mamf
 * @date: 2024/7/12 10:51
 */
public class FxspQueryDTO extends BaseListDTO{

    private String fwlx;

    private String gzmc;

    private String spdm;

        private String spmc;

    private String qxdm;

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
