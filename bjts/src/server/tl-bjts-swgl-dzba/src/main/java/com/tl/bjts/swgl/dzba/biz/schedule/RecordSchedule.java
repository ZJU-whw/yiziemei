package com.tl.bjts.swgl.dzba.biz.schedule;

import com.tl.bjts.swgl.dzba.service.IRecordTriggerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.lang.reflect.InvocationTargetException;

/**
 * @描述:  备案任务定时服务，用于产生备案任务(从tl_bjts用户)、产生申报撤回任务
 * 一、对于产生备案任务
     *   1、触发器tl_bjts.dzba_sb_sbxx_hz(申报状态由21开头改为30或者39)产生的sbid（处理生产免抵退、外贸免退税），类型type=10，生成,触发表记录
     *   2、定时任务处理下述表，根据sbid查询tl_bjts下的sb_sbxx_hz表，以及申报明细数据：
              金三数据库
      hx_ckts.ckts_sb_mdt_tssb_jgb
      hx_ckts.ckts_sb_mdt_tssb_gcb
      hx_ckts.ckts_sb_mts_tssb_gcb

     * 单证备案任务核心处理
     * 1、生成备案任务表edoc_record_task数据
     * 2、生成edoc_catalog_first表数据
     * 3、生成任务记录(任务请求参数格式为{tblname:edoc_record_task，mainid:备案任务表的主键})
     * 4、生成单证备案类型范围表
     * 5、生成消息提醒推送到电子税务局企业端
 * 二、对于产生申报撤回任务
 *   1、触发器tl_bjts.dzba_sb_sbxx_hz(申报状态由30改为40)产生的sbid（处理生产免抵退、外贸免退税），类型type=20，生成触发表记录
 *   2、生成任务记录(任务请求参数格式为{tblname:edoc_record_task，mainid:备案任务表的主键}),交给任务线程池服务进行处理
 *
 * @作者: likun
 * @时间: 2021/3/9 20:44
 */
@Deprecated
@SuppressWarnings("本服务已于2024-10-18停止运行，完全采用定时轮询金三数据库产生备案任务和申报撤回任务")
@Component
public class RecordSchedule {
    private Logger logger = LoggerFactory.getLogger(RecordSchedule.class);
    @Autowired
    IRecordTriggerService recordTriggerService;

    /**
     * 定时产生备案任务
     * 定时周期配置在nacos中
     */
//    @Scheduled(cron="${app.cornRecordTrigger}")
    public void recordTrigger() {
        logger.info("定时调用触发器任务服务开始");
        try {
            recordTriggerService.recordTrigger();
        } catch (Exception e) {
            String retMessage = e.getMessage();
            if(retMessage == null && e instanceof InvocationTargetException){
                retMessage = ((InvocationTargetException) e).getTargetException().getMessage();
            }
            logger.error("定时调用触发器任务服务出错：{}", retMessage);
        }finally {
            logger.info("定时调用触发器任务服务结束");
        }
    }
}
