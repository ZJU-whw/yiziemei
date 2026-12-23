package com.tl.bjts.swgl.dzba.biz.schedule;

import com.tl.bjts.swgl.dzba.conf.MyAppConfig;
import com.tl.bjts.swgl.dzba.service.ITaskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.lang.reflect.InvocationTargetException;

/**
 * @描述:  定时清除线程池任务并备份到历史表中
 * @作者: likun
 * @时间: 2021/6/6 13:45
 */
@Component
public class ClearTaskSchedule {
    private Logger logger = LoggerFactory.getLogger(ClearTaskSchedule.class);
    @Autowired
    ITaskService taskService;

    /**
     * 定时清除线程池任务
     * 定时周期配置在nacos中
     */
    @Scheduled(cron="${app.cornClearTask}")
    public void clearTask() {
        if(!MyAppConfig.isTaskClosed){
            logger.info("定时清除线程池任务服务开始");
            try {
                taskService.taskClear();
            } catch (Exception e) {
                logger.error("定时清除线程池任务服务出错：{}", e);
            }finally {
                logger.info("定时清除线程池任务服务结束");
            }
        }
    }
}
