package com.tl.bjts.swgl.dzba.model.vo.file.inner;

/**
 * @author : likun
 * @description : 返回文件信息对象
 * @date : 2024/6/18 17:44
 */
public class FileInfoVO {
    /**
     *  业务主键
     */
    private Long bizKey;
    /**
     * 文件id（局端维护）
     */
    private Long fileId;

    public Long getBizKey() {
        return bizKey;
    }

    public void setBizKey(Long bizKey) {
        this.bizKey = bizKey;
    }

    public Long getFileId() {
        return fileId;
    }

    public void setFileId(Long fileId) {
        this.fileId = fileId;
    }
}
