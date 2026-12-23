package com.tl.bjts.swgl.cxfw.model.dto.atfx;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.NotNull;

import java.util.Date;

/**
 * @author : sxf
 * @description : 案头分析台账列表新增
 * @date : 2025/10/28 11:21
 */
public class AtfxTzAddDTO {

    /**
     * 企业纳税人识别号
     */
    @NotEmpty(msg = "【企业纳税人识别号】不能为空")
    private String nsrsbh;

    /**
     * 分析期起
     */
    @NotNull(msg = "【分析期起】不能为空")
    private Date fxqq;

    /**
     * 分析期止
     */
    @NotNull(msg = "【分析期止】不能为空")
    private Date fxqz;

    /**
     * 共同分析人员代码
     */
    private String fxr2Dm;


    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public Date getFxqq() {
        return fxqq;
    }

    public void setFxqq(Date fxqq) {
        this.fxqq = fxqq;
    }

    public Date getFxqz() {
        return fxqz;
    }

    public void setFxqz(Date fxqz) {
        this.fxqz = fxqz;
    }

    public String getFxr2Dm() {
        return fxr2Dm;
    }

    public void setFxr2Dm(String fxr2Dm) {
        this.fxr2Dm = fxr2Dm;
    }


    @Override
    public String toString() {
        return "AtfxTzAddDTO{" +
                "nsrsbh='" + nsrsbh + '\'' +
                ", fxqq=" + fxqq +
                ", fxqz=" + fxqz +
                ", fxr2Dm='" + fxr2Dm + '\'' +
                '}';
    }
}
