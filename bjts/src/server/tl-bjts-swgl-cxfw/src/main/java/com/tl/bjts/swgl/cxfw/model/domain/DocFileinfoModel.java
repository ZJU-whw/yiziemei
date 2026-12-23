package com.tl.bjts.swgl.cxfw.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "TL_BJTS.DOC_FILEINFO")
public class DocFileinfoModel implements Serializable {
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

    @Column(name = "DYCS")
    private Long dycs;

    @Column(name = "ISLOCK")
    private String islock;

    @Column(name = "NOTE2")
    private String note2;

    private static final long serialVersionUID = 1L;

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

    /**
     * @return DYCS
     */
    public Long getDycs() {
        return dycs;
    }

    /**
     * @param dycs
     */
    public void setDycs(Long dycs) {
        this.dycs = dycs;
    }

    /**
     * @return ISLOCK
     */
    public String getIslock() {
        return islock;
    }

    /**
     * @param islock
     */
    public void setIslock(String islock) {
        this.islock = islock == null ? null : islock.trim();
    }

    /**
     * @return NOTE2
     */
    public String getNote2() {
        return note2;
    }

    /**
     * @param note2
     */
    public void setNote2(String note2) {
        this.note2 = note2 == null ? null : note2.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", filename=").append(filename);
        sb.append(", fmcode=").append(fmcode);
        sb.append(", title=").append(title);
        sb.append(", filesize=").append(filesize);
        sb.append(", rootpath=").append(rootpath);
        sb.append(", filepath=").append(filepath);
        sb.append(", busitype=").append(busitype);
        sb.append(", busikey=").append(busikey);
        sb.append(", nsrdzdah=").append(nsrdzdah);
        sb.append(", filetype=").append(filetype);
        sb.append(", note=").append(note);
        sb.append(", issign=").append(issign);
        sb.append(", crid=").append(crid);
        sb.append(", crtime=").append(crtime);
        sb.append(", upid=").append(upid);
        sb.append(", uptime=").append(uptime);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", dycs=").append(dycs);
        sb.append(", islock=").append(islock);
        sb.append(", note2=").append(note2);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}