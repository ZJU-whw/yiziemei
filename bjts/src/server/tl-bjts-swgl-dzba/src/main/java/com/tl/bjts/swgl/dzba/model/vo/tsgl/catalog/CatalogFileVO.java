package com.tl.bjts.swgl.dzba.model.vo.tsgl.catalog;

/**
 * @author : likun
 * @description : 备案目录-文件对象
 * @date : 2024/6/18 14:13
 */
public class CatalogFileVO {
    private Long fileId; // 文件名称
    private String filename; // 文件名称
    private Long filesize; // 文件大小 字节流-预留
    private Long edocId; // 核查文件id

    public Long getFileId() {
        return fileId;
    }

    public void setFileId(Long fileId) {
        this.fileId = fileId;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public Long getFilesize() {
        return filesize;
    }

    public void setFilesize(Long filesize) {
        this.filesize = filesize;
    }

    public Long getEdocId() {
        return edocId;
    }

    public void setEdocId(Long edocId) {
        this.edocId = edocId;
    }

    @Override
    public String toString() {
        return "CatalogFileVO{" +
                "fileId=" + fileId +
                ", filename='" + filename + '\'' +
                ", filesize=" + filesize +
                ", edocId=" + edocId +
                '}';
    }
}
