package com.tl.bjts.swgl.glfw.model.dto;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.model.BaseListDTO;

public class YwyQrDTO extends BaseListDTO {

    /**
     * 纳税人识别号
     */
    @NotEmpty(msg = "纳税人识别号不能为空")
    private String nsrsbh;

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }
}
