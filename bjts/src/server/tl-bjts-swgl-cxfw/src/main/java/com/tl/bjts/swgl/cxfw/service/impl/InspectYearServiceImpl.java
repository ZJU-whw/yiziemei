package com.tl.bjts.swgl.cxfw.service.impl;

import com.google.gson.Gson;
import com.tl.bjts.swgl.cxfw.dao.DocFileinfoModelMapper;
import com.tl.bjts.swgl.cxfw.dao.InspectYearMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.domain.DocFileinfoModel;
import com.tl.bjts.swgl.cxfw.model.dto.tzapi.*;
import com.tl.bjts.swgl.cxfw.service.IInspectYearService;
import com.tl.bjts.swgl.cxfw.service.ddoc.ALYunOssHandle;
import com.tl.bjts.swgl.cxfw.utils.TlConst;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.common.ext.model.SimpleResult;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.rpc.RpcAuthHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import tk.mybatis.mapper.entity.Example;

import javax.annotation.Resource;
import java.util.Base64;
import java.util.List;

/**
 * @description
 * @author: Mamf
 * @date: 2026/1/8 17:47
 */
@Service
public class InspectYearServiceImpl implements IInspectYearService {

    private static final Logger LOGGER = LoggerFactory.getLogger(InspectYearServiceImpl.class);

