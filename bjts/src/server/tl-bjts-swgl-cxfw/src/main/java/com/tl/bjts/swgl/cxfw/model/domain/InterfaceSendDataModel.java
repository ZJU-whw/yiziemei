package com.tl.bjts.swgl.cxfw.model.domain;

import java.io.Serializable;
import javax.persistence.*;

@Table(name = "INTERFACE_SEND_DATA")
public class InterfaceSendDataModel implements Serializable {
    @Id
    @Column(name = "BIZID")
    private String bizid;

    @Column(name = "REQUEST")
    private byte[] request;

    @Column(name = "RESPONSE")
    private byte[] response;

    private static final long serialVersionUID = 1L;

    /**
     * @return BIZID
     */
    public String getBizid() {
        return bizid;
    }

    /**
     * @param bizid
     */
    public void setBizid(String bizid) {
        this.bizid = bizid == null ? null : bizid.trim();
    }

    /**
     * @return REQUEST
     */
    public byte[] getRequest() {
        return request;
    }

    /**
     * @param request
     */
    public void setRequest(byte[] request) {
        this.request = request;
    }

    /**
     * @return RESPONSE
     */
    public byte[] getResponse() {
        return response;
    }

    /**
     * @param response
     */
    public void setResponse(byte[] response) {
        this.response = response;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", bizid=").append(bizid);
        sb.append(", request=").append(request);
        sb.append(", response=").append(response);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}