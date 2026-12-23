package com.tl.bjts.swgl.cxfw.model.dto.ywly;

import java.util.List;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * 说明：备案信息体（BA_SAVE 新增 / 修改共用）
 * 说明：日期字段统一按 yyyy-MM-dd 字符串接收，落库前在业务层转换
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyBaInfoDTO {

    /**
     * 备案ID，新增传 null，修改必填
     */
    private String baId;

    /**
     * 业务员姓名（关键要素）
     */
    @NotEmpty(msg = "【业务员姓名】不能为空")
    private String ywyxm;

    /**
     * 证件类型 1身份证 2护照 3其他（关键要素）
     */
    @NotEmpty(msg = "【证件类型】不能为空")
    private String zjlx;

    /**
     * 证件号码（关键要素）
     */
    @NotEmpty(msg = "【证件号码】不能为空")
    private String zjhm;

    /**
     * 手机号码
     */
    private String sjhm;

    /**
     * 工作日期起 yyyy-MM-dd（关键要素）
     */
    private String gzrqKs;

    /**
     * 工作日期止 yyyy-MM-dd（关键要素）
     */
    private String gzrqJz;

    /**
     * 业务员状态 1在职（全职）2在职（兼职）3离职（关键要素）
     */
    @NotEmpty(msg = "【业务员状态】不能为空")
    private String ywyzt;

    /**
     * 主要出口产品（关键要素）
     */
    private String zyckcp;

    /**
     * 是否签订劳动合同 1是 0否（关键要素）
     */
    private String htqtbz;

    /**
     * 是否代缴社保 1是 0否（关键要素）
     */
    private String sjjfbz;

    /**
     * 是否发放工资 1是 0否（关键要素）
     */
    private String gzzfbz;

    /**
     * 业务员来源 1他人介绍 2招聘 3企业法人、投资方、实际管理人 4其他（关键要素）
     */
    @NotEmpty(msg = "【业务员来源】不能为空")
    private String ywyly;

    /**
     * 其他来源说明（关键要素）
     */
    private String qtlysm;

    /**
     * 备注
     */
    private String bz;

    /**
     * 跟单员列表，传 null 表示不改动，传空数组表示清空
     */
    private List<YwlyGdyDTO> gdyList;

    /**
     * 乐观锁版本号，新增传 null，修改必填
     */
    private Integer version;

    public String getBaId() {
        return baId;
    }

    public void setBaId(String baId) {
        this.baId = baId;
    }

    public String getYwyxm() {
        return ywyxm;
    }

    public void setYwyxm(String ywyxm) {
        this.ywyxm = ywyxm;
    }

    public String getZjlx() {
        return zjlx;
    }

    public void setZjlx(String zjlx) {
        this.zjlx = zjlx;
    }

    public String getZjhm() {
        return zjhm;
    }

    public void setZjhm(String zjhm) {
        this.zjhm = zjhm;
    }

    public String getSjhm() {
        return sjhm;
    }

    public void setSjhm(String sjhm) {
        this.sjhm = sjhm;
    }

    public String getGzrqKs() {
        return gzrqKs;
    }

    public void setGzrqKs(String gzrqKs) {
        this.gzrqKs = gzrqKs;
    }

    public String getGzrqJz() {
        return gzrqJz;
    }

    public void setGzrqJz(String gzrqJz) {
        this.gzrqJz = gzrqJz;
    }

    public String getYwyzt() {
        return ywyzt;
    }

    public void setYwyzt(String ywyzt) {
        this.ywyzt = ywyzt;
    }

    public String getZyckcp() {
        return zyckcp;
    }

    public void setZyckcp(String zyckcp) {
        this.zyckcp = zyckcp;
    }

    public String getHtqtbz() {
        return htqtbz;
    }

    public void setHtqtbz(String htqtbz) {
        this.htqtbz = htqtbz;
    }

    public String getSjjfbz() {
        return sjjfbz;
    }

    public void setSjjfbz(String sjjfbz) {
        this.sjjfbz = sjjfbz;
    }

    public String getGzzfbz() {
        return gzzfbz;
    }

    public void setGzzfbz(String gzzfbz) {
        this.gzzfbz = gzzfbz;
    }

    public String getYwyly() {
        return ywyly;
    }

    public void setYwyly(String ywyly) {
        this.ywyly = ywyly;
    }

    public String getQtlysm() {
        return qtlysm;
    }

    public void setQtlysm(String qtlysm) {
        this.qtlysm = qtlysm;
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
        return "YwlyBaInfoDTO{" +
                "baId='" + baId + '\'' +
                ", ywyxm='" + ywyxm + '\'' +
                ", zjlx='" + zjlx + '\'' +
                ", zjhm='" + zjhm + '\'' +
                ", sjhm='" + sjhm + '\'' +
                ", gzrqKs='" + gzrqKs + '\'' +
                ", gzrqJz='" + gzrqJz + '\'' +
                ", ywyzt='" + ywyzt + '\'' +
                ", zyckcp='" + zyckcp + '\'' +
                ", htqtbz='" + htqtbz + '\'' +
                ", sjjfbz='" + sjjfbz + '\'' +
                ", gzzfbz='" + gzzfbz + '\'' +
                ", ywyly='" + ywyly + '\'' +
                ", qtlysm='" + qtlysm + '\'' +
                ", bz='" + bz + '\'' +
                ", gdyList=" + gdyList +
                ", version=" + version +
                '}';
    }
}
