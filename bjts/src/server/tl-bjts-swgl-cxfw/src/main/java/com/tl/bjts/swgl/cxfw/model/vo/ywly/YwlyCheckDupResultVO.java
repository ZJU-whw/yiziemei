package com.tl.bjts.swgl.cxfw.model.vo.ywly;

import java.util.List;

/**
 * 说明：BA_CHECK_DUP 出参（判重结果）
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyCheckDupResultVO {

    /** 是否存在重复 */
    private Boolean duplicate;

    /** 重复记录列表 */
    private List<YwlyBaVO> recordList;

    public Boolean getDuplicate() {
        return duplicate;
    }

    public void setDuplicate(Boolean duplicate) {
        this.duplicate = duplicate;
    }

    public List<YwlyBaVO> getRecordList() {
        return recordList;
    }

    public void setRecordList(List<YwlyBaVO> recordList) {
        this.recordList = recordList;
    }

    @Override
    public String toString() {
        return "YwlyCheckDupResultVO{" +
                "duplicate=" + duplicate +
                ", recordList.size=" + (recordList == null ? 0 : recordList.size()) +
                '}';
    }
}
