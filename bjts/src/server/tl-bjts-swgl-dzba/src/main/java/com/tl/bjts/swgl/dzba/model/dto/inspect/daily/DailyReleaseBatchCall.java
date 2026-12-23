package com.tl.bjts.swgl.dzba.model.dto.inspect.daily;

import com.tl.bjts.swgl.dzba.model.domain.InspectYjxxProfile;

import java.util.List;

/**
 * @描述: 日常审单核查-批量下达调用对象
 * @作者: likun
 * @时间: 2022/3/2 14:04
 */
public class DailyReleaseBatchCall {
    // 单笔下达dto
    private DailyReleaseSingleDTO singleDTO;
    // 预警信息列表
    private List<InspectYjxxProfile> inspectYjxxs;

    public DailyReleaseSingleDTO getSingleDTO() {
        return singleDTO;
    }

    public void setSingleDTO(DailyReleaseSingleDTO singleDTO) {
        this.singleDTO = singleDTO;
    }

    public List<InspectYjxxProfile> getInspectYjxxs() {
        return inspectYjxxs;
    }

    public void setInspectYjxxs(List<InspectYjxxProfile> inspectYjxxs) {
        this.inspectYjxxs = inspectYjxxs;
    }
}
