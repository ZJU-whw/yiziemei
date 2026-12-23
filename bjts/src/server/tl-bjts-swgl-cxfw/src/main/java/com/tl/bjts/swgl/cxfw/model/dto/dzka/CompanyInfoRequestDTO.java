package com.tl.bjts.swgl.cxfw.model.dto.dzka;

import com.google.gson.annotations.JsonAdapter;
import com.tl.bjts.swgl.cxfw.biz.DatetimeTypeAdapter;
import com.tl.common.ext.annotation.NeedCheck;

import java.util.Date;
import java.util.List;

/**
 * @description 海关备案企业推送接收对象
 * @author: Mamf
 * @date: 2025/10/13 11:03
 */
public class CompanyInfoRequestDTO {

    @JsonAdapter(DatetimeTypeAdapter.class)
    private Date pushTime;

    @NeedCheck(msg = "【companyList】数据不能为空")
    private List<CompanyInfoDTO> companyList;

    public Date getPushTime() {
        return this.pushTime;

    }

    public void setPushTime(Date pushTime) {
        this.pushTime = pushTime;
    }

    public List<CompanyInfoDTO> getCompanyList() {
        return this.companyList;

    }

    public void setCompanyList(List<CompanyInfoDTO> companyList) {
        this.companyList = companyList;
    }
}
