package com.tl.bjts.swgl.dzba.controller;

import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.ResultCode;
import com.tl.bjts.swgl.dzba.model.dto.inspect.InspectBackSingleDTO;
import com.tl.bjts.swgl.dzba.service.IInspectDailyService;
import com.tl.bjts.swgl.dzba.service.IInspectYearService;
import com.tl.bjts.swgl.dzba.service.impl.CommonService;
import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import com.tl.common.ext.model.SimpleResult;
import com.tl.common.ext.utils.BaseController;
import com.tl.common.rpc.TLRpcAuth;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * @author: wyl
 * @date: 2021/6/30
 */
@RequestMapping("/rpc")
@RestController
public class RpcController extends BaseController{

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Resource
    IInspectYearService yearService;
    @Resource
    IInspectDailyService dailyService;


    @PostMapping("/inspect/business/back/year")
    @TLRpcAuth(value = 0)
    public SimpleResult inspectBusinessBackYear(HttpServletRequest request){
        SimpleResult rtn = new SimpleResult();
        try {
            InspectBackSingleDTO dto = getAndCheckParam(request.getInputStream(), InspectBackSingleDTO.class);
            //设置操作退回人员
            CommonService.setFlag(TlConstUtil.RPC_FLAG);
            yearService.backSingleInspectBusiness(dto);
        }catch (BusinessException e){
            rtn.setCode(ResultCode.APP_BIZ_ERROR.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("error",e);
            rtn.setCode(ResultCode.SERVICE_ERROR.getCode());
            rtn.setMsg(e.getMessage());
        }finally {
            CommonService.clearFlag();
        }
        return rtn;
    }

    @PostMapping("/inspect/business/back")
    @TLRpcAuth(value = 0)
    public SimpleResult inspectBusinessBack(HttpServletRequest request){
        SimpleResult rtn = new SimpleResult();
        try {
            InspectBackSingleDTO dto = getAndCheckParam(request.getInputStream(), InspectBackSingleDTO.class);
            CommonService.setFlag(TlConstUtil.RPC_FLAG);
            dailyService.backSingleDailyBusiness(dto, TlConstUtil.RPC_FLAG);
        }catch (BusinessException e){
            rtn.setCode(ResultCode.APP_BIZ_ERROR.getCode());
            rtn.setMsg(e.getMsg());
        }catch (Exception e){
            logger.error("error",e);
            rtn.setCode(ResultCode.SERVICE_ERROR.getCode());
            rtn.setMsg(e.getMessage());
        }finally {
            CommonService.clearFlag();
        }
        return rtn;
    }
}
