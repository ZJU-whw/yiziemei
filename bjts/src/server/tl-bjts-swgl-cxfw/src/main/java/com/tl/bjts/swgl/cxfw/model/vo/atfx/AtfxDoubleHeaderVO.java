package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @description 双抬头报关查询VO
 * @author: Mamf
 * @date: 2025/12/15 12:05
 */
public class AtfxDoubleHeaderVO {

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
     * 美元离岸价
     */
    @ExcelSetting(colTitleName = "美元离岸价")
    private BigDecimal mylaj;

    /**
     * 经营单位名称
     */
    @ExcelSetting(colTitleName = "经营单位名称")
    private String jydwmc;

    /**
     * 货主单位名称
     */
    @ExcelSetting(colTitleName = "货主单位名称")
    private String hzdwmc;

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

    public String getJydwmc() {
        return this.jydwmc;

    }

    public void setJydwmc(String jydwmc) {
        this.jydwmc = jydwmc;
    }

    public String getHzdwmc() {
        return this.hzdwmc;

    }

    public void setHzdwmc(String hzdwmc) {
        this.hzdwmc = hzdwmc;
    }
}
