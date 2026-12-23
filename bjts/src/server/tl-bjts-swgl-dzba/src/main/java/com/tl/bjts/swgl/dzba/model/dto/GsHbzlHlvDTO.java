package com.tl.bjts.swgl.dzba.model.dto;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 税务汇率请求对象
 * @作者: likun
 * @时间: 2022/11/10 15:02
 */
public class GsHbzlHlvDTO {
    // 汇率年月
    @NotEmpty(msg = "汇率年月不能为空")
    private String hlYm;

    public String getHlYm() {
        return hlYm;
    }

    public void setHlYm(String hlYm) {
        this.hlYm = hlYm;
    }

    @Override
    public String toString() {
        return "GsHbzlHlvDTO{" +
                "hlYm='" + hlYm + '\'' +
                '}';
    }
}
