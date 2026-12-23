package com.tl.bjts.swgl.dzba.biz.schedule;

import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.redis.RedisLock;
import com.tl.bjts.swgl.dzba.service.IRecordScheduleService;
import com.tl.bjts.swgl.dzba.service.impl.CommonService;
import com.tl.bjts.swgl.dzba.utils.DateUtilSelf;
import com.tl.common.ext.utils.TlDateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.concurrent.TimeUnit;

/**
 * @author : likun
 * @description : 生产备案任务和申报撤回任务定时服务（仅生成触发任务）
 *  采用定时轮询金三数据库的方式生产任务，新版电子税务局出口退税上线后启用
 * @date : 2024/7/9 10:27
 */
@Component
public class RecordScheduleV2 {
    private static final Logger LOGGER = LoggerFactory.getLogger(RecordScheduleV2.class);
    @Autowired
    private IRecordScheduleService recordScheduleService;
    @Autowired
    private AppProperties appProperties;
    /**
     * 定时产生备案任务和申报撤回任务
     * 定时周期配置在nacos中
     * 生产环境配置为早上7点-晚上7点，每个整点执行一次
     */
    @Scheduled(cron="${app.cornRecordV2Trigger}")
    @RedisLock(lockPrefix = "bjts.swgl.dzba",lockKey = "generateBarwAndSbchrw",timeOut = 30,timeUnit = TimeUnit.MINUTES)
    public void generateBarwAndSbchrw() {
        LOGGER.info("定时轮询金三数据生成备案任务服务开始");
        try {
            recordScheduleService.generateBarwAndSbchrw();
        } catch (Exception e) {
            LOGGER.error("定时轮询金三数据生成备案任务服务出错：", e);
        } finally {
            LOGGER.info("定时轮询金三数据生成备案任务服务结束");
        }
    }

    /**
     * 定时产生备案任务和申报撤回任务（补偿）-以过去天数（nacos中配置，默认2天）时间维度进行处理
     * 问题：在上一个定时任务（generateBarwAndSbchrw）中是完全增量同步数据（使用查询库的更新时间）；
     *     由于获取数据来源于金三查询库，而非生产库，而OGG从生产库到查询库可能存在一定的延迟，造成遗漏部分数据问题。
     * 方案：经过分析，重复同步备案任务或者申报撤回任务，不影响程序处理结果。故采用再次同步当前时间前几天数到当前时间的数据
     * 生产环境配置为每天凌晨2:30分执行一次
     */
    @Scheduled(cron="0 30 2 * * ?")
    @RedisLock(lockPrefix = "bjts.swgl.dzba",lockKey = "generateBarwAndSbchrwAdvance",timeOut = 30,timeUnit = TimeUnit.MINUTES)
    public void generateBarwAndSbchrwAdvance() {
        LOGGER.info("定时轮询金三数据生成备案任务服务（补偿）开始");
        try {
            // 获取当前处理时间（以数据库时间为准）
            Date dealTimeCur = CommonService.getCurrentTime();
            // 获取当前处理时间前几天时间（目前暂定2天，不宜配置过大，原因是保证从数据库提取数据量可控）
            Date dealTimeLast = TlDateUtils.addDay(dealTimeCur, appProperties.getBarwAndSbchrwCompensateDays());
            recordScheduleService.generateBarwAndSbchrwCore(dealTimeLast, dealTimeCur, true);
        } catch (Exception e) {
            LOGGER.error("定时轮询金三数据生成备案任务服务（补偿）出错：", e);
        } finally {
            LOGGER.info("定时轮询金三数据生成备案任务服务（补偿）结束");
        }
    }
}
