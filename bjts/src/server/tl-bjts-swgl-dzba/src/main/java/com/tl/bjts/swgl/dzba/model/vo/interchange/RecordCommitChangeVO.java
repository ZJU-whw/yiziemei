package com.tl.bjts.swgl.dzba.model.vo.interchange;

import java.util.Date;

/**
 * @描述: 单证备案目录报送（用于交互） vo
 * @作者: likun
 * @时间: 2021/3/18 15:22
 */
public class RecordCommitChangeVO {
    private String nsrsbh; // 纳税人识别号
    private String baxh; // 备案序号
    private Integer ckywbs; // 出口业务笔数
    private Integer dzfs; // 单证份数
    private Date basj; // 备案时间
    private String bazt; // 备案状态

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getBaxh() {
        return baxh;
    }

    public void setBaxh(String baxh) {
        this.baxh = baxh;
    }

    public Integer getCkywbs() {
        return ckywbs;
    }

    public void setCkywbs(Integer ckywbs) {
        this.ckywbs = ckywbs;
    }

    public Integer getDzfs() {
        return dzfs;
    }

    public void setDzfs(Integer dzfs) {
        this.dzfs = dzfs;
    }

    public Date getBasj() {
        return basj;
    }

    public void setBasj(Date basj) {
        this.basj = basj;
    }

    public String getBazt() {
        return bazt;
    }

    public void setBazt(String bazt) {
        this.bazt = bazt;
    }
}
