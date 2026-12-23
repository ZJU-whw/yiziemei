package com.tl.bjts.swgl.dzba.service;

import java.util.Date;

/**
 * @author : likun
 * @description : 定时生成备案任务服务接口
 * @date : 2024/7/9 11:12
 */
public interface IRecordScheduleService {
    /**
     *  生成备案任务和申报撤回任务
     */
    void generateBarwAndSbchrw();

    /**
     *  生成备案任务和申报撤回任务
     * @param dealTimeLast 上次处理时间
     * @param dealTimeCur  当前处理时间
     * @param saveTimeFlag 是否更新处理时间,自动任务时更新，手工触发不更新
     */
    int generateBarwAndSbchrwCore(Date dealTimeLast, Date dealTimeCur, boolean saveTimeFlag);
}
