package com.tl.bjts.swgl.dzba.service;

import com.tl.bjts.swgl.dzba.model.domain.ExamineBusinessProfile;
import com.tl.bjts.swgl.dzba.model.domain.tree.DzbaClientCatalogFileVo;
import com.tl.bjts.swgl.dzba.model.dto.IdDTO;
import com.tl.bjts.swgl.dzba.model.dto.common.SwjgdmDTO;
import com.tl.bjts.swgl.dzba.model.dto.file.FileViewPdfDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.*;
import com.tl.bjts.swgl.dzba.model.dto.inspect.back.QueryInsepctBackDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.daily.*;
import com.tl.bjts.swgl.dzba.model.dto.inspect.edit.InspectTaskAddDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.InspectStatV2DTO;
import com.tl.bjts.swgl.dzba.model.vo.common.IdVO;
import com.tl.bjts.swgl.dzba.model.vo.file.FileViewPdfVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.*;
import com.tl.bjts.swgl.dzba.model.vo.inspect.back.InspectBackVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.daily.InspectDailyBaseinfoVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.daily.InspectDailyBusinessVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.daily.InspectDailyQueryVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.edit.InspectTaskOpenVO;
import com.tl.bjts.swgl.dzba.model.vo.interchange.InspectYjxxChangeVO;
import com.tl.bjts.swgl.dzba.model.vo.stat.StatInspectDailyMonthVO;
import com.tl.bjts.swgl.dzba.model.vo.stat.StatInspectDailySepVO;
import com.tl.bjts.swgl.dzba.model.vo.stat.StatInspectDailyVO;
import com.tl.common.ext.model.PageInfo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @描述: 日常审单核查服务接口
 * @作者: likun
 * @时间: 2022/1/19 17:40
 */
@Service
public interface IInspectDailyService {
    /**
     * 日常审单核查在办-查询列表
     * @param dailyQueryDTO InspectDailyQueryDTO
     * @return  List<InspectDailyProcessVO>
     */
    PageInfo listInspectDailyProcess(InspectDailyQueryDTO dailyQueryDTO);

    /**
     * 日常审单核查查询-查询列表
     * @param dailyQueryDTO InspectDailyQueryDTO
     * @return  List<InspectDailyQueryVO>
     */
    List<InspectDailyQueryVO> listInspectDailyQuery(InspectDailyQueryDTO dailyQueryDTO);

    /**
     * 日常审单核查查询-获取预警信息列表
     * @param id  日常审单核查业务序号
     * @return
     */
    List<InspectYjxxChangeVO> listInspectDailyYjxx(Long id);

    /**
     * 常审单核查查询-查询列表(记录数)
     * @param dailyQueryDTO InspectDailyQueryDTO
     * @return
     */
    Long countInspectDailyQuery(InspectDailyQueryDTO dailyQueryDTO);

    /**
     * 日常审单核查在办-操作栏查看-基本信息
     * @param dailyQueryDTO {nsrsbh,sbywzl,sbnypc}
     * @return InspectDailyBaseinfoVO
     */
    InspectDailyBaseinfoVO getInspectDailyBaseinfo(InspectDailyBaseinfoDTO dailyQueryDTO);

    /**
     * 获取日常审单核查-查看出口业务信息列表
     * @param dailyQueryDTO InspectDailyQueryDTO
     * @return  List<InspectDailyProcessVO>
     */
    List<InspectDailyBusinessVO> listInspectDailyDetails(InspectDailyQueryDTO dailyQueryDTO);

    /**
     * 从金三系统中获取申报年月批次列表
     * @param dto InspectGetSbnypcDTO
     * @return List<InspectSbnypcVO>
     */
    List<InspectSbnypcVO> listSbnypcFromJs(InspectGetSbnypcDTO dto);

    /**
     * 获取可用的出口业务列表
     * @param dto InspectBusinessAvailableDTO
     * @return List<InspectBusinessAvailableVO>
     */
    List<InspectBusinessAvailableVO> listBusinessAvaiable(InspectBusinessAvailableDTO dto);

    /**
     * 判断申报年月批次是否在开通单证备案前
     * @param dto  JudgeSbnypcApplyDTO {税号、申报日期}
     * @return 申报年月批次的申报日期是否在开通单证备案之前， Y:是  N:否
     */
    String judgeSbnypcApply(JudgeSbnypcApplyDTO dto);

    /**
     *  生成日常审单核查任务
     * @param dto InspectTaskAddDTO
     * @param czryMc 操作人员名称，用于赋值下达人
     * @return  日常审单核查业务序号
     */
    List<IdVO> addDailyBusiness(InspectTaskAddDTO dto, String czryMc);

    /**
     * 日常审单核查-查看业务信息
     * @param dto {日常审单核查业务序号}
     * @return
     */
    InspectTaskOpenVO viewDailyBusiness(IdDTO dto);

    /**
     * 日常审单核查-保存业务信息
     * @param dto {核查单证类型范围、备注}
     * @return
     */
    int saveDailyBusiness(InspectBusinessSaveDTO dto);

