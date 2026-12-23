package com.tl.bjts.swgl.cxfw.service;

import com.tl.bjts.swgl.cxfw.dao.InterfaceSendDataModelMapper;
import com.tl.bjts.swgl.cxfw.dao.InterfaceSendLogModelMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.model.domain.InterfaceSendDataModel;
import com.tl.bjts.swgl.cxfw.model.domain.InterfaceSendLogModel;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.ApiBizMsg;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.DzkaResultCode;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import javax.annotation.Resource;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;


/**
 * @description 日志记录服务类
 * @author: Mamf
 * @date: 2025/10/12 14:42
 */
@Service
public class InterfaceLogService {

    private static final Logger LOGGER = LoggerFactory.getLogger(InterfaceLogService.class);

    @Resource
    InterfaceSendDataModelMapper interfaceSendDataModelMapper;

    @Resource
    CommonService commonService;

    @Resource
    InterfaceSendLogModelMapper interfaceSendLogModelMapper;

    public boolean exits(String appId, String bizId) {
        return false;
    }

    /**
     * 保存日志
     * @param now
     * @param requestBody
     */
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public InterfaceSendLogModel saveSendLog(Date now, ApiBizMsg requestBody,String clbz) {
        InterfaceSendLogModel interfaceSendLogModel = new InterfaceSendLogModel();
        interfaceSendLogModel.setAppid(requestBody.getAppId());
        interfaceSendLogModel.setBizcode(requestBody.getBizCode());
        interfaceSendLogModel.setBizid(requestBody.getBizId());
        interfaceSendLogModel.setTimestamp(requestBody.getTimestamp());
        interfaceSendLogModel.setSign(requestBody.getSign());
        interfaceSendLogModel.setId(commonService.nextVal("INTERFACE_SEND_LOG"));
        interfaceSendLogModel.setReqtime(now);
        interfaceSendLogModel.setClientIp(requestBody.getClientIp());
        interfaceSendLogModel.setClbz(clbz);
        interfaceSendLogModelMapper.insertSelective(interfaceSendLogModel);

        LOGGER.info("{}-{}-{}：保存调用记录【INTERFACE_SEND_LOG】",interfaceSendLogModel.getAppid(),interfaceSendLogModel.getBizcode(),interfaceSendLogModel.getBizid());

        InterfaceSendDataModel interfaceSendDataModel = new InterfaceSendDataModel();
        interfaceSendDataModel.setBizid(interfaceSendLogModel.getBizid());
        interfaceSendDataModel.setRequest(processContent(requestBody.getContent()));
        interfaceSendDataModelMapper.insertSelective(interfaceSendDataModel);
        LOGGER.info("{}-{}-{}：保存请求报文【INTERFACE_SEND_DATA】",interfaceSendLogModel.getAppid(),interfaceSendLogModel.getBizcode(),interfaceSendLogModel.getBizid());

        return interfaceSendLogModel;
    }


    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void updateLogResponseDate(String bizid, String reponse, String resultCode,Date resptime) {
        InterfaceSendDataModel interfaceSendDataModel = new InterfaceSendDataModel();
        interfaceSendDataModel.setBizid(bizid);
        interfaceSendDataModel.setResponse(processContent(reponse));
        interfaceSendDataModelMapper.updateByPrimaryKeySelective(interfaceSendDataModel);

        Example ep = new Example(InterfaceSendLogModel.class);
        Example.Criteria criteria = ep.createCriteria();
        criteria.andEqualTo("bizid",bizid);

        InterfaceSendLogModel logModel = new InterfaceSendLogModel();
        logModel.setRsptime(resptime);
        if(DzkaResultCode.SUCCESS.getCode().equals(resultCode)){
            //成功
            logModel.setClbz("1");
        }else {
            //失败
            logModel.setClbz("0");
        }
        interfaceSendLogModelMapper.updateByExampleSelective(logModel,ep);

        LOGGER.info("BizId:{}：更新接口返回报文信息【INTERFACE_SEND_LOG】",bizid);
    }

    private byte[] processContent(String content) {
        if(StringUtils.isEmpty(content)){
            return null;
        }else {
            return content.getBytes(StandardCharsets.UTF_8);
        }
    }

    /**
     * 通用插入日志记录（供其他服务使用）
     * @param logModel 日志实体
     */
    public void insertSelective(InterfaceSendLogModel logModel) {
        if(logModel != null && logModel.getId() != null){
            interfaceSendLogModelMapper.insertSelective(logModel);
            LOGGER.info("保存日志记录【INTERFACE_SEND_LOG】bizId:{}", logModel.getBizid());
        }
    }

    /**
     * 根据bizId查询日志记录
     * @param bizId 业务ID
     * @return 日志记录
     */
    public InterfaceSendLogModel selectByBizId(String bizId) {
        if(StringUtils.isEmpty(bizId)){
            return null;
        }
        Example example = new Example(InterfaceSendLogModel.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("bizid", bizId);
        return interfaceSendLogModelMapper.selectOneByExample(example);
    }

    /**
     * 根据example条件查询单条记录
     * @param example 查询条件
     * @return 日志记录
     */
    public InterfaceSendLogModel selectOneByExample(Example example) {
        List<InterfaceSendLogModel> logModels = interfaceSendLogModelMapper.selectByExample(example);
        if (!CollectionUtils.isEmpty(logModels)){
            return logModels.get(0);
        }
        return null;
    }

    /**
     * 根据bizId更新日志记录
     * @param bizId 业务ID
     * @param logModel 待更新的日志实体
     */
    public void updateByBizid(String bizId, InterfaceSendLogModel logModel) {
        if(StringUtils.isEmpty(bizId) || logModel == null){
            return;
        }
        Example example = new Example(InterfaceSendLogModel.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("bizid", bizId);
        interfaceSendLogModelMapper.updateByExampleSelective(logModel, example);
        LOGGER.info("根据bizId更新日志记录【INTERFACE_SEND_LOG】bizId:{}", bizId);
    }
}
