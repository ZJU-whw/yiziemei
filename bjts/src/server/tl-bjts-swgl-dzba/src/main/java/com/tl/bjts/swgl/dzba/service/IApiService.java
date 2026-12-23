package com.tl.bjts.swgl.dzba.service;

/**
 * @author : likun
 * @description : API服务接口
 * @date : 2024/8/2 11:05
 */
public interface IApiService {
    /**
     *  获取实际退税信息
     * @param nsrsbh 税号
     * @param content 内容
     * @param transno 流水号
     * @return base64编码的压缩数据
     */
    String getSjtsxx(String nsrsbh, String content, String transno);

    /**
     *  获取下户信息
     * @param nsrsbh 税号
     * @param content 内容
     * @param transno 流水号
     * @return base64编码的压缩数据
     */
    String getXhxx(String nsrsbh, String content, String transno);

}
