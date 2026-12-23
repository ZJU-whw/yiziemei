package com.tl.bjts.swgl.dzba.model.vo.inspect;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.BigDecimalFormat;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 单证审核情况查询返回对象
 * @作者: likun
 * @时间: 2021/3/29 19:04
 */
public class InspectReviewQueryVO {
    private Long inspectNo;
    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh;
    @ExcelSetting(colTitleName = "企业名称")
    private String nsrmc;
    @ExcelSetting(colTitleName = "企业海关代码")
    private String qyhgdm;
    @Dict("dzlx")
    @ExcelSetting(colTitleName = "申报业务种类")
    private String sbywzl;
    @ExcelSetting(colTitleName = "申报年月批次")
    private String sbnypc;
    @ExcelSetting(colTitleName = "报关单号")
    private String bgdh;

    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    @ExcelSetting(colTitleName = "退免税额")
    private BigDecimal tmse;
    @Dict("inspectmx_result")
    @ExcelSetting(colTitleName = "审核状态")
    private String inspectResult;
    @Dict("inspectmx_process_type")
    @ExcelSetting(colTitleName = "处理类型")
    private String processType;
    @ExcelSetting(colTitleName = "审核人")
    private String inspector;
    @ExcelSetting(colTitleName = "审核时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date examineTime;
    @ExcelSetting(colTitleName = "税务机关")
    private String swjgmc;

    public Long getInspectNo() {
        return inspectNo;
    }

    public void setInspectNo(Long inspectNo) {
        this.inspectNo = inspectNo;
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

    public String getSbywzl() {
        return sbywzl;
    }

    public void setSbywzl(String sbywzl) {
        this.sbywzl = sbywzl;
    }

    public String getSbnypc() {
        return sbnypc;
    }

    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc;
    }

    public String getBgdh() {
        return bgdh;
    }

    public void setBgdh(String bgdh) {
        this.bgdh = bgdh;
    }

    public BigDecimal getTmse() {
        return tmse;
    }

    public void setTmse(BigDecimal tmse) {
        this.tmse = tmse;
    }

    public String getInspectResult() {
        return inspectResult;
    }

    public void setInspectResult(String inspectResult) {
        this.inspectResult = inspectResult;
    }

    public String getProcessType() {
        return processType;
    }

    public void setProcessType(String processType) {
        this.processType = processType;
    }

    public String getInspector() {
        return inspector;
    }

    public void setInspector(String inspector) {
        this.inspector = inspector;
    }

    public Date getExamineTime() {
        return examineTime;
    }

    public void setExamineTime(Date examineTime) {
        this.examineTime = examineTime;
    }

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }
}
