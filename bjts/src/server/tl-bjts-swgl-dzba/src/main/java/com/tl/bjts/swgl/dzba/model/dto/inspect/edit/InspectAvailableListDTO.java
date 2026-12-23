package com.tl.bjts.swgl.dzba.model.dto.inspect.edit;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.model.BaseListDTO;

import java.util.Date;

/**
 * @描述: 查询可用出口业务数据
 * @作者: likun
 * @时间: 2021/4/4 21:26
 */
public class InspectAvailableListDTO  extends BaseListDTO {
    @NotEmpty(msg = "社会信用代码不能为空")
    private String nsrsbh;
    @NotEmpty(msg = "申报业务种类不能为空")
    private String sbywzl;
    private String sssq; //所属时期
    private String sbpc; // 申报批次
    private String ckbgdh; //报关单号或代理证明号
    private String hth; //合同号
    private String glh; //关联号
    private Date ckrqq; //出口日期起
    private Date ckrqz; //出口日期止
    private String djxh; //登记序号
    private Integer sbpcI;//申报批次

    private String sbnd; // 申报年度
    private String sbxh; // 申报序号(生产企业使用)
    private String spdm; // 出口商品代码
    private String ghfnsrsbh; // 供货方纳税人识别号

    private String includeGcb; // 查询结果是否包含过程表
    private String includeDlzmh; // 查询结果是否包含代理证明号

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getSbywzl() {
        return sbywzl;
    }

    public void setSbywzl(String sbywzl) {
        this.sbywzl = sbywzl;
    }

    public String getSssq() {
        return sssq;
    }

    public void setSssq(String sssq) {
        this.sssq = sssq;
    }

    public String getSbpc() {
        return sbpc;
    }

    public void setSbpc(String sbpc) {
        this.sbpc = sbpc;
    }

    public String getCkbgdh() {
        return ckbgdh;
    }

    public void setCkbgdh(String ckbgdh) {
        this.ckbgdh = ckbgdh;
    }

    public String getHth() {
        return hth;
    }

    public void setHth(String hth) {
        this.hth = hth;
    }

    public String getGlh() {
        return glh;
    }

    public void setGlh(String glh) {
        this.glh = glh;
    }

    public Date getCkrqq() {
        return ckrqq;
    }

    public void setCkrqq(Date ckrqq) {
        this.ckrqq = ckrqq;
    }

    public Date getCkrqz() {
        return ckrqz;
    }

    public void setCkrqz(Date ckrqz) {
        this.ckrqz = ckrqz;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public Integer getSbpcI() {
        return sbpcI;
    }

    public void setSbpcI(Integer sbpcI) {
        this.sbpcI = sbpcI;
    }

    public String getSbnd() {
        return sbnd;
    }

    public void setSbnd(String sbnd) {
        this.sbnd = sbnd;
    }

    public String getIncludeGcb() {
        return includeGcb;
    }

    public void setIncludeGcb(String includeGcb) {
        this.includeGcb = includeGcb;
    }

    public String getIncludeDlzmh() {
        return includeDlzmh;
    }

    public void setIncludeDlzmh(String includeDlzmh) {
        this.includeDlzmh = includeDlzmh;
    }

    public String getSbxh() {
        return sbxh;
    }

    public void setSbxh(String sbxh) {
        this.sbxh = sbxh;
    }

    public String getSpdm() {
        return spdm;
    }

    public void setSpdm(String spdm) {
        this.spdm = spdm;
    }

    public String getGhfnsrsbh() {
        return ghfnsrsbh;
    }

    public void setGhfnsrsbh(String ghfnsrsbh) {
        this.ghfnsrsbh = ghfnsrsbh;
    }
}
