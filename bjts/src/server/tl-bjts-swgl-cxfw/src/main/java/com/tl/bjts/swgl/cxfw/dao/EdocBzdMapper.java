package com.tl.bjts.swgl.cxfw.dao;

import com.tl.bjts.swgl.cxfw.model.vo.atfx.BzdBaTaskVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.BzdHcStatVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @description 备案单证核查情况 Mapper（EDOC_* 表，JDGL 数据源）
 * @author: mamf
 * @date: 2026/10/20
 */
@Repository
public interface EdocBzdMapper {

    /**
     * 数字化备案单证开通日期：审核通过(result='2')的最早申请时间
     *
     * @param nsrsbh 纳税人识别号
     * @return yyyy-MM-dd，未开通时为 null
     */
    String selectKtsj(@Param("nsrsbh") String nsrsbh);

    /**
     * 备案任务下发及完成统计（EDOC_RECORD_TASK，bazt='3' 为已完成备案口径）
     *
     * @param nsrsbh 纳税人识别号
     * @return 统计结果（聚合查询恒有一行，无数据时各值为 null/0）
     */
    BzdBaTaskVO selectBaTask(@Param("nsrsbh") String nsrsbh);

    /**
     * 日常审单核查统计（EDOC_EXAMINE_BUSINESS，status='4' 完成口径，examine_result='1' 问题口径）
     *
     * @param nsrsbh 纳税人识别号
     * @return 统计结果
     */
    BzdHcStatVO selectRcHc(@Param("nsrsbh") String nsrsbh);

    /**
     * 年度审单核查统计（EDOC_INSPECT_PROJECT⋈EDOC_INSPECT_BUSINESS，t.status>'1'，project_result='3' 问题口径）
     *
     * @param nsrsbh 纳税人识别号
     * @return 统计结果
     */
    BzdHcStatVO selectNdHc(@Param("nsrsbh") String nsrsbh);
}
