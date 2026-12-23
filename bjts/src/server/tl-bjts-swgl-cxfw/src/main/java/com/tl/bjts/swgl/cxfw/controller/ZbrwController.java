package com.tl.bjts.swgl.cxfw.controller;

import com.github.pagehelper.PageHelper;
import com.google.gson.reflect.TypeToken;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.ResultCode;
import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.domain.MsgPushUserModel;
import com.tl.bjts.swgl.cxfw.model.dto.NsrsbhDTO;
import com.tl.bjts.swgl.cxfw.model.dto.SysParamDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ZbrwCxDTO;
import com.tl.bjts.swgl.cxfw.model.dto.nkgl.MsgPushUserSaveDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ZbrwVo;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import com.tl.bjts.swgl.cxfw.service.impl.ZbrwService;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.common.ext.utils.BaseController;
import com.tl.common.ext.utils.StringUtils;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 在办任务查询控制器
 */
@RestController
public class ZbrwController extends TLBaseController{


    @Autowired
    ZbrwService zbrwService;

    @Autowired
    CommonService commonService;

    @PostMapping("zbrw/list")
    public SimpleResult queryList(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        ZbrwCxDTO dto =getParam(request.getInputStream(), ZbrwCxDTO.class);

        if(StringUtils.isEmpty(dto.getSwjgdm())){
            throw new BusinessException("请选择【税务机关】");
        }

        dto.setQxdm(commonService.getQxdm());


        List<ZbrwVo> retList = proxy.transferDictCode2Name(zbrwService.queryZbrwList(dto));
        rtn.setData(retList);
        return rtn;
    }


    @PostMapping("zbrw/yqcs/list")
    public SimpleResult queryYqcsList(HttpServletRequest request) throws Exception {

        SimpleResult rtn = new SimpleResult();

        List<Map> yqcsList =  zbrwService.getZbrwYqcs();

        rtn.setData(yqcsList);
        return rtn;
    }


    @PostMapping("zbrw/yqcs/update")
    public SimpleResult updateYqcs(HttpServletRequest request) throws Exception {

        SimpleResult rtn = new SimpleResult();

        List<SysParamDTO> retlist = getParam(request.getInputStream(),new TypeToken<List<SysParamDTO>>(){}.getType());

        zbrwService.updateYqcs(retlist);

        return rtn;
    }


    @PostMapping("zbrw/pushdata/list")
    public SimpleResult queryPushDataList(HttpServletRequest request) throws Exception {

        SimpleResult rtn = new SimpleResult();

        NsrsbhDTO dto =getParam(request.getInputStream(), NsrsbhDTO.class);

        List list =  zbrwService.getPushDataList(dto,commonService.getQxdm());

        rtn.setData(dealPageInfo(list));
        return rtn;
    }


    @PostMapping("zbrw/msgplan/userlist")
    public SimpleResult queryPushUserList(HttpServletRequest request) throws Exception {

        SimpleResult rtn = new SimpleResult();

        NsrsbhDTO dto =getParam(request.getInputStream(), NsrsbhDTO.class);
        String swjgDmPre = TlUtils.getPreSwjgdm(dto.getSwjgDm());
        String qxdm = commonService.getQxdm();
        if (!swjgDmPre.startsWith(qxdm)){
            throw new BusinessException(ResultCode.AUTH_ERROR);
        }
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        List<MsgPushUserModel> list =  zbrwService.getPushUserList(swjgDmPre);

        rtn.setData(dealPageInfo(list));
        return rtn;
    }


    @PostMapping("zbrw/msgplan/user/update")
    public SimpleResult updatePushUser(HttpServletRequest request) throws Exception {

        SimpleResult rtn = new SimpleResult();

        MsgPushUserSaveDTO dto = getParam(request.getInputStream(), MsgPushUserSaveDTO.class);

        String qxSwjg = commonService.getQxdm();

        BigDecimal id = dto.getId();

        if(!dto.getSwjgDm().startsWith(qxSwjg)){
            throw new BusinessException(ResultCode.AUTH_ERROR);
        }
        //校验手机号码是否已存在
        zbrwService.checkPhone(dto);

        if(id==null){
            zbrwService.addMsgPlanUser(dto);

        }else {
            zbrwService.updateMsgPlanUser(dto,qxSwjg);
        }

        return rtn;
    }


    @PostMapping("zbrw/msgplan/user/del")
    public SimpleResult delPushUser(HttpServletRequest request) throws Exception {

        SimpleResult rtn = new SimpleResult();

        MsgPushUserModel dto = getParam(request.getInputStream(), MsgPushUserModel.class);

        String qxSwjg = commonService.getQxdm();

        BigDecimal id = dto.getId();

        if(id==null){
            throw new BusinessException(ResultCode.AUTH_ERROR);
        }

        zbrwService.delMsgPlanUser(id,qxSwjg);

        return rtn;
    }


}
