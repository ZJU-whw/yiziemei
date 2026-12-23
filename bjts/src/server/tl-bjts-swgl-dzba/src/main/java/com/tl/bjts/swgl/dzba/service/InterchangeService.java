package com.tl.bjts.swgl.dzba.service;

import com.tl.bjts.swgl.dzba.model.dto.BjtsBaseDTO;
import com.tl.bjts.swgl.dzba.model.vo.dzswj.DzswjZnhdV2VO;
import org.springframework.stereotype.Service;

/**
 * @描述: 与便捷退税数据交互的接口
 * @作者: likun
 * @时间: 2021/3/8 17:33
 */
@Service
public interface InterchangeService {

    /**
     * 数据交互
     * @param dto BjtsBaseDTO
     * @return Object
     */
    Object dataInterchange(BjtsBaseDTO dto);

    /**
     * 数据交互（处理电子税务局征纳互动）
     * @param nsrsbh 企业纳税人识别号
     * @param method 方法
     * @param dataJson 数据
     * @param transno 流水号
     * @return Object
     */
    DzswjZnhdV2VO dataInterchangeDzswj(String nsrsbh, String method, String dataJson, String transno);
}
