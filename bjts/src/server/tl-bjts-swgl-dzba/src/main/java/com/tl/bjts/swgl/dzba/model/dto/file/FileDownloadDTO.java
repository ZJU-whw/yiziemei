package com.tl.bjts.swgl.dzba.model.dto.file;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 文档下载
 * @作者: likun
 * @时间: 2021/10/21 9:09
 */
public class FileDownloadDTO {
    /**
     * 下载文件类型
     * downloadType=1：单证助手
       downloadType=2：审核助手
     */
    @NotEmpty(msg = "类型不能为空")
     private String downloadType;

    public String getDownloadType() {
        return downloadType;
    }

    public void setDownloadType(String downloadType) {
        this.downloadType = downloadType;
    }

    @Override
    public String toString() {
        return "FileDownloadDTO{" +
                "downloadType='" + downloadType + '\'' +
                '}';
    }
}
