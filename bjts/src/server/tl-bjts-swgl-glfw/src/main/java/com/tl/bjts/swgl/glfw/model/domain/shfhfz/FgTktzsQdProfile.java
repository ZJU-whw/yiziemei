package com.tl.bjts.swgl.glfw.model.domain.shfhfz;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "FG_Tktzs_QD")
public class FgTktzsQdProfile implements Serializable {
    @Id
    @Column(name = "NO")
    private String no;

    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "QYHGDM")
    private String qyhgdm;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "NSRMC")
    private String nsrmc;

    @Column(name = "QYLX_DM")
    private String qylxDm;

    @Column(name = "FLGLCD")
    private String flglcd;

    @Column(name = "TSJSFS_DM")
    private String tsjsfsDm;

    @Column(name = "SBYWBDM")
    private String sbywbdm;

    @Column(name = "SSSQ")
    private String sssq;

    @Column(name = "SBPC")
    private String sbpc;

    @Column(name = "ZZSAMT")
    private BigDecimal zzsamt;

    @Column(name = "XFSAMT")
    private BigDecimal xfsamt;

    @Column(name = "SH_TIME")
    private Date shTime;

    @Column(name = "SHR")
    private String shr;

    @Column(name = "OP_DATE")
    private Date opDate;

    @Column(name = "OP_USER")
    private String opUser;

    @Column(name="ZF_FLAG")
    private String zfFlag;

    @Column(name = "TSYHMC")
    private String tsyhmc;

    @Column(name = "TSYHZH")
    private String tsyhzh;

    @Column(name = "QDBZ")
    private String qdbz;

    @Column(name = "QD_DATE")
    private Date qdDate;

    @Column(name = "QDNO")
    private String qdno;

    @Column(name = "QD_USER")
    private String qdUser;

    @Column(name = "SJTBSJ")
    private Date sjtbsj;

    @Column(name = "SJTBCS")
    private BigDecimal sjtbcs;

    @Column(name = "YJFLAG")
    private String yjflag;

    @Column(name = "YJMSG")
    private String yjmsg;

    @Column(name = "SJTBBZ")
    private String sjtbbz;

    @Column(name = "ZBJG_DM")
    private String zbjgDm;

    private static final long serialVersionUID = 1L;

    /**
     * @return NO
     */
    public String getNo() {
        return no;
    }

    /**
     * @param no
     */
    public void setNo(String no) {
        this.no = no == null ? null : no.trim();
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
     * @return QYHGDM
     */
    public String getQyhgdm() {
        return qyhgdm;
    }

    /**
     * @param qyhgdm
     */
    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm == null ? null : qyhgdm.trim();
    }

    /**
     * @return NSRSBH
     */
    public String getNsrsbh() {
        return nsrsbh;
    }

    public String getZfFlag() {
        return zfFlag;
    }

    public void setZfFlag(String zfFlag) {
        this.zfFlag = zfFlag;
    }

    /**
     * @param nsrsbh
     */
    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh == null ? null : nsrsbh.trim();
    }

    /**
     * @return NSRMC
     */
    public String getNsrmc() {
        return nsrmc;
    }

    /**
     * @param nsrmc
     */
    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc == null ? null : nsrmc.trim();
    }

    /**
     * @return QYLX_DM
     */
    public String getQylxDm() {
        return qylxDm;
    }

    /**
     * @param qylxDm
     */
    public void setQylxDm(String qylxDm) {
        this.qylxDm = qylxDm == null ? null : qylxDm.trim();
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
     * @return TSJSFS_DM
     */
    public String getTsjsfsDm() {
        return tsjsfsDm;
    }

    /**
     * @param tsjsfsDm
     */
    public void setTsjsfsDm(String tsjsfsDm) {
        this.tsjsfsDm = tsjsfsDm == null ? null : tsjsfsDm.trim();
    }

    /**
     * @return SBYWBDM
     */
    public String getSbywbdm() {
        return sbywbdm;
    }

    /**
     * @param sbywbdm
     */
    public void setSbywbdm(String sbywbdm) {
        this.sbywbdm = sbywbdm == null ? null : sbywbdm.trim();
    }

    /**
     * @return SSSQ
     */
    public String getSssq() {
        return sssq;
    }

    /**
     * @param sssq
     */
    public void setSssq(String sssq) {
        this.sssq = sssq == null ? null : sssq.trim();
    }

    /**
     * @return SBPC
     */
    public String getSbpc() {
        return sbpc;
    }

    /**
     * @param sbpc
     */
    public void setSbpc(String sbpc) {
        this.sbpc = sbpc == null ? null : sbpc.trim();
    }

    /**
     * @return ZZSAMT
     */
    public BigDecimal getZzsamt() {
        return zzsamt;
    }

    /**
     * @param zzsamt
     */
    public void setZzsamt(BigDecimal zzsamt) {
        this.zzsamt = zzsamt;
    }

    /**
     * @return XFSAMT
     */
    public BigDecimal getXfsamt() {
        return xfsamt;
    }

    /**
     * @param xfsamt
     */
    public void setXfsamt(BigDecimal xfsamt) {
        this.xfsamt = xfsamt;
    }

    /**
     * @return SH_TIME
     */
    public Date getShTime() {
        return shTime;
    }

    /**
     * @param shTime
     */
    public void setShTime(Date shTime) {
        this.shTime = shTime;
    }

    /**
     * @return SHR
     */
    public String getShr() {
        return shr;
    }

    /**
     * @param shr
     */
    public void setShr(String shr) {
        this.shr = shr == null ? null : shr.trim();
    }

    /**
     * @return OP_DATE
     */
    public Date getOpDate() {
        return opDate;
    }

    /**
     * @param opDate
     */
    public void setOpDate(Date opDate) {
        this.opDate = opDate;
    }

    /**
     * @return OP_USER
     */
    public String getOpUser() {
        return opUser;
    }

    /**
     * @param opUser
     */
    public void setOpUser(String opUser) {
        this.opUser = opUser == null ? null : opUser.trim();
    }

    /**
     * @return TSYHMC
     */
    public String getTsyhmc() {
        return tsyhmc;
    }

    /**
     * @param tsyhmc
     */
    public void setTsyhmc(String tsyhmc) {
        this.tsyhmc = tsyhmc == null ? null : tsyhmc.trim();
    }

    /**
     * @return TSYHZH
     */
    public String getTsyhzh() {
        return tsyhzh;
    }

    /**
     * @param tsyhzh
     */
    public void setTsyhzh(String tsyhzh) {
        this.tsyhzh = tsyhzh == null ? null : tsyhzh.trim();
    }

    /**
     * @return QDBZ
     */
    public String getQdbz() {
        return qdbz;
    }

    /**
     * @param qdbz
     */
    public void setQdbz(String qdbz) {
        this.qdbz = qdbz == null ? null : qdbz.trim();
    }

    /**
     * @return QD_DATE
     */
    public Date getQdDate() {
        return qdDate;
    }

    /**
     * @param qdDate
     */
    public void setQdDate(Date qdDate) {
        this.qdDate = qdDate;
    }

    /**
     * @return QDNO
     */
    public String getQdno() {
        return qdno;
    }

    /**
     * @param qdno
     */
    public void setQdno(String qdno) {
        this.qdno = qdno == null ? null : qdno.trim();
    }

    /**
     * @return QD_USER
     */
    public String getQdUser() {
        return qdUser;
    }

    /**
     * @param qdUser
     */
    public void setQdUser(String qdUser) {
        this.qdUser = qdUser == null ? null : qdUser.trim();
    }

    /**
     * @return SJTBSJ
     */
    public Date getSjtbsj() {
        return sjtbsj;
    }

    /**
     * @param sjtbsj
     */
    public void setSjtbsj(Date sjtbsj) {
        this.sjtbsj = sjtbsj;
    }

    /**
     * @return SJTBCS
     */
    public BigDecimal getSjtbcs() {
        return sjtbcs;
    }

    /**
     * @param sjtbcs
     */
    public void setSjtbcs(BigDecimal sjtbcs) {
        this.sjtbcs = sjtbcs;
    }

    /**
     * @return YJFLAG
     */
    public String getYjflag() {
        return yjflag;
    }

    /**
     * @param yjflag
     */
    public void setYjflag(String yjflag) {
        this.yjflag = yjflag == null ? null : yjflag.trim();
    }

    /**
     * @return YJMSG
     */
    public String getYjmsg() {
        return yjmsg;
    }

    /**
     * @param yjmsg
     */
    public void setYjmsg(String yjmsg) {
        this.yjmsg = yjmsg == null ? null : yjmsg.trim();
    }

    /**
     * @return SJTBBZ
     */
    public String getSjtbbz() {
        return sjtbbz;
    }

    /**
     * @param sjtbbz
     */
    public void setSjtbbz(String sjtbbz) {
        this.sjtbbz = sjtbbz == null ? null : sjtbbz.trim();
    }

    /**
     * @return ZBJG_DM
     */
    public String getZbjgDm() {
        return zbjgDm;
    }

    /**
     * @param zbjgDm
     */
    public void setZbjgDm(String zbjgDm) {
        this.zbjgDm = zbjgDm == null ? null : zbjgDm.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", no=").append(no);
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", qyhgdm=").append(qyhgdm);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", nsrmc=").append(nsrmc);
        sb.append(", qylxDm=").append(qylxDm);
        sb.append(", flglcd=").append(flglcd);
        sb.append(", tsjsfsDm=").append(tsjsfsDm);
        sb.append(", sbywbdm=").append(sbywbdm);
        sb.append(", sssq=").append(sssq);
        sb.append(", sbpc=").append(sbpc);
        sb.append(", zzsamt=").append(zzsamt);
        sb.append(", xfsamt=").append(xfsamt);
        sb.append(", shTime=").append(shTime);
        sb.append(", shr=").append(shr);
        sb.append(", opDate=").append(opDate);
        sb.append(", opUser=").append(opUser);
        sb.append(", tsyhmc=").append(tsyhmc);
        sb.append(", tsyhzh=").append(tsyhzh);
        sb.append(", qdbz=").append(qdbz);
        sb.append(", qdDate=").append(qdDate);
        sb.append(", qdno=").append(qdno);
        sb.append(", qdUser=").append(qdUser);
        sb.append(", sjtbsj=").append(sjtbsj);
        sb.append(", sjtbcs=").append(sjtbcs);
        sb.append(", yjflag=").append(yjflag);
        sb.append(", yjmsg=").append(yjmsg);
        sb.append(", sjtbbz=").append(sjtbbz);
        sb.append(", zbjgDm=").append(zbjgDm);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}