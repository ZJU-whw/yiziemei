package com.tl.bjts.swgl.dzba.model.dto.interchange;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 获取纳税人信息
 * @作者: likun
 * @时间: 2021/7/29 18:40
 */
public class NsrsbhDTO {
    @NotEmpty(msg="税号不能为空")
    private String nsrsbh;

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }
}
