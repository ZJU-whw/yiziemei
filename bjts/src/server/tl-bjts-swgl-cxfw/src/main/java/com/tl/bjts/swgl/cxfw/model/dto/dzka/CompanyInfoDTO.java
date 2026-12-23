package com.tl.bjts.swgl.cxfw.model.dto.dzka;

import com.google.gson.annotations.JsonAdapter;
import com.tl.bjts.swgl.cxfw.biz.DateTypeAdapter;
import com.tl.bjts.swgl.cxfw.biz.DatetimeTypeAdapter;
import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @description 纳税人企业信息字段
 * @author: Mamf
 * @date: 2025/10/13 11:08
 */
public class CompanyInfoDTO {

    @NotEmpty(msg = "【name】为必填")
    @MaxLength(length =200,msg = "【name】字段最大长度为200")
    private String name;

    @NotEmpty(msg = "【scc】为必填")
    @MaxLength(length =18, msg = "【scc】字段最大长度为18")
    private String scc;

    @JsonAdapter(DateTypeAdapter.class)
    private Date  rgDate;

    @JsonAdapter(DatetimeTypeAdapter.class)
    private Date declareDate;

    private List<Map> goodInfoList;

    public List<Map> getGoodInfoList() {
        return this.goodInfoList;

    }

    public void setGoodInfoList(List<Map> goodInfoList) {
        this.goodInfoList = goodInfoList;
    }

    public String getName() {
        return this.name;

    }

    public void setName(String name) {
        this.name = name;
    }

    public String getScc() {
        return this.scc;

    }

    public void setScc(String scc) {
        this.scc = scc;
    }

    public Date getRgDate() {
        return this.rgDate;

    }

    public void setRgDate(Date rgDate) {
        this.rgDate = rgDate;
    }

    public Date getDeclareDate() {
        return this.declareDate;

    }

    public void setDeclareDate(Date declareDate) {
        this.declareDate = declareDate;
    }
}
