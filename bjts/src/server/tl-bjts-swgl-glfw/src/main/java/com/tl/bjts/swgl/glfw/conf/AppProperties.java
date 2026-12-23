package com.tl.bjts.swgl.glfw.conf;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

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

    private String singUrl;

    private String singPngUrl;

    private String trainPngUrl;

    private int sleep = 3;  //休眠时间（秒）

    private int maxTqcs = 5; //消息任务最大提取次数

    private String limit = "5"; //每次提取的记录数

    private String  urlBase="/glfw/static/";

    private String fileDir; // 下载文件地址

    private Long ExportDataSize;//支持导出excel最大的记录数

    private String flglpdSwjgdm; //分类管理评定指标扫描企业，支持传入特定的税务机关代码，如果不存在值，则扫描所有的企业
    private String flglpdTimelyOpen; //分类管理评定指标扫描企业定时任务，随时打开开关标志
    private String flglpdTimelySchedule; //分类管理评定指标及时的定时扫描规则

    private String tszbcsTimelyOpen; //退税指标测算统计局端数据，随时打开开关标志
    private String tszbcsTimelySchedule; //退税指标测算及时的定时扫描规则

    private String tsjhwhTimelyOpen; //退税计划维护-初始化汇总表数据,随时打开开关标志
    private String tsjhwhTimelySchedule; //退税计划维护-初始化汇总表数据,

    private Boolean jsSwitch = true; // 是否启用金三数据库查询（非省局环境，设置为false）

    public String getUrlBase() {
        return urlBase;
    }

    public void setUrlBase(String urlBase) {
        this.urlBase = urlBase;
    }

    public String getFileDir() {
        return fileDir;
    }

    public void setFileDir(String fileDir) {
        this.fileDir = fileDir;
    }

    public String getSingUrl() {
        return singUrl;
    }

    public void setSingUrl(String singUrl) {
        this.singUrl = singUrl;
    }

    public String getSingPngUrl() {
        return singPngUrl;
    }

    public void setSingPngUrl(String singPngUrl) {
        this.singPngUrl = singPngUrl;
    }

    public String getTrainPngUrl() {
        return trainPngUrl;
    }

    public void setTrainPngUrl(String trainPngUrl) {
        this.trainPngUrl = trainPngUrl;
    }

    public int getSleep() {
        return sleep;
    }

    public void setSleep(int sleep) {
        this.sleep = sleep;
    }

    public int getMaxTqcs() {
        return maxTqcs;
    }

    public void setMaxTqcs(int maxTqcs) {
        this.maxTqcs = maxTqcs;
    }

    public String getLimit() {
        return limit;
    }

    public void setLimit(String limit) {
        this.limit = limit;
    }

    public Long getExportDataSize() {
        return ExportDataSize;
    }

    public void setExportDataSize(Long exportDataSize) {
        ExportDataSize = exportDataSize;
    }

    public String getFlglpdSwjgdm() {
        return flglpdSwjgdm;
    }

    public void setFlglpdSwjgdm(String flglpdSwjgdm) {
        this.flglpdSwjgdm = flglpdSwjgdm;
    }

    public String getFlglpdTimelyOpen() {
        return flglpdTimelyOpen;
    }

    public void setFlglpdTimelyOpen(String flglpdTimelyOpen) {
        this.flglpdTimelyOpen = flglpdTimelyOpen;
    }

    public String getFlglpdTimelySchedule() {
        return flglpdTimelySchedule;
    }

    public void setFlglpdTimelySchedule(String flglpdTimelySchedule) {
        this.flglpdTimelySchedule = flglpdTimelySchedule;
    }

    public String getTszbcsTimelyOpen() {
        return tszbcsTimelyOpen;
    }

    public void setTszbcsTimelyOpen(String tszbcsTimelyOpen) {
        this.tszbcsTimelyOpen = tszbcsTimelyOpen;
    }

    public String getTszbcsTimelySchedule() {
        return tszbcsTimelySchedule;
    }

    public void setTszbcsTimelySchedule(String tszbcsTimelySchedule) {
        this.tszbcsTimelySchedule = tszbcsTimelySchedule;
    }

    public String getTsjhwhTimelyOpen() {
        return tsjhwhTimelyOpen;
    }

    public void setTsjhwhTimelyOpen(String tsjhwhTimelyOpen) {
        this.tsjhwhTimelyOpen = tsjhwhTimelyOpen;
    }

    public String getTsjhwhTimelySchedule() {
        return tsjhwhTimelySchedule;
    }

    public void setTsjhwhTimelySchedule(String tsjhwhTimelySchedule) {
        this.tsjhwhTimelySchedule = tsjhwhTimelySchedule;
    }

    public Boolean getJsSwitch() {
        return jsSwitch;
    }

    public void setJsSwitch(Boolean jsSwitch) {
        this.jsSwitch = jsSwitch;
    }
}
