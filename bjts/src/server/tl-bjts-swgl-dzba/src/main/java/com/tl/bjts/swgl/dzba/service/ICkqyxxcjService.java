package com.tl.bjts.swgl.dzba.service;

/**
 * @author : likun
 * @description : 出口企业信息采集服务接口
 * @date : 2024/12/2 10:17
 */
public interface ICkqyxxcjService {
    /**
     *  报送出口企业信息采集信息
     * @param nsrsbh 纳税人识别号
     * @param contentRequest 请求报文信息
     * @param transno 流水号
     */
    void submitCkqyxxcj(String nsrsbh, String contentRequest, String transno);
}
