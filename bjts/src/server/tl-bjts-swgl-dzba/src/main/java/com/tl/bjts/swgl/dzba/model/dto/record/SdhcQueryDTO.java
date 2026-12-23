package com.tl.bjts.swgl.dzba.model.dto.record;


import com.tl.bjts.swgl.dzba.model.dto.QueryBaseDTO;

import java.util.Date;

/**
 * @description 审单核查查询条件
 * @author: Mamf
 * @date: 2024/10/11 17:44
 */
public class SdhcQueryDTO extends QueryBaseDTO {

    private Date hcrqQ; // 核查日期起
    private Date hcrqZ; // 核查日期止

    private String hczt;

    private String jcjg;

    private String xdr;

    private String sbnypc;

    private String qxdm;

    private Date releaseStart; // 下达日期起
    private Date releaseEnd; // 下达日期止

    public String getQxdm() {
        return this.qxdm;

    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    public Date getHcrqQ() {
        return this.hcrqQ;

    }

    public void setHcrqQ(Date hcrqQ) {
        this.hcrqQ = hcrqQ;
    }

    public Date getHcrqZ() {
        return this.hcrqZ;

    }

    public void setHcrqZ(Date hcrqZ) {
        this.hcrqZ = hcrqZ;
    }

    public String getHczt() {
        return this.hczt;

    }

    public void setHczt(String hczt) {
        this.hczt = hczt;
    }

    public String getJcjg() {
        return this.jcjg;

    }

    public void setJcjg(String jcjg) {
        this.jcjg = jcjg;
    }

    public String getXdr() {
        return this.xdr;

    }

    public void setXdr(String xdr) {
        this.xdr = xdr;
    }

    public String getSbnypc() {
        return this.sbnypc;

    }

    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc;
    }

    public Date getReleaseStart() {
        return releaseStart;
    }

    public void setReleaseStart(Date releaseStart) {
        this.releaseStart = releaseStart;
    }

    public Date getReleaseEnd() {
        return releaseEnd;
    }

    public void setReleaseEnd(Date releaseEnd) {
        this.releaseEnd = releaseEnd;
    }
}
