package com.tl.bjts.swgl.cxfw.controller;


import com.google.gson.Gson;
import com.tl.bjts.swgl.cxfw.annotation.InterfaceParam;
import com.tl.bjts.swgl.cxfw.annotation.NeedAuth;
import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.dao.EnterpriseDeclareModelMapper;
import com.tl.bjts.swgl.cxfw.dao.EnterpriseRecordModelMapper;
import com.tl.bjts.swgl.cxfw.dao.InterfacePushNsrsbhModelMapper;
import com.tl.bjts.swgl.cxfw.dao.TlFxglMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.DzkaEnum;
import com.tl.bjts.swgl.cxfw.model.domain.EnterpriseDeclareModel;
import com.tl.bjts.swgl.cxfw.model.domain.EnterpriseRecordModel;
import com.tl.bjts.swgl.cxfw.model.domain.InterfacePushNsrsbhModel;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.*;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import com.tl.common.ext.exception.TlBusinessException;
import com.tl.common.ext.utils.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.nio.charset.Charset;
import java.util.Date;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping(value = "/interface.do")
public class DzjkInterfaceController extends BaseController {
    /**
     * 声明日志
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(DzjkInterfaceController.class);

    @Resource
    CommonService commonService;

    @Resource
    EnterpriseRecordModelMapper enterpriseRecordModelMapper;

    @Resource
    EnterpriseDeclareModelMapper declareModelMapper;

    @Resource
    InterfacePushNsrsbhModelMapper interfacePushNsrsbhModelMapper;

    @Resource
    TlFxglMapper tlFxglMapper;

    @Resource
    AppProperties appProperties;

    /**
     * 提供给电子口岸推送数据的接口入口,不同的业务接口通过定义不同的BizCode区分
     * @param bizMsg
     * @return
     */
    @NeedAuth
    @RequestMapping(params = "method=dzka.push")
    public Object getInterfaceData(@InterfaceParam ApiBizMsg bizMsg) {
        ReponseData reponseData = new ReponseData();
        try{
            String bizCode = bizMsg.getBizCode();
            DzkaEnum dzkaInterfaceEnum = DzkaEnum.getByCode(bizCode);
            switch (dzkaInterfaceEnum){
                case JKF_5_0001: return processJkf50001(bizMsg);
                case JKF_5_0002: return processJkf50002(bizMsg);
                default:
                    return getDefaultReponseData();
            }
        }catch (BusinessException e){
            LOGGER.info("appId:{}-bizCode{},bizId{},接口接收数据异常:{}",bizMsg.getAppId(),bizMsg.getBizCode(),bizMsg.getBizId(),e.getMsg());
            reponseData.setUndefineResultMessage(e.getMsg());
        }catch (Exception e){
            LOGGER.error("appId:{}-bizCode{},bizId{},接口接收数据异常:",bizMsg.getAppId(),bizMsg.getBizCode(),bizMsg.getBizId(),e);
            reponseData.setResultCode(DzkaResultCode.UNDEFINED_ERROR);
        }
        return reponseData;
    }

    /**
     * 处理JKF_5_0001业务
     * @param bizMsg
     * @return
     */
    private ReponseData processJkf50001(ApiBizMsg bizMsg){
        try{
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
            DzjkInterfaceController proxy = (DzjkInterfaceController)AopContext.currentProxy();
            return proxy.pushCompanyList4Response(bizMsg.getContent(),bizMsg.getBizId());
        }finally {
            MultipleDataSourceHolder.clearDBType();
        }
    }

    /**
     * 处理JKF_5_0002业务
     * @param bizMsg
     * @return
     */
    private ReponseData processJkf50002(ApiBizMsg bizMsg) {
        try{
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
            DzjkInterfaceController proxy = (DzjkInterfaceController)AopContext.currentProxy();
            return proxy.pushGoodInfoList4Response(bizMsg.getContent(),bizMsg.getBizId());
        }finally {
            MultipleDataSourceHolder.clearDBType();
        }
    }

