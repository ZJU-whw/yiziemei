package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @description 出口敏感商品
 * @author: Mamf
 * @date: 2025/12/18 17:14
 */
public class AtfxSensitiveGoodsVO {

    @ExcelSetting(colTitleName = "出口报关单号")
    private String ckbgdh;

    @ExcelSetting(colTitleName = "出口商品代码")
    private String ckspDm;

    @ExcelSetting(colTitleName = "规范申报商品名称")
    private String gfhhgspmc;

    @ExcelSetting(colTitleName = "美元离岸价")
    private BigDecimal mylaj;

    @ExcelSetting(colTitleName = "规则名称")
    private String gzMc;

    @ExcelSetting(colTitleName = "规则描述")
    private String gzFxms;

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

    public BigDecimal getMylaj() {
        return this.mylaj;

    }

    public void setMylaj(BigDecimal mylaj) {
        this.mylaj = mylaj;
    }

    public String getGzMc() {
        return this.gzMc;

    }

    public void setGzMc(String gzMc) {
        this.gzMc = gzMc;
    }

    public String getGzFxms() {
        return this.gzFxms;

    }

    public void setGzFxms(String gzFxms) {
        this.gzFxms = gzFxms;
    }
}
