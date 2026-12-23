package com.tl.bjts.swgl.dzba.model.vo.inspect;

/**
 * @描述: 获取核查任务状态
 * @作者: likun
 * @时间: 2021/4/1 10:32
 */
public class InspectViewStatusVO {
    private Long inspectNo;
    private String nsrsbh;
    private String nsrmc;
    private String status;
    private String contacts;
    private String tel;
    private String address;
    private String inspectRange; //核查单证类型（字典中文）

    public Long getInspectNo() {
        return inspectNo;
    }

    public void setInspectNo(Long inspectNo) {
        this.inspectNo = inspectNo;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getInspectRange() {
        return inspectRange;
    }

    public void setInspectRange(String inspectRange) {
        this.inspectRange = inspectRange;
    }
}
