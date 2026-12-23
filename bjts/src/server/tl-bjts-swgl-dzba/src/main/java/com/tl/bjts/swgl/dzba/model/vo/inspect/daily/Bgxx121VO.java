package com.tl.bjts.swgl.dzba.model.vo.inspect.daily;

import java.math.BigDecimal;

/**
 * @描述: 121指标报关单信息VO（外贸企业+生产企业合并版本）
 * @作者: likun
 * @时间: 2026/9/22
 */
public class Bgxx121VO {

    /** 企业登记序号 */
    private String djxh;

    /** 报关单号（18位归并号） */
    private String bgdhgbh;

    /** 关联号（外贸企业） */
    private String glh;

    /** 代理证明号/领货凭证号（外贸企业） */
    private String dlzmh;

    /** 代理出口货物证明号/领货凭证号（生产企业） */
    private String dlckhwzmhm;

    /** 特殊模式下单方式代码 */
    private String tmsjsffDm;

    /** 免抵退按钮 */
    private BigDecimal mylaj;

    /** 商品大类代码 */
    private String spdlDm;

    /** 出库日期 */
    private String ckrq1;

    /** 运输方式代码 */
    private String ysfsDm;

    /** 收货单位所在 */
    private String hzdwdqDm;

    /** 海关进口口岸代码 */
    private String hggqkaDm;

    /** 征税MD管地所代码 */
    private String zzmdgdqszDm;

    /** 出口发票号 */
    private String ckfph;

    /** 提运单号 */
    private String tydh;

    /** 供货方纳税人识别号（外贸企业） */
    private String ghfnsrsbh1;

    /** 进货凭证号（外贸企业） */
    private String jhpzh;

    /** 备注 */
    private String bz;

    // ==================== Getter/Setter ====================

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getBgdhgbh() {
        return bgdhgbh;
    }

    public void setBgdhgbh(String bgdhgbh) {
        this.bgdhgbh = bgdhgbh;
    }

    public String getGlh() {
        return glh;
    }

    public void setGlh(String glh) {
        this.glh = glh;
    }

    public String getDlzmh() {
        return dlzmh;
    }

    public void setDlzmh(String dlzmh) {
        this.dlzmh = dlzmh;
    }

    public String getDlckhwzmhm() {
        return dlckhwzmhm;
    }

    public void setDlckhwzmhm(String dlckhwzmhm) {
        this.dlckhwzmhm = dlckhwzmhm;
    }

    public String getTmsjsffDm() {
        return tmsjsffDm;
    }

    public void setTmsjsffDm(String tmsjsffDm) {
        this.tmsjsffDm = tmsjsffDm;
    }

    public BigDecimal getMylaj() {
        return mylaj;
    }

    public void setMylaj(BigDecimal mylaj) {
        this.mylaj = mylaj;
    }

    public String getSpdlDm() {
        return spdlDm;
    }

    public void setSpdlDm(String spdlDm) {
        this.spdlDm = spdlDm;
    }

    public String getCkrq1() {
        return ckrq1;
    }

    public void setCkrq1(String ckrq1) {
        this.ckrq1 = ckrq1;
    }

    public String getYsfsDm() {
        return ysfsDm;
    }

    public void setYsfsDm(String ysfsDm) {
        this.ysfsDm = ysfsDm;
    }

    public String getHzdwdqDm() {
        return hzdwdqDm;
    }

    public void setHzdwdqDm(String hzdwdqDm) {
        this.hzdwdqDm = hzdwdqDm;
    }

    public String getHggqkaDm() {
        return hggqkaDm;
    }

    public void setHggqkaDm(String hggqkaDm) {
        this.hggqkaDm = hggqkaDm;
    }

    public String getZzmdgdqszDm() {
        return zzmdgdqszDm;
    }

    public void setZzmdgdqszDm(String zzmdgdqszDm) {
        this.zzmdgdqszDm = zzmdgdqszDm;
    }

    public String getCkfph() {
        return ckfph;
    }

    public void setCkfph(String ckfph) {
        this.ckfph = ckfph;
    }

    public String getTydh() {
        return tydh;
    }

    public void setTydh(String tydh) {
        this.tydh = tydh;
    }

    public String getGhfnsrsbh1() {
        return ghfnsrsbh1;
    }

    public void setGhfnsrsbh1(String ghfnsrsbh1) {
        this.ghfnsrsbh1 = ghfnsrsbh1;
    }

    public String getJhpzh() {
        return jhpzh;
    }

    public void setJhpzh(String jhpzh) {
        this.jhpzh = jhpzh;
    }

    public String getBz() {
        return bz;
    }

    public void setBz(String bz) {
        this.bz = bz;
    }
}
