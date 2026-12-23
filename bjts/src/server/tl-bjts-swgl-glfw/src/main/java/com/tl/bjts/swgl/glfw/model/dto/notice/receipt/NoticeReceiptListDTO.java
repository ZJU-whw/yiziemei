package com.tl.bjts.swgl.glfw.model.dto.notice.receipt;

import com.tl.common.ext.model.BaseListDTO;

/**
 * 说明：通知提醒-查询
 * 作者：李坤
 * 时间：2/18/20
 */
public class NoticeReceiptListDTO extends BaseListDTO {
    private String read;
    private String title;
    private String czrydm;
    private String swjgdm;

    public String getRead() {
        return read;
    }

    public void setRead(String read) {
        this.read = read;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCzrydm() {
        return czrydm;
    }

    public void setCzrydm(String czrydm) {
        this.czrydm = czrydm;
    }

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }
}
