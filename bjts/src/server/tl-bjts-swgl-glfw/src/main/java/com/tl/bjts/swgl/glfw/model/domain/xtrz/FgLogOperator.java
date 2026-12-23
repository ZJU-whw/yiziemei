package com.tl.bjts.swgl.glfw.model.domain.xtrz;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "FG_LOG_OPERATOR")
public class FgLogOperator implements Serializable {
    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "FUNCNO")
    private String funcno;

    @Column(name = "ACTNO")
    private String actno;

    @Column(name = "LOGUSER")
    private String loguser;

    @Column(name = "LOGNR")
    private String lognr;

    @Column(name = "LOGTIME")
    private Date logtime;

    @Column(name = "LOGLEVEL")
    private String loglevel;

    @Column(name = "IP")
    private String ip;

    @Column(name = "MAC")
    private String mac;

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
     * @return FUNCNO
     */
    public String getFuncno() {
        return funcno;
    }

    /**
     * @param funcno
     */
    public void setFuncno(String funcno) {
        this.funcno = funcno == null ? null : funcno.trim();
    }

    /**
     * @return ACTNO
     */
    public String getActno() {
        return actno;
    }

    /**
     * @param actno
     */
    public void setActno(String actno) {
        this.actno = actno == null ? null : actno.trim();
    }

    /**
     * @return LOGUSER
     */
    public String getLoguser() {
        return loguser;
    }

    /**
     * @param loguser
     */
    public void setLoguser(String loguser) {
        this.loguser = loguser == null ? null : loguser.trim();
    }

    /**
     * @return LOGNR
     */
    public String getLognr() {
        return lognr;
    }

    /**
     * @param lognr
     */
    public void setLognr(String lognr) {
        this.lognr = lognr == null ? null : lognr.trim();
    }

    /**
     * @return LOGTIME
     */
    public Date getLogtime() {
        return logtime;
    }

    /**
     * @param logtime
     */
    public void setLogtime(Date logtime) {
        this.logtime = logtime;
    }

    /**
     * @return LOGLEVEL
     */
    public String getLoglevel() {
        return loglevel;
    }

    /**
     * @param loglevel
     */
    public void setLoglevel(String loglevel) {
        this.loglevel = loglevel == null ? null : loglevel.trim();
    }

    /**
     * @return IP
     */
    public String getIp() {
        return ip;
    }

    /**
     * @param ip
     */
    public void setIp(String ip) {
        this.ip = ip == null ? null : ip.trim();
    }

    /**
     * @return MAC
     */
    public String getMac() {
        return mac;
    }

    /**
     * @param mac
     */
    public void setMac(String mac) {
        this.mac = mac == null ? null : mac.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", funcno=").append(funcno);
        sb.append(", actno=").append(actno);
        sb.append(", loguser=").append(loguser);
        sb.append(", lognr=").append(lognr);
        sb.append(", logtime=").append(logtime);
        sb.append(", loglevel=").append(loglevel);
        sb.append(", ip=").append(ip);
        sb.append(", mac=").append(mac);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}