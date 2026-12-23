package com.tl.bjts.swgl.glfw.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;

public class YwyQrVo {

    /**
     * 主键序号
     */
    private String id;
    /**
     * 企业海关代码
     */
    private String qyhgdm;
    /**
     * 纳税人识别号
     */
    private String nsrsbh;
    /**
     * 企业名称
     */
    private String nsrmc;
    /**
     * 税务机关名称
     */
    private String swjgMc;
    /**
     * 业务员姓名
     */
    private String xm;
    /**
     * 性别
     */
    private String sex;
    /**
     * 证件类型
     */
    private String zjlx;
    /**
     * 证件号码
     */
    private String zjhm;
    /**
     * 手机号码
     */
    private String phone;
    /**
     * 业务员状态
     */
    private String status;
    /**
     * 工作日期起
     */
    //@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private String gzrqQ;
    /**
     * 工作日期止
     */
    //@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private String gzrqZ;
    /**
     * 出口产品范围
     */
    private String ckcpfw;
    /**
     * 是否签订劳动合同
     */
    private String sfqdldht;
    /**
     * 是否代缴社保
     */
    private String sfdjsb;
    /**
     * 业务员来源
     */
    private String ywyly;
    /**
     * 涉及企业户数
     */
    private String sjqyhs;
    /**
     * 是否风险业务员
     */
    private String sffxywy;
    /**
     * 作废标志
     */
    private String zfbz;
    /**
     * 备案状态
     */
    private String bazt;
    /**
     * 退回原因
     */
    private String thyy;
    /**
     * 退回时间
     */
    private String thsj;
    /**
     * 作废时间
     */
    private String zfsj;
    /**
     * 提交时间
     */
    private String tjsj;
    /**
     * 备案时间
     */
    private String basj;
    /**
     * 文件格式，业务处理用
     */
    private String txgs;
    /**
     * base64图片内容，业务处理用
     */
    private byte[] sfzjnr;
    /**
     * 证件照片hash
     */
    private String zjHash;
    /**
     * base64图片内容，业务处理用
     *
     */
    private String sfzjnr64;

    public String getGzrqQ() {
        return this.gzrqQ;

    }

    public void setGzrqQ(String gzrqQ) {
        this.gzrqQ = gzrqQ;
    }

    public String getGzrqZ() {
        return this.gzrqZ;

    }

    public void setGzrqZ(String gzrqZ) {
        this.gzrqZ = gzrqZ;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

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

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getSwjgMc() {
        return swjgMc;
    }

    public void setSwjgMc(String swjgMc) {
        this.swjgMc = swjgMc;
    }

    public String getXm() {
        return xm;
    }

    public void setXm(String xm) {
        this.xm = xm;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getZjhm() {
        return zjhm;
    }

    public void setZjhm(String zjhm) {
        this.zjhm = zjhm;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public String getCkcpfw() {
        return ckcpfw;
    }

    public void setCkcpfw(String ckcpfw) {
        this.ckcpfw = ckcpfw;
    }

    public String getSfqdldht() {
        return sfqdldht;
    }

    public void setSfqdldht(String sfqdldht) {
        this.sfqdldht = sfqdldht;
    }

    public String getSfdjsb() {
        return sfdjsb;
    }

    public void setSfdjsb(String sfdjsb) {
        this.sfdjsb = sfdjsb;
    }

    public String getYwyly() {
        return ywyly;
    }

    public void setYwyly(String ywyly) {
        this.ywyly = ywyly;
    }

    public String getSjqyhs() {
        return sjqyhs;
    }

    public void setSjqyhs(String sjqyhs) {
        this.sjqyhs = sjqyhs;
    }

    public String getSffxywy() {
        return sffxywy;
    }

    public void setSffxywy(String sffxywy) {
        this.sffxywy = sffxywy;
    }

    public String getZfbz() {
        return zfbz;
    }

    public void setZfbz(String zfbz) {
        this.zfbz = zfbz;
    }

    public String getBazt() {
        return bazt;
    }

    public void setBazt(String bazt) {
        this.bazt = bazt;
    }

    public String getThyy() {
        return thyy;
    }

    public void setThyy(String thyy) {
        this.thyy = thyy;
    }

    public String getThsj() {
        return thsj;
    }

    public void setThsj(String thsj) {
        this.thsj = thsj;
    }

    public String getZfsj() {
        return zfsj;
    }

    public void setZfsj(String zfsj) {
        this.zfsj = zfsj;
    }

    public String getTjsj() {
        return tjsj;
    }

    public void setTjsj(String tjsj) {
        this.tjsj = tjsj;
    }

    public String getBasj() {
        return basj;
    }

    public void setBasj(String basj) {
        this.basj = basj;
    }

    public String getTxgs() {
        return txgs;
    }

    public void setTxgs(String txgs) {
        this.txgs = txgs;
    }

    public String getZjHash() {
        return zjHash;
    }

    public void setZjHash(String zjHash) {
        this.zjHash = zjHash;
    }

    public byte[] getSfzjnr() {
        return sfzjnr;
    }

    public void setSfzjnr(byte[] sfzjnr) {
        this.sfzjnr = sfzjnr;
    }

    public String getSfzjnr64() {
        return sfzjnr64;
    }

    public void setSfzjnr64(String sfzjnr64) {
        this.sfzjnr64 = sfzjnr64;
    }

    public String getZjlx() {
        return zjlx;
    }

    public void setZjlx(String zjlx) {
        this.zjlx = zjlx;
    }
}
