package com.tl.bjts.swgl.cxfw.controller;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.cxfw.model.SimpleResult;

import com.tl.bjts.swgl.cxfw.model.dto.SbxxDTO;
import com.tl.bjts.swgl.cxfw.model.dto.hdsj.FhcxDTO;
import com.tl.bjts.swgl.cxfw.model.dto.hdsj.HdqktjfxDTO;
import com.tl.bjts.swgl.cxfw.model.dto.hdsj.JshshDTO;
import com.tl.bjts.swgl.cxfw.model.vo.hdsjvo.FhxxVO;
import com.tl.bjts.swgl.cxfw.model.vo.hdsjvo.HdqktjfxVO;
import com.tl.bjts.swgl.cxfw.model.vo.hdsjvo.HdzbrwVo;
import com.tl.bjts.swgl.cxfw.model.vo.hdsjvo.JshshVO;
import com.tl.bjts.swgl.cxfw.model.vo.sbxxvo.SbxxFirstVO;
import com.tl.bjts.swgl.cxfw.service.SbQueryService;
import com.tl.bjts.swgl.cxfw.utils.PerConst;
import com.tl.bjts.swgl.cxfw.utils.SnippetUtils;
import com.tl.bjts.swgl.cxfw.utils.TlConst;
import com.tl.common.ext.utils.BaseController;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-08
 * 描述：     发函信息查询
 */
@RestController
public class FhQueryController extends TLBaseController{
    @Autowired
    SbQueryService sbQueryService;

    /**
     * 发函查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("fhcx")
    @RequiresPermissions(PerConst.F_FHCX_CX)
    public SimpleResult fhcx(HttpServletRequest request) throws IOException {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        FhcxDTO dto =getParam(request.getInputStream(), FhcxDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        List<FhxxVO> retList = proxy.transferDictCode2Name(sbQueryService.queryFhcxList(dto));
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     * 接收核实函查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("jshshcx")
    @RequiresPermissions(PerConst.F_JSHSHCX_CX)
    public SimpleResult jshshcx(HttpServletRequest request) throws IOException {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        JshshDTO dto =getParam(request.getInputStream(), JshshDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        List<JshshVO> retList = proxy.transferDictCode2Name(sbQueryService.queryJshshList(dto));
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }

    /**
     * 函调情况统计
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("hdqktjfx")
    @RequiresPermissions(PerConst.F_HDQKTJ_CX)
    public SimpleResult hdqktjfx(HttpServletRequest request) throws IOException {
        SimpleResult rtn = new SimpleResult();
        HdqktjfxDTO dto =getParam(request.getInputStream(), HdqktjfxDTO.class);
        HdqktjfxVO ret = sbQueryService.queryHdqktjfx(dto);
        rtn.setData(ret);
        return rtn;
    }


    /**
     * 函调在办任务查询
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("hdzbrwcx/first")
    public SimpleResult scqysbxxcx(HttpServletRequest request) throws IOException {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        FhcxDTO dto =getParam(request.getInputStream(), FhcxDTO.class);


        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());

        List<HdzbrwVo> hdzbrwVos = sbQueryService.queryHdzbrwcx(dto);
        //获取列表数据
        List<HdzbrwVo> retList= proxy.transferDictCode2Name(hdzbrwVos);
        //获取合计数据
        Map retSum = SnippetUtils.transformUpperCase(sbQueryService.queryHdzbrwcxSum(dto));
        rtn.setData(dealPageInfoIncludeSum(retList,retSum));
        return rtn;
    }
}
