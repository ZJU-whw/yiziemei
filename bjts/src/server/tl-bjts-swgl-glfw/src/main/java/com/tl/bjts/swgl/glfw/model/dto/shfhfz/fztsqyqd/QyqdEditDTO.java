package com.tl.bjts.swgl.glfw.model.dto.shfhfz.fztsqyqd;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;

/**
 * 说明：企业清单修改
 * 作者：李坤
 * 时间：3/12/20
 */
public class QyqdEditDTO {
    private Long id;
    @MaxLength(length = 32,msg = "【海关代码】最长不能超过32个字符")
    @NotEmpty(msg = "海关代码不能为空")
    private String qyhgdm;
    @MaxLength(length = 32,msg = "【企业名称】最长不能超过100个字符")
    @NotEmpty(msg = "企业名称不能为空")
    private String nsrmc;
    @MaxLength(length = 20,msg = "【受理岗不能为空】最长不能超过20个字符")
    private String slg;
    @MaxLength(length = 20,msg = "【审核岗不能为空】最长不能超过20个字符")
    private String shg;
    @MaxLength(length = 20,msg = "【复审岗不能为空】最长不能超过20个字符")
    private String fhg;
    @MaxLength(length = 20,msg = "【核准岗不能为空】最长不能超过20个字符")
    private String hzg;
    @MaxLength(length = 20,msg = "【发放岗不能为空】最长不能超过20个字符")
    private String ffg;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getSlg() {
        return slg;
    }

    public void setSlg(String slg) {
        this.slg = slg;
    }

    public String getShg() {
        return shg;
    }

    public void setShg(String shg) {
        this.shg = shg;
    }

    public String getFhg() {
        return fhg;
    }

    public void setFhg(String fhg) {
        this.fhg = fhg;
    }

    public String getHzg() {
        return hzg;
    }

    public void setHzg(String hzg) {
        this.hzg = hzg;
    }

    public String getFfg() {
        return ffg;
    }

    public void setFfg(String ffg) {
        this.ffg = ffg;
    }
}
