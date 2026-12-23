package com.tl.bjts.swgl.glfw.model.vo.notice;

/**
 * 说明：附件查询
 * 作者：李坤
 * 时间：2/15/20
 */
public class NoticeAttachVO {
    private Long id;
    private String filename;
    private Long filesize;
    private String filetype;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getFiletype() {
        return filetype;
    }

    public void setFiletype(String filetype) {
        this.filetype = filetype;
    }
}
