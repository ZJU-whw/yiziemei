package com.tl.bjts.swgl.glfw.model.dto.tseyc;

import com.tl.common.ext.annotation.RegexCheck;
import com.tl.common.ext.model.BaseListDTO;

/**
 * @Author whg
 * @create 2024/5/10 16:19
 * @description：
 */
public class TseYcQueryLogDTO extends BaseListDTO {

    /**
     * 税务机关代码
     */
    private String swjgDm;

    /**
     * 纳税人标识
     */
    private String nsrbs;

    /**
     * 纳税人识别号
     */
    private String nsrsbh;

    /**
     * 纳税人名称
     */
    private String nsrmc;

    /**
     * 统计年月：yyyyMM
     */
    @RegexCheck(pattern = "^(\\d{4})(\\d{2})$")
    private String tjny;

    /**
     * 退税计算方式：1-生产、2-外贸
     */
    private String tsjsfs;

    /**
     * 处理动作：0-放行、1-取消、2-退回
     */
    private String cldz;

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getNsrbs() {
        return nsrbs;
    }

    public void setNsrbs(String nsrbs) {
        this.nsrbs = nsrbs;
    }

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

    public String getTjny() {
        return tjny;
    }

    public void setTjny(String tjny) {
        this.tjny = tjny;
    }

    public String getTsjsfs() {
        return tsjsfs;
    }

    public void setTsjsfs(String tsjsfs) {
        this.tsjsfs = tsjsfs;
    }

    public String getCldz() {
        return cldz;
    }

    public void setCldz(String cldz) {
        this.cldz = cldz;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
