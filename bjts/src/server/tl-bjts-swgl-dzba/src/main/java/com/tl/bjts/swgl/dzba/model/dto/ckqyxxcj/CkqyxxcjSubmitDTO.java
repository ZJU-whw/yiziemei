package com.tl.bjts.swgl.dzba.model.dto.ckqyxxcj;

/**
 * @author : likun
 * @description : 出口企信息采集报送数据传输对象
 * @date : 2024/11/29 16:27
 */
public class CkqyxxcjSubmitDTO {
    /**
     *  统一社会信用代码
     */
    private String nsrsbh;
    /**
     *  纳税人名称
     */
    private String nsrmc;
    /**
     *  注册地址
     */
    private String zcjydz;
    /**
     *  实际经营地址
     */
    private String sjjydz;
    /**
     *  经营办公场所-仓库面积（平方米）
     */
    private Long yjbgcsMj;
    /**
     *  经营办公场所-产权, 自有/租赁，存储中文，可以存在多个，以英文逗号隔开
     */
    private String yjbgcsCq;
    /**
     *  法定代表人姓名
     */
    private String fddbrXm;
    /**
     *  法定代表人联系电话
     */
    private String fddbrLxdh;
    /**
     *  实际经营人姓名
     */
    private String sjjyrXm;
    /**
     *  实际经营人联系电话
     */
    private String sjjyrLxdh;
    /**
     *  办税人员姓名
     */
    private String bsrXm;
    /**
     *  办税人员联系电话
     */
    private String bsrLxdh;
    /**
     *  主要生产设备（生产企业有效，显示）
     */
    private String zyscsb;

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getZcjydz() {
        return zcjydz;
    }

    public void setZcjydz(String zcjydz) {
        this.zcjydz = zcjydz;
    }

    public String getSjjydz() {
        return sjjydz;
    }

    public void setSjjydz(String sjjydz) {
        this.sjjydz = sjjydz;
    }

    public Long getYjbgcsMj() {
        return yjbgcsMj;
    }

    public void setYjbgcsMj(Long yjbgcsMj) {
        this.yjbgcsMj = yjbgcsMj;
    }

    public String getYjbgcsCq() {
        return yjbgcsCq;
    }

    public void setYjbgcsCq(String yjbgcsCq) {
        this.yjbgcsCq = yjbgcsCq;
    }

    public String getFddbrXm() {
        return fddbrXm;
    }

    public void setFddbrXm(String fddbrXm) {
        this.fddbrXm = fddbrXm;
    }

    public String getFddbrLxdh() {
        return fddbrLxdh;
    }

    public void setFddbrLxdh(String fddbrLxdh) {
        this.fddbrLxdh = fddbrLxdh;
    }

    public String getSjjyrXm() {
        return sjjyrXm;
    }

    public void setSjjyrXm(String sjjyrXm) {
        this.sjjyrXm = sjjyrXm;
    }

    public String getSjjyrLxdh() {
        return sjjyrLxdh;
    }

    public void setSjjyrLxdh(String sjjyrLxdh) {
        this.sjjyrLxdh = sjjyrLxdh;
    }

    public String getBsrXm() {
        return bsrXm;
    }

    public void setBsrXm(String bsrXm) {
        this.bsrXm = bsrXm;
    }

    public String getBsrLxdh() {
        return bsrLxdh;
    }

    public void setBsrLxdh(String bsrLxdh) {
        this.bsrLxdh = bsrLxdh;
    }

    public String getZyscsb() {
        return zyscsb;
    }

    public void setZyscsb(String zyscsb) {
        this.zyscsb = zyscsb;
    }


    @Override
    public String toString() {
        return "CkqyxxcjSubmitDTO{" +
                "nsrsbh='" + nsrsbh + '\'' +
                ", nsrmc='" + nsrmc + '\'' +
                ", zcjydz='" + zcjydz + '\'' +
                ", sjjydz='" + sjjydz + '\'' +
                ", yjbgcsMj=" + yjbgcsMj +
                ", yjbgcsCq='" + yjbgcsCq + '\'' +
                ", fddbrXm='" + fddbrXm + '\'' +
                ", fddbrLxdh='" + fddbrLxdh + '\'' +
                ", sjjyrXm='" + sjjyrXm + '\'' +
                ", sjjyrLxdh='" + sjjyrLxdh + '\'' +
                ", bsrXm='" + bsrXm + '\'' +
                ", bsrLxdh='" + bsrLxdh + '\'' +
                ", zyscsb='" + zyscsb + '\'' +
                '}';
    }
}
