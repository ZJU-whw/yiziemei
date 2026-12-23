package com.tl.bjts.swgl.glfw.model.dto;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.NotNull;

import java.util.Date;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-13
 * 描述：
 */
public class BlqyxxwhDTO {

    private Long id;
    @MaxLength(length = 500,msg = "【纳税人税务机关】最长不能超过11个字符")
    @NotEmpty(msg = "纳税人税务机关不能为空")
    private String nsr_swjg_dm;
    @NotEmpty(msg = "事件类型不能为空")
    private String sjlx;
    @NotEmpty(msg = "风险级别不能为空")
    private String fxjb;
    @MaxLength(length = 200,msg = "【不良信息内容】最长不能超过200个字符")
    private String blxxnr;
    @MaxLength(length = 200,msg = "【风险表述】最长不能超过200个字符")
    private String fxms;
    private Date rqq;
    private Date rqz;
    @MaxLength(length = 200,msg = "【备注】最长不能超过200个字符")
    private String bz;
    @MaxLength(length = 20
            ,msg = "【海关代码】最长不能超过20个字符")
    @NotEmpty(msg = "海关代码不能为空")
    private String qyhgdm;
    @MaxLength(length = 21,msg = "【纳税人识别号】最长不能超过11个字符")
    @NotEmpty(msg = "纳税人识别号不能为空")
    private String nsrsbh;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSjlx() {
        return sjlx;
    }

    public void setSjlx(String sjlx) {
        this.sjlx = sjlx;
    }

    public String getFxjb() {
        return fxjb;
    }

    public void setFxjb(String fxjb) {
        this.fxjb = fxjb;
    }

    public String getBlxxnr() {
        return blxxnr;
    }

    public void setBlxxnr(String blxxnr) {
        this.blxxnr = blxxnr;
    }

    public String getFxms() {
        return fxms;
    }

    public void setFxms(String fxms) {
        this.fxms = fxms;
    }

    public Date getRqq() {
        return rqq;
    }

    public void setRqq(Date rqq) {
        this.rqq = rqq;
    }

    public Date getRqz() {
        return rqz;
    }

    public void setRqz(Date rqz) {
        this.rqz = rqz;
    }

    public String getBz() {
        return bz;
    }

    public void setBz(String bz) {
        this.bz = bz;
    }

    public String getNsr_swjg_dm() {
        return nsr_swjg_dm;
    }

    public void setNsr_swjg_dm(String nsr_swjg_dm) {
        this.nsr_swjg_dm = nsr_swjg_dm;
    }

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }
}
