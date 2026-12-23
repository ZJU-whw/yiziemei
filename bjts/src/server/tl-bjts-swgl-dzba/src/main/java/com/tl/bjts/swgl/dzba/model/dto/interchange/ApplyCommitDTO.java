package com.tl.bjts.swgl.dzba.model.dto.interchange;

import java.util.Date;

/**
 * @描述: 资格申请提交dto
 * @作者: likun
 * @时间: 2021/3/17 14:20
 */
public class ApplyCommitDTO {
    private Long id;
    private String nsrsbh;
    private Date applyTime; //申请时间
    private Date recordTimeStart;//获取备案任务起始时间（目前不再使用）
    private String contacts;
    private String tel;
    private String address;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public Date getApplyTime() {
        return applyTime;
    }

    public void setApplyTime(Date applyTime) {
        this.applyTime = applyTime;
    }

    public Date getRecordTimeStart() {
        return recordTimeStart;
    }

    public void setRecordTimeStart(Date recordTimeStart) {
        this.recordTimeStart = recordTimeStart;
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
}
