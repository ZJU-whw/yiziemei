package com.tl.bjts.swgl.glfw.model.domain.shfhfz;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "JKGL_FX_ZHZBSX_MBQY")
public class JkglFxZhzbsxMbqyModel implements Serializable {
    @Id
    @Column(name = "ZID")
    private BigDecimal zid;

    @Id
    @Column(name = "DJXH")
    private BigDecimal djxh;

    private static final long serialVersionUID = 1L;

    /**
     * @return ZID
     */
    public BigDecimal getZid() {
        return zid;
    }

    /**
     * @param zid
     */
    public void setZid(BigDecimal zid) {
        this.zid = zid;
    }

    /**
     * @return DJXH
     */
    public BigDecimal getDjxh() {
        return djxh;
    }

    /**
     * @param djxh
     */
    public void setDjxh(BigDecimal djxh) {
        this.djxh = djxh;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", zid=").append(zid);
        sb.append(", djxh=").append(djxh);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}