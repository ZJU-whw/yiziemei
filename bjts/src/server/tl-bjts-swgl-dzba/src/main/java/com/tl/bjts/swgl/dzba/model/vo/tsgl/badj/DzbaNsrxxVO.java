package com.tl.bjts.swgl.dzba.model.vo.tsgl.badj;

/**
 * @author : likun
 * @description : 单证备案纳税人信息
 * @date : 2024/6/14 19:02
 */
public class DzbaNsrxxVO {
    // 税号
    private String nsrsbh;
    // 企业海关代码
    private String qyhgdm;
    // 税务机关代码
    private String swjgdm;
    // 税务机关名称
    private String swjgmc;
    // 纳税人名称
    private String nsrmc;
    // 退税计算方式
    private String tsjsfs;
    private String tsjsfsName;
    // 管理类别（分类管理等级）
    private String gllb;

    private String gllbName;
    // 是否单证备案用户 （Y-是  N-否）
    private String dzbaFlag;
    // 单证备案用户联系地址 dzbaFlag=Y时有效
    private String address;
    // 单证备案用户联系人 dzbaFlag=Y时有效
    private String contacts;
    // 单证备案用户联系电话 dzbaFlag=Y时有效
    private String tel;
    // 单证备案登记时间（yyyy-MM-dd） dzbaFlag=Y时有效
    private String applyTime;
    // 启用标志
    private String qybz;

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getTsjsfs() {
        return tsjsfs;
    }

    public void setTsjsfs(String tsjsfs) {
        this.tsjsfs = tsjsfs;
    }

    public String getTsjsfsName() {
        return tsjsfsName;
    }

    public void setTsjsfsName(String tsjsfsName) {
        this.tsjsfsName = tsjsfsName;
    }

    public String getGllb() {
        return gllb;
    }

    public void setGllb(String gllb) {
        this.gllb = gllb;
    }

    public String getGllbName() {
        return gllbName;
    }

    public void setGllbName(String gllbName) {
        this.gllbName = gllbName;
    }

    public String getDzbaFlag() {
        return dzbaFlag;
    }

    public void setDzbaFlag(String dzbaFlag) {
        this.dzbaFlag = dzbaFlag;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContacts() {
        return contacts;
    }

    public void setContacts(String contacts) {
        this.contacts = contacts;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getApplyTime() {
        return applyTime;
    }

    public void setApplyTime(String applyTime) {
        this.applyTime = applyTime;
    }

    public String getQybz() {
        return qybz;
    }

    public void setQybz(String qybz) {
        this.qybz = qybz;
    }

    @Override
    public String toString() {
        return "DzbaNsrxxVO{" +
                "nsrsbh='" + nsrsbh + '\'' +
                ", qyhgdm='" + qyhgdm + '\'' +
                ", swjgdm='" + swjgdm + '\'' +
                ", swjgmc='" + swjgmc + '\'' +
                ", nsrmc='" + nsrmc + '\'' +
                ", tsjsfs='" + tsjsfs + '\'' +
                ", tsjsfsName='" + tsjsfsName + '\'' +
                ", gllb='" + gllb + '\'' +
                ", gllbName='" + gllbName + '\'' +
                ", dzbaFlag='" + dzbaFlag + '\'' +
                ", address='" + address + '\'' +
                ", contacts='" + contacts + '\'' +
                ", tel='" + tel + '\'' +
                ", applyTime='" + applyTime + '\'' +
                ", qybz='" + qybz + '\'' +
                '}';
    }
}
