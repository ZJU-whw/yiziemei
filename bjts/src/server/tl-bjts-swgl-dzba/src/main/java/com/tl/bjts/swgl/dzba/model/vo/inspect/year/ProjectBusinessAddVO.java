package com.tl.bjts.swgl.dzba.model.vo.inspect.year;

/**
 * @描述: 年度单证核查-创建业务返回vo
 * @作者: likun
 * @时间: 2022/3/14 9:53
 */
public class ProjectBusinessAddVO {
    // 税号
    private String nsrsbh;
    // 申报年月批次数
    private Integer sbnypcs;
    // 业务笔数
    private Integer ywbs;
    // 项目序号
    private Long projectId;

    public Integer getSbnypcs() {
        return sbnypcs;
    }

    public void setSbnypcs(Integer sbnypcs) {
        this.sbnypcs = sbnypcs;
    }

    public Integer getYwbs() {
        return ywbs;
    }

    public void setYwbs(Integer ywbs) {
        this.ywbs = ywbs;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }
}
