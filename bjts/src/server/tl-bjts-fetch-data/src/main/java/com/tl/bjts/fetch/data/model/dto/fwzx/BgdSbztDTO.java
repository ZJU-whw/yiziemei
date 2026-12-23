package com.tl.bjts.fetch.data.model.dto.fwzx;

/**
 * @描述: 报关单申报状态
 * @作者: likun
 * @时间: 2022/1/17 14:19
 */
public class BgdSbztDTO {
    private String djxh; // 登记序号
    private String hgbgdh; // 海关报关单号
    private String tsjsfsDm; // 退税计算方式代码
    private String wmzhfwBz; // 外贸综合服务企业标志

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getHgbgdh() {
        return hgbgdh;
    }

    public void setHgbgdh(String hgbgdh) {
        this.hgbgdh = hgbgdh;
    }

    public String getTsjsfsDm() {
        return tsjsfsDm;
    }

    public void setTsjsfsDm(String tsjsfsDm) {
        this.tsjsfsDm = tsjsfsDm;
    }

    public String getWmzhfwBz() {
        return wmzhfwBz;
    }

    public void setWmzhfwBz(String wmzhfwBz) {
        this.wmzhfwBz = wmzhfwBz;
    }
}
