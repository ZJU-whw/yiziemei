package com.tl.bjts.swgl.glfw.model.dto.xmgl;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.model.BaseListDTO;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * @author: whg
 * @date: 2022/8/1
 * @description 项目管理-目标企业预览入参
 */
public class XmglMbqyylDTO extends BaseListDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotEmpty(msg = "项目序号不能为空")
    private BigDecimal id;

    /**
     * 退税计算方式：1-生产，2-外贸
     */
    private String tsjsfsDm;

    /**
     * 	(约束)税务机关代码，以逗号分隔
     */
    private String swjg;

    /**
     * 分类管理等级
     */
    private String flglcd;

    /**
     * 登记注册类型
     */
    private String djzclx;

    /**
     * 行业代码
     */
    private String hy;

    /**
     * 纳税人状态
     */
    private String nsrzt;

    /**
     * 出口规模
     */
    private String ckgm;

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getTsjsfsDm() {
        return tsjsfsDm;
    }

    public void setTsjsfsDm(String tsjsfsDm) {
        this.tsjsfsDm = tsjsfsDm;
    }

    public String getSwjg() {
        return swjg;
    }

    public void setSwjg(String swjg) {
        this.swjg = swjg;
    }

    public String getFlglcd() {
        return flglcd;
    }

    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd;
    }

    public String getDjzclx() {
        return djzclx;
    }

    public void setDjzclx(String djzclx) {
        this.djzclx = djzclx;
    }

    public String getHy() {
        return hy;
    }

    public void setHy(String hy) {
        this.hy = hy;
    }

    public String getNsrzt() {
        return nsrzt;
    }

    public void setNsrzt(String nsrzt) {
        this.nsrzt = nsrzt;
    }

    public String getCkgm() {
        return ckgm;
    }

    public void setCkgm(String ckgm) {
        this.ckgm = ckgm;
    }
}
