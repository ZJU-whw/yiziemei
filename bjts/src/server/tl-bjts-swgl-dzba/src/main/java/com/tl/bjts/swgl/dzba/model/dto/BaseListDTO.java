package com.tl.bjts.swgl.dzba.model.dto;

import com.tl.bjts.swgl.dzba.model.bo.SelParamInfo;
import com.tl.bjts.swgl.dzba.model.bo.SqlParam;
import com.tl.common.ext.annotation.AntiSqlInjection;
import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotNull;

import java.util.List;

/**
 * @author : likun
 * @description : 拷贝自tl-common-ext（2.2.0-SANPSHOT）中的BaseListDTO
 * @date : 2026/5/7 17:08
 */
public class BaseListDTO {

    @NotNull(
            msg = "每页数量不能为空"
    )
    protected Integer pageSize;
    @NotNull(
            msg = "页号不能为空"
    )
    protected Integer pageNo;
    @AntiSqlInjection(
            msg = "输入异常"
    )
    @MaxLength(
            msg = "排序规则长度不能超过40位字符",
            length = 40
    )
    protected String orderSql;
    @AntiSqlInjection(
            msg = "输入异常"
    )
    @MaxLength(
            msg = "数查询键长度不能超过40位字符",
            length = 40
    )
    protected String searchKey;
    protected String searchValue;
    protected String selParam;
    private List<SqlParam> sqlParamList;
    private List<SelParamInfo> selParamList;

    public BaseListDTO() {
    }

    public String getSearchKey() {
        return this.searchKey;
    }

    public void setSearchKey(String searchKey) {
        this.searchKey = searchKey;
    }

    public String getSearchValue() {
        return this.searchValue;
    }

    public void setSearchValue(String searchValue) {
        this.searchValue = searchValue;
    }

    public Integer getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getPageNo() {
        return this.pageNo;
    }

    public void setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
    }

    public String getOrderSql() {
        return this.orderSql;
    }

    public void setOrderSql(String orderSql) {
        this.orderSql = orderSql;
    }

    public String getSelParam() {
        return this.selParam;
    }

    public void setSelParam(String selParam) {
        this.selParam = selParam;
    }

    public List<SqlParam> getSqlParamList() {
        return this.sqlParamList;
    }

    public void setSqlParamList(List<SqlParam> sqlParamList) {
        this.sqlParamList = sqlParamList;
    }

    public List<SelParamInfo> getSelParamList() {
        return this.selParamList;
    }

    public void setSelParamList(List<SelParamInfo> selParamList) {
        this.selParamList = selParamList;
    }

    public String toString() {
        return "BaseListDTO{pageSize=" + this.pageSize + ", pageNo=" + this.pageNo + ", orderSql='" + this.orderSql + '\'' + ", searchKey='" + this.searchKey + '\'' + ", searchValue='" + this.searchValue + '\'' + ", selParam='" + this.selParam + '\'' + ", sqlParamList=" + this.sqlParamList + ", selParamList=" + this.selParamList + '}';
    }
}
