package com.tl.bjts.swgl.dzba.model.dto.inspect.daily;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.NotNull;

import java.util.Date;

/**
 * @描述: 判断申报年月批次是否在开通单证备案前
 * @作者: likun
 * @时间: 2022/6/29 16:59
 */
public class JudgeSbnypcApplyDTO {
    @NotEmpty(msg = "请求参数【税号】不能为空")
    private String nsrsbh;
    @NotNull(msg = "请求参数【申报日期】不能为空")
    private Date sbrq;

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public Date getSbrq() {
        return sbrq;
    }

    public void setSbrq(Date sbrq) {
        this.sbrq = sbrq;
    }
}
