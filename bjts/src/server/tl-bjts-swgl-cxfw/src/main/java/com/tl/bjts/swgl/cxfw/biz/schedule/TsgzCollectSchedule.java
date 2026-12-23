package com.tl.bjts.swgl.cxfw.biz.schedule;

import com.tl.bjts.swgl.cxfw.redis.RedisLock;
import com.tl.bjts.swgl.cxfw.service.TsgzService;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

import static com.tl.bjts.swgl.cxfw.utils.TlConst.TSGZ_SCHEDULE_FAST;
import static com.tl.bjts.swgl.cxfw.utils.TlConst.TSGZ_SCHEDULE_SLOW;

/**
 * @Author whg
 * @create 2023/6/6 10:05
 * @description：出口退（免）税综合信息态势感知平台 数据收集任务
 */
@Component
public class TsgzCollectSchedule {

    private static final Logger logger = LoggerFactory.getLogger(TsgzCollectSchedule.class);

    @Autowired
    private TsgzService tsgzService;

    /**
     * 定时收集态势感知平台数据信息（低频次）
     */
    //@Scheduled(cron = "0 0/4 * * * ?")
    @Scheduled(cron = "${app.cronTsgzCollectSlow}")
    @RedisLock(lockPrefix = "bjts.swgl.cxfw",lockKey = "tsgzCollectSlow",timeOut = 23,timeUnit = TimeUnit.HOURS)
    @Async
    public void tsgzCollectSlow(){
        long startTime = System.currentTimeMillis();
        logger.info("态势感知抽取数据定时服务开始【低频次】");
        try{
            tsgzService.collectData(TSGZ_SCHEDULE_SLOW);
        }catch (Exception e){
            logger.error("态势感知抽取数据定时服务出错【低频次】：{}", e.getMessage(),e);
        }finally {
            long execTime = (System.currentTimeMillis() - startTime)/1000;
            logger.info("态势感知抽取数据定时服务结束【低频次】，耗时" + execTime + "秒");
        }
    }

    /**
     * 定时收集态势感知平台数据信息（高频次）
     */
    //@Scheduled(cron = "0 0/2 * * * ?")
    @Async
    @Scheduled(cron = "${app.cronTsgzCollectFast}")
    @RedisLock(lockPrefix = "bjts.swgl.cxfw",lockKey = "tsgzCollectFast",timeOut = 23,timeUnit = TimeUnit.HOURS)
    public void tsgzCollectFast(){
        long startTime = System.currentTimeMillis();
        logger.info("态势感知抽取数据定时服务开始【高频次】");
        try{
            tsgzService.collectData(TSGZ_SCHEDULE_FAST);
        }catch (Exception e){
            logger.error("态势感知抽取数据定时服务出错【高频次】：{}", e.getMessage(),e);
        }finally {
            long execTime = (System.currentTimeMillis() - startTime)/1000;
            logger.info("态势感知抽取数据定时服务结束【高频次】，耗时" + execTime + "秒");
        }
    }
}
