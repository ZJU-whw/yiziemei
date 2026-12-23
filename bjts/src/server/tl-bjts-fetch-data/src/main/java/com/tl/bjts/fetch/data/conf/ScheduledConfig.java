package com.tl.bjts.fetch.data.conf;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.SchedulingConfigurer;
import org.springframework.scheduling.config.ScheduledTaskRegistrar;

import java.util.concurrent.Executors;

/**
 * @描述: 定时任务配置类
 *  解决定时任务默认使用单线程，从而导致了线程阻塞
 *  另外可以使用注解@Async，同时在启动类上加@EnableAsync，这种方式，有个特点：针对同一任务也是异步的，不管同一个任务上次有没有执行完毕，都会定时执行
 *  而对于定时任务配置的方式，针对同一任务是同步的，即同一个任务上次如果没有执行完毕，则一直等待
 * @作者: likun
 * @时间: 2020/12/14 15:05
 */
@Configuration
public class ScheduledConfig implements SchedulingConfigurer {
    @Override
    public void configureTasks(ScheduledTaskRegistrar scheduledTaskRegistrar) {
        scheduledTaskRegistrar.setScheduler(Executors.newScheduledThreadPool(4));
    }
}
