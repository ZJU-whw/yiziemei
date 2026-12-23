package com.tl.bjts.swgl.cxfw.model.dto.tzapi;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.model.BaseListDTO;

import java.util.Date;

/**
 * @author: Mamf
 * @date: 2026-01-08
 * @description: 年度单证核查立项-查询
 */
public class InspectYearQueryDTO extends BaseListDTO {
    private String swjgdm;
    private String nsrsbh;

    @NotEmpty(msg = "立项日期起止区间必填")
    private Date lxrqQ;

    @NotEmpty(msg = "立项日期起止区间必填")
    private Date lxrqZ;


    public String getSwjgdm() {
        return this.swjgdm;

    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getNsrsbh() {
        return this.nsrsbh;

    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public Date getLxrqQ() {
        return this.lxrqQ;

    }

    public void setLxrqQ(Date lxrqQ) {
        this.lxrqQ = lxrqQ;
    }

    public Date getLxrqZ() {
        return this.lxrqZ;

    }

    public void setLxrqZ(Date lxrqZ) {
        this.lxrqZ = lxrqZ;
    }
}
