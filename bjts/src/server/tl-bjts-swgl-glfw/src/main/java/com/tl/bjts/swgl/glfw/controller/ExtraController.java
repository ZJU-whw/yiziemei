package com.tl.bjts.swgl.glfw.controller;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.ResultCode;
import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.dto.extra.TszbcsDTO;
import com.tl.bjts.swgl.glfw.model.vo.extra.*;
import com.tl.bjts.swgl.glfw.service.ExtraService;
import com.tl.bjts.swgl.glfw.service.impl.CommonService;
import com.tl.bjts.swgl.glfw.utils.PerConst;
import com.tl.bjts.swgl.glfw.utils.SnippetUtils;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.utils.AnnoUtil;
import com.tl.common.ext.utils.BaseController;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 描述:附加的控制器
 * 1、退税指标测算
 * 作者 likun
 * 时间 2020-06-04 13:57
 */
@RestController
@RequestMapping("extra")
public class ExtraController extends TLBaseController{
    @Autowired
    ExtraService extraService;
    @Autowired
    CommonService commonService;

    /**
     * 退税指标测算调表-查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("tszbcs/cx/list")
    @RequiresPermissions(PerConst.F_TSZBCS_CX_CX)
    public SimpleResult tszbcsCxList(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        TszbcsDTO dto =getParam(request.getInputStream(), TszbcsDTO.class);
        if (StringUtils.isBlank(dto.getTjnd())){
            throw new BusinessException("查询条件【年份】不能为空");
        }
        if(StringUtils.isBlank(dto.getTjyf())  &&  StringUtils.isBlank(dto.getQybs())){
            throw new BusinessException("查询条件【月份】和【企业标识】不能同时为空");
        }
        //添加用户的权限税务机关
        if (StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }

        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表数据
        List<TszbcsListVO> retList = proxy.transferDictCode2Name(AnnoUtil.transferResult(extraService.queryTszbcsList(dto)));
        //获取合计数据
        Map retSum = SnippetUtils.transformUpperCase(extraService.queryTszbcsListSum(dto));
        rtn.setData(dealPageInfoIncludeSum(retList,retSum));
        return rtn;
    }

    /**
     * 退税指标测算调表-上报状态-查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("tszbcs/cx/sbzt")
    @RequiresPermissions(PerConst.F_TSZBCS_SBZT_CX)
    public SimpleResult tszbcsCxSbzt(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        TszbcsDTO dto =getParam(request.getInputStream(), TszbcsDTO.class);
        if (StringUtils.isBlank(dto.getTjnd())){
            throw new BusinessException("查询条件【年份】不能为空");
        }
        if(StringUtils.isBlank(dto.getTjyf())){
            throw new BusinessException("查询条件【月份】不能为空");
        }
        //添加用户的权限税务机关
        if (StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }

        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表数据
        List<TszbcsSbztVO> retList= proxy.transferDictCode2Name(AnnoUtil.transferResult(extraService.queryTszbcsSbzt(dto)));

        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     * 退税指标测算调表-订单变动情况统计-查询(该功能已经暂停使用)
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("tszbcs/tj/ddbdqk")
    @RequiresPermissions(PerConst.F_TSZBCS_TJ4DDBD_CX)
    @Deprecated
    public SimpleResult tszbcsTjDdbdqk(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        TszbcsDTO dto =getParam(request.getInputStream(), TszbcsDTO.class);
        if (StringUtils.isBlank(dto.getTjnd())){
            throw new BusinessException("查询条件【统计年度】不能为空");
        }
        //添加用户的权限税务机关
        if (StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }

        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表数据
        List<TszbcsTjDdbdVO> retList= AnnoUtil.transferResult(extraService.statTszbcsDdbz(dto));

        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     * 退税指标测算调表-退税需求情况统计-查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("tszbcs/tj/tsxqqk")
    @RequiresPermissions(PerConst.F_TSZBCS_TJ4TSXQ_CX)
    public SimpleResult tszbcsTjTsxqqk(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        TszbcsDTO dto =getParam(request.getInputStream(), TszbcsDTO.class);
        if (StringUtils.isBlank(dto.getTjnd())){
            throw new BusinessException("查询条件【统计年度】不能为空");
        }
        //添加用户的权限税务机关
        if (StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }

        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表数据
        List<TszbcsTjTsxqVO> retList= AnnoUtil.transferResult(extraService.statTszbcsTsxq(dto));

        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     * 退税指标测算调表-使用情况统计-查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("tszbcs/tj/syqk")
    @RequiresPermissions(PerConst.F_TSZBCS_SYQK_CX)
    public SimpleResult tszbcsTjSyqk(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        TszbcsDTO dto =getParam(request.getInputStream(), TszbcsDTO.class);
        if (StringUtils.isBlank(dto.getTjnd())){
            throw new BusinessException("查询条件【统计年度】不能为空");
        }

        if(StringUtils.isBlank(dto.getTjyf())){
            throw new BusinessException("查询条件【月份】不能为空");
        }
        //添加用户的权限税务机关
        if (StringUtils.isBlank(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }

        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        //获取列表数据
        List<TszbcsTjSyqkVO> retList= AnnoUtil.transferResult(extraService.statTszbcsSyqk(dto));

        rtn.setData(dealPageInfo(retList));
        return rtn;
    }
}
