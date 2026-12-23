package com.tl.bjts.swgl.dzba.service;


import com.tl.bjts.swgl.dzba.model.vo.msba.MsbaResultVO;

/**
 * @author : likun
 * @description : 无票免税备案服务接口
 * @date : 2024/6/16 15:22
 */
public interface IMsbaService {

    /**
     *  获取免税备案结果信息
     * @param nsrsbh 税号
     * @param content 内容
     * @param transno 流水号
     * @return
     */
    MsbaResultVO getMsbaResult(String nsrsbh, String content, String transno);

    /**
     *  免税备案-推送备案数据
     * @param nsrsbh 税号
     * @param content 内容
     * @param transno 流水号
     */
    void pushMsbaData(String nsrsbh, String content, String transno);

}
