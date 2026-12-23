package com.tl.bjts.swgl.cxfw.model.dto.tsgz;

/**
 * @Author whg
 * @create 2024/1/18 16:09
 * @description：
 */
public class TsgzSecondETreeDTO {

    /**
     * 税务机关代码
     */
    private String swjgDm;

    /**
     * 统计年份，格式yyyy，不传默认当前年份
     */
    private String dataDate;

    /**
     * 内控类型：1-事前、2-事中、3-事后
     */
    private String nklx;

    private String qssj;

    private String jzsj;

    private String qxzt;

    private String cldz;

    private String nkclzt;

    public String getQssj() {
        return this.qssj;

    }

    public void setQssj(String qssj) {
        this.qssj = qssj;
    }

    public String getJzsj() {
        return this.jzsj;

    }

    public void setJzsj(String jzsj) {
        this.jzsj = jzsj;
    }

    public String getQxzt() {
        return this.qxzt;

    }

    public void setQxzt(String qxzt) {
        this.qxzt = qxzt;
    }

    public String getCldz() {
        return this.cldz;

    }

    public void setCldz(String cldz) {
        this.cldz = cldz;
    }

    public String getNkclzt() {
        return this.nkclzt;

    }

    public void setNkclzt(String nkclzt) {
        this.nkclzt = nkclzt;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getDataDate() {
        return dataDate;
    }

    public void setDataDate(String dataDate) {
        this.dataDate = dataDate;
    }

    public String getNklx() {
        return nklx;
    }

    public void setNklx(String nklx) {
        this.nklx = nklx;
    }
}
