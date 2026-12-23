package com.tl.bjts.swgl.dzba.service.impl;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.tl.bjts.swgl.dzba.dao.jsxt.JsxtAccessMapper;
import com.tl.bjts.swgl.dzba.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.dzba.datasource.TargetDataSource;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.domain.Nsrxx;
import com.tl.bjts.swgl.dzba.model.dto.api.SjtsRequestDTO;
import com.tl.bjts.swgl.dzba.model.dto.api.XhjgRequestDTO;
import com.tl.bjts.swgl.dzba.model.vo.api.*;
import com.tl.bjts.swgl.dzba.service.IApiService;
import com.tl.bjts.swgl.dzba.utils.AnnotationExclusionStrategy;
import com.tl.bjts.swgl.dzba.utils.LowerNameStrategy;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.GsonUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author : likun
 * @description : API服务
 * @date : 2024/8/2 11:05
 */
@Service
public class ApiServiceImpl implements IApiService {
    private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private CommonService commonService;
    @Autowired
    private JsxtAccessMapper jsxtAccessMapper;

    @Override
    public String getSjtsxx(String nsrsbh, String content, String transno) {
        SjtsRequestDTO requestDto = new Gson().fromJson(content, SjtsRequestDTO.class);
        LOGGER.info("流水号:{},nsrsbh:{}-同步实际退税信息服务-请求参数:{}", transno, nsrsbh, GsonUtils.getDefaultGson().toJson(requestDto));

        // 根据税号获取纳税人信息
        Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
        if (nsrxx == null){
            throw new BusinessException(nsrsbh + "对应的纳税人信息在电子税务局不存在");
        }
        // 登记序号
        String djxh = nsrxx.getDjxh();

        if (StringUtils.isBlank(djxh)) {
            throw new BusinessException(nsrsbh + "对应的纳税人信息未获取到登记序号");
        }
        requestDto.setDjxh(djxh);
        // 从金三数据库中获取数据
        ApiServiceImpl proxy = (ApiServiceImpl) AopContext.currentProxy();
        List<SjtsVO> res = proxy.querySjtsFormJs(requestDto);
        SjtsRequestVO vo = new SjtsRequestVO();
        Map<String,Object> map =new HashMap<>();
        if (CollectionUtils.isEmpty(res)) { //没有获取到退款书信息
            LOGGER.info("流水号:{},nsrsbh:{}-同步实际退税信息服务-数据库查询结果为空", transno, nsrsbh);
            vo.setNums(0); //没有获取到退款书信息
            vo.setStxxlist(new ArrayList<SjtsDetailsList>());
        } else {
            LOGGER.info("流水号:{},nsrsbh:{}-同步实际退税信息服务-数据库查询结果:{}", transno, nsrsbh, GsonUtils.getDefaultGson().toJson(res));
            List<SjtsDetailsList> sjtsList = new ArrayList<>();
            for (SjtsVO obj : res) {
                SjtsDetailsList detailsList = new SjtsDetailsList();
                SjtsDetailsChildList detailsChildList = new SjtsDetailsChildList();
                List<SjtsDetailsChildList> third = new ArrayList<>();
                if (map.containsKey(obj.getThsbh())) {
                    detailsList =(SjtsDetailsList)map.get(obj.getThsbh());
                    BeanUtils.copyProperties(obj, detailsChildList);
                    // api文档中申报id不为空，这里设置为固定值，无实际意义
                    detailsChildList.setSbid(100L);
                    third = detailsList.getSbstlist();
                    third.add(detailsChildList);
                } else {
                    BeanUtils.copyProperties(obj, detailsList);
                    BeanUtils.copyProperties(obj, detailsChildList);
                    // api文档中申报id不为空，这里设置为固定值，无实际意义
                    detailsChildList.setSbid(100L);
                    third.add(detailsChildList);
                    detailsList.setSbstlist(third);
                    sjtsList.add(detailsList);
                    map.put(obj.getThsbh(), detailsList);
                }
            }
            vo.setStxxlist(sjtsList);
            vo.setNums(sjtsList.size());
            LOGGER.info("流水号:{},nsrsbh:{}-同步实际退税信息服务-响应数据:{}", transno, nsrsbh, GsonUtils.getDefaultGson().toJson(vo));
        }
        // 生成base64编码的压缩数据
        String base64Data = setBase64(vo);
        return base64Data;
    }

    @Override
    public String getXhxx(String nsrsbh, String content, String transno) {
        XhjgRequestDTO requestDto = new Gson().fromJson(content, XhjgRequestDTO.class);
        LOGGER.info("流水号:{},nsrsbh:{}-同步下户信息-请求参数:{}", transno, nsrsbh, GsonUtils.getDefaultGson().toJson(requestDto));
        // 根据税号获取纳税人信息
        Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
        if (nsrxx == null){
            throw new BusinessException(nsrsbh + "对应的纳税人信息在电子税务局不存在");
        }
        // 登记序号
        String djxh = nsrxx.getDjxh();
        if (StringUtils.isBlank(djxh)) {
            throw new BusinessException(nsrsbh + "对应的纳税人信息未获取到登记序号");
        }
        // 从金三数据库中获取数据
        ApiServiceImpl proxy = (ApiServiceImpl) AopContext.currentProxy();
        XhjgRequestVO vo =  proxy.queryXhjgFormJs(djxh);
        if (vo != null) {
            vo.setNsrsbh(nsrsbh);
        }
        LOGGER.info("流水号:{},nsrsbh:{}-下载局端同步下户信息-响应数据:{}", transno, nsrsbh, GsonUtils.getDefaultGson().toJson(vo));
        // 生成base64编码的压缩数据
        String base64Data = setBase64(vo);
        return base64Data;
    }

    /**
     * 从金三数据库中获取实际退税数据
     * @param requestDto 请求数据
     * @return 实际退税数据
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    public List<SjtsVO> querySjtsFormJs(SjtsRequestDTO requestDto) {
        return jsxtAccessMapper.querySjtsFormJs(requestDto);
    }

    /**
     * 从金三数据库中获取下户结果数据
     * @param djxh 登记序号
     * @return 下户结果
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    public XhjgRequestVO queryXhjgFormJs(String djxh) {
        return jsxtAccessMapper.queryXhjgFormJs(djxh);
    }


    /**
     *  生成base64编码的数据
     * @param obj 原数据
     * @return base64编码的数据
     */
    public  String setBase64(Object obj) {
        String jsonStr = new GsonBuilder().setExclusionStrategies(new AnnotationExclusionStrategy()).setFieldNamingStrategy(new LowerNameStrategy())
                .setDateFormat("yyyy-MM-dd").create().toJson(obj);
        String base64Data = null;
        base64Data = org.apache.commons.codec.binary.Base64.encodeBase64String(jsonStr.getBytes(StandardCharsets.UTF_8));
        return base64Data;
    }
}
