package com.tl.bjts.swgl.cxfw.model.vo.ywly;

/**
 * 说明：证件照片元信息出参对象
 * 说明：BA_DETAIL 的 photo 元素与 BA_PHOTO_UPLOAD 的出参共用本结构
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyPhotoVO {

    /** 证件对象ID */
    private Long zjxId;
    /** 文件名 */
    private String fileName;
    /** 文件大小（KB） */
    private Integer fileSize;
    /** 上传时间 */
    private String uploadTime;
    /** 是否已加水印 */
    private Boolean hasWatermark;

    public Long getZjxId() {
        return zjxId;
    }

    public void setZjxId(Long zjxId) {
        this.zjxId = zjxId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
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

    public Boolean getHasWatermark() {
        return hasWatermark;
    }

    public void setHasWatermark(Boolean hasWatermark) {
        this.hasWatermark = hasWatermark;
    }

    @Override
    public String toString() {
        return "YwlyPhotoVO{" +
                "zjxId=" + zjxId +
                ", fileName='" + fileName + '\'' +
                ", fileSize=" + fileSize +
                ", uploadTime='" + uploadTime + '\'' +
                ", hasWatermark=" + hasWatermark +
                '}';
    }
}
