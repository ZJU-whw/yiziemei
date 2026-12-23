package com.tl.bjts.swgl.glfw.model.vo.jdgl;

/**
 * Created by Neo Lin on 2017/9/18.
 */
public class JdModeVo {
    private Long id;
    private String swjgDm;
    private String flgl;
    private String jsMode;
    private String sbywbDm;
    private String qybz;
    private String jdMode;
    private String yjClose;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getFlgl() {
        return flgl;
    }

    public void setFlgl(String flgl) {
        this.flgl = flgl;
    }

    public String getJsMode() {
        return jsMode;
    }

    public void setJsMode(String jsMode) {
        this.jsMode = jsMode;
    }

    public String getSbywbDm() {
        return sbywbDm;
    }

    public void setSbywbDm(String sbywbDm) {
        this.sbywbDm = sbywbDm;
    }

    public String getQybz() {
        return qybz;
    }

    public void setQybz(String qybz) {
        this.qybz = qybz;
    }

    public String getJdMode() {
        return jdMode;
    }

    public void setJdMode(String jdMode) {
        this.jdMode = jdMode;
    }

    public String getYjClose() {
        return yjClose;
    }

    public void setYjClose(String yjClose) {
        this.yjClose = yjClose;
    }

    @Override
    public String toString() {
        return "JdModeVo{" +
                "id=" + id +
                ", swjgDm='" + swjgDm + '\'' +
                ", flgl='" + flgl + '\'' +
                ", jsMode='" + jsMode + '\'' +
                ", sbywbDm='" + sbywbDm + '\'' +
                ", qybz='" + qybz + '\'' +
                ", jdMode='" + jdMode + '\'' +
                ", yjClose='" + yjClose + '\'' +
                '}';
    }
}
