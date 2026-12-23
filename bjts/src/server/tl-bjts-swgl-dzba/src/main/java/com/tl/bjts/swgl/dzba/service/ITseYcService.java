package com.tl.bjts.swgl.dzba.service;

import com.tl.bjts.swgl.dzba.model.vo.tseyc.QuerySbTseVO;

import java.util.List;

/**
 * @Author whg
 * @create 2024/5/10 9:42
 * @description：
 */
public interface ITseYcService {

    /**
     * 保存退税额预测上报信息
     * @param nsrsbh 纳税人识别号
     * @param content 请求报文
     * @param transno 流水号
     */
    void saveTseYc(String nsrsbh, String content, String transno);

    /**
     * 查询申报退税额
     * @param nsrsbh 纳税人识别号
     * @param content 请求报文
     * @param transno 流水号
     * @return
     */
    List<QuerySbTseVO> querySbTse(String nsrsbh, String content, String transno);
}
