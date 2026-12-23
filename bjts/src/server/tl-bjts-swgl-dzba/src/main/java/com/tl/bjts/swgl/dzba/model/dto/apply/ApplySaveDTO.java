package com.tl.bjts.swgl.dzba.model.dto.apply;

import com.tl.common.ext.annotation.MaxLength;

import java.util.Date;

/**
 * @author : likun
 * @description : 保存单证申请表数据
 * @date : 2024/6/15 10:37
 */
public class ApplySaveDTO {
    private String nsrsbh; // 纳税人识别号
    private Date applyTime; // 申请时间，赋值当前时间
    @MaxLength(length = 500, msg = "【联系地址】最长为%s个字符")
    private String address; // 企业联系地址
    @MaxLength(length = 40, msg = "【联系人】最长为%s个字符")
    private String contacts; // 联系人
    @MaxLength(length = 40, msg = "【联系电话】最长为%s个字符")
    private String tel; // 联系电话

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

    @Override
    public String toString() {
        return "ApplySaveDTO{" +
                "nsrsbh='" + nsrsbh + '\'' +
                ", applyTime=" + applyTime +
                ", address='" + address + '\'' +
                ", contacts='" + contacts + '\'' +
                ", tel='" + tel + '\'' +
                '}';
    }
}
