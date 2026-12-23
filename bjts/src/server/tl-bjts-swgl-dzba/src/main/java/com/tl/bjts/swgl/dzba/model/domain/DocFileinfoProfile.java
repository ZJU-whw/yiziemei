package com.tl.bjts.swgl.dzba.model.domain;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Table(name = "DOC_FILEINFO")
public class DocFileinfoProfile implements Serializable {
    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "FILENAME")
    private String filename;

    @Column(name = "FMCODE")
    private String fmcode;

    @Column(name = "TITLE")
    private String title;

    @Column(name = "FILESIZE")
    private Long filesize;

    @Column(name = "ROOTPATH")
    private String rootpath;

    @Column(name = "FILEPATH")
    private String filepath;

    @Column(name = "BUSITYPE")
    private String busitype;

    @Column(name = "BUSIKEY")
    private Long busikey;

    @Column(name = "NSRDZDAH")
    private BigDecimal nsrdzdah;

    @Column(name = "FILETYPE")
    private String filetype;

    @Column(name = "NOTE")
    private String note;

    @Column(name = "ISSIGN")
    private String issign;

    @Column(name = "CRID")
    private Long crid;

    @Column(name = "CRTIME")
    private Date crtime;

    @Column(name = "UPID")
    private Long upid;

    @Column(name = "UPTIME")
    private Date uptime;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    /**
     * 默认空，Y 已阅锁定 N解除
     */
    @Column(name = "ISLOCK")
    private String islock;

    @Column(name = "ZMBH")
    private String zmbh;

    @Column(name = "FJLX")
    private String fjlx;


    private static final long serialVersionUID = 1L;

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


    /**
     * @return ID
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return FILENAME
     */
    public String getFilename() {
        return filename;
    }

    /**
     * @param filename
     */
    public void setFilename(String filename) {
        this.filename = filename == null ? null : filename.trim();
    }

    /**
     * @return FMCODE
     */
    public String getFmcode() {
        return fmcode;
    }

    /**
     * @param fmcode
     */
    public void setFmcode(String fmcode) {
        this.fmcode = fmcode == null ? null : fmcode.trim();
    }

    /**
     * @return TITLE
     */
    public String getTitle() {
        return title;
    }

    /**
     * @param title
     */
    public void setTitle(String title) {
        this.title = title == null ? null : title.trim();
    }

    /**
     * @return FILESIZE
     */
    public Long getFilesize() {
        return filesize;
    }

    /**
     * @param filesize
     */
    public void setFilesize(Long filesize) {
        this.filesize = filesize;
    }

    /**
     * @return ROOTPATH
     */
    public String getRootpath() {
        return rootpath;
    }

    /**
     * @param rootpath
     */
    public void setRootpath(String rootpath) {
        this.rootpath = rootpath == null ? null : rootpath.trim();
    }

    /**
     * @return FILEPATH
     */
    public String getFilepath() {
        return filepath;
    }

    /**
     * @param filepath
     */
    public void setFilepath(String filepath) {
        this.filepath = filepath == null ? null : filepath.trim();
    }

    /**
     * @return BUSITYPE
     */
    public String getBusitype() {
        return busitype;
    }

    /**
     * @param busitype
     */
    public void setBusitype(String busitype) {
        this.busitype = busitype == null ? null : busitype.trim();
    }

    /**
     * @return BUSIKEY
     */
    public Long getBusikey() {
        return busikey;
    }

    /**
     * @param busikey
     */
    public void setBusikey(Long busikey) {
        this.busikey = busikey;
    }

    /**
     * @return NSRDZDAH
     */
    public BigDecimal getNsrdzdah() {
        return nsrdzdah;
    }

    /**
     * @param nsrdzdah
     */
    public void setNsrdzdah(BigDecimal nsrdzdah) {
        this.nsrdzdah = nsrdzdah;
    }

    /**
     * @return FILETYPE
     */
    public String getFiletype() {
        return filetype;
    }

    /**
     * @param filetype
     */
    public void setFiletype(String filetype) {
        this.filetype = filetype == null ? null : filetype.trim();
    }

    /**
     * @return NOTE
     */
    public String getNote() {
        return note;
    }

    /**
     * @param note
     */
    public void setNote(String note) {
        this.note = note == null ? null : note.trim();
    }

    /**
     * @return ISSIGN
     */
    public String getIssign() {
        return issign;
    }

    /**
     * @param issign
     */
    public void setIssign(String issign) {
        this.issign = issign == null ? null : issign.trim();
    }

    /**
     * @return CRID
     */
    public Long getCrid() {
        return crid;
    }

    /**
     * @param crid
     */
    public void setCrid(Long crid) {
        this.crid = crid;
    }

    /**
     * @return CRTIME
     */
    public Date getCrtime() {
        return crtime;
    }

    /**
     * @param crtime
     */
    public void setCrtime(Date crtime) {
        this.crtime = crtime;
    }

    /**
     * @return UPID
     */
    public Long getUpid() {
        return upid;
    }

    /**
     * @param upid
     */
    public void setUpid(Long upid) {
        this.upid = upid;
    }

    /**
     * @return UPTIME
     */
    public Date getUptime() {
        return uptime;
    }

    /**
     * @param uptime
     */
    public void setUptime(Date uptime) {
        this.uptime = uptime;
    }

    /**
     * @return NSRSBH
     */
    public String getNsrsbh() {
        return nsrsbh;
    }

    /**
     * @param nsrsbh
     */
    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh == null ? null : nsrsbh.trim();
    }

    public String getIslock() {
        return islock;
    }

    public void setIslock(String islock) {
        this.islock = islock;
    }

    @Override
    public String toString() {
        return "DocFileinfoProfile{" +
                "id=" + id +
                ", filename='" + filename + '\'' +
                ", fmcode='" + fmcode + '\'' +
                ", title='" + title + '\'' +
                ", filesize=" + filesize +
                ", rootpath='" + rootpath + '\'' +
                ", filepath='" + filepath + '\'' +
                ", busitype='" + busitype + '\'' +
                ", busikey=" + busikey +
                ", nsrdzdah=" + nsrdzdah +
                ", filetype='" + filetype + '\'' +
                ", note='" + note + '\'' +
                ", issign='" + issign + '\'' +
                ", crid=" + crid +
                ", crtime=" + crtime +
                ", upid=" + upid +
                ", uptime=" + uptime +
                ", nsrsbh='" + nsrsbh + '\'' +
                ", islock='" + islock + '\'' +
                '}';
    }
}