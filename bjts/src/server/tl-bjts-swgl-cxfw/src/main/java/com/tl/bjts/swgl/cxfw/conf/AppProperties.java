package com.tl.bjts.swgl.cxfw.conf;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * 说明：${DESCRIPTION}
 * 作者：王兆阳
 * 日期：2019-05-22
 **/
@Component
@ConfigurationProperties(
        prefix = "app"
)
@RefreshScope
public class AppProperties {

    private boolean isTest=false;

    private int limitApiPageSize = 500;

    /**
     * 阿里云OSS配置
     */
    private String alossEndpoint = "http://oss-cn-hangzhou.aliyuncs.com";  //阿里云对象存储参数endpoint
    private String alossBucketName = "zjsw-bjts"; //阿里云对象存储参数bucketName
    private String alossAccessKeySecret = "VP03u7UFkpeYGwmljnfI3BDgiToajW"; //阿里云对象存储参数accessKeySecret
    private String alossAccessKeyId = "LTAIdIdzbftJkSka"; //阿里云对象存储参数accessKeyId

    private Long ExportDataSize;//支持导出excel最大的记录数

    private Long cqwsbExportDataSize=15000L; //长期未申报支持导出excel最大的记录数

    /**
     * 业务员备案批量办理单次上限
     */
    private int ywryBatchLimit = 500;

    /**
     * 业务员备案-备案确认管理导出条数上限
     */
    private Long ywryExportDataSize = 5000L;

    /**
     * 案件信息共享库-案件剖析报告附件上传大小上限（单位MB，默认20）
     */
    private int ajxxAttachMaxSizeMb = 5;

    /**
     * 案件信息共享库-附件允许上传的文件类型白名单（小写扩展名，逗号分隔）
     */
    private String ajxxAttachAllowExt = "docx,pdf";

    /**
     * 案件信息共享库-金三提取回看天数（扫描“文书制作日期 >= SYSDATE-本值”的新增案件）
     * 说明：默认3天；若任务断跑超过该窗口，可临时调大此值补扫遗漏案件，补完再改回
     */
    private int ajxxExtractLookbackDays = 3;


    private Long queryTimeout;// 查询最大的超时时间（单位为毫秒）

    private Boolean jsSwitch = true; // 是否启用金三数据库查询（非省局环境，设置为false）

    private String holidays = "20220101,20220102,20220103,20220131,20220201,20220202,20220203,20220204,20220205,20220206,20220403,20220404,20220405,20220430,20220501,20220502,20220503,20220504,20220603,20220604,20220605,20220910,20220911,20220912,20221001,20221002,20221003,20221004,20221005,20221006,20221007";

    private String weekJobs = "20221008,20221009";

    private String contentN1N2 = "温馨提醒：#{swjgjc}有#{N1}笔出口退(免)税业务0.5个工作日后即将超期，另有#{N2}笔业务在1个工作日内将要到期，请按照规定及时办理，详情请到便捷退税管理系统查询。";

    private String contentN1 = "温馨提醒：#{swjgjc}有#{N1}笔出口退(免)税业务0.5个工作日后即将超期，请按照规定及时办理，详情请到便捷退税管理系统查询。";

    private String contentN2 = "温馨提醒：#{swjgjc}有#{N2}笔出口退(免)税业务1个工作日内将要到期，请按照规定及时办理，详情请到便捷退税管理系统查询。";

    private String hdcontent1 = "[#{swjgjc}]#{job}：核实函[#{bh}]的办理截止日[#{jzrq}]还有五个工作日将逾期，详情请查询便捷退税管理系统。";

    private String hdcontent2 = "[#{swjgjc}]#{job}：核实函[#{bh}]的办理截止日[#{jzrq}]再过三个工作日将逾期，详情请查询便捷退税管理系统。";

    /**
     * 以下为态势感知配置
     */
    /**
     * 是否开启抽取指定的税务机关代码开关：Y-开启，N-关闭
     */
    private String tsgzOpenDirectSwjg = "N";
    /**
     * 抽取指定的税务机关代码集合(以逗号隔开)，当tsgzOpenDirectSwjg=Y时,有效
     */
    private String tsgzOpenSwjgDmSet = "";
    /**
     * 态势感知数据收集频次（慢）
     */
    private String cronTsgzCollectSlow = "0 0 1 * * ?";

    /**
     * 态势感知数据收集频次（快）
     */
    private String cronTsgzCollectFast = "0 0 * * * ?";

    /**
     * 长期未申报业务自动审核任务
     */
    private String cronCqwsbZdsh = "0 0 1 * * ?";

    /**
     * 态势感知各模块数据收集频次类型：
     * 0-不收集
     * 1-低频次
     * 2-高频次
     * （默认为低频次）
     */
    /**
     * A区：退（免）税办理情况
     */
    private String tsgzA = "1";

    /**
     * B区：绩效管理
     */
    private String tsgzB = "1";

