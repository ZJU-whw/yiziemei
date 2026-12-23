package com.tl.bjts.swgl.dzba.model.domain.tree;

import com.alibaba.fastjson2.JSONObject;

/**
 * @author: wl
 * @date: 2021/3/19
 * @Description: 客户端获取文件字段vo
 */
public class DzbaClientFileVo {

    private String clientId;//二级目录clientId

    private Long docid;//备案文件id

    private String remark; //备注

    private String docUrl;//文档的url

    private String title;//文件名

    private JSONObject content;//热点区域

    private String type;//文件类型 file

    private String state;//单证说明

    private String code;//单证类型

    private Boolean modified;//是否变动，true-已变动，false-未变动

    /**
     * 是否只读
     */
    private boolean readonly;

    public boolean isReadonly() {
        return readonly;
    }

    public void setReadonly(boolean readonly) {
        this.readonly = readonly;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Long getDocid() {
        return docid;
    }

    public void setDocid(Long docid) {
        this.docid = docid;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public JSONObject getContent() {
        return content;
    }

    public void setContent(JSONObject content) {
        this.content = content;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public Boolean getModified() {
        return modified;
    }

    public void setModified(Boolean modified) {
        this.modified = modified;
    }

    public String getDocUrl() {
        return docUrl;
    }

    public void setDocUrl(String docUrl) {
        this.docUrl = docUrl;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
