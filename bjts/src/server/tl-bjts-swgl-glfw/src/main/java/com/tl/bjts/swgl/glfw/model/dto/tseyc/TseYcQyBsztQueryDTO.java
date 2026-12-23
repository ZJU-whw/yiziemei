package com.tl.bjts.swgl.glfw.model.dto.tseyc;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.RegexCheck;
import com.tl.common.ext.model.BaseListDTO;

/**
 * @Author whg
 * @create 2024/5/10 16:19
 * @description：
 */
public class TseYcQyBsztQueryDTO extends BaseListDTO {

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
     * 年月：yyyyMM
     */
    @RegexCheck(pattern = "^(\\d{4})(\\d{2})$")
    private String tjny;

    /**
     * 退税计算方式：1-生产、2-外贸
     */
    private String tsjsfs;

    /**
     * 上报标志：0-未上报、1-已上报
     */
    private String sbbz;

    /**
     * 重点企业标志：Y-是，N-否
     */
    private String zdbz;

    /**
     * 报送来源 ：bsly    1-易税云单证备案  2-老电局便捷退税
     */
    @NotEmpty
    private String bsly;

    public String getBsly() {
        return this.bsly;

    }

    public void setBsly(String bsly) {
        this.bsly = bsly;
    }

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

    public String getSbbz() {
        return sbbz;
    }

    public void setSbbz(String sbbz) {
        this.sbbz = sbbz;
    }

    public String getZdbz() {
        return zdbz;
    }

    public void setZdbz(String zdbz) {
        this.zdbz = zdbz;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
