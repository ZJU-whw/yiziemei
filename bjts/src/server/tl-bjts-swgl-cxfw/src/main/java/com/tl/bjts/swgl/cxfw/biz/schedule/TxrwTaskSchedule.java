package com.tl.bjts.swgl.cxfw.biz.schedule;


import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.redis.RedisLock;
import com.tl.bjts.swgl.cxfw.service.impl.ZbrwService;
import com.tl.common.ext.utils.TlDateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/**
 * @描述:提醒服务定时任务
 *
 * @作者: mmf
 * @时间: 2022/05/17
 */
//@Component
public class TxrwTaskSchedule {
    private Logger logger = LoggerFactory.getLogger(this.getClass());


    @Autowired
    ZbrwService zbrwService;

    @Autowired
    AppProperties appProperties;


    @Scheduled(cron="0 0 9,14 * * ?")
    //@Scheduled(cron="0 0/2 * * * ? ")
    @RedisLock(lockPrefix = "bjts.jszbrwtx.task",lockKey = "generate",timeOut = 1,timeUnit = TimeUnit.HOURS)
    public void fetchTaskGenerate() {

        logger.info("开始处理金三在办任务提醒短信生成服务：");

        if(isWeekendToday()){
            return;
        }

        try {

            zbrwService.processZbrwtxTask();

            logger.info("在办任务执行完成");

        } catch (Exception e) {

            logger.error("在办任务执行失败：",e);
        }


        logger.info("开始处理函调任务提醒短信生成服务：");

        try {

            zbrwService.processHdrwtxTask();

            logger.info("函调任务执行完成");

        } catch (Exception e) {

            logger.error("函调任务执行失败：",e);
        }

    }

    private boolean isWeekendToday(){

        Calendar cal = Calendar.getInstance();

        int week = cal.get(Calendar.DAY_OF_WEEK) - 1;

        String weekJobs = appProperties.getWeekJobs();

        String formatDay = TlDateUtils.format(new Date(), "yyyyMMdd");

        if ((week == 0 || week == 6) && !weekJobs.contains(formatDay)) {//0为周日，6为周六

            return true;
        }else {
            return false;
        }

    }

}
