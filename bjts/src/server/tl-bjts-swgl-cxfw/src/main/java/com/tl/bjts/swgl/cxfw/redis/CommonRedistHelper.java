package com.tl.bjts.swgl.cxfw.redis;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

/**
 * @描述: redis服务类
 * @作者: likun
 * @时间: 2021/12/7 10:13
 */
@Component
public class CommonRedistHelper {
    @Autowired
    RedisTemplate redisTemplate;

    /**
     * 添加分布式锁
     * @param track  锁前缀
     * @param sector 锁名
     * @param timeout 超时时间
     * @param currentTimeMillis 系统当前时间戳
     * @return  true:成功获取到  false:没有获取到
     */
    public boolean setNx(String track,String sector,long timeout,long currentTimeMillis){
        ValueOperations valueOperations = redisTemplate.opsForValue();
        /**
         * 判断redis中是否存在key=track+sector的值，如果不存在，则生成分布式锁，返回true,存在返回false
         */
        Boolean flag = valueOperations.setIfAbsent(track+sector,currentTimeMillis);
        if (flag){
            valueOperations.set(track+sector,getLockValue(track,sector),timeout, TimeUnit.SECONDS);
        }
        return flag;
    }
    /**
     * 删除锁
     */
    public void delete(String track,String sector){
        redisTemplate.delete(track + sector);
    }

    /**
     * 查询锁
     * @return 写锁时间
     */
    public long getLockValue(String track, String sector) {
        ValueOperations valueOperations = redisTemplate.opsForValue();
        long createTime = (long) valueOperations.get(track + sector);
        return createTime;
    }
}
