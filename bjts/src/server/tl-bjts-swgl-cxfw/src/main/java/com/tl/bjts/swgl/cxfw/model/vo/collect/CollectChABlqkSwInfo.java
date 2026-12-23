package com.tl.bjts.swgl.cxfw.model.vo.collect;

import java.math.BigDecimal;

/**
 * @description 当年分地区出口退（免）税办理情况
 * @author: Mamf
 * @date: 2024/10/15 17:19
 */
public class CollectChABlqkSwInfo {

    private String areaOrMc;

    private String swjgDm;

    private BigDecimal yblTmse;  //当年已办理退（免）税额

    private BigDecimal yblTmseTb; //已办理退（免）税额同比

    private BigDecimal tsjh; //退税计划下达数

    private BigDecimal bltse; //办理退税额

    private BigDecimal bltseTb; //办理退税额同比

    private BigDecimal jhsys; //计划剩余数

    private BigDecimal jhwcl; //计划完成率

    private BigDecimal blmde; //办理免抵额

    private BigDecimal blmdeTb;  //办理免抵额同比

    private BigDecimal tkzy; //剩余可调库资源


    public String getAreaOrMc() {
        return this.areaOrMc;

    }

    public void setAreaOrMc(String areaOrMc) {
        this.areaOrMc = areaOrMc;
    }

    public String getSwjgDm() {
        return this.swjgDm;

    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public BigDecimal getYblTmse() {
        return this.yblTmse;

    }

    public void setYblTmse(BigDecimal yblTmse) {
        this.yblTmse = yblTmse;
    }

    public BigDecimal getYblTmseTb() {
        return this.yblTmseTb;

    }

    public void setYblTmseTb(BigDecimal yblTmseTb) {
        this.yblTmseTb = yblTmseTb;
    }

    public BigDecimal getTsjh() {
        return this.tsjh;

    }

    public void setTsjh(BigDecimal tsjh) {
        this.tsjh = tsjh;
    }

    public BigDecimal getBltse() {
        return this.bltse;

    }

    public void setBltse(BigDecimal bltse) {
        this.bltse = bltse;
    }

    public BigDecimal getBltseTb() {
        return this.bltseTb;

    }

    public void setBltseTb(BigDecimal bltseTb) {
        this.bltseTb = bltseTb;
    }

    public BigDecimal getJhsys() {
        return this.jhsys;

    }

    public void setJhsys(BigDecimal jhsys) {
        this.jhsys = jhsys;
    }

    public BigDecimal getJhwcl() {
        return this.jhwcl;

    }

    public void setJhwcl(BigDecimal jhwcl) {
        this.jhwcl = jhwcl;
    }

    public BigDecimal getBlmde() {
        return this.blmde;

    }

    public void setBlmde(BigDecimal blmde) {
        this.blmde = blmde;
    }

    public BigDecimal getBlmdeTb() {
        return this.blmdeTb;

    }

    public void setBlmdeTb(BigDecimal blmdeTb) {
        this.blmdeTb = blmdeTb;
    }

    public BigDecimal getTkzy() {
        return this.tkzy;

    }

    public void setTkzy(BigDecimal tkzy) {
        this.tkzy = tkzy;
    }
}
