package com.tl.bjts.swgl.dzba.biz.schedule;

import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.service.IRecordTriggerService;
import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import com.tl.common.utils.SpringContextUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.lang.reflect.InvocationTargetException;

/**
 * @描述:  备案任务定时服务，用于生成真正的备案任务

//生成备案任务核心逻辑
 * 1、生成备案任务表edoc_record_task数据
 * 2、生成edoc_catalog_first表数据
 * 3、生成任务记录(任务请求参数格式为{tblname:edoc_record_task，mainid:备案任务表的主键})
 * 4、生成单证备案类型范围表
 * @作者: likun
 * @时间: 2021/3/9 20:44
 */
@Component
public class RecordHisSchedule {
    private final Logger logger = LoggerFactory.getLogger(RecordHisSchedule.class);
    @Autowired
    IRecordTriggerService recordTriggerService;

    /**
     * 定时产生备案任务
     * 定时周期配置在nacos中
     */
    @Scheduled(cron="${app.cornRecordTriggerHis}")
    public void recordTriggerHis() {
        String whetherExe = SpringContextUtil.getBean(AppProperties.class).getGetDataFromBjts4();
        try {
            if(TlConstUtil.WHETHER_YES.equals(whetherExe)){
//                logger.info("定时调用触发产生备案任务(从金三获取)服务开始");
                recordTriggerService.recordTriggerHis();
            }
        } catch (Exception e) {
            String retMessage = e.getMessage();
            if(retMessage == null && e instanceof InvocationTargetException){
                retMessage = ((InvocationTargetException) e).getTargetException().getMessage();
            }
            logger.error("定时调用触发产生备案任务(从金三获取)服务出错：{}", retMessage);
        }finally {
            if(TlConstUtil.WHETHER_YES.equals(whetherExe)){
//                logger.info("定时调用触发产生备案任务(从金三获取)服务结束");
            }
        }
    }
}
