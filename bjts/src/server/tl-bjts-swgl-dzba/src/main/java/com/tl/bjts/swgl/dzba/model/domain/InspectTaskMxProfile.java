package com.tl.bjts.swgl.dzba.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "EDOC_INSPECT_TASK_MX")
public class InspectTaskMxProfile implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "INSPECT_NO")
    private BigDecimal inspectNo;

    @Column(name = "SBNYPC")
    private String sbnypc;

    @Column(name = "SBRQ")
    private Date sbrq;

    @Column(name = "ENTRY_ID")
    private String entryId;

    @Column(name = "INSPECT_RESULT")
    private String inspectResult;

    @Column(name = "RESULT_STATE")
    private String resultState;

    @Column(name = "INSPECTOR")
    private String inspector;

    @Column(name = "EXAMINE_TIME")
    private Date examineTime;

    @Column(name = "PROCESS_TYPE")
    private String processType;

    @Column(name = "SBYWZL")
    private String sbywzl;

    @Column(name = "CKFP_NO")
    private String ckfpNo;

    @Column(name = "JHFP_NO")
    private String jhfpNo;

    @Column(name = "JE")
    private BigDecimal je;

    @Column(name = "SE")
    private BigDecimal se;

    @Column(name = "CHOICE_FLAG")
    private String choiceFlag;

    @Column(name = "SLRQ")
    private Date slrq;

    private static final long serialVersionUID = 1L;

    /**
     * @return ID
     */
    public BigDecimal getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(BigDecimal id) {
        this.id = id;
    }

    /**
     * @return INSPECT_NO
     */
    public BigDecimal getInspectNo() {
        return inspectNo;
    }

    /**
     * @param inspectNo
     */
    public void setInspectNo(BigDecimal inspectNo) {
        this.inspectNo = inspectNo;
    }

    /**
     * @return SBNYPC
     */
    public String getSbnypc() {
        return sbnypc;
    }

    /**
     * @param sbnypc
     */
    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc == null ? null : sbnypc.trim();
    }

    /**
     * @return SBRQ
     */
    public Date getSbrq() {
        return sbrq;
    }

    /**
     * @param sbrq
     */
    public void setSbrq(Date sbrq) {
        this.sbrq = sbrq;
    }

    /**
     * @return ENTRY_ID
     */
    public String getEntryId() {
        return entryId;
    }

    /**
     * @param entryId
     */
    public void setEntryId(String entryId) {
        this.entryId = entryId == null ? null : entryId.trim();
    }

    /**
     * @return INSPECT_RESULT
     */
    public String getInspectResult() {
        return inspectResult;
    }

    /**
     * @param inspectResult
     */
    public void setInspectResult(String inspectResult) {
        this.inspectResult = inspectResult == null ? null : inspectResult.trim();
    }

    /**
     * @return RESULT_STATE
     */
    public String getResultState() {
        return resultState;
    }

    /**
     * @param resultState
     */
    public void setResultState(String resultState) {
        this.resultState = resultState == null ? null : resultState.trim();
    }

    /**
     * @return INSPECTOR
     */
    public String getInspector() {
        return inspector;
    }

    /**
     * @param inspector
     */
    public void setInspector(String inspector) {
        this.inspector = inspector == null ? null : inspector.trim();
    }

    /**
     * @return EXAMINE_TIME
     */
    public Date getExamineTime() {
        return examineTime;
    }

    /**
     * @param examineTime
     */
    public void setExamineTime(Date examineTime) {
        this.examineTime = examineTime;
    }

    /**
     * @return PROCESS_TYPE
     */
    public String getProcessType() {
        return processType;
    }

    /**
     * @param processType
     */
    public void setProcessType(String processType) {
        this.processType = processType == null ? null : processType.trim();
    }

    /**
     * @return SBYWZL
     */
    public String getSbywzl() {
        return sbywzl;
    }

    /**
     * @param sbywzl
     */
    public void setSbywzl(String sbywzl) {
        this.sbywzl = sbywzl == null ? null : sbywzl.trim();
    }

    /**
     * @return CKFP_NO
     */
    public String getCkfpNo() {
        return ckfpNo;
    }

    /**
     * @param ckfpNo
     */
    public void setCkfpNo(String ckfpNo) {
        this.ckfpNo = ckfpNo == null ? null : ckfpNo.trim();
    }

    /**
     * @return JHFP_NO
     */
    public String getJhfpNo() {
        return jhfpNo;
    }

    /**
     * @param jhfpNo
     */
    public void setJhfpNo(String jhfpNo) {
        this.jhfpNo = jhfpNo == null ? null : jhfpNo.trim();
    }

    /**
     * @return JE
     */
    public BigDecimal getJe() {
        return je;
    }

    /**
     * @param je
     */
    public void setJe(BigDecimal je) {
        this.je = je;
    }

    /**
     * @return SE
     */
    public BigDecimal getSe() {
        return se;
    }

    /**
     * @param se
     */
    public void setSe(BigDecimal se) {
        this.se = se;
    }

    /**
     * @return CHOICE_FLAG
     */
    public String getChoiceFlag() {
        return choiceFlag;
    }

    /**
     * @param choiceFlag
     */
    public void setChoiceFlag(String choiceFlag) {
        this.choiceFlag = choiceFlag == null ? null : choiceFlag.trim();
    }

    /**
     * @return SLRQ
     */
    public Date getSlrq() {
        return slrq;
    }

    /**
     * @param slrq
     */
    public void setSlrq(Date slrq) {
        this.slrq = slrq;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", inspectNo=").append(inspectNo);
        sb.append(", sbnypc=").append(sbnypc);
        sb.append(", sbrq=").append(sbrq);
        sb.append(", entryId=").append(entryId);
        sb.append(", inspectResult=").append(inspectResult);
        sb.append(", resultState=").append(resultState);
        sb.append(", inspector=").append(inspector);
        sb.append(", examineTime=").append(examineTime);
        sb.append(", processType=").append(processType);
        sb.append(", sbywzl=").append(sbywzl);
        sb.append(", ckfpNo=").append(ckfpNo);
        sb.append(", jhfpNo=").append(jhfpNo);
        sb.append(", je=").append(je);
        sb.append(", se=").append(se);
        sb.append(", choiceFlag=").append(choiceFlag);
        sb.append(", slrq=").append(slrq);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}