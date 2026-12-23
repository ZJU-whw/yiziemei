package com.tl.bjts.swgl.glfw.model.domain.notice;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "FG_NOTICE_QY_MAIN")
public class FgNoticeQyMain implements Serializable {
    @Id
    @Column(name = "ID")
//    @GeneratedValue(strategy = GenerationType.IDENTITY, generator = "oracle")
    private BigDecimal id;

    @Column(name = "TITLE")
    private String title;

    @Column(name = "CONTENT")
    private String content;

    @Column(name = "RELEASE_USER")
    private String releaseUser;

    @Column(name = "RELEASE_CZYDM")
    private String releaseCzydm;

    @Column(name = "RELEASE_SWJGDM")
    private String releaseSwjgdm;

    @Column(name = "RELEASE_TIME")
    private Date releaseTime;

    @Column(name = "VALID_TIME")
    private Date validTime;

    @Column(name = "QYBJ")
    private String qybj;

    @Column(name = "BZ")
    private String bz;

    @Column(name = "CX_TIME")
    private Date cxTime;

    @Column(name = "EXIST_UPFILE")
    private String existUpfile;

    @Column(name = "NOTITYPE")
    private String notitype;

    @Column(name = "OBJVAL")
    private String objval;

    private static final long serialVersionUID = 1L;

    /**
     * @return ID
     */
    public BigDecimal getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(BigDecimal id) {
        this.id = id;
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
     * @return CONTENT
     */
    public String getContent() {
        return content;
    }

    /**
     * @param content
     */
    public void setContent(String content) {
        this.content = content == null ? null : content.trim();
    }

    /**
     * @return RELEASE_USER
     */
    public String getReleaseUser() {
        return releaseUser;
    }

    /**
     * @param releaseUser
     */
    public void setReleaseUser(String releaseUser) {
        this.releaseUser = releaseUser == null ? null : releaseUser.trim();
    }

    /**
     * @return RELEASE_CZYDM
     */
    public String getReleaseCzydm() {
        return releaseCzydm;
    }

    /**
     * @param releaseCzydm
     */
    public void setReleaseCzydm(String releaseCzydm) {
        this.releaseCzydm = releaseCzydm == null ? null : releaseCzydm.trim();
    }

    /**
     * @return RELEASE_SWJGDM
     */
    public String getReleaseSwjgdm() {
        return releaseSwjgdm;
    }

    /**
     * @param releaseSwjgdm
     */
    public void setReleaseSwjgdm(String releaseSwjgdm) {
        this.releaseSwjgdm = releaseSwjgdm == null ? null : releaseSwjgdm.trim();
    }

    /**
     * @return RELEASE_TIME
     */
    public Date getReleaseTime() {
        return releaseTime;
    }

    /**
     * @param releaseTime
     */
    public void setReleaseTime(Date releaseTime) {
        this.releaseTime = releaseTime;
    }

    /**
     * @return VALID_TIME
     */
    public Date getValidTime() {
        return validTime;
    }

    /**
     * @param validTime
     */
    public void setValidTime(Date validTime) {
        this.validTime = validTime;
    }

    /**
     * @return QYBJ
     */
    public String getQybj() {
        return qybj;
    }

    /**
     * @param qybj
     */
    public void setQybj(String qybj) {
        this.qybj = qybj == null ? null : qybj.trim();
    }

    /**
     * @return BZ
     */
    public String getBz() {
        return bz;
    }

    /**
     * @param bz
     */
    public void setBz(String bz) {
        this.bz = bz == null ? null : bz.trim();
    }

    /**
     * @return CX_TIME
     */
    public Date getCxTime() {
        return cxTime;
    }

    /**
     * @param cxTime
     */
    public void setCxTime(Date cxTime) {
        this.cxTime = cxTime;
    }

    /**
     * @return EXIST_UPFILE
     */
    public String getExistUpfile() {
        return existUpfile;
    }

    /**
     * @param existUpfile
     */
    public void setExistUpfile(String existUpfile) {
        this.existUpfile = existUpfile == null ? null : existUpfile.trim();
    }

    /**
     * @return NOTITYPE
     */
    public String getNotitype() {
        return notitype;
    }

    /**
     * @param notitype
     */
    public void setNotitype(String notitype) {
        this.notitype = notitype == null ? null : notitype.trim();
    }

    /**
     * @return OBJVAL
     */
    public String getObjval() {
        return objval;
    }

    /**
     * @param objval
     */
    public void setObjval(String objval) {
        this.objval = objval == null ? null : objval.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", title=").append(title);
        sb.append(", content=").append(content);
        sb.append(", releaseUser=").append(releaseUser);
        sb.append(", releaseCzydm=").append(releaseCzydm);
        sb.append(", releaseSwjgdm=").append(releaseSwjgdm);
        sb.append(", releaseTime=").append(releaseTime);
        sb.append(", validTime=").append(validTime);
        sb.append(", qybj=").append(qybj);
        sb.append(", bz=").append(bz);
        sb.append(", cxTime=").append(cxTime);
        sb.append(", existUpfile=").append(existUpfile);
        sb.append(", notitype=").append(notitype);
        sb.append(", objval=").append(objval);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}