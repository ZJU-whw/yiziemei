package com.tl.bjts.swgl.cxfw.conf;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

/**
 * 说明：业务员备案管理（一期）企业端 RPC 参数配置（nacos 可动态调整）
 * 作者：Mamf
 * 日期：2026-11-10
 */
@Component
@ConfigurationProperties(prefix = "ywly.rpc")
@RefreshScope
public class YwlyRpcProperties {

    /**
     * 批量入参单次上限
     */
    private int batchMaxSize = 100;

    /**
     * 分页查询单页上限
     */
    private int pageMaxSize = 500;

    /**
     * 幂等配置
     */
    private final Idempotent idempotent = new Idempotent();

    public int getBatchMaxSize() {
        return batchMaxSize;
    }

    public void setBatchMaxSize(int batchMaxSize) {
        this.batchMaxSize = batchMaxSize;
    }

    public int getPageMaxSize() {
        return pageMaxSize;
    }

    public void setPageMaxSize(int pageMaxSize) {
        this.pageMaxSize = pageMaxSize;
    }

    public Idempotent getIdempotent() {
        return idempotent;
    }

    /**
     * 幂等相关配置
     */
    public static class Idempotent {

        /**
         * 幂等窗口秒数：仅用于拦截"重复提交同一请求"，超过窗口的同一 bizId 视为一次新调用
         */
        private int ttlSeconds = 5;

        public int getTtlSeconds() {
            return ttlSeconds;
        }

        public void setTtlSeconds(int ttlSeconds) {
            this.ttlSeconds = ttlSeconds;
        }
    }
}
