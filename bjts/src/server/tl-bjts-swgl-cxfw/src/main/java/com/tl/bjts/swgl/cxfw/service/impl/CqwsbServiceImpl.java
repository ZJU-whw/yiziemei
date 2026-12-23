package com.tl.bjts.swgl.cxfw.service.impl;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.dao.RcglCqwsbDataModelMapper;
import com.tl.bjts.swgl.cxfw.dao.RcglCqwsbHtrzModelMapper;
import com.tl.bjts.swgl.cxfw.dao.TlCqwsbMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.JsyjEnum;
import com.tl.bjts.swgl.cxfw.model.ResultCode;
import com.tl.bjts.swgl.cxfw.model.domain.RcglCqwsbDataModel;
import com.tl.bjts.swgl.cxfw.model.domain.RcglCqwsbHtrzModel;
import com.tl.bjts.swgl.cxfw.model.domain.SysDict;
import com.tl.bjts.swgl.cxfw.model.domain.SysUser;
import com.tl.bjts.swgl.cxfw.model.dto.cqwsb.CqWsbDTO;
import com.tl.bjts.swgl.cxfw.model.dto.cqwsb.FjUpdateDTO;
import com.tl.bjts.swgl.cxfw.model.vo.cqwsb.*;
import com.tl.bjts.swgl.cxfw.service.CqwsbService;
import com.tl.bjts.swgl.cxfw.utils.TlConst;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.common.ext.utils.*;
import com.tl.common.utils.MyFpxxParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tk.mybatis.mapper.entity.Example;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @description 长期未申报服务实现类
 * @author: Mamf
 * @date: 2024/12/30 14:12
 */
@Service
public class CqwsbServiceImpl implements CqwsbService{

    private static final Logger LOGGER = LoggerFactory.getLogger(CqwsbServiceImpl.class);

    @Resource
    TlCqwsbMapper tlCqwsbMapper;

    @Resource
    RcglCqwsbDataModelMapper rcglCqwsbDataModelMapper;

    @Resource
    RcglCqwsbHtrzModelMapper rcglCqwsbHtrzModelMapper;

