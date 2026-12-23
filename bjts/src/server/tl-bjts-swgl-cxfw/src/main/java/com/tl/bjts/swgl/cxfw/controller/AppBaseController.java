package com.tl.bjts.swgl.cxfw.controller;

import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.ResultCode;
import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.domain.SysCfgTableColumn;
import com.tl.bjts.swgl.cxfw.service.impl.BasisService;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import com.tl.common.ext.utils.BaseController;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author：Mamf
 * @Date: 2019/7/31.
 * @Description:
 */
@RequestMapping("basis")
@RestController
public class AppBaseController extends BaseController {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    CommonService commonService;

    @Autowired
    BasisService basisService;

    @PostMapping("columprofile")
    public SimpleResult viewColumprofile(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        Map<String,String> param = getParam(request.getInputStream(), Map.class);
        String tcode = param.get("tcode");
        if(StringUtils.isBlank(tcode)){
            throw new BusinessException(ResultCode.REQ_FORMAT_ERROR);
        }
        String czryDm = commonService.getCurrentUser().getCzryDm();
        String select = basisService.getUserTableSelect(czryDm,tcode);
        List<SysCfgTableColumn> profiles= basisService.getUserTableColumn(tcode);

        //如果用户没有配置过表格(sys_cfg_table_user中不存在tcode对应的数据)，添加基础表sys_cfg_table_column中的默认字段
        if(StringUtils.isBlank(select)){
            select = basisService.saveDefaultTableUserCs(czryDm,tcode);
        }

        Map retMap=new HashMap();
        retMap.put("select",select);
        retMap.put("profiles",profiles);

        rtn.setData(retMap);
        return rtn;
    }

    @PostMapping("columprofile/update")
    public SimpleResult  updateColumprofile(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();

        Map<String,String> param = getParam(request.getInputStream(), Map.class);
        String tcode = param.get("tcode");
        String cs = param.get("cs");
        // 2020-01-10 cs 全取消的情况 有可能为空 取消判断
        if(StringUtils.isBlank(tcode)){
            throw new BusinessException(ResultCode.REQ_FORMAT_ERROR);
        }
        String czryDm = commonService.getCurrentUser().getCzryDm();
        basisService.saveTableUserCs(czryDm,tcode,cs);
        return rtn;
    }

}
