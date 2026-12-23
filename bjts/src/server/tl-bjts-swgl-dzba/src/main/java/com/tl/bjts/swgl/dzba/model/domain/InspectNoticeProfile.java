package com.tl.bjts.swgl.dzba.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "EDOC_INSPECT_NOTICE")
public class InspectNoticeProfile implements Serializable {
    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "INSPECT_NO")
    private BigDecimal inspectNo;

    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "WSLX")
    private String wslx;

    @Column(name = "ND")
    private String nd;

    @Column(name = "BH")
    private String bh;

    @Column(name = "ZG")
    private String zg;

    @Column(name = "CJSJ")
    private Date cjsj;

    @Column(name = "CJR")
    private String cjr;

    @Column(name = "XDSJ")
    private Date xdsj;

    @Column(name = "XDR")
    private String xdr;

    @Column(name = "HZSJ")
    private Date hzsj;

    @Column(name = "HZNSR")
    private String hznsr;

    @Column(name = "NOTICEID")
    private Long noticeid;

    @Column(name = "ATTACHID")
    private Long attachid;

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
     * @return INSPECT_NO
     */
    public BigDecimal getInspectNo() {
        return inspectNo;
    }

    /**
     * @param inspectNo
     */
    public void setInspectNo(BigDecimal inspectNo) {
        this.inspectNo = inspectNo;
    }

    /**
     * @return SWJG_DM
     */
    public String getSwjgDm() {
        return swjgDm;
    }

    /**
     * @param swjgDm
     */
    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm == null ? null : swjgDm.trim();
    }

    /**
     * @return WSLX
     */
    public String getWslx() {
        return wslx;
    }

    /**
     * @param wslx
     */
    public void setWslx(String wslx) {
        this.wslx = wslx == null ? null : wslx.trim();
    }

    /**
     * @return ND
     */
    public String getNd() {
        return nd;
    }

    /**
     * @param nd
     */
    public void setNd(String nd) {
        this.nd = nd == null ? null : nd.trim();
    }

    /**
     * @return BH
     */
    public String getBh() {
        return bh;
    }

    /**
     * @param bh
     */
    public void setBh(String bh) {
        this.bh = bh == null ? null : bh.trim();
    }

    /**
     * @return ZG
     */
    public String getZg() {
        return zg;
    }

    /**
     * @param zg
     */
    public void setZg(String zg) {
        this.zg = zg == null ? null : zg.trim();
    }

    /**
     * @return CJSJ
     */
    public Date getCjsj() {
        return cjsj;
    }

    /**
     * @param cjsj
     */
    public void setCjsj(Date cjsj) {
        this.cjsj = cjsj;
    }

    /**
     * @return CJR
     */
    public String getCjr() {
        return cjr;
    }

    /**
     * @param cjr
     */
    public void setCjr(String cjr) {
        this.cjr = cjr == null ? null : cjr.trim();
    }

    /**
     * @return XDSJ
     */
    public Date getXdsj() {
        return xdsj;
    }

    /**
     * @param xdsj
     */
    public void setXdsj(Date xdsj) {
        this.xdsj = xdsj;
    }

    /**
     * @return XDR
     */
    public String getXdr() {
        return xdr;
    }

    /**
     * @param xdr
     */
    public void setXdr(String xdr) {
        this.xdr = xdr == null ? null : xdr.trim();
    }

    /**
     * @return HZSJ
     */
    public Date getHzsj() {
        return hzsj;
    }

    /**
     * @param hzsj
     */
    public void setHzsj(Date hzsj) {
        this.hzsj = hzsj;
    }

    /**
     * @return HZNSR
     */
    public String getHznsr() {
        return hznsr;
    }

    /**
     * @param hznsr
     */
    public void setHznsr(String hznsr) {
        this.hznsr = hznsr == null ? null : hznsr.trim();
    }

    /**
     * @return NOTICEID
     */
    public Long getNoticeid() {
        return noticeid;
    }

    /**
     * @param noticeid
     */
    public void setNoticeid(Long noticeid) {
        this.noticeid = noticeid;
    }

    /**
     * @return ATTACHID
     */
    public Long getAttachid() {
        return attachid;
    }

    /**
     * @param attachid
     */
    public void setAttachid(Long attachid) {
        this.attachid = attachid;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", inspectNo=").append(inspectNo);
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", wslx=").append(wslx);
        sb.append(", nd=").append(nd);
        sb.append(", bh=").append(bh);
        sb.append(", zg=").append(zg);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", cjr=").append(cjr);
        sb.append(", xdsj=").append(xdsj);
        sb.append(", xdr=").append(xdr);
        sb.append(", hzsj=").append(hzsj);
        sb.append(", hznsr=").append(hznsr);
        sb.append(", noticeid=").append(noticeid);
        sb.append(", attachid=").append(attachid);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}