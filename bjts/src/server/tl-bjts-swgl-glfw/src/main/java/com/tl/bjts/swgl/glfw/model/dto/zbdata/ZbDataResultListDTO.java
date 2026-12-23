package com.tl.bjts.swgl.glfw.model.dto.zbdata;

import com.tl.common.ext.model.BaseListDTO;

import java.io.Serializable;

public class ZbDataResultListDTO extends BaseListDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String bgqId;

    /**
     * 纳税人识别号
     */
    private String nsrsbh;

    /**
     * 税务机关代码前缀
     * @return
     */
    private String preSwjgDm;

    /**
     * 报告期基期ID
     */
    private String bgqIdJq;

    /**
     * 纳税人登记序号
     */
    private String djxh;

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getBgqId() {
        return this.bgqId;

    }

    public void setBgqId(String bgqId) {
        this.bgqId = bgqId;
    }

    public String getPreSwjgDm() {
        return preSwjgDm;
    }

    public void setPreSwjgDm(String preSwjgDm) {
        this.preSwjgDm = preSwjgDm;
    }

    public String getBgqIdJq() {
        return bgqIdJq;
    }

    public void setBgqIdJq(String bgqIdJq) {
        this.bgqIdJq = bgqIdJq;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }
}
