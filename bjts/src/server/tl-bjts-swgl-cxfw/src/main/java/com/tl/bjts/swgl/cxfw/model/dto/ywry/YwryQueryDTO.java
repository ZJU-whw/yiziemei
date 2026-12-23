package com.tl.bjts.swgl.cxfw.model.dto.ywry;

import com.tl.common.ext.model.BaseListDTO;

import java.math.BigDecimal;
import java.util.List;

/**
 * 说明：备案情况查询（税务端第二个菜单）列表查询入参
 * 说明：企业视角与业务员视角入参合并为一份，由后端按接口路径决定生效的字段集
 * 说明：orderSql 由前端列头排序直接下传，SQL 层 ${} 拼接，故只能使用白名单列名
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class YwryQueryDTO extends BaseListDTO {

    /**
     * 企业标识：纳税人识别号或企业名称，模糊匹配
     */
    private String entKey;

    /**
     * 企业登记序号，精确匹配（企业视角下钻带入）
     */
    private String djxh;

    /**
     * 主管退税机关，精确匹配，不传表示当前登录人机关及下属
     */
    private String swjgdm;

    /**
     * 企业分组代码（接单分组），精确匹配 tl_bjts.gs_dj_cktmsdab.zs_swjg_dm
     * 说明：由「税务机关」下拉联动带出，选择后查询范围限定为该分组内的企业；不传表示不限分组
     */
    private String qyfzdm;

    /**
     * 分类管理等级（A/B/C/D），精确匹配，不传表示全部
     */
    private String flgldj;

    /**
     * 有/无备案：1 有备案 / 0 无备案 / 空 全部
     */
    private String hasBa;

    /**
     * 证件类型，精确匹配
     */
    private String zjlx;

    /**
     * 证件号码，模糊匹配，字母不区分大小写
     */
    private String zjhm;

    /**
     * 业务员姓名，模糊匹配
     */
    private String ywyxm;

    /**
     * 备案状态：0 未备案 / 1 待确认 / 2 已备案，空表示全部
     */
    private String bazt;

    /**
     * 业务员状态：1 在职（全职）/ 2 在职（兼职）/ 3 离职 / * 在职*（排除离职）/ 空 全部
     */
    private String ywyzt;

    /**
     * 备案时间起 yyyy-MM-dd，含当天
     */
    private String basjQ;

    /**
     * 备案时间止 yyyy-MM-dd，含当天
     */
    private String basjZ;

    /**
     * 辖区代码（由业务层按当前操作员回填，外部传入无效）
     */
    private String qxdm;

    /**
     * 备案ID（明细接口用，列表查询不使用）
     */
    private BigDecimal baId;

    private List<String> ywyztList;

    public List<String> getYwyztList() {
        return this.ywyztList;

    }

    public void setYwyztList(List<String> ywyztList) {
        this.ywyztList = ywyztList;
    }

    public String getEntKey() {
        return entKey;
    }

    public void setEntKey(String entKey) {
        this.entKey = entKey;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getQyfzdm() {
        return qyfzdm;
    }

    public void setQyfzdm(String qyfzdm) {
        this.qyfzdm = qyfzdm;
    }

    public String getFlgldj() {
        return flgldj;
    }

    public void setFlgldj(String flgldj) {
        this.flgldj = flgldj;
    }

    public String getHasBa() {
        return hasBa;
    }

    public void setHasBa(String hasBa) {
        this.hasBa = hasBa;
    }

    public String getZjlx() {
        return zjlx;
    }

    public void setZjlx(String zjlx) {
        this.zjlx = zjlx;
    }

    public String getZjhm() {
        return zjhm;
    }

    public void setZjhm(String zjhm) {
        this.zjhm = zjhm;
    }

    public String getYwyxm() {
        return ywyxm;
    }

    public void setYwyxm(String ywyxm) {
        this.ywyxm = ywyxm;
    }

    public String getBazt() {
        return bazt;
    }

    public void setBazt(String bazt) {
        this.bazt = bazt;
    }

    public String getYwyzt() {
        return ywyzt;
    }

    public void setYwyzt(String ywyzt) {
        this.ywyzt = ywyzt;
    }

    public String getBasjQ() {
        return basjQ;
    }

    public void setBasjQ(String basjQ) {
        this.basjQ = basjQ;
    }

    public String getBasjZ() {
        return basjZ;
    }

    public void setBasjZ(String basjZ) {
        this.basjZ = basjZ;
    }

    public String getQxdm() {
        return qxdm;
    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    public BigDecimal getBaId() {
        return baId;
    }

    public void setBaId(BigDecimal baId) {
        this.baId = baId;
    }

    @Override
    public String toString() {
        return "YwryQueryDTO{" +
                "entKey='" + entKey + '\'' +
                ", djxh='" + djxh + '\'' +
                ", swjgdm='" + swjgdm + '\'' +
                ", qyfzdm='" + qyfzdm + '\'' +
                ", flgldj='" + flgldj + '\'' +
                ", hasBa='" + hasBa + '\'' +
                ", zjlx='" + zjlx + '\'' +
                ", zjhm='" + zjhm + '\'' +
                ", ywyxm='" + ywyxm + '\'' +
                ", bazt='" + bazt + '\'' +
                ", ywyzt='" + ywyzt + '\'' +
                ", basjQ='" + basjQ + '\'' +
                ", basjZ='" + basjZ + '\'' +
                ", qxdm='" + qxdm + '\'' +
                '}';
    }
}
