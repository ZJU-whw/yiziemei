package com.tl.bjts.swgl.glfw.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "JKGL_PZ_ZB_YCFF")
public class JkglPzZbYcffModel implements Serializable {
    @Id
    @Column(name = "ZB_ID")
    private String zbId;

    @Id
    @Column(name = "XH")
    private BigDecimal xh;

    @Column(name = "YCPDTJ")
    private String ycpdtj;

    @Column(name = "LWGZ")
    private String lwgz;

    @Column(name = "BADPOINT")
    private String badpoint;

    @Column(name = "SCORE")
    private BigDecimal score;

    @Column(name = "NOTE")
    private String note;

    @Column(name = "YXBZ")
    private String yxbz;

    /**
     * 自定义分数
     */
    @Transient
    private BigDecimal customScore;

    private static final long serialVersionUID = 1L;

    /**
     * @return ZB_ID
     */
    public String getZbId() {
        return zbId;
    }

    /**
     * @param zbId
     */
    public void setZbId(String zbId) {
        this.zbId = zbId == null ? null : zbId.trim();
    }

    /**
     * @return XH
     */
    public BigDecimal getXh() {
        return xh;
    }

    /**
     * @param xh
     */
    public void setXh(BigDecimal xh) {
        this.xh = xh;
    }

    /**
     * @return YCPDTJ
     */
    public String getYcpdtj() {
        return ycpdtj;
    }

    /**
     * @param ycpdtj
     */
    public void setYcpdtj(String ycpdtj) {
        this.ycpdtj = ycpdtj == null ? null : ycpdtj.trim();
    }

    /**
     * @return LWGZ
     */
    public String getLwgz() {
        return lwgz;
    }

    /**
     * @param lwgz
     */
    public void setLwgz(String lwgz) {
        this.lwgz = lwgz == null ? null : lwgz.trim();
    }

    /**
     * @return BADPOINT
     */
    public String getBadpoint() {
        return badpoint;
    }

    /**
     * @param badpoint
     */
    public void setBadpoint(String badpoint) {
        this.badpoint = badpoint == null ? null : badpoint.trim();
    }

    /**
     * @return SCORE
     */
    public BigDecimal getScore() {
        return score;
    }

    /**
     * @param score
     */
    public void setScore(BigDecimal score) {
        this.score = score;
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
     * @return YXBZ
     */
    public String getYxbz() {
        return yxbz;
    }

    /**
     * @param yxbz
     */
    public void setYxbz(String yxbz) {
        this.yxbz = yxbz == null ? null : yxbz.trim();
    }

    public BigDecimal getCustomScore() {
        return customScore;
    }

    public void setCustomScore(BigDecimal customScore) {
        this.customScore = customScore;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", zbId=").append(zbId);
        sb.append(", xh=").append(xh);
        sb.append(", ycpdtj=").append(ycpdtj);
        sb.append(", lwgz=").append(lwgz);
        sb.append(", badpoint=").append(badpoint);
        sb.append(", score=").append(score);
        sb.append(", customScore=").append(customScore);
        sb.append(", note=").append(note);
        sb.append(", yxbz=").append(yxbz);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}