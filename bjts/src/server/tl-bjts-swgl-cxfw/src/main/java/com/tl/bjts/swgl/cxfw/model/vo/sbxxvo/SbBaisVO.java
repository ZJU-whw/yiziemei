package com.tl.bjts.swgl.cxfw.model.vo.sbxxvo;

import com.tl.bjts.swgl.general.annotation.Dict;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-12-14
 * 描述：     申报类基础信息返回类
 */
public class SbBaisVO {
    /**
     * 申报业务表代码
     */
    private String sbywbDm;
    /**
     * 申报业务表名称
     */
    @Dict("ywlx_dm")
    private String sbywbMc;

    private String nsrmc;

    private String qyhgdm;

    private String shxyno;

    private String swjgmc;
    @Dict("qylx_dm")
    private String qylx;
    @Dict("flglcd")
    private String flglcd;

    private String sb_ym;

    private String sb_pc;

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getShxyno() {
        return shxyno;
    }

    public void setShxyno(String shxyno) {
        this.shxyno = shxyno;
    }

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public String getFlglcd() {
        return flglcd;
    }

    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd;
    }

    public String getSb_ym() {
        return sb_ym;
    }

    public void setSb_ym(String sb_ym) {
        this.sb_ym = sb_ym;
    }

    public String getSb_pc() {
        return sb_pc;
    }

    public void setSb_pc(String sb_pc) {
        this.sb_pc = sb_pc;
    }

    public String getSbywbDm() {
        return sbywbDm;
    }

    public void setSbywbDm(String sbywbDm) {
        this.sbywbDm = sbywbDm;
    }

    public String getSbywbMc() {
        return sbywbMc;
    }

    public void setSbywbMc(String sbywbMc) {
        this.sbywbMc = sbywbMc;
    }
}
