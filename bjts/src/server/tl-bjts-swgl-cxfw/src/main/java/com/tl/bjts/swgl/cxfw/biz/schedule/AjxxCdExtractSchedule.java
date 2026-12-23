package com.tl.bjts.swgl.cxfw.biz.schedule;

import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.tl.bjts.swgl.cxfw.model.domain.RcglAjxxcdModel;
import com.tl.bjts.swgl.cxfw.redis.RedisLock;
import com.tl.bjts.swgl.cxfw.service.ajxx.AjxxExtractQueryService;
import com.tl.bjts.swgl.cxfw.service.ajxx.AjxxExtractWriteService;

/**
 * 说明：骗税案件信息提取定时任务（案件信息传递单中台服务）
 * 说明：每日晚间扫描金三处理决定书，命中出口骗税口径后增量落库为初始状态传递单
 * 说明：读走 JSXT、写走 TLTSSH，分属不同数据源，故拆两个 Bean 先后调用（同类自调 @TargetDataSource 不生效）
 * 说明：固定回看3天；已存在记录仅更新结案日期 JARQ，人工补充字段一律不动
 * 作者：Mamf
 * 日期：2026-11-27
 */
@Component
public class AjxxCdExtractSchedule {

    private static final Logger LOGGER = LoggerFactory.getLogger(AjxxCdExtractSchedule.class);

    @Resource
    private AjxxExtractQueryService ajxxExtractQueryService;

    @Resource
    private AjxxExtractWriteService ajxxExtractWriteService;

    @Async
    @Scheduled(cron = "0 45 0 * * ?")
    //@Scheduled(cron="0 0/5 * * * ? ")
    @RedisLock(lockPrefix = "cxfw.ajxx", lockKey = "ajxxCdExtract", timeOut = 2, timeUnit = TimeUnit.HOURS)
    public void ajxxCdExtractTask() {
        LOGGER.info("骗税案件信息提取任务【启动】");
        try {
            List<RcglAjxxcdModel> list = ajxxExtractQueryService.extract();
            LOGGER.info("金三案件提取【结束】，本次命中案件数={}", list == null ? 0 : list.size());
            int total = ajxxExtractWriteService.saveExtracted(list);
            LOGGER.info("骗税案件信息提取任务【结束】，本次入库案件数={}", total);
        } catch (Exception e) {
            LOGGER.error("骗税案件信息提取任务【发生异常】", e);
        }
    }
}
