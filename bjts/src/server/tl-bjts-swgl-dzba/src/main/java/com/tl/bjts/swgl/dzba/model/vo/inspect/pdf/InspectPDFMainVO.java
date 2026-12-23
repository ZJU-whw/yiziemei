package com.tl.bjts.swgl.dzba.model.vo.inspect.pdf;

/**
 * @描述: 核查税务事项通知书主表数据
 * @作者: likun
 * @时间: 2021/4/5 15:13
 */
public class InspectPDFMainVO {
    private String wszg;//文书字轨
    private String nsrsbh;
    private String nsrmc;
    private String content;//通知书内容
    private String swjgmc;//税务机关名称
    private String xdrq; //下达日期

    public String getWszg() {
        return wszg;
    }

    public void setWszg(String wszg) {
        this.wszg = wszg;
    }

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

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public String getXdrq() {
        return xdrq;
    }

    public void setXdrq(String xdrq) {
        this.xdrq = xdrq;
    }
}
