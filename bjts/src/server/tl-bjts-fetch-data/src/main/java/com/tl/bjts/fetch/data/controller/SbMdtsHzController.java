package com.tl.bjts.fetch.data.controller;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tl.bjts.fetch.data.model.SimpleResult;
import com.tl.bjts.fetch.data.model.jdgl.domain.CktsSbMdtHzbProfile;
import com.tl.bjts.fetch.data.service.MdtsHzService;
import com.tl.bjts.fetch.data.service.hisdata.HisAllDataMxService;
import com.tl.bjts.fetch.data.utils.SnippetUtils;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.GsonUtils;
import com.tl.common.utils.CommonUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

/**
 * 说明：生产免抵退税汇总数据获取历史数据控制器
 * 作者：李坤
 * 时间：6/22/19
 */
@RestController
@RequestMapping("mdtshz")
public class SbMdtsHzController {
    private Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    MdtsHzService mdtsHzService;
    @Autowired
    HisAllDataMxService hisAllDataMxService;

    /**
     * 上年末汇总表，主要为了取上年末6C：mdtjse_zzs；25C：bdmdse_zzs。
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/snmHzb")
    public SimpleResult getSnmHzb(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = new Gson().fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        Map<String, Object> result= mdtsHzService.getSnmHzb(pramMap);
        res.setData(SnippetUtils.transformUpperCase(result)); // Map中key值大写转小写
        return res;
    }

    /**
     * 上期汇总表，主要为了取上期结转数据：BDDJE_SQ，MDTDJE_SQ
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/sqHzb")
    public SimpleResult getSqHzb(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = new Gson().fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        Map<String, Object> result= mdtsHzService.getSqHzb(pramMap);
        res.setData(SnippetUtils.transformUpperCase(result));
        return res;
    }

    /**
     * 通过属期范围统计产生上期累计数据，用于计算累计值、与增值税申报表差额
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/sqHzbLj")
    public SimpleResult getSqHzbLj(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = new Gson().fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        Map<String, Object> result= mdtsHzService.getSqHzbLj(pramMap);
        res.setData(SnippetUtils.transformUpperCase(result));
        return res;
    }

    /**
     * 获取上期汇总表数据（智能退税使用）
     * （包含申报汇总和对审汇总）
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/znts/sqHzb")
    public SimpleResult getSqHzbForZnts(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = new Gson().fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        List<CktsSbMdtHzbProfile> list = mdtsHzService.getSqHzbForZnts(pramMap);
        /**
         *  为了方便的使用时间类型，这里采用string的方式进行网络传输
         */
        String data = null;
        if (!CollectionUtils.isEmpty(list)) {
            data = GsonUtils.getDefaultGson().toJson(list);
        }
        res.setData(data);
        return res;
    }

}
