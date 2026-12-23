package com.tl.bjts.swgl.dzba.controller;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.dzba.model.SimpleResult;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.InspectStatSbqDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.InspectStatV2DTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.InspectTjndV2DTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.InspectTjnyV2DTO;
import com.tl.bjts.swgl.dzba.model.vo.stat.*;
import com.tl.bjts.swgl.dzba.service.IInspectDailyService;
import com.tl.bjts.swgl.dzba.service.IInspectYearService;
import com.tl.common.ext.utils.BaseController;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * @描述: 日常审单核查、年度单证核查统计控制器
 * @作者: likun
 * @时间: 2022/1/19 17:48
 */
@RestController
@RequestMapping("stat")
public class StatController extends TLBaseController{
    @Autowired
    IInspectDailyService dailyService;
    @Autowired
    IInspectYearService yearService;

    /**
     * 日常审单核查情况统计 -查询
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("inspect/daily/list")
    public SimpleResult statInspectDaily(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectStatV2DTO dto = getParam(request.getInputStream(), InspectStatV2DTO.class);
        //获取列表数据
        List<StatInspectDailyVO> retList = dailyService.statInspectDaily(dto);
        rtn.setData(retList);
        return rtn;
    }

    /**
     * 审单核查情况(月度)统计 -查询
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("inspect/daily/month/list")
    public SimpleResult statInspectDailyMonth(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectStatV2DTO dto = getParam(request.getInputStream(), InspectStatV2DTO.class);
        //获取数据
        StatInspectDailyMonthVO vo = dailyService.statInspectDailyMonth(dto);
        rtn.setData(vo);
        return rtn;
    }

    /**
     * 日常审单核查情况(分户)统计 -查询
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("inspect/daily/separate/list")
    public SimpleResult statInspectDailySeparate(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        InspectStatV2DTO dto = getAndCheckParam(request.getInputStream(), InspectStatV2DTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表数据
        List<StatInspectDailySepVO> retList = proxy.transferDictCode2Name(dailyService.statInspectDailySeparate(dto));
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     * 年度单证核查工作考核统计 -查询
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("inspect/year/list")
    public SimpleResult statInspectYear(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectTjndV2DTO dto = getAndCheckParam(request.getInputStream(), InspectTjndV2DTO.class);
        //获取列表数据
        List<StatInspectYearVO> retList = yearService.statInspectYear(dto);
        rtn.setData(retList);
        return rtn;
    }

    /**
     * 单证备案推广情况统计 -查询
     *  2023-05-19 单证备案已完成全省的推广工作，进入持续应用阶段，该功能取消
     *  @param request
     *  @return
     *  @throws Exception
     */
    @Deprecated
    @SuppressWarnings("2023-05-19 单证备案已完成全省的推广工作，进入持续应用阶段，该功能取消")
    @PostMapping("inspect/spread/list")
    public SimpleResult statInspectSpread(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectTjnyV2DTO dto = getAndCheckParam(request.getInputStream(), InspectTjnyV2DTO.class);
        //获取列表数据
        List<StatInspectSpreadVO> retList = yearService.statInspectSpread(dto);
        rtn.setData(retList);
        return rtn;
    }

    /**
     * 备案单证数字化成果统计
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("inspect/outcome/list")
    public SimpleResult statInspectOutcome(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectStatSbqDTO dto = getAndCheckParam(request.getInputStream(), InspectStatSbqDTO.class);
        //获取列表数据
        List<StatInspectOutcomeVO> retList = yearService.statInspectOutcome(dto);
        rtn.setData(retList);
        return rtn;
    }

    /**
     * 备案单证数字化情况分析
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("inspect/analysis/list")
    public SimpleResult statInspectAnalysis(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectStatSbqDTO dto = getAndCheckParam(request.getInputStream(), InspectStatSbqDTO.class);
        //获取列表数据
        List<StatInspectAnalysisVO> retList = yearService.statInspectAnalysis(dto);
        rtn.setData(retList);
        return rtn;
    }

}
