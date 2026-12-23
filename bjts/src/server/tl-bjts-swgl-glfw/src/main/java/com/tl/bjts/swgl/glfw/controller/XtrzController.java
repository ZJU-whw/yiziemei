package com.tl.bjts.swgl.glfw.controller;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.ResultCode;
import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.dto.xtrz.XtczrzDTO;
import com.tl.bjts.swgl.glfw.model.dto.xtrz.XttbrzDTO;
import com.tl.bjts.swgl.glfw.model.vo.xtrz.XtczrzVO;
import com.tl.bjts.swgl.glfw.service.XtrzService;
import com.tl.bjts.swgl.glfw.utils.PerConst;
import com.tl.common.ext.utils.BaseController;
import com.tl.common.rpc.TLRpcAuth;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 作者:     李坤
 * 创建时间： 2020-02-10
 * 描述：     系统日志管理控制器（包括系统操作日志、系统同步日志）
 */
@RestController
public class XtrzController extends TLBaseController{
    private  final Logger logger = LoggerFactory.getLogger(XtrzController.class);
    @Autowired
    XtrzService xtrzService;

    /**
     * 系统操作日志查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("xtczrz/select")
    @RequiresPermissions(PerConst.F_XTCZRZ_CX)
    public SimpleResult cxXtczrz(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        XtczrzDTO dto =getParam(request.getInputStream(), XtczrzDTO.class);
        try {
            PageHelper.startPage(dto.getPageNo(),dto.getPageSize());
            rtn.setData(dealPageInfo(proxy.transferDictCode2Name(xtrzService.queryXtczrz(dto))));
        } catch (BusinessException e){
            logger.error("系统操作日志查询服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("系统操作日志查询服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

    /**
     * 系统同步日志查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("xttbrz/select")
    @RequiresPermissions(PerConst.F_XTTBRZ_CX)
    public SimpleResult cxXttbrz(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        XttbrzDTO dto =getParam(request.getInputStream(), XttbrzDTO.class);
        try {
            PageHelper.startPage(dto.getPageNo(),dto.getPageSize());
            rtn.setData(dealPageInfo(proxy.transferDictCode2Name(xtrzService.queryXttbrz(dto))));
        } catch (BusinessException e){
            logger.error("系统同步日志查询服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("系统同步日志查询服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

    /**
     * 通过rpc方式新增系统操作日志数据
     * 说明：传递的参数包含日志级别loglevel、功能名funcno、操作名actno、日志描述lognr
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("rpc/logs/xtczrz/insert")
//    @TLRpcAuth
    public SimpleResult xtczrzInsert(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        XtczrzDTO dto =getParam(request.getInputStream(), XtczrzDTO.class);
        try {
            xtrzService.insertXtczrz(dto,request);
        } catch (BusinessException e){
            logger.error("调用新增系统操作日志记录服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("调用新增系统操作日志记录服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

    /**
     * 通过rpc方式新增系统同步日志数据
     * 说明：传递的参数包含日志级别loglevel、同步类型sync_type、同步对象sync_obj、日志描述lognr
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("rpc/logs/xttbrz/insert")
//    @TLRpcAuth
    public SimpleResult xttbrzInsert(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        XttbrzDTO dto =getParam(request.getInputStream(), XttbrzDTO.class);
        try {
            xtrzService.insertXttbrz(dto,request);
        } catch (BusinessException e){
            logger.error("调用新增系统同步日志记录服务出错:{}",e);
            rtn.setCode(e.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("调用新增系统同步日志记录服务出错:{}",e);
            rtn.setCode(ResultCode.DATA_PARAM.getCode());
            rtn.setMsg(ResultCode.DATA_PARAM.getMsg() + ":" + e.getMessage());
        }
        return rtn;
    }

}
