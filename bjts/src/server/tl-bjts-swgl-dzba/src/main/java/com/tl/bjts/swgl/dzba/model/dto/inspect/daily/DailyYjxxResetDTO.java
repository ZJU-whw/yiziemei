package com.tl.bjts.swgl.dzba.model.dto.inspect.daily;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.NotNull;

/**
 * @描述: 日常审单重置预警信息
 * @作者: likun
 * @时间: 2022/3/11 19:08
 */
public class DailyYjxxResetDTO {
    @NotEmpty(msg = "纳税人识别号不能为空")
    private String nsrsbh;
    @NotEmpty(msg = "申报业务种类不能为空")
    private String sbywzl;
    @NotEmpty(msg = "申报年月批次不能为空")
    private String sbnypc;
    @NotEmpty(msg = "报关单号不能为空")
    private String entryId;
    @NotNull(msg = "日常核查业务序号不能为空")
    private Long id; // 日常核查业务序号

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

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
