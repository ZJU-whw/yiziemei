package com.tl.bjts.swgl.dzba.service;

import com.tl.bjts.swgl.dzba.model.PageInfoIncludeSum;
import com.tl.bjts.swgl.dzba.model.dto.BjtsBaseDTO;
import com.tl.bjts.swgl.dzba.model.vo.cqwsb.CqwsbSumaryInfo;
import com.tl.bjts.swgl.dzba.model.vo.cqwsb.ImportExcelResultVO;
import com.tl.bjts.swgl.dzba.model.vo.cqwsb.JxfpxxVo;
import com.tl.common.ext.model.PageInfo;
import java.util.List;
import java.util.Map;

/**
 *  长期未申报服务
 */
public interface IRcglService {
    /**
     * 查询长期未申报任务
     * @param nsrsbh
     * @param content
     * @param transno
     * @return
     */
    PageInfoIncludeSum queryCqwsbDataList(String nsrsbh, String content, String transno);

    /**
     * 提交长期未申报确认
     * @param nsrsbh
     * @param content
     * @param transno
     */
    List<ImportExcelResultVO> submitCqwsbData(String nsrsbh, String content, String transno);

    /**
     * 校验状态
     * @param nsrsbh
     * @param content
     * @param transno
     */
    void checkCqwsbYsbStatus(String nsrsbh, String content, String transno);

    /**
     * 查询附件列表
     * @param nsrsbh
     * @param content
     * @param transno
     * @return
     */
    PageInfo queryFjFleList(String nsrsbh, String content, String transno);

    /**
     * 查询附件申报任务
     * @param nsrsbh
     * @param content
     * @param transno
     * @return
     */
    PageInfo queryFjsbQueryTask(String nsrsbh, String content, String transno);

    /**
     * 查询出口发票日期
     * @param nsrsbh
     * @param content
     * @param transno
     * @return
     */
    Map queryCkfprq(String nsrsbh, String content, String transno);

    /**
     * 查询进项票信息
     * @param nsrsbh
     * @param content
     * @param transno
     * @return
     */
    JxfpxxVo queryJxfpxx(String nsrsbh, String content, String transno);

    /**
     * 查询长期未申报摘要信息
     * @param nsrsbh
     * @param content
     * @param transno
     * @return
     */
    CqwsbSumaryInfo queryCqwsbSumary(String nsrsbh, String content, String transno);

    /**
     * 调用查询服务进行通用业务处理
     * @param dto
     * @return
     */
    Object rpcRequestCxfw(BjtsBaseDTO dto);
}
