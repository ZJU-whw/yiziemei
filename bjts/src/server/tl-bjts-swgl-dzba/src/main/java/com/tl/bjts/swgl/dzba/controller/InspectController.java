package com.tl.bjts.swgl.dzba.controller;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.dzba.model.SimpleResult;
import com.tl.bjts.swgl.dzba.model.dto.inspect.*;
import com.tl.bjts.swgl.dzba.model.dto.inspect.edit.*;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.InspectSeparateStatDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.InspectTaskStatDTO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.*;
import com.tl.bjts.swgl.dzba.model.vo.inspect.edit.*;
import com.tl.bjts.swgl.dzba.model.vo.inspect.stat.InspectDistrictStatVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.stat.InspectSeparateStatVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.stat.InspectTaskStatVO;
import com.tl.bjts.swgl.dzba.service.IInspectService;
import com.tl.common.ext.utils.AnnoUtil;
import com.tl.common.ext.utils.BaseController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * @描述: 核查任务控制器(1.0版本)
 * 2022年5月后1.0版本切换为新版本，新版本在InspectDailyController和InspectYearController,
 * 该类除了部分入口使用，例如获取纳税人，申报批次、查看核查文件等，其他功能取消
 * @作者: likun
 * @时间: 2021/3/8 16:07
 */
@RestController
@RequestMapping("inspect")
public class InspectController extends TLBaseController{
    private  final Logger logger = LoggerFactory.getLogger(InspectController.class);

    @Autowired
    IInspectService inspectService;

