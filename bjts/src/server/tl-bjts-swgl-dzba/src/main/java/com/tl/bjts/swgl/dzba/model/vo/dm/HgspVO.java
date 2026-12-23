package com.tl.bjts.swgl.dzba.model.vo.dm;

/**
 * @描述: 海关商品信息
 * @作者: likun
 * @时间: 2022/2/28 13:47
 */
public class HgspVO {
    private String spdm; // 商品代码
    private String spmc; // 商品名称

    public String getSpdm() {
        return spdm;
    }

    public void setSpdm(String spdm) {
        this.spdm = spdm;
    }

    public String getSpmc() {
        return spmc;
    }

    public void setSpmc(String spmc) {
        this.spmc = spmc;
    }
}