    /**
     * 日常审单核查-单笔下达
     * 1、如果企业开通单证备案，推送日常审单核查任务到企业端
     * 2、如果企业未开通单证备案，不推送任务到企业端，设置任务状态为已审核
     * @param dto DailyReleaseSingleDTO
     */
    void releaseSingleDailyBusiness(DailyReleaseSingleDTO dto);

    /**
     * 日常审单核查-单笔作废
     * 如果状态为未下达，直接修改edoc_examine_business表的作废标志、作废时间、作废人，
     * 状态为其他的状态(已下达、上报等)，不仅修改上面的字段，同时通知企业作废的任务
     * @param dto DailyReleaseSingleDTO
     */
    void withdrawSingleDailyBusiness(IdDTO dto);

    /**
     * 日常审单核查-单笔退回
     * @param dto DailyReleaseSingleDTO
     * @param czryMc
     */
    void backSingleDailyBusiness(InspectBackSingleDTO dto, String czryMc);

    /**
     *  日常审单核查、年度单证核查-退回前置
     * @param dto InspectBackPreDTO
     * @return
     */
    List<InspectBackPreVO> listBackInspectBusinessPre(InspectBackPreDTO dto);

    /**
     * 日常审单核查-批量下达
     * @param dto DailyReleaseBatchDTO
     */
    void releaseBatchDailyBusiness(DailyReleaseBatchDTO dto);

    /**
     * 日常审单核查-批量作废
     * @param dto InspectIdsDTO
     */
    void withdrawBatchDailyBusiness(InspectIdsDTO dto);

    /**
     * 日常审单核查-批量退回
     * @param dto InspectBackBatchDTO
     */
    void backBatchDailyBusiness(InspectBackBatchDTO dto);

    /**
     *  * 日常审单核查-操作栏(单笔审核-前置)
     *  获取核查记录和退免税额
     * @param dto IdDTO
     * @return InspectFinishPreVO
     */
    InspectFinishPreVO getExamineBusinessPre(IdDTO dto);

    /**
     * 日常审单核查-单笔审核
     * @param dto InspectExamineSingleDTO
     */
    void examineSingleDailyBusiness(InspectExamineSingleDTO dto);

    /**
     * 日常审单核查-批量审核
     * @param dto InspectExamineBatchDTO
     */
    void examineBatchDailyBusiness(InspectExamineBatchDTO dto);

    /**
     * 日常审单核查-单笔审核撤销
     * @param dto IdDTO
     */
    void examineRevokeSingleDailyBusiness(IdDTO dto);

    /**
     * 日常审单核查情况统计 -查询
     * @param dto InspectStatV2DTO
     * @return
     */
    List<StatInspectDailyVO> statInspectDaily(InspectStatV2DTO dto);

    /**
     *  审单核查情况(月度)统计
     * @param dto
     * @return
     */
    StatInspectDailyMonthVO statInspectDailyMonth(InspectStatV2DTO dto);

    /**
     * 日常审单核查情况(分户)统计 -查询
     * @param dto InspectStatV2DTO
     * @return
     */
    List<StatInspectDailySepVO> statInspectDailySeparate(InspectStatV2DTO dto);

    /**
     * 日常审单核查-重置预警信息
     * @param dto
     */
    void dailyResetYjxx(DailyYjxxResetDTO dto);

    /**
     * 获取info
     *  serviceImpl原有方法，开放service调用
     * @param id
     * @return
     */
    public ExamineBusinessProfile getIfExistExamineBusiness(Long id);

    /**
     * 校验用户与下达人是否一致
     *  serviceImpl原有方法，开放service调用
     * @param inspectNo
     * @param releaser
     * @param currentUser
     * @param opName
     */
    public void checkOpRight(Long inspectNo,String releaser,String currentUser,String opName);

    /**
     *  查询下达人列表
     * @param dto
     * @return
     */
    List<ReleaserVO> listReleaser(SwjgdmDTO dto);

    /**
     *  查询退回记录列表
     * @param dto  QueryInsepctBackDTO
     * @return
     */
    List<InspectBackVO> listInspectBack(QueryInsepctBackDTO dto);

    /**
     * 获取单证备案树结构
     * @param id 核查退回记录id
     * @return
     */
    DzbaClientCatalogFileVo viewBackFile(Long id);

    /**
     * 获取核查任务退回记录的树形结构数据
     * @return
     */
    List<InspectTreeVO> inspectBackTree(InspectBackTreeDTO dto);

    /**
     *  获取核查任务退回记录的单证文件数据
     * @param dto FileViewPdfDTO
     * @return FileViewPdfVO
     */
    FileViewPdfVO viewPdfForBackFile(FileViewPdfDTO dto);

    /**
     * 电子税务局特色管理-查询日上审单核查任务列表
     * @param nsrsbh 税号
     * @param content 内让
     * @return   List<RecordQueryVO>
     */
    String queryDailyTaskListForTsgl(String nsrsbh, String content);

    /**
     *  根据税号和核查序号获取单证类型范围
     * @param nsrsbh 税号
     * @param inspectNo 日常审单核查序号
     * @return
     */
    String getRangeByNsrsbhAndInspectNo(@Param("nsrsbh") String nsrsbh, @Param("inspectNo") Long inspectNo);

}
