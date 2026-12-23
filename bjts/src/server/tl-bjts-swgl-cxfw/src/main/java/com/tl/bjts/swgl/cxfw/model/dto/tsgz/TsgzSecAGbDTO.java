package com.tl.bjts.swgl.cxfw.model.dto.tsgz;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @Author whg
 * @create 2023/8/31 15:40
 * @description：
 */
public class TsgzSecAGbDTO extends TsgzDTO{

    /**
     * 经济体对应的地区编码
     */
    @NotEmpty(msg = "经济体编码不能为空")
    private String dqCode;

    public String getDqCode() {
        return dqCode;
    }

    public void setDqCode(String dqCode) {
        this.dqCode = dqCode;
    }
}
