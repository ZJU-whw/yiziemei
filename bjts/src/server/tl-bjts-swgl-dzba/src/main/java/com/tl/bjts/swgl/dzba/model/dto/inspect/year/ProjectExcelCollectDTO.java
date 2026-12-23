package com.tl.bjts.swgl.dzba.model.dto.inspect.year;

import com.tl.bjts.swgl.dzba.model.domain.InspectSummaryProfile;
import com.tl.bjts.swgl.dzba.model.domain.Nsrxx;
import com.tl.bjts.swgl.dzba.model.domain.inspect.InspectBusinessCollect;

import java.util.List;

/**
 * @描述: 年度单证核查-导入excel转换对象
 * @作者: likun
 * @时间: 2022/2/28 10:15
 */
public class ProjectExcelCollectDTO {
    // 纳税人识别号
    private Nsrxx nsrxx;
    // 年度单证核查项目-新增dto
    private ProjectBusinessAddDTO businessAddDTO;
    // 抽取年度单证核查业务数据列表
    private List<InspectBusinessCollect> businessCollectList;
    // 核查汇总数据
    InspectSummaryProfile summary;

    public Nsrxx getNsrxx() {
        return nsrxx;
    }

    public void setNsrxx(Nsrxx nsrxx) {
        this.nsrxx = nsrxx;
    }

    public ProjectBusinessAddDTO getBusinessAddDTO() {
        return businessAddDTO;
    }

    public void setBusinessAddDTO(ProjectBusinessAddDTO businessAddDTO) {
        this.businessAddDTO = businessAddDTO;
    }

    public List<InspectBusinessCollect> getBusinessCollectList() {
        return businessCollectList;
    }

    public void setBusinessCollectList(List<InspectBusinessCollect> businessCollectList) {
        this.businessCollectList = businessCollectList;
    }

    public InspectSummaryProfile getSummary() {
        return summary;
    }

    public void setSummary(InspectSummaryProfile summary) {
        this.summary = summary;
    }
}
