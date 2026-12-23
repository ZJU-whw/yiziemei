package com.tl.bjts.swgl.glfw.model.domain.shfhfz;

import java.io.Serializable;
import javax.persistence.*;

@Table(name = "JCFX_DM_HY")
public class JcfxDmHyProfile implements Serializable {
    @Id
    @Column(name = "HY_DM")
    private String hyDm;

    @Column(name = "HY_MC")
    private String hyMc;

    @Column(name = "PID")
    private String pid;

    private static final long serialVersionUID = 1L;

    /**
     * @return HY_DM
     */
    public String getHyDm() {
        return hyDm;
    }

    /**
     * @param hyDm
     */
    public void setHyDm(String hyDm) {
        this.hyDm = hyDm == null ? null : hyDm.trim();
    }

    /**
     * @return HY_MC
     */
    public String getHyMc() {
        return hyMc;
    }

    /**
     * @param hyMc
     */
    public void setHyMc(String hyMc) {
        this.hyMc = hyMc == null ? null : hyMc.trim();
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

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", hyDm=").append(hyDm);
        sb.append(", hyMc=").append(hyMc);
        sb.append(", pid=").append(pid);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}