    /**
     * D区：风险管理
     */
    private String tsgzD = "1";

    /**
     * E区：内控情况
     */
    private String tsgzE = "1";

    /**
     * F区：一号开放工程
     */
    private String tsgzF = "1";

    /**
     * A区子屏：退（免）税办理情况
     */
    private String tsgzChildA = "1";

    /**
     * B区子屏：绩效管理
     */
    private String tsgzChildB = "1";

    /**
     * D区子屏：风险管理
     */
    private String tsgzChildD = "1";

    /**
     * E区子屏：内控情况
     */
    private String tsgzChildE = "1";

    /**
     * F区子屏：一号开放工程
     */
    private String tsgzChildF = "1";

    /**
     * 态势感知：抽取数据年份，0表示当前年份
     */
    private int tsgzYear = 0;

    /**
     * 长期未申报自动审核定时任务配置分页大小
     */
    private int taskPageSize = 500;
    /**
     * 机审金额计算误差比例
     */
    private BigDecimal taskCalculateRatio = new BigDecimal("0.95");

    /**
     * 机审金额计算阈值
     */
    private BigDecimal taskLowerJe = new BigDecimal("10");

    private int truncateLength = 4000;

    private String hgDelReason = "海关已删单";

    public int getYwryBatchLimit() {
        return this.ywryBatchLimit;
    }

    public void setYwryBatchLimit(int ywryBatchLimit) {
        this.ywryBatchLimit = ywryBatchLimit;
    }

    public Long getYwryExportDataSize() {
        return this.ywryExportDataSize;
    }

    public void setYwryExportDataSize(Long ywryExportDataSize) {
        this.ywryExportDataSize = ywryExportDataSize;
    }

    public String getHgDelReason() {
        return this.hgDelReason;

    }

    public void setHgDelReason(String hgDelReason) {
        this.hgDelReason = hgDelReason;
    }

    public String getAlossEndpoint() {
        return this.alossEndpoint;

    }

    public void setAlossEndpoint(String alossEndpoint) {
        this.alossEndpoint = alossEndpoint;
    }

    public String getAlossBucketName() {
        return this.alossBucketName;

    }

    public void setAlossBucketName(String alossBucketName) {
        this.alossBucketName = alossBucketName;
    }

    public String getAlossAccessKeySecret() {
        return this.alossAccessKeySecret;

    }

    public void setAlossAccessKeySecret(String alossAccessKeySecret) {
        this.alossAccessKeySecret = alossAccessKeySecret;
    }

    public String getAlossAccessKeyId() {
        return this.alossAccessKeyId;

    }

    public void setAlossAccessKeyId(String alossAccessKeyId) {
        this.alossAccessKeyId = alossAccessKeyId;
    }

    public int getTruncateLength() {
        return this.truncateLength;

    }

    public void setTruncateLength(int truncateLength) {
        this.truncateLength = truncateLength;
    }

    public boolean getIsTest() {
        return this.isTest;

    }

    public int getLimitApiPageSize() {
        return this.limitApiPageSize;

    }

    public void setLimitApiPageSize(int limitApiPageSize) {
        this.limitApiPageSize = limitApiPageSize;
    }

    public void setIsTest(boolean test) {
        this.isTest = test;
    }

    public Long getCqwsbExportDataSize() {
        return this.cqwsbExportDataSize;

    }

    public void setCqwsbExportDataSize(Long cqwsbExportDataSize) {
        this.cqwsbExportDataSize = cqwsbExportDataSize;
    }

    public BigDecimal getTaskCalculateRatio() {
        return taskCalculateRatio;
    }

    public void setTaskCalculateRatio(BigDecimal taskCalculateRatio) {
        this.taskCalculateRatio = taskCalculateRatio;
    }

    public BigDecimal getTaskLowerJe() {
        return taskLowerJe;
    }

    public void setTaskLowerJe(BigDecimal taskLowerJe) {
        this.taskLowerJe = taskLowerJe;
    }

    public int getTaskPageSize() {
        return this.taskPageSize;

    }

    public void setTaskPageSize(int taskPageSize) {
        this.taskPageSize = taskPageSize;
    }

    public String getCronCqwsbZdsh() {
        return this.cronCqwsbZdsh;

    }

    public void setCronCqwsbZdsh(String cronCqwsbZdsh) {
        this.cronCqwsbZdsh = cronCqwsbZdsh;
    }

    public String getHdcontent1() {
        return this.hdcontent1;

    }

    public void setHdcontent1(String hdcontent1) {
        this.hdcontent1 = hdcontent1;
    }

    public String getHdcontent2() {
        return this.hdcontent2;

    }

    public void setHdcontent2(String hdcontent2) {
        this.hdcontent2 = hdcontent2;
    }

    public String getContentN1N2() {
        return this.contentN1N2;

    }

    public void setContentN1N2(String contentN1N2) {
        this.contentN1N2 = contentN1N2;
    }

    public String getContentN1() {
        return this.contentN1;

    }

