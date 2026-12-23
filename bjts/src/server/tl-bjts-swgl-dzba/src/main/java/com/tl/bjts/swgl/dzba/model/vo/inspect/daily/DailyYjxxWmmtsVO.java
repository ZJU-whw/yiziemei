package com.tl.bjts.swgl.dzba.model.vo.inspect.daily;

/**
 * @描述: 预警信息-外贸免退税（不再使用）
 * @作者: likun
 * @时间: 2022/3/2 10:12
 */
public class DailyYjxxWmmtsVO {
    // 商品代码
    private String spdm;
    // 供货方纳税人识别号
    private String ghfnsrsbh;
    // 关联号
    private String glh;

    public String getSpdm() {
        return spdm;
    }

    public void setSpdm(String spdm) {
        this.spdm = spdm;
    }

    public String getGhfnsrsbh() {
        return ghfnsrsbh;
    }

    public void setGhfnsrsbh(String ghfnsrsbh) {
        this.ghfnsrsbh = ghfnsrsbh;
    }

    public String getGlh() {
        return glh;
    }

    public void setGlh(String glh) {
        this.glh = glh;
    }
}
