package com.tl.bjts.swgl.dzba.model.dto.tsgl;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @author : likun
 * @description : 删除文件对象
 * @date : 2024/6/19 14:42
 */
public class FileDeleteCatalogDTO {
    /**
     * 核查类型 daily-日常审单  year-年度核查
     */
    @NotEmpty(msg = "核查类型不能为空")
    private String inspectType;
    /**
     *  核查业务序号
     *  当type=daily时传值日常审单核查业务序号，当type=year时传值年度单证核查业务序号
     */
    @NotEmpty(msg = "核查业务序号不能为空")
    private Long inspectNo;
    /**
     *  报关单号
     */
    @NotEmpty(msg = "报关单号不能为空")
    private String entryId;
    /**
     *  文件id
     */
    @NotEmpty(msg = "文件编号不能为空")
    private Long fileId;

    @NotEmpty(msg = "核查文件唯一编号不能为空")
    private Long edocId;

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

    public Long getFileId() {
        return fileId;
    }

    public void setFileId(Long fileId) {
        this.fileId = fileId;
    }

    public Long getEdocId() {
        return edocId;
    }

    public void setEdocId(Long edocId) {
        this.edocId = edocId;
    }
}
