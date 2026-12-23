package com.tl.bjts.swgl.dzba.model.vo.inspect.daily;

/**
 * @描述: 日常审单核查-基础信息返回
 * @作者: likun
 * @时间: 2022/1/28 16:11
 */
public class InspectDailyBaseinfoVO {
    private String swjgmc; //税务机关
    private String nsrsbh; //纳税人识别号
    private String nsrmc; //企业名称
    private String sbywzl; //申报业务种类
    private String sbnypc; //申报年月批次
    private String balxName; //备案类型
    private String statusName; //状态

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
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

    public String getSbywzl() {
        return sbywzl;
    }

    public void setSbywzl(String sbywzl) {
        this.sbywzl = sbywzl;
    }

    public String getSbnypc() {
        return sbnypc;
    }

    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc;
    }

    public String getBalxName() {
        return balxName;
    }

    public void setBalxName(String balxName) {
        this.balxName = balxName;
    }

    public String getStatusName() {
        return statusName;
    }

    public void setStatusName(String statusName) {
        this.statusName = statusName;
    }
}
