package com.tl.bjts.swgl.dzba.dao;

import com.tl.bjts.swgl.dzba.model.domain.ExamineBusinessProfile;
import com.tl.bjts.swgl.dzba.model.domain.InspectBackIndexProfile;
import com.tl.bjts.swgl.dzba.model.dto.inspect.daily.InspectDailyQueryDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.StatGroupDTO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.InspectDzzsVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.ReleaserVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.daily.InspectDailyBusinessVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.daily.InspectDailyProcessVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.daily.InspectDailyQueryVO;
import com.tl.bjts.swgl.dzba.model.vo.interchange.InspectYjxxChangeVO;
import com.tl.bjts.swgl.dzba.model.vo.stat.StatInspectDailyMonthVO;
import com.tl.bjts.swgl.dzba.model.vo.stat.StatInspectDailySepVO;
import com.tl.bjts.swgl.dzba.model.vo.stat.StatInspectDailyVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.tl.bjts.swgl.dzba.model.vo.interchange.WlxxVO;

@Repository
public interface InspectDailyMapper {

    /**
     * 日常审单核查在办-查询-获取列表
     * @param dailyQueryDTO InspectDailyQueryDTO
     * @return List<InspectDailyProcessVO>
     */
    List<InspectDailyProcessVO> listInspectDailyProcess(InspectDailyQueryDTO dailyQueryDTO);

    /**
     * 日常审单核查询-查询-获取列表
     * @param dailyQueryDTO InspectDailyQueryDTO
     * @return List<InspectDailyQueryVO>
     */
    List<InspectDailyQueryVO> listInspectDailyQuery(InspectDailyQueryDTO dailyQueryDTO);

    /**
     * 日常审单核查在办-查询-获取记录数
     * @param dailyQueryDTO InspectDailyQueryDTO
     * @return
     */
    Long listInspectDailyProcess_Stat(InspectDailyQueryDTO dailyQueryDTO);

    /**
     * 日常审单核查查询-查询-获取记录数
     * @param dailyQueryDTO InspectDailyQueryDTO
     * @return
     */
    Long listInspectDailyQuery_Stat(InspectDailyQueryDTO dailyQueryDTO);

    /**
     *  获取 核查业务数，在办业务数，预警总数、已上报业务数
     * @param nsrsbh 税号
     * @param sbywzl 申报业务种类
     * @param sbnypc 申报年月批次
     * @param type 类型
     * @param releaser 下达人
     */
    Integer countInspectDailyProcess(@Param("nsrsbh") String nsrsbh, @Param("sbywzl") String sbywzl,
                                     @Param("sbnypc") String sbnypc, @Param("type") String type, @Param("releaser") String releaser);

    /**
     *  获取某个所属期批次下的总金额、总税额
     * @param nsrsbh 税号
     * @param sbywzl 申报业务种类
     * @param sbnypc 申报年月批次
     * @param type 金额、税额类型
     * @return
     */
    BigDecimal totalInspectDailyProcess(@Param("nsrsbh") String nsrsbh, @Param("sbywzl") String sbywzl, @Param("sbnypc") String sbnypc, @Param("type") String type);

    /**
     * 获取某个所属期批次下的非“已审核”下的最小逾期时间
     * @param nsrsbh 税号
     * @param sbywzl 申报业务种类
     * @param sbnypc 申报年月批次
     * @return
     */
    Date minOverduleInspectDailyProcess(@Param("nsrsbh") String nsrsbh, @Param("sbywzl") String sbywzl, @Param("sbnypc") String sbnypc);

    /**
     * 获取日常审单核查-查看出口业务信息列表
     * @param dailyQueryDTO InspectDailyQueryDTO
     * @return List<InspectDailyProcessVO>
     */
    List<InspectDailyBusinessVO> listInspectDailyDetails(InspectDailyQueryDTO dailyQueryDTO);

    /**
     * 获取日常审单核查-查看出口业务信息列表-记录数
     * @param dailyQueryDTO
     * @return
     */
    Long listInspectDailyDetails_Stat(InspectDailyQueryDTO dailyQueryDTO);

    /**
     * 根据主键更新退回的数据，包括退回次数、退回原因
     * @param profile
     * @return
     */
    int updateBackByPrimaryKey(ExamineBusinessProfile profile);

