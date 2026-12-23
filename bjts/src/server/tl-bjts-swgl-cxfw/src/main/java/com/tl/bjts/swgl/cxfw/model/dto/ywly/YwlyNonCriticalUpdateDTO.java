package com.tl.bjts.swgl.cxfw.model.dto.ywly;

import java.util.List;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.NotNull;

/**
 * 说明：BA_NON_CRITICAL_UPDATE 入参（修改非关键要素）
 * 说明：仅手机号、备注、跟单员可改，不产生变更历史
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyNonCriticalUpdateDTO {

    /**
     * 备案ID
     */
    @NotEmpty(msg = "【备案ID】不能为空")
    private String baId;

    /**
     * 手机号码
     */
    private String sjhm;

    /**
     * 备注
     */
    private String bz;

    /**
     * 跟单员列表，传 null 表示不改动，传空数组表示清空
     */
    private List<YwlyGdyDTO> gdyList;

    /**
     * 乐观锁版本号
     */
    @NotNull(msg = "【版本号】不能为空")
    private Integer version;

    public String getBaId() {
        return baId;
    }

    public void setBaId(String baId) {
        this.baId = baId;
    }

    public String getSjhm() {
        return sjhm;
    }

    public void setSjhm(String sjhm) {
        this.sjhm = sjhm;
    }

    public String getBz() {
        return bz;
    }

    public void setBz(String bz) {
        this.bz = bz;
    }

    public List<YwlyGdyDTO> getGdyList() {
        return gdyList;
    }

    public void setGdyList(List<YwlyGdyDTO> gdyList) {
        this.gdyList = gdyList;
    }

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    @Override
    public String toString() {
        return "YwlyNonCriticalUpdateDTO{" +
                "baId='" + baId + '\'' +
                ", sjhm='" + sjhm + '\'' +
                ", bz='" + bz + '\'' +
                ", gdyList=" + gdyList +
                ", version=" + version +
                '}';
    }
}
