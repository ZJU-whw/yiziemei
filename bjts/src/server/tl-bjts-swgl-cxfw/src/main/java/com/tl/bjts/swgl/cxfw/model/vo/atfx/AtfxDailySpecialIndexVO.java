package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.common.ext.annotation.ExcelSetting;

import java.util.Date;

/**
 * @description 触发日常专项指标情况VO
 * @author: Mamf
 * @date: 2025/12/15 18:26
 */
public class AtfxDailySpecialIndexVO {

    /**
     * 登记序号（匹配djxh）
     */
    private String djxh;

    /**
     * 扫描日期
     */
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "扫描日期")
    private Date smrq;

    /**
     * 指标名称
     */
    @ExcelSetting(colTitleName = "专项监管指标名称")
    private String zbmc;


    /**
     * 扫描结果（正常/异常）
     */
    @ExcelSetting(colTitleName = "扫描结果")
    private String smjg;

    /**
     * 核实结果
     */
    @ExcelSetting(colTitleName = "核实结果类型")
    private String hsjg;

    /**
     * 核实日期
     */
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "核实日期")
    private Date hsrq;

    /**
     * 核实人员
     */
    @ExcelSetting(colTitleName = "核实人员")
    private String hsry;

    /**
     * 核实处理情况
     */
    @ExcelSetting(colTitleName = "核实处理情况")
    private String hsclqk;


    public String getDjxh() {
        return this.djxh;

    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public Date getSmrq() {
        return this.smrq;

    }

    public void setSmrq(Date smrq) {
        this.smrq = smrq;
    }

    public String getZbmc() {
        return this.zbmc;

    }

    public void setZbmc(String zbmc) {
        this.zbmc = zbmc;
    }

    public String getSmjg() {
        return this.smjg;

    }

    public void setSmjg(String smjg) {
        this.smjg = smjg;
    }

    public String getHsjg() {
        return this.hsjg;

    }

    public void setHsjg(String hsjg) {
        this.hsjg = hsjg;
    }

    public Date getHsrq() {
        return this.hsrq;

    }

    public void setHsrq(Date hsrq) {
        this.hsrq = hsrq;
    }

    public String getHsry() {
        return this.hsry;

    }

    public void setHsry(String hsry) {
        this.hsry = hsry;
    }

    public String getHsclqk() {
        return this.hsclqk;

    }

    public void setHsclqk(String hsclqk) {
        this.hsclqk = hsclqk;
    }
}
