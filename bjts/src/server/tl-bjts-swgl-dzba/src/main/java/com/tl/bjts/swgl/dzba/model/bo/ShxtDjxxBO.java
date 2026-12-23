package com.tl.bjts.swgl.dzba.model.bo;

import java.util.Date;

/**
 * @author : likun
 * @description : 金三用户登记信息业务对象，与tl_tssh.glxt_bb_shxt_djxx表字段对应
 * @date : 2024/12/10 14:30
 */
public class ShxtDjxxBO {
    /**
     * 退税税务机关代码
     */
    private String swjgdm;
    /**
     *  征管税务机关代码
     */
    private String zgswjgdm;
    /**
     * 审核系统企业标识
     */
    private String cpcode;
    /**
     *  登记序号
     */
    private String djxhJs;
    /**
     * 企业海关代码
     */
    private String qyhgdm;
    /**
     * 税务登记证号
     */
    private String nsrdjno;
    /**
     * 社会信用代码
     */
    private String shxyno;
    /**
     * 纳税人名称
     */
    private String nsrmc;
    /**
     * 企业注册地址
     */
    private String addressZc;
    /**
     * 经营场所
     */
    private String addressJy;
    /**
     *  办税人姓名1
     */
    private String bsy;
    /**
     *  身份证号1
     */
    private String bsyNo;
    /**
     *  办税人电话1
     */
    private String bsyTel;
    /**
     *  办税人姓名2
     */
    private String bsy2;
    /**
     * 身份证号2
     */
    private String bsy2No;
    /**
     * 办税人电话2
     */
    private String bsy2Tel;
    /**
     *  退税计算方式
     */
    private String jsmode;
    /**
     *  企业类型代码
     */
    private String qylx;
    /**
     *  登记注册类型
     */
    private String djzclxJs;
    /**
     *  管理类别
     */
    private String flglcd;
    /**
     * 纳税信用等级
     */
    private String nsxydjJs;
    /**
     *  行业代码（取金三）
     */
    private String hydm;
    /**
     *  退税开户银行
     */
    private String bkname;
    /**
     *  审核系统退库账号
     */
    private String accno;
    /**
     *  是否应税服务
     */
    private String ysfw;
    /**
     *  应税服务代码
     */
    private String ysfwcode;
    /**
     * 运输方式
     */
    private String ysfs;
    /**
     *  研发设计服务
     */
    private String yfsjfw;
    /**
     *  无纸化企业标识
     */
    private String wzhqy;
    /**
     *  水电气企业标识
     */
    private String sdqqy;
    /**
     *  研发机构
     */
    private String yfjg;
    /**
     *  外综服企业标识
     */
    private String wzfqy;
    /**
     *  是否按13号公告做过外综服备案
     */
    private String wzfqy13;
    /**
     * 备案日期
     */
    private Date sqDate;
    /**
     * 备案撤回标识
     */
    private String zxFlag;
    /**
     *  备案撤回日期
     */
    private Date zxDate;
    /**
     *  纳税人状态
     */
    private String nsrztJs;
    /**
     *  首次申报年月
     */
    private String firstSbYm;
    /**
     * 税务登记日期
     */
    private Date swdjDate;
    /**
     * 一般纳税人认定日期
     */
    private Date ybnsrDate;
    /**
     *  法人代表名称
     */
    private String frdbMc;
    /**
     *  法人代表证件类型
     */
    private String frdbZjlx;
    /**
     * 法人代表证明号码
     */
    private String frdbZjhm;
    /**
     * 街道乡镇代码
     */
    private String jdxzDm;
    /**
     * 主管税务所（科、分局）代码
     */
    private String zgswskfjDm;

    /**
     *  tl_tssh数据库用户
     */
    private String dbUserTssh;

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getZgswjgdm() {
        return zgswjgdm;
    }

    public void setZgswjgdm(String zgswjgdm) {
        this.zgswjgdm = zgswjgdm;
    }

    public String getCpcode() {
        return cpcode;
    }

    public void setCpcode(String cpcode) {
        this.cpcode = cpcode;
    }

    public String getDjxhJs() {
        return djxhJs;
    }

    public void setDjxhJs(String djxhJs) {
        this.djxhJs = djxhJs;
    }

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getNsrdjno() {
        return nsrdjno;
    }

