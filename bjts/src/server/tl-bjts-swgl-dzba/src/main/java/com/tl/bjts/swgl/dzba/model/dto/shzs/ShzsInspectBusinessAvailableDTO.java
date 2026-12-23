package com.tl.bjts.swgl.dzba.model.dto.shzs;

import com.tl.common.ext.annotation.NotEmpty;

import java.util.List;

/**
 * @描述: (来自审核助手请求)获取出口业务数据dto
 * @作者: likun
 * @时间: 2022/4/24 15:12
 */
public class ShzsInspectBusinessAvailableDTO {
    // 纳税人识别号
    private String nsrsbh;
    // 申报年月批次
    private String sbnypc;
    // 18位报关单号
    private List<String> entryIds;

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getSbnypc() {
        return sbnypc;
    }

    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc;
    }

    public List<String> getEntryIds() {
        return entryIds;
    }

    public void setEntryIds(List<String> entryIds) {
        this.entryIds = entryIds;
    }
}
