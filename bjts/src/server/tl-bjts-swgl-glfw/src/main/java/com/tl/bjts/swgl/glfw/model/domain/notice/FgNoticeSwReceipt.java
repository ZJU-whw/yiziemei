package com.tl.bjts.swgl.glfw.model.domain.notice;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "FG_NOTICE_SW_RECEIPT")
public class FgNoticeSwReceipt implements Serializable {
    @Id
    @Column(name = "NOTICEID")
    private Long noticeid;

    @Id
    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "RECEIPT_TIME")
    private Date receiptTime;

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
     * @return NSRSBH
     */
    public String getNsrsbh() {
        return nsrsbh;
    }

    /**
     * @param nsrsbh
     */
    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh == null ? null : nsrsbh.trim();
    }

    /**
     * @return RECEIPT_TIME
     */
    public Date getReceiptTime() {
        return receiptTime;
    }

    /**
     * @param receiptTime
     */
    public void setReceiptTime(Date receiptTime) {
        this.receiptTime = receiptTime;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", noticeid=").append(noticeid);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", receiptTime=").append(receiptTime);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}