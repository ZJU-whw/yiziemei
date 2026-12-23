package com.tl.bjts.swgl.cxfw.model.dto;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-12-16
 * 描述：
 */
public class LcslidDTO {
    @NotEmpty
    private String lcslid;

    public String getLcslid() {
        return lcslid;
    }

    public void setLcslid(String lcslid) {
        this.lcslid = lcslid;
    }
}
