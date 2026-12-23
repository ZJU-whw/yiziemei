package com.tl.bjts.swgl.cxfw.model.vo.ywry;

/**
 * 说明：备案确认管理（税务端）证件照片出参
 * 说明：照片文件存于 OSS，库中只存路径，本对象为服务端读取 OSS 后的图片内容
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class YwryBadrPhotoVO {

    /**
     * 文件名
     */
    private String fileName;

    /**
     * MIME 类型，如 image/jpeg
     */
    private String contentType;

    /**
     * 图片内容 Base64，前端可用 data:{contentType};base64,{fileBase64} 直接渲染
     */
    private String fileBase64;

    /**
     * 文件大小（KB）
     */
    private Integer fileSize;

    /**
     * 上传时间
     */
    private String uploadTime;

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

    public Integer getFileSize() {
        return fileSize;
    }

    public void setFileSize(Integer fileSize) {
        this.fileSize = fileSize;
    }

    public String getUploadTime() {
        return uploadTime;
    }

    public void setUploadTime(String uploadTime) {
        this.uploadTime = uploadTime;
    }

    @Override
    public String toString() {
        return "YwryBadrPhotoVO{" +
                "fileName='" + fileName + '\'' +
                ", contentType='" + contentType + '\'' +
                ", fileBase64.length=" + (fileBase64 == null ? 0 : fileBase64.length()) +
                ", fileSize=" + fileSize +
                ", uploadTime='" + uploadTime + '\'' +
                '}';
    }
}