    @Resource
    InspectYearMapper inspectYearMapper;
    @Resource
    DocFileinfoModelMapper docFileinfoModelMapper;
    @Resource
    ALYunOssHandle aLYunOssHandle;
    @Resource
    private RestTemplate restTemplate;

    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    @Override
    public List<InspectYearProjectVO> listInspectYearProject(InspectYearQueryDTO yearQueryDTO) {
        //设置权限税务机关代码
        yearQueryDTO.setSwjgdm(TlUtils.getPreSwjgdm(yearQueryDTO.getSwjgdm()));

        // 年度单证核查立项-查询列表
        List<InspectYearProjectVO> projectVOS =  inspectYearMapper.listInspectYearProject(yearQueryDTO);
        return projectVOS;
    }

    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    @Override
    public List<ProjectBusinessVO> listProjectBusiness(ProjectBusinessQueryDTO yearQueryDTO) {
        List<ProjectBusinessVO> businessVOS = inspectYearMapper.listProjectBusiness(yearQueryDTO);
        /*
         * 状态-已退回，如果退回数量大于0，并且状态为已下达，前端展示为已退回
         */
        if (!CollectionUtils.isEmpty(businessVOS)){
            businessVOS.stream().forEach(item ->{
                List<DzbaClientFileVo> docFileList = inspectYearMapper.queryBusinessDocList(item.getId(),null,TlUtils.getPreSwjgdm(yearQueryDTO.getSwjgdm()));
                for (DzbaClientFileVo fileVo : docFileList){
                    Long edocId = fileVo.getEdocId();
                    DocFileinfoModel fileModel = getDocFileinfoModelByBusikey(edocId);
                    if(fileModel!=null){
                        fileVo.setTitle(fileModel.getTitle());
                        fileVo.setEdocId(null);
                    }
                }
                item.setDocFileList(docFileList);
            });
        }
        return businessVOS;
    }


    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    @Override
    public String getBase64Docfile(DocIdDTO docDTO) {
        Long docid = docDTO.getDocid();
        List<DzbaClientFileVo> docFileList = inspectYearMapper.queryBusinessDocList(null,docid,TlUtils.getPreSwjgdm(docDTO.getSwjgdm()));
        //年度单证核查中查询不到，继续从日常审单核查中查找
        if(CollectionUtils.isEmpty(docFileList)){
            docFileList = inspectYearMapper.queryInspectDailyDocList(null,docid,TlUtils.getPreSwjgdm(docDTO.getSwjgdm()));
        }
        if(!CollectionUtils.isEmpty(docFileList)){
            DzbaClientFileVo dzbaClientFileVo = docFileList.get(0);
            Long edocId = dzbaClientFileVo.getEdocId();
            DocFileinfoModel fileModel = getDocFileinfoModelByBusikey(edocId);
            if(fileModel==null){
                throw new BusinessException("文件状态发生变化，请重新获取最新的核查业务清单后继续提交下载！");
            }
            String rootpath = fileModel.getRootpath();
            String filepath = fileModel.getFilepath();
            byte[] yunData = aLYunOssHandle.getYunData(rootpath, filepath);
            if(yunData==null){
                throw new BusinessException("文件获取失败！");
            }
            return Base64.getEncoder().encodeToString(yunData);
        }else {
            throw new BusinessException("文件不存在！");
        }
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public void doRpcDzbaInspectBackYear(SdhcthDTO sdhcthDTO, Long bussid) {
        if(bussid==null){
            throw new BusinessException("退回操作数据不存在！");
        }
        InspectBackBatchDTO inspectBackBatchDTO = new InspectBackBatchDTO();
        inspectBackBatchDTO.setId(bussid);
        inspectBackBatchDTO.setBackReason(sdhcthDTO.getBackReason());

        String url = "http://bjts.swgl.dzba/dzba/rpc/inspect/business/back/year";
        url = RpcAuthHelper.attachUrl(url);
        String resopnseStr = restTemplate.postForEntity(url,new Gson().toJson(inspectBackBatchDTO),String.class).getBody();
        Gson gson = new Gson();
        SimpleResult rtn = gson.fromJson(resopnseStr,SimpleResult.class);
        if(rtn != null && rtn.getCode() != 0){
            LOGGER.info("退回操作失败，原因：{}", rtn.getMsg());
            throw new BusinessException(rtn.getMsg());
        }

    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public void doRpcDzbaInspectBack(RcSdhcthDTO sdhcthDTO, Long bussid) {

        InspectBackBatchDTO inspectBackBatchDTO = new InspectBackBatchDTO();
        inspectBackBatchDTO.setId(bussid);
        inspectBackBatchDTO.setBackReason(sdhcthDTO.getBackReason());

        String url = "http://bjts.swgl.dzba/dzba/rpc/inspect/business/back";
        url = RpcAuthHelper.attachUrl(url);
        String resopnseStr = restTemplate.postForEntity(url,new Gson().toJson(inspectBackBatchDTO),String.class).getBody();
        Gson gson = new Gson();
        SimpleResult rtn = gson.fromJson(resopnseStr,SimpleResult.class);
        if(rtn != null && rtn.getCode() != 0){
            LOGGER.info("退回操作失败，原因：{}", rtn.getMsg());
            throw new BusinessException(rtn.getMsg());
        }
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public Long getBussIdByNsrEntryId(Long id, String nsrsbh, String entryId, String swjgdm) {

        ProjectBusinessQueryDTO queryDTO = new ProjectBusinessQueryDTO();
        queryDTO.setId(id);
        queryDTO.setNsrsbh(nsrsbh);
        queryDTO.setEntryId(entryId);
        queryDTO.setSwjgdm(TlUtils.getPreSwjgdm(swjgdm));

        List<ProjectBusinessVO> businessVOS = inspectYearMapper.listProjectBusiness(queryDTO);
        if(!CollectionUtils.isEmpty(businessVOS)){
            return businessVOS.get(0).getId();
        }
        return null;
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public List<ProjectBusinessVO> listInspectDailyQuery(BusinessQueryDTO businessQueryDTO) {

        List<ProjectBusinessVO> businessVOS =  inspectYearMapper.listInspectDailyQuery(businessQueryDTO);

        if(!CollectionUtils.isEmpty(businessVOS)){
            businessVOS.stream().forEach(item ->{
                List<DzbaClientFileVo> docFileList = inspectYearMapper.queryInspectDailyDocList(item.getId(),null,TlUtils.getPreSwjgdm(businessQueryDTO.getSwjgdm()));
                for (DzbaClientFileVo fileVo : docFileList){
                    Long edocId = fileVo.getEdocId();
                    DocFileinfoModel fileModel = getDocFileinfoModelByBusikey(edocId);
                    if(fileModel!=null){
                        fileVo.setTitle(fileModel.getTitle());
                        fileVo.setEdocId(null);
                    }
                }
                item.setDocFileList(docFileList);
            });
        }

        return businessVOS;
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public void checkRcSdhcth(BusinessQueryDTO businessQueryDTO) {
        List<ProjectBusinessVO> businessVOS =  inspectYearMapper.listInspectDailyQuery(businessQueryDTO);
        if(CollectionUtils.isEmpty(businessVOS)){
            throw new BusinessException("数据不存在");
        }
    }

    private DocFileinfoModel getDocFileinfoModelByBusikey(Long edocId){
        Example example = new Example(DocFileinfoModel.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("busikey", edocId);
        criteria.andEqualTo("busitype", TlConst.BUSITYPE_INSPECT);
        example.orderBy("id").desc();
        List<DocFileinfoModel> select = docFileinfoModelMapper.selectByExample(example);
        if(!CollectionUtils.isEmpty(select)){
            return select.get(0);
        }else {
            return null;
        }
    }

}
