package com.tl.bjts.swgl.cxfw.model.dto.tsgz;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @Author whg
 * @create 2023/10/19 11:35
 * @description：
 */
public class TsgzSecESingleMxDTO {

    /**
     * 内控业务关键字
     */
    @NotEmpty(msg = "内控业务关键字不能为空")
    private String uuid;

    /**
     * 内控指标编号
     */
    @NotEmpty(msg = "内控指标编号不能为空")
    private String nkzbbh;

    /**
     * 税务机关代码
     */
    private String swjgDm;

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getNkzbbh() {
        return nkzbbh;
    }

    public void setNkzbbh(String nkzbbh) {
        this.nkzbbh = nkzbbh;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }
}
