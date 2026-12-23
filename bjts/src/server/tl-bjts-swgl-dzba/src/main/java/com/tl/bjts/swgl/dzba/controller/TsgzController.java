package com.tl.bjts.swgl.dzba.controller;

import com.google.gson.Gson;
import com.tl.bjts.swgl.dzba.model.SimpleResult;
import com.tl.bjts.swgl.dzba.model.dto.BjtsBaseDTO;
import com.tl.bjts.swgl.dzba.model.dto.tsgz.TsgzSwjgDTO;
import com.tl.bjts.swgl.dzba.model.vo.tsgz.TsgzTjbbVO;
import com.tl.bjts.swgl.dzba.model.vo.tsgz.TsgzVO;
import com.tl.bjts.swgl.dzba.service.ITsgzService;
import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import com.tl.common.ext.utils.BaseController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

/**
 * @描述: 态势感知控制器
 * @作者: likun
 * @时间: 2021/6/29 10:09
 */
@RestController
@RequestMapping("tsgz")
public class TsgzController extends BaseController {
    private  final Logger logger = LoggerFactory.getLogger(TsgzController.class);
    @Autowired
    ITsgzService tsgzService;
    /**
     * 获取统计数据
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("get")
    public SimpleResult tsgzGet(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        TsgzSwjgDTO dto = getAndCheckParam(request.getInputStream(), TsgzSwjgDTO.class);
        TsgzVO vo = tsgzService.getTsgzResult(dto);
        rtn.setData(vo);
        return rtn;
    }

    /**
     * 获取统计数据(从统计报表中获取)
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("get/tjbb")
    public SimpleResult tsgzGetTjbb(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        TsgzSwjgDTO dto = getAndCheckParam(request.getInputStream(), TsgzSwjgDTO.class);
        TsgzTjbbVO vo = tsgzService.getTsgzTjbbResult(dto);
        rtn.setData(vo);
        return rtn;
    }

    /**
     * 抽取数据-测试
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("collect")
    public SimpleResult tsgzCollectTest(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        tsgzService.collectData(TlConstUtil.TSGZ_SCHEDULE_SLOW);
        return rtn;
    }

    /**
     * 外网发起态势感知请求
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("outer/get")
    public SimpleResult tsgzOuter(HttpServletRequest request) throws Exception {
        SimpleResult rtn = new SimpleResult();
        BjtsBaseDTO dto = getAndCheckParam(request.getInputStream(), BjtsBaseDTO.class);
        logger.info("外网态势感知获取数据={}",new Gson().toJson(dto));
        String result = tsgzService.getTsgzResultOuter(dto);
        rtn.setData(result);
        return rtn;
    }
}
