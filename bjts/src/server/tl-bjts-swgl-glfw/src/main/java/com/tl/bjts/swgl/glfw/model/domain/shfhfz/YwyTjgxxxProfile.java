package com.tl.bjts.swgl.glfw.model.domain.shfhfz;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "YWY_TJGXXX")
public class YwyTjgxxxProfile implements Serializable {
    @Id
    @Column(name = "ZJHM")
    private String zjhm;

    @Column(name = "SJQYHS")
    private BigDecimal sjqyhs;

    @Column(name = "TJSJ")
    private Date tjsj;

    private static final long serialVersionUID = 1L;

    /**
     * @return ZJHM
     */
    public String getZjhm() {
        return zjhm;
    }

    /**
     * @param zjhm
     */
    public void setZjhm(String zjhm) {
        this.zjhm = zjhm == null ? null : zjhm.trim();
    }

    /**
     * @return SJQYHS
     */
    public BigDecimal getSjqyhs() {
        return sjqyhs;
    }

    /**
     * @param sjqyhs
     */
    public void setSjqyhs(BigDecimal sjqyhs) {
        this.sjqyhs = sjqyhs;
    }

    /**
     * @return TJSJ
     */
    public Date getTjsj() {
        return tjsj;
    }

    /**
     * @param tjsj
     */
    public void setTjsj(Date tjsj) {
        this.tjsj = tjsj;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", zjhm=").append(zjhm);
        sb.append(", sjqyhs=").append(sjqyhs);
        sb.append(", tjsj=").append(tjsj);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}