    @Resource
    AppProperties appProperties;

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JSXT)
    public List<YzqcItemVo> queryYzqclList(CqWsbDTO dto) {
        return tlCqwsbMapper.selectYzqclList(dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<RcglCqwsbDataModel> queryYzqclYclList(CqWsbDTO dto) {
        dto.setCzflag(TlConst.YQWSB_ZMS_WQR);
        return tlCqwsbMapper.selectCqwsbDataList(dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void submitYzqcl(List<CqWsbDTO.DjxhCkpzDTO> ckpzs, String zmtbz, SysUser currentUser) {
        if(CollectionUtils.isEmpty(ckpzs)){
            return;
        }

        for (CqWsbDTO.DjxhCkpzDTO ckpzModel : ckpzs) {
            if(StringUtils.isEmpty(ckpzModel.getDjxh())
                    || StringUtils.isEmpty(ckpzModel.getCkbgdh())){
                throw new BusinessException(ResultCode.REQ_FORMAT_ERROR);
            }

            RcglCqwsbDataModel dto = new RcglCqwsbDataModel();
            dto.setDjxh(new BigDecimal(ckpzModel.getDjxh()));
            dto.setCkbgdh(ckpzModel.getCkbgdh());

            RcglCqwsbDataModel dataModel = rcglCqwsbDataModelMapper.selectOne(dto);

            /**
             * A）	如果长期未申报数据表没有对应报关单，则新增
             * B）	如果已经存在对应报关单，则判断依职权征免税是否与长期未申报数据表征免税（nvl(企业确认结果，报关单信息的征免税类型)）是否一致，
             * 一致则忽略，不一致则更新长期未申报数据表征免税类型、数据来源、新增日期，并清除企业确认信息和税局审核信息
             */
            if(dataModel==null){
                CqWsbDTO p = new CqWsbDTO();
                p.setDjxh(ckpzModel.getDjxh());
                p.setCkpzhm(ckpzModel.getCkbgdh());

                p.setSwjgdm(currentUser.getSwjgDm());
                p.setQxdm(TlUtils.getPreSwjgdm(p.getSwjgdm()));

                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
                List<YzqcItemVo> itemVos = queryYzqclList(p);
                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);

                YzqcItemVo yzqcItemVo = itemVos.get(0);

                RcglCqwsbDataModel model = new RcglCqwsbDataModel();
                TlBeanUtils.copyPropertiesIgnoreNull(yzqcItemVo,model);
                model.setSjly(currentUser.getCzryDm());
                model.setCjrq(new Date());
                model.setZmtbz(zmtbz);
                rcglCqwsbDataModelMapper.insertSelective(model);
            }else {
                /**
                 * A）	如果长期未申报数据表没有对应报关单，则新增；
                 * B）	如果已经存在对应报关单，则判断依职权征免税是否与长期未申报数据表征免税（nvl(企业确认结果，报关单信息的征免税类型)）是否一致，
                 *      一致则忽略，不一致则更新长期未申报数据表征免税类型、数据来源、新增日期，并清除企业确认信息和税局审核信息。
                 */
                boolean isEqual = zmtbz.equals(dataModel.getZmtbz());
                if(isEqual){
                   continue;
                }
                RcglCqwsbDataModel cqwsbDataModel = new RcglCqwsbDataModel();
                cqwsbDataModel.setZmtbz(zmtbz);
                cqwsbDataModel.setSjly(currentUser.getCzryDm());

                tlCqwsbMapper.updateRcglDataByPrimaryKey(cqwsbDataModel,dataModel.getCkbgdh(),dataModel.getDjxh(),dataModel.getZmtbz());
            }
        }
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List queryShmxList(CqWsbDTO dto) {
        dto.setCzflag("0");
        if(!StringUtils.isEmpty(dto.getZgswjgks())){
            dto.setZgswjgks(TlUtils.getPreSwjgdm(dto.getZgswjgks()));
        }
        if(!StringUtils.isEmpty(dto.getJdxzDm())){
            if(dto.getJdxzDm().length()<=6){
                dto.setJdxzDm(TlUtils.getPreSwjgdm(dto.getJdxzDm()));
            }else {
                dto.setJdxzDm(dto.getJdxzDm());
            }
        }
        return tlCqwsbMapper.selectCqwsbDataList(dto);
    }


    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List queryShmxHtrzList(CqWsbDTO dto) {

        Example ep = new Example(RcglCqwsbHtrzModel.class);
        Example.Criteria criteria = ep.createCriteria();

        criteria.andEqualTo("djxh",new BigDecimal(dto.getDjxh()));
        criteria.andEqualTo("ckbgdh",dto.getCkpzhm());

        ep.setOrderByClause("SWSH_RQ desc");
        return rcglCqwsbHtrzModelMapper.selectByExample(ep);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void submitShmx(RcglCqwsbDataModel dto, SysUser user) {
        CqwsbServiceImpl currentProxy = (CqwsbServiceImpl)AopContext.currentProxy();
        currentProxy.submitShmxProxy(dto,user);
    }

    @Transactional
    public void submitShmxProxy(RcglCqwsbDataModel dto, SysUser user){
        Example ep = new Example(RcglCqwsbDataModel.class);
        Example.Criteria criteria = ep.createCriteria();
        criteria.andEqualTo("djxh",dto.getDjxh());
        criteria.andEqualTo("ckbgdh",dto.getCkbgdh());


        RcglCqwsbDataModel update = new RcglCqwsbDataModel();
        update.setSwshZt(dto.getSwshZt());
        update.setSwshHtyj(dto.getSwshHtyj());
        update.setSwshRy(user.getCzryMc());
        update.setSwshRq(new Date());

        /**
         * 查询出更新之前原数据的状态
         */
        RcglCqwsbDataModel model = rcglCqwsbDataModelMapper.selectOneByExample(ep);

        if(TlConst.SWSHZT_NO_PASS.equals(dto.getSwshZt())){
            if(StringUtils.isEmpty(dto.getSwshHtyj()) && StringUtils.isEmpty(model.getJsYd())){
                throw new BusinessException("审核不通过且无机审意见，税务审核回退意见不能为空！");
            }
            /**
             * 如果税务审核之前已经通过了，补一条上次审核通过的日志
             */
            if(TlConst.SWSHZT_PASS.equals(model.getSwshZt())){
                addRecordHrtz(null,ep);
            }
            //记录审核不通过日志
            addRecordHrtz(update,ep);
            tlCqwsbMapper.lockDocFileByZmbh(model.getCkbgdh(),model.getNsrsbh(),"N");
        }else {
            if(TlConst.ZMTBZ_ZS.equals(model.getZmtbz()) && TlConst.QYQRZT_MS.equals(model.getQyqrZt())){
                throw new BusinessException("依职权处理结果为【征税】，与企业提交确认结果【免税】不一致！");
            }
            tlCqwsbMapper.lockDocFileByZmbh(model.getCkbgdh(),model.getNsrsbh(),"Y");
        }
        rcglCqwsbDataModelMapper.updateByExampleSelective(update,ep);
    }


    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<ShmxTjVo> queryShmxTjList(CqWsbDTO dto, SysUser currentUser) {

        String qxdm = TlUtils.getPreSwjgdm(currentUser.getSwjgDm());

        String querySwjgQxdm = TlUtils.getPreSwjgdm(dto.getSwjgdm());
        dto.setQxdm(qxdm);
        if(querySwjgQxdm.length()<7){
            return tlCqwsbMapper.selectShmxTjBySwjg(dto);
        }else {
            return tlCqwsbMapper.selectShmxTjByNsrqy(dto);
        }
    }

    @Override
    public void executeCqwsbZdshTask(String lockId) {
        CqWsbDTO cqWsbDTO = new CqWsbDTO();
        cqWsbDTO.setQxdm("133");
        cqWsbDTO.setCzflag(TlConst.YQWSB_ZDSH_TASK);
        cqWsbDTO.setTqbz(lockId);
        cqWsbDTO.setOrderSql(" a.qyqr_zt desc,a.cjrq desc");

        int pageSize = appProperties.getTaskPageSize();
        int page=1;
        List<RcglCqwsbDataModel> dataModels=new ArrayList<>();

        int cnt=0;
        do {
            PageHelper.startPage(page,pageSize);

            if (!CollectionUtils.isEmpty(dataModels)) {
                dataModels.clear();
            }
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
            dataModels = tlCqwsbMapper.selectCqwsbDataList(cqWsbDTO);

            cnt = cnt+dataModels.size();
            processRcglCqwsbData(dataModels,false);
            page=page+1;
            if (page % 100 == 0) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e){
                    LOGGER.error("中断异常,",e);
                    Thread.currentThread().interrupt();
                }
            }
        }while (!CollectionUtils.isEmpty(dataModels) && dataModels.size()==pageSize);

        LOGGER.info("处理任务条数：{}",cnt);
    }

    private void processRcglCqwsbData(List<RcglCqwsbDataModel> dataModels,boolean isHandler){
        for (RcglCqwsbDataModel dataModel : dataModels) {
            processCqwsbZdshTask(dataModel,isHandler);
        }
    }

    @Override
    public void processCqwsbZdshTask(RcglCqwsbDataModel dataModel,boolean isHandler) {
        if(dataModel==null){
            return;
        }

        boolean isExistError=false;
        //某所属期 征税无票销售申报表附表信息与属期所有报关单数据比较结果
        Map<String,String> zsWpxsType = new HashMap<>();
        //某所属期 免税无票销售申报表附表信息与属期所有报关单数据比较结果
        Map<String,String> msWpxsType = new HashMap<>();
        //某所属期 出口业务的进项税额转出合计数与金三纳税申报表附表二的进项税额转出数（免税项目栏次）比较结果
        Map<String, String> jxseType = new HashMap<>();


        if (!TlConst.SWSHZT_WSH.equals(dataModel.getSwshZt())){
            return;
        }
        if (isHandler){
            LOGGER.info("机审处理数据开始，请求参数：{}",GsonUtils.getDefaultGson().toJson(dataModel));
        }

        RcglCqwsbDataModel p = new RcglCqwsbDataModel();
        p.setCkbgdh(dataModel.getCkbgdh());
        p.setDjxh(dataModel.getDjxh());
        p.setJsZt(isHandler ? TlConst.JS_ZT_WSH : dataModel.getJsZt());
        p.setSwshZt(dataModel.getSwshZt());

        //已经机审的无需再次机审 如果手动前面会设置为未机审状态
        if (!TlConst.JS_ZT_WSH.equals(p.getJsZt())){
            return;
        }

        //机审1：检查所有未机审+未人工审核出口数据是否已退税申报
        try {
            checkWjsAndWshData(dataModel,p,isHandler);
        } catch (Exception e) {
            isExistError=true;
            LOGGER.error("机审处理数据异常【检查所有未机审+未人工审核出口数据是否已退税申报】，登记序号：{},出口报关单号：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),e);
        }

        //2026.09.10 取消，见云效（JDGL-389)
        //机审2：检查所有征免税状态为“可退税/文库调整”+未机审+未人工审核出口数据是否已不适用出口退免税
//        try {
//            checkKtsData(dataModel,p,isHandler);
//        } catch (Exception e) {
//            isExistError=true;
//            LOGGER.error("机审处理数据异常【检查所有征免税状态为“可退税/文库调整”+未机审+未人工审核出口数据是否已不适用出口退免税】，登记序号：{},出口报关单号：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),e);
//        }

        //如果机审1和机审2有疑点，就直接结束
        if (!TlConst.JS_ZT_WSH.equals(p.getJsZt())){
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
            rcglCqwsbDataModelMapper.updateByPrimaryKeySelective(p);
            if (isHandler){
                LOGGER.info("机审处理数据结束，机审状态：{}，机审意见描述:{}",p.getJsZt(),p.getJsYd());
                processJsReturnMsg(p.getJsZt(),isExistError);
            }
            return;
        }

        //qyqrzt 征税
        if (TlConst.QYQRZT_ZS.equals(dataModel.getQyqrZt())){
            //机审3：检查“确认已征税”+“开具出口发票”+未机审+未人工审核出口数据
            try {
                checkZsAndKjfpData(dataModel,p,isHandler);
            } catch (Exception e) {
                isExistError=true;
                LOGGER.error("机审处理数据异常【检查“确认已征税”+“开具出口发票”+未机审+未人工审核出口数据】，登记序号：{},出口报关单号：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),e);
            }

            //机审4：检查“确认已征税”+“无票销售”+未机审+未人工审核出口数据
            try {
                checkZsAndWpxsData(dataModel,p,zsWpxsType,isHandler);
            } catch (Exception e) {
                isExistError=true;
                LOGGER.error("机审处理数据异常【检查“确认已征税”+“无票销售”+未机审+未人工审核出口数据】，登记序号：{},出口报关单号：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),e);
            }
            //qyqrzt 免税
        }else  if (TlConst.QYQRZT_MS.equals(dataModel.getQyqrZt())){
            //机审5：检查“确认已免税”+“开具出口发票”+未机审+未人工审核出口数据
            try {
                checkMsKjfpData(dataModel,p,isHandler);
            } catch (Exception e) {
                isExistError=true;
                LOGGER.error("机审处理数据异常【检查“确认已免税”+“开具出口发票”+未机审+未人工审核出口数据】，登记序号：{},出口报关单号：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),e);
            }

            //机审6：检查“确认已免税”+“无票销售”+未机审+未人工审核出口数据
            try {
                checkMsWpxsData(dataModel,p,msWpxsType,isHandler);
            } catch (Exception e) {
                isExistError=true;
                LOGGER.error("机审处理数据异常【检查“确认已免税”+“无票销售”+未机审+未人工审核出口数据】，登记序号：{},出口报关单号：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),e);
            }

            //机审7：检查“确认已免税”+有进货凭证号+未机审+未人工审核出口数据
            try {
                checkMsJhpzhData(dataModel,p,jxseType,isHandler);
            } catch (Exception e) {
                isExistError=true;
                LOGGER.error("机审处理数据异常【检查“确认已免税”+有进货凭证号+未机审+未人工审核出口数据】，登记序号：{},出口报关单号：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),e);
            }

            //机审8：检查“确认已免税”+无进货凭证号+未机审+未人工审核出口数据
            try {
                checkMsWjhpzhData(dataModel,p,jxseType,isHandler);
            } catch (Exception e) {
                isExistError=true;
                LOGGER.error("机审处理数据异常【检查“确认已免税”+无进货凭证号+未机审+未人工审核出口数据】，登记序号：{},出口报关单号：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),e);
            }

            //qyqrzt 非销售业务
        } else if (TlConst.QYQRZT_FXSYW.equals(dataModel.getQyqrZt())){
            //机审9：非销售业务
            try {
                checkFxsywData(dataModel,p,isHandler);
            } catch (Exception e) {
                isExistError=true;
                LOGGER.error("机审处理数据异常【检查“非销售业务”数据】，登记序号：{},出口报关单号：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),e);
            }
        } else if (TlConst.QYQRZT_DSB.equals(dataModel.getQyqrZt())
                && TlConst.TSJSFSDM_WM.equals(dataModel.getTsjsffdm())){
            //机审10：检查“确认待申报退税”（仅针对外贸企业）
            try {
                checkWmQrDsbData(dataModel,p,isHandler);
            } catch (Exception e) {
                isExistError=true;
                LOGGER.error("机审处理数据异常【检查外贸企业确认“确认待申报退税”数据】，登记序号：{},出口报关单号：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),e);
            }
        }

        MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
        rcglCqwsbDataModelMapper.updateByPrimaryKeySelective(p);
        if (isHandler){
            LOGGER.info("机审处理数据结束，机审状态：{}，机审意见描述:{}",p.getJsZt(),p.getJsYd());
            processJsReturnMsg(p.getJsZt(),isExistError);
        }
    }

    /**
     * 检查“确认待申报退税”（仅针对外贸企业）
     * @param dataModel
     * @param p
     * @param isHandler
     */
    private void checkWmQrDsbData(RcglCqwsbDataModel dataModel, RcglCqwsbDataModel p, boolean isHandler) {
        boolean b = TlConst.QYQRZT_DSB.equals(dataModel.getQyqrZt()) && TlConst.SWSHZT_WSH.equals(p.getSwshZt());
        if (!b){
            return;
        }
        if (isHandler){
            LOGGER.info("机审10：检查外贸企业确认“确认待申报退税”，登记序号：{},出口报关单号：{},退税计算方式：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),dataModel.getTsjsffdm());
        }

        String msjhpzh = dataModel.getMsJhpzh()==null ? "" : dataModel.getMsJhpzh();

        if (StringUtils.isEmpty(msjhpzh)){
            setJsYd(p,JsyjEnum.JSYJ_4101.getCode(),
                    JsyjEnum.JSYJ_4101.getModel(),
                    Boolean.FALSE);
            return;
        }

        //提取进项发票票面信息
        List<String> jhpzhms = Arrays.asList(msjhpzh.split(","));

        //发票认证信息
        List<JhpzxxVo> jhpzxxVos = new ArrayList<>();
        //发票货物信息
        List<JhpzMxxxVo> jhpzMxxxVos = new ArrayList<>();
        for (String fphm : jhpzhms){
            //获取认证信息
            JhpzxxVo jhpzxxVo = this.queryJxfpxx(dataModel.getNsrsbh(), fphm,isHandler);
            if (null != jhpzxxVo){
                jhpzxxVos.add(jhpzxxVo);
                //获取货物信息
                List<JhpzMxxxVo> hwxxs = this.queryJxhwxx(jhpzxxVo,isHandler);
                if (!CollectionUtils.isEmpty(hwxxs)) {
                    jhpzMxxxVos.addAll(hwxxs);
                }
            }
        }

        if (isHandler){
            LOGGER.info("机审10：获取发票认证信息为：{}",GsonUtils.getDefaultGson().toJson(jhpzxxVos));
            LOGGER.info("机审10：获取发票货物信息为：{}",GsonUtils.getDefaultGson().toJson(jhpzMxxxVos));
        }

        //检查1：所有进货发票信息不存在，设置机审不通过，机审疑点“未找到对应的进货发票信息”
        if (CollectionUtils.isEmpty(jhpzxxVos)){
            setJsYd(p,JsyjEnum.JSYJ_4102.getCode(),
                    JsyjEnum.JSYJ_4102.getModel(),
                    Boolean.FALSE);
        }else {
            //筛选其中的增值税专用发票,后续机审使用
            List<JhpzxxVo> zpFpList;
            //检查2：检查进货发票的货物信息是否存在与报关单货物信息相符数据，不存在则设置机审不通过，机审疑点“进货发票中未找到与报关单出口商品名称相符的货物明细”
            if (StringUtils.isEmpty(dataModel.getGfhhgspmc()) || CollectionUtils.isEmpty(jhpzMxxxVos)){
                setJsYd(p,JsyjEnum.JSYJ_4201.getCode(),
                        JsyjEnum.JSYJ_4201.getModel(),
                        Boolean.FALSE);
            }

            Map<String, List<JhpzMxxxVo>> jhpzMxMap = jhpzMxxxVos.stream().collect(Collectors.groupingBy(item -> item.getFpdm() + item.getFphm()));
            List<String> matchFphms = new ArrayList<>();
            for (String fphm : jhpzhms){
                List<JhpzMxxxVo> mxVo = jhpzMxMap.get(fphm);
                if (!CollectionUtils.isEmpty(mxVo)){
                    for (JhpzMxxxVo vo : mxVo ){
                        if (StringUtils.isEmpty(vo.getXmmc())){
                            continue;
                        }
                        //进项发票货物信息可能包含税收分类名称，需要去掉 格式 *税收分类名称*货物名称
                        String xmmc = TlUtils.jxfpHwmcSplitSsflmc(vo.getXmmc());
                        if (xmmc.contains(dataModel.getGfhhgspmc()) || dataModel.getGfhhgspmc().contains(xmmc)){
                            matchFphms.add(fphm);
                        }
                    }
                }
            }
            if (CollectionUtils.isEmpty(matchFphms)) {
                setJsYd(p,JsyjEnum.JSYJ_4201.getCode(),
                        JsyjEnum.JSYJ_4201.getModel(),
                        Boolean.FALSE);
            }
            //外贸企业从获取名称匹配成功的的发票中筛选专用发票
            zpFpList = jhpzxxVos.stream().filter(item -> matchFphms.contains(item.getFpdm() + item.getFphm()) && TlConst.JHPZ_FPPZDM_ZP.equals(item.getFppzDm())).collect(Collectors.toList());


            //检查3：筛选与报关单货物信息相符的进货发票，判断发票种类，不存在增值税专用发票（全部为普票），不需要检查是否进项转出，设置机审通过
            if (!CollectionUtils.isEmpty(zpFpList)){
                //存在认证用途为“抵扣”的专用发票
                List<JhpzxxVo> zpFpDkList = zpFpList.stream().filter(item -> TlConst.JHPZ_FPYT_DK.equals(item.getHxytDm())).collect(Collectors.toList());
                if (!CollectionUtils.isEmpty(zpFpDkList)){
                    setJsYd(p,JsyjEnum.JSYJ_4301.getCode(),
                            JsyjEnum.JSYJ_4301.getModel(),
                            Boolean.FALSE);
                }
            }else {
                setJsYd(p,JsyjEnum.JSYJ_4302.getCode(),
                        JsyjEnum.JSYJ_4302.getModel(),
                        Boolean.FALSE);
            }
        }

        //设置机审通过。
        setJsYd(p,JsyjEnum.JSYJ_0500.getCode(),
                JsyjEnum.JSYJ_0500.getModel(),
                Boolean.TRUE);
        if (isHandler){
            LOGGER.info("机审10：检查外贸企业确认“确认待申报退税”结束，登记序号：{},出口报关单号：{},机审状态：{}，机审意见：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),p.getJsZt(),p.getJsYd());
        }

    }

    private void processJsReturnMsg(String jszt,boolean isExistError){
        if(isExistError){
            throw new BusinessException("机审触发异常，请联系省局运维。");
        }else if(TlConst.JS_ZT_SHYYD.equals(jszt)){
            throw new BusinessException("机审发现问题，请结合机审意见进一步审核。");
        }else if(TlConst.JS_ZT_SHTG.equals(jszt)){
            throw new BusinessException("机审通过");
        }
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public int countWshShmxList(CqWsbDTO dto) {
        dto.setCzflag("4"); //待审核明细列表查询
        if(!StringUtils.isEmpty(dto.getZgswjgks())){
            dto.setZgswjgks(TlUtils.getPreSwjgdm(dto.getZgswjgks()));
        }
        if(!StringUtils.isEmpty(dto.getJdxzDm())){
            if(dto.getJdxzDm().length()<=6){
                dto.setJdxzDm(TlUtils.getPreSwjgdm(dto.getJdxzDm()));
            }else {
                dto.setJdxzDm(dto.getJdxzDm());
            }
        }
        return tlCqwsbMapper.selectCountCqwsbDataList(dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public int countShmxList(CqWsbDTO dto) {
        dto.setCzflag("0");
        if(!StringUtils.isEmpty(dto.getZgswjgks())){
            dto.setZgswjgks(TlUtils.getPreSwjgdm(dto.getZgswjgks()));
        }
        if(!StringUtils.isEmpty(dto.getJdxzDm())){
            if(dto.getJdxzDm().length()<=6){
                dto.setJdxzDm(TlUtils.getPreSwjgdm(dto.getJdxzDm()));
            }else {
                dto.setJdxzDm(dto.getJdxzDm());
            }
        }
        return tlCqwsbMapper.selectCountCqwsbDataList(dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public int countShmxTjList(CqWsbDTO dto, SysUser currentUser) {
        String qxdm = TlUtils.getPreSwjgdm(currentUser.getSwjgDm());

        String querySwjgQxdm = TlUtils.getPreSwjgdm(dto.getSwjgdm());
        dto.setQxdm(qxdm);
        if(querySwjgQxdm.length()<7){
            return tlCqwsbMapper.selectShmxTjBySwjg(dto).size();
        }else {
            return tlCqwsbMapper.selectCountShmxTjByNsrqy(dto);
        }
    }

    /**
     * 机审1：检查所有未机审+未人工审核出口数据是否已退税申报
     * @param dataModel
     * @param p
     */
    public void checkWjsAndWshData(RcglCqwsbDataModel dataModel,RcglCqwsbDataModel p,boolean isHandler){
        if (isHandler){
            LOGGER.info("机审1：检查所有未机审+未人工审核出口数据是否已退税申报开始，登记序号：{},出口报关单号：{}",dataModel.getDjxh(),dataModel.getCkbgdh());
        }

        String ckbgdh = dataModel.getCkbgdh();
        BigDecimal djxh = dataModel.getDjxh();
        MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);

        //验证长期未申报数据后期企业是否已经退税申报
        if(ckbgdh.length()==21){
            ZdshConditionVo zdshConditionVo =   tlCqwsbMapper.selectCkbgdConsData(djxh,ckbgdh);
            if (isHandler){
                LOGGER.info("机审1：查询出口退税未申报报关单信息,mapperid:selectCkbgdConsData,请求参数：登记序号：{}，报关单号：{},返回数据：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),GsonUtils.getDefaultGson().toJson(zdshConditionVo));
            }
            if (null != zdshConditionVo){
                //已申报退税:退税申报数量 > 0 获取美元离岸价 > 0 取报关单cytssbjl
                if(zdshConditionVo.getTssbsl().compareTo(BigDecimal.ZERO)>0 || zdshConditionVo.getTssbmylaj().compareTo(BigDecimal.ZERO)>0){
                    dataModel.setCytssbjl(zdshConditionVo.getCytssbjl());
                    //报关单已开具代理证明：开具代理证明数量 > 0 取代理证明号
                }else if(zdshConditionVo.getDlsbsl().compareTo(BigDecimal.ZERO)>0){
                    String dlzm =   tlCqwsbMapper.selectDlzm(djxh,ckbgdh);
                    if (isHandler){
                        LOGGER.info("机审1：获取报关单代理证明号,mapperid:selectDlzm,请求参数：登记序号：{}，报关单号：{},返回数据：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),dlzm);
                    }
                    dataModel.setCytssbjl(dlzm);
                    //已全部退运：（法定）出口数量 - 退运数量 =0 取退运证明
                }else if(zdshConditionVo.getCksl().subtract(zdshConditionVo.getTysl()).compareTo(BigDecimal.ZERO)<=0){
                    String tycktszmbh =   tlCqwsbMapper.selectTyCktszmbh(djxh,ckbgdh);
                    if (isHandler){
                        LOGGER.info("机审1：查询报关单退运证明号,mapperid:selectTyCktszmbh,请求参数：登记序号：{}，报关单号：{},返回数据：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),tycktszmbh);
                    }
                    dataModel.setCytssbjl(tycktszmbh);
                }
            }
        }else if(ckbgdh.length()==20){
            ZdshConditionVo zdshConditionVo =   tlCqwsbMapper.selectDlzmConsData(djxh,ckbgdh);
            if (isHandler){
                LOGGER.info("机审1：查询出口退税未申报代理证明信息,mapperid:selectCkbgdConsData,请求参数：登记序号：{}，代理证明号：{},返回数据：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),GsonUtils.getDefaultGson().toJson(zdshConditionVo));
            }
            if (null != zdshConditionVo){
                //已申报退税:退税申报数量 > 0 或者 美元离岸价 > 0 取报关单cytssbjl
                if(zdshConditionVo.getTssbsl().compareTo(BigDecimal.ZERO)>0 || zdshConditionVo.getTssbmylaj().compareTo(BigDecimal.ZERO)>0){
                    dataModel.setCytssbjl(zdshConditionVo.getCytssbjl());
                    //已全部退运：（法定）出口数量 - 退运数量 =0 取退运证明
                }else if(zdshConditionVo.getCksl().subtract(zdshConditionVo.getTysl()).compareTo(BigDecimal.ZERO)<=0){
                    String tycktszmbh =   tlCqwsbMapper.selectTyCktszmbh(djxh,ckbgdh);
                    if (isHandler){
                        LOGGER.info("机审1：查询代理证明退运证明号,mapperid:selectTyCktszmbh,请求参数：登记序号：{}，代理证明号：{},返回数据：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),tycktszmbh);
                    }
                    dataModel.setCytssbjl(tycktszmbh);
                }
            }
        }
        //设置退税申报记录
        p.setCytssbjl(dataModel.getCytssbjl());

        /**
         * 根据退税申报记录是否为空，对企业填报信息进行判断并设置状态
         */
        if (isHandler){
            LOGGER.info("机审1：根据退税申报记录是否为空，对企业填报信息进行判断并设置状态：企业确认状态：{}，退税申报记录：{}",dataModel.getQyqrZt(),dataModel.getCytssbjl());
        }

        boolean isOwZms = (TlConst.ZMTBZ_WKTZ.equals(dataModel.getZmtbz()) || TlConst.ZMTBZ_TS.equals(dataModel.getZmtbz()));
        // 征免税属性 NOTIN (0,W) + 已申报
        if(!isOwZms){
            if(!StringUtils.isEmpty(dataModel.getCytssbjl())){
                setJsYd(p,JsyjEnum.JSYJ_1300.getCode(),JsyjEnum.JSYJ_1300.formatModel(p.getCytssbjl()),Boolean.FALSE);
                if (isHandler){
                    LOGGER.info("机审1：检查征免税属性 NOTIN (0,W) + 已申报，登记序号：{},出口报关单号：{}，机审状态：{}，机审意见：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),p.getJsZt(),p.getJsYd());
                }
            }
            return;
        }

        Date sysDate = new Date();
        //对企业“未确认”的已申报数据 直接设置机审通过 未确认机审结束
        if(TlConst.QYQRZT_NOT_CONFIRM.equals(dataModel.getQyqrZt()) && !StringUtils.isEmpty(dataModel.getCytssbjl())){
            p.setQyqrRq(sysDate);
            p.setQyqrZt(TlConst.QYQRZT_YSB);
            setJsYd(p,JsyjEnum.JSYJ_0100.getCode(),JsyjEnum.JSYJ_0100.formatModel(p.getCytssbjl()),Boolean.TRUE);
            p.setSwshRq(sysDate);
            p.setSwshZt(TlConst.SWSHZT_PASS);
            p.setSwshRy(TlConst.SHRY_SYSTEM);
            //企业“确认待申报”的已申报数据 直接设置机审通过 确认待申报机审结束
        }else if(TlConst.QYQRZT_DSB.equals(dataModel.getQyqrZt()) && !StringUtils.isEmpty(dataModel.getCytssbjl())){
            p.setQyqrRq(sysDate);
            p.setQyqrZt(TlConst.QYQRZT_YSB);
            setJsYd(p,JsyjEnum.JSYJ_0100.getCode(),JsyjEnum.JSYJ_0100.formatModel(p.getCytssbjl()),Boolean.TRUE);
            p.setSwshRq(sysDate);
            p.setSwshZt(TlConst.SWSHZT_PASS);
            p.setSwshRy(TlConst.SHRY_SYSTEM);
            //对企业“确认已退税”的未申报数据
        }else if(TlConst.QYQRZT_YSB.equals(dataModel.getQyqrZt()) && StringUtils.isEmpty(dataModel.getCytssbjl())){
            setJsYd(p,JsyjEnum.JSYJ_1100.getCode(),JsyjEnum.JSYJ_1100.getModel(),Boolean.FALSE);
            //对企业“确认已退税”的已申报数据 直接设置机审通过 确认已退税机审结束
        }else if(TlConst.QYQRZT_YSB.equals(dataModel.getQyqrZt()) && !StringUtils.isEmpty(dataModel.getCytssbjl())){
            setJsYd(p,JsyjEnum.JSYJ_0100.getCode(),JsyjEnum.JSYJ_0100.formatModel(p.getCytssbjl()),Boolean.TRUE);
            p.setSwshRq(sysDate);
            p.setSwshZt(TlConst.SWSHZT_PASS);
            p.setSwshRy(TlConst.SHRY_SYSTEM);
            //对企业“确认已征税”/“确认已免税”的已申报数据，自动设置机审不通过，机审意见为“已退税申报数据确认为征税/免税”
        }else if((TlConst.QYQRZT_ZS.equals(dataModel.getQyqrZt()) || TlConst.QYQRZT_MS.equals(dataModel.getQyqrZt()) || TlConst.QYQRZT_FXSYW.equals(dataModel.getQyqrZt()))
                && !StringUtils.isEmpty(dataModel.getCytssbjl())){
            setJsYd(p,JsyjEnum.JSYJ_1200.getCode(),JsyjEnum.JSYJ_1200.formatModel(p.getCytssbjl()),Boolean.FALSE);
        }
        if (isHandler){
            LOGGER.info("机审1：检查所有未机审+未人工审核出口数据是否已退税申报结束，登记序号：{},出口报关单号：{}，机审状态：{}，机审意见：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),p.getJsZt(),p.getJsYd());
        }
    }

    /**
     * 机审2：检查所有征免税状态为“可退税/文库调整”+未机审+未人工审核出口数据
     * @param dataModel
     * @param p
     * @return
     */
    @Deprecated
    private void checkKtsData(RcglCqwsbDataModel dataModel,RcglCqwsbDataModel p,boolean isHandler){
        boolean b = (TlConst.ZMTBZ_WKTZ.equals(dataModel.getZmtbz()) || TlConst.ZMTBZ_TS.equals(dataModel.getZmtbz())) &&
                TlConst.JS_ZT_WSH.equals(p.getJsZt()) &&
                TlConst.SWSHZT_WSH.equals(p.getSwshZt());
        if (!b){
            return;
        }
        if (isHandler){
            LOGGER.info("机审2：检查所有征免税状态为“可退税/文库调整”+未机审+未人工审核出口数据开始，登记序号：{},出口报关单号：{}",dataModel.getDjxh(),dataModel.getCkbgdh());
        }
        MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
        String ckbgdh = dataModel.getCkbgdh();
        BigDecimal djxh = dataModel.getDjxh();

        //不适用出口退免税政策出口明细结果表 中查询数据
        BsyzmsVo bsyzmsVo = null;
        if(ckbgdh.length()==21){
            bsyzmsVo = tlCqwsbMapper.selectCkbgdBsytmsData(djxh,ckbgdh);
            if (isHandler){
                LOGGER.info("机审2：查询报关单不适用出口退免税政策出口明细结果表信息,mapperid:selectCkbgdBsytmsData,请求参数：登记序号：{}，报关单号：{},返回数据：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),GsonUtils.getDefaultGson().toJson(bsyzmsVo));
            }
        }else if(ckbgdh.length()==20){
            bsyzmsVo = tlCqwsbMapper.selectDlzmBsytmsData(djxh,ckbgdh);
            if (isHandler){
                LOGGER.info("机审2：查询代理证明不适用出口退免税政策出口明细结果表信息,mapperid:selectDlzmBsytmsData,请求参数：登记序号：{}，报关单号：{},返回数据：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),GsonUtils.getDefaultGson().toJson(bsyzmsVo));
            }
        }
        //如果数据在 不适用出口退免税政策出口明细结果表 中
        if (null != bsyzmsVo){
            //数据来源为“不适用出口退免税政策出口明细结果表”的录入人员代码；
            p.setSjly(bsyzmsVo.getLrrDm());
            //征免税类型为“不适用出口退免税政策出口明细结果表”的征免税意见
            p.setZmtbz(bsyzmsVo.getZmsjyDm());

            Date sysDate = new Date();
            //如果征免税意见为“征税”，判断企业确认状态：
            if (TlConst.ZMSJY_DM_ZS.equals(bsyzmsVo.getZmsjyDm())){
                //企业“未确认”的数据 直接设置机审通过 未确认机审结束
                if (TlConst.QYQRZT_NOT_CONFIRM.equals(dataModel.getQyqrZt())){
                    p.setQyqrRq(sysDate);
                    p.setQyqrZt(TlConst.QYQRZT_ZS);
                    setJsYd(p,JsyjEnum.JSYJ_0200.getCode(),JsyjEnum.JSYJ_0200.getModel(),Boolean.TRUE);
                    p.setSwshRq(sysDate);
                    p.setSwshZt(TlConst.SWSHZT_PASS);
                    p.setSwshRy(TlConst.SHRY_SYSTEM);
                    //企业确认意见设置为“适用征税” 直接设置机审通过 征税机审结束
                }else if (TlConst.QYQRZT_ZS.equals(dataModel.getQyqrZt())){
                    setJsYd(p,JsyjEnum.JSYJ_0200.getCode(),JsyjEnum.JSYJ_0200.getModel(),Boolean.TRUE);
                    p.setSwshRq(sysDate);
                    p.setSwshZt(TlConst.SWSHZT_PASS);
                    p.setSwshRy(TlConst.SHRY_SYSTEM);
                    //其他情况
                }else {
                    setJsYd(p,JsyjEnum.JSYJ_2100.getCode(),JsyjEnum.JSYJ_2100.getModel(),Boolean.FALSE);
                }

                //如果征免税意见为“免税”：
            }else if (TlConst.ZMSJY_DM_MS.equals(bsyzmsVo.getZmsjyDm())){
                //判断企业确认状态：
                //① 企业端未确认，结束，继续下一条；
                if (TlConst.QYQRZT_NOT_CONFIRM.equals(dataModel.getQyqrZt())){
                    LOGGER.info("机审2：企业端未确认，结束，继续下一条");
                    //② 企业端已确认“征税”、“免税”，结束，继续下一条（后续继续调用已确认征税、已确认免税的机审）；
                }else if (TlConst.QYQRZT_ZS.equals(dataModel.getQyqrZt()) || TlConst.QYQRZT_MS.equals(dataModel.getQyqrZt())){
                    LOGGER.info("机审2：企业端已确认“征税”、“免税”，结束，继续下一条（后续继续调用已确认征税、已确认免税的机审）");
                    //③ 企业端确认其他状态，自动设置机审不通过，机审意见为“不适用出口退免税政策”；
                }else{
                    setJsYd(p,JsyjEnum.JSYJ_2200.getCode(),JsyjEnum.JSYJ_2200.getModel(),Boolean.FALSE);
                }
            }
        }
        if (isHandler){
            LOGGER.info("机审2：检查所有征免税状态为“可退税/文库调整”+未机审+未人工审核出口数据结束，登记序号：{},出口报关单号：{}，机审状态：{}，机审意见：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),p.getJsZt(),p.getJsYd());
        }
    }


    /**
     * 机审3：检查“确认已征税”+“开具出口发票”+未机审+未人工审核出口数据
     * @param dataModel
     * @param p
     */
    private void checkZsAndKjfpData(RcglCqwsbDataModel dataModel,RcglCqwsbDataModel p,boolean isHandler){
        boolean b = TlConst.QYQRZT_ZS.equals(dataModel.getQyqrZt()) &&
                TlConst.CKFPBZ_Y.equals(dataModel.getZmsCkfpbz()) &&
                TlConst.SWSHZT_WSH.equals(p.getSwshZt());
        if (!b){
            return;
        }
        if (isHandler){
            LOGGER.info("机审3：检查“确认已征税”+“开具出口发票”+未机审+未人工审核出口数据开始，登记序号：{},出口报关单号：{}",dataModel.getDjxh(),dataModel.getCkbgdh());
        }

        //机审金额计算阈值
        BigDecimal taskLowerJe = appProperties.getTaskLowerJe();
        //机审金额计算误差比例
        BigDecimal taskCalculateRatio = appProperties.getTaskCalculateRatio();

        //查询税率不为0的发票信息
        MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SZDP);
        List<String> ckfphms = Arrays.asList(dataModel.getZmsCkfphm().split(","));

        List<CkfpxxVo> ckfpxxVos = new ArrayList<>();
        //将发票按照数电票和防伪票分组
        List<String> qdfphm = new ArrayList<>();
        for (String ckfphm : ckfphms){
            MyFpxxParser.FpxxAo fpxxAo = MyFpxxParser.parser(ckfphm);
            if (TlConst.FPDM_QUFP.equals(fpxxAo.getFpdm())){
                qdfphm.add(ckfphm);
            }else {
                if (StringUtils.isEmpty(fpxxAo.getFphm()) || StringUtils.isEmpty(fpxxAo.getFpdm())){
                    continue;
                }
                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.DZDZ);
                List<CkfpxxVo> fwfps = tlCqwsbMapper.selectZsCkfpByFwfphm(dataModel.getNsrsbh(), fpxxAo.getFpdm(),fpxxAo.getFphm());
                if (isHandler){
                    LOGGER.info("机审3：查询税率不为0的防伪发票信息,mapperid:selectZsCkfpByFwfphm,请求参数：纳税人识别号：{}，发票代码：{}，发票号码：{},返回数据：{}",dataModel.getNsrsbh(),fpxxAo.getFpdm(),fpxxAo.getFphm(),GsonUtils.getDefaultGson().toJson(ckfpxxVos));
                }
                if (!CollectionUtils.isEmpty(fwfps)){
                    ckfpxxVos.addAll(fwfps);
                }
            }
        }

        if (!CollectionUtils.isEmpty(qdfphm)){
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SZDP);
            List<CkfpxxVo> qdfps = tlCqwsbMapper.selectZsCkfpByFphm(dataModel.getNsrsbh(), qdfphm);
            if (isHandler){
                LOGGER.info("机审3：查询税率不为0的发票信息,mapperid:selectZsCkfpByFphm,请求参数：纳税人识别号：{}，出口发票号：{},返回数据：{}",dataModel.getNsrsbh(),GsonUtils.getDefaultGson().toJson(qdfphm),GsonUtils.getDefaultGson().toJson(ckfpxxVos));
            }
            if (!CollectionUtils.isEmpty(qdfps)){
                ckfpxxVos.addAll(qdfps);
            }
        }

        //检查1：所有征税出口发票号码不存在，设置机审不通过，机审疑点“未找到对应的征税出口发票信息”
        if (CollectionUtils.isEmpty(ckfpxxVos)){
            setJsYd(p,JsyjEnum.JSYJ_3101.getCode(),JsyjEnum.JSYJ_3101.getModel(),Boolean.FALSE);
        }else {
            //检查2：如果企业填写多张出口发票，检查所有出口发票的开票月份是否相同，不相同则设置机审不通过，机审疑点“多份出口发票开票月份不一致”
            Set<String> kpnySet = ckfpxxVos.stream()
                    .filter(fphwxx -> fphwxx.getKprq() != null)
                    .map(fphwxx -> {
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMM");
                        return sdf.format(fphwxx.getKprq()); // 转为年月格式
                    })
                    .collect(Collectors.toSet());

            if (isHandler){
                LOGGER.info("机审3：检查所有出口发票的开票月份是否相同：开票月份如下：{}",GsonUtils.getDefaultGson().toJson(kpnySet));
            }

            if(kpnySet.size() > 1) {
                setJsYd(p,JsyjEnum.JSYJ_3200.getCode(),JsyjEnum.JSYJ_3200.getModel(),Boolean.FALSE);
            }

            //检查3：检查出口发票对应开票月份是否与企业填写的“增值税申报所属期”一致，不一致则设置机审不通过，机审疑点“出口发票开票月份与增值税申报所属期不一致”
            if (kpnySet.size() > 1 || !kpnySet.contains(dataModel.getZmsSbssq())){
                kpnySet.remove(dataModel.getZmsSbssq());
                setJsYd(p,JsyjEnum.JSYJ_3300.getCode(),
                        JsyjEnum.JSYJ_3300.formatModel(kpnySet.iterator().next(),dataModel.getZmsSbssq()),
                        Boolean.FALSE);
            }

            //检查5：比较企业填报出口发票的税额合计C与出口发票对应所有报关单企业填报计提销项税额合计A
            BigDecimal sehjC = ckfpxxVos.stream()
                    .filter(item -> item.getHjse() != null)
                    .map(CkfpxxVo::getHjse)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            //根据征税出口发票号码倒查所有“确认已征税”出口报关单，统计企业填报的应税销售额合计B1、计提销项税额合计B2
            List<String> fphms = ckfpxxVos.stream().map(item -> item.getFpdm() + item.getFphm()).distinct().collect(Collectors.toList());
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
            List<RcglCqwsbDataModel> rcglCqwsbDataModels = tlCqwsbMapper.selectCkbgdByFphmAndQyqrzt(dataModel.getDjxh(), TlConst.QYQRZT_ZS, fphms);
            if (isHandler){
                LOGGER.info("机审3：根据征税出口发票号码倒查所有“确认已征税”出口报关单,mapperid:selectCkbgdByFphmAndQyqrzt,请求参数：纳税人识别号：{}，企业确认状态：{}，发票号码：{}，返回数据：{}",dataModel.getNsrsbh(),TlConst.QYQRZT_ZS,GsonUtils.getDefaultGson().toJson(fphms),GsonUtils.getDefaultGson().toJson(rcglCqwsbDataModels));
            }
            BigDecimal jtxxseA = rcglCqwsbDataModels.stream().filter(item -> item.getZsJtxxse() != null)
                    .map(RcglCqwsbDataModel::getZsJtxxse).reduce(BigDecimal.ZERO, BigDecimal::add);

            if (isHandler){
                LOGGER.info("机审3：统计征税出口发票税额合计C2:{},计提销项税额合计A2：{}",sehjC,jtxxseA);
            }

            //比较C与A，如果C小于A * 下限比例，并且A大于设置的金额下限，设置机审不通过，机审疑点“企业填报出口发票税额合计（C）小于对应报关单企业填报计提销项税额合计（A）合理范围”
            if (jtxxseA.compareTo(taskLowerJe) > 0 && sehjC.compareTo(jtxxseA.multiply(taskCalculateRatio)) < 0) {
                setJsYd(p,JsyjEnum.JSYJ_3501.getCode(),
                        JsyjEnum.JSYJ_3501.formatModel(TlUtils.setScaleLocal(sehjC),TlUtils.setScaleLocal(jtxxseA)),
                        Boolean.FALSE);
            }
        }

        //检查4：比较企业填报计提销项税额A与报关单人民币离岸价计算的计提销项税额B
        BigDecimal zsJtxxseA = dataModel.getZsJtxxse();
        BigDecimal zssl = dataModel.getZssl().multiply(new BigDecimal("0.01"));
        BigDecimal jtxxsexxB = dataModel.getRmblaj().multiply(zssl).divide(BigDecimal.ONE.add(zssl), 4, RoundingMode.HALF_UP);
        if (isHandler){
            LOGGER.info("机审3：企业填报计提销项税额A:{},报关单人民币离岸价计算的计提销项税额B：{}",zsJtxxseA,jtxxsexxB);
        }

        //比较A与B，如果A小于B * 下限比例，并且人民币离岸价大于设置的金额下限 设置机审不通过，机审疑点“企业填报计提销项税额（A）小于按报关单离岸价计算的应征税额（B）合理范围”
        if (dataModel.getRmblaj().compareTo(taskLowerJe) > 0 && zsJtxxseA.compareTo(jtxxsexxB.multiply(taskCalculateRatio)) < 0) {
            setJsYd(p,JsyjEnum.JSYJ_3401.getCode(),
                    JsyjEnum.JSYJ_3401.formatModel(TlUtils.setScaleLocal(zsJtxxseA),TlUtils.setScaleLocal(jtxxsexxB)),
                    Boolean.FALSE);
        }

        //机审结束
        setJsYd(p,JsyjEnum.JSYJ_0301.getCode(),
                JsyjEnum.JSYJ_0301.getModel(),
                Boolean.TRUE);
        if (isHandler){
            LOGGER.info("机审3：检查“确认已征税”+“有票销售”+未机审+未人工审核出口数据结束，登记序号：{},出口报关单号：{},机审状态：{}，机审意见：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),p.getJsZt(),p.getJsYd());
        }
    }

    /**
     * 机审4：检查“确认已征税”+“无票销售”+未机审+未人工审核出口数据
     * @param dataModel
     * @param p
     */
    private void checkZsAndWpxsData(RcglCqwsbDataModel dataModel,RcglCqwsbDataModel p,Map<String,String> zsWpxsType,boolean isHandler){
        boolean b = TlConst.QYQRZT_ZS.equals(dataModel.getQyqrZt()) &&
                !TlConst.CKFPBZ_Y.equals(dataModel.getZmsCkfpbz()) &&
                TlConst.SWSHZT_WSH.equals(p.getSwshZt());
        if (!b){
            return;
        }
        if (isHandler){
            LOGGER.info("机审4：检查“确认已征税”+“无票销售”+未机审+未人工审核出口数据开始，登记序号：{},出口报关单号：{}",dataModel.getDjxh(),dataModel.getCkbgdh());
        }
        //机审金额计算阈值
        BigDecimal taskLowerJe = appProperties.getTaskLowerJe();
        //机审金额计算误差比例
        BigDecimal taskCalculateRatio = appProperties.getTaskCalculateRatio();

        //检查1：比较企业填报计提销项税额A与报关单人民币离岸价计算的计提销项税额B
        BigDecimal zsJtxxseA = dataModel.getZsJtxxse();
        //计提销项税额下限B
        BigDecimal zssl = dataModel.getZssl().multiply(new BigDecimal("0.01"));
        BigDecimal jtxxsexxB = dataModel.getRmblaj().multiply(zssl).divide(BigDecimal.ONE.add(zssl), 4, RoundingMode.HALF_UP);

        if (isHandler){
            LOGGER.info("机审4：企业填报计提销项税额A：{},报关单人民币离岸价计算的计提销项税额B：{}",zsJtxxseA,jtxxsexxB);
        }

        //比较A与B * 下限比例，如果A小于B，并且人民币连价大于设置的金额下限 设置机审不通过，机审疑点“企业填报计提销项税额（A）小于按报关单离岸价计算的应征税额（B）合理范围”
        if (dataModel.getRmblaj().compareTo(taskLowerJe) > 0 && zsJtxxseA.compareTo(jtxxsexxB.multiply(taskCalculateRatio)) < 0) {
            setJsYd(p,JsyjEnum.JSYJ_3401.getCode(),
                    JsyjEnum.JSYJ_3401.formatModel(TlUtils.setScaleLocal(zsJtxxseA),TlUtils.setScaleLocal(jtxxsexxB)),
                    Boolean.FALSE);
        }

        if(!StringUtils.isEmpty(dataModel.getZmsSbssq())){

            //检查2：比较企业填报出口发票的税额合计C与出口发票对应所有报关单企业填报计提销项税额合计A
            String mapKey = dataModel.getNsrsbh() + dataModel.getZmsSbssq();
            String resultType = zsWpxsType.get(mapKey);
            //缓存检查2的结果
            if(StringUtils.isEmpty(resultType)){
                resultType = "0";
                //提取增值税申报表附表填报征税部分信息
                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
                Date ssqtodate = TlDateUtils.getFirstDayOfMonth(TlDateUtils.parseString2Date(dataModel.getZmsSbssq(), "yyyyMM"));
                WkpSbfbxxVo wpxseVo = tlCqwsbMapper.selectZsSbfbxx(dataModel.getDjxh(),ssqtodate);
                if (isHandler){
                    LOGGER.info("机审4：提取增值税申报表附表填报征税部分信息,mapperid:selectZsSbfbxx,请求参数：登记序号：{}，所属期对应月初：{}，返回数据：{}",dataModel.getDjxh(),ssqtodate,GsonUtils.getDefaultGson().toJson(wpxseVo));
                }

                //提取该所属期对应所有“确认已征税”+“无票销售”的报关单数据
                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
                BgdxxVo wpBgdxxVo = tlCqwsbMapper.selectWpxsBgdDataByssq(dataModel.getDjxh(), dataModel.getZmsSbssq(), TlConst.QYQRZT_ZS);
                if (isHandler){
                    LOGGER.info("机审4：提取该所属期对应所有“确认已征税”+“无票销售”的报关单数据,mapperid:selectWpxsBgdDataByssq,请求参数：登记序号：{}，申报所属期：{}，返回数据：{}",dataModel.getDjxh(),dataModel.getZmsSbssq(),GsonUtils.getDefaultGson().toJson(wpBgdxxVo));
                }

                //增值税申报表附表填报的征税部分无票税额合计C,报关单计提销项税额合计A
                BigDecimal wkjfpXxynseC = wpxseVo.getWkjfpXxynse();
                BigDecimal wkpJtxxseA = wpBgdxxVo.getJtxxse();

                if (isHandler){
                    LOGGER.info("机审4：增值税申报表附表填报的征税部分无票税额合计C:{},报关单计提销项税额合计B2：{}",wkjfpXxynseC,wkpJtxxseA);
                }

                //比较C与A，如果C小于A * 下限比例，并且A2大于设置的金额下限设置机审不通过，机审疑点“企业填报增值税申报所属期（YYYYMM）附表无票销售税额合计（C）小于计无票销售报关单计提销项税额合计（A）合理范围”
                if (wkpJtxxseA.compareTo(taskLowerJe) > 0 && wkjfpXxynseC.compareTo(wkpJtxxseA.multiply(taskCalculateRatio)) < 0){
                    resultType = "1";
                    String mapResultKey = mapKey + resultType;
                    zsWpxsType.put(mapResultKey,JsyjEnum.JSYJ_3601.formatModel(dataModel.getZmsSbssq(),TlUtils.setScaleLocal(wkjfpXxynseC),TlUtils.setScaleLocal(wkpJtxxseA)));
                }
                zsWpxsType.put(mapKey,resultType);
            }
            if ("1".equals(resultType)){
                setJsYd(p,JsyjEnum.JSYJ_3601.getCode(),
                        zsWpxsType.get(mapKey + resultType),
                        Boolean.FALSE);
                return;
            }
        }else {
            if (isHandler){
                LOGGER.info("机审4：所属期为空");
            }
            setJsYd(p,JsyjEnum.JSYJ_3601.getCode(),
                    JsyjEnum.JSYJ_3601.formatModel("",TlUtils.setScaleLocal(BigDecimal.ZERO),TlUtils.setScaleLocal(BigDecimal.ZERO)),
                    Boolean.FALSE);
            return;
        }

        //其他情况机审通过
        setJsYd(p,JsyjEnum.JSYJ_0301.getCode(),
                JsyjEnum.JSYJ_0301.getModel(),
                Boolean.TRUE);
        if (isHandler){
            LOGGER.info("机审4：检查“确认已征税”+“无票销售”+未机审+未人工审核出口数据结束，登记序号：{},出口报关单号：{},机审状态：{}，机审意见：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),p.getJsZt(),p.getJsYd());
        }
    }

    /**
     * 机审5：检查“确认已免税”+“开具出口发票”+未机审+未人工审核出口数据
     * @param dataModel
     * @param p
     */
    private void checkMsKjfpData(RcglCqwsbDataModel dataModel,RcglCqwsbDataModel p,boolean isHandler){
        boolean b = TlConst.QYQRZT_MS.equals(dataModel.getQyqrZt()) &&
                TlConst.CKFPBZ_Y.equals(dataModel.getZmsCkfpbz()) &&
                TlConst.SWSHZT_WSH.equals(p.getSwshZt());
        if (!b){
            return;
        }
        if (isHandler){
            LOGGER.info("机审5：检查“确认已免税”+“开具出口发票”+未机审+未人工审核出口数据开始，登记序号：{},出口报关单号：{}",dataModel.getDjxh(),dataModel.getCkbgdh());
        }

        //机审金额计算阈值
        BigDecimal taskLowerJe = appProperties.getTaskLowerJe();
        //机审金额计算误差比例
        BigDecimal taskCalculateRatio = appProperties.getTaskCalculateRatio();

        //查询税率为0或“免税”的发票信息
        List<String> ckfphms = Arrays.asList(dataModel.getZmsCkfphm().split(","));

        List<CkfpxxVo> ckfpxxVos = new ArrayList<>();
        //将发票按照数电票和防伪票分组
        List<String> qdfphm = new ArrayList<>();
        for (String ckfphm : ckfphms){
            MyFpxxParser.FpxxAo fpxxAo = MyFpxxParser.parser(ckfphm);
            if (TlConst.FPDM_QUFP.equals(fpxxAo.getFpdm())){
                qdfphm.add(ckfphm);
            }else {
                if (StringUtils.isEmpty(fpxxAo.getFphm()) || StringUtils.isEmpty(fpxxAo.getFpdm())){
                    continue;
                }
                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.DZDZ);
                List<CkfpxxVo> fwfps = tlCqwsbMapper.selectMsCkfpByFwfphm(dataModel.getNsrsbh(), fpxxAo.getFpdm(),fpxxAo.getFphm());
                if (isHandler){
                    LOGGER.info("机审5：查询税率为0或“免税”的防伪发票信息,mapperid:selectMsCkfpByFwfphm,请求参数：纳税人识别号：{}，发票代码：{}，发票号码：{},返回数据：{}",dataModel.getNsrsbh(),fpxxAo.getFpdm(),fpxxAo.getFphm(),GsonUtils.getDefaultGson().toJson(ckfpxxVos));
                }
                if (!CollectionUtils.isEmpty(fwfps)){
                    ckfpxxVos.addAll(fwfps);
                }
            }
        }

        if (!CollectionUtils.isEmpty(qdfphm)){
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SZDP);
            List<CkfpxxVo> qdfps = tlCqwsbMapper.selectMsCkfpByFphm(dataModel.getNsrsbh(), ckfphms);
            if (isHandler){
                LOGGER.info("机审5：查询税率为0或“免税”的发票信息,mapperid:selectMsCkfpByFphm,请求参数：纳税人识别号：{}，出口发票号码：{}，返回数据：{}",dataModel.getNsrsbh(),GsonUtils.getDefaultGson().toJson(ckfphms),GsonUtils.getDefaultGson().toJson(ckfpxxVos));
            }
            if (!CollectionUtils.isEmpty(qdfps)){
                ckfpxxVos.addAll(qdfps);
            }
        }


        //检查1：所有免税出口发票号码不存在，设置机审不通过，机审疑点“未找到对应的免税出口发票信息”
        if (CollectionUtils.isEmpty(ckfpxxVos)){
            setJsYd(p,JsyjEnum.JSYJ_3102.getCode(),
                    JsyjEnum.JSYJ_3102.getModel(),
                    Boolean.FALSE);
        }else {
            //检查2：如果企业填写多张出口发票，检查所有出口发票的开票月份是否相同，不相同则设置机审不通过，机审疑点“多份出口发票开票月份不一致”
            Set<String> kpnySet = ckfpxxVos.stream()
                    .filter(fphwxx -> fphwxx.getKprq() != null)
                    .map(fphwxx -> {
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMM");
                        return sdf.format(fphwxx.getKprq()); // 转为年月格式
                    })
                    .collect(Collectors.toSet());

            if (isHandler){
                LOGGER.info("机审5：检查所有出口发票的开票月份是否相同：开票月份如下：{}",GsonUtils.getDefaultGson().toJson(kpnySet));
            }

            if(kpnySet.size() > 1) {
                setJsYd(p,JsyjEnum.JSYJ_3200.getCode(),
                        JsyjEnum.JSYJ_3200.getModel(),
                        Boolean.FALSE);
            }

            //检查3：检查出口发票对应开票月份是否与企业填写的“增值税申报所属期”一致，不一致则设置机审不通过，机审疑点“出口发票开票月份(A)与增值税申报所属期(B)不一致”
            if (kpnySet.size() > 1 || !kpnySet.contains(dataModel.getZmsSbssq())){
                kpnySet.remove(dataModel.getZmsSbssq());
                setJsYd(p,JsyjEnum.JSYJ_3300.getCode(),
                        JsyjEnum.JSYJ_3300.formatModel(kpnySet.iterator().next(),dataModel.getZmsSbssq()),
                        Boolean.FALSE);
            }

            //检查5：比较企业填报出口发票销售额合计C与出口发票对应所有报关单企业填报免税销售额合计A
            //统计免税出口发票销售额合计C
            BigDecimal xseC = ckfpxxVos.stream()
                    .filter(item -> item.getHjje() != null)
                    .map(CkfpxxVo::getHjje)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            //根据免税出口发票号码倒查所有“确认已免税”出口报关单，统计企业填报的免税销售额合计A
            List<String> fphms = ckfpxxVos.stream().map(item -> item.getFpdm() + item.getFphm()).distinct().collect(Collectors.toList());
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
            List<RcglCqwsbDataModel> rcglCqwsbDataModels = tlCqwsbMapper.selectCkbgdByFphmAndQyqrzt(dataModel.getDjxh(), TlConst.QYQRZT_MS, fphms);
            if (isHandler){
                LOGGER.info("机审5：根据免税出口发票号码倒查所有“确认已免税”出口报关单,mapperid:selectCkbgdByFphmAndQyqrzt,请求参数：纳税人识别号：{}，企业确认状态：{}，发票号码：{}，返回数据：{}",dataModel.getNsrsbh(),TlConst.QYQRZT_MS,GsonUtils.getDefaultGson().toJson(fphms),GsonUtils.getDefaultGson().toJson(rcglCqwsbDataModels));
            }
            BigDecimal msxxeA = rcglCqwsbDataModels.stream().filter(item -> item.getMsMsxse() != null)
                    .map(RcglCqwsbDataModel::getMsMsxse).reduce(BigDecimal.ZERO, BigDecimal::add);

            if (isHandler){
                LOGGER.info("机审5：出口发票销售额合计C：{}，企业填报的免税销售额合计A：{}",xseC,msxxeA);
            }
            //比较C与A，如果C小于A * 下限比例，并且A大于设置的金额下限，设置机审不通过，机审疑点“企业填报出口发票销售额合计（C）小于企业填报免税销售额合计（A）合理范围”
            if (msxxeA.compareTo(taskLowerJe) > 0 && xseC.compareTo(msxxeA.multiply(taskCalculateRatio)) < 0){
                setJsYd(p,JsyjEnum.JSYJ_3502.getCode(),
                        JsyjEnum.JSYJ_3502.formatModel(TlUtils.setScaleLocal(xseC),TlUtils.setScaleLocal(msxxeA)),
                        Boolean.FALSE);
            }
        }

        //检查4：比较企业填报免税销售额A与报关单人民币离岸价B
        BigDecimal msMsxseA = dataModel.getMsMsxse();
        BigDecimal msxsexxB = dataModel.getRmblaj();
        if (isHandler){
            LOGGER.info("机审5：企业填报免税销售额A：{},报关单人民币离岸价B：{}",msMsxseA,msxsexxB);
        }
        //比较A与B，如果A小于B * 下限比例,并且B大于设置的金额下限，设置机审不通过，机审疑点“企业填报免税销售额（A）小于按报关单离岸价计算的免税销售额（B）合理范围”
        if (msxsexxB.compareTo(taskLowerJe) > 0 &&  msMsxseA.compareTo(msxsexxB.multiply(taskCalculateRatio)) < 0){
            setJsYd(p,JsyjEnum.JSYJ_3402.getCode(),
                    JsyjEnum.JSYJ_3402.formatModel(TlUtils.setScaleLocal(msMsxseA),TlUtils.setScaleLocal(msxsexxB)),
                    Boolean.FALSE);
        }


        //检查5：免税申报超期判断, 征免税属性 IN (0,W) 且增值税所属期>201901 且增值税所属期>出口月份+36
        checkOwZmsData(dataModel,p,isHandler);

        if (isHandler){
            LOGGER.info("机审5：检查“确认已免税”+“开具出口发票”+未机审+未人工审核出口数据结束，登记序号：{},出口报关单号：{},机审状态：{}，机审意见：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),p.getJsZt(),p.getJsYd());
        }
    }

    private void checkOwZmsData(RcglCqwsbDataModel dataModel,RcglCqwsbDataModel p,boolean isHandler){
        boolean isOwZms = (TlConst.ZMTBZ_WKTZ.equals(dataModel.getZmtbz()) || TlConst.ZMTBZ_TS.equals(dataModel.getZmtbz()));

        String yyyyMM = TlDateUtils.format(dataModel.getCkrq1(), "yyyyMM");
        if (isOwZms && dataModel.getZmsSbssq() != null && dataModel.getZmsSbssq().compareTo("202901") > 0
                && dataModel.getZmsSbssq().compareTo(TlDateUtils.addMonthStr(yyyyMM, 36)) > 0){
            setJsYd(p,JsyjEnum.JSYJ_3701.getCode(),
                    JsyjEnum.JSYJ_3701.getModel(),
                    Boolean.FALSE);
        }
        if (isHandler){
            LOGGER.info("机审5、6：免税申报超期判断, 增值税所属期：{},出口日期：{}",dataModel.getZmsSbssq(),yyyyMM);
        }
    }

    /**
     * 机审6：检查“确认已免税”+“无票销售”+未机审+未人工审核出口数据
     * @param dataModel
     * @param p
     */
    private void checkMsWpxsData(RcglCqwsbDataModel dataModel,RcglCqwsbDataModel p,Map<String,String> msWpxsType,boolean isHandler){
        boolean b = TlConst.QYQRZT_MS.equals(dataModel.getQyqrZt()) &&
                !TlConst.CKFPBZ_Y.equals(dataModel.getZmsCkfpbz()) &&
                TlConst.SWSHZT_WSH.equals(p.getSwshZt());
        if (!b){
            return;
        }
        if (isHandler){
            LOGGER.info("机审6：检查“确认已免税”+“无票销售”+未机审+未人工审核出口数据开始，登记序号：{},出口报关单号：{}",dataModel.getDjxh(),dataModel.getCkbgdh());
        }
        //机审金额计算阈值
        BigDecimal taskLowerJe = appProperties.getTaskLowerJe();
        //机审金额计算误差比例
        BigDecimal taskCalculateRatio = appProperties.getTaskCalculateRatio();

        //检查1：比较企业填报免税销售额A与报关单人民币离岸价B
        BigDecimal msMsxseA = dataModel.getMsMsxse();
        //免税销售额下限B
        BigDecimal jtxxsexxB = dataModel.getRmblaj();

        if (isHandler){
            LOGGER.info("机审6：企业填报免税销售额A：{},免税销售额下限B：{}",msMsxseA,jtxxsexxB);
        }

        //比较A与B，如果A小于B * 下限比例，并且B大于设置的金额下限,设置机审不通过，机审疑点“企业填报免税销售额（A）小于按报关单离岸价计算的免税销售额（B）合理范围”
        if (jtxxsexxB.compareTo(taskLowerJe) > 0 &&  msMsxseA.compareTo(jtxxsexxB.multiply(taskCalculateRatio)) < 0){
            setJsYd(p,JsyjEnum.JSYJ_3402.getCode(),
                    JsyjEnum.JSYJ_3402.formatModel(TlUtils.setScaleLocal(msMsxseA),TlUtils.setScaleLocal(jtxxsexxB)),
                    Boolean.FALSE);
        }

        if (!StringUtils.isEmpty(dataModel.getZmsSbssq())){
            //检查2：比较企业确认“无票销售”的增值税申报所属期附表的免税部分无票销售税额合计C与该所属期对应所有“确认已免税”+“无票销售”的报关单免税销售额合计A
            String mapKey = dataModel.getNsrsbh() + dataModel.getZmsSbssq();
            String resultType = msWpxsType.get(mapKey);

            if(StringUtils.isEmpty(resultType)){
                resultType = "0";
                //提取增值税申报表附表填免税部分信息
                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
                Date ssqtodate = TlDateUtils.getFirstDayOfMonth(TlDateUtils.parseString2Date(dataModel.getZmsSbssq(), "yyyyMM"));
                WkpSbfbxxVo wpSbfbxxVo = tlCqwsbMapper.selectMsSbfbxx(dataModel.getDjxh(), ssqtodate);
                if (isHandler){
                    LOGGER.info("机审6：提取增值税申报表附表填免税部分信息,mapperid:selectMsSbfbxx,请求参数：登记序号：{}，所属期对应月初：{}，返回数据：{}",dataModel.getDjxh(),ssqtodate,GsonUtils.getDefaultGson().toJson(wpSbfbxxVo));
                }

                //提取该所属期对应所有确认“确认已免税”+“无票销售”的报关单
                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
                BgdxxVo wpBgdxxVo = tlCqwsbMapper.selectWpxsBgdDataByssq(dataModel.getDjxh(), dataModel.getZmsSbssq(), TlConst.QYQRZT_MS);
                if (isHandler){
                    LOGGER.info("机审6：提取该所属期对应所有确认“确认已免税”+“无票销售”的报关单,mapperid:selectWpxsBgdDataByssq,请求参数：登记序号：{}，所属期：{}，企业确认状态：{}，返回数据：{}",dataModel.getDjxh(),dataModel.getZmsSbssq(),TlConst.QYQRZT_MS,GsonUtils.getDefaultGson().toJson(wpBgdxxVo));
                }

                //增值税申报表附表填报的免税部分无票销售金额合计C
                BigDecimal wkjfpXseC = wpSbfbxxVo.getWkjfpXse();
                //报关单免税销售额合计A
                BigDecimal wkpMsxseA = wpBgdxxVo.getMsxse();

                if (isHandler){
                    LOGGER.info("机审6：出口发票销售额合计C：{}，报关单免税销售额合计A：{}",wkjfpXseC,wkpMsxseA);
                }

                //比较C与A，如果C小于A * 下限比例，并且A大于设置的金额下限 设置机审不通过，，机审疑点“企业填报增值税申报所属期（YYYYMM）附表无票销售金额合计（C）小于计无票销售报关单免税销售额合计（A）合理范围”
                if (wkpMsxseA.compareTo(taskLowerJe) > 0 && wkjfpXseC.compareTo(wkpMsxseA.multiply(taskCalculateRatio)) < 0){
                    resultType = "1";
                    String mapResultKey = mapKey + resultType;
                    msWpxsType.put(mapResultKey,JsyjEnum.JSYJ_3602.formatModel(dataModel.getZmsSbssq(),TlUtils.setScaleLocal(wkjfpXseC),TlUtils.setScaleLocal(wkpMsxseA)));
                }
                msWpxsType.put(mapKey,resultType);
            }

            //机审疑点“企业填报增值税申报所属期（YYYYMM）附表无票销售金额合计（C）小于计无票销售报关单免税销售额合计（A）合理范围”
            if ("1".equals(resultType)){
                setJsYd(p,JsyjEnum.JSYJ_3602.getCode(),
                        msWpxsType.get(mapKey + resultType),
                        Boolean.FALSE);
            }
        }else {
            if (isHandler){
                LOGGER.info("机审6：所属期为空");
            }
            setJsYd(p,JsyjEnum.JSYJ_3602.getCode(),
                    JsyjEnum.JSYJ_3602.formatModel("",TlUtils.setScaleLocal(BigDecimal.ZERO),TlUtils.setScaleLocal(BigDecimal.ZERO)),
                    Boolean.FALSE);
        }

        //检查5：免税申报超期判断, 征免税属性 IN (0,W) 且增值税所属期>201901 且增值税所属期>出口月份+36
        checkOwZmsData(dataModel,p,isHandler);

        if (isHandler){
            LOGGER.info("机审6：检查“确认已免税”+“无票销售”+未机审+未人工审核出口数据结束，登记序号：{},出口报关单号：{},机审状态：{}，机审意见：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),p.getJsZt(),p.getJsYd());
        }
    }

    /**
     * 机审7：检查“确认已免税”+有进货凭证号+未机审+未人工审核出口数据
     * @param dataModel
     * @param p
     */
    private void checkMsJhpzhData(RcglCqwsbDataModel dataModel,RcglCqwsbDataModel p,Map<String,String> jxseType,boolean isHandler){
        boolean b = TlConst.QYQRZT_MS.equals(dataModel.getQyqrZt()) &&
                TlConst.JHPZHBZ_Y.equals(dataModel.getMsJhpzhbz()) &&
                TlConst.SWSHZT_WSH.equals(p.getSwshZt());
        if (!b){
            return;
        }
        if (isHandler){
            LOGGER.info("机审7：检查“确认已免税”+有进货凭证号+未机审+未人工审核出口数据开始，登记序号：{},出口报关单号：{}",dataModel.getDjxh(),dataModel.getCkbgdh());
        }
        //提取进项发票票面信息
        List<String> jhpzhms = Arrays.asList(dataModel.getMsJhpzh().split(","));
        //发票认证信息
        List<JhpzxxVo> jhpzxxVos = new ArrayList<>();
        //发票货物信息
        List<JhpzMxxxVo> jhpzMxxxVos = new ArrayList<>();
        for (String fphm : jhpzhms){
            //获取认证信息
            JhpzxxVo jhpzxxVo = this.queryJxfpxx(dataModel.getNsrsbh(), fphm,isHandler);
            if (null != jhpzxxVo){
                jhpzxxVos.add(jhpzxxVo);
                //获取货物信息
                List<JhpzMxxxVo> hwxxs = this.queryJxhwxx(jhpzxxVo,isHandler);
                if (!CollectionUtils.isEmpty(hwxxs)) {
                    jhpzMxxxVos.addAll(hwxxs);
                }
            }
        }

        if (isHandler){
            LOGGER.info("机审7：获取发票认证信息为：{}",GsonUtils.getDefaultGson().toJson(jhpzxxVos));
            LOGGER.info("机审7：获取发票货物信息为：{}",GsonUtils.getDefaultGson().toJson(jhpzMxxxVos));
        }

        //检查1：所有进货发票信息不存在，设置机审不通过，机审疑点“未找到对应的进货发票信息”
        if (CollectionUtils.isEmpty(jhpzxxVos)){
            setJsYd(p,JsyjEnum.JSYJ_4100.getCode(),
                    JsyjEnum.JSYJ_4100.getModel(),
                    Boolean.FALSE);
        }else {
            //筛选其中的增值税专用发票,后续机审使用
            List<JhpzxxVo> zpFpList;
            //检查2：检查进货发票的货物信息是否存在与报关单货物信息相符数据，不存在则设置机审不通过，机审疑点“进货发票中未找到与报关单出口商品名称相符的货物明细”
            //4200疑点判断时增加退税计算方式必须为2-免退税的判断逻辑
            if (dataModel.getTsjsffdm().equals(TlConst.TSJSFSDM_WM)){
                if (StringUtils.isEmpty(dataModel.getGfhhgspmc()) || CollectionUtils.isEmpty(jhpzMxxxVos)){
                    setJsYd(p,JsyjEnum.JSYJ_4200.getCode(),
                            JsyjEnum.JSYJ_4200.getModel(),
                            Boolean.FALSE);
                }

                Map<String, List<JhpzMxxxVo>> jhpzMxMap = jhpzMxxxVos.stream().collect(Collectors.groupingBy(item -> item.getFpdm() + item.getFphm()));
                List<String> matchFphms = new ArrayList<>();
                for (String fphm : jhpzhms){
                    List<JhpzMxxxVo> mxVo = jhpzMxMap.get(fphm);
                    if (!CollectionUtils.isEmpty(mxVo)){
                        for (JhpzMxxxVo vo : mxVo ){
                            if (StringUtils.isEmpty(vo.getXmmc())){
                                continue;
                            }
                            //进项发票货物信息可能包含税收分类名称，需要去掉 格式 *税收分类名称*货物名称
                            String xmmc = TlUtils.jxfpHwmcSplitSsflmc(vo.getXmmc());
                            if (xmmc.contains(dataModel.getGfhhgspmc()) || dataModel.getGfhhgspmc().contains(xmmc)){
                                matchFphms.add(fphm);
                            }
                        }
                    }
                }
                if (CollectionUtils.isEmpty(matchFphms)) {
                    setJsYd(p,JsyjEnum.JSYJ_4200.getCode(),
                            JsyjEnum.JSYJ_4200.getModel(),
                            Boolean.FALSE);
                }
                //外贸企业从获取名称匹配成功的的发票中筛选专用发票
                zpFpList = jhpzxxVos.stream().filter(item -> matchFphms.contains(item.getFpdm() + item.getFphm()) && TlConst.JHPZ_FPPZDM_ZP.equals(item.getFppzDm())).collect(Collectors.toList());
            }else {
                //声场企业从数据库中查询出来的所有发票中筛选专用发票
                zpFpList = jhpzxxVos.stream().filter(item -> TlConst.JHPZ_FPPZDM_ZP.equals(item.getFppzDm())).collect(Collectors.toList());
            }

            //检查3：筛选与报关单货物信息相符的进货发票，判断发票种类，不存在增值税专用发票（全部为普票），不需要检查是否进项转出，设置机审通过
            if (!CollectionUtils.isEmpty(zpFpList)){
                //检查4：筛选其中的增值税专用发票，继续提取增值税专用发票的认证用途和认证日期
                //存在认证用途为“抵扣”的专用发票，且“是否进项转出”为“否”，设置机审不通过，机审疑点“存在进货发票勾选为‘抵扣’，但未选择进项转出”
                List<JhpzxxVo> zpFpDkList = zpFpList.stream().filter(item -> TlConst.JHPZ_FPYT_DK.equals(item.getHxytDm())).collect(Collectors.toList());
                if (!CollectionUtils.isEmpty(zpFpDkList) && !TlConst.NSHXZCBZ_Y.equals(dataModel.getMsJxzcbz())){
                    setJsYd(p,JsyjEnum.JSYJ_4300.getCode(),
                            JsyjEnum.JSYJ_4300.getModel(),
                            Boolean.FALSE);
                }
                //存在认证用途为“抵扣”的专用发票，且“是否进项转出”为“是”，且抵扣发票的最大认证月份大于进项转出所属期，设置机审不通过，机审疑点“存在进货发票勾选为‘抵扣’的月份大于进项转出所属期”
                String maxSkssq = zpFpDkList.stream().map(JhpzxxVo::getSkssq).filter(Objects::nonNull)
                        .max(String::compareTo)
                        .orElse(null);
                //进项转出所属期 字段格式
                if (!CollectionUtils.isEmpty(zpFpDkList) && TlConst.NSHXZCBZ_Y.equals(dataModel.getMsJxzcbz())){
                    if (null != maxSkssq){
                        if (!StringUtils.isEmpty(dataModel.getMsJxzcssq())){
                            if (maxSkssq.compareTo(dataModel.getMsJxzcssq()) > 0){
                                setJsYd(p,JsyjEnum.JSYJ_4400.getCode(),
                                        JsyjEnum.JSYJ_4400.getModel(),
                                        Boolean.FALSE);
                                //存在认证用途为“抵扣”的专用发票，且“是否进项转出”为“是”，且抵扣发票的最大认证月份小于等于进项转出所属期，提取进项转出所属期对应所有出口业务的进项税额转出合计数A，与金三纳税申报表附表二的进项税额转出数（免税项目栏次）比较，如果附表二转出数小于进项税额转出合计数A，设置机审不通过，机审疑点“进项税额转出所属期（XXX）对应出口业务，进项税额转出合计数大于当期纳税申报表免税项目栏次进项税额转出数”；
                            }else {
                                String mapKey = dataModel.getNsrsbh() + dataModel.getMsJxzcssq();
                                String resultType = jxseType.get(mapKey);
                                if (StringUtils.isEmpty(resultType)){
                                    resultType = "0";
                                    MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
                                    Date ssqtodate = TlDateUtils.getFirstDayOfMonth(TlDateUtils.parseString2Date(dataModel.getMsJxzcssq(), "yyyyMM"));
                                    Nssbfb2xxVo nssbfb2xxVo = tlCqwsbMapper.selectNssbfb2BySsq(dataModel.getDjxh(),ssqtodate);
                                    if (isHandler){
                                        LOGGER.info("机审7：查询金三纳税申报表附表二的进项税额转出数（免税项目栏次）信息，mapperid:selectNssbfb2BySsq,请求参数： 登记序号：{}，所属期对应月初：{}，返回数据：{}",dataModel.getDjxh(),ssqtodate,GsonUtils.getDefaultGson().toJson(nssbfb2xxVo));
                                    }
                                    MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
                                    BgdxxVo bgdxxVo = tlCqwsbMapper.selectCkbgdByJxzcssq(dataModel.getDjxh(), dataModel.getMsJxzcssq());
                                    if (isHandler){
                                        LOGGER.info("机审7：提取进项转出所属期对应所有出口业务的进项税额转出合计，mapperid:selectCkbgdByJxzcssq,请求参数： 登记序号：{}，进项转出所属期：{}，返回数据：{}",dataModel.getDjxh(),dataModel.getMsJxzcssq(),GsonUtils.getDefaultGson().toJson(bgdxxVo));
                                    }

                                    if (null != bgdxxVo && null != nssbfb2xxVo){
                                        if (bgdxxVo.getJxsezc().compareTo(nssbfb2xxVo.getJxsezc()) > 0){
                                            resultType = "1";
                                            String mapResultKey = mapKey + resultType;
                                            jxseType.put(mapResultKey,JsyjEnum.JSYJ_4500.formatModel(dataModel.getMsJxzcssq(),TlUtils.setScaleLocal(bgdxxVo.getJxsezc()),TlUtils.setScaleLocal(nssbfb2xxVo.getJxsezc())));
                                        }
                                    }
                                    jxseType.put(mapKey, resultType);
                                }
                                if ("1".equals(resultType)){
                                    setJsYd(p,JsyjEnum.JSYJ_4500.getCode(),
                                            jxseType.get(mapKey + resultType),
                                            Boolean.FALSE);
                                }
                            }
                        }else {
                            if (isHandler){
                                LOGGER.info("机审7：所属期为空");
                            }
                            setJsYd(p,JsyjEnum.JSYJ_4500.getCode(),
                                    JsyjEnum.JSYJ_4500.formatModel("",TlUtils.setScaleLocal(BigDecimal.ZERO),TlUtils.setScaleLocal(BigDecimal.ZERO)),
                                    Boolean.FALSE);
                        }
                    }
                }
                //存在认证用途为“退税”的专用发票，设置机审不通过，机审疑点“存在进货发票勾选为‘退税’，请审核企业是否需要误勾选回退或出口转内销”。
                List<JhpzxxVo> zpFpTsList = zpFpList.stream().filter(item -> TlConst.JHPZ_FPYT_TS.equals(item.getHxytDm())).collect(Collectors.toList());
                if (!CollectionUtils.isEmpty(zpFpTsList)){
                    setJsYd(p,JsyjEnum.JSYJ_4600.getCode(),
                            JsyjEnum.JSYJ_4600.getModel(),
                            Boolean.FALSE);
                }
            }
        }


        //检查5：其他情况，设置机审通过。
        setJsYd(p,JsyjEnum.JSYJ_0302.getCode(),
                JsyjEnum.JSYJ_0302.getModel(),
                Boolean.TRUE);
        if (isHandler){
            LOGGER.info("机审7：检查“确认已免税”+有进货凭证号+未机审+未人工审核出口数据结束，登记序号：{},出口报关单号：{},机审状态：{}，机审意见：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),p.getJsZt(),p.getJsYd());
        }
    }

    /**
     * 机审8：检查“确认已免税”+无进货凭证号+未机审+未人工审核出口数据
     * @param dataModel
     * @param p
     * @param isHandler
     */
    private void checkMsWjhpzhData(RcglCqwsbDataModel dataModel,RcglCqwsbDataModel p,Map<String,String> jxseType,boolean isHandler){
        boolean b = TlConst.QYQRZT_MS.equals(dataModel.getQyqrZt()) &&
                !TlConst.JHPZHBZ_Y.equals(dataModel.getMsJhpzhbz()) &&
                TlConst.SWSHZT_WSH.equals(p.getSwshZt());
        if (!b){
            return;
        }
        if (isHandler){
            LOGGER.info("机审8：检查“确认已免税”+无进货凭证号+未机审+未人工审核出口数据开始，登记序号：{},出口报关单号：{}",dataModel.getDjxh(),dataModel.getCkbgdh());
            LOGGER.info("机审8：登记序号：{},出口报关单号：{},退税计算方式：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),dataModel.getTsjsffdm());
        }
        //机审金额计算阈值
        BigDecimal taskLowerJe = appProperties.getTaskLowerJe();
        //机审金额计算误差比例
        BigDecimal taskCalculateRatio = appProperties.getTaskCalculateRatio();

        //1.企业退税计算方式为“2—免退税”
        if (dataModel.getTsjsffdm().equals(TlConst.TSJSFSDM_WM)){
            setJsYd(p,JsyjEnum.JSYJ_4701.getCode(),
                    JsyjEnum.JSYJ_4701.getModel(),
                    Boolean.FALSE);
            //企业退税计算方式为“1—免抵退税”
        }else if (dataModel.getTsjsffdm().equals(TlConst.TSJSFSDM_SC)){

            //检查1：是否进项转出不是‘是’
            if (!TlConst.NSHXZCBZ_Y.equals(dataModel.getMsJxzcbz())){
                setJsYd(p,JsyjEnum.JSYJ_4705.getCode(),
                        JsyjEnum.JSYJ_4705.getModel(),
                        Boolean.FALSE);
            }
            
            if (TlConst.NSHXZCBZ_Y.equals(dataModel.getMsJxzcbz())){
                //检查2：判断企业确认的进项转出所属期<纳税申报月份，设置机审疑点4703
                if (dataModel.getMsJxzcssq().compareTo(dataModel.getZmsSbssq()) < 0){
                    setJsYd(p,JsyjEnum.JSYJ_4703.getCode(),
                            JsyjEnum.JSYJ_4703.getModel(),
                            Boolean.FALSE);
                }

                //当月1号
                Date rqq = TlDateUtils.getFirstDayOfMonth(TlDateUtils.parseString2Date(dataModel.getZmsSbssq(), "yyyyMM"));
                //下个月1号
                Date rqz = TlDateUtils.getFirstDayOfNextMonth(TlDateUtils.parseString2Date(dataModel.getZmsSbssq(), "yyyyMM"));
                //提取企业填报增值税申报所属期数据
                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
                ZssbbxxVO zssbbxxVO = tlCqwsbMapper.queryZsssbssqData(dataModel.getDjxh(), rqq, rqz);
                if (isHandler){
                    LOGGER.info("机审8：提取企业填报增值税申报所属期数据信息，mapperid:queryZsssbssqData,请求参数： 登记序号：{}，月初：{}，下个月初：{}，返回数据：{}",dataModel.getDjxh(),rqq,rqz,GsonUtils.getDefaultGson().toJson(zssbbxxVO));
                }

                //检查3 判断企业填报增值税申报所属期数据金额是否为空
                if (null == zssbbxxVO || BigDecimal.ZERO.compareTo(zssbbxxVO.getXseyye()) == 0 || BigDecimal.ZERO.compareTo(zssbbxxVO.getWfhfjxse()) == 0){
                    setJsYd(p,JsyjEnum.JSYJ_4706.getCode(),
                            JsyjEnum.JSYJ_4706.getModel(),
                            Boolean.FALSE);
                }else {
                    //“当月无法划分的全部进项税额”A取数口径：增值税报表12栏“进项税额”
                    BigDecimal wfhfjxseA = zssbbxxVO.getWfhfjxse();
                    //“当月全部销售额、营业额合计”B取数口径：增值税报表栏次1+5+7+8
                    BigDecimal xseyyeB = zssbbxxVO.getXseyye();
                    //“当月免税项目销售额、非增值税应税劳务营业额合计”C取数口径：报关单的免税销售额
                    BigDecimal msMsxseC = dataModel.getMsMsxse();
                    //“报关单不得抵扣的进项税额”D取数口径：＝C×A÷B
                    BigDecimal bddkjxseD = msMsxseC.multiply(wfhfjxseA).divide(xseyyeB, 4, RoundingMode.HALF_UP);
                    //企业确认填报的进项转出金额E
                    BigDecimal msJxzcjeE = dataModel.getMsJxzcje();

                    //检查4：判断E<95%*D，且D>10，增加机审疑点4704
                    if (msJxzcjeE.compareTo(taskCalculateRatio.multiply(bddkjxseD)) < 0 && bddkjxseD.compareTo(taskLowerJe) > 0){
                        setJsYd(p,JsyjEnum.JSYJ_4704.getCode(),
                                JsyjEnum.JSYJ_4704.formatModel(TlUtils.setScaleLocal(msJxzcjeE),TlUtils.setScaleLocal(bddkjxseD)),
                                Boolean.FALSE);
                    }
                }

                String mapKey = dataModel.getNsrsbh() + dataModel.getMsJxzcssq();
                String resultType = jxseType.get(mapKey);
                if (StringUtils.isEmpty(resultType)){
                    resultType = "0";
                    MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
                    Date ssqtodate = TlDateUtils.getFirstDayOfMonth(TlDateUtils.parseString2Date(dataModel.getMsJxzcssq(), "yyyyMM"));
                    Nssbfb2xxVo nssbfb2xxVo = tlCqwsbMapper.selectNssbfb2BySsq(dataModel.getDjxh(),ssqtodate);
                    if (isHandler){
                        LOGGER.info("机审8：查询金三纳税申报表附表二的进项税额转出数（免税项目栏次）信息，mapperid:selectNssbfb2BySsq,请求参数： 登记序号：{}，所属期对应月初：{}，返回数据：{}",dataModel.getDjxh(),ssqtodate,GsonUtils.getDefaultGson().toJson(nssbfb2xxVo));
                    }
                    MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
                    BgdxxVo bgdxxVo = tlCqwsbMapper.selectCkbgdByJxzcssq(dataModel.getDjxh(), dataModel.getMsJxzcssq());
                    if (isHandler){
                        LOGGER.info("机审8：提取进项转出所属期对应所有出口业务的进项税额转出合计，mapperid:selectCkbgdByJxzcssq,请求参数： 登记序号：{}，进项转出所属期：{}，返回数据：{}",dataModel.getDjxh(),dataModel.getMsJxzcssq(),GsonUtils.getDefaultGson().toJson(bgdxxVo));
                    }

                    //金三纳税申报表附表二的进项税额转出数（免税项目栏次）F
                    //企业填报进项转出所属期所有长期未申报业务进项转出金额合计数H
                    //检查5 判断F<H，设置机审疑点4500
                    if (null != bgdxxVo && null != nssbfb2xxVo){
                        if (bgdxxVo.getJxsezc().compareTo(nssbfb2xxVo.getJxsezc()) > 0){
                            resultType = "1";
                            String mapResultKey = mapKey + resultType;
                            jxseType.put(mapResultKey,JsyjEnum.JSYJ_4500.formatModel(dataModel.getMsJxzcssq(),TlUtils.setScaleLocal(bgdxxVo.getJxsezc()),TlUtils.setScaleLocal(nssbfb2xxVo.getJxsezc())));
                        }
                    }
                    jxseType.put(mapKey, resultType);
                }

                if ("1".equals(resultType)){
                    setJsYd(p,JsyjEnum.JSYJ_4500.getCode(),
                            jxseType.get(mapKey + resultType),
                            Boolean.FALSE);
                }
            }
        }

        //设置机审通过。
        setJsYd(p,JsyjEnum.JSYJ_0302.getCode(),
                JsyjEnum.JSYJ_0302.getModel(),
                Boolean.TRUE);
        if (isHandler){
            LOGGER.info("机审8：检查“确认已免税”+无进货凭证号+未机审+未人工审核出口数据结束，登记序号：{},出口报关单号：{},机审状态：{}，机审意见：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),p.getJsZt(),p.getJsYd());
        }
    }

    /**
     * 检查8：非销售业务
     * @param dataModel
     * @param p
     * @param isHandler
     */
    private void checkFxsywData(RcglCqwsbDataModel dataModel,RcglCqwsbDataModel p,boolean isHandler){
        boolean b = TlConst.QYQRZT_FXSYW.equals(dataModel.getQyqrZt()) &&
                TlConst.SWSHZT_WSH.equals(p.getSwshZt());
        if (!b){
            return;
        }
        if (isHandler){
            LOGGER.info("机审8：检查非销售业务开始，登记序号：{},出口报关单号：{}",dataModel.getDjxh(),dataModel.getCkbgdh());
        }

        String wsbyylx = dataModel.getWsbYylx();

        //原因类型为“海关已删单” 且登记序号+出口报关单号前18位在hx_ckts.ckts_wbsj_hg_bgd203中不存在
        if(appProperties.getHgDelReason().equals(wsbyylx)){
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
            int cnt = tlCqwsbMapper.selectCountCktsWbsjHgBgd203(dataModel.getDjxh(), dataModel.getCkbgdh().substring(0, 18));
            if (cnt == 0){
                setJsYd(p,JsyjEnum.JSYJ_5001.getCode(),
                        JsyjEnum.JSYJ_5001.getModel(),
                        Boolean.FALSE);
            }else {
                setJsYd(p,JsyjEnum.JSYJ_0400.getCode(),
                        JsyjEnum.JSYJ_0400.getModel(),
                        Boolean.TRUE);
            }
        }else {
            setJsYd(p,JsyjEnum.JSYJ_5000.getCode(),
                    JsyjEnum.JSYJ_5000.getModel(),
                    Boolean.FALSE);
        }

        if (isHandler){
            LOGGER.info("机审8：检查非销售业务结束，登记序号：{},出口报关单号：{},机审状态：{}，机审意见：{}",dataModel.getDjxh(),dataModel.getCkbgdh(),p.getJsZt(),p.getJsYd());
        }
    }

    /**
     * 设置机审疑点
     * @param p
     * @param jsDm
     * @param jsYd
     * @param isEnd 表示走到了某个类型的最后一步，表示后面不会有次类型类型的疑点判断逻辑
     */
    private void setJsYd(RcglCqwsbDataModel p, String jsDm,String jsYd,Boolean isEnd){
        //如果机审日期为空，就设置机审日期
        if (null == p.getJsRq()){
            p.setJsRq(new Date());
        }

        if (Boolean.FALSE.equals(isEnd)){
            //记录第一个机审疑点
            if (StringUtils.isEmpty(p.getJsDm())){
                p.setJsDm(jsDm);
                p.setJsZt(TlConst.JS_ZT_SHYYD);
            }
            //拼接机审疑点代码
            String yd = p.getJsYd() != null ? p.getJsYd() : "";
            p.setJsYd(yd + jsYd + "；");
        }else {
            //如果是最后一步，验证是否有疑点 没有疑点代码通过
            if (StringUtils.isEmpty(p.getJsDm())) {
                p.setJsZt(TlConst.JS_ZT_SHTG);
                p.setJsDm(jsDm);
                p.setJsYd(jsYd);
            }
        }
    }


    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.SHZS)
    public List<DocQueryVO> listFjDocList(CqWsbDTO dto) {
        if(!StringUtils.isEmpty(dto.getFjlx())){
            dto.setFjlxList(Arrays.asList(dto.getFjlx().split(",")));
        }
        if(!StringUtils.isEmpty(dto.getCkpzhm())){
            dto.setCkpzhm(getProcessZmbh(dto.getCkpzhm()));
        }
        return tlCqwsbMapper.selectFjDocList(dto);
    }

    private String getProcessZmbh(String ckpzhm){
        if(ckpzhm.length()==21){
            return ckpzhm.substring(0,18);
        }else {
            return ckpzhm;
        }
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.SHZS)
    public void updateStatus(FjUpdateDTO dto) {

        tlCqwsbMapper.updateFjLockStatus(dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JSXT)
    public List queryBsyckTjList(CqWsbDTO dto, SysUser currentUser) {
        String qxdm = TlUtils.getPreSwjgdm(currentUser.getSwjgDm());
        dto.setQxdm(qxdm);

        String querySwjgQxdm = TlUtils.getPreSwjgdm(dto.getSwjgdm());
        dto.setQxswjgdm(querySwjgQxdm);

        if(!StringUtils.isEmpty(dto.getFqsjQ())){
            dto.setFqsjQ(dto.getFqsjQ().replace("-",""));
        }
        if(!StringUtils.isEmpty(dto.getFqsjZ())){
            dto.setFqsjZ(dto.getFqsjZ().replace("-",""));
        }
        if(TlConst.MX_QUERY.equals(dto.getType())){
            return tlCqwsbMapper.selectBsyckTjMx(dto);
        }else {
            return tlCqwsbMapper.selectBsyckTjBySwjg(dto);
        }
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List queryWshShmxList(CqWsbDTO dto) {
        dto.setCzflag("4"); //待审核明细列表查询
        if(!StringUtils.isEmpty(dto.getZgswjgks())){
            dto.setZgswjgks(TlUtils.getPreSwjgdm(dto.getZgswjgks()));
        }
        if(!StringUtils.isEmpty(dto.getJdxzDm())){
            if(dto.getJdxzDm().length()<=6){
                dto.setJdxzDm(TlUtils.getPreSwjgdm(dto.getJdxzDm()));
            }else {
                dto.setJdxzDm(dto.getJdxzDm());
            }
        }
        return tlCqwsbMapper.selectCqwsbDataList(dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void submitShmxMultiProcess(List<RcglCqwsbDataModel> dataModels, SysUser currentUser) {
        for (RcglCqwsbDataModel dataModel : dataModels) {
            CqwsbServiceImpl currentProxy = (CqwsbServiceImpl)AopContext.currentProxy();
            currentProxy.submitShmxProxy(dataModel,currentUser);
        }
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public String lockCqwsbZdshTask(boolean qyqrFlag) {
        String tqbz = String.valueOf(System.nanoTime());
        String flag;
        if(qyqrFlag){
            flag ="1";
        }else {
            flag ="0";
        }
        long startTime = System.currentTimeMillis();
        tlCqwsbMapper.lockCqwsbDataList(tqbz, flag);
        long execTime = (System.currentTimeMillis() - startTime)/1000;
        LOGGER.info("锁定任务，耗时" + execTime + "秒");
        return tqbz;
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public String lockCqwsbZdshTask(BigDecimal djxh, String ckbgdh) {
        String tqbz = String.valueOf(System.nanoTime());
        tlCqwsbMapper.lockCqwsbDataByDjxhCkbgdh(tqbz,djxh,ckbgdh);
        return tqbz;
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<SysDict> queryJsydList() {
        return tlCqwsbMapper.selectJsydList();
    }

    @Override
    public void executeCqwsbZdshTask4Single(String lockId, BigDecimal djxh, String ckbgdh) {
        CqWsbDTO cqWsbDTO = new CqWsbDTO();
        cqWsbDTO.setDjxh(djxh.toPlainString());
        cqWsbDTO.setCkpzhm(ckbgdh);
        cqWsbDTO.setCzflag(TlConst.YQWSB_ZDSH_TASK);
        cqWsbDTO.setTqbz(lockId);

        MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
        List<RcglCqwsbDataModel>  dataModels = tlCqwsbMapper.selectCqwsbDataList(cqWsbDTO);
        if(CollectionUtils.isEmpty(dataModels)){
            throw new BusinessException("数据已被修改，请重新点击按钮提交机审处理。");
        }
        processRcglCqwsbData(dataModels,true);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<RcglCqwsbDataModel> lockCqwsbDataByTqsj(Date tqsj, int pageSize, String qxdm) {
        String tqbz = String.valueOf(System.nanoTime());

        PageHelper.startPage(1,pageSize);
        List<RcglCqwsbDataModel> dataPkVos =  tlCqwsbMapper.selectLockCqwsbDataList(TlDateUtils.format(tqsj,"yyyy-MM-dd HH:mm:ss"),qxdm);

        if(dataPkVos.size()>0){
            tlCqwsbMapper.lockCqwsbDataListByTqsj(dataPkVos,tqbz,tqsj);
        }
        return dataPkVos;
    }


    private void addRecordHrtz(RcglCqwsbDataModel update, Example ep) {

        List<RcglCqwsbDataModel> modelList = rcglCqwsbDataModelMapper.selectByExample(ep);
        RcglCqwsbDataModel dataModel = modelList.get(0);

        RcglCqwsbHtrzModel log = new RcglCqwsbHtrzModel();
        TlBeanUtils.copyPropertiesIgnoreNull(dataModel,log);
        if(update!=null){
            TlBeanUtils.copyPropertiesIgnoreNull(update,log);
        }
        rcglCqwsbHtrzModelMapper.insertSelective(log);
    }


    public JhpzxxVo queryJxfpxx(String nsrsbh, String fphm,boolean isHandler) {
        MyFpxxParser.FpxxAo fpxxAo = MyFpxxParser.parser(fphm);
        if(fpxxAo!=null){
            JhpzxxVo jxfpxxVo;
            if(TlConst.FPDM_QUFP.equals(fpxxAo.getFpdm())){
                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SZDP);
                jxfpxxVo = tlCqwsbMapper.queryJxfpxxFromSzdp(nsrsbh,fphm);
                if (isHandler){
                    LOGGER.info("机审7：查询进项发票信息，mapperid:queryJxfpxxFromSzdp,请求参数： 税号：{}，发票号码：{}，返回数据：{}",nsrsbh,fphm,GsonUtils.getDefaultGson().toJson(jxfpxxVo));
                }
            }else{
                //存在只输入8位号码或者其他字符串的情况导致存在号码处理后存在发票代码为空的情况，默认没找到进项发票信息
                if(StringUtils.isEmpty(fpxxAo.getFpdm())){
                    return null;
                }
                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.DZDZ);
                jxfpxxVo =  tlCqwsbMapper.queryJxfpxx4Dzdz(nsrsbh,fpxxAo.getFpdm(),fpxxAo.getFphm());
                if (isHandler){
                    LOGGER.info("机审7：查询进项发票信息，mapperid:queryJxfpxx4Dzdz,请求参数： 税号：{}，发票代码：{}，发票号码：{}，返回数据：{}",nsrsbh,fpxxAo.getFpdm(),fpxxAo.getFphm(),GsonUtils.getDefaultGson().toJson(jxfpxxVo));
                }
            }
            if(jxfpxxVo==null){
                return null;
            }
            /*
             *专票，则需要填充获取认证用途
             */
            JhpzxxVo rzxx;
            if(TlConst.JHPZ_FPPZDM_ZP.equals(jxfpxxVo.getFppzDm())){
                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SZDP);
                rzxx = tlCqwsbMapper.queryRzxxFromSzdp(nsrsbh,fphm);
                if (isHandler){
                    LOGGER.info("机审7：查询进项发票认证信息，mapperid:queryRzxxFromSzdp,请求参数： 税号：{}，发票号码：{}，返回数据：{}",nsrsbh,fphm,GsonUtils.getDefaultGson().toJson(rzxx));
                }
                if(rzxx!=null){
                    jxfpxxVo.setHxytDm(rzxx.getHxytDm());
                    jxfpxxVo.setYgxrzsj(rzxx.getYgxrzsj());
                    jxfpxxVo.setSkssq(rzxx.getSkssq());
                    return jxfpxxVo;
                }else {
                    MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.DZDZ);
                    MyFpxxParser.FpxxAo fphmObject = parserFphm(fphm);
                    rzxx = tlCqwsbMapper.queryRzxxFromDzdz(nsrsbh,fphmObject.getFpdm(),fphmObject.getFphm());
                    if (isHandler){
                        LOGGER.info("机审7：查询进项发票信息，mapperid:queryRzxxFromDzdz,请求参数： 税号：{}，发票代码：{}，发票号码：{}，返回数据：{}",nsrsbh,fphmObject.getFpdm(),fphmObject.getFphm(),GsonUtils.getDefaultGson().toJson(rzxx));
                    }
                    if(rzxx!=null){
                        jxfpxxVo.setHxytDm(rzxx.getHxytDm());
                        jxfpxxVo.setYgxrzsj(rzxx.getYgxrzsj());
                        jxfpxxVo.setSkssq(rzxx.getSkssq());
                    }
                    return jxfpxxVo;
                }
            }else {
                return jxfpxxVo;
            }
        }
        return null;
    }

    private List<JhpzMxxxVo> queryJxhwxx(JhpzxxVo jhpzxxVo,boolean isHandler){
        if (null == jhpzxxVo || StringUtils.isEmpty(jhpzxxVo.getFphm())){
            return new ArrayList<>();
        }
        if (StringUtils.isEmpty(jhpzxxVo.getTableName())){
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SZDP);
            List<JhpzMxxxVo> jhpzMxxxVos = tlCqwsbMapper.selectJhpzMxxxByFphm(jhpzxxVo.getFphm());
            if (isHandler){
                LOGGER.info("机审7：查询进项发票货物信息，mapperid:selectJhpzMxxxByFphm,请求参数：发票号码：{}，返回数据：{}",jhpzxxVo.getFphm(),GsonUtils.getDefaultGson().toJson(jhpzMxxxVos));
            }
            return jhpzMxxxVos;
        }else {
            if (StringUtils.isEmpty(jhpzxxVo.getFpdm())){
                return new ArrayList<>();
            }
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.DZDZ);
            List<JhpzMxxxVo> jhpzMxxxVos = tlCqwsbMapper.selectJhpzMxxxByFwFphm(jhpzxxVo.getFpdm(), jhpzxxVo.getFphm(), jhpzxxVo.getTableName());
            if (isHandler){
                LOGGER.info("机审7：查询进项发票货物信息，mapperid:selectJhpzMxxxByFwFphm,请求参数：发票代码：{}，发票号码：{}，数据库：{}，返回数据：{}",jhpzxxVo.getFpdm(), jhpzxxVo.getFphm(),jhpzxxVo.getTableName(),GsonUtils.getDefaultGson().toJson(jhpzMxxxVos));
            }
            return jhpzMxxxVos;
        }
    }

    public static MyFpxxParser.FpxxAo parserFphm(String fpxx) {
        MyFpxxParser.FpxxAo ao = new MyFpxxParser.FpxxAo();
        String fpdm = fpxx.length() > 8 ? fpxx.substring(0, fpxx.length() - 8) : null;
        String fphm = fpxx.length() > 8 ? fpxx.substring(fpxx.length() - 8) : fpxx;
        ao.setFpdm(fpdm);
        ao.setFphm(fphm);
        return ao;
    }
}
