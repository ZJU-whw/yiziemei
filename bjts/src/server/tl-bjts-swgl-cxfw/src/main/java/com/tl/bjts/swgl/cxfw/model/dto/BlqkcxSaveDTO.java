package com.tl.bjts.swgl.cxfw.model.dto;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.model.BaseListDTO;

import java.math.BigDecimal;

/**
 * @描述: 办理情况查询保存
 * @作者: likun
 * @时间: 2020/11/10 10:56
 */
public class BlqkcxSaveDTO {
    @NotEmpty(msg = "税务局机关代码不能为空")
    private String swjgdm;
    @NotEmpty(msg = "退税办理年月不能为空")
    private String ny;
    private BigDecimal byxdjhe;
    private BigDecimal syjzjhe;
    private BigDecimal byzhcktse;
    private BigDecimal byjhze;
    private BigDecimal byybltse;
    private BigDecimal byjhye;
    private BigDecimal byjhwcl;
    private BigDecimal bnljbltse;
    private BigDecimal bnljyzhse;

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getNy() {
        return ny;
    }

    public void setNy(String ny) {
        this.ny = ny;
    }

    public BigDecimal getByxdjhe() {
        return byxdjhe;
    }

    public void setByxdjhe(BigDecimal byxdjhe) {
        this.byxdjhe = byxdjhe;
    }

    public BigDecimal getSyjzjhe() {
        return syjzjhe;
    }

    public void setSyjzjhe(BigDecimal syjzjhe) {
        this.syjzjhe = syjzjhe;
    }

    public BigDecimal getByzhcktse() {
        return byzhcktse;
    }

    public void setByzhcktse(BigDecimal byzhcktse) {
        this.byzhcktse = byzhcktse;
    }

    public BigDecimal getByjhze() {
        return byjhze;
    }

    public void setByjhze(BigDecimal byjhze) {
        this.byjhze = byjhze;
    }

    public BigDecimal getByybltse() {
        return byybltse;
    }

    public void setByybltse(BigDecimal byybltse) {
        this.byybltse = byybltse;
    }

    public BigDecimal getByjhye() {
        return byjhye;
    }

    public void setByjhye(BigDecimal byjhye) {
        this.byjhye = byjhye;
    }

    public BigDecimal getByjhwcl() {
        return byjhwcl;
    }

    public void setByjhwcl(BigDecimal byjhwcl) {
        this.byjhwcl = byjhwcl;
    }

    public BigDecimal getBnljbltse() {
        return bnljbltse;
    }

    public void setBnljbltse(BigDecimal bnljbltse) {
        this.bnljbltse = bnljbltse;
    }

    public BigDecimal getBnljyzhse() {
        return bnljyzhse;
    }

    public void setBnljyzhse(BigDecimal bnljyzhse) {
        this.bnljyzhse = bnljyzhse;
    }
}
