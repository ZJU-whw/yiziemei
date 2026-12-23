package com.tl.bjts.fetch.data.biz.schedule;

import com.tl.bjts.fetch.data.conf.MyAppConfig;
import com.tl.bjts.fetch.data.service.jljghx.JljgHxExecutor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.lang.reflect.InvocationTargetException;
import java.util.Calendar;

/**
 * @描述:生产进料加工核销业务
 * 1、处理“反馈申请”获取核销的报关单数据
 * 2、生成核销表
 * @作者: likun
 * @时间: 2020/12/3 9:32
 */
@Component
public class JljgHxSchedule {
    private Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    JljgHxExecutor jljgHxExecutor;

    /**
     * 定时周期配置在nacos中
     */
    @Scheduled(cron="${app.cornScJljgHx}")
    public void jljgHxScheduled() {
        if(!MyAppConfig.isTaskClosed) {
            logger.info("生产进料加工核销业务反馈申请、生成核销表、下载历史申报数据服务开始");
            try {
                jljgHxExecutor.execute();
            } catch (Exception e) {
                String retMessage = e.getMessage();
                if(retMessage == null && e instanceof InvocationTargetException){
                    retMessage = ((InvocationTargetException) e).getTargetException().getMessage();
                }
                logger.error("生产进料加工核销业务反馈申请、生成核销表、下载历史申报数据服务出错-{}", e);
            }finally {
                logger.info("生产进料加工核销业务反馈申请、生成核销表、下载历史申报数据服务结束");
            }
        }
    }
}
