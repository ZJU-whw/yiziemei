package com.tl.bjts.swgl.cxfw.model.vo.cqwsb;

import java.math.BigDecimal;

/**
 * @description 自动审核条件对象
 * @author: Mamf
 * @date: 2025/1/7 18:20
 */
public class ZdshConditionVo {

    private BigDecimal sysl;

    private BigDecimal tssbsl;

    private BigDecimal dlsbsl;

    private BigDecimal tysl;

    private BigDecimal cksl;

    private String cytssbjl;

    private BigDecimal tssbmylaj;

    public BigDecimal getTssbmylaj() {
        return tssbmylaj;
    }

    public void setTssbmylaj(BigDecimal tssbmylaj) {
        this.tssbmylaj = tssbmylaj;
    }

    public BigDecimal getCksl() {
        return cksl;
    }

    public void setCksl(BigDecimal cksl) {
        this.cksl = cksl;
    }

    public BigDecimal getTysl() {
        return this.tysl;

    }

    public void setTysl(BigDecimal tysl) {
        this.tysl = tysl;
    }

    public BigDecimal getSysl() {
        return this.sysl;

    }

    public void setSysl(BigDecimal sysl) {
        this.sysl = sysl;
    }

    public BigDecimal getTssbsl() {
        return this.tssbsl;

    }

    public void setTssbsl(BigDecimal tssbsl) {
        this.tssbsl = tssbsl;
    }

    public BigDecimal getDlsbsl() {
        return this.dlsbsl;

    }

    public void setDlsbsl(BigDecimal dlsbsl) {
        this.dlsbsl = dlsbsl;
    }

    public String getCytssbjl() {
        return this.cytssbjl;

    }

    public void setCytssbjl(String cytssbjl) {
        this.cytssbjl = cytssbjl;
    }
}
