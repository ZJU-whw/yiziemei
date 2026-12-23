package com.tl.bjts.swgl.glfw.controller;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.dto.LcslidDTO;
import com.tl.bjts.swgl.glfw.model.dto.cdgl.CddzfxglCxDTO;
import com.tl.bjts.swgl.glfw.model.dto.cdgl.CdsqSzfxDTO;
import com.tl.bjts.swgl.glfw.model.dto.cdgl.CdsqzhcxDTO;
import com.tl.bjts.swgl.glfw.model.dto.cdgl.CdsqzhcxThirdDTO;
import com.tl.bjts.swgl.glfw.service.CdService;
import com.tl.bjts.swgl.glfw.utils.PerConst;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.utils.BaseController;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-16
 * 描述：     撤单管理控制器
 */
@RestController
public class CdController extends TLBaseController{

    @Autowired
    private  CdService cdService;

    /**
     * 撤单申请综合查询-查询(一级)
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("cdsqzhcx/select/first")
    @RequiresPermissions(PerConst.F_CDSQZHCX_CX)
    public SimpleResult cdsqzhcxSelectFirst(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        CdsqzhcxDTO dto =getParam(request.getInputStream(), CdsqzhcxDTO.class);
        PageHelper.startPage(dto.getPageNo(),dto.getPageSize());
        PageInfo pageInfo=dealPageInfo(proxy.transferDictCode2Name(cdService.queryCdsqzhcx(dto)));
        rtn.setData(pageInfo);
        return rtn;
    }


    /**
     * 撤单申请综合查询-查询(二级)
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("cdsqzhcx/select/second")
    @RequiresPermissions(PerConst.F_CDSQZHCX_CX)
    public SimpleResult cdsqzhcxSelectSecond(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        LcslidDTO dto =getParam(request.getInputStream(), LcslidDTO.class);
        rtn.setData(cdService.queryCdsqzhcxSecond(dto));
        return rtn;
    }

    /**
     * 撤单申请综合查询-查询(三级)
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("cdsqzhcx/select/third")
    @RequiresPermissions(PerConst.F_CDSQZHCX_CX)
    public SimpleResult cdsqzhcxSelectThird(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        CdsqzhcxThirdDTO dto =getParam(request.getInputStream(), CdsqzhcxThirdDTO.class);
        PageInfo pageInfo=dealPageInfo(proxy.transferDictCode2Name(cdService.queryCdsqzhcxThird(dto)));
        rtn.setData(pageInfo);
        return rtn;
    }


    /**
     * 撤单申请综合查询-设置放行
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("cdsqzhcx/szfx")
    @RequiresPermissions(PerConst.F_CDDZFXGL_SZFX)
    public SimpleResult cdsqzhcxSzfx(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        CdsqSzfxDTO dto =getAndCheckParam(request.getInputStream(), CdsqSzfxDTO.class);
        cdService.cdsqzhcxSzfx(dto);
        return rtn;
    }

    /**
     * 撤单单证放行管理-查询 一级
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("cddzfxgl/select/first")
    @RequiresPermissions(PerConst.F_CDDZFXGL_CX)
    public SimpleResult cddzfxglSelectFirst(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        CddzfxglCxDTO dto =getParam(request.getInputStream(), CddzfxglCxDTO.class);
        PageInfo pageInfo=dealPageInfo(proxy.transferDictCode2Name(cdService.queryCddzfxglCxFirst(dto)));

        rtn.setData(pageInfo);
        return rtn;
    }
    /**
     * 撤单单证放行管理-查询 二级
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("cddzfxgl/select/second")
    @RequiresPermissions(PerConst.F_CDDZFXGL_CX)
    public SimpleResult cddzfxglSelectSecond(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        CddzfxglCxDTO dto =getParam(request.getInputStream(), CddzfxglCxDTO.class);
        rtn.setData(proxy.transferDictCode2Name(cdService.queryCddzfxglCxSecond(dto)));
        return rtn;
    }

}
