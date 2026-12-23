package com.tl.bjts.swgl.cxfw.conf;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

/**
 * @description 便捷退税系统接口配置类
 * @author: auto-generated
 * @date: 2026-04-20
 **/
@Component
@ConfigurationProperties(prefix = "bizjy")
@RefreshScope
public class BizjyProperties {

    private String appId="TZAPI";

    /**
     * 接口访问地址
     */
    private String interfaceUrl="http://80.16.10.5/";

    /**
     * API Key认证密钥
     */
    private String apiKey="dv_B6UKqmU7GKhsCxYsRDHxL84JRwy1JLEJEA8Fs6wLAvw";

    /**
     * 请求超时时间(毫秒)
     */
    private Integer timeout = 60000;

    /**
     * 触发重新智审间隔分钟数
     */
    private Integer syncTimeout = 30;

    /**
     * 是否启用Mock模式（用于测试环境，不调用真实接口）
     */
    private Boolean mockEnabled = Boolean.FALSE;

    /**
     * Mock模式下的作业状态：pending、running、completed
     */
    private String mockJobStatus = "completed";

    public Boolean getMockEnabled() {
        return mockEnabled;
    }

    public void setMockEnabled(Boolean mockEnabled) {
        this.mockEnabled = mockEnabled;
    }

    public String getMockJobStatus() {
        return mockJobStatus;
    }

    public void setMockJobStatus(String mockJobStatus) {
        this.mockJobStatus = mockJobStatus;
    }

    public Integer getSyncTimeout() {
        return this.syncTimeout;

    }

    public void setSyncTimeout(Integer syncTimeout) {
        this.syncTimeout = syncTimeout;
    }

    public String getAppId() {
        return this.appId;

    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public String getInterfaceUrl() {
        return interfaceUrl;
    }

    public void setInterfaceUrl(String interfaceUrl) {
        this.interfaceUrl = interfaceUrl;
    }

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public Integer getTimeout() {
        return timeout;
    }

    public void setTimeout(Integer timeout) {
        this.timeout = timeout;
    }
}
