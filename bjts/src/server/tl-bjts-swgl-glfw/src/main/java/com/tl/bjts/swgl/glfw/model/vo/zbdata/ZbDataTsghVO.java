package com.tl.bjts.swgl.glfw.model.vo.zbdata;

import java.io.Serializable;
import java.math.BigDecimal;

public class ZbDataTsghVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String  ghfsh; 	//供货企业税号
    private String  qymc; 	//	企业名称
    private String  jhje; 	//	进货金额
    private String  tse	; 	    //	退税额
    private String  fxqybz; 	//	风险企业标志
    private String  fxdqbz; 	//	风险地区标志
    private String  snwbz; 	//	省内外标志
    private String  fzchbz; 	//	非正常户标志
    private String  swjgdm; 	//	税务机关代码

    public String getGhfsh() {
        return this.ghfsh;

    }

    public void setGhfsh(String ghfsh) {
        this.ghfsh = ghfsh;
    }

    public String getQymc() {
        return this.qymc;

    }

    public void setQymc(String qymc) {
        this.qymc = qymc;
    }

    public String getJhje() {
        return this.jhje;

    }

    public void setJhje(String jhje) {
        this.jhje = jhje;
    }

    public String getTse() {
        return this.tse;

    }

    public void setTse(String tse) {
        this.tse = tse;
    }

    public String getFxqybz() {
        return this.fxqybz;

    }

    public void setFxqybz(String fxqybz) {
        this.fxqybz = fxqybz;
    }

    public String getFxdqbz() {
        return this.fxdqbz;

    }

    public void setFxdqbz(String fxdqbz) {
        this.fxdqbz = fxdqbz;
    }

    public String getSnwbz() {
        return this.snwbz;

    }

    public void setSnwbz(String snwbz) {
        this.snwbz = snwbz;
    }

    public String getFzchbz() {
        return this.fzchbz;

    }

    public void setFzchbz(String fzchbz) {
        this.fzchbz = fzchbz;
    }

    public String getSwjgdm() {
        return this.swjgdm;

    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }
}
