package com.tl.bjts.swgl.glfw.controller;

import com.github.pagehelper.PageHelper;
import com.google.gson.Gson;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.SysUser;
import com.tl.bjts.swgl.glfw.model.domain.FxYwyModel;
import com.tl.bjts.swgl.glfw.model.dto.FxywyDTO;
import com.tl.bjts.swgl.glfw.model.dto.GetSfzjDto;
import com.tl.bjts.swgl.glfw.model.dto.YwyBashDTO;
import com.tl.bjts.swgl.glfw.model.dto.YwyQrDTO;
import com.tl.bjts.swgl.glfw.model.vo.ywyba.FxywyExcelVo;
import com.tl.bjts.swgl.glfw.model.vo.ywyba.GetSfzjVo;
import com.tl.bjts.swgl.glfw.service.impl.CommonService;
import com.tl.bjts.swgl.glfw.service.impl.YwyBashServiceImpl;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.utils.BaseController;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @author: Mamf
 * @date: 2022/6/7
 * @description
 */
@RestController
public class YwybaController extends TLBaseController{

    @Autowired
    YwyBashServiceImpl ywyBashService;

    @Autowired
    private CommonService commonService;

    /**
     * 业务员备案查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("ywyba/list")
    //@RequiresPermissions(PerConst.F_YWYBACX_CX)
    public SimpleResult ywybaList(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        YwyBashDTO dto =getParam(request.getInputStream(), YwyBashDTO.class);
        //PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        PageInfo pageInfo=dealPageInfo(proxy.transferDictCode2Name(ywyBashService.queryYwybaJgbList(dto)));
        rtn.setData(pageInfo);
        return rtn;
    }

    /**
     * 业务员备案审核待确认查询列表
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("ywyba/qrlist")
    //@RequiresPermissions(PerConst.F_YWYBACX_CX)
    public SimpleResult qrlist(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        YwyBashDTO dto =getParam(request.getInputStream(), YwyBashDTO.class);
        //PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        PageInfo pageInfo=dealPageInfo(ywyBashService.queryYwybaGcbList(dto));
        rtn.setData(pageInfo);
        return rtn;
    }

    /**
     * 业务员单户确认列表查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("ywyba/dhqrlist")
    public SimpleResult dhqrlist(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        YwyQrDTO dto =getAndCheckParam(request.getInputStream(), YwyQrDTO.class);
        //PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        PageInfo pageInfo=dealPageInfo(ywyBashService.dhqrlist(dto));
        rtn.setData(pageInfo);
        return rtn;
    }


    /**
     * 业务员备案审核待确认(支持批量企业确认、批量业务员确认)
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("ywyba/shqr")
    //@RequiresPermissions(PerConst.F_YWYBACX_CX)
    public SimpleResult shqr(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        YwyBashDTO dto =getParam(request.getInputStream(), YwyBashDTO.class);
        ywyBashService.mutiShqr(dto);
        return rtn;
    }


    /**
     * 根据身份证号模糊查询备案业务员信息
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("ywyba/getxm")
    //@RequiresPermissions(PerConst.F_YWYBACX_CX)
    public SimpleResult ywyListByZjhm(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        FxywyDTO dto =getParam(request.getInputStream(), FxywyDTO.class);
        rtn.setData(ywyBashService.queryNameByZjhm(dto.getZjhm()));
        return rtn;
    }


    /**
     * 风险业务员查询
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("fxywy/list")
    //@RequiresPermissions(PerConst.F_YWYBACX_CX)
    public SimpleResult fxywlList(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        FxywyDTO dto =getParam(request.getInputStream(), FxywyDTO.class);
        //PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        PageInfo pageInfo=dealPageInfo(proxy.transferDictCode2Name(ywyBashService.queryFxywyList(dto)));
        rtn.setData(pageInfo);
        return rtn;
    }

    /**
     * 风险业务员更新
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("fxywy/update")
    //@RequiresPermissions(PerConst.F_YWYBACX_CX)
    public SimpleResult fxywyUpdate(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        FxYwyModel model =getParam(request.getInputStream(), FxYwyModel.class);

        ywyBashService.updateFxywy(model);

        return rtn;
    }

    /**
     * 风险业务员删除
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("fxywy/del")
    //@RequiresPermissions(PerConst.F_YWYBACX_CX)
    public SimpleResult fxywyDel(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        FxYwyModel model =getParam(request.getInputStream(), FxYwyModel.class);

        ywyBashService.delFxywy(model);

        return rtn;
    }


    /**
     * 风险业务员维护导入
     * @param file
     * @param response
     * @throws Exception
     */
    @PostMapping("fxywy/import")
    public void qyxxImport(@RequestParam("file") MultipartFile file, HttpServletRequest request, HttpServletResponse response) throws Exception {
        SimpleResult rtn=new SimpleResult();
        try {
            List<FxywyExcelVo> allData = checkAndGetExcel(file, FxywyExcelVo.class);
            ywyBashService.importFxywyData(allData);
        }catch (BusinessException e){
            rtn.setMsg(e.getMsg());
            rtn.setCode(e.getCode());
        }
        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().print(new Gson().toJson(rtn));
    }

    /**
     * 获取业务员身份证件信息
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("ywyba/getSfzj")
    public SimpleResult getSfzj(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        GetSfzjDto dto =getParam(request.getInputStream(), GetSfzjDto.class);

        GetSfzjVo vo = ywyBashService.getSfzj(dto);
        rtn.setData(vo);
        return rtn;
    }

}
