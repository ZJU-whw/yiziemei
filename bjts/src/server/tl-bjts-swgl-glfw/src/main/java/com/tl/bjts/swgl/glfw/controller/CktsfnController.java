package com.tl.bjts.swgl.glfw.controller;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.dto.FnxxcxDTO;
import com.tl.bjts.swgl.glfw.model.dto.cktsfn.FndzClDTO;
import com.tl.bjts.swgl.glfw.model.vo.CktsfndzCxVO;
import com.tl.bjts.swgl.glfw.model.vo.Fnxxcx4ckVO;
import com.tl.bjts.swgl.glfw.model.vo.Fnxxcx4zgCxVO;
import com.tl.bjts.swgl.glfw.service.CktsfnService;
import com.tl.bjts.swgl.glfw.utils.PerConst;
import com.tl.bjts.swgl.glfw.utils.SnippetUtils;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.utils.BaseController;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-14
 * 描述：出口退税返纳对账
 */
@RestController
public class CktsfnController extends TLBaseController{


    @Autowired
    private CktsfnService cktsfnService;


    /**
     * 返纳征管查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("fnxxcx4zg/select")
    @RequiresPermissions(PerConst.F_TSFNCXZG_CX)
    public SimpleResult fnxxcx4zg(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        FnxxcxDTO dto =getParam(request.getInputStream(), FnxxcxDTO.class);
        PageHelper.startPage(dto.getPageNo(),dto.getPageSize());
        //获取列表数据
        List<Fnxxcx4zgCxVO> retList= proxy.transferDictCode2Name(cktsfnService.queryFnxxcx4zg(dto));
        //获取合计数据
        Map retSum = SnippetUtils.transformUpperCase(cktsfnService.queryFnxxcx4zgSum(dto));
        rtn.setData(dealPageInfoIncludeSum(retList,retSum));
        return rtn;
    }

    /**
     * 返纳征管 同步(去掉，以后同步通过etl)
     * @param request
     * @return
     * @throws Exception
     */
    @Deprecated
    @PostMapping("fnxxcx4zg/sync")
    @RequiresPermissions(PerConst.F_TSFNCXZG_TB)
    public SimpleResult fnxxcx4zgSync(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        cktsfnService.fnxxcx4zgsync();
        return rtn;
    }

    /**
     * 出口退税返纳对账查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("cktsfndz/select")
    @RequiresPermissions(PerConst.F_CKTSFNDZ_CX)
    public SimpleResult cktsfndz(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        FnxxcxDTO dto =getParam(request.getInputStream(), FnxxcxDTO.class);
        PageHelper.startPage(dto.getPageNo(),dto.getPageSize());
        //获取列表数据
        List<CktsfndzCxVO> retList= proxy.transferDictCode2Name(cktsfnService.queryFnDz(dto));
        //获取合计数据
        Map retSum = SnippetUtils.transformUpperCase(cktsfnService.queryFnDzSum(dto));
        rtn.setData(dealPageInfoIncludeSum(retList,retSum));
        return rtn;
    }
    /**
     * 出口退税返纳对账
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("cktsfndz/dz")
    @RequiresPermissions(PerConst.F_CKTSFNDZ_DZ)
    public SimpleResult cktsfndzDz(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        cktsfnService.cktsfndzDz();
        return rtn;
    }

    /**
     * 出口退税返纳对账查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("cktsfndz/clbz")
    @RequiresPermissions(PerConst.F_CKTSFNDZ_CX)
    public SimpleResult cktsfnClbz(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        FndzClDTO dto =getAndCheckParam(request.getInputStream(), FndzClDTO.class);
        cktsfnService.cktsfndzClbz(dto);
        return rtn;
    }

    /**
     * 退税返纳出口查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("fnxxcx4ck/select")
    @RequiresPermissions(PerConst.F_TSFNCXCK_CX)
    public SimpleResult fnxxcx4ck(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        FnxxcxDTO dto =getParam(request.getInputStream(), FnxxcxDTO.class);
        PageHelper.startPage(dto.getPageNo(),dto.getPageSize());
        //获取列表数据
        List<Fnxxcx4ckVO> retList= proxy.transferDictCode2Name(cktsfnService.queryFnxxcx4ck(dto));
        //获取合计数据
        Map retSum = SnippetUtils.transformUpperCase(cktsfnService.queryFnxxcx4ckSum(dto));
        rtn.setData(dealPageInfoIncludeSum(retList,retSum));
        return rtn;
    }
    /**
     * 退税返纳出口 同步(去掉，以后同步通过etl)
     * @param request
     * @return
     * @throws Exception
     */
    @Deprecated
    @PostMapping("fnxxcx4ck/sync")
    @RequiresPermissions(PerConst.FF_TSFNCXCK_TB)
    public SimpleResult fnxxcx4ckSync(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        cktsfnService.fnxxcx4cksync();
        return rtn;
    }
}