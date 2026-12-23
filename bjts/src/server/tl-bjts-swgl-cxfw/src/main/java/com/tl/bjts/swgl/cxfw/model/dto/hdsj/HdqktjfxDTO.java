package com.tl.bjts.swgl.cxfw.model.dto.hdsj;

import java.util.Date;

/**
 * @描述: 函调情况统计分析
 * @作者: likun
 * @时间: 2020/11/9 14:11
 */
public class HdqktjfxDTO {
    private String swjgdm;
    private Date cxrqq; //查询日期起
    private Date cxrqz; //查询日期止

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public Date getCxrqq() {
        return cxrqq;
    }

    public void setCxrqq(Date cxrqq) {
        this.cxrqq = cxrqq;
    }

    public Date getCxrqz() {
        return cxrqz;
    }

    public void setCxrqz(Date cxrqz) {
        this.cxrqz = cxrqz;
    }
}
