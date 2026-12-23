package com.tl.bjts.swgl.dzba.model.dto.interchange;

/**
 * @描述: 年度单证核查-上传回证(用于交互)
 * @作者: likun
 * @时间: 2022/2/23 14:45
 */
public class ProjectReceiptChangeDTO {
    private String nsrsbh; // 税号
    private Long projectNo; // 年度单证核查序号

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public Long getProjectNo() {
        return projectNo;
    }

    public void setProjectNo(Long projectNo) {
        this.projectNo = projectNo;
    }
}
