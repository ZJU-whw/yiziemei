package com.tl.bjts.swgl.glfw.model.vo.mgsp;

import java.io.Serializable;
import java.util.List;

public class JcfxDmCksptreeVO implements Serializable {

    private String ckspJc;

    private String ckspDm;

    private String ckspMc;

    private String pid;

    private String pidJc;

    private List<JcfxDmCksptreeVO> item;

    private static final long serialVersionUID = 1L;

    public String getCkspJc() {
        return ckspJc;
    }

    public void setCkspJc(String ckspJc) {
        this.ckspJc = ckspJc;
    }

    public String getCkspDm() {
        return ckspDm;
    }

    public void setCkspDm(String ckspDm) {
        this.ckspDm = ckspDm;
    }

    public String getCkspMc() {
        return ckspMc;
    }

    public void setCkspMc(String ckspMc) {
        this.ckspMc = ckspMc;
    }

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public String getPidJc() {
        return pidJc;
    }

    public void setPidJc(String pidJc) {
        this.pidJc = pidJc;
    }

    public List<JcfxDmCksptreeVO> getItem() {
        return item;
    }

    public void setItem(List<JcfxDmCksptreeVO> item) {
        this.item = item;
    }
}