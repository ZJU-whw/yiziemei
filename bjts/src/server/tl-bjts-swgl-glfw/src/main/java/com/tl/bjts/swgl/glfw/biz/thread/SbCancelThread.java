package com.tl.bjts.swgl.glfw.biz.thread;

import com.tl.bjts.swgl.glfw.conf.AppProperties;
import com.tl.bjts.swgl.glfw.dao.CdMapper;
import com.tl.bjts.swgl.glfw.service.CdService;
import org.checkerframework.checker.units.qual.A;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * 申报撤单处理数据线程
 * 处理撤单主线表中待同步的数据，从审核系统库的del表中抽取数据到撤单明细表和撤单放行表
 *  李坤   2020-02-24
 */
@Component
@Configuration
public class SbCancelThread {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    AppProperties appProperties;

    @Autowired
    CdMapper cdMapper;

    @Autowired
    CdService cdService;

    //单例线程池
    private ExecutorService executorService = Executors.newSingleThreadExecutor();

//    @PostConstruct
    public void init() {
        executorService.submit(() -> {
            int sleep ;
            boolean f = false;
            List<Map<String,Object>> list = null;
            while (!Thread.currentThread().isInterrupted()) {
                try{
                    list = null;
                    sleep = StringUtils.isEmpty(appProperties.getSleep()) ? 3: appProperties.getSleep();
                    if(f){//出现异常时，休眠一下
                        Thread.sleep(appProperties.getSleep()*1000);
                        f = false;
                    }
                    Map<String, Object> param = new HashMap<String, Object>();
                    param.put("tqbz", UUID.randomUUID().toString());
                    param.put("tqsj", new Date());
                    param.put("maxTqcs", appProperties.getMaxTqcs()); //最多提取次数
                    param.put("limit", appProperties.getLimit()); //每次最大提取数据
                    param.put("tqsjBefore", org.apache.commons.lang3.time.DateUtils.addMinutes(new Date(), -5));
                    //锁定任务
                    cdMapper.lockdata(param);
                    //提取任务
                    list = cdMapper.selectLockedList(param);
                    //任务列表为空休眠秒
                    if(CollectionUtils.isEmpty(list)){
                        Thread.sleep(sleep*1000);
                    }
                    //生成消息主表信息服务
                    f = cdService.generateDzmxFxb(list);
                }catch (InterruptedException e) {
                    logger.error("SbCancelThread InterruptException:{}",e);
                    f = true;

                }catch (Throwable e){
                    logger.error("SbCancelThread-{}-当前任务出现未知异常：",e.toString());
                    f = true;
                }
            }
        });
    }

    @PreDestroy
    public void destroy(){
        if (executorService != null){
            executorService.shutdownNow();
        }
    }

}
