package com.tl.bjts.swgl.cxfw.model.dto.ywly;

import java.util.ArrayList;
import java.util.List;

/**
 * 说明：批量处理统一出参结构（单条失败不中断批次）
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyBatchResultDTO {

    /**
     * 成功数
     */
    private int successCount;

    /**
     * 失败数
     */
    private int failCount;

    /**
     * 成功项
     */
    private List<YwlyBatchSuccessDTO> successList = new ArrayList<YwlyBatchSuccessDTO>();

    /**
     * 失败项
     */
    private List<YwlyBatchFailDTO> failList = new ArrayList<YwlyBatchFailDTO>();

    /**
     * 追加一个成功项
     */
    public void addSuccess(YwlyBatchSuccessDTO success) {
        this.successList.add(success);
        this.successCount = this.successList.size();
    }

    /**
     * 追加一个失败项
     */
    public void addFail(YwlyBatchFailDTO fail) {
        this.failList.add(fail);
        this.failCount = this.failList.size();
    }

    public int getSuccessCount() {
        return successCount;
    }

    public void setSuccessCount(int successCount) {
        this.successCount = successCount;
    }

    public int getFailCount() {
        return failCount;
    }

    public void setFailCount(int failCount) {
        this.failCount = failCount;
    }

    public List<YwlyBatchSuccessDTO> getSuccessList() {
        return successList;
    }

    public void setSuccessList(List<YwlyBatchSuccessDTO> successList) {
        this.successList = successList;
    }

    public List<YwlyBatchFailDTO> getFailList() {
        return failList;
    }

    public void setFailList(List<YwlyBatchFailDTO> failList) {
        this.failList = failList;
    }
}
