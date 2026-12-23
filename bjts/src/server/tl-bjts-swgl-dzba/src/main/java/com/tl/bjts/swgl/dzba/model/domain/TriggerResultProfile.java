package com.tl.bjts.swgl.dzba.model.domain;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "EDOC_RECORD_TRIGGER_RESULT")
public class TriggerResultProfile implements Serializable {
    @Id
    @Column(name = "BUSIKEY")
    private String busikey;

    @Column(name = "CLJG")
    private String cljg;

    @Column(name = "MSG")
    private String msg;

    @Column(name = "CJSJ")
    private Date cjsj;

    @Column(name = "XGSJ")
    private Date xgsj;

    @Column(name = "SJLY")
    private String sjly;

    @Column(name = "LCSLID")
    private String lcslid;

    private static final long serialVersionUID = 1L;

    /**
     * @return BUSIKEY
     */
    public String getBusikey() {
        return busikey;
    }

    /**
     * @param busikey
     */
    public void setBusikey(String busikey) {
        this.busikey = busikey == null ? null : busikey.trim();
    }

    /**
     * @return CLJG
     */
    public String getCljg() {
        return cljg;
    }

    /**
     * @param cljg
     */
    public void setCljg(String cljg) {
        this.cljg = cljg == null ? null : cljg.trim();
    }

    /**
     * @return MSG
     */
    public String getMsg() {
        return msg;
    }

    /**
     * @param msg
     */
    public void setMsg(String msg) {
        this.msg = msg == null ? null : msg.trim();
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
     * @return XGSJ
     */
    public Date getXgsj() {
        return xgsj;
    }

    /**
     * @param xgsj
     */
    public void setXgsj(Date xgsj) {
        this.xgsj = xgsj;
    }

    /**
     * @return SJLY
     */
    public String getSjly() {
        return sjly;
    }

    /**
     * @param sjly
     */
    public void setSjly(String sjly) {
        this.sjly = sjly == null ? null : sjly.trim();
    }

    /**
     * @return LCSLID
     */
    public String getLcslid() {
        return lcslid;
    }

    /**
     * @param lcslid
     */
    public void setLcslid(String lcslid) {
        this.lcslid = lcslid == null ? null : lcslid.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", busikey=").append(busikey);
        sb.append(", cljg=").append(cljg);
        sb.append(", msg=").append(msg);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", xgsj=").append(xgsj);
        sb.append(", sjly=").append(sjly);
        sb.append(", lcslid=").append(lcslid);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}