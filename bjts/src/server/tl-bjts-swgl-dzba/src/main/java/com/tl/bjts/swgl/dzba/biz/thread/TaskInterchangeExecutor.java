package com.tl.bjts.swgl.dzba.biz.thread;

import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.model.domain.task.TaskLock;
import com.tl.bjts.swgl.dzba.service.ITaskService;
import com.tl.bjts.swgl.dzba.utils.SnippetUtils;
import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import com.tl.common.ext.utils.GsonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

/**
 * @描述: 处理数据交互任务的线程服务
 * 包括以下：对任务请求参数进行解析，调用对应的服务，生成任务响应参数，回写到任务表中（包括任务状态等）
 * 1、获取单证备案任务
   2、获取单证核查任务
   3、单证备案目录报送
   4、单证业务撤销
   5、核查资料报送
    6、获取日常审单核查任务
    7、获取日常审单核查退回的任务
    8、获取日常审单核查作废的任务
    9、获取年度单证核查任务
    10、获取年度单证核查退回的任务
    11、获取年度单证核查作废的任务
    12、获取年度单证核查任务发放结果
 *         注意TaskExecutor是springboot的关键字，不能使用，否则会造成线程无法启动
 * @作者: likun
 * @时间: 2021/3/9 19:01
 */
@Component
public class TaskInterchangeExecutor implements ApplicationListener<ContextRefreshedEvent> {
    private final Logger logger = LoggerFactory.getLogger(TaskInterchangeExecutor.class);
    private ExecutorService executorService = null;
    @Autowired
    AppProperties appProperties;

    @Autowired
    ITaskService taskService;

    @PostConstruct
    public void init() {
    }

    @PreDestroy
    public void destroy() {
        if (executorService != null) {
            executorService.shutdownNow();
        }
    }

    @Override
    public void onApplicationEvent(ContextRefreshedEvent contextRefreshedEvent) {
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(appProperties.getTaskCorePoolSize());
        }
        IntStream.range(0, appProperties.getTaskCorePoolSize()).
            forEach(i -> executorService.submit(() -> {
                logger.info("启动数据交互线程池服务-多线程:" + Thread.currentThread().getName());
                if(TlConstUtil.WHETHER_YES.equals(appProperties.getOpenTaskPool())){
                    int sleep ;
                    boolean f = false;
                    List<TaskLock> list = null;
                    while (!Thread.currentThread().isInterrupted()) {
                        try{
                            list = null;
                            sleep = StringUtils.isEmpty(appProperties.getTaskSleep()) ? 5: appProperties.getTaskSleep();
                            if(f){//出现异常时，休眠一下
                                Thread.sleep(sleep* 1000L);
                                f = false;
                            }

                            Map<String, Object> param = new HashMap<String, Object>();
                            param.put("rn",  appProperties.getTaskLimit()); //每次最大提取数据
                            param.put("taskStatus", TlConstUtil.TASK_STATUS_TODO);
                            param.put("tqsjBefore", appProperties.getTaskTqsjBefore()); //处理任务提取标志已赋值，超过一定时间（分钟），重新提取
                            param.put("delay", appProperties.getTaskDelay()); //延迟提取任务的时间(秒)

                            //先提取满足条件的任务（采用乐观锁）
                            list = taskService.taskLockList(param);
                            if(CollectionUtils.isEmpty(list)){
                                Thread.sleep(sleep* 1000L);
                            }else{
                                logger.info("数据交互线程池服务共提取{}笔任务",list.size());
                                //对提取的数据进行加锁
                                for(TaskLock taskLock : list){
                                    logger.info("数据交互线程池服务待锁定的任务信息-任务id:{}-完整信息={}",  taskLock.getId(),GsonUtils.getDefaultGson().toJson(taskLock));
                                    if(taskService.taskLock(taskLock)){
                                        //调用申报服务接口(申报自检请求)
                                        Long starTime = System.currentTimeMillis();
                                        f = taskService.executeV2(taskLock);
                                        logger.info("数据交互线程池服务处理完毕-任务id:{},共耗时{}", taskLock.getId(), SnippetUtils.formattime(System.currentTimeMillis()-starTime));
                                    }
                                }
                            }
                        }catch (InterruptedException e) {
                            logger.error("TaskInterchangeExecutor InterruptException:{}",e);
                            f = true;

                        }catch (Throwable e){
                            logger.error("TaskInterchangeExecutor-{}-当前任务出现未知异常：",e);
                            f = true;
                        }
                    }
                }

            }));
    }
}