    public void setNsrdjno(String nsrdjno) {
        this.nsrdjno = nsrdjno;
    }

    public String getShxyno() {
        return shxyno;
    }

    public void setShxyno(String shxyno) {
        this.shxyno = shxyno;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getAddressZc() {
        return addressZc;
    }

    public void setAddressZc(String addressZc) {
        this.addressZc = addressZc;
    }

    public String getAddressJy() {
        return addressJy;
    }

    public void setAddressJy(String addressJy) {
        this.addressJy = addressJy;
    }

    public String getBsy() {
        return bsy;
    }

    public void setBsy(String bsy) {
        this.bsy = bsy;
    }

    public String getBsyNo() {
        return bsyNo;
    }

    public void setBsyNo(String bsyNo) {
        this.bsyNo = bsyNo;
    }

    public String getBsyTel() {
        return bsyTel;
    }

    public void setBsyTel(String bsyTel) {
        this.bsyTel = bsyTel;
    }

    public String getBsy2() {
        return bsy2;
    }

    public void setBsy2(String bsy2) {
        this.bsy2 = bsy2;
    }

    public String getBsy2No() {
        return bsy2No;
    }

    public void setBsy2No(String bsy2No) {
        this.bsy2No = bsy2No;
    }

    public String getBsy2Tel() {
        return bsy2Tel;
    }

    public void setBsy2Tel(String bsy2Tel) {
        this.bsy2Tel = bsy2Tel;
    }

    public String getJsmode() {
        return jsmode;
    }

    public void setJsmode(String jsmode) {
        this.jsmode = jsmode;
    }

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public String getDjzclxJs() {
        return djzclxJs;
    }

    public void setDjzclxJs(String djzclxJs) {
        this.djzclxJs = djzclxJs;
    }

    public String getFlglcd() {
        return flglcd;
    }

    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd;
    }

    public String getNsxydjJs() {
        return nsxydjJs;
    }

    public void setNsxydjJs(String nsxydjJs) {
        this.nsxydjJs = nsxydjJs;
    }

    public String getHydm() {
        return hydm;
    }

    public void setHydm(String hydm) {
        this.hydm = hydm;
    }

    public String getBkname() {
        return bkname;
    }

    public void setBkname(String bkname) {
        this.bkname = bkname;
    }

    public String getAccno() {
        return accno;
    }

    public void setAccno(String accno) {
        this.accno = accno;
    }

    public String getYsfw() {
        return ysfw;
    }

    public void setYsfw(String ysfw) {
        this.ysfw = ysfw;
    }

    public String getYsfwcode() {
        return ysfwcode;
    }

    public void setYsfwcode(String ysfwcode) {
        this.ysfwcode = ysfwcode;
    }

    public String getYsfs() {
        return ysfs;
    }

    public void setYsfs(String ysfs) {
        this.ysfs = ysfs;
    }

    public String getYfsjfw() {
        return yfsjfw;
    }

    public void setYfsjfw(String yfsjfw) {
        this.yfsjfw = yfsjfw;
    }

    public String getWzhqy() {
        return wzhqy;
    }

    public void setWzhqy(String wzhqy) {
        this.wzhqy = wzhqy;
    }

    public String getSdqqy() {
        return sdqqy;
    }

    public void setSdqqy(String sdqqy) {
        this.sdqqy = sdqqy;
    }

    public String getYfjg() {
        return yfjg;
    }

    public void setYfjg(String yfjg) {
        this.yfjg = yfjg;
    }

    public String getWzfqy() {
        return wzfqy;
    }

    public void setWzfqy(String wzfqy) {
        this.wzfqy = wzfqy;
    }

    public String getWzfqy13() {
        return wzfqy13;
    }

    public void setWzfqy13(String wzfqy13) {
        this.wzfqy13 = wzfqy13;
    }

    public Date getSqDate() {
        return sqDate;
    }

    public void setSqDate(Date sqDate) {
        this.sqDate = sqDate;
    }

    public String getZxFlag() {
        return zxFlag;
    }

    public void setZxFlag(String zxFlag) {
        this.zxFlag = zxFlag;
    }

    public Date getZxDate() {
        return zxDate;
    }

    public void setZxDate(Date zxDate) {
        this.zxDate = zxDate;
    }

    public String getNsrztJs() {
        return nsrztJs;
    }

    public void setNsrztJs(String nsrztJs) {
        this.nsrztJs = nsrztJs;
    }

