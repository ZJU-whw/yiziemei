package com.tl.bjts.swgl.cxfw.biz.schedule;

import java.util.concurrent.TimeUnit;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.tl.bjts.swgl.cxfw.redis.RedisLock;
import com.tl.bjts.swgl.cxfw.service.ywry.YwryDaStatService;
import com.tl.bjts.swgl.cxfw.service.ywry.YwryFxmkService;

/**
 * 说明：业务员档案统计刷新定时任务
 * 说明：关联企业信息为外部同步数据，变更时机本系统不可感知，需周期重算兜底
 * 说明：同批次先执行风险名库期满自动退出（FXZT 1→4），再全量刷新档案统计，二者口径一致
 * 作者：Mamf
 * 日期：2026-11-11
 */
@Component
public class YwryDaStatSchedule {

    private static final Logger LOGGER = LoggerFactory.getLogger(YwryDaStatSchedule.class);

    @Resource
    private YwryDaStatService ywryDaStatService;

    @Resource
    private YwryFxmkService ywryFxmkService;

    @Async
    @Scheduled(cron = "0 5 0 * * ?")
    //@Scheduled(cron="0 0/5 * * * ? ")
    @RedisLock(lockPrefix = "cxfw.ywry", lockKey = "ywryDaStat", timeOut = 2, timeUnit = TimeUnit.HOURS)
    public void ywryDaStatTask() {
        LOGGER.info("业务员档案统计刷新任务【启动】");
        try {
            int expired = ywryFxmkService.expireAndRefresh();
            LOGGER.info("风险名库期满自动退出【结束】，本次过期记录数={}", expired);
            int total = ywryDaStatService.refreshAll();
            LOGGER.info("业务员档案统计刷新任务【结束】，本次刷新业务员数={}", total);
        } catch (Exception e) {
            LOGGER.error("业务员档案统计刷新任务【发生异常】", e);
        }
    }
}
