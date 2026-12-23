package com.tl.bjts.swgl.dzba.service;

import com.tl.bjts.swgl.dzba.model.dto.IdDTO;
import com.tl.bjts.swgl.dzba.model.dto.common.SwjgdmDTO;
import com.tl.bjts.swgl.dzba.model.dto.dm.GbxxDTO;
import com.tl.bjts.swgl.dzba.model.dto.dm.SpdmDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.*;
import com.tl.bjts.swgl.dzba.model.dto.inspect.edit.InspectTaskAddDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.InspectStatSbqDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.InspectStatV2DTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.InspectTjndV2DTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.InspectTjnyV2DTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.year.*;
import com.tl.bjts.swgl.dzba.model.dto.interchange.NsrsbhDTO;
import com.tl.bjts.swgl.dzba.model.vo.dm.GbxxVO;
import com.tl.bjts.swgl.dzba.model.vo.dm.HgspVO;
import com.tl.bjts.swgl.dzba.model.vo.file.FileViewPdfVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.InspectFinishPreVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.edit.InspectTaskOpenVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.year.*;
import com.tl.bjts.swgl.dzba.model.vo.stat.StatInspectAnalysisVO;
import com.tl.bjts.swgl.dzba.model.vo.stat.StatInspectOutcomeVO;
import com.tl.bjts.swgl.dzba.model.vo.stat.StatInspectSpreadVO;
import com.tl.bjts.swgl.dzba.model.vo.stat.StatInspectYearVO;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;
import java.util.List;

/**
 * @描述: 年度单证核查服务接口
 * @作者: likun
 * @时间: 2022/1/19 17:45
 */
@Service
public interface IInspectYearService {
    /**
     * 年度单证核查立项-查询列表
     * @param yearQueryDTO InspectYearQueryDTO
     * @return  List<InspectYearProjectVO>
     */
    List<InspectYearProjectVO> listInspectYearProject(InspectYearQueryDTO yearQueryDTO);

    /**
     * 年度单证核查立项-查询列表(记录数)
     * @param dailyQueryDTO InspectDailyQueryDTO
     * @return
     */
    Long countInspectYearProject(InspectYearQueryDTO dailyQueryDTO);

    /**
     * 获取审核人员信息列表
     * @param dto SwjgdmDTO{税务机关代码}
     * @return 审核人信息{代码、名称}
     */
    List<InspectorVO> listInspector(SwjgdmDTO dto);

    /**
     * 年度单证核查立项-单笔分配
     * @param dto ProjectAssignSingleDTO
     */
    void assignSingleProject(ProjectAssignSingleDTO dto);

    /**
     * 年度单证核查立项-批量分配
     * @param dto ProjectAssignBatchDTO
     */
    void assignBatchProject(ProjectAssignBatchDTO dto);

    /**
     * 年度单证核查立项-单笔立项
     * @param idDTO IdDTO
     */
    String approveSingleProject(IdDTO idDTO);

    /**
     * 年度单证核查立项-单笔分配
     * @param dto IdDTO
     */
    void voidSingleProject(IdDTO dto);

    /**
     * 年度单证核查立项-批量分配
     * @param dto InspectIdsDTO
     */
    void voidBatchProject(InspectIdsDTO dto);

    /**
     * 年度单证核查立项-单笔删除
     * @param dto IdDTO
     */
    void delSingleProject(IdDTO dto);

    /**
     * 年度单证核查立项-批量删除
     * @param dto InspectIdsDTO
     */
    void delBatchProject(InspectIdsDTO dto);

    /**
     * 获取年度单证核查项目-基础信息
     * @param idDTO {年度单证核查项目序号}
     * @return 年度单证核查项目基础信息
     */
    InspectProjectBaseinfoVO getInspectProjectBaseinfo(IdDTO idDTO);

    /**
     * 获取年度单证核查项目-出口业务信息列表
     * @param dto ProjectBusinessQueryDTO
     * @return List<ProjectBusinessVO>
     */
    List<ProjectBusinessVO> listProjectBusiness(ProjectBusinessQueryDTO dto);

