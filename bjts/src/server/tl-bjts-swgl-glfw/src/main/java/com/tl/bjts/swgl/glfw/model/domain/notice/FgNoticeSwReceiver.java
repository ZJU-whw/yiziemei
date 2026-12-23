package com.tl.bjts.swgl.glfw.model.domain.notice;

import java.io.Serializable;
import javax.persistence.*;

@Table(name = "FG_NOTICE_SW_RECEIVER")
public class FgNoticeSwReceiver implements Serializable {
    @Id
    @Column(name = "NOTICEID")
    private Long noticeid;

    @Id
    @Column(name = "OBJVAL")
    private String objval;

    private static final long serialVersionUID = 1L;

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
     * @return OBJVAL
     */
    public String getObjval() {
        return objval;
    }

    /**
     * @param objval
     */
    public void setObjval(String objval) {
        this.objval = objval == null ? null : objval.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", noticeid=").append(noticeid);
        sb.append(", objval=").append(objval);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}