package com.tl.bjts.swgl.dzba.controller;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.SimpleResult;
import com.tl.bjts.swgl.dzba.model.SysUser;
import com.tl.bjts.swgl.dzba.model.domain.ExamineBusinessProfile;
import com.tl.bjts.swgl.dzba.model.domain.tree.DzbaClientCatalogFileVo;
import com.tl.bjts.swgl.dzba.model.dto.IdDTO;
import com.tl.bjts.swgl.dzba.model.dto.IdPageDTO;
import com.tl.bjts.swgl.dzba.model.dto.common.SwjgdmDTO;
import com.tl.bjts.swgl.dzba.model.dto.file.FileViewPdfDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.*;
import com.tl.bjts.swgl.dzba.model.dto.inspect.back.QueryInsepctBackDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.daily.*;
import com.tl.bjts.swgl.dzba.model.dto.inspect.edit.InspectTaskAddDTO;
import com.tl.bjts.swgl.dzba.model.vo.common.IdVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.InspectBusinessAvailableVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.InspectSbnypcVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.ReleaserVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.back.InspectBackVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.daily.InspectDailyBaseinfoVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.daily.InspectDailyBusinessVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.daily.InspectDailyQueryVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.edit.InspectTaskOpenVO;
import com.tl.bjts.swgl.dzba.model.vo.interchange.InspectYjxxChangeVO;
import com.tl.bjts.swgl.dzba.service.IInspectDailyService;
import com.tl.bjts.swgl.dzba.service.impl.CommonService;
import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.utils.BaseController;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @描述: 日常审查核查控制器
 * @作者: likun
 * @时间: 2022/1/19 17:32
 */
@RestController
@RequestMapping("inspect/daily")
public class InspectDailyController extends TLBaseController{
    @Autowired
    IInspectDailyService dailyService;

    @Autowired
    private CommonService commonService;

