package com.tl.bjts.fetch.data.model;

/**
 * @Author：Mamf
 * @Date: 2017/7/25.
 * @Description:
 */
public class FileProfile {

    private String md5;

    private long fileSize;

    private String fileName;

    private String url;

    public String getMd5() {
        return md5;
    }

    public void setMd5(String md5) {
        this.md5 = md5;
    }

    public long getFileSize() {
        return fileSize;
    }

    public void setFileSize(long fileSize) {
        this.fileSize = fileSize;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
