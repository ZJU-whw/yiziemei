package com.tl.bjts.swgl.cxfw.model.dto.ywly;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * 说明：BA_PHOTO_UPLOAD 入参（证件照片上传 / 替换）
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyPhotoUploadDTO {

    /**
     * 备案ID
     */
    @NotEmpty(msg = "【备案ID】不能为空")
    private String baId;

    /**
     * 文件名，含扩展名
     */
    @NotEmpty(msg = "【文件名】不能为空")
    private String fileName;

    /**
     * 文件内容 Base64（纯 Base64，不带 data:image 前缀）
     */
    @NotEmpty(msg = "【文件内容】不能为空")
    private String fileBase64;

    public String getBaId() {
        return baId;
    }

    public void setBaId(String baId) {
        this.baId = baId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileBase64() {
        return fileBase64;
    }

    public void setFileBase64(String fileBase64) {
        this.fileBase64 = fileBase64;
    }

    @Override
    public String toString() {
        return "YwlyPhotoUploadDTO{" +
                "baId='" + baId + '\'' +
                ", fileName='" + fileName + '\'' +
                ", fileBase64.length=" + (fileBase64 == null ? 0 : fileBase64.length()) +
                '}';
    }
}
