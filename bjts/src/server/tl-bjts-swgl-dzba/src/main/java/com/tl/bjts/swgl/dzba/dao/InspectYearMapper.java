package com.tl.bjts.swgl.dzba.dao;

import com.tl.bjts.swgl.dzba.model.domain.InspectBusinessProfile;
import com.tl.bjts.swgl.dzba.model.dto.inspect.year.InspectYearQueryDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.year.ProjectBusinessQueryDTO;
import com.tl.bjts.swgl.dzba.model.vo.dm.GbxxVO;
import com.tl.bjts.swgl.dzba.model.vo.dm.HgspVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.stat.StatLcxxSimpleVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.year.*;
import com.tl.bjts.swgl.dzba.model.vo.stat.StatInspectAnalysisVO;
import com.tl.bjts.swgl.dzba.model.vo.stat.StatInspectOutcomeVO;
import com.tl.bjts.swgl.dzba.model.vo.stat.StatInspectYearVO;
import com.tl.bjts.swgl.dzba.model.vo.stat.StatRecordInfoVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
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
     * 年度单证核查立项-记录数
     * @param yearQueryDTO InspectYearQueryDTO
     * @return
     */
    Long listInspectYearProject_Stat(InspectYearQueryDTO yearQueryDTO);

    /**
     *  获取审核人员列表
     * @param swjgdm 税务机关代码
     * @return
     */
    List<InspectorVO> listInspector(@Param("swjgdm") String swjgdm);

    /**
     * 是否存在审核人
     * @param swjgdm 税务机关代码
     * @param czryDm 操作人员代码或名称
     * @return
     */
    int countInspector(@Param("swjgdm") String swjgdm, @Param("czryDm") String czryDm);

    /**
     *  上报-修改状态为已上报
     * @param status 年度单证核查业务序号
     * @param status 状态
     * @return
     */
    int inspectReport(@Param("id") Long id,@Param("status") String status);

    /**
     * 获取年度单证核查项目-出口业务信息列表
     * @param dto ProjectBusinessQueryDTO
     * @return
     */
    List<ProjectBusinessVO> listProjectBusiness(ProjectBusinessQueryDTO dto);

    /**
     * 获取年度单证核查项目-出口业务信息列表(记录数)
     * @param dto ProjectBusinessQueryDTO
     * @return
     */
    Long listProjectBusiness_Stat(ProjectBusinessQueryDTO dto);

    /**
     * 根据主键更新退回的数据，包括退回次数、退回原因
     * @param profile
     * @return
     */
    int updateBackByPrimaryKey(InspectBusinessProfile profile);

    /**
     * 年度单证核查审核、复核-查询列表
     * @param yearQueryDTO InspectYearQueryDTO
     * @return List<InspectYearQueryVO>
     */
    List<InspectYearQueryVO> listInspectYearQuery(InspectYearQueryDTO yearQueryDTO);

    /**
     * 年度单证核查审核、复核-查询列表(记录数)
     * @param yearQueryDTO InspectYearQueryDTO
     * @return
     */
    Long listInspectYearQuery_Stat(InspectYearQueryDTO yearQueryDTO);

    /**
     * 获取商品代码列表
     * @param spdm 商品代码
     * @param dbUserBjts 局端bjts同户名前缀
     * @return
     */
    List<HgspVO> listHgsp(@Param("spdm") String spdm, @Param("dbUserBjts") String dbUserBjts);

    /**
     *  获取海关商品信息
     * @param spdm 商品代码
     * @param dbUserBjts 局端bjts同户名前缀
     * @return
     */
    HgspVO getHgsp(@Param("spdm") String spdm, @Param("dbUserBjts") String dbUserBjts);

    /**
     * 取国别信息
     * @param gbxx 国别信息，可以是国别代码或者国别名称
     * @return
     */
    GbxxVO getGbInfo(@Param("gbxx") String gbxx);

    /**
     * 获取某个权限税务机关下的申报户数
     * @param qxdm  权限税务机关代码
     * @param timeStart  申报时间起
     * @param timeEnd  申报时间止
     * @param dbUserTssh  局端tssh用户前缀
     * @return 申报总户数
     */
    Integer countAllSbHs(@Param("qxdm") String qxdm, @Param("timeStart") Date timeStart, @Param("timeEnd") Date timeEnd, @Param("dbUserTssh") String dbUserTssh);

    /**
     * 获取某个权限税务机关下的流程信息，包含申报批次数、申报退免税额
     * @param qxdm 权限税务机关代码
     * @param timeStart 申报时间起
     * @param timeEnd 申报时间止
     * @param dbUserTssh  局端tssh用户前缀
     * @return
     */
    @Deprecated
    @SuppressWarnings("该查询已作废")
    StatLcxxSimpleVO statLcxxSimple(@Param("qxdm") String qxdm, @Param("timeStart") Date timeStart, @Param("timeEnd") Date timeEnd, @Param("dbUserTssh") String dbUserTssh);

    /**
     * 统计项目相关信息
     * @param qxdm 权限税务机关代码
     * @param timeStart 发放开始时间
     * @param timeEnd 发放结束时间
     * @return
     */
    StatInspectYearVO statInspectProject(@Param("qxdm") String qxdm, @Param("timeStart") Date timeStart, @Param("timeEnd") Date timeEnd);

    /**
     * 统计项目下业务信息
     * @param qxdm 权限税务机关代码
     * @param timeStart 发放开始时间
     * @param timeEnd 发放结束时间
     * @return
     */
    StatInspectYearVO statInspectBusiness(@Param("qxdm") String qxdm,
                                          @Param("timeStart") Date timeStart,
                                          @Param("timeEnd") Date timeEnd);

    /**
     *  根据税务机关获取备案退免税额信息
     * @param qxdm 权限税务机关代码
     * @param timeStart 备案时间起
     * @param timeEnd 备案时间止
     * @param dbUserBjts 局端bjts同户名前缀
     * @return
     */
    StatRecordInfoVO statRecordSe(@Param("qxdm") String qxdm,
                                  @Param("timeStart") Date timeStart,
                                  @Param("timeEnd") Date timeEnd,
                                  @Param("dbUserBjts") String dbUserBjts);

    /**
     *  根据税务机关获取已备案总户数
     * @param qxdm 权限税务机关代码
     * @param timeStart 备案时间起
     * @param timeEnd 备案时间止
     * @param dbUserBjts 局端bjts同户名前缀
     * @return
     */
    Integer statYbaZhs(@Param("qxdm") String qxdm,
                       @Param("timeStart") Date timeStart,
                       @Param("timeEnd") Date timeEnd,
                       @Param("dbUserBjts") String dbUserBjts);

    /**
     *  根据税务机关获取备案业务笔数信息
     * @param qxdm 权限税务机关代码
     * @param timeStart 备案时间起
     * @param timeEnd 备案时间止
     * @param dbUserBjts 局端bjts同户名前缀
     * @return
     */
    StatRecordInfoVO statRecordYwbs(@Param("qxdm") String qxdm,
                                  @Param("timeStart") Date timeStart,
                                  @Param("timeEnd") Date timeEnd,
                                    @Param("dbUserBjts") String dbUserBjts);

    /**
     *  根据税务机关获取备案批次数信息
     * @param qxdm 权限税务机关代码
     * @param timeStart 备案时间起
     * @param timeEnd 备案时间止
     * @param dbUserBjts 局端bjts同户名前缀
     * @return
     */
    StatRecordInfoVO statRecordPcs(@Param("qxdm") String qxdm,
                                    @Param("timeStart") Date timeStart,
                                    @Param("timeEnd") Date timeEnd,
                                   @Param("dbUserBjts") String dbUserBjts);

    /**
     * 根据登记序号获取企业规模
     * @param djxh 登记序号
     * @param dbUserTssh 局端tssh用户前缀
     * @return 企业规模
     */
    String getQygmByDjxh(@Param("djxh") String djxh, @Param("dbUserTssh") String dbUserTssh);

    /**
     *  备案单证数字化成果统计-获取上年活跃户数
     * @param qxdm 权限代码
     * @param preLengthGroupSwjgdm 根据税务机关前几位分组的税务机关长度
     * @param dbUserTssh 局端tssh用户前缀
     * @return
     */
    List<StatInspectOutcomeVO> getSnhyhsOutcome(@Param("qxdm") String qxdm,
                                                @Param("preLengthGroupSwjgdm") Integer preLengthGroupSwjgdm,
                                                @Param("dbUserTssh") String dbUserTssh);

    /**
     *  备案单证数字化成果统计-开通备案户数
     * @param qxdm 权限代码
     * @param preLengthGroupSwjgdm 根据税务机关前几位分组的税务机关长度
     * @param dbUserTssh 局端tssh用户前缀
     * @return
     */
    List<StatInspectOutcomeVO> getKtbahsOutcome(@Param("qxdm") String qxdm,
                                                @Param("preLengthGroupSwjgdm") Integer preLengthGroupSwjgdm,
                                                @Param("dbUserTssh") String dbUserTssh);

    /**
     *  备案单证数字化成果统计-备案情况(本年新增备案情况、累计备案情况)
     * @param qxdm 权限代码
     * @param preLengthGroupSwjgdm 根据税务机关前几位分组的税务机关长度
     * @param dbUserTssh 局端tssh用户前缀
     * @return
     */
    List<StatInspectOutcomeVO> getBaqkOutcome(@Param("qxdm") String qxdm,
                                              @Param("preLengthGroupSwjgdm") Integer preLengthGroupSwjgdm,
                                              @Param("dbUserTssh") String dbUserTssh);

    /**
     *  案单证数字化情况分析
     * @param qxdm 权限代码
     * @param preLengthGroupSwjgdm 根据税务机关前几位分组的税务机关长度
     * @param sbqqDate 申报期起
     * @param sbqzDate 申报期止
     * @param dbUserTssh 局端tssh用户前缀
     * @return
     */
    List<StatInspectAnalysisVO> getInspectAnalysis(@Param("qxdm") String qxdm,
                                                   @Param("preLengthGroupSwjgdm") Integer preLengthGroupSwjgdm,
                                                   @Param("sbqqDate") Date sbqqDate,
                                                   @Param("sbqzDate") Date sbqzDate,
                                                   @Param("dbUserTssh") String dbUserTssh);
}