    /**
     *  根据税号和报关单号获取单证助手中的核查意见备注信息
     * @param nsrsbh 税号
     * @param entryId 报关单号
     * @return
     */
    List<InspectDzzsVO> getDzzsRemark(@Param("nsrsbh") String nsrsbh, @Param("entryId") String entryId);

    /**
     *  查询预警：新增业务情况说明表记录
     * @param nsrsbh 税号
     * @param entryId 报关单号
     * @return
     */
    int countYjXzywsm(@Param("nsrsbh") String nsrsbh, @Param("entryId") String entryId);

    /**
     * 上报-修改状态为已上报
     * @param id 日常审单核查业务序号
     * @param status 状态
     * @return
     */
    int inspectReport(@Param("id") Long id,@Param("status") String status);

    /**
     * 获取日常审单核查预警信息
     * @param inspectNo 日常审单核查序号
     * @return 预警信息列表
     */
    List<InspectYjxxChangeVO> listInspectDailyYjxx(@Param("inspectNo") Long inspectNo);

    /**
     * 日常审单核查情况统计 -查询
     * @param qxdm 权限代码
     * @return
     */
    List<StatInspectDailyVO> statInspectDaily(@Param("qxdm") String qxdm,
                                              @Param("timeStart") Date timeStart,
                                              @Param("timeEnd") Date timeEnd);

    /**
     * 日常审单核查情况统计 -查询
     * @param dto StatGroupDTO
     * @return
     */
    List<StatInspectDailyMonthVO.StatData> statInspectDailyMonth(StatGroupDTO dto);

    /**
     * 日常审单核查情况(分户)统计-查询    --已核查
     * @param qxdm 权限代码
     * @param timeStart 起始时间
     * @param timeEnd 截止时间
     * @param flglcd 分类管理等级
     * @param jsmode 退税计算方式
     * @param statusList 视为已核查的status
     * @param dbUserTssh tl_tssh库前缀
     * @return
     */
    List<StatInspectDailySepVO> statInspectDailySeparate(@Param("qxdm") String qxdm,
                                                         @Param("timeStart") Date timeStart,
                                                         @Param("timeEnd") Date timeEnd,
                                                         @Param("flglcd") String flglcd,
                                                         @Param("jsmode") String jsmode,
                                                         @Param("statusList") List<String> statusList,
                                                         @Param("dbUserTssh") String dbUserTssh);

    /**
     * 日常审单核查情况(分户)统计-查询    --未核查
     * @param qxdm 权限代码
     * @param timeStart 起始时间
     * @param timeEnd 截止时间
     * @param flglcd 分类管理等级
     * @param jsmode 退税计算方式
     * @param statusList 视为已核查的status
     * @param dbUserTssh tl_tssh库前缀
     * @return
     */
    List<StatInspectDailySepVO> statInspectDailySeparateWhc(@Param("qxdm") String qxdm,
                                                         @Param("timeStart") Date timeStart,
                                                         @Param("timeEnd") Date timeEnd,
                                                         @Param("flglcd") String flglcd,
                                                         @Param("jsmode") String jsmode,
                                                         @Param("statusList") List<String> statusList,
                                                         @Param("dbUserTssh") String dbUserTssh);

    /**
     *  查询下达人列表
     * @param swjgdm 税务机关代码
     * @return
     */
    List<ReleaserVO> listReleaser(@Param("swjgdm") String swjgdm);

    /**
     *  根据税号和报关单号查询用于退回的单证文件信息列表
     * @param nsrsbh 税号
     * @param entryId 报关单号
     * @return 用于退回的单证文件信息列表
     */
    List<InspectBackIndexProfile> selectFileIndexForBack(@Param("nsrsbh") String nsrsbh, @Param("entryId") String entryId);

    /**
     * 根据报关单号查询物流信息是否存在
     * @param entryId 报关单号（18位）
     * @param djxh
     * @return 记录数 >0 表示存在
     */
    int countCkllfxByEntryId(@Param("entryId") String entryId, String djxh);

    /**
     * 根据报关单号查询物流信息
     *
     * @param djxh
     * @param entryId 报关单号（18位）
     * @param wlxxlyDmHc
     * @return 物流信息VO
     */
    WlxxVO getCkllfxByEntryId(@Param("djxh") String djxh, @Param("entryId") String entryId, @Param("wlxxlyDmHc") String wlxxlyDmHc);

}