package com.tl.bjts.swgl.cxfw.model.dto;

import com.tl.common.ext.model.BaseListDTO;

import java.util.Date;
import java.util.List;

/**
 * @author: Mamf
 * @date: 2022/6/28
 * @description
 */
public class ZbrwCxDTO extends BaseListDTO{

    private  String swjgdm;

    private String  qybs;

    private List<String> gllbs;

    private Date slrqQ;

    private Date slrqZ;

    private String blqx;

    private String qxdm;

    public String getQxdm() {
        return this.qxdm;

    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    public String getSwjgdm() {
        return this.swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getQybs() {
        return this.qybs;
    }

    public void setQybs(String qybs) {
        this.qybs = qybs;
    }

    public List<String> getGllbs() {
        return this.gllbs;

    }

    public void setGllbs(List<String> gllbs) {
        this.gllbs = gllbs;
    }

    public Date getSlrqQ() {
        return this.slrqQ;

    }

    public void setSlrqQ(Date slrqQ) {
        this.slrqQ = slrqQ;
    }

    public Date getSlrqZ() {
        return this.slrqZ;

    }

    public void setSlrqZ(Date slrqZ) {
        this.slrqZ = slrqZ;
    }

    public String getBlqx() {
        return this.blqx;

    }

    public void setBlqx(String blqx) {
        this.blqx = blqx;
    }
}
