package com.tl.bjts.swgl.dzba.model.dto.inspect.stat;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @描述: 含申报期统计核查、备案dto对象
 * @作者: likun
 * @时间: 2023/5/19 15:32
 */
public class InspectStatSbqDTO {
    /**
     *  税务机关代码
     */
    @NotEmpty(msg = "税务机关代码不能为空")
    private String swjgdm;

    /**
     *  申报期起
     */
    private String sbqq;

    /**
     *  申报期止
     */
    private String sbqz;

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getSbqq() {
        return sbqq;
    }

    public void setSbqq(String sbqq) {
        this.sbqq = sbqq;
    }

    public String getSbqz() {
        return sbqz;
    }

    public void setSbqz(String sbqz) {
        this.sbqz = sbqz;
    }

    @Override
    public String toString() {
        return "InspectStatSbqDTO{" +
                "swjgdm='" + swjgdm + '\'' +
                ", sbqq='" + sbqq + '\'' +
                ", sbqz='" + sbqz + '\'' +
                '}';
    }
}
