package com.tl.bjts.swgl.cxfw.model.dto.common;

import java.util.Date;

/**
 * 说明：操作留痕记录入参
 * 说明：写入 TL_ADMIN.SYS_OP_LOG，记录查询与导出操作的操作人、条件、条数与导出列
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class OpLogDTO {

    /**
     * 业务模块标识
     */
    private String module;

    /**
     * 操作类型：1 查询 / 2 导出
     */
    private String optype;

    /**
     * 操作描述
     */
    private String opDesc;

    /**
     * 请求地址
     */
    private String opUri;

    /**
     * 查询条件 JSON
     */
    private String conditionJson;

    /**
     * 导出列（逗号分隔）
     */
    private String exportCols;

    /**
     * 数据条数
     */
    private Integer dataCount;

    /**
     * 开始时间
     */
    private Date startTime;

    /**
     * 结束时间
     */
    private Date endTime;

    /**
     * 耗时（毫秒）
     */
    private Long costMs;

    /**
     * 请求 IP
     */
    private String ipAddr;

    /**
     * 结果标志：1 成功 / 0 失败
     */
    private String resultFlag;

    /**
     * 错误信息
     */
    private String errMsg;

    /**
     * 操作人代码
     */
    private String czryDm;

    /**
     * 操作人名称
     */
    private String czryMc;

    /**
     * 操作人所属主管退税机关
     */
    private String swjgDm;

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public String getOptype() {
        return optype;
    }

    public void setOptype(String optype) {
        this.optype = optype;
    }

    public String getOpDesc() {
        return opDesc;
    }

    public void setOpDesc(String opDesc) {
        this.opDesc = opDesc;
    }

    public String getOpUri() {
        return opUri;
    }

    public void setOpUri(String opUri) {
        this.opUri = opUri;
    }

    public String getConditionJson() {
        return conditionJson;
    }

    public void setConditionJson(String conditionJson) {
        this.conditionJson = conditionJson;
    }

    public String getExportCols() {
        return exportCols;
    }

    public void setExportCols(String exportCols) {
        this.exportCols = exportCols;
    }

    public Integer getDataCount() {
        return dataCount;
    }

    public void setDataCount(Integer dataCount) {
        this.dataCount = dataCount;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public Long getCostMs() {
        return costMs;
    }

    public void setCostMs(Long costMs) {
        this.costMs = costMs;
    }

    public String getIpAddr() {
        return ipAddr;
    }

    public void setIpAddr(String ipAddr) {
        this.ipAddr = ipAddr;
    }

    public String getResultFlag() {
        return resultFlag;
    }

    public void setResultFlag(String resultFlag) {
        this.resultFlag = resultFlag;
    }

    public String getErrMsg() {
        return errMsg;
    }

    public void setErrMsg(String errMsg) {
        this.errMsg = errMsg;
    }

    public String getCzryDm() {
        return czryDm;
    }

    public void setCzryDm(String czryDm) {
        this.czryDm = czryDm;
    }

    public String getCzryMc() {
        return czryMc;
    }

    public void setCzryMc(String czryMc) {
        this.czryMc = czryMc;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }
}