    public String getFirstSbYm() {
        return firstSbYm;
    }

    public void setFirstSbYm(String firstSbYm) {
        this.firstSbYm = firstSbYm;
    }

    public Date getSwdjDate() {
        return swdjDate;
    }

    public void setSwdjDate(Date swdjDate) {
        this.swdjDate = swdjDate;
    }

    public Date getYbnsrDate() {
        return ybnsrDate;
    }

    public void setYbnsrDate(Date ybnsrDate) {
        this.ybnsrDate = ybnsrDate;
    }

    public String getFrdbMc() {
        return frdbMc;
    }

    public void setFrdbMc(String frdbMc) {
        this.frdbMc = frdbMc;
    }

    public String getFrdbZjlx() {
        return frdbZjlx;
    }

    public void setFrdbZjlx(String frdbZjlx) {
        this.frdbZjlx = frdbZjlx;
    }

    public String getFrdbZjhm() {
        return frdbZjhm;
    }

    public void setFrdbZjhm(String frdbZjhm) {
        this.frdbZjhm = frdbZjhm;
    }

    public String getJdxzDm() {
        return jdxzDm;
    }

    public void setJdxzDm(String jdxzDm) {
        this.jdxzDm = jdxzDm;
    }

    public String getZgswskfjDm() {
        return zgswskfjDm;
    }

    public void setZgswskfjDm(String zgswskfjDm) {
        this.zgswskfjDm = zgswskfjDm;
    }

    public String getDbUserTssh() {
        return dbUserTssh;
    }

    public void setDbUserTssh(String dbUserTssh) {
        this.dbUserTssh = dbUserTssh;
    }

    @Override
    public String toString() {
        return "ShxtDjxxBO{" +
                "swjgdm='" + swjgdm + '\'' +
                ", zgswjgdm='" + zgswjgdm + '\'' +
                ", cpcode='" + cpcode + '\'' +
                ", djxhJs='" + djxhJs + '\'' +
                ", qyhgdm='" + qyhgdm + '\'' +
                ", nsrdjno='" + nsrdjno + '\'' +
                ", shxyno='" + shxyno + '\'' +
                ", nsrmc='" + nsrmc + '\'' +
                ", addressZc='" + addressZc + '\'' +
                ", addressJy='" + addressJy + '\'' +
                ", bsy='" + bsy + '\'' +
                ", bsyNo='" + bsyNo + '\'' +
                ", bsyTel='" + bsyTel + '\'' +
                ", bsy2='" + bsy2 + '\'' +
                ", bsy2No='" + bsy2No + '\'' +
                ", bsy2Tel='" + bsy2Tel + '\'' +
                ", jsmode='" + jsmode + '\'' +
                ", qylx='" + qylx + '\'' +
                ", djzclxJs='" + djzclxJs + '\'' +
                ", flglcd='" + flglcd + '\'' +
                ", nsxydjJs='" + nsxydjJs + '\'' +
                ", hydm='" + hydm + '\'' +
                ", bkname='" + bkname + '\'' +
                ", accno='" + accno + '\'' +
                ", ysfw='" + ysfw + '\'' +
                ", ysfwcode='" + ysfwcode + '\'' +
                ", ysfs='" + ysfs + '\'' +
                ", yfsjfw='" + yfsjfw + '\'' +
                ", wzhqy='" + wzhqy + '\'' +
                ", sdqqy='" + sdqqy + '\'' +
                ", yfjg='" + yfjg + '\'' +
                ", wzfqy='" + wzfqy + '\'' +
                ", wzfqy13='" + wzfqy13 + '\'' +
                ", sqDate=" + sqDate +
                ", zxFlag='" + zxFlag + '\'' +
                ", zxDate=" + zxDate +
                ", nsrztJs='" + nsrztJs + '\'' +
                ", firstSbYm='" + firstSbYm + '\'' +
                ", swdjDate=" + swdjDate +
                ", ybnsrDate=" + ybnsrDate +
                ", frdbMc='" + frdbMc + '\'' +
                ", frdbZjlx='" + frdbZjlx + '\'' +
                ", frdbZjhm='" + frdbZjhm + '\'' +
                ", jdxzDm='" + jdxzDm + '\'' +
                ", zgswskfjDm='" + zgswskfjDm + '\'' +
                '}';
    }
}
