package com.tl.bjts.swgl.cxfw.model.domain;

import java.util.Date;

/**
 * @description 企业疑点分析指标对应阈值记录表 ATFX_YDFX_YZJL
 * 一条台账(UUID) + 一个指标(BUSINESS_TYPE) 一条记录，原地更新
 * @author: mamf
 * @date: 2026/10/19
 */
public class AtfxYdfxYzjl {

    /** 主键UUID */
    private String id;
    /** 关联台账 ATFX_GLSJ_DATA_TZ.UUID */
    private String uuid;
    /** 疑点指标代码 BusinessTypeEnum.type */
    private String businessType;
    /** 最近一次查询分析期起 */
    private Date dateStart;
    /** 最近一次查询分析期止 */
    private Date dateEnd;
    /** 最近一次查询参数JSON */
    private String paramJson;
    /** 参数摘要(变化才更新) */
    private String paramHash;
    /** 最近一次查询返回记录数 */
    private Long lastCount;
    /** 最后操作人代码 */
    private String czryDm;
    /** 创建时间 */
    private Date createTime;
    /** 更新时间 */
    private Date updateTime;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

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

    public String getParamHash() {
        return paramHash;
    }

    public void setParamHash(String paramHash) {
        this.paramHash = paramHash;
    }

    public Long getLastCount() {
        return lastCount;
    }

    public void setLastCount(Long lastCount) {
        this.lastCount = lastCount;
    }

    public String getCzryDm() {
        return czryDm;
    }

    public void setCzryDm(String czryDm) {
        this.czryDm = czryDm;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
}
