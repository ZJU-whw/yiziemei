package com.tl.bjts.swgl.glfw.model.dto.train;

/**
 * 说明：税务培训通知数据传输对象
 * 作者：李坤
 * 时间：1/15/19
 */
public class TrainQuestDTO {
    private String bizid;
    private String content;

    public String getBizid() {
        return bizid;
    }

    public void setBizid(String bizid) {
        this.bizid = bizid;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
