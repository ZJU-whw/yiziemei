package com.tl.bjts.swgl.cxfw.model.dto;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-12-19
 * 描述：
 */
public class NrsdjnoDTO {
    @NotEmpty
    private String nsrdj_no;

    public String getNsrdj_no() {
        return nsrdj_no;
    }

    public void setNsrdj_no(String nsrdj_no) {
        this.nsrdj_no = nsrdj_no;
    }
}
