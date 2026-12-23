package com.tl.bjts.swgl.dzba.model.dto.inspect.year;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotNull;

import java.util.Date;

/**
 * @描述: 年度单证核查审核-单笔发放
 * @作者: likun
 * @时间: 2022/2/22 14:41
 */
public class ProjectIssueSingleDTO {
    @NotNull(msg="项目序号不能为空")
    private Long id; // 单证核查项目序号

    // 不在需要核查意见
    private String inspectNote; // 核查意见

    private String issuer; // 发放人
    private Date issueTime; // 发放时间
    private String nsrsbh; // 税号

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getInspectNote() {
        return inspectNote;
    }

    public void setInspectNote(String inspectNote) {
        this.inspectNote = inspectNote;
    }

    public String getIssuer() {
        return issuer;
    }

    public void setIssuer(String issuer) {
        this.issuer = issuer;
    }

    public Date getIssueTime() {
        return issueTime;
    }

    public void setIssueTime(Date issueTime) {
        this.issueTime = issueTime;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    @Override
    public String toString() {
        return "ProjectIssueSingleDTO{" +
                "id=" + id +
                ", inspectNote='" + inspectNote + '\'' +
                '}';
    }
}
