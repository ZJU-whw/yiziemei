package com.tl.bjts.swgl.cxfw.biz;

import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.conf.TaskConfig;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.model.domain.RcglCqwsbDataModel;
import com.tl.bjts.swgl.cxfw.service.CqwsbService;
import com.tl.bjts.swgl.cxfw.service.GainService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StopWatch;

import javax.annotation.PreDestroy;
import java.util.Date;
import java.util.List;
import java.util.concurrent.*;

/**
 * 长期未申报任务任务执行服务
 */
@Service
public class CqwsbTaskExecutor{

    private static final Logger logger = LoggerFactory.getLogger(CqwsbTaskExecutor.class);
    private static final int SLEEP_TIME_MS = 1000;

    public static final Integer QueuePoolSize = 500;

    private ThreadPoolExecutor queryPoolExecutor = null;

    @Autowired
    GainService gainService;

    @Autowired
    CqwsbService cqwsbService;

    @Autowired
    AppProperties appProperties;

     private ThreadPoolExecutor getWorkTreadPool(){
         if(ObjectUtils.isEmpty(queryPoolExecutor)){
             queryPoolExecutor = new ThreadPoolExecutor(TaskConfig.corePoolSize, TaskConfig.corePoolSize,
                     60L, TimeUnit.SECONDS,  new ArrayBlockingQueue(QueuePoolSize),  new ThreadPoolExecutor.AbortPolicy());
             queryPoolExecutor.allowCoreThreadTimeOut(true);
         }
         return queryPoolExecutor;
     }


    public void excuteTask(Date startDate, List<String> swjgdms) {

        int pageSize = appProperties.getTaskPageSize();
        logger.info("长期未申报机审服务启动,本机执行的税务机关范围为：{}",swjgdms.toString());
        StopWatch  stopWatch1 = null;
        StopWatch stopWatch = new StopWatch();
        int sum=0;

        try {
            for (String qxdm:swjgdms){
                stopWatch.start();
                logger.info("税务机关代码：{},长期未申报机审服务启动",qxdm);
                while (true) {
                    if (this.gainService.isEmpty()) {
                        stopWatch1 = new StopWatch();
                        stopWatch1.start();
                        logger.info("机审服务提取待机审的出口业务记录");
                        /**
                         * 外层生产者线程负责提取任务，每次按默认配置（当前配置500）条，同时更新tqsj=startDate(任务启动的开始时间)
                         * 当任务队列被并发消费者线程执行完毕后继续提取下一批，直到tqsj<startDate的任务数据都被提取完毕则退出任务。
                         */
                        Integer cnt = this.gainService.getList(startDate,pageSize,qxdm);
                        sum=sum+cnt;
                        stopWatch1.stop();
                        logger.info("机审服务提取待机审出口业务记录数：{} 总记录数：{},耗时：{}ms",cnt,sum,stopWatch1.getTotalTimeMillis());
                        /**
                         * 任务提取为空，退出循环
                         */
                        if(this.gainService.isEmpty()){
                            break;
                        }
                    } else {
                        try {
                            stopWatch1 = new StopWatch();
                            stopWatch1.start();
                            logger.info("机审服务将待机审出口业务提交至机审线程池执行");
                            /**
                             * 若队列已满，则休眠SLEEP_TIME_MSms，等待任务执行完成
                             */
                            while (!gainService.isEmpty()){
                                if(getWorkTreadPool().getQueue().size()  >= QueuePoolSize){
                                    Thread.sleep(SLEEP_TIME_MS);
                                }else{
                                    getWorkTreadPool().submit(() -> {
                                        RcglCqwsbDataModel model = gainService.take();
                                        if(!ObjectUtils.isEmpty(model)){
                                            cqwsbService.processCqwsbZdshTask(model,false);
                                        }
                                    });
                                }
                            }
                            stopWatch1.stop();
                            logger.info("机审服务将待机审出口业务提交至机审线程池执行耗时：{}ms",stopWatch1.getTotalTimeMillis());
                        } catch (RejectedExecutionException e) {
                            logger.debug("{}-线程池任务已满：" + e.getMessage());
                        }catch (Exception e){
                            logger.error("执行机审任务失败：{}", e.getMessage(), e);
                        }
                    }
                }
                stopWatch.stop();
                logger.info("税务机关：{}长期未申报出口业务执行完毕，共耗时：{}ms",qxdm,stopWatch.getLastTaskTimeMillis());
            }
            logger.info("长期未申报出口业务全部执行完毕，共耗时：{}ms",stopWatch.getTotalTimeMillis());
        }catch (Exception e){
            logger.error("长期未申报业务自动审核任务异常：{}", e.getMessage(),e);
        }finally {
            if(!ObjectUtils.isEmpty(stopWatch1)&&stopWatch1.isRunning()){
                stopWatch1.stop();
            }
            if(stopWatch.isRunning()){
                stopWatch.stop();
            }
            MultipleDataSourceHolder.clearDBType();
        }
    }

    @PreDestroy
    public void destroy() {

        // 优雅关闭线程池
        if (queryPoolExecutor != null && !queryPoolExecutor.isShutdown()) {
            queryPoolExecutor.shutdown();
            try {
                if (!queryPoolExecutor.awaitTermination(30, TimeUnit.SECONDS)) {
                    queryPoolExecutor.shutdownNow();
                }
            } catch (InterruptedException e) {
                queryPoolExecutor.shutdownNow();
            }
        }
    }
}
