package com.tl.bjts.fetch.data.model.dto.fwzx;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-03-27
 * 描述：     第三方接口---下载下户结果请求DTO
 */
public class XhjgRequestDTO {

    private String nsrsbh;
    private String transno; //登记序号

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getTransno() {
        return transno;
    }

    public void setTransno(String transno) {
        this.transno = transno;
    }
}
