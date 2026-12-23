package com.tl.bjts.swgl.dzba.dao;

import com.tl.bjts.swgl.dzba.model.dto.inspect.*;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.InspectSeparateStatDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.InspectTaskStatDTO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.*;
import com.tl.bjts.swgl.dzba.model.vo.inspect.stat.InspectSeparateStatVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Repository
public interface InspectMapper {

    /**
     * 查询核查任务列表
     * @param dto InspectQueryDTO
     * @return  List<InspectQueryVO>
     */
    List<InspectQueryVO> queryInspectList(InspectQueryDTO dto);


    /**
     * 查询核查任务列表 记录数
     * @param dto InspectQueryDTO
     * @return 记录数
     */
    Long queryInspectList_Stat(InspectQueryDTO dto);

    /**
     * 查询单证核查情况记录（已核查结束）
     * @param dto InspectReviewQueryDTO
     * @return  List<InspectReviewQueryVO>
     */
    List<InspectReviewQueryVO> queryInspectReviewList(InspectReviewQueryDTO dto);


    /**
     * 查询单证审核情况 记录数
     * @param dto InspectReviewQueryDTO
     * @return 记录数
     */
    Long queryInspectReviewList_Stat(InspectReviewQueryDTO dto);


    /**
     * 核查任务统计-查询企业户数，以及核查任务数(总数，无纸化总数)
     * @param dto InspectTaskStatDTO
     * @return 企业户数、任务数(
     */
    Map countInspectStat4Hcrw(InspectTaskStatDTO dto);

    /**
     *核查任务统计-查询结论正常、结论异常的户数、任务数
     * @param dto InspectTaskStatDTO
     * @return {户数、任务数}
     */
    Map countInspectStat4Result(InspectTaskStatDTO dto);

    /**
     *分户核查统计
     * @param dto InspectSeparateStatDTO
     * @return List<InspectSeparateStatVO>
     */
    List<InspectSeparateStatVO>  queryInspectSeparateStatList(InspectSeparateStatDTO dto);

    /**
     *  * 核查任务-核查结束前置
     *  获取核查记录和退免税额
     * @param dto InspectNoDTO
     * @return InspectFinishPreVO
     */
    InspectFinishPreVO getInspectFinishPre(InspectNoDTO dto);

    /**
     * 核查任务-核查结束前置
     * @param dto InspectNoDTO
     * @return {税号、企业名称、退税方式、管理类别}
     */
    InspectFinishPreVO getInspectFinishPreMain(InspectNoDTO dto);

    /**
     * 根据税务机关代码、文书类型、年度查询最大的文书编号
     * @param swjgDm 税务机关代码
     * @param wslx 文书类型
     * @param nd 年度
     * @return
     */
    String selectMaxWsbh(@Param("swjgDm") String swjgDm,@Param("wslx") String wslx,@Param("nd") String nd);

    /**
     * 获取单证类型树
     * @param swjgdm 税务机关代码
     * @param pcode  父代码
     * @return{name、value}
     */
    List<InspectTreeNodeVO> inspectTree(@Param("swjgdm") String swjgdm,@Param("pcode") String pcode);

    /**
     * 审核撤销
     * 清空审核结果、处理类型、审核意见、审核人、审核时间
     * @param inspectNo 核查序号
     * @param inspectResult 审核结果
     * @return
     */
    int inspectTaskWithdraw(@Param("inspectNo") Long inspectNo,@Param("inspectResult") String inspectResult);

    /**
     * 获取单证助手中的核查意见备注信息
     * @param inspectNo 核查序号
     * @return  核查意见备注列表
     */
    List<InspectDzzsVO> getDzzsRemark(@Param("inspectNo") Long inspectNo);

    /**
     * 根据核查序号查询税号和报关单/代理证明号
     * @param inspectNo 核查序号
     * @return {税号、报关单/代理证明号}
     */
    InspectQueryVO getNsrsbhEntryIdByInspectNo(@Param("inspectNo") Long inspectNo);

    /**
     * 根据纳税人识别号和报关单/代理证明号查询核查序号
     * @param nsrsbh 税号
     * @param entryId  报关单/代理证明号
     * @return 核查序号
     */
    Long getInspectNoByNsrsbhEntryId(@Param("nsrsbh") String nsrsbh,@Param("entryId") String entryId);

    /**
     * 获取数字化备案户数
     * @param swjgDm 税务机关代码
     * @return
     */
    Long countDjhsBySwjgdm(@Param("swjgDm") String swjgDm, @Param("timeStart") Date timeStart,
                           @Param("timeEnd") Date timeEnd, @Param("dbUserTssh") String dbUserTssh);

    /**
     * 获取已备案申报批次
     * @param swjgDm 税务机关代码
     * @return
     */
    Long countYbaSbpc(@Param("swjgDm") String swjgDm, @Param("timeStart") Date timeStart,
                      @Param("timeEnd") Date timeEnd,  @Param("dbUserBjts") String dbUserBjts);

    /**
     * 获取已核查业务笔数
     * @param swjgDm 税务机关代码
     * @return
     */
    Long countYhcYwbs(@Param("swjgDm") String swjgDm,  @Param("dbUserBjts") String dbUserBjts);

    /**
     * 上报-修改状态为已上报
     * @param inspectNo 核查序号
     * @param status 状态
     * @return
     */
    int inspectReport(@Param("inspectNo") Long inspectNo,@Param("status") String status);

}