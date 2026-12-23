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
        prefix = "dzka"
)
@RefreshScope
public class DzkaProperties {

    private String interfaceUrl = "http://10.104.152.111:58080/gateway/send";
    private String appid = "TAXZJ000";
    private String appKey = "bZI3?7sYD?i%vZMvtaWWSn*jxn9#PAn*@2skJK@3";

    private Integer pushSize = 1000;

    private Integer pageSize = 1000;

    private String fetchEndDay;

    private String firstFetchDjxh = "0";

    public String getFetchEndDay() {
        return this.fetchEndDay;

    }

    public void setFetchEndDay(String fetchEndDay) {
        this.fetchEndDay = fetchEndDay;
    }

    public String getFirstFetchDjxh() {
        return this.firstFetchDjxh;

    }

    public void setFirstFetchDjxh(String firstFetchDjxh) {
        this.firstFetchDjxh = firstFetchDjxh;
    }

    public Integer getPageSize() {
        return this.pageSize;

    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getPushSize() {
        return this.pushSize;

    }

    public void setPushSize(Integer pushSize) {
        this.pushSize = pushSize;
    }

    public String getAppKey() {
        return this.appKey;

    }

    public void setAppKey(String appKey) {
        this.appKey = appKey;
    }

    public String getAppid() {
        return this.appid;

    }

    public void setAppid(String appid) {
        this.appid = appid;
    }

    public String getInterfaceUrl() {
        return this.interfaceUrl;

    }

    public void setInterfaceUrl(String interfaceUrl) {
        this.interfaceUrl = interfaceUrl;
    }
}
