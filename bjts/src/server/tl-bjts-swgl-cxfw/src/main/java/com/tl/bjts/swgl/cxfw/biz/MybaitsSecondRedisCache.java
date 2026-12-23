package com.tl.bjts.swgl.cxfw.biz;

import com.tl.bjts.swgl.general.service.TPBeanFactory;
import org.apache.ibatis.cache.Cache;
import org.springframework.data.redis.core.RedisTemplate;


import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-10
 * 描述：     redis 二级缓存
 */
public class MybaitsSecondRedisCache implements Cache{

    private final  String cacheKey="cxfw-reddis";
    private RedisTemplate redisTemplate;
    private long globExpire = 3600L;
    private  String id;
    // 读写锁
    private final ReadWriteLock readWriteLock = new ReentrantReadWriteLock(true);

    public MybaitsSecondRedisCache(final String id) {
        if (id == null) {
            throw new IllegalArgumentException("Cache instances require an ID");
        }
        this.id = id;
    }

    private boolean isCache(Object o){
        String str=o.toString();
         return str.contains("_Stat");

    }


    @Override
    public String getId() {
        return id;
    }
    @Override
    public void putObject(Object o, Object o1) {
        if (redisTemplate==null){
            this.redisTemplate=(RedisTemplate) TPBeanFactory.getApplicationContext().getBean("redisTemplate");
        }
        if (isCache(o)){
            this.redisTemplate.boundValueOps(this.getCacheKey(o)).set(o1);
            this.redisTemplate.boundValueOps(this.getCacheKey(o)).expire(this.globExpire, TimeUnit.SECONDS);
        }

    }
    @Override
    public Object getObject(Object o) {
        if (redisTemplate==null){
            this.redisTemplate=(RedisTemplate) TPBeanFactory.getApplicationContext().getBean("redisTemplate");
        }
        return this.redisTemplate.boundValueOps(this.getCacheKey(o)).get();
    }

    @Override
    public Object removeObject(Object o) {
        if (redisTemplate==null){
            this.redisTemplate=(RedisTemplate) TPBeanFactory.getApplicationContext().getBean("redisTemplate");
        }
              this.redisTemplate.delete(o.toString());
        return o;
    }

    @Override
    public void clear() {
        if (redisTemplate==null){
            this.redisTemplate=(RedisTemplate) TPBeanFactory.getApplicationContext().getBean("redisTemplate");
        }
        this.redisTemplate.delete(this.keys());
    }

    public Set keys() {
        if (redisTemplate==null){
            this.redisTemplate=(RedisTemplate) TPBeanFactory.getApplicationContext().getBean("redisTemplate");
        }
        return this.redisTemplate.keys(this.getCacheKey("*"));
    }

    @Override
    public int getSize() {
        return keys().size();
    }

    @Override
    public ReadWriteLock getReadWriteLock() {
        return readWriteLock;
    }
    private Object getCacheKey(Object k) {
        return   cacheKey+":"+k;
    }

    public long getGlobExpire() {
        return this.globExpire;
    }
    public void setGlobExpire(long globExpire) {
        this.globExpire = globExpire;
    }


}
