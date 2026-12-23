package com.tl.bjts.swgl.cxfw.model.dto.ywly;

import java.util.List;

import com.tl.common.ext.annotation.NeedCheck;
import com.tl.common.ext.annotation.NotEmpty;

/**
 * 说明：BA_SAVE 入参（批量保存备案）
 * 说明：单条也用数组传入
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyBaSaveDTO {

    /**
     * 备案信息体数组
     */
    @NotEmpty(msg = "【备案信息列表】不能为空")
    @NeedCheck
    private List<YwlyBaInfoDTO> list;

    public List<YwlyBaInfoDTO> getList() {
        return list;
    }

    public void setList(List<YwlyBaInfoDTO> list) {
        this.list = list;
    }

    @Override
    public String toString() {
        return "YwlyBaSaveDTO{" +
                "list=" + list +
                '}';
    }
}
