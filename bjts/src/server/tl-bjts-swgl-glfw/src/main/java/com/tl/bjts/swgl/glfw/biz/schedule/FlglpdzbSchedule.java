package com.tl.bjts.swgl.glfw.biz.schedule;

import com.tl.bjts.swgl.glfw.conf.AppProperties;
import com.tl.bjts.swgl.glfw.conf.MyAppConfig;
import com.tl.bjts.swgl.glfw.service.FlglpdzbService;
import com.tl.bjts.swgl.glfw.utils.SnippetUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.util.Calendar;

/**
 * 说明：分类管理评定指标定时任务（每个月底进行扫描）
 * 1、月底扫描审核系统、金三系统数据库，抽取数据写入到fg_flglpdzb_jcxxtj表和fg_flglpdzb_dtbhtx表
 * 作者：李坤
 * 时间：2/12/20
 *  修改时间：原审核系统对接功能,2023-05-05,已取消
 */

@Component
@Deprecated
public class FlglpdzbSchedule {
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    FlglpdzbService flglpdzbService;

    @Autowired
    AppProperties appProperties;

    /**
     * 每个月最后一天晚上9点开始执行
     */
//    @Scheduled(cron="0 0 20 L * ? ")  注意：不能使用带L的表达式，低版本的spring不支持，会报错
//    @Scheduled(cron = "0 0 21 28-31 * ?")
    public void jcxxtjAndDtbhtx() {
        if(!MyAppConfig.isTaskClosed) {
            Long startTime = System.currentTimeMillis();
            final Calendar c = Calendar.getInstance();
            if (c.get(Calendar.DATE) == c.getActualMaximum(Calendar.DATE)) {
                logger.info("分类管理评定指标定时任务(月末-晚上九点)：开始处理扫描表和动态变化提醒表");
                try {
                    flglpdzbService.dealJcxxtjDtbhtx("");
                } catch (Exception e) {
                    logger.error("分类管理评定指标定时任务(月末-晚上九点)出错:{}", e);
                }finally {
                    Long endTime = System.currentTimeMillis();
                    logger.info("分类管理评定指标定时任务(月末-晚上九点)结束，共耗时【" + SnippetUtils.formattime(endTime - startTime) + "】");
                }
            }
        }
    }

    /**
     * (用于执行自定义定时任务-需要重启服务)
     * 1~7 1=SUN 或 SUN，MON，TUE，WED，THU，FRI，SAT
     */
//    @Scheduled(cron="${app.flglpdTimelySchedule}")
    public void jcxxtjAndDtbhtxAnytime() {
        if (!MyAppConfig.isTaskClosed) {
            logger.info("进入分类管理评定指标自定义定时任务服务jcxxtjAndDtbhtxAnytime");
            Long startTime = System.currentTimeMillis();
            if (appProperties.getFlglpdTimelyOpen().equals("Y")) {
                logger.info("分类管理评定指标自定义定时任务：开始处理扫描表和动态变化提醒表");
                try {
                    flglpdzbService.dealJcxxtjDtbhtx(appProperties.getFlglpdSwjgdm());
                } catch (Exception e) {
                    logger.error("分类管理评定指标自定义定时任务出错:{}", e);
                } finally {
                    Long endTime = System.currentTimeMillis();
                    logger.info("分类管理评定指标自定义定时任务结束，共耗时【" + SnippetUtils.formattime(endTime - startTime) + "】");
                }
            }
        }
    }
}