    private void checkRequestDTO(CompanyInfoRequestDTO dto,ReponseData reponseData){
        try {
            AnnoUtil.checkParam(dto);
        } catch (TlBusinessException e) {
            if("必填".equals(e.getSubMsg())){
                reponseData.setResultCode(DzkaResultCode.REQUEST_FIELD_EMPTY);
            }else {
                reponseData.setUndefineResultMessage(e.getSubMsg());
            }
        }
    }

    /**
     * 对于新发生出口业务的企业，提取纳税人名称、纳税人识别号、出口货物名称等数据，生成对应清册。由电子口岸调用税务接口，将数据回传至税务部门
     * @param content
     * @param bizId
     * @return
     */
    @Transactional
    public ReponseData pushGoodInfoList4Response(String content, String bizId) {

        int truncateLength = appProperties.getTruncateLength();

        ReponseData reponseData = new ReponseData();

        CompanyInfoRequestDTO companyInfoRequestDTO = GsonUtils.getDateFormatGson("yyyy-MM-dd HH:mm:ss").fromJson(content, CompanyInfoRequestDTO.class);

        checkRequestDTO(companyInfoRequestDTO,reponseData);
        if(DzkaResultCode.UNDEFINED_ERROR.getCode().equals(reponseData.getStatus())){
            return reponseData;
        }

        Date pushTime = companyInfoRequestDTO.getPushTime();

        if(pushTime==null || CollectionUtils.isEmpty(companyInfoRequestDTO.getCompanyList())){
            reponseData.setResultCode(DzkaResultCode.REQUEST_FIELD_EMPTY);
            return reponseData;
        }

        for (CompanyInfoDTO infoDTO : companyInfoRequestDTO.getCompanyList()) {
            if(infoDTO.getDeclareDate()==null || CollectionUtils.isEmpty(infoDTO.getGoodInfoList())){
                reponseData.setResultCode(DzkaResultCode.REQUEST_FIELD_EMPTY);
                return reponseData;
            }

            EnterpriseDeclareModel recordModel = new EnterpriseDeclareModel();
            recordModel.setId(commonService.nextVal("INTERFACE_ENTERPRISE_DECLARE"));
            recordModel.setPushtime(pushTime);
            TlBeanUtils.copyPropertiesIgnoreNull(infoDTO,recordModel);
            recordModel.setBizid(bizId);
            recordModel.setDeclaredate(infoDTO.getDeclareDate());

            String goodlistStr="";
            boolean isTruncate=false;
            for (Map map : infoDTO.getGoodInfoList()) {
                String gName = (String)map.get("gName");
                if(StringUtils.isEmpty(goodlistStr)){
                    goodlistStr=gName;
                }else {
                    goodlistStr=","+gName;
                }
            }
            if(goodlistStr.length()>truncateLength){
                isTruncate = true;
            }
            if(isTruncate){
                recordModel.setJgbz("1");
            }else {
                recordModel.setJgbz("0");
            }
            recordModel.setGoodinfo(truncateByBytesForGBK(goodlistStr,truncateLength));
            declareModelMapper.insertSelective(recordModel);
        }

        List<String> nsrsbhs = tlFxglMapper.selectDeclareInterfacePushNsrsbh();
        for (String nsrsbh : nsrsbhs){
            InterfacePushNsrsbhModel nsrsbhModel = new InterfacePushNsrsbhModel();
            nsrsbhModel.setId(commonService.nextVal("INTERFACE_PUSH_NSRSBH"));
            nsrsbhModel.setNsrsbh(nsrsbh);

            try {
                interfacePushNsrsbhModelMapper.insertSelective(nsrsbhModel);
            } catch (Exception e) {
                LOGGER.warn("【{}】插入INTERFACE_PUSH_NSRSBH出现异常，错误信息：{}",nsrsbh,e.getMessage());
            }
        }

        reponseData.setResultCode(DzkaResultCode.SUCCESS);
        return reponseData;
    }
    /**
     * 针对新发生海关备案的企业，整理其纳税人名称、社会信用代码、业务发生日期信息，按照固定格式生成企业清册。由电子口岸调用税务接口，将数据回传至税务部门
     * @return
     * @param content
     * @param bizId
     */
    @Transactional
    public ReponseData pushCompanyList4Response(String content, String bizId) {

        ReponseData reponseData = new ReponseData();

        CompanyInfoRequestDTO companyInfoRequestDTO = new Gson().fromJson(content, CompanyInfoRequestDTO.class);

        checkRequestDTO(companyInfoRequestDTO,reponseData);
        if(DzkaResultCode.UNDEFINED_ERROR.getCode().equals(reponseData.getStatus())){
            return reponseData;
        }

        Date pushTime = companyInfoRequestDTO.getPushTime();

        if(pushTime==null || CollectionUtils.isEmpty(companyInfoRequestDTO.getCompanyList())){
            reponseData.setResultCode(DzkaResultCode.REQUEST_FIELD_EMPTY);
            return reponseData;
        }

        for (CompanyInfoDTO infoDTO : companyInfoRequestDTO.getCompanyList()) {

            if(infoDTO.getRgDate()==null){
                reponseData.setResultCode(DzkaResultCode.REQUEST_FIELD_EMPTY);
                return reponseData;
            }

            EnterpriseRecordModel recordModel = new EnterpriseRecordModel();
            recordModel.setScc(infoDTO.getScc());
            EnterpriseRecordModel selectOne = enterpriseRecordModelMapper.selectOne(recordModel);
            if(selectOne!=null){
                recordModel.setPushtime(pushTime);
                TlBeanUtils.copyPropertiesIgnoreNull(infoDTO,recordModel);
                recordModel.setRgdate(infoDTO.getRgDate());
                recordModel.setBizid(bizId);
                enterpriseRecordModelMapper.updateByPrimaryKeySelective(selectOne);
            }else {
                recordModel.setId(commonService.nextVal("INTERFACE_ENTERPRISE_RECORD"));
                recordModel.setPushtime(pushTime);
                TlBeanUtils.copyPropertiesIgnoreNull(infoDTO,recordModel);
                recordModel.setRgdate(infoDTO.getRgDate());
                recordModel.setBizid(bizId);
                enterpriseRecordModelMapper.insertSelective(recordModel);
            }
        }

        List<String> nsrsbhs = tlFxglMapper.selectRecordInterfacePushNsrsbh();
        for (String nsrsbh : nsrsbhs){
            InterfacePushNsrsbhModel nsrsbhModel = new InterfacePushNsrsbhModel();
            nsrsbhModel.setId(commonService.nextVal("INTERFACE_PUSH_NSRSBH"));
            nsrsbhModel.setNsrsbh(nsrsbh);

            try {
                interfacePushNsrsbhModelMapper.insertSelective(nsrsbhModel);
            } catch (Exception e) {
                LOGGER.warn("【{}】插入INTERFACE_PUSH_NSRSBH出现异常，是否税号已存在：{}",nsrsbh,e.getMessage());
            }
        }
        reponseData.setResultCode(DzkaResultCode.SUCCESS);
        return reponseData;
    }

