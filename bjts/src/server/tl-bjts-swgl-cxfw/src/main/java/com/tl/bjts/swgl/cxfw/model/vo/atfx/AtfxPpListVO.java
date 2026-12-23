package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.common.ext.annotation.ExcelSetting;

/**
 * @description 同一品牌有两种以上品牌类型查询VO
 * @author: Mamf
 * @date: 2025/12/15 11:40
 */
public class AtfxPpListVO {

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
     * 规格型号提取品牌后的值
     */
    @ExcelSetting(colTitleName = "品牌")
    private String ggxhPp;

    /**
     * 品牌类型（解码后：境内自主品牌/境内收购品牌/境外品牌（贴牌）/境外品牌（其他））
     */
    @ExcelSetting(colTitleName = "品牌类型")
    private String pplx;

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

    public String getGgxhPp() {
        return this.ggxhPp;

    }

    public void setGgxhPp(String ggxhPp) {
        this.ggxhPp = ggxhPp;
    }

    public String getPplx() {
        return this.pplx;

    }

    public void setPplx(String pplx) {
        this.pplx = pplx;
    }
}
