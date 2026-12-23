package com.tl.bjts.swgl.glfw.controller;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.ResultCode;
import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.dto.BlqyxxcxDTO;
import com.tl.bjts.swgl.glfw.model.dto.BlqyxxwhDTO;
import com.tl.bjts.swgl.glfw.model.dto.IdsDTO;
import com.tl.bjts.swgl.glfw.service.ExportService;
import com.tl.bjts.swgl.glfw.service.QuerySerivce;
import com.tl.bjts.swgl.glfw.service.impl.BlqyService;
import com.tl.bjts.swgl.glfw.utils.PerConst;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.utils.BaseController;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-13
 * 描述：     不良企业信息处理器
 */
@RestController
public class BlqyController extends TLBaseController{
    private  final Logger logger = LoggerFactory.getLogger(BlqyController.class);

    @Autowired
    QuerySerivce querySerivce;

    @Autowired
    BlqyService blqyService;

    @Autowired
    ExportService exportService;

    @PostMapping("blqyxxwh/select")
    @RequiresPermissions(PerConst.F_BLQYXXWH_CX)
    public SimpleResult blqyxxwh(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        BlqyxxcxDTO dto =getParam(request.getInputStream(), BlqyxxcxDTO.class);
        if (StringUtils.isBlank(dto.getNsrsbh())&&
                StringUtils.isBlank(dto.getQyhgdm())){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        PageInfo pageInfo=dealPageInfo(proxy.transferDictCode2Name(querySerivce.queryBlqyxxwhMx(dto)));

        Map<String,Object> res=new HashMap<>(2);
        res.put("mx",pageInfo);
        res.put("qyxx",proxy.transferDictCode2Name(querySerivce.queryQyxx(dto)));
        rtn.setData(res);
        return rtn;
    }
    @PostMapping("blqyxxcx/select")
    @RequiresPermissions(PerConst.F_BLQYXXCX_CX)
    public SimpleResult blqyxxcx(HttpServletRequest request) throws Exception {
        BaseController proxy=(BaseController) AopContext.currentProxy();
        SimpleResult rtn = new SimpleResult();
        BlqyxxcxDTO dto =getParam(request.getInputStream(), BlqyxxcxDTO.class);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        PageInfo pageInfo=dealPageInfo(proxy.transferDictCode2Name(querySerivce.queryBlqyxxwhMx(dto)));
        rtn.setData(pageInfo);
        return rtn;
    }



    @PostMapping("blqyxxwh/update")
    @RequiresPermissions(PerConst.F_BLQYXXWH_XZBJ)
    public SimpleResult blqyxxwhUpdate(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        BlqyxxwhDTO dto =getAndCheckParam(request.getInputStream(), BlqyxxwhDTO.class);
        blqyService.updateBlay(dto);
        return rtn;
    }


    @PostMapping("blqyxxwh/del")
    @RequiresPermissions(PerConst.F_BLQYXXWH_SC)
    public SimpleResult blqyxxwhDel(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        IdsDTO dto =getParam(request.getInputStream(), IdsDTO.class);
        blqyService.delBlay(dto);
        return rtn;
    }

    /**
     * 不良企业维护-批量导入
     * @param file
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("/blqyxxwh/import")
    @RequiresPermissions(PerConst.F_BLQYXXWH_DR)
    public SimpleResult importQyExcel(@RequestParam("file") MultipartFile file, HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        String fileName = file.getOriginalFilename();
        if (!fileName.endsWith(".xls")) {
            rtn.setResultCode(ResultCode.ERROR_FILE_TYPE);
            return rtn;
        }
        try {
            List exclelist = exportService.getDataFromExcel(file.getInputStream());
            blqyService.importExcel(exclelist);
        }catch (Exception e){
            if (e instanceof BusinessException){
                rtn.setCode(((BusinessException) e).getCode());
                rtn.setMsg(((BusinessException) e).getMsg());
            }else {
                logger.error("不良企业维护-批量导入文件异常{}",e);
                rtn.setResultCode(ResultCode.IMPORT_EXCEL_FAILED);
            }
            return rtn;
        }
        return rtn;
    }

}
