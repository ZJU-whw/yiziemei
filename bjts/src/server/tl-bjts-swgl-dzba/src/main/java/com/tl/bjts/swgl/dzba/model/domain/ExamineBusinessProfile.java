package com.tl.bjts.swgl.dzba.model.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "EDOC_EXAMINE_BUSINESS")
public class ExamineBusinessProfile implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @ExcelSetting(colTitleName = "税务机关")
    @Column(name = "SWJGDM")
    private String swjgdm;

    @ExcelSetting(colTitleName = "税号")
    @Column(name = "NSRSBH")
    private String nsrsbh;

    @ExcelSetting(colTitleName = "企业名称")
    @Column(name = "NSRMC")
    private String nsrmc;

    @ExcelSetting(colTitleName = "企业海关代码")
    @Column(name = "QYHGDM")
    private String qyhgdm;

    @Dict("qylx_dm")
    @Column(name = "QYLX")
    private String qylx;

    @ExcelSetting(colTitleName = "业务类型")
    @Column(name = "SBYWZL")
    @Dict("dzlx")
    private String sbywzl;

    @ExcelSetting(colTitleName = "申报年月批次")
    @Column(name = "SBNYPC")
    private String sbnypc;

    @ExcelSetting(colTitleName = "分类管理等级")
    @Column(name = "FLGLCD")
    private String flglcd;

    @ExcelSetting(colTitleName = "报关单号")
    @Column(name = "ENTRY_ID")
    private String entryId;

    @ExcelSetting(colTitleName = "金额")
    @Column(name = "JE")
    private BigDecimal je;

    @ExcelSetting(colTitleName = "税额")
    @Column(name = "SE")
    private BigDecimal se;

    @ExcelSetting(colTitleName = "备案类型")
    @Column(name = "BALX")
    @Dict("inspect_balx")
    private String balx;

    @ExcelSetting(colTitleName = "核查状态")
    @Dict("inspect_status")
    @Column(name = "STATUS")
    private String status;

    @ExcelSetting(colTitleName = "下达人",width = 12)
    @Column(name = "RELEASER")
    private String releaser;

    @ExcelSetting(colTitleName = "下达日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Column(name = "RELEASE_TIME")
    private Date releaseTime;

    @ExcelSetting(colTitleName = "上报日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Column(name = "REPORT_TIME")
    private Date reportTime;

    @ExcelSetting(colTitleName = "逾期日期",width = 15)
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Column(name = "OVERDULE")
    private Date overdule;

    @ExcelSetting(colTitleName = "核查人",width = 12)
    @Column(name = "EXAMINER")
    private String examiner;

    @ExcelSetting(colTitleName = "核查日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Column(name = "EXAMINE_TIME")
    private Date examineTime;

    @ExcelSetting(colTitleName = "核查结论",width = 15)
    @Dict("examine_result")
    @Column(name = "EXAMINE_RESULT")
    private String examineResult;

    @ExcelSetting(colTitleName = "核查意见",width = 25)
    @Column(name = "EXAMINE_NOTE")
    private String examineNote;

    @Column(name = "BACK_COUNT")
    private Integer backCount;

    @Column(name = "BACK_REASON")
    private String backReason;

    @Column(name = "SBRQ")
    private Date sbrq;

    @Column(name = "YWLX_CODE")
    private String ywlxCode;

    @Column(name = "CKFP_NO")
    private String ckfpNo;

    @Column(name = "JHFP_NO")
    private String jhfpNo;

    @Column(name = "YJSL")
    private Integer yjsl;

    @Column(name = "SKCLBZ")
    private String skclbz;

    @Column(name = "SKCLJE")
    private BigDecimal skclje;

    @Column(name = "LXR")
    private String lxr;

    @Column(name = "LXDH")
    private String lxdh;

    @ExcelSetting(colTitleName = "核查范围")
    @Column(name = "RANGE")
    private String range;

    @ExcelSetting(colTitleName = "是否作废")
    @Column(name = "VOID_FLAG")
    @Dict("sf_num")
    private String voidFlag;

    @ExcelSetting(colTitleName = "作废人")
    @Column(name = "VOIDER")
    private String voider;

    @Column(name = "VOID_TIME")
    private Date voidTime;

    @Column(name = "CJSJ")
    private Date cjsj;

    @Column(name = "XGSJ")
    private Date xgsj;

    @ExcelSetting(colTitleName = "备注")
    @Column(name = "NOTE")
    private String note;

    @Column(name = "TSJSFS_CHG")
    private String tsjsfsChg;

    @ExcelSetting(colTitleName = "其他相关材料说明")
    @Column(name = "QTXGZL_MSG")
    private String qtxgzlMsg;

    /** 货物运输代理资料说明（0310），独立列不复用 qtxgzlMsg；不加 @ExcelSetting，导出模板保持不变 */
    @Column(name = "HWYSDLCL_MSG")
    private String hwysdlclMsg;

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
     * @return NSRSBH
     */
    public String getNsrsbh() {
        return nsrsbh;
    }

    /**
     * @param nsrsbh
     */
    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh == null ? null : nsrsbh.trim();
    }

    /**
     * @return NSRMC
     */
    public String getNsrmc() {
        return nsrmc;
    }

    /**
     * @param nsrmc
     */
    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc == null ? null : nsrmc.trim();
    }

    /**
     * @return QYHGDM
     */
    public String getQyhgdm() {
        return qyhgdm;
    }

    /**
     * @param qyhgdm
     */
    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm == null ? null : qyhgdm.trim();
    }

    /**
     * @return SWJGDM
     */
    public String getSwjgdm() {
        return swjgdm;
    }

    /**
     * @param swjgdm
     */
    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm == null ? null : swjgdm.trim();
    }

    /**
     * @return QYLX
     */
    public String getQylx() {
        return qylx;
    }

    /**
     * @param qylx
     */
    public void setQylx(String qylx) {
        this.qylx = qylx == null ? null : qylx.trim();
    }

    /**
     * @return FLGLCD
     */
    public String getFlglcd() {
        return flglcd;
    }

    /**
     * @param flglcd
     */
    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd == null ? null : flglcd.trim();
    }

    /**
     * @return BALX
     */
    public String getBalx() {
        return balx;
    }

    /**
     * @param balx
     */
    public void setBalx(String balx) {
        this.balx = balx == null ? null : balx.trim();
    }

    /**
     * @return STATUS
     */
    public String getStatus() {
        return status;
    }

    /**
     * @param status
     */
    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
    }

    /**
     * @return RELEASER
     */
    public String getReleaser() {
        return releaser;
    }

    /**
     * @param releaser
     */
    public void setReleaser(String releaser) {
        this.releaser = releaser == null ? null : releaser.trim();
    }

    /**
     * @return RELEASE_TIME
     */
    public Date getReleaseTime() {
        return releaseTime;
    }

    /**
     * @param releaseTime
     */
    public void setReleaseTime(Date releaseTime) {
        this.releaseTime = releaseTime;
    }

    /**
     * @return REPORT_TIME
     */
    public Date getReportTime() {
        return reportTime;
    }

    /**
     * @param reportTime
     */
    public void setReportTime(Date reportTime) {
        this.reportTime = reportTime;
    }

    /**
     * @return OVERDULE
     */
    public Date getOverdule() {
        return overdule;
    }

    /**
     * @param overdule
     */
    public void setOverdule(Date overdule) {
        this.overdule = overdule;
    }

    /**
     * @return EXAMINER
     */
    public String getExaminer() {
        return examiner;
    }

    /**
     * @param examiner
     */
    public void setExaminer(String examiner) {
        this.examiner = examiner == null ? null : examiner.trim();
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
     * @return EXAMINE_RESULT
     */
    public String getExamineResult() {
        return examineResult;
    }

    /**
     * @param examineResult
     */
    public void setExamineResult(String examineResult) {
        this.examineResult = examineResult == null ? null : examineResult.trim();
    }

    /**
     * @return EXAMINE_NOTE
     */
    public String getExamineNote() {
        return examineNote;
    }

    /**
     * @param examineNote
     */
    public void setExamineNote(String examineNote) {
        this.examineNote = examineNote == null ? null : examineNote.trim();
    }

    /**
     * @return BACK_COUNT
     */
    public Integer getBackCount() {
        return backCount;
    }

    /**
     * @param backCount
     */
    public void setBackCount(Integer backCount) {
        this.backCount = backCount;
    }

    /**
     * @return BACK_REASON
     */
    public String getBackReason() {
        return backReason;
    }

    /**
     * @param backReason
     */
    public void setBackReason(String backReason) {
        this.backReason = backReason == null ? null : backReason.trim();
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
     * @return YWLX_CODE
     */
    public String getYwlxCode() {
        return ywlxCode;
    }

    /**
     * @param ywlxCode
     */
    public void setYwlxCode(String ywlxCode) {
        this.ywlxCode = ywlxCode == null ? null : ywlxCode.trim();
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
     * @return YJSL
     */
    public Integer getYjsl() {
        return yjsl;
    }

    /**
     * @param yjsl
     */
    public void setYjsl(Integer yjsl) {
        this.yjsl = yjsl;
    }

    /**
     * @return SKCLBZ
     */
    public String getSkclbz() {
        return skclbz;
    }

    /**
     * @param skclbz
     */
    public void setSkclbz(String skclbz) {
        this.skclbz = skclbz == null ? null : skclbz.trim();
    }

    /**
     * @return SKCLJE
     */
    public BigDecimal getSkclje() {
        return skclje;
    }

    /**
     * @param skclje
     */
    public void setSkclje(BigDecimal skclje) {
        this.skclje = skclje;
    }

    /**
     * @return LXR
     */
    public String getLxr() {
        return lxr;
    }

    /**
     * @param lxr
     */
    public void setLxr(String lxr) {
        this.lxr = lxr == null ? null : lxr.trim();
    }

    /**
     * @return LXDH
     */
    public String getLxdh() {
        return lxdh;
    }

    /**
     * @param lxdh
     */
    public void setLxdh(String lxdh) {
        this.lxdh = lxdh == null ? null : lxdh.trim();
    }

    /**
     * @return RANGE
     */
    public String getRange() {
        return range;
    }

    /**
     * @param range
     */
    public void setRange(String range) {
        this.range = range == null ? null : range.trim();
    }

    /**
     * @return VOID_FLAG
     */
    public String getVoidFlag() {
        return voidFlag;
    }

    /**
     * @param voidFlag
     */
    public void setVoidFlag(String voidFlag) {
        this.voidFlag = voidFlag == null ? null : voidFlag.trim();
    }

    /**
     * @return VOIDER
     */
    public String getVoider() {
        return voider;
    }

    /**
     * @param voider
     */
    public void setVoider(String voider) {
        this.voider = voider == null ? null : voider.trim();
    }

    /**
     * @return VOID_TIME
     */
    public Date getVoidTime() {
        return voidTime;
    }

    /**
     * @param voidTime
     */
    public void setVoidTime(Date voidTime) {
        this.voidTime = voidTime;
    }

    /**
     * @return CJSJ
     */
    public Date getCjsj() {
        return cjsj;
    }

    /**
     * @param cjsj
     */
    public void setCjsj(Date cjsj) {
        this.cjsj = cjsj;
    }

    /**
     * @return XGSJ
     */
    public Date getXgsj() {
        return xgsj;
    }

    /**
     * @param xgsj
     */
    public void setXgsj(Date xgsj) {
        this.xgsj = xgsj;
    }

    /**
     * @return NOTE
     */
    public String getNote() {
        return note;
    }

    /**
     * @param note
     */
    public void setNote(String note) {
        this.note = note == null ? null : note.trim();
    }

    /**
     * @return TSJSFS_CHG
     */
    public String getTsjsfsChg() {
        return tsjsfsChg;
    }

    /**
     * @param tsjsfsChg
     */
    public void setTsjsfsChg(String tsjsfsChg) {
        this.tsjsfsChg = tsjsfsChg == null ? null : tsjsfsChg.trim();
    }

    public String getQtxgzlMsg() {
        return qtxgzlMsg;
    }

    public void setQtxgzlMsg(String qtxgzlMsg) {
        this.qtxgzlMsg = qtxgzlMsg == null ? null : qtxgzlMsg.trim();
    }

    public String getHwysdlclMsg() {
        return hwysdlclMsg;
    }

    public void setHwysdlclMsg(String hwysdlclMsg) {
        this.hwysdlclMsg = hwysdlclMsg == null ? null : hwysdlclMsg.trim();
    }

    @Override
    public String toString() {
        String sb = getClass().getSimpleName() +
                " [" +
                "Hash = " + hashCode() +
                ", id=" + id +
                ", nsrsbh=" + nsrsbh +
                ", nsrmc=" + nsrmc +
                ", qyhgdm=" + qyhgdm +
                ", swjgdm=" + swjgdm +
                ", qylx=" + qylx +
                ", flglcd=" + flglcd +
                ", balx=" + balx +
                ", status=" + status +
                ", releaser=" + releaser +
                ", releaseTime=" + releaseTime +
                ", reportTime=" + reportTime +
                ", overdule=" + overdule +
                ", examiner=" + examiner +
                ", examineTime=" + examineTime +
                ", examineResult=" + examineResult +
                ", examineNote=" + examineNote +
                ", backCount=" + backCount +
                ", backReason=" + backReason +
                ", sbywzl=" + sbywzl +
                ", sbnypc=" + sbnypc +
                ", sbrq=" + sbrq +
                ", entryId=" + entryId +
                ", ywlxCode=" + ywlxCode +
                ", ckfpNo=" + ckfpNo +
                ", jhfpNo=" + jhfpNo +
                ", je=" + je +
                ", se=" + se +
                ", yjsl=" + yjsl +
                ", skclbz=" + skclbz +
                ", skclje=" + skclje +
                ", lxr=" + lxr +
                ", lxdh=" + lxdh +
                ", range=" + range +
                ", voidFlag=" + voidFlag +
                ", voider=" + voider +
                ", voidTime=" + voidTime +
                ", cjsj=" + cjsj +
                ", xgsj=" + xgsj +
                ", note=" + note +
                ", tsjsfsChg=" + tsjsfsChg +
                ", serialVersionUID=" + serialVersionUID +
                "]";
        return sb;
    }
}