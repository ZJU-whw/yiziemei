package com.tl.bjts.swgl.dzba.model.vo.file;

/**
 * @描述: 查看pdf返回对象
 * @作者: likun
 * @时间: 2021/3/25 17:58
 */
public class FileViewPdfVO {
    private Long fileId;
    private String fileUrl;
    private String fileName;
    private Long fileSize;
    private String fileStream; //base64编码的字节流 （只有查看登记表的时候使用）

    public Long getFileId() {
        return fileId;
    }

    public void setFileId(Long fileId) {
        this.fileId = fileId;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public String getFileStream() {
        return fileStream;
    }

    public void setFileStream(String fileStream) {
        this.fileStream = fileStream;
    }
}
