package com.tl.bjts.swgl.dzba.model.dto.inspect.daily;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 日常审单核查-审单核查在办-查看-基础信息
 * @作者: likun
 * @时间: 2022/1/28 16:37
 */
public class InspectDailyBaseinfoDTO {
    @NotEmpty(msg = "【纳税人识别号】不能为空")
    private String nsrsbh; // 税号
    @NotEmpty(msg = "【申报业务种类】不能为空")
    private String sbywzl; // 申报业务种类
    @NotEmpty(msg = "【申报年月批次】不能为空")
    private String sbnypc; // 申报年月批次
    @NotEmpty(msg = "【备案类型】不能为空")
    private String balxName; // 备案类型
    @NotEmpty(msg = "【核查业务数】不能为空")
    private Integer ywsTotal; // 核查业务数
    @NotEmpty(msg = "【在办业务数】不能为空")
    private Integer ywsWork; // 	在办业务数

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public void setSbywzl(String sbywzl) {
        this.sbywzl = sbywzl;
    }

    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc;
    }

    public void setBalxName(String balxName) {
        this.balxName = balxName;
    }

    public void setYwsTotal(Integer ywsTotal) {
        this.ywsTotal = ywsTotal;
    }

    public void setYwsWork(Integer ywsWork) {
        this.ywsWork = ywsWork;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public String getSbywzl() {
        return sbywzl;
    }

    public String getSbnypc() {
        return sbnypc;
    }

    public String getBalxName() {
        return balxName;
    }

    public Integer getYwsTotal() {
        return ywsTotal;
    }

    public Integer getYwsWork() {
        return ywsWork;
    }

    @Override
    public String toString() {
        return "InspectDailyBaseinfoDTO{" +
                "nsrsbh='" + nsrsbh + '\'' +
                ", sbywzl='" + sbywzl + '\'' +
                ", sbnypc='" + sbnypc + '\'' +
                ", balxName='" + balxName + '\'' +
                ", ywsTotal=" + ywsTotal +
                ", ywsWork=" + ywsWork +
                '}';
    }
}