    /**
     * 核查任务查询
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("list")
    public SimpleResult queryInspectList(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        InspectQueryDTO dto = getParam(request.getInputStream(), InspectQueryDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表数据
        List<InspectQueryVO> retList = proxy.transferDictCode2Name(inspectService.queryInspectList(dto));
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     * 核查任务批量下达
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("release/batch")
    public SimpleResult releaseBatch(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectReleaseBatchDTO dto = getAndCheckParam(request.getInputStream(), InspectReleaseBatchDTO.class);
        inspectService.inspectReleaseBatch(dto);
        return rtn;
    }

    /**
     * 核查任务单笔下达
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("release/single")
    public SimpleResult releaseSingle(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectReleaseSingleDTO dto = getAndCheckParam(request.getInputStream(), InspectReleaseSingleDTO.class);
        inspectService.inspectReleaseSingle(dto,true);
        return rtn;
    }

    /**
     * 删除核查任务
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("task/delete")
    public SimpleResult inspectTaskDelete(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectNoDTO dto = getAndCheckParam(request.getInputStream(), InspectNoDTO.class);
        inspectService.inspectTaskDelete(dto);
        return rtn;
    }

    /**
     * 根据企业标识获取企业信息
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("nsrxx/get")
    public SimpleResult inspectGetNsrxx(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        InspectQybsDTO dto = getAndCheckParam(request.getInputStream(), InspectQybsDTO.class);
        rtn.setData( proxy.transferDictCode2Name(inspectService.inspectGetNsrxx(dto)));
        return rtn;
    }

    /**
     * 创建核查任务主表和明细表
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("task/add")
    public SimpleResult inspectTaskAdd(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectTaskAddDTO dto = getAndCheckParam(request.getInputStream(), InspectTaskAddDTO.class);
        inspectService.inspectTaskAdd(dto);
        return rtn;
    }

    /**
     * 打开核查任务页面
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("task/open")
    public SimpleResult inspectTaskOpen(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectTaskOpenDTO dto = getParam(request.getInputStream(), InspectTaskOpenDTO.class);
        //获取列表数据
        InspectTaskOpenVO vo = inspectService.inspectTaskOpen(dto);
        rtn.setData(vo);
        return rtn;
    }

    /**
     * 获取申报年月下的申报批次
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("task/available/sbpcs")
    public SimpleResult inspectAvailavleSbpcs(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectAvailableSbpcsDTO dto = getAndCheckParam(request.getInputStream(), InspectAvailableSbpcsDTO.class);
        //获取列表数据
        rtn.setData(inspectService.inspectAvailavleSbpcs(dto));
        return rtn;
    }

    /**
     * 查询可用出口业务数据
     *  @param request
     *  @return
     *  @throws Exception
     */
    @Deprecated
    @SuppressWarnings("该功能已取消")
    @PostMapping("task/available/list")
    public SimpleResult inspectAvailavleList(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectAvailableListDTO dto = getAndCheckParam(request.getInputStream(), InspectAvailableListDTO.class);

        //获取列表数据
        List<InspectAvailableListVO> retList = inspectService.inspectAvailavleList(dto);
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     * 核查任务-保存单证任务
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("task/save")
    public SimpleResult inspectTaskSave(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectTaskSaveDTO dto = getAndCheckParam(request.getInputStream(), InspectTaskSaveDTO.class);
        inspectService.inspectTaskSave(dto);
        return rtn;
    }

    /**
     * 核查任务-核查退回
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("task/back")
    public SimpleResult inspectTaskBack(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectTaskBackDTO dto = getAndCheckParam(request.getInputStream(), InspectTaskBackDTO.class);
        inspectService.inspectTaskBack(dto);
        return rtn;
    }

    /**
     * 核查任务-核查撤回(为了保持统一，已改为删除)
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("task/withdraw")
    public SimpleResult inspectTaskWithdraw(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectNoDTO dto = getAndCheckParam(request.getInputStream(), InspectNoDTO.class);
        inspectService.inspectTaskWithdraw(dto,true);
        return rtn;
    }

    /**
     * 获取某笔核查任务的核查状态
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("view/status")
    public SimpleResult inspectViewStatus(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectNoDTO dto = getAndCheckParam(request.getInputStream(), InspectNoDTO.class);
        //获取列表数据
        rtn.setData(inspectService.inspectViewStatus(dto));
        return rtn;
    }

    /**
     * 调用单证助手-预览文件
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("view/second")
    public SimpleResult inspectViewSecond(HttpServletRequest request) throws Exception {
        //改为文档助手
        SimpleResult rtn = new SimpleResult();
        InspectViewSecondDTO dto = getParam(request.getInputStream(), InspectViewSecondDTO.class);
        rtn.setData(inspectService.getCatalogTree(dto));
        return rtn;
    }

    /**
     * 单证核查情况查询（已核查结束）
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("review/list")
    public SimpleResult queryInspecReviewtList(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        InspectReviewQueryDTO dto = getParam(request.getInputStream(), InspectReviewQueryDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表数据
        List<InspectReviewQueryVO> retList = proxy.transferDictCode2Name(inspectService.queryInspectReviewList(dto));
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     * 单证核查结果分类统计-查询
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("stat/list")
    @Deprecated
    @SuppressWarnings("该功能已取消")
    public SimpleResult queryInspectStatList(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectTaskStatDTO dto = getAndCheckParam(request.getInputStream(), InspectTaskStatDTO.class);
        //获取列表数据
        List<InspectTaskStatVO> retList = inspectService.queryInspectStatList(dto);
        rtn.setData(retList);
        return rtn;
    }

    /**
     * 分户核查统计-查询
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("stat/separate/list")
    @Deprecated
    @SuppressWarnings("该功能已取消")
    public SimpleResult queryInspectSeparateStatList(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        InspectSeparateStatDTO dto = getAndCheckParam(request.getInputStream(), InspectSeparateStatDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表数据

        List<InspectSeparateStatVO> retList = AnnoUtil.transferResult(proxy.transferDictCode2Name(inspectService.queryInspectSeparateStatList(dto)));
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     * 核查任务-核查结束前置
     *  获取核查记录和退免税额
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("finish/pre")
    public SimpleResult inspectFinishPre(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        InspectNoDTO dto = getAndCheckParam(request.getInputStream(), InspectNoDTO.class);
        rtn.setData(proxy.transferDictCode2Name(inspectService.getInspectFinishPre(dto,true)));
        return rtn;
    }

    /**
     * 核查任务-审核结束
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("finish")
    public SimpleResult inspectFinish(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectFinishDTO dto = getAndCheckParam(request.getInputStream(), InspectFinishDTO.class);
        inspectService.inspectFinish(dto);
        return rtn;
    }

    /**
     * 核查任务-审核撤销
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("finish/withdraw")
    public SimpleResult inspectFinishWithdraw(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectNoDTO dto = getAndCheckParam(request.getInputStream(), InspectNoDTO.class);
        inspectService.inspectFinishWithdraw(dto);
        return rtn;
    }

    /**
     * 核查任务-获取核查单证类型树
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("tree")
    public SimpleResult inspectTree(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectTreeDTO dto = getAndCheckParam(request.getInputStream(), InspectTreeDTO.class);
        rtn.setData(inspectService.inspectTree(dto));
        return rtn;
    }

    /**
     * 获取纳税人信息列表(模糊获取)
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("nsrxx/list")
    public SimpleResult nsrxxList(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectQybsDTO dto = getAndCheckParam(request.getInputStream(), InspectQybsDTO.class);
        rtn.setData( inspectService.nsrxxList(dto));
        return rtn;
    }

    /**
     * 各地区单证备案情况统计-查询
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("stat/district/list")
    @Deprecated
    @SuppressWarnings("该功能已取消")
    public SimpleResult queryInspectDistrictStatList(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        //获取列表数据
        List<InspectDistrictStatVO> retList = inspectService.queryInspectDistrictStatList();
        rtn.setData(retList);
        return rtn;
    }

}
