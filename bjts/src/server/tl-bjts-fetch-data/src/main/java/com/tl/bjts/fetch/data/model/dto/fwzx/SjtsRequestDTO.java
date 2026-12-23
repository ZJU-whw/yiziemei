package com.tl.bjts.fetch.data.model.dto.fwzx;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-03-27
 * 描述：     第三方接口---下载实际退税信息请求DTO
 */
public class SjtsRequestDTO {

    private String  strqq; //退还书开具日期起
    private String strqz; //退还书开具日期止
    private String nsrsbh;//纳税人识别号
    private String transno;//流水号
    private String djxh;//登记序号

    public String getStrqq() {
        return strqq;
    }

    public void setStrqq(String strqq) {
        this.strqq = strqq;
    }

    public String getStrqz() {
        return strqz;
    }

    public void setStrqz(String strqz) {
        this.strqz = strqz;
    }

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

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }
}
