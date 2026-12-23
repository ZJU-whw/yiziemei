package com.tl.bjts.swgl.dzba.model.dto.inspect.daily;

import com.tl.bjts.swgl.dzba.model.domain.ExamineBusinessProfile;
import com.tl.bjts.swgl.dzba.model.domain.InspectYjxxProfile;
import com.tl.bjts.swgl.dzba.model.dto.inspect.InspectBackSingleDTO;

import java.util.List;

/**
 * @描述: 日日常审单核查-批量退回调用对象
 * @作者: likun
 * @时间: 2022/3/2 14:24
 */
public class DailyBackBatchCall {
    // 日常审单核查、年度单证核查单笔退回
    private InspectBackSingleDTO singleDTO;
    // 出口业务
    private ExamineBusinessProfile profile;
    // 预警信息列表
    private List<InspectYjxxProfile> inspectYjxxs;

    public InspectBackSingleDTO getSingleDTO() {
        return singleDTO;
    }

    public void setSingleDTO(InspectBackSingleDTO singleDTO) {
        this.singleDTO = singleDTO;
    }

    public ExamineBusinessProfile getProfile() {
        return profile;
    }

    public void setProfile(ExamineBusinessProfile profile) {
        this.profile = profile;
    }

    public List<InspectYjxxProfile> getInspectYjxxs() {
        return inspectYjxxs;
    }

    public void setInspectYjxxs(List<InspectYjxxProfile> inspectYjxxs) {
        this.inspectYjxxs = inspectYjxxs;
    }
}
