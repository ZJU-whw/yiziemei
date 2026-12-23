package com.tl.bjts.swgl.cxfw.model.dto.ywly;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * 说明：BA_DETAIL 入参（备案详情查询）
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyBaDetailDTO {

    /**
     * 备案ID
     */
    @NotEmpty(msg = "【备案ID】不能为空")
    private String baId;

    public String getBaId() {
        return baId;
    }

    public void setBaId(String baId) {
        this.baId = baId;
    }

    @Override
    public String toString() {
        return "YwlyBaDetailDTO{" +
                "baId='" + baId + '\'' +
                '}';
    }
}
