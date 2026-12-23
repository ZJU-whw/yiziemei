package com.tl.bjts.swgl.cxfw.model.dto.cqwsb;

/**
 * @description 附件状态参数
 * @author: Mamf
 * @date: 2025/1/13 14:49
 */
public class FjUpdateDTO {

    private Long id;

    private String nsrsbh;

    private String isRead;

    private String lockFlag;

    private String note2;

    public String getNote2() {
        return this.note2;

    }

    public void setNote2(String note2) {
        this.note2 = note2;
    }

    public String getNsrsbh() {
        return this.nsrsbh;

    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public Long getId() {
        return this.id;

    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIsRead() {
        return this.isRead;

    }

    public void setIsRead(String isRead) {
        this.isRead = isRead;
    }

    public String getLockFlag() {
        return this.lockFlag;

    }

    public void setLockFlag(String lockFlag) {
        this.lockFlag = lockFlag;
    }
}
