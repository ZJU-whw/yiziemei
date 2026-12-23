package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.math.BigDecimal;

/**
 * @description 备案单证核查情况-备案任务下发及完成统计（EDOC_RECORD_TASK）
 * @author: mamf
 * @date: 2026/10/20
 */
public class BzdBaTaskVO {

    /** 下发批次 */
    private Long xfPcs;
    /** 下发涉及业务笔数 */
    private Long xfYwbs;
    /** 下发出口额 */
    private BigDecimal xfCke;
    /** 下发退免税额 */
    private BigDecimal xfTmse;
    /** 已完成备案批次（bazt='3'） */
    private Long wcPcs;
    /** 已完成备案涉及业务笔数 */
    private Long wcYwbs;
    /** 已完成备案出口额 */
    private BigDecimal wcCke;
    /** 已完成备案退免税额 */
    private BigDecimal wcTmse;
    /** 已完成备案单证份数 */
    private Long wcDzfs;

    public Long getXfPcs() {
        return xfPcs;
    }

    public void setXfPcs(Long xfPcs) {
        this.xfPcs = xfPcs;
    }

    public Long getXfYwbs() {
        return xfYwbs;
    }

    public void setXfYwbs(Long xfYwbs) {
        this.xfYwbs = xfYwbs;
    }

    public BigDecimal getXfCke() {
        return xfCke;
    }

    public void setXfCke(BigDecimal xfCke) {
        this.xfCke = xfCke;
    }

    public BigDecimal getXfTmse() {
        return xfTmse;
    }

    public void setXfTmse(BigDecimal xfTmse) {
        this.xfTmse = xfTmse;
    }

    public Long getWcPcs() {
        return wcPcs;
    }

    public void setWcPcs(Long wcPcs) {
        this.wcPcs = wcPcs;
    }

    public Long getWcYwbs() {
        return wcYwbs;
    }

    public void setWcYwbs(Long wcYwbs) {
        this.wcYwbs = wcYwbs;
    }

    public BigDecimal getWcCke() {
        return wcCke;
    }

    public void setWcCke(BigDecimal wcCke) {
        this.wcCke = wcCke;
    }

    public BigDecimal getWcTmse() {
        return wcTmse;
    }

    public void setWcTmse(BigDecimal wcTmse) {
        this.wcTmse = wcTmse;
    }

    public Long getWcDzfs() {
        return wcDzfs;
    }

    public void setWcDzfs(Long wcDzfs) {
        this.wcDzfs = wcDzfs;
    }
}
