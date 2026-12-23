package com.tl.bjts.fetch.data.model.dto.fwzx;

/**
 * @描述: 退税台账获取报关单dto
 * @作者: likun
 * @时间: 2021/1/22 15:59
 */
public class TstzBgdDto {
      private String nsrsbh;
      private String transno;
      private String requestQ;
      private String requestZ;
      private String gjlx;//归集类型
      private String sssqQ;
      private String sssqZ;
      private String djxh;//登记序号
      private String ymQ;//出口年月起
      private String ymZ;//出口年月止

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

    public String getRequestQ() {
        return requestQ;
    }

    public void setRequestQ(String requestQ) {
        this.requestQ = requestQ;
    }

    public String getRequestZ() {
        return requestZ;
    }

    public void setRequestZ(String requestZ) {
        this.requestZ = requestZ;
    }

    public String getGjlx() {
        return gjlx;
    }

    public void setGjlx(String gjlx) {
        this.gjlx = gjlx;
    }

    public String getSssqQ() {
        return sssqQ;
    }

    public void setSssqQ(String sssqQ) {
        this.sssqQ = sssqQ;
    }

    public String getSssqZ() {
        return sssqZ;
    }

    public void setSssqZ(String sssqZ) {
        this.sssqZ = sssqZ;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getYmQ() {
        return ymQ;
    }

    public void setYmQ(String ymQ) {
        this.ymQ = ymQ;
    }

    public String getYmZ() {
        return ymZ;
    }

    public void setYmZ(String ymZ) {
        this.ymZ = ymZ;
    }
}
