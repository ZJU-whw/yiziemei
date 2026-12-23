package com.tl.bjts.swgl.cxfw.model.dto.ywly;

/**
 * 说明：批量处理成功项
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyBatchSuccessDTO {

    /**
     * 入参数组下标（从 1 开始）
     */
    private Integer index;

    private String ywy;

    private String zjhm;

    /**
     * 备案ID
     */
    private Long baId;

    /**
     * 落库后的乐观锁版本号，供后续修改回传
     */
    private Long version;

    public YwlyBatchSuccessDTO() {
    }

    public YwlyBatchSuccessDTO(Integer index, Long baId, Long version, String ywy, String zjhm) {
        this.index = index;
        this.baId = baId;
        this.version = version;
        this.ywy = ywy;
        this.zjhm = zjhm;
    }

    public String getYwy() {
        return this.ywy;

    }

    public void setYwy(String ywy) {
        this.ywy = ywy;
    }

    public String getZjhm() {
        return this.zjhm;

    }

    public void setZjhm(String zjhm) {
        this.zjhm = zjhm;
    }

    public Integer getIndex() {
        return index;
    }

    public void setIndex(Integer index) {
        this.index = index;
    }

    public Long getBaId() {
        return baId;
    }

    public void setBaId(Long baId) {
        this.baId = baId;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }
}
