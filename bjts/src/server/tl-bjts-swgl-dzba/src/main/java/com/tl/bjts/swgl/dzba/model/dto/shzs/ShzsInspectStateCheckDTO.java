package com.tl.bjts.swgl.dzba.model.dto.shzs;

import java.util.List;

/**
 * @描述: (来自审核助手请求)校验日常审单核查状态dto
 * @作者: likun
 * @时间: 2022/4/22 15:56
 */
public class ShzsInspectStateCheckDTO {
    // 纳税人识别号
    private String nsrsbh;
    // 申报业务种类
    private String sbywzl;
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

    public String getSbywzl() {
        return sbywzl;
    }

    public void setSbywzl(String sbywzl) {
        this.sbywzl = sbywzl;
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
