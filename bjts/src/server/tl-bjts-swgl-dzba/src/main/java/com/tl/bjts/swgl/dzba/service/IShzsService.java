package com.tl.bjts.swgl.dzba.service;

import com.tl.bjts.swgl.dzba.model.dto.shzs.ShzsBaseDTO;
import org.springframework.stereotype.Service;

/**
 * @描述: 与审核助手交互的服务接口
 * @作者: likun
 * @时间: 2022/4/22 15:24
 */
@Service
public interface IShzsService {
    /**
     * 数据交互
     * @param dto BjtsBaseDTO
     * @return Object
     */
    public Object dataInterchange(ShzsBaseDTO dto);
}
