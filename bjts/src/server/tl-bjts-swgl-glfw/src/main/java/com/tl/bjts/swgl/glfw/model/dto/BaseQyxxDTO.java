package com.tl.bjts.swgl.glfw.model.dto;

import com.tl.common.ext.model.BaseListDTO;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-13
 * 描述：     企业信息基础标识
 */
public class BaseQyxxDTO extends BaseListDTO{

    private String qyhgdm;

    private String nsrsbh;

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }
}
