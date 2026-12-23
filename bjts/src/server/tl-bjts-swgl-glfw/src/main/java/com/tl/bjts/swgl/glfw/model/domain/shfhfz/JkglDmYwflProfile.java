package com.tl.bjts.swgl.glfw.model.domain.shfhfz;

import java.io.Serializable;
import javax.persistence.*;

@Table(name = "JKGL_DM_YWFL")
public class JkglDmYwflProfile implements Serializable {
    @Id
    @Column(name = "YWFL_DM")
    private String ywflDm;

    @Column(name = "YWFL_MC")
    private String ywflMc;

    @Column(name = "YWFL_JC")
    private String ywflJc;

    private static final long serialVersionUID = 1L;

    /**
     * @return YWFL_DM
     */
    public String getYwflDm() {
        return ywflDm;
    }

    /**
     * @param ywflDm
     */
    public void setYwflDm(String ywflDm) {
        this.ywflDm = ywflDm == null ? null : ywflDm.trim();
    }

    /**
     * @return YWFL_MC
     */
    public String getYwflMc() {
        return ywflMc;
    }

    /**
     * @param ywflMc
     */
    public void setYwflMc(String ywflMc) {
        this.ywflMc = ywflMc == null ? null : ywflMc.trim();
    }

    /**
     * @return YWFL_JC
     */
    public String getYwflJc() {
        return ywflJc;
    }

    /**
     * @param ywflJc
     */
    public void setYwflJc(String ywflJc) {
        this.ywflJc = ywflJc == null ? null : ywflJc.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", ywflDm=").append(ywflDm);
        sb.append(", ywflMc=").append(ywflMc);
        sb.append(", ywflJc=").append(ywflJc);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}