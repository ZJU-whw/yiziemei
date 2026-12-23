package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.bjts.swgl.general.annotation.Dict;

/**
 * @author : sxf
 * @description : 案头分析，查询企业信息 vo
 * @date : 2025/10/28 11:42
 */
public class AtfxBaseQycxListVO {

    /**
     * 纳税人识别号
     */
    private String nsrsbh;

    /**
     * 纳税人名称
     */
    private String nsrmc;

    /**
     * 退税计算方式
     */
    @Dict("js_mode")
    private String jsmode;

    /**
     * 退税税务机关代码
     */
    private String swjgdm;

    /**
     * 登记序号
     */
    private String djxhJs;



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

    public String getJsmode() {
        return jsmode;
    }

    public void setJsmode(String jsmode) {
        this.jsmode = jsmode;
    }

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getDjxhJs() {
        return djxhJs;
    }

    public void setDjxhJs(String djxhJs) {
        this.djxhJs = djxhJs;
    }

    @Override
    public String toString() {
        return "AtfxBaseQycxListVO{" +
                "nsrsbh='" + nsrsbh + '\'' +
                ", nsrmc='" + nsrmc + '\'' +
                ", jsmode='" + jsmode + '\'' +
                ", swjgdm='" + swjgdm + '\'' +
                ", djxhJs='" + djxhJs + '\'' +
                '}';
    }
}
