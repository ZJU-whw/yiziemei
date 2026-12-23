package com.tl.bjts.swgl.cxfw.model.vo.atfx;

/**
 * @author : sxf
 * @description : 案头分析-企业基本信息-变更记录基本信息
 * @date : 2025/10/29 17:32
 */
public class AtfxQyjbxxBgjlBaseVO {

    /**
     * 变更登记明细UUID，主键
     */
    private String bgdjmxuuid;

    /**
     * 登记序号
     */
    private String djxh;

    /**
     * 变更项目代码
     */
    private String bgxmDm;

    /**
     * 变更项目名称
     */
    private String bgxmmc;

    /**
     * 变更前内容
     */
    private String bgqnr;

    /**
     * 变更后内容
     */
    private String bghnr;

    /**
     * 录入日期
     */
    private String lrrq;


    public String getBgdjmxuuid() {
        return bgdjmxuuid;
    }

    public void setBgdjmxuuid(String bgdjmxuuid) {
        this.bgdjmxuuid = bgdjmxuuid;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getBgxmDm() {
        return bgxmDm;
    }

    public void setBgxmDm(String bgxmDm) {
        this.bgxmDm = bgxmDm;
    }

    public String getBgxmmc() {
        return bgxmmc;
    }

    public void setBgxmmc(String bgxmmc) {
        this.bgxmmc = bgxmmc;
    }

    public String getBgqnr() {
        return bgqnr;
    }

    public void setBgqnr(String bgqnr) {
        this.bgqnr = bgqnr;
    }

    public String getBghnr() {
        return bghnr;
    }

    public void setBghnr(String bghnr) {
        this.bghnr = bghnr;
    }

    public String getLrrq() {
        return lrrq;
    }

    public void setLrrq(String lrrq) {
        this.lrrq = lrrq;
    }


    @Override
    public String toString() {
        return "AtfxQyjbxxBgjlBaseVO{" +
                "bgdjmxuuid='" + bgdjmxuuid + '\'' +
                ", djxh='" + djxh + '\'' +
                ", bgxmDm='" + bgxmDm + '\'' +
                ", bgxmmc='" + bgxmmc + '\'' +
                ", bgqnr='" + bgqnr + '\'' +
                ", bghnr='" + bghnr + '\'' +
                ", lrrq='" + lrrq + '\'' +
                '}';
    }

}
