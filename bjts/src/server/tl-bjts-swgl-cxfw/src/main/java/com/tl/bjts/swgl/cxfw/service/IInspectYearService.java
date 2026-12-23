package com.tl.bjts.swgl.cxfw.service;

import com.tl.bjts.swgl.cxfw.model.dto.tzapi.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IInspectYearService {

    /**
     * 年度单证核查立项-查询列表
     * @param yearQueryDTO InspectYearQueryDTO
     * @return  List<InspectYearProjectVO>
     */
    List<InspectYearProjectVO> listInspectYearProject(InspectYearQueryDTO yearQueryDTO);

    /**
     * 获取年度单证核查项目-出口业务信息列表
     * @param yearQueryDTO ProjectBusinessQueryDTO
     * @return List<ProjectBusinessVO>
     */
    List<ProjectBusinessVO> listProjectBusiness(ProjectBusinessQueryDTO yearQueryDTO);

    /**
     * 获取Base64编码处理的文件
     * @param docDTO
     * @return
     */
    String getBase64Docfile(DocIdDTO docDTO);

    /**
     * 调用Dzba服务进行退回操作
     * @param sdhcthDTO
     * @param bussid
     */
    void doRpcDzbaInspectBackYear(SdhcthDTO sdhcthDTO, Long bussid);

    /**
     * 根据纳税人报关单号查询编号
     *
     * @param id
     * @param nsrsbh
     * @param entryId
     * @param swjgdm
     * @return
     */
    Long getBussIdByNsrEntryId(Long id, String nsrsbh, String entryId, String swjgdm);

    /**
     * 日常审单核查查询
     * @param businessQueryDTO
     * @return
     */
    List<ProjectBusinessVO> listInspectDailyQuery(BusinessQueryDTO businessQueryDTO);

    void checkRcSdhcth(BusinessQueryDTO businessQueryDTO);

    /**
     * 调用Dzba服务进行日常审单核查退回操作
     * @param sdhcthDTO
     * @param bussid
     */
    void doRpcDzbaInspectBack(RcSdhcthDTO sdhcthDTO, Long bussid);
}
