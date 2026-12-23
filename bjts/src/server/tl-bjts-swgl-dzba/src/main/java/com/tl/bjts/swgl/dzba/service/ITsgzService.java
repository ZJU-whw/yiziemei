package com.tl.bjts.swgl.dzba.service;

import com.tl.bjts.swgl.dzba.model.dto.BjtsBaseDTO;
import com.tl.bjts.swgl.dzba.model.dto.tsgz.TsgzSwjgDTO;
import com.tl.bjts.swgl.dzba.model.vo.tsgz.TsgzTjbbVO;
import com.tl.bjts.swgl.dzba.model.vo.tsgz.TsgzVO;
import org.springframework.stereotype.Service;

/**
 * @描述: 态势感知服务接口
 * @作者: likun
 * @时间: 2021/6/30 11:26
 */
public interface ITsgzService {
    /**
     * 获取态势感知统计结果
     * @return
     */
    TsgzVO getTsgzResult(TsgzSwjgDTO dto);

    /**
     * 获取态势感知统计结果(来源于报表)
     * @return
     */
    TsgzTjbbVO getTsgzTjbbResult(TsgzSwjgDTO dto);


    /**
     * 抽取数据
     * @param frequency 频次 （1:间隔时间长  2:间隔时间段）
     */
    void collectData(String  frequency);

    /**
     * 获取态势感知统计结果（请求来源于外网）
     * @param bjtsBaseDTO  bizid,报文内容{税务机关代码}
     * @return
     */
    String getTsgzResultOuter(BjtsBaseDTO bjtsBaseDTO);


}
