package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.common.ext.annotation.ExcelSetting;

/**
 * @description 产品电压
 * @author: Mamf
 * @date: 2025/12/15 10:59
 */
public class AtfxCpdyListVO {

    /**
     * 出口报关单号
     */
    @ExcelSetting(colTitleName = "出口报关单号")
    private String ckbgdh;

    /**
     * 出口商品代码
     */
    @ExcelSetting(colTitleName = "商品代码")
    private String ckspDm;

    /**
     * 规范申报商品名称
     */
    @ExcelSetting(colTitleName = "规范化海关商品名称")
    private String gfhhgspmc;

    /**
     * 规格型号
     */
    @ExcelSetting(colTitleName = "规格型号")
    private String ggxh;

    /**
     * 规格型号提取电压后的值
     */
    @ExcelSetting(colTitleName = "产品电压信息")
    private String ggxhDy;

    /**
     * 国家/地区名称
     */
    @ExcelSetting(colTitleName = "出口目的国")
    private String gjhdqmc;

    /**
     * 民用电压
     */
    @ExcelSetting(colTitleName = "出口目的国民用电压")
    private String mydy;

    /**
     * 工业电压
     */
    @ExcelSetting(colTitleName = "出口目的国工业电压")
    private String gydy;

    public String getCkbgdh() {
        return this.ckbgdh;

    }

    public void setCkbgdh(String ckbgdh) {
        this.ckbgdh = ckbgdh;
    }

    public String getCkspDm() {
        return this.ckspDm;

    }

    public void setCkspDm(String ckspDm) {
        this.ckspDm = ckspDm;
    }

    public String getGfhhgspmc() {
        return this.gfhhgspmc;

    }

    public void setGfhhgspmc(String gfhhgspmc) {
        this.gfhhgspmc = gfhhgspmc;
    }

    public String getGgxh() {
        return this.ggxh;

    }

    public void setGgxh(String ggxh) {
        this.ggxh = ggxh;
    }

    public String getGgxhDy() {
        return this.ggxhDy;

    }

    public void setGgxhDy(String ggxhDy) {
        this.ggxhDy = ggxhDy;
    }

    public String getGjhdqmc() {
        return this.gjhdqmc;

    }

    public void setGjhdqmc(String gjhdqmc) {
        this.gjhdqmc = gjhdqmc;
    }

    public String getMydy() {
        return this.mydy;

    }

    public void setMydy(String mydy) {
        this.mydy = mydy;
    }

    public String getGydy() {
        return this.gydy;

    }

    public void setGydy(String gydy) {
        this.gydy = gydy;
    }
}
