package com.tl.bjts.swgl.cxfw.model.dto.tsgz;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @Author whg
 * @create 2023/9/26 14:22
 * @description：
 */
public class TsgzSecEMxDTO extends TsgzDTO{

    /**
     * 内控指标编号
     */
    @NotEmpty(msg = "内控指标编号不能为空")
    private String nkzbbh;

    /**
     * 明细状态：0-未完成，1-已完成
     *         0-未取消，1-已取消
     */
    private String nkclzt;

    /**
     * 内控指标类型：1-事前、2-事中、3-事后
     */
    @NotEmpty(msg = "内控指标类型不能为空")
    private String nklx;

    public String getNkzbbh() {
        return nkzbbh;
    }

    public void setNkzbbh(String nkzbbh) {
        this.nkzbbh = nkzbbh;
    }

    public String getNkclzt() {
        return nkclzt;
    }

    public void setNkclzt(String nkclzt) {
        this.nkclzt = nkclzt;
    }

    public String getNklx() {
        return nklx;
    }

    public void setNklx(String nklx) {
        this.nklx = nklx;
    }
}
