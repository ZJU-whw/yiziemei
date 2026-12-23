package com.tl.bjts.swgl.dzba.model.bo;


/**
 * @author : likun
 * @description : 用于纳税人备案登记业务对象
 * @date : 2024/7/9 14:38
 */
public class NsrxxEdocApplyBO {
    private String nsrsbh;
    // 登记序号
    private String djxh;
    // 备案登记审核结果
    private String result;

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    @Override
    public String toString() {
        return "NsrxxEdocApplyBO{" +
                "nsrsbh='" + nsrsbh + '\'' +
                ", djxh='" + djxh + '\'' +
                ", result='" + result + '\'' +
                '}';
    }
}