    /**
     * 日常审单核查在办-获取列表
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("process/list")
    public SimpleResult listInspectDailyProcess(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        InspectDailyQueryDTO dto = getParam(request.getInputStream(), InspectDailyQueryDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表数据
        PageInfo pageInfo = dailyService.listInspectDailyProcess(dto);
        proxy.transferDictCode2Name(pageInfo.getRows());
        rtn.setData(pageInfo);
        return rtn;
    }

    /**
     * 日常审单核查在办-基础信息
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("process/view/baseinfo")
    public SimpleResult getInspectDailyBaseinfo(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectDailyBaseinfoDTO dto = getAndCheckParam(request.getInputStream(), InspectDailyBaseinfoDTO.class);

        //获取日常审单核查-基础信息
        InspectDailyBaseinfoVO baseinfoVO = dailyService.getInspectDailyBaseinfo(dto);
        rtn.setData(baseinfoVO);
        return rtn;
    }

    /**
     * 日常审单核查在办-查看出口业务信息列表
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("process/view/details")
    public SimpleResult listInspectDailyDetails(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        InspectDailyQueryDTO dto = getAndCheckParam(request.getInputStream(), InspectDailyQueryDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取日常审单核查-查看出口业务信息列表
        List<InspectDailyBusinessVO> retList = proxy.transferDictCode2Name(dailyService.listInspectDailyDetails(dto));
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }


    /**
     *  从金三系统中获取申报年月批次列表
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/sbnypc/list")
    public SimpleResult listSbnypcFromJs(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectGetSbnypcDTO dto = getAndCheckParam(request.getInputStream(), InspectGetSbnypcDTO.class);
        List<InspectSbnypcVO> sbnypcs = dailyService.listSbnypcFromJs(dto);
        rtn.setData(sbnypcs);
        return rtn;
    }

    /**
     *  获取可用出口业务数据
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/avaiable/list")
    public SimpleResult listBusinessAvaiable(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectBusinessAvailableDTO dto = getAndCheckParam(request.getInputStream(), InspectBusinessAvailableDTO.class);
        List<InspectBusinessAvailableVO> retList = dailyService.listBusinessAvaiable(dto);
        rtn.setData(retList);
        return rtn;
    }

    /**
     *  判断申报年月批次是否在开通单证备案前
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("sbnypc/apply/judge")
    public SimpleResult judgeSbnypcApply(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        JudgeSbnypcApplyDTO dto = getAndCheckParam(request.getInputStream(), JudgeSbnypcApplyDTO.class);
        rtn.setData( dailyService.judgeSbnypcApply(dto));
        return rtn;
    }

    /**
     *  生成日常审单核查业务
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/add")
    public SimpleResult addDailyBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectTaskAddDTO dto = getAndCheckParam(request.getInputStream(), InspectTaskAddDTO.class);
        SysUser sysUser = commonService.getCurrentUser();
        List<IdVO> list = dailyService.addDailyBusiness(dto, sysUser.getCzryMc());
        rtn.setData(list);
        return rtn;
    }

    /**
     *  日常审单核查-查看业务信息
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/view")
    public SimpleResult viewDailyBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        IdDTO dto = getAndCheckParam(request.getInputStream(), IdDTO.class);
        InspectTaskOpenVO data = dailyService.viewDailyBusiness(dto);
        rtn.setData(data);
        return rtn;
    }

    /**
     *  日常审单核查-保存业务信息
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/save")
    public SimpleResult saveDailyBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectBusinessSaveDTO dto = getAndCheckParam(request.getInputStream(), InspectBusinessSaveDTO.class);
        this.checkOpRight(TlConstUtil.OPNAME_SAVE, dto.getId());
        dailyService.saveDailyBusiness(dto);
        return rtn;
    }

    /**
     *  日常审单核查-单笔下达
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/release/single")
    public SimpleResult releaseSingleDailyBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        DailyReleaseSingleDTO dto = getAndCheckParam(request.getInputStream(), DailyReleaseSingleDTO.class);
        this.checkOpRight(TlConstUtil.OPNAME_RELEASE, dto.getId());
        dailyService.releaseSingleDailyBusiness(dto);
        return rtn;
    }

    /**
     *  日常审单核查-批量下达
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/release/batch")
    public SimpleResult releaseBatchDailyBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        DailyReleaseBatchDTO dto = getAndCheckParam(request.getInputStream(), DailyReleaseBatchDTO.class);
        String[] ids = dto.getIds().split(",");
        List<Long> idList = Arrays.stream(ids).map(Long::valueOf).collect(Collectors.toList());
        this.checkOpRight(TlConstUtil.OPNAME_RELEASE, idList.stream().toArray(Long[]::new));
        dailyService.releaseBatchDailyBusiness(dto);
        return rtn;
    }

    /**
     *  日常审单核查-单笔作废
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/withdraw/single")
    public SimpleResult withdrawSingleDailyBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        IdDTO dto = getAndCheckParam(request.getInputStream(), IdDTO.class);
        dailyService.withdrawSingleDailyBusiness(dto);
        return rtn;
    }

    /**
     *  日常审单核查-批量作废
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/withdraw/batch")
    public SimpleResult withdrawBatchDailyBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectIdsDTO dto = getAndCheckParam(request.getInputStream(), InspectIdsDTO.class);
        dailyService.withdrawBatchDailyBusiness(dto);
        return rtn;
    }

    /**
     *  日常审单核查、年度单证核查-退回前置
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/back/pre")
    public SimpleResult backInspectBusinessPre(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectBackPreDTO dto = getAndCheckParam(request.getInputStream(), InspectBackPreDTO.class);
        rtn.setData(dailyService.listBackInspectBusinessPre(dto));
        return rtn;
    }

    /**
     *  日常审单核查-单笔退回
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/back/single")
    public SimpleResult backSingleDailyBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectBackSingleDTO dto = getAndCheckParam(request.getInputStream(), InspectBackSingleDTO.class);
        dailyService.backSingleDailyBusiness(dto, commonService.getCurrentUser().getCzryMc());
        return rtn;
    }

    /**
     *  日常审单核查-批量退回
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/back/batch")
    public SimpleResult backBatchDailyBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectBackBatchDTO dto = getAndCheckParam(request.getInputStream(), InspectBackBatchDTO.class);
        dailyService.backBatchDailyBusiness(dto);
        return rtn;
    }
    /**
     *  日常审单核查-审核前置-获取相关的信息
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/examine/single/pre")
    public SimpleResult examineSinglePreDailyBusiness(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        IdDTO dto = getAndCheckParam(request.getInputStream(), IdDTO.class);
        rtn.setData(proxy.transferDictCode2Name(dailyService.getExamineBusinessPre(dto)));
        return rtn;
    }

    /**
     *  日常审单核查-单笔审核
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/examine/single")
    public SimpleResult examineSingleDailyBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectExamineSingleDTO dto = getAndCheckParam(request.getInputStream(), InspectExamineSingleDTO.class);
        dailyService.examineSingleDailyBusiness(dto);
        return rtn;
    }

    /**
     *  日常审单核查-批量审核
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/examine/batch")
    public SimpleResult examineBatchDailyBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectExamineBatchDTO dto = getAndCheckParam(request.getInputStream(), InspectExamineBatchDTO.class);
        dailyService.examineBatchDailyBusiness(dto);
        return rtn;
    }

    /**
     *  日常审单核查-审核撤销
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("business/examine/revoke/single")
    public SimpleResult examineRevokeSingleDailyBusiness(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        IdDTO dto = getAndCheckParam(request.getInputStream(), IdDTO.class);
        dailyService.examineRevokeSingleDailyBusiness(dto);
        return rtn;
    }

    /**
     * 日常审单核查查询-获取列表
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("query/list")
    public SimpleResult listInspectDailyQuery(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        InspectDailyQueryDTO dto = getAndCheckParam(request.getInputStream(), InspectDailyQueryDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表数据
        List<InspectDailyQueryVO> retList = proxy.transferDictCode2Name(dailyService.listInspectDailyQuery(dto));
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     * 日常审单核查查询-获取预警信息列表
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("yjxx/list")
    public SimpleResult listInspectDailyYjxx(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        IdPageDTO dto = getAndCheckParam(request.getInputStream(), IdPageDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表数据
        List<InspectYjxxChangeVO> retList = proxy.transferDictCode2Name(dailyService.listInspectDailyYjxx(dto.getId()));
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     *  日常审单核查-重置预警信息
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("yjxx/reset")
    public SimpleResult dailyResetYjxx(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        DailyYjxxResetDTO dto = getAndCheckParam(request.getInputStream(), DailyYjxxResetDTO.class);
        dailyService.dailyResetYjxx(dto);
        return rtn;
    }

    /**
     *  获取下达人列表
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("releaser/list")
    public SimpleResult listReleaser(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        SwjgdmDTO dto = getAndCheckParam(request.getInputStream(), SwjgdmDTO.class);
        //获取列表数据
        List<ReleaserVO> retList = dailyService.listReleaser(dto);
        rtn.setData(retList);
        return rtn;
    }

    /**
     * 查询退回记录列表
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("back/list")
    public SimpleResult listInspectBack(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        QueryInsepctBackDTO dto = getAndCheckParam(request.getInputStream(), QueryInsepctBackDTO.class);
        //获取列表数据
        List<InspectBackVO> retList = dailyService.listInspectBack(dto);
        rtn.setData(retList);
        return rtn;
    }

    /**
     * 查询退回单证
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("back/file/view")
    public SimpleResult viewBackFile(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        IdDTO dto = getAndCheckParam(request.getInputStream(), IdDTO.class);
        //获取数据
        DzbaClientCatalogFileVo vo  = dailyService.viewBackFile(dto.getId());
        rtn.setData(vo);
        return rtn;
    }


    /**
     * 获取核查任务退回记录的树形结构数据
     *   使用场景：税务局内部以更换大量信创系统的办公电脑，原单证备案功能中预览单证需要使用到单证助手，
     *   而单证助手短期内无法完成信创系统的适配，需要改造此处的使用方案，通过WEB端处理
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("back/tree")
    public SimpleResult inspectBackTree(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        InspectBackTreeDTO dto = getAndCheckParam(request.getInputStream(), InspectBackTreeDTO.class);
        rtn.setData(dailyService.inspectBackTree(dto));
        return rtn;
    }

    /**
     * 获取核查任务退回记录的单证文件数据
     *   使用场景：税务局内部以更换大量信创系统的办公电脑，原单证备案功能中预览单证需要使用到单证助手，
     *   而单证助手短期内无法完成信创系统的适配，需要改造此处的使用方案，通过WEB端处理
     *  @param request
     *  @return
     *  @throws Exception
     */
    @PostMapping("back/file/viewPdf")
    public SimpleResult viewPdfForBackFile(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        FileViewPdfDTO dto = getAndCheckParam(request.getInputStream(), FileViewPdfDTO.class);
        rtn.setData(dailyService.viewPdfForBackFile(dto));
        return rtn;
    }


    /**--------------------------------private method-----------------------------------*/

    /**
     * 校验用户及下单人
     * @param opName 校验名
     * @param itemIdList 校验数据idlist
     * @return
     */
    private void checkOpRight(String opName, Long... itemIdList) {
        if (null != itemIdList && itemIdList.length > 0) {
            SysUser sysUser = commonService.getCurrentUser();
            for (Long itemId : itemIdList) {
                ExamineBusinessProfile info = dailyService.getIfExistExamineBusiness(itemId);
                dailyService.checkOpRight(itemId, info.getReleaser(), sysUser.getCzryMc(), opName);
            }
        } else {
            throw new BusinessException("业务编号不能为空");
        }
    }
}
