package com.tl.bjts.swgl.cxfw.controller;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.dto.NrsdjnoDTO;
import com.tl.bjts.swgl.cxfw.model.dto.QyxxDTO;
import com.tl.bjts.swgl.cxfw.model.vo.QyBasisInfoVo;
import com.tl.bjts.swgl.cxfw.service.impl.BasisService;
import com.tl.bjts.swgl.cxfw.utils.PerConst;
import com.tl.common.ext.utils.BaseController;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.apache.shiro.authz.annotation.RequiresRoles;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-12-12
 * 描述：     企业信息查询控制器
 */
@RestController
public class QyxxController extends TLBaseController{


    @Autowired
    BasisService basisService;

    @PostMapping("qyxxcx/first")
    @RequiresPermissions(PerConst.F_QYXXCX_CX)
    public SimpleResult qyxx(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        QyxxDTO dto =getParam(request.getInputStream(), QyxxDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        List<QyBasisInfoVo> retList = proxy.transferDictCode2Name(basisService.queryQyxx(dto));
        rtn.setData(dealPageInfo(retList));
        return rtn;
    }


    @PostMapping("qyxxcx/second")
    @RequiresPermissions(PerConst.F_QYXXCX_CX)
    public SimpleResult qyxxMx(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        NrsdjnoDTO dto =getAndCheckParam(request.getInputStream(), NrsdjnoDTO.class);
        rtn.setData(basisService.queryQyxxSecond(dto.getNsrdj_no()));
        return rtn;
    }


}
