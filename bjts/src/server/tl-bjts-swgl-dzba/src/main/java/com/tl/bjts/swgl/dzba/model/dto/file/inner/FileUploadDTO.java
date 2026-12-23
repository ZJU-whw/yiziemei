package com.tl.bjts.swgl.dzba.model.dto.file.inner;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @author : likun
 * @description : 上传文件数据传输对象
 * @date : 2024/6/18 17:52
 */
public class FileUploadDTO {
    private String flag; // 标志字段，预留，特色专区为空  1-易税云发起
    @NotEmpty(msg = "上传文件不能为空")
    private String message; // 上传报文，base64编码的文件流
    @NotEmpty(msg = "文件名不能为空")
    private String fileName; // 文件名
    private Long fileId; // 文件id（如果为新增上传，传递0,否则传递上次上传接口返回的fileId）
    private Long filesize; // 文件大小,字节流长度）
    @NotEmpty(msg = "上传文件业务类型不能为空")
    private String type; // 类型字段，资格备案申请表为apply,核查资料上传为inspect  上传年度单证核查回证文件为receipt,这里固定为inspect

    /**
     *  以下字段可选-用于电子税务局单证备案-上传
     */
    private String inspectType; // 核查类型 daily-日常审单  year-年度核查
    private Long inspectNo ; // 核查业务序号  当type=daily时传值日常审单核查业务序号，当type=year时传值年度单证核查业务序号
    private String dzdl; // 单证大类 1-备案单证，2-申报单证，3-其他单证
    private String edocType; // 单证类型（edoc_catalog_second表中的edoc_type）
    private String edocFlag; // 单证标志
    private String edocName; // 单证名称，采用单证类型名称edocTypeName，多个的话，后面加数字区分，比如购货合同1，购货合同2

    /**
     *  以下字段可选-用于易税云发起的单证备案上传
     */
    private Long taskid; // 任务id，flag=1时有效
    private Long bizkey; // 业务主键，flag=1时有效，（见下面备注说明）

    /**
     * 备注
     */
    private String note;

    /**
     * 证明编号
     */
    private String zmbh;

    /**
     * 附件类型
     */
    private String fjlx;

    public String getZmbh() {
        return this.zmbh;

    }

    public void setZmbh(String zmbh) {
        this.zmbh = zmbh;
    }

    public String getFjlx() {
        return this.fjlx;

    }

    public void setFjlx(String fjlx) {
        this.fjlx = fjlx;
    }


    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public Long getFileId() {
        return fileId;
    }

    public void setFileId(Long fileId) {
        this.fileId = fileId;
    }

    public Long getFilesize() {
        return filesize;
    }

    public void setFilesize(Long filesize) {
        this.filesize = filesize;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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

    public Long getTaskid() {
        return taskid;
    }

    public void setTaskid(Long taskid) {
        this.taskid = taskid;
    }

    public Long getBizkey() {
        return bizkey;
    }

    public void setBizkey(Long bizkey) {
        this.bizkey = bizkey;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    @Override
    public String toString() {
        return "FileUploadDTO{" +
                "flag='" + flag + '\'' +
                ", message='" + message + '\'' +
                ", fileName='" + fileName + '\'' +
                ", fileId=" + fileId +
                ", filesize=" + filesize +
                ", type='" + type + '\'' +
                ", inspectType='" + inspectType + '\'' +
                ", inspectNo=" + inspectNo +
                ", dzdl='" + dzdl + '\'' +
                ", edocType='" + edocType + '\'' +
                ", edocFlag='" + edocFlag + '\'' +
                ", edocName='" + edocName + '\'' +
                ", taskid=" + taskid +
                ", bizkey=" + bizkey +
                '}';
    }
}
