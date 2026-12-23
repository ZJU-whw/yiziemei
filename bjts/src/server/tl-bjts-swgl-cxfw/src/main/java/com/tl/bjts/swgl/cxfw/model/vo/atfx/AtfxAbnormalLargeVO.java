package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @description 异常大额报关单查询VO
 * @author: Mamf
 * @date: 2025/12/15 12:12
 */
public class AtfxAbnormalLargeVO {

    /**
     * 平均美元值
     */
    @ExcelSetting(colTitleName = "报关平均美元值")
    private BigDecimal mylajPj;

    /**
     * 报关单18位编码对应毛重
     */
    @ExcelSetting(colTitleName = "本报关单美元值")
    private BigDecimal mylaj18;

    /**
     * 出口日期
     */
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "出口日期")
    private Date ckrq1;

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


    public Date getCkrq1() {
        return this.ckrq1;

    }

    public void setCkrq1(Date ckrq1) {
        this.ckrq1 = ckrq1;
    }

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

    public BigDecimal getMylajPj() {
        return this.mylajPj;

    }

    public void setMylajPj(BigDecimal mylajPj) {
        this.mylajPj = mylajPj;
    }

    public BigDecimal getMylaj18() {
        return this.mylaj18;

    }

    public void setMylaj18(BigDecimal mylaj18) {
        this.mylaj18 = mylaj18;
    }

    public BigDecimal getMylaj() {
        return this.mylaj;

    }

    public void setMylaj(BigDecimal mylaj) {
        this.mylaj = mylaj;
    }
}
