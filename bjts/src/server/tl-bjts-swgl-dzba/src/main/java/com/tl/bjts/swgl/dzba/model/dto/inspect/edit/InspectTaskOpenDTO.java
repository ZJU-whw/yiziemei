package com.tl.bjts.swgl.dzba.model.dto.inspect.edit;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 获取可用备案业务-前置
 * @作者: likun
 * @时间: 2021/3/29 14:28
 */
public class InspectTaskOpenDTO {
    private Long inspectNo;
    @NotEmpty(msg = "社会信用代码或者海关代码不能为空")
    private String nsrsbh;//企业标识

    public Long getInspectNo() {
        return inspectNo;
    }

    public void setInspectNo(Long inspectNo) {
        this.inspectNo = inspectNo;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }
}
