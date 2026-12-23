package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.bjts.swgl.general.annotation.Dict;

import java.math.BigDecimal;

/**
 * @author : sxf
 * @description : 案头分析-企业基本信息-股东信息
 * @date : 2025/10/30 13:36
 */
public class AtfxQyjbxxGdxxVO {

    /**
     * UUID，主键
     */
    private String uuid;

    /**
     * 登记序号
     */
    private String djxh;

    /**
     * 投资方（合伙人）名称
     */
    private String tzfhhhrmc;

    /**
     * 投资比例
     */
    private BigDecimal tzbl;

    /**
     * 投资方（合伙人）证件号码
     */
    private String tzfhhhrzjhm;

    /**
     * 投资方（合伙人）证件种类代码
     */
    @Dict("sfzjlx")
    private String tzfhhhrzjzlDm;

    /**
     * 国家或地区数字代码
     */
    private String gjhdqszDm;

    /**
     * 国家或地区名称
     */
    private String gjhdqszMc;

    /**
     * 投资方经济性质代码
     */
    @Dict("djzclx")
    private String tzfjjxzDm;

    /**
     * 投资方经济性质名称
     */
    @Dict("djzclx")
    private String tzfjjxzMc;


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

    public String getTzfhhhrmc() {
        return tzfhhhrmc;
    }

    public void setTzfhhhrmc(String tzfhhhrmc) {
        this.tzfhhhrmc = tzfhhhrmc;
    }

    public BigDecimal getTzbl() {
        return tzbl;
    }

    public void setTzbl(BigDecimal tzbl) {
        this.tzbl = tzbl;
    }

    public String getTzfhhhrzjhm() {
        return tzfhhhrzjhm;
    }

    public void setTzfhhhrzjhm(String tzfhhhrzjhm) {
        this.tzfhhhrzjhm = tzfhhhrzjhm;
    }

    public String getTzfhhhrzjzlDm() {
        return tzfhhhrzjzlDm;
    }

    public void setTzfhhhrzjzlDm(String tzfhhhrzjzlDm) {
        this.tzfhhhrzjzlDm = tzfhhhrzjzlDm;
    }

    public String getGjhdqszDm() {
        return gjhdqszDm;
    }

    public void setGjhdqszDm(String gjhdqszDm) {
        this.gjhdqszDm = gjhdqszDm;
    }

    public String getGjhdqszMc() {
        return gjhdqszMc;
    }

    public void setGjhdqszMc(String gjhdqszMc) {
        this.gjhdqszMc = gjhdqszMc;
    }

    public String getTzfjjxzDm() {
        return tzfjjxzDm;
    }

    public void setTzfjjxzDm(String tzfjjxzDm) {
        this.tzfjjxzDm = tzfjjxzDm;
    }

    public String getTzfjjxzMc() {
        return tzfjjxzMc;
    }

    public void setTzfjjxzMc(String tzfjjxzMc) {
        this.tzfjjxzMc = tzfjjxzMc;
    }

    @Override
    public String toString() {
        return "AtfxQyjbxxGdxxVO{" +
                "uuid='" + uuid + '\'' +
                ", djxh='" + djxh + '\'' +
                ", tzfhhhrmc='" + tzfhhhrmc + '\'' +
                ", tzbl='" + tzbl + '\'' +
                ", tzfhhhrzjhm='" + tzfhhhrzjhm + '\'' +
                ", tzfhhhrzjzlDm='" + tzfhhhrzjzlDm + '\'' +
                ", gjhdqszDm='" + gjhdqszDm + '\'' +
                ", gjhdqszMc='" + gjhdqszMc + '\'' +
                ", tzfjjxzDm='" + tzfjjxzDm + '\'' +
                ", tzfjjxzMc='" + tzfjjxzMc + '\'' +
                '}';
    }
}
