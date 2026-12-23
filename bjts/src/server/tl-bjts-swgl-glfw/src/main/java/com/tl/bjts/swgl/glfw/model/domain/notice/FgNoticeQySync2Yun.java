package com.tl.bjts.swgl.glfw.model.domain.notice;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "FG_NOTICE_QY_SYNC2YUN")
public class FgNoticeQySync2Yun implements Serializable {
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY, generator = "oracle")
    private Long id;

    @Column(name = "TITLE")
    private String title;

    @Column(name = "CONTENT")
    private String content;

    @Column(name = "RELEASE_USER")
    private String releaseUser;

    @Column(name = "RELEASE_SWJG")
    private String releaseSwjg;

    @Column(name = "RELEASE_TIME")
    private Date releaseTime;

    @Column(name = "VALID_TIME")
    private Date validTime;

    @Column(name = "SWJGDM_SET")
    private String swjgdmSet;

    @Column(name = "NSRDZDAH_SET")
    private String nsrdzdahSet;

    @Column(name = "BZ")
    private String bz;

    @Column(name = "QYBJ")
    private String qybj;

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
     * @return RELEASE_SWJG
     */
    public String getReleaseSwjg() {
        return releaseSwjg;
    }

    /**
     * @param releaseSwjg
     */
    public void setReleaseSwjg(String releaseSwjg) {
        this.releaseSwjg = releaseSwjg == null ? null : releaseSwjg.trim();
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
     * @return SWJGDM_SET
     */
    public String getSwjgdmSet() {
        return swjgdmSet;
    }

    /**
     * @param swjgdmSet
     */
    public void setSwjgdmSet(String swjgdmSet) {
        this.swjgdmSet = swjgdmSet == null ? null : swjgdmSet.trim();
    }

    /**
     * @return NSRDZDAH_SET
     */
    public String getNsrdzdahSet() {
        return nsrdzdahSet;
    }

    /**
     * @param nsrdzdahSet
     */
    public void setNsrdzdahSet(String nsrdzdahSet) {
        this.nsrdzdahSet = nsrdzdahSet == null ? null : nsrdzdahSet.trim();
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
        sb.append(", releaseSwjg=").append(releaseSwjg);
        sb.append(", releaseTime=").append(releaseTime);
        sb.append(", validTime=").append(validTime);
        sb.append(", swjgdmSet=").append(swjgdmSet);
        sb.append(", nsrdzdahSet=").append(nsrdzdahSet);
        sb.append(", bz=").append(bz);
        sb.append(", qybj=").append(qybj);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}