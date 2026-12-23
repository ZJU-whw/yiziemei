package com.tl.bjts.swgl.cxfw.redis;


import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import org.apache.commons.lang3.StringUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/**
 * @描述: redis锁拦截器实现
 * @作者: likun
 * @时间: 2021/12/7 10:11
 */
@Aspect
@Component
public class RedisLockAspect {
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    private static final Integer MAX_RETRY_COUNT = 3;  // 最大重试次数
    private static final String LOCK_PRE_FIX="lockPreFix";
    private static final String LOCK_KEY = "lockKey";
    private static final String TIME_OUT = "timeOut";
    private static final int PROTECT_TIME = 2 << 11;//4096

    @Autowired
    private CommonRedistHelper commonRedistHelper;

    @Pointcut("@annotation(com.tl.bjts.swgl.cxfw.redis.RedisLock)")
    public void redisLockAspect(){}

    @Around("redisLockAspect()")
    public void lockAroundAction(ProceedingJoinPoint proceeding) throws Exception{
        //获取注解中的参数
        Map<String,Object> annotationArgs = this.getAnnotationArgs(proceeding);
        if (annotationArgs == null || annotationArgs.isEmpty()){
            throw new BusinessException("RedisLock,获取注解中的参数为空");
        }

        String lockPrefix = (String)annotationArgs.get(LOCK_PRE_FIX);
        String key = (String)annotationArgs.get(LOCK_KEY);
        if (StringUtils.isEmpty(lockPrefix)|| StringUtils.isEmpty(key)){
            throw new BusinessException("RedisLock,锁前缀，锁名未设置");
        }

        //获取redis锁
        Long currentTimeMillis = CommonService.getCurrentTimeMillisMysql(); // 以数据库时间为准
        Boolean flag = this.getLock(annotationArgs, 0,currentTimeMillis);
        if (flag) {
            logger.info("定时任务-{}成功锁定执行{}-{}任务", CommonService.getLocalhostIp(),lockPrefix,key);
            try {
                proceeding.proceed();
                Thread.sleep(PROTECT_TIME);
            } catch (Throwable throwable) {
                logger.error("定时任务-执行{}-{}任务发生异常",lockPrefix,key,throwable);
                throw new BusinessException("定时任务-执行"+ lockPrefix + "-" + key + "任务发生异常");
            } finally {
                // 删除锁
                this.delLock(annotationArgs);
            }
        } else {
            logger.info("定时任务-其他服务正在执行{}-{}的任务,本地{}轮空",lockPrefix,key,CommonService.getLocalhostIp());
        }
    }

    /**
     * 获取锁
     * @param annotationArgs  redis锁注解中参数
     * @param count 重试获取锁的次数
     * @param currentTimeMillis 系统当前时间
     * @return
     */
    private boolean getLock(Map<String,Object> annotationArgs,int count,long currentTimeMillis){
        String lockPrefix = (String)annotationArgs.get(LOCK_PRE_FIX);
        String key = (String)annotationArgs.get(LOCK_KEY);
        long expire = (long)annotationArgs.get(TIME_OUT);

        if(commonRedistHelper.setNx(lockPrefix,key,expire,currentTimeMillis)){
            return true;
        }else{
            //如果当前时间与锁的时间差，大于超时时间+保护时间，则强制删除锁（防止死锁）
            long createTimeMillis = commonRedistHelper.getLockValue(lockPrefix,key);
            if ((currentTimeMillis - createTimeMillis) > (expire*1000 + PROTECT_TIME)){
                count++;
                if(count > MAX_RETRY_COUNT){
                    return false;
                }
                commonRedistHelper.delete(lockPrefix,key);
                getLock(annotationArgs,count,createTimeMillis);
            }
            return false;
        }

    }

    /**
     * 删除锁
     * @param annotationArgs redis锁注解中参数
     */
    private void delLock(Map<String,Object> annotationArgs) {
        String lockPrefix=(String)annotationArgs.get(LOCK_PRE_FIX);
        String key=(String)annotationArgs.get(LOCK_KEY);
        commonRedistHelper.delete(lockPrefix,key);
    }
    /**
     * 获取锁参数
     * @param proceeding
     * @return
     */
    private Map<String, Object> getAnnotationArgs(ProceedingJoinPoint proceeding) {
        Class target = proceeding.getTarget().getClass();
        Method[] methods = target.getMethods();
        String methodName = proceeding.getSignature().getName();
        for (Method method : methods) {
            if (method.getName().equals(methodName)) {
                Map<String, Object> result = new HashMap<String,Object>();
                RedisLock redisLock = method.getAnnotation(RedisLock.class);
                result.put(LOCK_PRE_FIX, redisLock.lockPrefix());
                result.put(LOCK_KEY, redisLock.lockKey());
                result.put(TIME_OUT, redisLock.timeUnit().toSeconds(redisLock.timeOut()));
                return result;
            }
        }
        return null;
    }

}
