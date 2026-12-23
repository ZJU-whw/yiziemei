package com.tl.bjts.swgl.dzba.service;

import com.tl.bjts.swgl.dzba.model.domain.tree.DzbaClientCatalogFileVo;
import com.tl.bjts.swgl.dzba.model.dto.inspect.*;
import com.tl.bjts.swgl.dzba.model.dto.inspect.edit.*;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.InspectSeparateStatDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.InspectTaskStatDTO;
import com.tl.bjts.swgl.dzba.model.vo.common.NsrxxListVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.*;
import com.tl.bjts.swgl.dzba.model.vo.inspect.edit.*;
import com.tl.bjts.swgl.dzba.model.vo.inspect.stat.InspectDistrictStatVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.stat.InspectSeparateStatVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.stat.InspectTaskStatVO;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @描述: 核查管理服务接口(1.0版本)
 * @作者: likun
 * @时间: 2021/3/12 17:12
 */
@Service
public interface IInspectService {
    /**
     * 查询核查任务列表
     * @param dto InspectQueryDTO
     * @return   List<InspectQueryVO>
     */
    List<InspectQueryVO> queryInspectList(InspectQueryDTO dto);

    /**
     * 查询核查任务记录数
     * @param dto InspectQueryDTO
     * @return 记录数
     */
    Long queryInspectCount(InspectQueryDTO dto);

    /**
     * 核查任务批量下达
     * @param dto InspectReleaseBatchDTO
     */
    void inspectReleaseBatch(InspectReleaseBatchDTO dto);

    /**
     * 核查任务单笔下达
     * @param dto InspectReleaseSingleDTO
     * @param  checkInspectSubExist  校验核查任务明细表是否存在已经被选择的数据(单笔下达时需要选择，批量下达时不需要)
     * @return  true:下达成功  false:下达失败
     */
    Boolean inspectReleaseSingle(InspectReleaseSingleDTO dto,boolean checkInspectSubExist);

    /**
     * 删除核查任务
     * @param dto InspectNoDTO
     */
    void inspectTaskDelete(InspectNoDTO dto);

    /**
     * 根据企业标识获取企业信息
     * @param dto
     * @return
     */
    InspectQybsVO inspectGetNsrxx(InspectQybsDTO dto);

    /**
     * 创建核查任务主表和明细表
     * @param dto
     * @return
     */
    void inspectTaskAdd(InspectTaskAddDTO dto);

    /**
     * 进入核查任务页面
     * @param dto InspectTaskOpenDTO
     * @return InspectTaskOpenVO
     */
    InspectTaskOpenVO inspectTaskOpen(InspectTaskOpenDTO dto);

    /**
     * 查询可选的报关单池
     * @param dto InspectAvailableListDTO
     * @return List<InspectAvailableListVO>
     */
    List<InspectAvailableListVO> inspectAvailavleList(InspectAvailableListDTO dto);

    /**
     * 获取申报年月下的申报批次
     * @param dto InspectAvailableSbpcsDTO
     * @return InspectAvailableSbpcsVO
     */
    InspectAvailableSbpcsVO inspectAvailavleSbpcs(InspectAvailableSbpcsDTO dto);

    /**
     * 核查任务-保存单证类型范围
     * @param dto InspectTaskSaveDTO
     * @return
     */
    int inspectTaskSave(InspectTaskSaveDTO dto);

    /**
     * 核查任务-核查退回
     * @param dto InspectTaskBackDTO
     * @return
     */
    void inspectTaskBack(InspectTaskBackDTO dto);

    /**
     * 核查任务-核查撤回
     * @param dto InspectNoDTO
     * @return
     */
    void inspectTaskWithdraw(InspectNoDTO dto, Boolean needCheck);

    /**
     * 转换核查类型代码为名称
     * @param rangeCode 核查类型代码（以逗号隔开）
     * @return 核查类型名称(以逗号隔开)
     */
    String transferInspectRange(String rangeCode);

    /**
     * 获取核查任务状态
     * @param dto InspectNoDTO
     * @return InspectViewStatusVO
     */
    InspectViewStatusVO inspectViewStatus(InspectNoDTO dto);

    /**
     * 查询单证审核情况记录（已核查结束）
     * @param dto InspectReviewQueryDTO
     * @return   List<InspectReviewQueryVO>
     */
    List<InspectReviewQueryVO> queryInspectReviewList(InspectReviewQueryDTO dto);

    /**
     * 查询单证审核情况记录数
     * @param dto InspectReviewQueryDTO
     * @return 记录数
     */
    Long queryInspectReviewCount(InspectReviewQueryDTO dto);

    /**
     * 核查任务统计-查询
     * @param dto InspectTaskStatDTO
     * @return  List<InspectTaskStatVO>
     */
    List<InspectTaskStatVO> queryInspectStatList(InspectTaskStatDTO dto);

    /**
     * 分户核查统计-查询
     * @param dto InspectSeparateStatDTO
     * @return List<InspectSeparateStatVO>
     */
    List<InspectSeparateStatVO> queryInspectSeparateStatList(InspectSeparateStatDTO dto);

    /**
     *  * 核查任务-核查结束前置
     *  获取核查记录和退免税额
     * @param dto InspectNoDTO
     * @param checkOpRight 校验是否拥有操作权限
     * @return InspectFinishPreVO
     */
    InspectFinishPreVO getInspectFinishPre(InspectNoDTO dto,boolean checkOpRight);

    /**
     *  审核结束
     * @param dto InspectFinishDTO
     */
    void inspectFinish(InspectFinishDTO dto);

    /**
     * 审核撤销
     * @param dto InspectNoDTO
     */
    void inspectFinishWithdraw(InspectNoDTO dto);

    /**
     * 获取单证备案树结构
     * @param dto InspectViewSecondDTO
     * @return
     */
    DzbaClientCatalogFileVo getCatalogTree(InspectViewSecondDTO dto);

    /**
     * 获取单证类型树
     * @return
     */
    List<InspectTreeVO> inspectTree(InspectTreeDTO dto);

    /**
     * 获取纳税人信息
     * @param dto InspectQybsDTO
     * @return
     */
    List<NsrxxListVO> nsrxxList(InspectQybsDTO dto);

    /**
     * 各地区单证备案情况统计返回
     * @return  List<InspectDistrictStatVO>
     */
    List<InspectDistrictStatVO> queryInspectDistrictStatList();

}
