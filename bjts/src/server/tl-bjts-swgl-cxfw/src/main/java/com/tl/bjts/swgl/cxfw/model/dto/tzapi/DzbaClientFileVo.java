package com.tl.bjts.swgl.cxfw.model.dto.tzapi;



/**
 * @description 文件列表对象
 * @author: Mamf
 * @date: 2026/1/9 12:51
 */
public class DzbaClientFileVo {

    //备案文件id
    private Long docid;

    private String title;//文件名

    private String state;//单证说明

    private String edocTypeCode;//单证类型

    private String edocTypeName;//单证类型名称

    private String remark; //备注

    private String dzdl;

    private Long edocId;

    public String getDzdl() {
        return this.dzdl;

    }

    public void setDzdl(String dzdl) {
        this.dzdl = dzdl;
    }

    public Long getEdocId() {
        return this.edocId;

    }

    public void setEdocId(Long edocId) {
        this.edocId = edocId;
    }

    public Long getDocid() {
        return this.docid;

    }

    public void setDocid(Long docid) {
        this.docid = docid;
    }

    public String getRemark() {
        return this.remark;

    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getTitle() {
        return this.title;

    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getState() {
        return this.state;

    }

    public void setState(String state) {
        this.state = state;
    }

    public String getEdocTypeCode() {
        return this.edocTypeCode;

    }

    public void setEdocTypeCode(String edocTypeCode) {
        this.edocTypeCode = edocTypeCode;
    }

    public String getEdocTypeName() {
        return this.edocTypeName;

    }

    public void setEdocTypeName(String edocTypeName) {
        this.edocTypeName = edocTypeName;
    }
}
