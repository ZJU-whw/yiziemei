package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.common.ext.annotation.ExcelSetting;

/**
 * @description 相同商品规格型号一致 重量单价异常查询VO
 * @author: Mamf
 * @date: 2025/12/15 11:45
 */
public class AtfxZldjAbnormalVO {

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
     * 报关单重量单价（保留2位小数）
     */
    @ExcelSetting(colTitleName = "重量单价")
    private Double zldjBgd;

    /**
     * 美元离岸价
     */

    private Double allMylaj;

    /**
     * 总净重千克数
     */
    private Double allJzqks;

    /**
     * 平均重量单价（保留2位小数）
     */
    @ExcelSetting(colTitleName = "同商品同规格型号平均重量单价")
    private Double zldjPj;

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

    public Double getZldjBgd() {
        return this.zldjBgd;

    }

    public void setZldjBgd(Double zldjBgd) {
        this.zldjBgd = zldjBgd;
    }

    public Double getAllMylaj() {
        return this.allMylaj;

    }

    public void setAllMylaj(Double allMylaj) {
        this.allMylaj = allMylaj;
    }

    public Double getAllJzqks() {
        return this.allJzqks;

    }

    public void setAllJzqks(Double allJzqks) {
        this.allJzqks = allJzqks;
    }

    public Double getZldjPj() {
        return this.zldjPj;

    }

    public void setZldjPj(Double zldjPj) {
        this.zldjPj = zldjPj;
    }
}
