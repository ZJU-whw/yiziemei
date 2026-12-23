package com.tl.bjts.swgl.cxfw.biz.schedule;

import cn.hutool.core.date.StopWatch;
import com.tl.bjts.swgl.cxfw.biz.CqwsbTaskExecutor;
import com.tl.bjts.swgl.cxfw.conf.DzkaProperties;
import com.tl.bjts.swgl.cxfw.conf.TaskConfig;

import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.DzkaEnum;
import com.tl.bjts.swgl.cxfw.model.domain.InterfaceServiceProfile;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.NewQyxxDTO;
import com.tl.bjts.swgl.cxfw.redis.RedisLock;

import com.tl.bjts.swgl.cxfw.service.dzka.DzkaService;
import com.tl.common.ext.utils.StringUtils;
import com.tl.common.ext.utils.TlDateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;



/**
 * @author: Mamf
 * @date: 2025-01-06
 * @description: 日常管理业务定时任务类
 */
@Component
public class RcglTaskSchedule {

    private static final Logger logger = LoggerFactory.getLogger(RcglTaskSchedule.class);

    @Resource
    CqwsbTaskExecutor cqwsbTaskExecutor;

    @Resource
    DzkaService dzkaService;

    @Resource
    DzkaProperties dzkaProperties;

    @Async
    @Scheduled(cron = "${app.cronCqwsbZdsh}")
    @RedisLock(lockPrefix = "cxfw.cqwsb",lockKey = "cqwsbZdshTask",timeOut = 20,timeUnit = TimeUnit.HOURS)
    public void cqwsbZdshTaskWqr(){
        List<String> configSwjgList = getConfigSwjgList();
        logger.info("长期未申报机审任务【启动】");
        cqwsbTaskExecutor.excuteTask(new Date(),configSwjgList);

    }

    /**
     * 可根据是否开启两条服务器控制不同税务机关范围
     * @return
     */
    private List<String> getConfigSwjgList() {
        return Arrays.asList(TaskConfig.server4Swjgs.split(","));
    }


    @Async
    @Scheduled(cron = "${app.cronDzksPushData}")
    //@RedisLock(lockPrefix = "cxfw.dzka",lockKey = "dzksPushTask",timeOut = 60,timeUnit = TimeUnit.HOURS)
    public void dzksPushDataTask(){

        if(!TaskConfig.isOpenDzkaPush){
            logger.warn("本地配置文件尚未配置该服务，跳过执行！");
            return;
        }

        StopWatch stopWatch = new StopWatch("电子口岸数据推送服务");
        stopWatch.start();

        String lastDjxh =  dzkaProperties.getFirstFetchDjxh();
        logger.info("电子口岸新增企业名单定时推送服务【启动】,初始登记序号【{}】",lastDjxh);
        try{

            Integer pushSize = dzkaProperties.getPushSize();
            int pageSize = dzkaProperties.getPageSize();

            //增加配置参数手工控制需要推送的截止日期
            String fetchEndDay = dzkaProperties.getFetchEndDay();
            Date endDay=null;
            if(!StringUtils.isEmpty(fetchEndDay)){
                endDay = TlDateUtils.parseString2Date(fetchEndDay,"yyyy-MM-dd");
            }

            Date fetchTime = new Date();

            //1、根据业务接口编号获取最新一次推送数据的时间信息对象
            InterfaceServiceProfile interfaceProfile = dzkaService.getInterfaceProfile(DzkaEnum.JKF_0_0001.getCode());
            Date lasttime = interfaceProfile.getLasttime();

            //获取补偿缺少推送的企业
            List<String> missionPushList =  dzkaService.fillMissionPushData();

            NewQyxxDTO newQyxxDTO;
            int cnt =0;
            do {
                // 1. 调用分页查询方法（传递当前页码和每页条数）
                newQyxxDTO = dzkaService.getNewPushDatalist(
                        lasttime,
                        missionPushList,
                        pageSize,lastDjxh,endDay
                );
                // 2. 若有数据，执行推送逻辑
                if (newQyxxDTO != null) {
                    int fetchSize = newQyxxDTO.getCompanyList().size();
                    try {
                        MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
                        dzkaService.executePushJob(interfaceProfile, newQyxxDTO, pushSize);
                    } finally {
                        MultipleDataSourceHolder.clearDBType();
                    }
                    cnt = cnt+ fetchSize;
                    missionPushList = null;
                    lastDjxh = newQyxxDTO.getLastMaxDjxh();
                } else {
                    logger.info("大于登记序号【{}】无数据，终止循环", lastDjxh);
                }
                // 3. 循环条件：只要返回的数据不为null，就继续查询下一页
            } while (newQyxxDTO != null);

            //推送数据完成更新提取时间
            interfaceProfile.setLasttime(fetchTime);
            dzkaService.updateInterfaceServiceProfile(interfaceProfile);

            stopWatch.stop();
            logger.info("共推送了{}条企业信息，【任务结束】",cnt);

        }catch (BusinessException e){
            logger.info(e.getMsg());
        }catch (Exception e){
            logger.error("电子口岸新增企业名单定时推送服务【发生异常】：",e);
        }finally {
            logger.info("【终止循环，待提取游标登记序号：{}】", lastDjxh);
            if(stopWatch.isRunning()){
                stopWatch.stop();
            }
            logger.info(stopWatch.prettyPrint());
        }
    }

}
