package com.tl.bjts.swgl.dzba.model.dto.file.inner;

/**
 * @author :wanglintao
 * @description :
 * @date :2025/1/14 20:30
 */
public class BaseContentDTO {

    private String nsrsbh;

    private String flag;

    private String transno;

    private String body;

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public String getTransno() {
        return transno;
    }

    public void setTransno(String transno) {
        this.transno = transno;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    @Override
    public String toString() {
        return "BaseContentDTO{" +
                "nsrsbh='" + nsrsbh + '\'' +
                ", flag='" + flag + '\'' +
                ", transno='" + transno + '\'' +
                ", body='" + body + '\'' +
                '}';
    }
}
