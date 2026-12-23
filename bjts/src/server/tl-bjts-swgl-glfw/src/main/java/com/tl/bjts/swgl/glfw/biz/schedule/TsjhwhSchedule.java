package com.tl.bjts.swgl.glfw.biz.schedule;

import com.tl.bjts.swgl.glfw.conf.AppProperties;
import com.tl.bjts.swgl.glfw.conf.MyAppConfig;
import com.tl.bjts.swgl.glfw.service.impl.ZbPlanService;
import com.tl.bjts.swgl.glfw.utils.SnippetUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * 退税计划维护
 *  调用tl_admin用户下的函数，生成ZB_TSJHZX_HZB表
 * 作者：李坤
 * 时间：2020-12-10
 */
@Component
public class TsjhwhSchedule {
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    ZbPlanService zbPlanService;

    @Autowired
    AppProperties appProperties;

    /**
     * 退税计划维护-初始化汇总表数据
     * 每月初1号-凌晨5点
     */
    @Scheduled(cron = "0 0 5 1 * ?")
    public void tsjhwhInitHzb() {
        if(!MyAppConfig.isTaskClosed) {
            Long startTime = System.currentTimeMillis();
            logger.info("退税计划维护调用oracle函数(FUNC_ZB_TSJHZX_HZB_INIT)：开始处理！");
            try {
                zbPlanService.initZbTsjhHzb();
            } catch (Exception e) {
                logger.error("退税计划维护调用oracle函数(FUNC_ZB_TSJHZX_HZB_INIT)出错:{}", e);
            }finally {
                Long endTime = System.currentTimeMillis();
                logger.info("退税计划维护调用oracle函数(FUNC_ZB_TSJHZX_HZB_INIT)结束，共耗时【" + SnippetUtils.formattime(endTime - startTime) + "】");
            }
        }
    }

    /**
     * 退税计划维护-初始化汇总表数据
     * (用于执行自定义定时任务-需要重启服务)
     */
    @Scheduled(cron="${app.tsjhwhTimelySchedule}")
    public void tsjhwhInitHzbAnytime() {
        if(!MyAppConfig.isTaskClosed) {
            if (appProperties.getTsjhwhTimelyOpen().equals("Y")) {
                Long startTime = System.currentTimeMillis();
                logger.info("退税计划维护调用oracle函数(FUNC_ZB_TSJHZX_HZB_INIT)：开始处理！");
                try {
                    zbPlanService.initZbTsjhHzb();
                } catch (Exception e) {
                    logger.error("退税计划维护调用oracle函数(FUNC_ZB_TSJHZX_HZB_INIT)出错:{}", e);
                }finally {
                    Long endTime = System.currentTimeMillis();
                    logger.info("退税计划维护调用oracle函数(FUNC_ZB_TSJHZX_HZB_INIT)结束，共耗时【" + SnippetUtils.formattime(endTime - startTime) + "】");
                }
            }
        }
    }
}
