package com.tl.bjts.swgl.dzba.model.dto.inspect;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 日常审单核查、年度单证核查单笔退回
 * @作者: likun
 * @时间: 2022/2/14 13:52
 */
public class InspectBackSingleDTO {
    @NotEmpty(msg="序号不能为空")
    private Long id;
    @NotEmpty(msg="退回原因不能为空")
    @MaxLength(length = 500,msg = "【退回原因】最大长度不能超过500位")
    private String backReason; // 退回原因
    @MaxLength(length = 500,msg = "【核查类型范围】最大长度不能超过500位")
    private String range; // 核查类型范围

    @MaxLength(length = 100,msg = "【其他相关资料说明】最大长度不能超过100位")
    private String qtxgzlMsg; // 其他相关资料说明
    @MaxLength(length = 100,msg = "【货物运输代理资料说明】最大长度不能超过100位")
    private String hwysdlclMsg; // 货物运输代理资料说明

    public String getQtxgzlMsg() {
        return this.qtxgzlMsg;

    }

    public void setQtxgzlMsg(String qtxgzlMsg) {
        this.qtxgzlMsg = qtxgzlMsg;
    }

    public String getHwysdlclMsg() {
        return this.hwysdlclMsg;
    }

    public void setHwysdlclMsg(String hwysdlclMsg) {
        this.hwysdlclMsg = hwysdlclMsg;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBackReason() {
        return backReason;
    }

    public void setBackReason(String backReason) {
        this.backReason = backReason;
    }

    public String getRange() {
        return range;
    }

    public void setRange(String range) {
        this.range = range;
    }

    @Override
    public String toString() {
        return "InspectBackSingleDTO{" +
                "id=" + id +
                ", backReason='" + backReason + '\'' +
                ", range='" + range + '\'' +
                '}';
    }
}
