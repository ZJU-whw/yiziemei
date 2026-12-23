package com.tl.bjts.swgl.dzba.controller;

import com.tl.bjts.swgl.dzba.cache.LocalCache;
import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.model.SimpleResult;
import com.tl.bjts.swgl.dzba.model.dto.BjtsBaseDTO;
import com.tl.bjts.swgl.dzba.model.dto.shzs.ShzsBaseDTO;
import com.tl.bjts.swgl.dzba.model.vo.dzzs.DzzsDzxxVO;
import com.tl.bjts.swgl.dzba.model.vo.dzzs.DzzsParamVO;
import com.tl.bjts.swgl.dzba.service.IShzsService;
import com.tl.bjts.swgl.dzba.service.InterchangeService;
import com.tl.bjts.swgl.dzba.utils.TlConsUtilV2;
import com.tl.common.ext.utils.BaseController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * @描述: 来自便捷退税请求的控制器
 *  包括来自私有云其他业务的请求(主要为单证备案企业端)
 *  审核助手
 * @作者: likun
 * @时间: 2021/3/8 16:11
 */
@RestController
@RequestMapping("bjts")
public class BjtsController extends BaseController{
    @Autowired
    InterchangeService interchangeService;
    @Autowired
    IShzsService shzsService;
    @Autowired
    AppProperties appProperties;
    @Autowired
    LocalCache localCache;

    /**
     * 与私有云其他业务数据交互
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("interchange")
    public SimpleResult interchange(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        BjtsBaseDTO dto = getAndCheckParam(request.getInputStream(), BjtsBaseDTO.class);
        rtn.setData(interchangeService.dataInterchange(dto));
        return rtn;
    }

    /**
     * 来自审核助手的请求交互
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("shzs")
    public SimpleResult fromShzs(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        ShzsBaseDTO dto = getAndCheckParam(request.getInputStream(), ShzsBaseDTO.class);
        rtn.setData(shzsService.dataInterchange(dto));
        return rtn;
    }

    /**
     * 来自单证助手的请求交互
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("dzzs/param")
    public SimpleResult dzzsPraam(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        DzzsParamVO vo = new DzzsParamVO();
        vo.setMinSpaceProportion(appProperties.getMinSpaceProportion());
        vo.setMinSpace(appProperties.getMinSpace());
        vo.setClearSpaceProportion(appProperties.getClearSpaceProportion());
        vo.setClearSpace(appProperties.getClearSpace());
        rtn.setData(vo);
        return rtn;
    }

    /**
     * 单证助手获取核查类型字典信息
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("dzzs/dict/catalog")
    public SimpleResult fromDzzs(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        List<DzzsDzxxVO> dzzsDzxxVOS = (List<DzzsDzxxVO>) localCache.getValue(TlConsUtilV2.CACHE_DICT_DZXX, LocalCache.DZXX46);
        rtn.setData(dzzsDzxxVOS);
        return rtn;
    }
}
