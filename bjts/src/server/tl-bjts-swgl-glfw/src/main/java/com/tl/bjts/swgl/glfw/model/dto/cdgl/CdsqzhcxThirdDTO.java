package com.tl.bjts.swgl.glfw.model.dto.cdgl;

import com.tl.common.ext.annotation.NotNull;
import com.tl.common.ext.model.BaseListDTO;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-16
 * 描述：
 */
public class CdsqzhcxThirdDTO extends BaseListDTO{
    @NotNull
    private String lcslid;

    private String pzhm;

    private String pzlx;

    public String getLcslid() {
        return lcslid;
    }

    public void setLcslid(String lcslid) {
        this.lcslid = lcslid;
    }

    public String getPzhm() {
        return pzhm;
    }

    public void setPzhm(String pzhm) {
        this.pzhm = pzhm;
    }

    public String getPzlx() {
        return pzlx;
    }

    public void setPzlx(String pzlx) {
        this.pzlx = pzlx;
    }
}
