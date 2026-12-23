package com.tl.bjts.swgl.dzba.model.dto.api;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-03-27
 * 描述：    下载实际退税信息请求DTO
 */
public class SjtsRequestDTO {
    // 开始日期
    private String  strqq;
    // 截止日期
    private String strqz;

    private String nsrsbh;

    private String transno; //流水号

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

    @Override
    public String toString() {
        return "SjtsRequestDTO{" +
                "strqq='" + strqq + '\'' +
                ", strqz='" + strqz + '\'' +
                ", nsrsbh='" + nsrsbh + '\'' +
                ", transno='" + transno + '\'' +
                ", djxh='" + djxh + '\'' +
                '}';
    }
}
