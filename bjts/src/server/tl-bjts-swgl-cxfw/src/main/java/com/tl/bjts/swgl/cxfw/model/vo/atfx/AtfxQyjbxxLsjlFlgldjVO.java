package com.tl.bjts.swgl.cxfw.model.vo.atfx;

/**
 * @author : sxf
 * @description : 案头分析-企业基本信息-历史记录-分类管理等级
 * @date : 2025/10/29 17:40
 */
public class AtfxQyjbxxLsjlFlgldjVO {

    /**
     * UUID，主键
     */
    private String uuid;

    /**
     * 登记序号
     */
    private String djxh;

    /**
     * 扩展内容
     */
    private String kznr;

    /**
     * 有效期起
     */
    private String yxqq;

    /**
     * 有效期止
     */
    private String yxqz;


    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getKznr() {
        return kznr;
    }

    public void setKznr(String kznr) {
        this.kznr = kznr;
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
        return "AtfxQyjbxxLsjlFlgldjVO{" +
                "uuid='" + uuid + '\'' +
                ", djxh='" + djxh + '\'' +
                ", kznr='" + kznr + '\'' +
                ", yxqq='" + yxqq + '\'' +
                ", yxqz='" + yxqz + '\'' +
                '}';
    }
}
