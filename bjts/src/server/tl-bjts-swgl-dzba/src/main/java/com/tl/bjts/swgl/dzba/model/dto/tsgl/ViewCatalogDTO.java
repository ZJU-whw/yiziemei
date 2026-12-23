package com.tl.bjts.swgl.dzba.model.dto.tsgl;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.NotNull;

/**
 * @author : likun
 * @description : 电子税务局特色应用-查看备案单证目录
 * @date : 2024/6/18 14:06
 */
public class ViewCatalogDTO {
    // 核查类型，daily-日常审单 year-年度核查
    @NotEmpty(msg = "【核查类型】不能为空")
    private String inspectType;
    // 报关单号
    @NotNull(msg = "【核查序号】不能为空")
    private Long inspectNo;
    @NotEmpty(msg = "【报关单号】不能为空")
    private String entryId;

    public String getInspectType() {
        return inspectType;
    }

    public void setInspectType(String inspectType) {
        this.inspectType = inspectType;
    }

    public Long getInspectNo() {
        return inspectNo;
    }

    public void setInspectNo(Long inspectNo) {
        this.inspectNo = inspectNo;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    @Override
    public String toString() {
        return "ViewCatalogDTO{" +
                "inspectType='" + inspectType + '\'' +
                ", inspectNo=" + inspectNo +
                ", entryId='" + entryId + '\'' +
                '}';
    }
}
