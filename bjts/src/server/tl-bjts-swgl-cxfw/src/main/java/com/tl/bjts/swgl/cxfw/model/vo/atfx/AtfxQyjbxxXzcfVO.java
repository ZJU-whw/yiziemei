package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.math.BigDecimal;

/**
 * @author : sxf
 * @description : 案头分析-企业基本信息-行政处罚信息
 * @date : 2025/10/30 14:10
 */
public class AtfxQyjbxxXzcfVO {

    /**
     * 税务行政处罚决定书UUID
     * 简易处罚取SWXZCFJDSJYUUID
     * 不予处罚取BYSWXZCFJDSUUID
     */
    private String swxzcfjdsuuid;

    /**
     * 税收违法行为登记UUID
     */
    private String sswfxwdjuuid;

    /**
     * 登记序号
     */
    private String djxh;

    /**
     * 数据类型(处罚决定/简易处罚决定/不予处罚决定)
     */
    private String sjlx;

    /**
     * 文号
     */
    private String wh;

    /**
     * 文书制作日期
     */
    private String wszzrq;

    /**
     * 违法事实
     * 不予处罚取JCNR
     */
    private String wfss;

    /**
     * 违法手段
     * 简易处罚取WFSD_DM字段对应名称，参考HX_DM_QG.DM_ GY_SSWFLX
     *     不予处罚null
     */
    private String wfsd;

    /**
     * 税务行政处罚依据
     * 简易处罚取CFYJ
     *             不予处罚取YJ_1
     */
    private String swxzcfyj;

    /**
     * 处罚决定
     * 不予处罚为BYCFLY
     */
    private String cfjd;

    /**
     * 应缴罚款金额
     *             简易处罚取FK_1
     *     不予处罚为null
     */
    private BigDecimal yjfkje;


    public String getSwxzcfjdsuuid() {
        return swxzcfjdsuuid;
    }

    public void setSwxzcfjdsuuid(String swxzcfjdsuuid) {
        this.swxzcfjdsuuid = swxzcfjdsuuid;
    }

    public String getSswfxwdjuuid() {
        return sswfxwdjuuid;
    }

    public void setSswfxwdjuuid(String sswfxwdjuuid) {
        this.sswfxwdjuuid = sswfxwdjuuid;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getSjlx() {
        return sjlx;
    }

    public void setSjlx(String sjlx) {
        this.sjlx = sjlx;
    }

    public String getWh() {
        return wh;
    }

    public void setWh(String wh) {
        this.wh = wh;
    }

    public String getWszzrq() {
        return wszzrq;
    }

    public void setWszzrq(String wszzrq) {
        this.wszzrq = wszzrq;
    }

    public String getWfss() {
        return wfss;
    }

    public void setWfss(String wfss) {
        this.wfss = wfss;
    }

    public String getWfsd() {
        return wfsd;
    }

    public void setWfsd(String wfsd) {
        this.wfsd = wfsd;
    }

    public String getSwxzcfyj() {
        return swxzcfyj;
    }

    public void setSwxzcfyj(String swxzcfyj) {
        this.swxzcfyj = swxzcfyj;
    }

    public String getCfjd() {
        return cfjd;
    }

    public void setCfjd(String cfjd) {
        this.cfjd = cfjd;
    }

    public BigDecimal getYjfkje() {
        return yjfkje;
    }

    public void setYjfkje(BigDecimal yjfkje) {
        this.yjfkje = yjfkje;
    }


    @Override
    public String toString() {
        return "AtfxQyjbxxXzcfVO{" +
                "swxzcfjdsuuid='" + swxzcfjdsuuid + '\'' +
                ", sswfxwdjuuid='" + sswfxwdjuuid + '\'' +
                ", djxh='" + djxh + '\'' +
                ", sjlx='" + sjlx + '\'' +
                ", wh='" + wh + '\'' +
                ", wszzrq='" + wszzrq + '\'' +
                ", wfss='" + wfss + '\'' +
                ", wfsd='" + wfsd + '\'' +
                ", swxzcfyj='" + swxzcfyj + '\'' +
                ", cfjd='" + cfjd + '\'' +
                ", yjfkje='" + yjfkje + '\'' +
                '}';
    }
}
