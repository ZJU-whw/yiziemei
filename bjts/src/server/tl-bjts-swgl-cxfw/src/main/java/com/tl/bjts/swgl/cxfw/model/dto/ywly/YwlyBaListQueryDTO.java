package com.tl.bjts.swgl.cxfw.model.dto.ywly;

import java.util.List;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * 说明：BA_LIST 入参（备案列表与场景计数查询）
 * 说明：日期区间字段按 yyyy-MM-dd 字符串接收；ywyzt 支持英文逗号多值
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyBaListQueryDTO {

    /**
     * 场景：WBBA / DBRW / DBQR / YBA / HTSQ / ALL
     */
    @NotEmpty(msg = "【场景】不能为空")
    private String scene;

    /**
     * 业务员姓名（模糊匹配）
     */
    private String ywyxm;

    /**
     * 证件类型
     */
    private String zjlx;

    /**
     * 证件号码（精确匹配）
     */
    private String zjhm;

    /**
     * 业务员状态，多值以英文逗号分隔；不传即不过滤
     */
    private String ywyzt;

    /**
     * 是否超期 Y / N（仅待备任务场景有效）
     */
    private String yjz;

    /**
     * 工作日期起 yyyy-MM-dd
     */
    private String gzrqKs;

    /**
     * 工作日期止 yyyy-MM-dd
     */
    private String gzrqJz;

    /**
     * 备案时间起 yyyy-MM-dd
     */
    private String basjQ;

    /**
     * 备案时间止 yyyy-MM-dd
     */
    private String basjZ;

    /**
     * 备案次数下限
     */
    private Integer bacsMin;

    /**
     * 备案次数上限
     */
    private Integer bacsMax;

    /**
     * 回退申请状态 1待受理 2已受理 3已驳回
     */
    private String sqzt;

    /**
     * 备案状态：0 未备案 / 1 待确认 / 2 已备案，空表示全部
     */
    private String bazt;

    /**
     * 变更来源：1 企业 / 2 税务，空表示全部
     */
    private String bgly;

    /**
     * 排序字段：basj / ywyxm / bacs / rwjzsj
     */
    private String orderBy;

    /**
     * 排序方向 asc / desc，默认 desc
     */
    private String orderDir;

    /**
     * 页码，默认 1
     */
    private Integer pageNo;

    /**
     * 每页条数，默认 20，最大 500
     */
    private Integer pageSize;

    /**
     * 企业登记序号（由业务层按信封回填，外部传入无效）
     */
    private String djxh;

    private String iszsls;

    public String getIszsls() {
        return this.iszsls;

    }

    public void setIszsls(String iszsls) {
        this.iszsls = iszsls;
    }

    /**
     * 业务员状态多值（由业务层按逗号拆分生成，外部传入无效）
     */
    private List<String> ywyztList;

    public String getScene() {
        return scene;
    }

    public void setScene(String scene) {
        this.scene = scene;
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

    public String getYwyzt() {
        return ywyzt;
    }

    public void setYwyzt(String ywyzt) {
        this.ywyzt = ywyzt;
    }

    public String getYjz() {
        return yjz;
    }

    public void setYjz(String yjz) {
        this.yjz = yjz;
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

    public String getBasjQ() {
        return basjQ;
    }

    public void setBasjQ(String basjQ) {
        this.basjQ = basjQ;
    }

    public String getBasjZ() {
        return basjZ;
    }

    public void setBasjZ(String basjZ) {
        this.basjZ = basjZ;
    }

    public Integer getBacsMin() {
        return bacsMin;
    }

    public void setBacsMin(Integer bacsMin) {
        this.bacsMin = bacsMin;
    }

    public Integer getBacsMax() {
        return bacsMax;
    }

    public void setBacsMax(Integer bacsMax) {
        this.bacsMax = bacsMax;
    }

    public String getSqzt() {
        return sqzt;
    }

    public void setSqzt(String sqzt) {
        this.sqzt = sqzt;
    }

    public String getBazt() {
        return bazt;
    }

    public void setBazt(String bazt) {
        this.bazt = bazt;
    }

    public String getBgly() {
        return bgly;
    }

    public void setBgly(String bgly) {
        this.bgly = bgly;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public void setOrderBy(String orderBy) {
        this.orderBy = orderBy;
    }

    public String getOrderDir() {
        return orderDir;
    }

    public void setOrderDir(String orderDir) {
        this.orderDir = orderDir;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public void setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public List<String> getYwyztList() {
        return ywyztList;
    }

    public void setYwyztList(List<String> ywyztList) {
        this.ywyztList = ywyztList;
    }

    @Override
    public String toString() {
        return "YwlyBaListQueryDTO{" +
                "scene='" + scene + '\'' +
                ", ywyxm='" + ywyxm + '\'' +
                ", zjlx='" + zjlx + '\'' +
                ", zjhm='" + zjhm + '\'' +
                ", ywyzt='" + ywyzt + '\'' +
                ", yjz='" + yjz + '\'' +
                ", gzrqKs='" + gzrqKs + '\'' +
                ", gzrqJz='" + gzrqJz + '\'' +
                ", basjQ='" + basjQ + '\'' +
                ", basjZ='" + basjZ + '\'' +
                ", bacsMin=" + bacsMin +
                ", bacsMax=" + bacsMax +
                ", sqzt='" + sqzt + '\'' +
                ", bazt='" + bazt + '\'' +
                ", bgly='" + bgly + '\'' +
                ", orderBy='" + orderBy + '\'' +
                ", orderDir='" + orderDir + '\'' +
                ", pageNo=" + pageNo +
                ", pageSize=" + pageSize +
                ", djxh='" + djxh + '\'' +
                '}';
    }
}
