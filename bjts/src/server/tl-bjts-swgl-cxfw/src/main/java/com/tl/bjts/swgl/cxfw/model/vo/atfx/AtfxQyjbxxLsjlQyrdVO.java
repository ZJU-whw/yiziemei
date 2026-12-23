package com.tl.bjts.swgl.cxfw.model.vo.atfx;

/**
 * @author : sxf
 * @description : 案头分析-企业基本信息-历史记录-企业认定
 * @date : 2025/10/29 17:40
 */
public class AtfxQyjbxxLsjlQyrdVO {

    /**
     * 认定凭证UUID，主键
     */
    private String rdpzuuid;

    /**
     * 登记序号
     */
    private String djxh;

    /**
     * 纳税人资格类型代码
     */
    private String nsrzglxDm;

    /**
     * 纳税人资格类型名称
     */
    private String nsrzglxmc;

    /**
     * 有效期起
     */
    private String yxqq;

    /**
     * 有效期止
     */
    private String yxqz;


    public String getRdpzuuid() {
        return rdpzuuid;
    }

    public void setRdpzuuid(String rdpzuuid) {
        this.rdpzuuid = rdpzuuid;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getNsrzglxDm() {
        return nsrzglxDm;
    }

    public void setNsrzglxDm(String nsrzglxDm) {
        this.nsrzglxDm = nsrzglxDm;
    }

    public String getNsrzglxmc() {
        return nsrzglxmc;
    }

    public void setNsrzglxmc(String nsrzglxmc) {
        this.nsrzglxmc = nsrzglxmc;
    }

    public String getYxqq() {
        return yxqq;
    }

    public void setYxqq(String yxqq) {
        this.yxqq = yxqq;
    }

    public String getYxqz() {
        return yxqz;
    }

    public void setYxqz(String yxqz) {
        this.yxqz = yxqz;
    }


    @Override
    public String toString() {
        return "AtfxQyjbxxLsjlQyrdVO{" +
                "rdpzuuid='" + rdpzuuid + '\'' +
                ", djxh='" + djxh + '\'' +
                ", nsrzglxDm='" + nsrzglxDm + '\'' +
                ", nsrzglxmc='" + nsrzglxmc + '\'' +
                ", yxqq='" + yxqq + '\'' +
                ", yxqz='" + yxqz + '\'' +
                '}';
    }
}
