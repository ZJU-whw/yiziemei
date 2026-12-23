package com.tl.bjts.swgl.cxfw.model.dto.ywly;

/**
 * 说明：BA_PHOTO_VIEW 入参（证件照片查看）
 * 说明：baId 与 zjxId 二选一，都传时以 baId 为准
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyPhotoViewDTO {

    /**
     * 备案ID
     */
    private String baId;

    /**
     * 证件对象ID
     */
    private String zjxId;

    public String getBaId() {
        return baId;
    }

    public void setBaId(String baId) {
        this.baId = baId;
    }

    public String getZjxId() {
        return zjxId;
    }

    public void setZjxId(String zjxId) {
        this.zjxId = zjxId;
    }

    @Override
    public String toString() {
        return "YwlyPhotoViewDTO{" +
                "baId='" + baId + '\'' +
                ", zjxId='" + zjxId + '\'' +
                '}';
    }
}
