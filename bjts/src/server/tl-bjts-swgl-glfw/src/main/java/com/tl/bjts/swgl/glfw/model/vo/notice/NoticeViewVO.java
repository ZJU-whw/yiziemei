package com.tl.bjts.swgl.glfw.model.vo.notice;

import com.tl.bjts.swgl.glfw.model.domain.notice.FgNoticeSwAttach;
import com.tl.bjts.swgl.glfw.model.domain.notice.FgNoticeSwMain;
import com.tl.bjts.swgl.glfw.model.domain.notice.FgNoticeSwReceiver;

import java.util.List;

/**
 * 说明：
 * 作者：李坤
 * 时间：2/15/20
 */
public class NoticeViewVO {
    private NoticeMainVO main;  //主表信息
    private List<NoticeCxxxVO> csxx; //抄送信息
    private List<NoticeAttachVO> attach; //附件

    public NoticeMainVO getMain() {
        return main;
    }

    public void setMain(NoticeMainVO main) {
        this.main = main;
    }

    public List<NoticeCxxxVO> getCsxx() {
        return csxx;
    }

    public void setCsxx(List<NoticeCxxxVO> csxx) {
        this.csxx = csxx;
    }

    public List<NoticeAttachVO> getAttach() {
        return attach;
    }

    public void setAttach(List<NoticeAttachVO> attach) {
        this.attach = attach;
    }
}
