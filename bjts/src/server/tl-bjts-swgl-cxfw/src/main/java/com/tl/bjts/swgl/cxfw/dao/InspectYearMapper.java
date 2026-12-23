package com.tl.bjts.swgl.cxfw.dao;


import com.tl.bjts.swgl.cxfw.model.dto.tzapi.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InspectYearMapper {

    /**
     * 年度单证核查立项-查询列表
     * @param yearQueryDTO InspectYearQueryDTO
     * @return List<InspectYearProjectVO>
     */
    List<InspectYearProjectVO> listInspectYearProject(InspectYearQueryDTO yearQueryDTO);

    /**
     * 获取年度单证核查项目-出口业务信息列表
     * @param yearQueryDTO ProjectBusinessQueryDTO
     * @return
     */
    List<ProjectBusinessVO> listProjectBusiness(ProjectBusinessQueryDTO yearQueryDTO);

    /**
     * 根据业务ID或者文件记录ID获取备案单证文件信息
     * @param busid
     * @param docid
     * @return
     */
    List<DzbaClientFileVo> queryBusinessDocList(@Param("busid") Long busid, @Param("docid") Long docid, @Param("qxdm") String qxdm);

    /**
     * 查询日常审单核查业务清单
     * @param businessQueryDTO
     * @return
     */
    List<ProjectBusinessVO> listInspectDailyQuery(BusinessQueryDTO businessQueryDTO);

    /**
     * 日常审单核查业务根据业务ID或者文件记录ID获取备案单证文件信息
     * @param busid
     * @param docid
     * @param qxdm
     * @return
     */
    List<DzbaClientFileVo> queryInspectDailyDocList(@Param("busid")Long busid,@Param("docid")  Long docid, @Param("qxdm")String qxdm);
}