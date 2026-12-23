package com.tl.bjts.swgl.dzba.service;


import com.tl.bjts.swgl.dzba.model.dto.BjtsBaseDTO;
import com.tl.bjts.swgl.dzba.model.vo.qt.GsHbzlHlvVO;
import com.tl.bjts.swgl.dzba.model.vo.qt.SyncFileVO;

import java.util.List;

/**
 * @author : likun
 * @description : 其他服务接口
 * 1、获取国税货币种类汇率信息
 * 2、附件申报-调整申报汇总和文件信息
 * @date : 2024/8/2 15:08
 */
public interface IOtherService {
    /**
     *  获取国税货币种类汇率信息
     * @param nsrsbh 纳税人识别号
     * @param content 请求内容
     * @param transno 流水号
     * @return 货币种类汇率
     */
    List<GsHbzlHlvVO> getGsHbzlHlv(String nsrsbh, String content, String transno);

    /**
     *  调整申报信息汇总和文件信息表
     * @param nsrsbh 纳税人识别号
     * @param content 请求内容
     * @param transno 流水号
     * @return 货币种类汇率
     */
    void adjustSbxxHzAndDocFileinfo(String nsrsbh, String content, String transno);

    /**
     *  同步文件
     * @param dto BjtsBaseDTO
     * @return
     */
    SyncFileVO syncFile(BjtsBaseDTO dto);
}
