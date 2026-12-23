package com.tl.bjts.fetch.data.controller;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tl.bjts.fetch.data.model.SimpleResult;
import com.tl.bjts.fetch.data.model.dto.fwzx.*;
import com.tl.bjts.fetch.data.model.vo.fwzx.*;
import com.tl.bjts.fetch.data.service.fwzx.CrawlerService;
import com.tl.bjts.fetch.data.service.fwzx.GdzsService;
import com.tl.bjts.fetch.data.service.fwzx.impl.CrawlerServiceImpl;
import com.tl.bjts.fetch.data.utils.TPGsonUtils;
import com.tl.common.utils.CommonUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 说明：服务咨询网服务控制器
 * 作者：李坤
 * 时间：3/19/20
 */
@RestController
@RequestMapping("fwzx")
public class FwzxController {
    private Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    GdzsService gdzsService;
    @Autowired
    CrawlerService crawlerService;

    /**
     *可申报（已申报）报关单
     * 在tl-bjts-inner-qtyw中使用
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("gdzs/ksbbgd")
//    @TLRpcAuth
    public SimpleResult ksbbgd(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        GdzsBgdDTO dto = tpGson.fromJson(reqStr,new TypeToken<GdzsBgdDTO>(){}.getType());
        String qyhgdm = dto.getQyhgdm();
        List<GdzsBgdInnerDTO> innerDTO = dto.getInnerDTO();
        List<GdzsBgdVO> vo = gdzsService.gdzsBgdKsb(qyhgdm,innerDTO);
        res.setData(vo);
        return res;
    }

    /**
     * 获取下户信息
     * 在tl-bjts-inner-qtyw中使用
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("api/xhxx")
//    @TLRpcAuth
    public SimpleResult apiXhxx(HttpServletRequest request)throws Exception{
        SimpleResult res= new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        XhjgRequestDTO dto = tpGson.fromJson(reqStr,new TypeToken<XhjgRequestDTO>(){}.getType());
        XhjgRequestVO vo = crawlerService.getXhjg(dto);
        res.setData(vo);
        return res;
    }

    /**
     * 获取实际退税信息
     * 在tl-bjts-inner-qtyw中使用
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("api/sjtsxx")
//    @TLRpcAuth
    public SimpleResult apiSjtsxx(HttpServletRequest request)throws Exception{
        SimpleResult res= new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        SjtsRequestDTO dto = tpGson.fromJson(reqStr,new TypeToken<SjtsRequestDTO>(){}.getType());
        List<SjtsVO> vo = crawlerService.sjtsxxList(dto);
        res.setData(vo);
        return res;
    }

    /**
     * 可退税报关单提醒
     * 在tl-bjts-inner-qtyw中使用
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("ktsbgd")
//    @TLRpcAuth
    public SimpleResult ktsbgd(HttpServletRequest request)throws Exception{
        SimpleResult res= new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        KtsbgdDto dto = tpGson.fromJson(reqStr,new TypeToken<KtsbgdDto>(){}.getType());
        List<KtsbgdVo> vo = crawlerService.ktsbgdList(dto);
        res.setData(vo);
        return res;
    }

    /**
     * 退税台账-获取报关单信息
     * 在tl-bjts-inner-qtyw中使用
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("tstzbgd")
//    @TLRpcAuth
    public SimpleResult tstzbgd(HttpServletRequest request)throws Exception{
        SimpleResult res= new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        TstzBgdDto dto = tpGson.fromJson(reqStr,new TypeToken<TstzBgdDto>(){}.getType());
        TstzBgdVo vo = crawlerService.getTstzbgd(dto);
        res.setData(vo);
        return res;
    }

    /**
     *  智能退税-获取审批结束后的申报数据
     * 在scmdts中使用
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("sbxx/spjs")
    public SimpleResult getSbxxSpjs(HttpServletRequest request)throws Exception{
        SimpleResult res= new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        SbxxSpsjRpcDTO dto = tpGson.fromJson(reqStr,new TypeToken<SbxxSpsjRpcDTO>(){}.getType());
        ZntsSbxxSpjsVO vo = crawlerService.getSbxxSpjs(dto);
        res.setData(vo);
        return res;
    }

}
