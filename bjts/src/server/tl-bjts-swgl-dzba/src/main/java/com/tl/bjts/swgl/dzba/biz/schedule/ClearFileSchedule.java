package com.tl.bjts.swgl.dzba.biz.schedule;

import com.tl.bjts.swgl.dzba.conf.MyAppConfig;
import com.tl.bjts.swgl.dzba.service.IFileService;
import com.tl.bjts.swgl.dzba.service.ITaskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.lang.reflect.InvocationTargetException;

/**
 * @描述:  定时清除上传服务器的文件，避免服务器磁盘占满
 *  线上环境可保留近3个月的文件
 * @作者: likun
 * @时间: 2021/9/18 10:51
 */
@Component
public class ClearFileSchedule {
    @Autowired
    IFileService fileService;

    /**
     * 定时清除上传服务器的文件
     * 定时周期配置在nacos中
     */
    @Scheduled(cron="${app.cornClearFile}")
    public void clearTask() {
        fileService.fileClear();
    }
}
