package com.tl.bjts.swgl.glfw.model.domain.shfhfz;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "JKGL_DATA_TJ_ZBU_QYXX")
public class JkglDataTjZbuQyxxModel implements Serializable {
    @Id
    @Column(name = "BGQID")
    private BigDecimal bgqid;

    @Column(name = "FR_XM")
    private String frXm;

    @Column(name = "FR_ZJHM")
    private String frZjhm;

    @Column(name = "SKR_XM")
    private String skrXm;

    @Column(name = "SKR_ZJHM")
    private String skrZjhm;

    @Column(name = "CWR_XM")
    private String cwrXm;

    @Column(name = "CWR_ZJHM")
    private String cwrZjhm;

    @Column(name = "BSR_XM")
    private String bsrXm;

    @Column(name = "BSR_ZJHM")
    private String bsrZjhm;

    @Column(name = "FLGLCD")
    private String flglcd;

    @Column(name = "JYYFSL")
    private Long jyyfsl;

    @Column(name = "CKYFSL")
    private Long ckyfsl;

    @Column(name = "JYCDMJ")
    private Long jycdmj;

    @Column(name = "ZCDZ")
    private String zcdz;

    @Column(name = "JYDZ")
    private String jydz;

    private static final long serialVersionUID = 1L;

    /**
     * @return BGQID
     */
    public BigDecimal getBgqid() {
        return bgqid;
    }

    /**
     * @param bgqid
     */
    public void setBgqid(BigDecimal bgqid) {
        this.bgqid = bgqid;
    }

    /**
     * @return FR_XM
     */
    public String getFrXm() {
        return frXm;
    }

    /**
     * @param frXm
     */
    public void setFrXm(String frXm) {
        this.frXm = frXm == null ? null : frXm.trim();
    }

    /**
     * @return FR_ZJHM
     */
    public String getFrZjhm() {
        return frZjhm;
    }

    /**
     * @param frZjhm
     */
    public void setFrZjhm(String frZjhm) {
        this.frZjhm = frZjhm == null ? null : frZjhm.trim();
    }

    /**
     * @return SKR_XM
     */
    public String getSkrXm() {
        return skrXm;
    }

    /**
     * @param skrXm
     */
    public void setSkrXm(String skrXm) {
        this.skrXm = skrXm == null ? null : skrXm.trim();
    }

    /**
     * @return SKR_ZJHM
     */
    public String getSkrZjhm() {
        return skrZjhm;
    }

    /**
     * @param skrZjhm
     */
    public void setSkrZjhm(String skrZjhm) {
        this.skrZjhm = skrZjhm == null ? null : skrZjhm.trim();
    }

    /**
     * @return CWR_XM
     */
    public String getCwrXm() {
        return cwrXm;
    }

    /**
     * @param cwrXm
     */
    public void setCwrXm(String cwrXm) {
        this.cwrXm = cwrXm == null ? null : cwrXm.trim();
    }

    /**
     * @return CWR_ZJHM
     */
    public String getCwrZjhm() {
        return cwrZjhm;
    }

    /**
     * @param cwrZjhm
     */
    public void setCwrZjhm(String cwrZjhm) {
        this.cwrZjhm = cwrZjhm == null ? null : cwrZjhm.trim();
    }

    /**
     * @return BSR_XM
     */
    public String getBsrXm() {
        return bsrXm;
    }

    /**
     * @param bsrXm
     */
    public void setBsrXm(String bsrXm) {
        this.bsrXm = bsrXm == null ? null : bsrXm.trim();
    }

    /**
     * @return BSR_ZJHM
     */
    public String getBsrZjhm() {
        return bsrZjhm;
    }

    /**
     * @param bsrZjhm
     */
    public void setBsrZjhm(String bsrZjhm) {
        this.bsrZjhm = bsrZjhm == null ? null : bsrZjhm.trim();
    }

    /**
     * @return FLGLCD
     */
    public String getFlglcd() {
        return flglcd;
    }

    /**
     * @param flglcd
     */
    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd == null ? null : flglcd.trim();
    }

    /**
     * @return JYYFSL
     */
    public Long getJyyfsl() {
        return jyyfsl;
    }

    /**
     * @param jyyfsl
     */
    public void setJyyfsl(Long jyyfsl) {
        this.jyyfsl = jyyfsl;
    }

    /**
     * @return CKYFSL
     */
    public Long getCkyfsl() {
        return ckyfsl;
    }

    /**
     * @param ckyfsl
     */
    public void setCkyfsl(Long ckyfsl) {
        this.ckyfsl = ckyfsl;
    }

    /**
     * @return JYCDMJ
     */
    public Long getJycdmj() {
        return jycdmj;
    }

    /**
     * @param jycdmj
     */
    public void setJycdmj(Long jycdmj) {
        this.jycdmj = jycdmj;
    }

    /**
     * @return ZCDZ
     */
    public String getZcdz() {
        return zcdz;
    }

    /**
     * @param zcdz
     */
    public void setZcdz(String zcdz) {
        this.zcdz = zcdz == null ? null : zcdz.trim();
    }

    /**
     * @return JYDZ
     */
    public String getJydz() {
        return jydz;
    }

    /**
     * @param jydz
     */
    public void setJydz(String jydz) {
        this.jydz = jydz == null ? null : jydz.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", bgqid=").append(bgqid);
        sb.append(", frXm=").append(frXm);
        sb.append(", frZjhm=").append(frZjhm);
        sb.append(", skrXm=").append(skrXm);
        sb.append(", skrZjhm=").append(skrZjhm);
        sb.append(", cwrXm=").append(cwrXm);
        sb.append(", cwrZjhm=").append(cwrZjhm);
        sb.append(", bsrXm=").append(bsrXm);
        sb.append(", bsrZjhm=").append(bsrZjhm);
        sb.append(", flglcd=").append(flglcd);
        sb.append(", jyyfsl=").append(jyyfsl);
        sb.append(", ckyfsl=").append(ckyfsl);
        sb.append(", jycdmj=").append(jycdmj);
        sb.append(", zcdz=").append(zcdz);
        sb.append(", jydz=").append(jydz);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}