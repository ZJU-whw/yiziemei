package com.tl.bjts.swgl.glfw.model.vo.notice.receipt;

import java.util.List;

/**
 * 说明：通知提醒-未读通知返回
 * 作者：李坤
 * 时间：2/18/20
 */
public class NoticeReceiptWdVO {
    private Integer num;
    private List<NoticeReceiptWdListVO> list;

    public Integer getNum() {
        return num;
    }

    public void setNum(Integer num) {
        this.num = num;
    }

    public List<NoticeReceiptWdListVO> getList() {
        return list;
    }

    public void setList(List<NoticeReceiptWdListVO> list) {
        this.list = list;
    }
}
