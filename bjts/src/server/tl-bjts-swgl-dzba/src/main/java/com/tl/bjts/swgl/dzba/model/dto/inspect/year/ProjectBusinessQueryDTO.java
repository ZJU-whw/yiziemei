package com.tl.bjts.swgl.dzba.model.dto.inspect.year;

import com.tl.common.ext.annotation.NotNull;
import com.tl.common.ext.model.BaseListDTO;

import java.util.Date;

/**
 * @描述: 年度单证核查-业务查询dto
 * @作者: likun
 * @时间: 2022/2/17 14:21
 */
public class ProjectBusinessQueryDTO extends BaseListDTO {
    @NotNull(msg="项目序号不能为空")
    private Long id; //单证核查项目序号
    private String sssq; //申报年月，参考单证核查管理
    private String sbpc; //申报批次，参考单证核查管理
    private String sbnypc; //退税申报批次,格式为（202104-001）前端隐藏，参考单证核查管理
    private String entryId; //报关单号
    private Date ckrqq; //出口日期起
    private Date ckrqz; //出口日期止
    /**
     * 单证核查立项模块，传值lx; 单证核查审核模块，传值sh;单证核查复核模块，传值fh|
     */
    private String queryType;
    /**
     *  单证齐全标志 0-未齐全  1-已齐全
     */
    private String dzqqbz;

    /**
     *  电子税务局特色应用标志  Y-是  其他不是
     *  主要用于查询排除状态为未下达的任务
     */
    private String dzswjTsglFlag;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSssq() {
        return sssq;
    }

    public void setSssq(String sssq) {
        this.sssq = sssq;
    }

    public String getSbpc() {
        return sbpc;
    }

    public void setSbpc(String sbpc) {
        this.sbpc = sbpc;
    }

    public String getSbnypc() {
        return sbnypc;
    }

    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public Date getCkrqq() {
        return ckrqq;
    }

    public void setCkrqq(Date ckrqq) {
        this.ckrqq = ckrqq;
    }

    public Date getCkrqz() {
        return ckrqz;
    }

    public void setCkrqz(Date ckrqz) {
        this.ckrqz = ckrqz;
    }

    public String getQueryType() {
        return queryType;
    }

    public void setQueryType(String queryType) {
        this.queryType = queryType;
    }

    public String getDzqqbz() {
        return dzqqbz;
    }

    public void setDzqqbz(String dzqqbz) {
        this.dzqqbz = dzqqbz;
    }

    public String getDzswjTsglFlag() {
        return dzswjTsglFlag;
    }

    public void setDzswjTsglFlag(String dzswjTsglFlag) {
        this.dzswjTsglFlag = dzswjTsglFlag;
    }

    @Override
    public String toString() {
        return "ProjectBusinessQueryDTO{" +
                "id=" + id +
                ", sssq='" + sssq + '\'' +
                ", sbpc='" + sbpc + '\'' +
                ", sbnypc='" + sbnypc + '\'' +
                ", entryId='" + entryId + '\'' +
                ", ckrqq=" + ckrqq +
                ", ckrqz=" + ckrqz +
                ", queryType='" + queryType + '\'' +
                ", dzqqbz='" + dzqqbz + '\'' +
                ", dzswjTsglFlag='" + dzswjTsglFlag + '\'' +
                '}';
    }
}
