package com.tl.bjts.swgl.dzba.model.dto;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @Author：Mamf
 * @Date: 2018/7/11.
 * @Description:
 */
public class BjtsBaseDTO {
    //业务id
    @NotEmpty(msg = "bizid不能为空")
    private String bizid;
    //请求参数报文 json格式
    @NotEmpty(msg = "请求报文content不能为空")
    private String content;
    //流水号
    @NotEmpty(msg = "流水号transno不能为空")
    private String transno;
    //纳税人电子档案号
    private String nsrdzdah;
    //纳税人识别号
    @NotEmpty(msg = "纳税人识别号nsrsbh不能为空")
    private String nsrsbh;

    // base64编码的返回数据
    private String base64Data;

    public String getBizid() {
        return bizid;
    }

    public void setBizid(String bizid) {
        this.bizid = bizid;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTransno() {
        return transno;
    }

    public void setTransno(String transno) {
        this.transno = transno;
    }

    public String getNsrdzdah() {
        return nsrdzdah;
    }

    public void setNsrdzdah(String nsrdzdah) {
        this.nsrdzdah = nsrdzdah;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getBase64Data() {
        return base64Data;
    }

    public void setBase64Data(String base64Data) {
        this.base64Data = base64Data;
    }
}
