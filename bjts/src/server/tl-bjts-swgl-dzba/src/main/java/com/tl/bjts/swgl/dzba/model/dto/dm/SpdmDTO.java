package com.tl.bjts.swgl.dzba.model.dto.dm;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 海关商品代码dto
 * @作者: likun
 * @时间: 2022/2/28 13:53
 */
public class SpdmDTO {
    // 商品代码
    @NotEmpty(msg="商品代码不能为空")
    private String spdm;

    public String getSpdm() {
        return spdm;
    }

    public void setSpdm(String spdm) {
        this.spdm = spdm;
    }
}
