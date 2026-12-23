package com.tl.bjts.fetch.data.service.jljghx;

import com.tl.bjts.fetch.data.model.domain.jljghx.Rwtxb;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @描述:进料加工核销服务接口
 * @作者: likun
 * @时间: 2020/12/3 10:12
 */
@Service
public interface IJljgHxService {

    /**
     * 反馈申请
     * @param rwtxb  任务提醒表
     * @param nsrMap 纳税人信息
     */
    public void executeFksq(Rwtxb rwtxb,Map nsrMap);

    /**
     * 生成核销表
     * @param rwtxb  任务提醒表
     * @param nsrMap 纳税人信息
     */
    public void executeSchxb(Rwtxb rwtxb,Map nsrMap);

}
