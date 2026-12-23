package com.tl.bjts.swgl.dzba.model.dto.tsgl;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @author : likun
 * @description : 电子税务局特色管理-上传文件数据处理备案目录
 * @date : 2024/6/18 17:52
 */
public class FileUploadCatalogDTO {
    private Long filesize; // 文件大小,字节流长度）

    /**
     *  以下字段可选-用户电子税务局单证备案-上传
     */
    @NotEmpty(msg = "核查类型不能为空")
    private String inspectType; // 核查类型 daily-日常审单  year-年度核查
    @NotEmpty(msg = "核查业务序号不能为空")
    private Long inspectNo ; // 核查业务序号  当type=daily时传值日常审单核查业务序号，当type=year时传值年度单证核查业务序号
    @NotEmpty(msg = "报关单号不能为空")
    private String entryId;
    @NotEmpty(msg = "单证大类不能为空")
    private String dzdl; // 单证大类 1-备案单证，2-申报单证，3-其他单证
    @NotEmpty(msg = "单证类型不能为空")
    private String edocType; // 单证类型（edoc_catalog_second表中的edoc_type）
    @NotEmpty(msg = "单证标志不能为空")
    private String edocFlag; // 单证标志
    private String edocName; // 单证名称，采用单证类型名称edocTypeName，多个的话，后面加数字区分，比如购货合同1，购货合同2

    public Long getFilesize() {
        return filesize;
    }

    public void setFilesize(Long filesize) {
        this.filesize = filesize;
    }

    public String getInspectType() {
        return inspectType;
    }

    public void setInspectType(String inspectType) {
        this.inspectType = inspectType;
    }

    public Long getInspectNo() {
        return inspectNo;
    }

    public void setInspectNo(Long inspectNo) {
        this.inspectNo = inspectNo;
    }

    public String getDzdl() {
        return dzdl;
    }

    public void setDzdl(String dzdl) {
        this.dzdl = dzdl;
    }

    public String getEdocType() {
        return edocType;
    }

    public void setEdocType(String edocType) {
        this.edocType = edocType;
    }

    public String getEdocFlag() {
        return edocFlag;
    }

    public void setEdocFlag(String edocFlag) {
        this.edocFlag = edocFlag;
    }

    public String getEdocName() {
        return edocName;
    }

    public void setEdocName(String edocName) {
        this.edocName = edocName;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    @Override
    public String toString() {
        return "FileUploadCatalogDTO{" +
                "filesize=" + filesize +
                ", inspectType='" + inspectType + '\'' +
                ", inspectNo=" + inspectNo +
                ", entryId='" + entryId + '\'' +
                ", dzdl='" + dzdl + '\'' +
                ", edocType='" + edocType + '\'' +
                ", edocFlag='" + edocFlag + '\'' +
                ", edocName='" + edocName + '\'' +
                '}';
    }
}