    /**
     * 获取年度单证核查项目-基础信息
     * @param dto {税号}
     * @return 年度单证核查项目基础信息
     */
    ProjectBaseinfoAddVO getProjectBaseinfo4Add(NsrsbhDTO dto);

    /**
     *  生成年度核查项目，并抽取业务数据
     * @param dto ProjectBusinessAddDTO
     */
    ProjectBusinessAddVO addProjectAndBusiness(ProjectBusinessAddDTO dto);

    /**
     * 生成年度单证核查业务
     * @param dto InspectTaskAddDTO
     */
    void addYearBusiness(InspectTaskAddDTO dto);

    /**
     * 年度单证核查-查看业务信息
     * @param dto {日常审单核查业务序号}
     * @return
     */
    InspectTaskOpenVO viewInspectBusiness(IdDTO dto);

    /**
     * 年度单证核查-保存业务信息
     * @param dto {核查单证类型范围、备注}
     * @return
     */
    int saveInspectBusiness(InspectBusinessSaveDTO dto);

    /**
     *  年度单证核查出口业务数据-单笔删除
     * @param dto IdDTO{单证核查业务序号}
     */
    void delSingleInspectBusiness(IdDTO dto);

    /**
     *  年度单证核查出口业务数据-批量删除
     * @param dto InspectIdsDTO{单证核查业务序号,以逗号隔开}
     */
    void delBatchInspectBusiness(InspectIdsDTO dto);

    /**
     *  年度单证核查出口业务数据-单笔退回
     * @param dto InspectBackSingleDTO{单证核查业务序号，退回原因}
     */
    void backSingleInspectBusiness(InspectBackSingleDTO dto);

    /**
     *  年度单证核查出口业务数据-批量退回
     * @param dto InspectBackBatchDTO{单证核查业务序号,以逗号隔开,退回原因}
     */
    void backBatchInspectBusiness(InspectBackBatchDTO dto);

    /**
     *  年度单证核查-操作栏(单笔审核-前置)
     *  获取核查记录和退免税额
     * @param dto IdDTO
     * @return InspectFinishPreVO
     */
    InspectFinishPreVO getExamineBusinessPre(IdDTO dto);

    /**
     * 年度单证核查-单笔审核
     * @param dto InspectExamineSingleDTO{审核结论、审核意见}
     */
    void examineSingleInspectBusiness(InspectExamineSingleDTO dto);

    /**
     * 年度单证核查-批量审核
     * @param dto InspectExamineBatchDTO{审核结论、审核意见}
     */
    void examineBatchInspectBusiness(InspectExamineBatchDTO dto);

    /**
     * 年度单证核查-单笔审核撤销
     * @param dto IdDTO
     */
    void examineRevokeSingleInspectBusiness(IdDTO dto);

    /**
     * 年度单证核查审核、复核-查询列表
     * @param yearQueryDTO InspectYearQueryDTO
     * @return  List<InspectYearQueryVO>
     */
    List<InspectYearQueryVO> listInspectYearQuery(InspectYearQueryDTO yearQueryDTO);

    /**
     * 年度单证核查审核、复核-查询列表(记录数)
     * @param yearQueryDTO InspectYearQueryDTO
     * @return
     */
    Long countInspectYearQuery(InspectYearQueryDTO yearQueryDTO);

    /**
     * 年度单证核查审核-单笔核查完成
     * @param singleDTO ProjectExamineSingleDTO
     */
    void projectExamineSingle(ProjectExamineSingleDTO singleDTO);

    /**
     *  年度单证核查审核-核查完成前置服务
     * @param dto InspectIdsDTO
     * @return ProjectExaminePreVO
     */
    ProjectExaminePreVO projectExaminePre(InspectIdsDTO dto);

    /**
     * 年度单证核查审核-核查完成(批量-多条)-前置-校验
     *  校验是否存在有问题的业务明细
     * @param dto
     */
    String projectExamineBatchCheck(InspectIdsDTO dto);

    /**
     * 年度单证核查审核-批量核查完成
     * @param batchDTO ProjectExamineBatchDTO
     */
    void projectExamineBatch(ProjectExamineBatchDTO batchDTO);

    /**
     * 年度单证核查审核-单笔核查完成
     * @param singleDTO ProjectIssueSingleDTO
     */
    void projectIssueSingle(ProjectIssueSingleDTO singleDTO);

