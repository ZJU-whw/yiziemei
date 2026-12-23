package com.tl.bjts.swgl.dzba.service;

import com.tl.bjts.swgl.dzba.model.domain.TriggerResultProfile;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * @描述: 触发产生备案任务、申报撤回任务服务接口
 * @作者: likun
 * @时间: 2021/3/18 18:14
 */
public interface IRecordTriggerService {

    /**
     * 触发产生任务
     * 包括备案任务、申报撤回任务
     */
    void recordTrigger();

    /**
     * 触发产生任务(从金三获取)
     */
    void recordTriggerHis();

    /**
     * 生成触发备案任务数据（用户选择获取历史备案任务的时间范围）
     * @param nsrsbh 税号
     * @param recordTimeStart 获取备案任务起始时间
     * @param recordTimeEnd 获取备案任务截止时间
     */
    List<String> addRecordTrigger(String nsrsbh, Date recordTimeStart, Date recordTimeEnd);

    /**
     * 产生业务表数据
     * @param nsrsbh  税号
     * @param djxh 登记序号
     * @param sbywzl 申报业务种类
     * @param sbnypc 申报年月批次
     * @param includeGcb 查询结果是否包含过程表
     * @param includeDlzm 查询结果是否包含代理证明号
     */
    void generateEntryMain(String nsrsbh,String djxh,String sbywzl,String sbnypc,String includeGcb, String includeDlzm);

    /**
     *  根据业务主键查询备案任务结果表数据
     * @param busikey 业务主键
     * @return
     */
    TriggerResultProfile getTriggerResultByBusikey(String busikey);
}
