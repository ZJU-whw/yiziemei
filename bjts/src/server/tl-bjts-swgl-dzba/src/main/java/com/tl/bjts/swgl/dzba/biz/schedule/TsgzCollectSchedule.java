package com.tl.bjts.swgl.dzba.biz.schedule;

import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.conf.MyAppConfig;
import com.tl.bjts.swgl.dzba.service.ITsgzService;
import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

/**
 * @描述:  态势感知抽取数据定时服务
 * @作者: likun
 * @时间: 2021/6/28 18:33
 */
@Component
public class TsgzCollectSchedule {
    private final Logger logger = LoggerFactory.getLogger(TsgzCollectSchedule.class);

    @Autowired
    ITsgzService tsgzService;
    @Autowired
    private AppProperties appProperties;

    /**
     * 定时抽取态势感知需要的数据服务(低频次)
     * 定时周期配置在nacos中
     */
    @Scheduled(cron="${app.cornTsgzCollectSlow}")
    public void tsgzCollectSlow() {
        /**
         *  启用态势感知服务
         */
        if (Objects.equals(TlConstUtil.WHETHER_YES, appProperties.getTsgzOpen())) {
            if(!MyAppConfig.isTaskClosed){
                logger.info("态势感知抽取数据定时服务开始【低频次】");
                try {
                    tsgzService.collectData(TlConstUtil.TSGZ_SCHEDULE_SLOW);
                } catch (Exception e) {
                    String retMessage = e.getMessage();
                    if(retMessage == null && e instanceof InvocationTargetException){
                        retMessage = ((InvocationTargetException) e).getTargetException().getMessage();
                    }
                    logger.error("态势感知抽取数据定时服务出错【低频次】：{}", retMessage);
                }finally {
                    logger.info("态势感知抽取数据定时服务结束【低频次】");
                }
            }
        }
    }

    /**
     * 定时抽取态势感知需要的数据服务(高频次)
     * 定时周期配置在nacos中
     */
    @Scheduled(cron="${app.cornTsgzCollectFast}")
    public void tsgzCollectFast() {
        /**
         *  启用态势感知服务
         */
        if (Objects.equals(TlConstUtil.WHETHER_YES, appProperties.getTsgzOpen())) {
            if(!MyAppConfig.isTaskClosed){
                logger.info("态势感知抽取数据定时服务开始【高频次】");
                try {
                    tsgzService.collectData(TlConstUtil.TSGZ_SCHEDULE_FAST);
                } catch (Exception e) {
                    String retMessage = e.getMessage();
                    if(retMessage == null && e instanceof InvocationTargetException){
                        retMessage = ((InvocationTargetException) e).getTargetException().getMessage();
                    }
                    logger.error("态势感知抽取数据定时服务出错【高频次】：{}", retMessage);
                }finally {
                    logger.info("态势感知抽取数据定时服务结束【高频次】");
                }
            }
        }
    }
}
