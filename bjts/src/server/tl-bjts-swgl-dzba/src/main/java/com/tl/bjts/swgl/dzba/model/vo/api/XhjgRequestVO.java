package com.tl.bjts.swgl.dzba.model.vo.api;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-03-27
 * 描述：     第三方接口---下载下户结果请求
 */
public class XhjgRequestVO {

    private String nsrsbh;

    private String hcyy; //核查原因
    private String hcsj; //核查时间
    private String dcpgyj;  //调查评估意见


    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getHcyy() {
        return hcyy;
    }

    public void setHcyy(String hcyy) {
        this.hcyy = hcyy;
    }

    public String getHcsj() {
        return hcsj;
    }

    public void setHcsj(String hcsj) {
        this.hcsj = hcsj;
    }

    public String getDcpgyj() {
        return dcpgyj;
    }

    public void setDcpgyj(String dcpgyj) {
        this.dcpgyj = dcpgyj;
    }
}
