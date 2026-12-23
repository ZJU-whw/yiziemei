package com.tl.bjts.swgl.glfw.model.vo.notice.receipt;

import com.tl.bjts.swgl.glfw.model.vo.notice.NoticeAttachVO;

import java.util.List;

/**
 * 说明：通知提醒-二级查询
 * 作者：李坤
 * 时间：2/18/20
 */
public class NoticeReceiptViewVO {
   private NoticeReceiptMainVO main;
   private List<NoticeAttachVO> attach;

    public NoticeReceiptMainVO getMain() {
        return main;
    }

    public void setMain(NoticeReceiptMainVO main) {
        this.main = main;
    }

    public List<NoticeAttachVO> getAttach() {
        return attach;
    }

    public void setAttach(List<NoticeAttachVO> attach) {
        this.attach = attach;
    }
}
