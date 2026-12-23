package com.tl.bjts.swgl.cxfw.redis;

import com.tl.bjts.swgl.cxfw.conf.YwlyRpcProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

/**
 * 说明：企业端 RPC 幂等控制（Redis 缓存）
 * 说明：幂等键 = bizCode + bizId；写操作首次执行后缓存响应，窗口内重复请求直接返回首次结果
 * 作者：Mamf
 * 日期：2026-11-10
 */
@Component
public class IdempotentHelper {

    private static final Logger LOGGER = LoggerFactory.getLogger(IdempotentHelper.class);

    /**
     * 幂等缓存 key 前缀
     */
    private static final String KEY_PREFIX = "RPC:IDEMPOTENT:";

    @Autowired
    private RedisTemplate redisTemplate;

    @Autowired
    private YwlyRpcProperties rpcProperties;

    /**
     * 读取首次执行结果，未命中返回 null
     */
    public String get(String bizCode, String bizId) {
        try {
            Object value = redisTemplate.opsForValue().get(buildKey(bizCode, bizId));
            return value == null ? null : String.valueOf(value);
        } catch (Exception e) {
            // 幂等是保护措施，Redis 异常不应阻断正常业务，本次不做重复拦截
            LOGGER.warn("【企业端RPC】读取幂等缓存异常，本次不做重复拦截", e);
            return null;
        }
    }

    /**
     * 写入首次执行结果
     */
    public void set(String bizCode, String bizId, String result) {
        try {
            int ttl = rpcProperties.getIdempotent().getTtlSeconds();
            redisTemplate.opsForValue().set(buildKey(bizCode, bizId), result, ttl, TimeUnit.SECONDS);
        } catch (Exception e) {
            LOGGER.warn("【企业端RPC】写入幂等缓存异常", e);
        }
    }

    /**
     * 清除幂等缓存（仅在业务执行失败时调用）
     */
    public void delete(String bizCode, String bizId) {
        try {
            redisTemplate.delete(buildKey(bizCode, bizId));
        } catch (Exception e) {
            LOGGER.warn("【企业端RPC】清除幂等缓存异常", e);
        }
    }

    private String buildKey(String bizCode, String bizId) {
        return KEY_PREFIX + bizCode + ":" + bizId;
    }
}