    /**
     * 年度单证核查审核-单笔核查完成
     * @param batchDTO ProjectIssueBatchDTO
     */
    void projectIssueBatch(ProjectIssueBatchDTO batchDTO);

    /**
     * 年度单证核查审核-单笔核查完成
     * @param singleDTO {项目序号、复核意见}
     */
    void projectReviewSingle(ProjectReviewSingleDTO singleDTO);

    /**
     * 年度单证核查审核-批量核查完成
     * @param batchDTO  {项目序号集合、复核意见}
     */
    void projectReviewBatch(ProjectReviewBatchDTO batchDTO);

    /**
     * 年度单证核查审核-单笔退回
     * @param singleDTO {项目序号、复核意见}
     */
    void projectReviewBackSingle(ProjectReviewSingleDTO singleDTO);

    /**
     * 年度单证核查审核-批量退回
     * @param batchDTO  {项目序号集合、复核意见}
     */
    void projectReviewBackBatch(ProjectReviewBatchDTO batchDTO);

    /**
     * 查看税务事项通知书/核查项目报告
     * @param dto ProjectFileViewDTO
     * @return base64编码的文件流
     */
    FileViewPdfVO projectFileView(ProjectFileViewDTO dto);

    /**
     *  下载项目立项模板文件
     * @param response
     */
    void projectApproveDownload(HttpServletResponse response) throws IOException;

    /**
     *  导入年度单证核查项目
     * @param in 文件输入流
     */
    List <ProjectBusinessAddVO> projectImportExcel(InputStream in);

    /**
     *  根据商品代码获取商品信息
     * @param spdmDTO {商品代码}
     * @return
     */
    List<HgspVO> listHgsp(SpdmDTO spdmDTO);

    /**
     *  获取国别信息
     * @param gbxxDTO {国别代码或国别名称}
     * @return
     */
    GbxxVO getGbxx(GbxxDTO gbxxDTO);

    /**
     *  根据税务机关获取参数配置列表
     * @return
     */
    List<InspectConfigureVO> listConfigure();

    /**
     * 保存参数配置列表
     * @param dto InspectConfigureDTO
     */
    void saveConfigure(InspectConfigureDTO dto);

    /**
     * 年度单证核查工作考核统计 -查询
     * @param dto InspectTjndV2DTO
     * @return
     */
    List<StatInspectYearVO> statInspectYear(InspectTjndV2DTO dto) throws ParseException;

    /**
     * 单证备案推广情况统计 -查询
     * @param dto InspectTjnyV2DTO
     * @return
     */
    List<StatInspectSpreadVO> statInspectSpread(InspectTjnyV2DTO dto) throws ParseException;

    /**
     * 备案单证数字化成果统计
     * @param dto InspectStatSbqDTO
     * @return
     * @throws ParseException
     */
    List<StatInspectOutcomeVO> statInspectOutcome(InspectStatSbqDTO dto) throws ParseException;

    /**
     * 备案单证数字化情况分析
     * @param dto
     * @return
     * @throws ParseException
     */
    List<StatInspectAnalysisVO> statInspectAnalysis(InspectStatSbqDTO dto) throws ParseException;

    /**
     * 电子税务局特色管理-查询年度专项核查项目列表
     * @param nsrsbh 税号
     * @param content 内容
     * @return   List<RecordQueryVO>
     */
    String queryYearProjectListForTsgl(String nsrsbh, String content);

    /**
     * 电子税务局特色管理-查询年度专项核查业务列表
     * @param nsrsbh 税号
     * @param content 内容
     * @return   List<RecordQueryVO>
     */
    String queryYearBusinessListForTsgl(String nsrsbh, String content);

    /**
     * 电子税务局特色管理-查看税务事项通知书
     * @param nsrsbh 税号
     * @param content 内容
     * @return   List<RecordQueryVO>
     */
    String getProjectFile(String nsrsbh, String content);

    /**
     * 根据年度专项核查业务序号获取核查范围
     * @param inspectNo 年度专项核查业务序号
     * @return
     */
    String getRangeByInspectNo(Long inspectNo);

}
