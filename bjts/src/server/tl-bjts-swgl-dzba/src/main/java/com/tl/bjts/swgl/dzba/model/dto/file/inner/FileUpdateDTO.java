package com.tl.bjts.swgl.dzba.model.dto.file.inner;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @author :wanglintao
 * @description :
 * @date :2025/1/9 16:52
 */
public class FileUpdateDTO {

    @NotEmpty(msg = "文件编号不能为空")
    private Long fileId;

    /**
     * 标题
     */
    @NotEmpty(msg = "文件标题不能为空")
    private String title;

    /**
     * 备注
     */
    private String note;

    public Long getFileId() {
        return fileId;
    }

    public void setFileId(Long fileId) {
        this.fileId = fileId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    @Override
    public String toString() {
        return "FileUpdateDTO{" +
                "fileId=" + fileId +
                ", title='" + title + '\'' +
                ", note='" + note + '\'' +
                '}';
    }
}
