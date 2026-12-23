package com.tl.bjts.swgl.dzba.model.dto.inspect.stat;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 单证备案2.0-查询统计(统计条件含有统计年月)
 * @作者: likun
 * @时间: 2022/4/12 16:20
 */
public class InspectTjnyV2DTO {
    // 税务机关代码
    @NotEmpty(msg = "税务机关代码不能为空")
    private String swjgdm;
    // 统计年月起
    @NotEmpty(msg = "统计年月起不能为空")
    private String tjnyStart;
    // 统计年月止
    @NotEmpty(msg = "统计年月止不能为空")
    private String tjnyEnd;

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getTjnyStart() {
        return tjnyStart;
    }

    public void setTjnyStart(String tjnyStart) {
        this.tjnyStart = tjnyStart;
    }

    public String getTjnyEnd() {
        return tjnyEnd;
    }

    public void setTjnyEnd(String tjnyEnd) {
        this.tjnyEnd = tjnyEnd;
    }

    @Override
    public String toString() {
        return "InspectTjnyV2DTO{" +
                "swjgdm='" + swjgdm + '\'' +
                ", tjnyStart='" + tjnyStart + '\'' +
                ", tjnyEnd='" + tjnyEnd + '\'' +
                '}';
    }
}
