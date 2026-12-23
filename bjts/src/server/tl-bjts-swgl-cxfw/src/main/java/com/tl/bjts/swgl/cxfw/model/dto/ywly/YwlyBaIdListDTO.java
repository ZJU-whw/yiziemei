package com.tl.bjts.swgl.cxfw.model.dto.ywly;

import java.util.List;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * 说明：按备案ID批量操作的通用入参（BA_SUBMIT / BA_DELETE）
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyBaIdListDTO {

    /**
     * 备案ID数组
     */
    @NotEmpty(msg = "【备案ID列表】不能为空")
    private List<String> baIds;

    public List<String> getBaIds() {
        return baIds;
    }

    public void setBaIds(List<String> baIds) {
        this.baIds = baIds;
    }

    @Override
    public String toString() {
        return "YwlyBaIdListDTO{" +
                "baIds=" + baIds +
                '}';
    }
}
