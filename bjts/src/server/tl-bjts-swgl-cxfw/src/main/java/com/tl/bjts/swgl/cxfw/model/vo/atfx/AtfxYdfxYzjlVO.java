package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.util.Date;

/**
 * @description 疑点分析-指标阈值记录返回VO（供前端回填参数 + 菜单计数）
 * @author: mamf
 * @date: 2026/10/19
 */
public class AtfxYdfxYzjlVO {

    /** 疑点指标代码 BusinessTypeEnum.type */
    private String businessType;
    /** 最近一次查询分析期起 */
    private Date dateStart;
    /** 最近一次查询分析期止 */
    private Date dateEnd;
    /** 最近一次查询参数JSON */
    private String paramJson;
    /** 最近一次查询返回记录数 */
    private Long lastCount;

    public String getBusinessType() {
        return businessType;
    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType;
    }

    public Date getDateStart() {
        return dateStart;
    }

    public void setDateStart(Date dateStart) {
        this.dateStart = dateStart;
    }

    public Date getDateEnd() {
        return dateEnd;
    }

    public void setDateEnd(Date dateEnd) {
        this.dateEnd = dateEnd;
    }

    public String getParamJson() {
        return paramJson;
    }

    public void setParamJson(String paramJson) {
        this.paramJson = paramJson;
    }

    public Long getLastCount() {
        return lastCount;
    }

    public void setLastCount(Long lastCount) {
        this.lastCount = lastCount;
    }
}
