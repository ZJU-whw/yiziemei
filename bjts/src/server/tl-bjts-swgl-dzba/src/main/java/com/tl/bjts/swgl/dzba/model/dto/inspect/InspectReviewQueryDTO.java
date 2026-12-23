package com.tl.bjts.swgl.dzba.model.dto.inspect;

import com.tl.bjts.swgl.dzba.model.dto.QueryBaseDTO;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 单证审核情况查询dto
 * @作者: likun
 * @时间: 2021/3/29 19:01
 */
public class InspectReviewQueryDTO extends QueryBaseDTO {
    private Date examineTimeStart;
    private Date examineTimeEnd;
    private String inspector;
    private String inspectResult;
    private String processType;
    private String bgdh;
    private BigDecimal tmseStart;
    private BigDecimal tmseEnd;
    private String status;
    // 局端tssh用户前缀
    private String dbUserTssh;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getExamineTimeStart() {
        return examineTimeStart;
    }

    public void setExamineTimeStart(Date examineTimeStart) {
        this.examineTimeStart = examineTimeStart;
    }

    public Date getExamineTimeEnd() {
        return examineTimeEnd;
    }

    public void setExamineTimeEnd(Date examineTimeEnd) {
        this.examineTimeEnd = examineTimeEnd;
    }

    public String getInspector() {
        return inspector;
    }

    public void setInspector(String inspector) {
        this.inspector = inspector;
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

    public String getBgdh() {
        return bgdh;
    }

    public void setBgdh(String bgdh) {
        this.bgdh = bgdh;
    }

    public BigDecimal getTmseStart() {
        return tmseStart;
    }

    public void setTmseStart(BigDecimal tmseStart) {
        this.tmseStart = tmseStart;
    }

    public BigDecimal getTmseEnd() {
        return tmseEnd;
    }

    public void setTmseEnd(BigDecimal tmseEnd) {
        this.tmseEnd = tmseEnd;
    }

    public String getDbUserTssh() {
        return dbUserTssh;
    }

    public void setDbUserTssh(String dbUserTssh) {
        this.dbUserTssh = dbUserTssh;
    }
}
