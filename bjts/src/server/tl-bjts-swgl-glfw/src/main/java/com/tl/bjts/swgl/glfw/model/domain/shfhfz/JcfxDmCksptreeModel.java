package com.tl.bjts.swgl.glfw.model.domain.shfhfz;

import java.io.Serializable;
import javax.persistence.*;

@Table(name = "JCFX_DM_CKSPTREE")
public class JcfxDmCksptreeModel implements Serializable {
    @Id
    @Column(name = "CKSP_JC")
    private String ckspJc;

    @Id
    @Column(name = "CKSP_DM")
    private String ckspDm;

    @Column(name = "CKSP_MC")
    private String ckspMc;

    @Column(name = "PID")
    private String pid;

    @Column(name = "PID_JC")
    private String pidJc;

    private static final long serialVersionUID = 1L;

    /**
     * @return CKSP_JC
     */
    public String getCkspJc() {
        return ckspJc;
    }

    /**
     * @param ckspJc
     */
    public void setCkspJc(String ckspJc) {
        this.ckspJc = ckspJc == null ? null : ckspJc.trim();
    }

    /**
     * @return CKSP_DM
     */
    public String getCkspDm() {
        return ckspDm;
    }

    /**
     * @param ckspDm
     */
    public void setCkspDm(String ckspDm) {
        this.ckspDm = ckspDm == null ? null : ckspDm.trim();
    }

    /**
     * @return CKSP_MC
     */
    public String getCkspMc() {
        return ckspMc;
    }

    /**
     * @param ckspMc
     */
    public void setCkspMc(String ckspMc) {
        this.ckspMc = ckspMc == null ? null : ckspMc.trim();
    }

    /**
     * @return PID
     */
    public String getPid() {
        return pid;
    }

    /**
     * @param pid
     */
    public void setPid(String pid) {
        this.pid = pid == null ? null : pid.trim();
    }

    /**
     * @return PID_JC
     */
    public String getPidJc() {
        return pidJc;
    }

    /**
     * @param pidJc
     */
    public void setPidJc(String pidJc) {
        this.pidJc = pidJc == null ? null : pidJc.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", ckspJc=").append(ckspJc);
        sb.append(", ckspDm=").append(ckspDm);
        sb.append(", ckspMc=").append(ckspMc);
        sb.append(", pid=").append(pid);
        sb.append(", pidJc=").append(pidJc);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}