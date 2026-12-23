package com.tl.bjts.swgl.cxfw.model.vo.ywly;

/**
 * 说明：BA_PHOTO_VIEW 出参（照片内容）
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyPhotoViewResultVO {

    /** 文件名 */
    private String fileName;

    /** MIME 类型，如 image/jpeg */
    private String contentType;

    /** 文件内容 Base64 */
    private String fileBase64;

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public String getFileBase64() {
        return fileBase64;
    }

    public void setFileBase64(String fileBase64) {
        this.fileBase64 = fileBase64;
    }

    @Override
    public String toString() {
        return "YwlyPhotoViewResultVO{" +
                "fileName='" + fileName + '\'' +
                ", contentType='" + contentType + '\'' +
                ", fileBase64.length=" + (fileBase64 == null ? 0 : fileBase64.length()) +
                '}';
    }
}
