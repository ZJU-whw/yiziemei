package com.tl.bjts.swgl.cxfw.model.vo.cqwsb;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;

/**
 * @描述: 附件查询返回vo
 * @作者: likun
 * @时间: 2022/9/6 15:28
 */
public class DocQueryVO {
    private Long id; //文件id（前端隐藏）
    private Long nsrdzdah; // 纳税人电子档案号
    private String title; //文件标题
    private Integer filesize; //文件大小(b)
    private String fmcode; //文件格式
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date crtime; // 上传时间
    private String note; //备注

    private String filename;
    private String dycs;
    private String note2;
    private String islock;
    private String nsrsbh;
    private String zmbh;
    private String fjlx;

    private String nsrmc;

    public String getNsrmc() {
        return this.nsrmc;

    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getZmbh() {
        return this.zmbh;

    }

    public void setZmbh(String zmbh) {
        this.zmbh = zmbh;
    }

    public String getFjlx() {
        return this.fjlx;

    }

    public void setFjlx(String fjlx) {
        this.fjlx = fjlx;
    }

    public Date getCrtime() {
        return this.crtime;

    }

    public void setCrtime(Date crtime) {
        this.crtime = crtime;
    }

    public String getFilename() {
        return this.filename;

    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public String getDycs() {
        return this.dycs;

    }

    public void setDycs(String dycs) {
        this.dycs = dycs;
    }

    public String getNote2() {
        return this.note2;

    }

    public void setNote2(String note2) {
        this.note2 = note2;
    }

    public String getIslock() {
        return this.islock;

    }

    public void setIslock(String islock) {
        this.islock = islock;
    }

    public String getNsrsbh() {
        return this.nsrsbh;

    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getFilesize() {
        return filesize;
    }

    public void setFilesize(Integer filesize) {
        this.filesize = filesize;
    }

    public String getFmcode() {
        return fmcode;
    }

    public void setFmcode(String fmcode) {
        this.fmcode = fmcode;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public Long getNsrdzdah() {
        return nsrdzdah;
    }

    public void setNsrdzdah(Long nsrdzdah) {
        this.nsrdzdah = nsrdzdah;
    }


}