    private ReponseData getDefaultReponseData() {
        ReponseData reponseData = new ReponseData();
        reponseData.setUndefineResultMessage("BizCode代码不存在");
        return reponseData;
    }


    /**
     * 截断保存入库的内容的长度
     * @param res
     * @return
     */
    private String truncate(String res,int len){
        if(org.apache.commons.lang3.StringUtils.isNotBlank(res) && res.length() > len){
            res = res.substring(0, len);
        }
        return res;
    }

    /**
     * 最高效的GBK字节截断实现
     */
    public static String truncateByBytesForGBK(String str, int maxByteLength) {
        if (str == null || str.isEmpty() || maxByteLength <= 0) {
            return str == null ? "" : str;
        }

        Charset gbk = Charset.forName("GBK");
        byte[] bytes = str.getBytes(gbk);

        // 如果不超过限制，直接返回
        if (bytes.length <= maxByteLength) {
            return str;
        }

        // 逐个字符检查，避免截断半个汉字
        StringBuilder sb = new StringBuilder();
        int byteCount = 0;

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            String singleChar = String.valueOf(c);
            int charBytes = singleChar.getBytes(gbk).length;

            // 如果加上这个字符会超限，就停止
            if (byteCount + charBytes > maxByteLength) {
                break;
            }

            sb.append(c);
            byteCount += charBytes;
        }

        return sb.toString();
    }
}
