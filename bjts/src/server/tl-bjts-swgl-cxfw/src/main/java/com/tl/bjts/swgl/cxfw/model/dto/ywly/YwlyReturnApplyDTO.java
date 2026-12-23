package com.tl.bjts.swgl.cxfw.model.dto.ywly;

import java.util.List;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * 说明：BA_RETURN_APPLY 入参（申请回退）
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyReturnApplyDTO {

    /**
     * 备案ID数组
     */
    @NotEmpty(msg = "【备案ID列表】不能为空")
    private List<String> baIds;

    /**
     * 回退原因
     */
    @NotEmpty(msg = "【回退原因】不能为空")
    private String htyy;

    public List<String> getBaIds() {
        return baIds;
    }

    public void setBaIds(List<String> baIds) {
        this.baIds = baIds;
    }

    public String getHtyy() {
        return htyy;
    }

    public void setHtyy(String htyy) {
        this.htyy = htyy;
    }

    @Override
    public String toString() {
        return "YwlyReturnApplyDTO{" +
                "baIds=" + baIds +
                ", htyy='" + htyy + '\'' +
                '}';
    }
}
