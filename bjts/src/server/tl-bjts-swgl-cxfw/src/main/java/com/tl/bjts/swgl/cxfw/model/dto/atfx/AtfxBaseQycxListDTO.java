package com.tl.bjts.swgl.cxfw.model.dto.atfx;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.model.BaseListDTO;

import javax.persistence.Transient;

/**
 * @author : sxf
 * @description : 案头分析，查询企业信息 dto
 * @date : 2025/10/28 11:30
 */
public class AtfxBaseQycxListDTO extends BaseListDTO {

    /**
     * 纳税人识别号
     */
    @NotEmpty(msg = "请输入纳税人识别号")
    private String nsrsbh;

    /**
     * 税务机关代码
     */
    private String swjgdm;

    /**
     * 权限税务机关代码
     */
    private String qxdm;

    public String getQxdm() {
        return this.qxdm;

    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    @Override
    public String toString() {
        return "AtfxBaseQycxListDTO{" +
                "nsrsbh='" + nsrsbh + '\'' +
                "swjgdm='" + swjgdm + '\'' +
                "} " + super.toString();
    }
}
