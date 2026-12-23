package com.tl.bjts.swgl.dzba.model.dto.inspect.edit;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述:  获取申报年月下的申报批次
 * @作者: likun
 * @时间: 2021/4/6 10:28
 */
public class InspectAvailableSbpcsDTO {
    private String nsrsbh;
    @NotEmpty(msg = "申报业务种类不能为空")
    private String sbywzl;
    @NotEmpty(msg = "申报年月不能为空")
    private String sssq;

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getSbywzl() {
        return sbywzl;
    }

    public void setSbywzl(String sbywzl) {
        this.sbywzl = sbywzl;
    }

    public String getSssq() {
        return sssq;
    }

    public void setSssq(String sssq) {
        this.sssq = sssq;
    }
}
