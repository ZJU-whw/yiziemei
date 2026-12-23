package com.tl.bjts.swgl.dzba.model.dto.file.inner;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @author :wanglintao
 * @description :
 * @date :2025/1/9 16:30
 */
public class FileDownloadDTO {
    @NotEmpty(msg = "文件编号不能为空")
    private Long fileId;

    public Long getFileId() {
        return fileId;
    }

    public void setFileId(Long fileId) {
        this.fileId = fileId;
    }

    @Override
    public String toString() {
        return "FileDownloadDTO{" +
                "fileId=" + fileId +
                '}';
    }
}
