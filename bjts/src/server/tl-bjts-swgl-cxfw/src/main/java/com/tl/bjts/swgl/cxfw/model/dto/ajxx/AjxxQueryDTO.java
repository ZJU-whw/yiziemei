package com.tl.bjts.swgl.cxfw.model.dto.ajxx;

/**
 * 说明：案件信息传递单/共享库列表查询条件
 * 说明：qxdm 由服务端按登录人权限回填，前端传入无效
 * 作者：Mamf
 * 日期：2026-11-27
 */
public class AjxxQueryDTO {

    /** 页码，从1开始 */
    private Integer pageNo;

    /** 每页条数 */
    private Integer pageSize;

    /** 权限税务机关代码前缀（服务端回填） */
    private String qxdm;

    /** 退税税务机关（前端下拉所选，在权限前缀内再收窄） */
    private String swjgdm;

    /** 出口企业名称，模糊匹配 */
    private String nsrmc;

    /** 出口企业税号/社会信用代码，模糊匹配 */
    private String shxydm;

    /** 出口企业类型：1免抵退/2免退税，空=全部 */
    private String ckhwtmsjsff;

    /** 商品代码（共享库，集合包含匹配） */
    private String spdm;

    /** 商品名称（共享库，集合包含匹配） */
    private String spmc;

    /** 骗税手法 code（共享库，集合包含匹配） */
    private String pssf;

    public Integer getPageNo() {
        return pageNo;
    }

    public void setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String getQxdm() {
        return qxdm;
    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getShxydm() {
        return shxydm;
    }

    public void setShxydm(String shxydm) {
        this.shxydm = shxydm;
    }

    public String getCkhwtmsjsff() {
        return ckhwtmsjsff;
    }

    public void setCkhwtmsjsff(String ckhwtmsjsff) {
        this.ckhwtmsjsff = ckhwtmsjsff;
    }

    public String getSpdm() {
        return spdm;
    }

    public void setSpdm(String spdm) {
        this.spdm = spdm;
    }

    public String getSpmc() {
        return spmc;
    }

    public void setSpmc(String spmc) {
        this.spmc = spmc;
    }

    public String getPssf() {
        return pssf;
    }

    public void setPssf(String pssf) {
        this.pssf = pssf;
    }
}
