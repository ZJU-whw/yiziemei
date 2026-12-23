package com.tl.bjts.swgl.cxfw.model.vo.fxgl;

import com.tl.bjts.swgl.general.annotation.Dict;

/**
 * @description 风险应对纳税人视图对象
 * @author: Mamf
 * @date: 2024/7/25 14:19
 */
public class FxysNsrVo {
    private String shxyno;

    private String nsrmc;

    @Dict("qylx_dm")
    private String qylx;

    public String getQylx() {
        return this.qylx;

    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public String getShxyno() {
        return this.shxyno;

    }

    public void setShxyno(String shxyno) {
        this.shxyno = shxyno;
    }

    public String getNsrmc() {
        return this.nsrmc;

    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }
}
