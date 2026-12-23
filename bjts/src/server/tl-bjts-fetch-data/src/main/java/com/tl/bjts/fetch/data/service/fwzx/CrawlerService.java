package com.tl.bjts.fetch.data.service.fwzx;

import com.tl.bjts.fetch.data.model.dto.fwzx.*;
import com.tl.bjts.fetch.data.model.vo.fwzx.*;

import java.util.List;

/**
 * @描述: 服务资讯网爬虫服务接口
 * @作者: likun
 * @时间: 2021/1/21 15:33
 */
public interface CrawlerService {
    /**
     * 根据登记序号获取下户结果
     * @param dto  {税号,流水号}
     * @return
     */
    XhjgRequestVO getXhjg(XhjgRequestDTO dto);

    /**
     * 获取实际退税信息
     * @param dto
     * @return
     */
    List<SjtsVO> sjtsxxList(SjtsRequestDTO dto);

    /**
     * 获取可退税报关单列表
     * @param dto
     * @return
     */
    List<KtsbgdVo> ktsbgdList(KtsbgdDto dto);

    /**
     * 退税台账-获取报关单信息
     * @param dto
     * @return
     */
    TstzBgdVo getTstzbgd(TstzBgdDto dto);

    /**
     *  智能退税-获取审批结束后的申报数据
     * @param dto
     * @return
     */
    ZntsSbxxSpjsVO getSbxxSpjs(SbxxSpsjRpcDTO dto);
}
