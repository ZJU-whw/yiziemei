package com.tl.bjts.swgl.dzba.model.domain.file;

import java.util.Date;

/**
 * @描述: 文件扩展表
 * @作者: likun
 * @时间: 2021/3/25 22:50
 */
public class DocFileInfoKz {
    private Long id;
    private String clbz;
    private String rootPath;
    private String filePath;
    private String fileHash;
    private Date crtime;
    private Date uptime;
    private Integer downloadNum;
    // 局端bjts同户名前缀
    private String dbUserBjts;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getClbz() {
        return clbz;
    }

    public void setClbz(String clbz) {
        this.clbz = clbz;
    }

    public String getRootPath() {
        return rootPath;
    }

    public void setRootPath(String rootPath) {
        this.rootPath = rootPath;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getFileHash() {
        return fileHash;
    }

    public void setFileHash(String fileHash) {
        this.fileHash = fileHash;
    }

    public Date getCrtime() {
        return crtime;
    }

    public void setCrtime(Date crtime) {
        this.crtime = crtime;
    }

    public Date getUptime() {
        return uptime;
    }

    public void setUptime(Date uptime) {
        this.uptime = uptime;
    }

    public Integer getDownloadNum() {
        return downloadNum;
    }

    public void setDownloadNum(Integer downloadNum) {
        this.downloadNum = downloadNum;
    }

    public String getDbUserBjts() {
        return dbUserBjts;
    }

    public void setDbUserBjts(String dbUserBjts) {
        this.dbUserBjts = dbUserBjts;
    }
}
