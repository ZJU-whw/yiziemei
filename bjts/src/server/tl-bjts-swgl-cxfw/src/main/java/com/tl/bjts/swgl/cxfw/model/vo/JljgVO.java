package com.tl.bjts.swgl.cxfw.model.vo;

import com.tl.common.ext.model.PageInfo;

/**
 * 说明：进料加工
 * 作者：李坤
 * 时间：12/18/19
 */
public class JljgVO {
    private PageInfo mxsj;
    private JljgHjVO hjsj;

    public PageInfo getMxsj() {
        return mxsj;
    }

    public void setMxsj(PageInfo mxsj) {
        this.mxsj = mxsj;
    }

    public JljgHjVO getHjsj() {
        return hjsj;
    }

    public void setHjsj(JljgHjVO hjsj) {
        this.hjsj = hjsj;
    }
}
