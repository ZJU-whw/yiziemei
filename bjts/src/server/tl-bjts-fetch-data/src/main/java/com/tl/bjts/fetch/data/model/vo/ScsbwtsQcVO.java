package com.tl.bjts.fetch.data.model.vo;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-11-06
 * 描述：     首次申报未退税清册
 */
public class ScsbwtsQcVO {

    private String flglcd;

    private String qydm;

    private String shxy_no;

    private String yw_pk_name;

    private String lc_name;
    private String yw_info;
    private String lct_hdid_name;
    private String state;
    private String firing;

    private String  op_date;

    private BigDecimal sbtse;

    private String swcode;


    private String bsy;

    private String bsy_tel;

    private String bsy2;

    private String bsy2_tel;

    private String qyfr;

    private String qyfr_tel;

    private String address;

    public String getBsy() {
        return bsy;
    }

    public void setBsy(String bsy) {
        this.bsy = bsy;
    }

    public String getBsy_tel() {
        return bsy_tel;
    }

    public void setBsy_tel(String bsy_tel) {
        this.bsy_tel = bsy_tel;
    }

    public String getBsy2() {
        return bsy2;
    }

    public void setBsy2(String bsy2) {
        this.bsy2 = bsy2;
    }

    public String getBsy2_tel() {
        return bsy2_tel;
    }

    public void setBsy2_tel(String bsy2_tel) {
        this.bsy2_tel = bsy2_tel;
    }

    public String getQyfr() {
        return qyfr;
    }

    public void setQyfr(String qyfr) {
        this.qyfr = qyfr;
    }

    public String getQyfr_tel() {
        return qyfr_tel;
    }

    public void setQyfr_tel(String qyfr_tel) {
        this.qyfr_tel = qyfr_tel;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getSwcode() {
        return swcode;
    }

    public void setSwcode(String swcode) {
        this.swcode = swcode;
    }

    public String getFlglcd() {
        return flglcd;
    }

    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd;
    }

    public String getQydm() {
        return qydm;
    }

    public void setQydm(String qydm) {
        this.qydm = qydm;
    }

    public String getShxy_no() {
        return shxy_no;
    }

    public void setShxy_no(String shxy_no) {
        this.shxy_no = shxy_no;
    }

    public String getYw_pk_name() {
        return yw_pk_name;
    }

    public void setYw_pk_name(String yw_pk_name) {
        this.yw_pk_name = yw_pk_name;
    }

    public String getLc_name() {
        return lc_name;
    }

    public void setLc_name(String lc_name) {
        this.lc_name = lc_name;
    }

    public String getYw_info() {
        return yw_info;
    }

    public void setYw_info(String yw_info) {
        this.yw_info = yw_info;
    }

    public String getLct_hdid_name() {
        return lct_hdid_name;
    }

    public void setLct_hdid_name(String lct_hdid_name) {
        this.lct_hdid_name = lct_hdid_name;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getFiring() {
        return firing;
    }

    public void setFiring(String firing) {
        this.firing = firing;
    }


    public String getOp_date() {
        return op_date;
    }

    public void setOp_date(String op_date) {
        this.op_date = op_date;
    }

    public BigDecimal getSbtse() {
        return sbtse;
    }

    public void setSbtse(BigDecimal sbtse) {
        this.sbtse = sbtse;
    }
}
