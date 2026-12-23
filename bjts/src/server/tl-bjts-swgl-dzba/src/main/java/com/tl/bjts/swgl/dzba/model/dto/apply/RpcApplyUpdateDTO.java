package com.tl.bjts.swgl.dzba.model.dto.apply;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @Description: 单证备案申请信息更新
 * @Author: wl
 * @Date: 2021/5/26
*/
public class RpcApplyUpdateDTO {
    private String nsrsbh;
    @NotEmpty(msg = "【联系地址】不能为空")
    private String address;//联系地址
    @NotEmpty(msg = "【联系人】不能为空")
    private String contacts;//联系人
    @NotEmpty(msg = "【联系电话】不能为空")
    private String tel;//联系电话


    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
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
}