    public void setContentN1(String contentN1) {
        this.contentN1 = contentN1;
    }

    public String getContentN2() {
        return this.contentN2;

    }

    public void setContentN2(String contentN2) {
        this.contentN2 = contentN2;
    }

    public String getWeekJobs() {
        return this.weekJobs;

    }

    public void setWeekJobs(String weekJobs) {
        this.weekJobs = weekJobs;
    }

    public String getHolidays() {
        return this.holidays;

    }

    public void setHolidays(String holidays) {
        this.holidays = holidays;
    }

    public Long getExportDataSize() {
        return ExportDataSize;
    }

    public void setExportDataSize(Long exportDataSize) {
        ExportDataSize = exportDataSize;
    }

    public Long getQueryTimeout() {
        return queryTimeout;
    }

    public void setQueryTimeout(Long queryTimeout) {
        this.queryTimeout = queryTimeout;
    }

    public Boolean getJsSwitch() {
        return jsSwitch;
    }

    public void setJsSwitch(Boolean jsSwitch) {
        this.jsSwitch = jsSwitch;
    }

    public String getCronTsgzCollectSlow() {
        return cronTsgzCollectSlow;
    }

    public void setCronTsgzCollectSlow(String cronTsgzCollectSlow) {
        this.cronTsgzCollectSlow = cronTsgzCollectSlow;
    }

    public String getCronTsgzCollectFast() {
        return cronTsgzCollectFast;
    }

    public void setCronTsgzCollectFast(String cronTsgzCollectFast) {
        this.cronTsgzCollectFast = cronTsgzCollectFast;
    }

    public String getTsgzA() {
        return tsgzA;
    }

    public void setTsgzA(String tsgzA) {
        this.tsgzA = tsgzA;
    }

    public String getTsgzB() {
        return tsgzB;
    }

    public void setTsgzB(String tsgzB) {
        this.tsgzB = tsgzB;
    }

    public String getTsgzD() {
        return tsgzD;
    }

    public void setTsgzD(String tsgzD) {
        this.tsgzD = tsgzD;
    }

    public String getTsgzE() {
        return tsgzE;
    }

    public void setTsgzE(String tsgzE) {
        this.tsgzE = tsgzE;
    }

    public String getTsgzF() {
        return tsgzF;
    }

    public void setTsgzF(String tsgzF) {
        this.tsgzF = tsgzF;
    }

    public String getTsgzChildA() {
        return tsgzChildA;
    }

    public void setTsgzChildA(String tsgzChildA) {
        this.tsgzChildA = tsgzChildA;
    }

    public String getTsgzChildB() {
        return tsgzChildB;
    }

    public void setTsgzChildB(String tsgzChildB) {
        this.tsgzChildB = tsgzChildB;
    }

    public String getTsgzChildD() {
        return tsgzChildD;
    }

    public void setTsgzChildD(String tsgzChildD) {
        this.tsgzChildD = tsgzChildD;
    }

    public String getTsgzChildE() {
        return tsgzChildE;
    }

    public void setTsgzChildE(String tsgzChildE) {
        this.tsgzChildE = tsgzChildE;
    }

    public String getTsgzChildF() {
        return tsgzChildF;
    }

    public void setTsgzChildF(String tsgzChildF) {
        this.tsgzChildF = tsgzChildF;
    }

    public String getTsgzOpenDirectSwjg() {
        return tsgzOpenDirectSwjg;
    }

    public void setTsgzOpenDirectSwjg(String tsgzOpenDirectSwjg) {
        this.tsgzOpenDirectSwjg = tsgzOpenDirectSwjg;
    }

    public String getTsgzOpenSwjgDmSet() {
        return tsgzOpenSwjgDmSet;
    }

    public void setTsgzOpenSwjgDmSet(String tsgzOpenSwjgDmSet) {
        this.tsgzOpenSwjgDmSet = tsgzOpenSwjgDmSet;
    }

    public int getTsgzYear() {
        return tsgzYear;
    }

    public void setTsgzYear(int tsgzYear) {
        this.tsgzYear = tsgzYear;
    }

    public int getAjxxAttachMaxSizeMb() {
        return ajxxAttachMaxSizeMb;
    }

    public void setAjxxAttachMaxSizeMb(int ajxxAttachMaxSizeMb) {
        this.ajxxAttachMaxSizeMb = ajxxAttachMaxSizeMb;
    }

    public String getAjxxAttachAllowExt() {
        return ajxxAttachAllowExt;
    }

    public void setAjxxAttachAllowExt(String ajxxAttachAllowExt) {
        this.ajxxAttachAllowExt = ajxxAttachAllowExt;
    }

    public int getAjxxExtractLookbackDays() {
        return ajxxExtractLookbackDays;
    }

    public void setAjxxExtractLookbackDays(int ajxxExtractLookbackDays) {
        this.ajxxExtractLookbackDays = ajxxExtractLookbackDays;
    }
}
