package com.tl.bjts.swgl.glfw.controller;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.ResultCode;
import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.dto.flglpdzb.FlglpdzbDTO;
import com.tl.bjts.swgl.glfw.model.dto.xtrz.XtczrzDTO;
import com.tl.bjts.swgl.glfw.model.dto.xtrz.XttbrzDTO;
import com.tl.bjts.swgl.glfw.service.FlglpdzbService;
import com.tl.bjts.swgl.glfw.utils.PerConst;
import com.tl.common.ext.utils.BaseController;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

/**
 * 作者:     李坤
 * 创建时间： 2020-02-11
 * 描述：     分类管理评定指标（基础信息统计、动态提醒查询）
 */
@RestController
public class FlglpdzbController extends TLBaseController{
    private  final Logger logger = LoggerFactory.getLogger(FlglpdzbController.class);
    @Autowired
    FlglpdzbService flglpdzbService;

    /**
     * 基础信息统计-查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("flglpdzb/jcxxtj/select")
    @RequiresPermissions(PerConst.F_FLGLPD_JCXXTJ_CX)
    public SimpleResult cxJcxxtj(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        FlglpdzbDTO dto =getParam(request.getInputStream(), FlglpdzbDTO.class);
        try {
            PageHelper.startPage(dto.getPageNo(),dto.getPageSize());
            rtn.setData(dealPageInfo(proxy.transferDictCode2Name(flglpdzbService.queryJcxxtj(dto))));
        } catch (BusinessException e){
            logger.error("分类管理评定指标-基础信息统计查询服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("分类管理评定指标-基础信息统计查询服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

    /**
     * 动态提醒查询-查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("flglpdzb/dttxcx/select")
    @RequiresPermissions(PerConst.F_FLGLPD_DTTXCX_CX)
    public SimpleResult cxDttxcx(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        FlglpdzbDTO dto =getParam(request.getInputStream(), FlglpdzbDTO.class);
        try {
            PageHelper.startPage(dto.getPageNo(),dto.getPageSize());
            rtn.setData(dealPageInfo(proxy.transferDictCode2Name(flglpdzbService.queryDtbhtx(dto))));
        } catch (BusinessException e){
            logger.error("分类管理评定指标-动态变化提醒查询服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("分类管理评定指标-动态变化提醒查询服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }


}
