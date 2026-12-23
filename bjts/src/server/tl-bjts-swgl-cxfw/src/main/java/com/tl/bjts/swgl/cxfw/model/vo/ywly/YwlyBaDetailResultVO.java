package com.tl.bjts.swgl.cxfw.model.vo.ywly;

import java.util.List;

/**
 * 说明：BA_DETAIL 出参
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyBaDetailResultVO {

    /** 备案主体 */
    private YwlyBaVO base;
    /** 跟单员列表，空数组表示无跟单员 */
    private List<YwlyGdyVO> gdyList;
    /** 证件照片元信息，无照片时为 null */
    private YwlyPhotoVO photo;
    /** 最近一次回退，无则 null */
    private YwlyLastReturnVO lastReturn;
    /** 变更历史摘要，按时间倒序 */
    private List<YwlyChangeHistoryVO> changeHistory;

    public YwlyBaVO getBase() {
        return base;
    }

    public void setBase(YwlyBaVO base) {
        this.base = base;
    }

    public List<YwlyGdyVO> getGdyList() {
        return gdyList;
    }

    public void setGdyList(List<YwlyGdyVO> gdyList) {
        this.gdyList = gdyList;
    }

    public YwlyPhotoVO getPhoto() {
        return photo;
    }

    public void setPhoto(YwlyPhotoVO photo) {
        this.photo = photo;
    }

    public YwlyLastReturnVO getLastReturn() {
        return lastReturn;
    }

    public void setLastReturn(YwlyLastReturnVO lastReturn) {
        this.lastReturn = lastReturn;
    }

    public List<YwlyChangeHistoryVO> getChangeHistory() {
        return changeHistory;
    }

    public void setChangeHistory(List<YwlyChangeHistoryVO> changeHistory) {
        this.changeHistory = changeHistory;
    }

    @Override
    public String toString() {
        return "YwlyBaDetailResultVO{" +
                "base=" + base +
                ", gdyList.size=" + (gdyList == null ? 0 : gdyList.size()) +
                ", photo=" + photo +
                ", changeHistory.size=" + (changeHistory == null ? 0 : changeHistory.size()) +
                '}';
    }
}
