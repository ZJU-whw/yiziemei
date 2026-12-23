package com.tl.bjts.swgl.cxfw.model.vo.ywly;

/**
 * 说明：备案主体出参对象（BA_LIST 的 rows 元素、BA_DETAIL 的 base 对象）
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyBaVO {

    /** 备案ID */
    private Long baId;
    /** 企业登记序号 */
    private String djxh;
    /** 纳税人识别号 */
    private String nsrsbh;
    /** 企业名称 */
    private String qyMc;
    /** 业务员姓名 */
    private String ywyxm;
    /** 证件类型 */
    private String zjlx;
    /** 证件类型名称 */
    private String zjlxName;
    /** 证件号码 */
    private String zjhm;
    /** 手机号码 */
    private String sjhm;
    /** 工作日期起 */
    private String gzrqKs;
    /** 工作日期止 */
    private String gzrqJz;
    /** 业务员状态 */
    private String ywyzt;
    /** 业务员状态名称 */
    private String ywyztName;
    /** 主要出口产品 */
    private String zyckcp;
    /** 是否签订劳动合同 */
    private String htqtbz;
    /** 是否代缴社保 */
    private String sjjfbz;
    /** 是否发放工资 */
    private String gzzfbz;
    /** 业务员来源 */
    private String ywyly;
    /** 业务员来源名称 */
    private String ywylyName;
    /** 其他来源说明 */
    private String qtlysm;
    /** 备注 */
    private String bz;
    /** 备案状态 */
    private String bzt;
    /** 备案状态名称 */
    private String bztName;
    /** 备案次数 */
    private Integer bacs;
    /** 创建渠道 */
    private String cjqd;
    /** 创建渠道名称 */
    private String cjqdName;
    /** 备案时间 */
    private String basj;
    /** 最近一次提交时间 */
    private String tjSj;
    /** 最近一次提交人 */
    private String tjr;
    /** 最近一次回退原因（税务受理意见，取备案主表 HTYY） */
    private String htyy;
    /** 最近一次回退时间（税务口径，取备案主表 HT_SJ） */
    private String htSj;
    /** 最近一次回退人（税务受理人，取备案主表 HTR） */
    private String htr;
    /** 本企业发起的回退申请状态（取最新一条「企业申请回退」记录） */
    private String sqzt;
    /** 回退申请状态名称 */
    private String sqztName;
    /** 申请回退理由（企业填写，取最新一条「企业申请回退」记录的 HTYY） */
    private String sqHtyy;
    /** 税务回退原因（税务受理意见，取备案主表 HTYY） */
    private String spHtyy;
    /** 驳回原因（取最新一条「企业申请回退」记录的 BHYY） */
    private String bhyy;
    /** 申请时间（取最新一条「企业申请回退」记录的 SJSJ） */
    private String applySj;
    /** 处理时间（取最新一条「企业申请回退」记录的 CL_SJ） */
    private String clSj;
    /** 处理人（取最新一条「企业申请回退」记录的 CLR） */
    private String clr;
    /** 处理方式（最新一条回退类记录的变更类型：02待受理/03受理回退/04驳回/05税务主动回退） */
    private String clzt;
    /** 处理方式名称 */
    private String clztName;
    /** 变更来源（1企业/2税务） */
    private String bgly;
    /** 变更来源名称 */
    private String bglyName;
    /** 跟单员人数 */
    private Integer gdyCount;
    /** 是否已上传证件照片 */
    private Boolean hasPhoto;
    /** 待备任务是否超期 */
    private Boolean overdue;
    /** 超期天数 */
    private Integer overdueDays;
    /** 待备任务截止时间 */
    private String rwjzsj;
    /** 待备任务提示文案 */
    private String dbts;
    /** 乐观锁版本号 */
    private Integer version;
    /** 创建时间 */
    private String cjsj;
    /** 企业关联类型 */
    private String qygllx;
    /** 企业关联类型名称 */
    private String qygllxName;
    /** 确认人 */
    private String qrr;
    /** 确认时间 */
    private String qrSj;

    public String getCjsj() {
        return this.cjsj;

    }

    public void setCjsj(String cjsj) {
        this.cjsj = cjsj;
    }

    public Long getBaId() {
        return baId;
    }

    public void setBaId(Long baId) {
        this.baId = baId;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getQyMc() {
        return qyMc;
    }

    public void setQyMc(String qyMc) {
        this.qyMc = qyMc;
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

    public String getZjlxName() {
        return zjlxName;
    }

    public void setZjlxName(String zjlxName) {
        this.zjlxName = zjlxName;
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

    public String getYwyztName() {
        return ywyztName;
    }

    public void setYwyztName(String ywyztName) {
        this.ywyztName = ywyztName;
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

    public String getYwylyName() {
        return ywylyName;
    }

    public void setYwylyName(String ywylyName) {
        this.ywylyName = ywylyName;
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

    public String getBzt() {
        return bzt;
    }

    public void setBzt(String bzt) {
        this.bzt = bzt;
    }

    public String getBztName() {
        return bztName;
    }

    public void setBztName(String bztName) {
        this.bztName = bztName;
    }

    public Integer getBacs() {
        return bacs;
    }

    public void setBacs(Integer bacs) {
        this.bacs = bacs;
    }

    public String getCjqd() {
        return cjqd;
    }

    public void setCjqd(String cjqd) {
        this.cjqd = cjqd;
    }

    public String getCjqdName() {
        return cjqdName;
    }

    public void setCjqdName(String cjqdName) {
        this.cjqdName = cjqdName;
    }

    public String getBasj() {
        return basj;
    }

    public void setBasj(String basj) {
        this.basj = basj;
    }

    public String getTjSj() {
        return tjSj;
    }

    public void setTjSj(String tjSj) {
        this.tjSj = tjSj;
    }

    public String getTjr() {
        return tjr;
    }

    public void setTjr(String tjr) {
        this.tjr = tjr;
    }

    public String getHtyy() {
        return htyy;
    }

    public void setHtyy(String htyy) {
        this.htyy = htyy;
    }

    public String getHtSj() {
        return htSj;
    }

    public void setHtSj(String htSj) {
        this.htSj = htSj;
    }

    public String getHtr() {
        return htr;
    }

    public void setHtr(String htr) {
        this.htr = htr;
    }

    public String getSqzt() {
        return sqzt;
    }

    public void setSqzt(String sqzt) {
        this.sqzt = sqzt;
    }

    public String getSqztName() {
        return sqztName;
    }

    public void setSqztName(String sqztName) {
        this.sqztName = sqztName;
    }

    public String getSqHtyy() {
        return sqHtyy;
    }

    public void setSqHtyy(String sqHtyy) {
        this.sqHtyy = sqHtyy;
    }

    public String getSpHtyy() {
        return spHtyy;
    }

    public void setSpHtyy(String spHtyy) {
        this.spHtyy = spHtyy;
    }

    public String getBhyy() {
        return bhyy;
    }

    public void setBhyy(String bhyy) {
        this.bhyy = bhyy;
    }

    public String getApplySj() {
        return applySj;
    }

    public void setApplySj(String applySj) {
        this.applySj = applySj;
    }

    public String getClSj() {
        return clSj;
    }

    public void setClSj(String clSj) {
        this.clSj = clSj;
    }

    public String getClr() {
        return clr;
    }

    public void setClr(String clr) {
        this.clr = clr;
    }

    public String getClzt() {
        return clzt;
    }

    public void setClzt(String clzt) {
        this.clzt = clzt;
    }

    public String getClztName() {
        return clztName;
    }

    public void setClztName(String clztName) {
        this.clztName = clztName;
    }

    public String getBgly() {
        return bgly;
    }

    public void setBgly(String bgly) {
        this.bgly = bgly;
    }

    public String getBglyName() {
        return bglyName;
    }

    public void setBglyName(String bglyName) {
        this.bglyName = bglyName;
    }

    public Integer getGdyCount() {
        return gdyCount;
    }

    public void setGdyCount(Integer gdyCount) {
        this.gdyCount = gdyCount;
    }

    public Boolean getHasPhoto() {
        return hasPhoto;
    }

    public void setHasPhoto(Boolean hasPhoto) {
        this.hasPhoto = hasPhoto;
    }

    public Boolean getOverdue() {
        return overdue;
    }

    public void setOverdue(Boolean overdue) {
        this.overdue = overdue;
    }

    public Integer getOverdueDays() {
        return overdueDays;
    }

    public void setOverdueDays(Integer overdueDays) {
        this.overdueDays = overdueDays;
    }

    public String getRwjzsj() {
        return rwjzsj;
    }

    public void setRwjzsj(String rwjzsj) {
        this.rwjzsj = rwjzsj;
    }

    public String getDbts() {
        return dbts;
    }

    public void setDbts(String dbts) {
        this.dbts = dbts;
    }

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    public String getQygllx() {
        return qygllx;
    }

    public void setQygllx(String qygllx) {
        this.qygllx = qygllx;
    }

    public String getQygllxName() {
        return qygllxName;
    }

    public void setQygllxName(String qygllxName) {
        this.qygllxName = qygllxName;
    }

    public String getQrr() {
        return qrr;
    }

    public void setQrr(String qrr) {
        this.qrr = qrr;
    }

    public String getQrSj() {
        return qrSj;
    }

    public void setQrSj(String qrSj) {
        this.qrSj = qrSj;
    }

    @Override
    public String toString() {
        return "YwlyBaVO{" +
                "baId=" + baId +
                ", ywyxm='" + ywyxm + '\'' +
                ", zjhm='" + zjhm + '\'' +
                ", bzt='" + bzt + '\'' +
                ", version=" + version +
                '}';
    }
}
