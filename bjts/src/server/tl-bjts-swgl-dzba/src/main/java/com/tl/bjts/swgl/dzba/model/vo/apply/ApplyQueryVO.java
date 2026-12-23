package com.tl.bjts.swgl.dzba.model.vo.apply;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.util.Date;

/**
 * @描述: 资格申请显示对象
 * @作者: likun
 * @时间: 2021/3/12 10:36
 */
public class ApplyQueryVO {
    private Long id;
    @ExcelSetting(colTitleName = "税务机关",isFirst = true)
    private String swjgmc;
    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh;
    @ExcelSetting(colTitleName = "企业名称")
    private String nsrmc;
    @ExcelSetting(colTitleName = "企业海关代码")
    private String qyhgdm;
    @ExcelSetting(colTitleName = "无纸化申报")
    @Dict("sf_num")
    private String wzhqy;
    @ExcelSetting(colTitleName = "管理类别")
    @Dict("flglcd")
    private String gllb;
    // 管理类别（中文）
    @Dict("gllb")
    private String gllbName;
    @ExcelSetting(colTitleName = "退税计算方式")
    @Dict("js_mode")
    private String tsjsfs;
    private String result;
    @ExcelSetting(colTitleName = "登记状态")
    @Dict("apply_result")
    private String resultName;
    @ExcelSetting(colTitleName = "登记时间")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date applyTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date auditTime;
    @ExcelSetting(colTitleName = "联系人")
    private String concacts;// 联系人
    @ExcelSetting(colTitleName = "联系电话",isLast = true)
    private String tel; // 联系电话
    @ExcelSetting(colTitleName = "备注",isLast = true)
    private String remark;
    // 联系电话
    private String address;
    // 税务机关名称（全称）
    private String swjgmcFull;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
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

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getWzhqy() {
        return wzhqy;
    }

    public void setWzhqy(String wzhqy) {
        this.wzhqy = wzhqy;
    }

    public String getGllb() {
        return gllb;
    }

    public void setGllb(String gllb) {
        this.gllb = gllb;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getResultName() {
        return resultName;
    }

    public void setResultName(String resultName) {
        this.resultName = resultName;
    }


    public Date getAuditTime() {
        return auditTime;
    }

    public void setAuditTime(Date auditTime) {
        this.auditTime = auditTime;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }


    public String getTsjsfs() {
        return tsjsfs;
    }

    public void setTsjsfs(String tsjsfs) {
        this.tsjsfs = tsjsfs;
    }

    public String getConcacts() {
        return concacts;
    }

    public void setConcacts(String concacts) {
        this.concacts = concacts;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public Date getApplyTime() {
        return applyTime;
    }

    public void setApplyTime(Date applyTime) {
        this.applyTime = applyTime;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getSwjgmcFull() {
        return swjgmcFull;
    }

    public void setSwjgmcFull(String swjgmcFull) {
        this.swjgmcFull = swjgmcFull;
    }

    public String getGllbName() {
        return gllbName;
    }

    public void setGllbName(String gllbName) {
        this.gllbName = gllbName;
    }
}
