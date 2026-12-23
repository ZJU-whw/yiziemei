package com.tl.bjts.swgl.dzba.model.dto.inspect.daily;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.NotNull;

/**
 * @author : likun
 * @description : 退回的单证核查类型树数据传输对象
 * @date : 2026/5/19 15:05
 */
public class InspectBackTreeDTO {
    @NotEmpty(msg="纳税人识别号不能为空")
    private String nsrsbh;

    /**
     * 退回的单证核查任务id，对应edoc_inspect_back表的id字段
     */
    @NotNull(msg = "核查任务退税记录id不能为空")
    private Long id;

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "InspectBackTreeDTO{" +
                "nsrsbh='" + nsrsbh + '\'' +
                ", id=" + id +
                '}';
    }
}
