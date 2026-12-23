package com.tl.bjts.swgl.dzba.model.dto.inspect;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 保存核查业务信息dto
 * @作者: likun
 * @时间: 2022/2/11 11:47
 */
public class InspectBusinessSaveDTO {
    @NotEmpty(msg = "序号不能为空")
    private Long id; // 日常审单核查业务序号或 年度单证核查业务序号
    @NotEmpty(msg = "核查单证类型范围不能为空")
    private String range; // 单证类型范围
    @MaxLength(length = 500,msg = "【备注】最大长度不能超过500位")
    private String note;  // 备注
    @MaxLength(length = 100,msg = "【其他相关资料说明】最大长度不能超过100位")
    private String qtxgzlMsg; //其他相关材料说明
    @MaxLength(length = 100,msg = "【货物运输代理资料说明】最大长度不能超过100位")
    private String hwysdlclMsg; //货物运输代理资料说明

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

    public String getRange() {
        return range;
    }

    public void setRange(String range) {
        this.range = range;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    @Override
    public String toString() {
        return "InspectBusinessSaveDTO{" +
                "id=" + id +
                ", range='" + range + '\'' +
                ", note='" + note + '\'' +
                '}';
    }
}
