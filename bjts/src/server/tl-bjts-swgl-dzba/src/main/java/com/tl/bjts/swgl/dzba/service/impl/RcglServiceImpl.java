package com.tl.bjts.swgl.dzba.service.impl;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.conf.MyAppConfig;
import com.tl.bjts.swgl.dzba.dao.OtherMapper;
import com.tl.bjts.swgl.dzba.dao.jsxt.JsxtAccessMapper;
import com.tl.bjts.swgl.dzba.dao.profile.RcglCqwsbDataModelMapper;
import com.tl.bjts.swgl.dzba.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.PageInfoIncludeSum;
import com.tl.bjts.swgl.dzba.model.ResultCode;
import com.tl.bjts.swgl.dzba.model.domain.Nsrxx;
import com.tl.bjts.swgl.dzba.model.domain.RcglCqwsbDataModel;
import com.tl.bjts.swgl.dzba.model.dto.BjtsBaseDTO;
import com.tl.bjts.swgl.dzba.model.dto.rcgl.CqWsbDTO;
import com.tl.bjts.swgl.dzba.model.dto.rcgl.FjsbQueryDTO;
import com.tl.bjts.swgl.dzba.model.vo.cqwsb.*;
import com.tl.bjts.swgl.dzba.model.vo.dzba.FjsbTaskVo;
import com.tl.bjts.swgl.dzba.service.IRcglService;
import com.tl.bjts.swgl.dzba.utils.MyFpxxParser;
import com.tl.bjts.swgl.dzba.utils.SysConst;
import com.tl.common.ext.exception.TlBusinessException;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.utils.*;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.*;

/**
 * @description 日常管理服务类
 * @author: Mamf
 * @date: 2025/1/3 16:00
 */
@Service
public class RcglServiceImpl implements IRcglService {

    private static final Logger LOGGER = LoggerFactory.getLogger(RcglServiceImpl.class);

    @Autowired
    private CommonService commonService;
    @Autowired
    private OtherMapper otherMapper;
    @Autowired
    private JsxtAccessMapper jsxtAccessMapper;
    @Autowired
    private RcglCqwsbDataModelMapper rcglCqwsbDataModelMapper;
    @Autowired
    private AppProperties myAppConfig;
    @Autowired
    private CommonUtils commonUtils;

    @Qualifier(value = "loadRestTemplate")
    @Autowired
    private RestTemplate restTemplate;

    @Override
    public PageInfoIncludeSum queryCqwsbDataList(String nsrsbh, String contentRequest, String transno) {

        if (StringUtils.isBlank(contentRequest)) {
            LOGGER.error("[transno:{},nsrsbh:{}]查询长期未申报数据,缺少请求内容", transno, nsrsbh);
            throw new BusinessException("请求体中缺少内容信息");
        }
        CqWsbDTO cqWsbDTO = GsonUtils.getDefaultGson().fromJson(contentRequest,CqWsbDTO.class);
        if (cqWsbDTO == null) {
            LOGGER.info("[transno:{},nsrsbh:{}]查询长期未申报数据,请求内容不能为空", transno, nsrsbh);
            throw new TlBusinessException("请求内容不能为空");
        }
        if(!StringUtils.isEmpty(cqWsbDTO.getSwshzt())){
            cqWsbDTO.setSwshztList(Arrays.asList(cqWsbDTO.getSwshzt().split(",")));
        }
        if(!StringUtils.isEmpty(cqWsbDTO.getQyqrzt())){
            cqWsbDTO.setQyqrztList(Arrays.asList(cqWsbDTO.getQyqrzt().split(",")));
        }
        LOGGER.info("流水号:{},nsrsbh:{}-查询长期未申报数据-请求参数:{}", transno, nsrsbh, contentRequest);

        try{

            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SHZS);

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

            cqWsbDTO.setDjxh(djxh);
            commonService.setPageParam(cqWsbDTO);

            List<RcglCqwsbDataModel> dataList =  otherMapper.selectCqwsbDataList(cqWsbDTO);

            LOGGER.info("流水号:{},nsrsbh:{}-查询长期未申报数据结束", transno, nsrsbh);

            /*
             * 封装当前页合计数据
             */
            BigDecimal rmblaj = dataList.stream().map(RcglCqwsbDataModel::getRmblaj).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal mylaj = dataList.stream().map(RcglCqwsbDataModel::getMylaj).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
            Map<String,BigDecimal> mapPage = new HashMap<>();
            mapPage.put("RMBLAJ",rmblaj);
            mapPage.put("MYLAJ",mylaj);

            Map<String,BigDecimal> totalMap = otherMapper.selectCqwsbSummaryData(cqWsbDTO);

            Map<String,Map<String,BigDecimal>> summaryInfo  = new HashMap<>();
            summaryInfo.put("pageHj",mapPage);
            summaryInfo.put("totalHj",totalMap);

            return commonService.dealPageInfoIncludeSum(dataList,summaryInfo);

        }finally {
            MultipleDataSourceHolder.clearDBType();
        }
    }

    @Override
    @Transactional
    public List<ImportExcelResultVO> submitCqwsbData(String nsrsbh, String contentRequest, String transno) {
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

        List<RcglCqwsbDataModel> list4CheckRequestUserInfo = getDataList4CheckRequestUserInfo(nsrsbh, contentRequest, transno);

        List<ImportExcelResultVO> resultList = new ArrayList<>();
        for (RcglCqwsbDataModel model : list4CheckRequestUserInfo) {
            model.setDjxh(new BigDecimal(djxh));

            if (StringUtils.isBlank(model.getCkbgdh())){
                throw new BusinessException(ResultCode.REQ_DATA_ERROR);
            }
            try {
                saveQyqrDataModel(model,nsrsbh);
            } catch (BusinessException e) {
                resultList.add(new ImportExcelResultVO(
                        model.getLine(),
                        model.getCkbgdh(),
                        e.getMsg(),
                        Boolean.FALSE,
                        SysConst.FAILURE_ZH
                ));
            }
        }
        return resultList;
    }

    private void saveQyqrDataModel(RcglCqwsbDataModel model,String nsrsbh) {

        RcglCqwsbDataModel p = new RcglCqwsbDataModel();
        p.setDjxh(model.getDjxh());
        p.setCkbgdh(model.getCkbgdh());

        RcglCqwsbDataModel selectOne = rcglCqwsbDataModelMapper.selectOne(p);
        if(selectOne==null){
            throw new BusinessException("【报关单号/代理证明号】不存在，请确认是否输入正确。");
        }

        if(SysConst.CQWSB_SHZT_PASS.equals(selectOne.getSwshZt())){
            throw new BusinessException("税务端已审核通过，不允许重新确认提交，请联系税务端退回以后重新确认！");
        }

        checkBizData(model);

        otherMapper.updateSwshInfo(selectOne);

        selectOne = rcglCqwsbDataModelMapper.selectOne(p);
        TlBeanUtils.copyPropertiesIgnoreNull(model,selectOne);

        selectOne.setSwshHtyj(null);
        selectOne.setSwshRy(null);
        selectOne.setSwshRq(null);
        selectOne.setSwshZt(SysConst.CQWSB_SHZT_WSH);
        selectOne.setQyqrRq(new Date());
        selectOne.setJsZt(SysConst.CQWSB_SHZT_WSH);

        /**
         * 统计附件数，并回填字段
         */
        CqWsbDTO dto = new CqWsbDTO();
        dto.setNsrsbh(nsrsbh);
        dto.setBusitype("cqwsb");
        dto.setCkpzhm(getProcessZmbh(model.getCkbgdh()));
        List<DocQueryVO> dataList =  otherMapper.selectFjDocList(dto);
        if(!CollectionUtils.isEmpty(dataList)){
            selectOne.setZmsFj(dataList.size()+"");
        }else {
            selectOne.setZmsFj("0");
        }

        rcglCqwsbDataModelMapper.updateByPrimaryKeySelective(selectOne);
    }

    private  List<RcglCqwsbDataModel> getDataList4CheckRequestUserInfo(String nsrsbh, String contentRequest, String transno) {

        if (StringUtils.isBlank(contentRequest)) {
            LOGGER.error("[transno:{},nsrsbh:{}]请求报文,缺少请求内容", transno, nsrsbh);
            throw new BusinessException("请求体中缺少内容信息");
        }

        List<RcglCqwsbDataModel> dealList = GsonUtils.getDefaultGson().fromJson(contentRequest, new TypeToken<List<RcglCqwsbDataModel>>() {
        }.getType());
        if (CollectionUtils.isEmpty(dealList)) {
            LOGGER.info("[transno:{},nsrsbh:{}]请求报文,请求内容不能为空", transno, nsrsbh);
            throw new TlBusinessException("请求内容不能为空");
        }
        LOGGER.info("流水号:{},nsrsbh:{}-请求参数:{}", transno, nsrsbh, contentRequest);

        return dealList;
    }

    private String getProcessZmbh(String ckpzhm){
        if(ckpzhm.length()==21){
            return ckpzhm.substring(0,18);
        }else {
            return ckpzhm;
        }
    }

    /**
     * 校验长期未申报是否已申报状态
     * @param nsrsbh
     * @param contentRequest
     * @param transno
     */
    @Override
    public void checkCqwsbYsbStatus(String nsrsbh, String contentRequest, String transno) {

        RcglCqwsbDataModel model = checkRequestUserInfo(nsrsbh,contentRequest,transno);
        if (StringUtils.isBlank(model.getCkbgdh())) {
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }

        RcglCqwsbDataModel p = new RcglCqwsbDataModel();
        p.setDjxh(model.getDjxh());
        p.setCkbgdh(model.getCkbgdh());

        RcglCqwsbDataModel selectOne = rcglCqwsbDataModelMapper.selectOne(p);
        if(selectOne==null){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }

        try{

            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
            if(model.getCkbgdh().length()==21){
                CkbgdSyslVo syslCkbgd = otherMapper.selectSyslCkbgdInfo(model.getDjxh(),model.getCkbgdh());
                if(syslCkbgd!=null){
                    if(syslCkbgd.getTssbsl().compareTo(BigDecimal.ZERO)==0 && syslCkbgd.getDlsbsl().compareTo(BigDecimal.ZERO)==0
                        && syslCkbgd.getSysl().compareTo(BigDecimal.ZERO)>0){
                        throw new BusinessException("该笔出口业务未进行申报退税，不允许选择“已申报退税”！");
                    }
                }
            }else {
                CkbgdSyslVo syslDlzm = otherMapper.selectSyslDlzmInfo(model.getDjxh(),model.getCkbgdh());
                if(syslDlzm!=null){
                    if(syslDlzm.getTssbsl().compareTo(BigDecimal.ZERO)==0
                            && syslDlzm.getSysl().compareTo(BigDecimal.ZERO)>0){
                        throw new BusinessException("该笔出口业务未进行申报退税，不允许选择“已申报退税”！");
                    }
                }
            }

        }finally {
            MultipleDataSourceHolder.clearDBType();
        }

    }

    @Override
    public PageInfo queryFjFleList(String nsrsbh, String contentRequest, String transno) {

        if (StringUtils.isBlank(contentRequest)) {
            LOGGER.error("[transno:{},nsrsbh:{}]查询附件列表接口,缺少请求内容", transno, nsrsbh);
            throw new BusinessException("请求体中缺少内容信息");
        }
        CqWsbDTO cqWsbDTO = GsonUtils.getDefaultGson().fromJson(contentRequest,CqWsbDTO.class);
        if (cqWsbDTO == null) {
            LOGGER.info("[transno:{},nsrsbh:{}]查询附件列表接口,请求内容不能为空", transno, nsrsbh);
            throw new TlBusinessException("请求内容不能为空");
        }
        if(!StringUtils.isEmpty(cqWsbDTO.getCkpzhm())){
            cqWsbDTO.setCkpzhm(getProcessZmbh(cqWsbDTO.getCkpzhm()));
        }
        if(!StringUtils.isEmpty(cqWsbDTO.getFjlx())){
            cqWsbDTO.setFjlxList(Arrays.asList(cqWsbDTO.getFjlx().split(",")));
        }
        LOGGER.info("流水号:{},nsrsbh:{}-查询附件列表接口-请求参数:{}", transno, nsrsbh, contentRequest);

        try{
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SHZS);
            // 根据税号获取纳税人信息
            Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
            if (nsrxx == null){
                throw new BusinessException(nsrsbh + "对应的纳税人信息在电子税务局不存在");
            }

            commonService.setPageParam(cqWsbDTO);
            List<DocQueryVO> dataList =  otherMapper.selectFjDocList(cqWsbDTO);

            LOGGER.info("流水号:{},nsrsbh:{}-查询长期未申报数据结束", transno, nsrsbh);

            return commonService.dealPageInfo(dataList);
        }finally {
            MultipleDataSourceHolder.clearDBType();
        }
    }

    @Override
    public PageInfo<FjsbTaskVo> queryFjsbQueryTask(String nsrsbh, String contentRequest, String transno) {

        if (StringUtils.isBlank(contentRequest)) {
            LOGGER.error("[transno:{},nsrsbh:{}]查询附件申报任务接口,缺少请求内容", transno, nsrsbh);
            throw new BusinessException("请求体中缺少内容信息");
        }
        FjsbQueryDTO fjsbQueryDTO = GsonUtils.getDefaultGson().fromJson(contentRequest, FjsbQueryDTO.class);
        if (fjsbQueryDTO == null) {
            LOGGER.info("[transno:{},nsrsbh:{}]查询附件申报任务接口,请求内容不能为空", transno, nsrsbh);
            throw new TlBusinessException("请求内容不能为空");
        }
        LOGGER.info("流水号:{},nsrsbh:{}-查询附件申报任务接口-请求参数:{}", transno, nsrsbh, contentRequest);

        try{
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SHZS);
            fillDjxh(fjsbQueryDTO,nsrsbh);
        }finally {
            MultipleDataSourceHolder.clearDBType();
        }

        commonService.setPageParam(fjsbQueryDTO);
        List<FjsbTaskVo> dataList;
       try {
           MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
           dataList =  jsxtAccessMapper.queryFjsbQueryTask(fjsbQueryDTO);
       }finally {
           MultipleDataSourceHolder.clearDBType();
       }

        LOGGER.info("流水号:{},nsrsbh:{}-查询附件申报任务结束", transno, nsrsbh);

        fillSbidFjsl(dataList);
        return commonService.dealPageInfo(dataList);
    }

    @Override
    public Map queryCkfprq(String nsrsbh, String content, String transno) {

        CqWsbDTO cqWsbDTO = GsonUtils.getDefaultGson().fromJson(content,CqWsbDTO.class);
        if (cqWsbDTO == null) {
            LOGGER.info("[transno:{},nsrsbh:{}]请求体中缺少内容信息,请求内容不能为空", transno, nsrsbh);
            throw new TlBusinessException("请求内容不能为空");
        }
        LOGGER.info("流水号:{},nsrsbh:{}-长期未申报查询出口发票日期-请求参数:{}", transno, nsrsbh, content);

        Map<String,String> retMap = new HashMap<>();

        MyFpxxParser.FpxxAo fpxxAo = MyFpxxParser.parser(cqWsbDTO.getCkpzhm());
        String ckprq=null;
        if(fpxxAo!=null){
            try{
                if("全电发票".equals(fpxxAo.getFpdm())){
                    MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SZDP);
                    ckprq = otherMapper.queryCkfprq(nsrsbh,cqWsbDTO.getCkpzhm());
                }else{
                    MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.DZDZ);
                    ckprq = otherMapper.queryCkfprq4Dzdz(nsrsbh,fpxxAo.getFpdm(),fpxxAo.getFphm());
                }
            }finally {
                MultipleDataSourceHolder.clearDBType();
            }
        }
        retMap.put("ckrq",ckprq);
        return retMap;
    }

    @Override
    public JxfpxxVo queryJxfpxx(String nsrsbh, String content, String transno) {

        CqWsbDTO cqWsbDTO = GsonUtils.getDefaultGson().fromJson(content,CqWsbDTO.class);
        if (cqWsbDTO == null) {
            LOGGER.info("[transno:{},nsrsbh:{}]请求体中缺少内容信息,请求内容不能为空", transno, nsrsbh);
            throw new TlBusinessException("请求内容不能为空");
        }
        LOGGER.info("流水号:{},nsrsbh:{}-查询进项发票信息-请求参数:{}", transno, nsrsbh, content);

        MyFpxxParser.FpxxAo fpxxAo = MyFpxxParser.parser(cqWsbDTO.getCkpzhm());
        if(fpxxAo!=null){
            try{
                /**
                 * 1、先查询出发票信息的发票种类代码，属于专票还是普票
                 */
                JxfpxxVo jxfpxxVo;
                if("全电发票".equals(fpxxAo.getFpdm())){
                    MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SZDP);
                    jxfpxxVo = otherMapper.queryJxfpxxFromSzdp(nsrsbh,cqWsbDTO.getCkpzhm());
                }else{
                    MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.DZDZ);
                    jxfpxxVo =  otherMapper.queryJxfpxx4Dzdz(nsrsbh,fpxxAo.getFpdm(),fpxxAo.getFphm());
                }
                if(jxfpxxVo==null){
                    return null;
                }
                /**
                 *2、如果是专票，则需要填充获取认证用途
                 */
                JxfpxxVo rzxx;
                if("01".equals(jxfpxxVo.getFppzDm())){
                    MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SZDP);
                    rzxx = otherMapper.queryRzxxFromSzdp(nsrsbh,cqWsbDTO.getCkpzhm());
                    if(rzxx!=null){
                        jxfpxxVo.setHxytDm(rzxx.getHxytDm());
                        jxfpxxVo.setYgxrzsj(rzxx.getYgxrzsj());
                        return jxfpxxVo;
                    }else {
                        MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.DZDZ);
                        MyFpxxParser.FpxxAo fphmObject = parserFphm(cqWsbDTO.getCkpzhm());
                        rzxx = otherMapper.queryRzxxFromDzdz(nsrsbh,fphmObject.getFpdm(),fphmObject.getFphm());
                        if(rzxx!=null){
                            jxfpxxVo.setHxytDm(rzxx.getHxytDm());
                            jxfpxxVo.setYgxrzsj(rzxx.getYgxrzsj());
                            return jxfpxxVo;
                        }
                    }
                }else {
                    return jxfpxxVo;
                }
            }finally {
                MultipleDataSourceHolder.clearDBType();
            }
        }
        return null;
    }

    @Override
    public CqwsbSumaryInfo queryCqwsbSumary(String nsrsbh, String content, String transno) {
        MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SHZS);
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

        String format = TlDateUtils.format(new Date(), "yyyy-MM");
        String[] split = format.split("-");
        boolean isAfterConfigMonth = Integer.parseInt(split[1])>=myAppConfig.getSumaryMonth();
        String queryDate;
        if(isAfterConfigMonth){
            queryDate = Integer.parseInt(split[0])-1+"-01-01";
        }else {
            queryDate = Integer.parseInt(split[0])-2+"-01-01";
        }

        return otherMapper.queryCqwsbSumary(djxh,queryDate);
    }

    @Override
    public Object rpcRequestCxfw(BjtsBaseDTO dto) {
        return commonUtils.rpc(dto, myAppConfig.getCxfwRpcUrl(),String.class, restTemplate);
    }

    public static MyFpxxParser.FpxxAo parserFphm(String fpxx) {
        MyFpxxParser.FpxxAo ao = new MyFpxxParser.FpxxAo();
        String fpdm = fpxx.length() > 8 ? fpxx.substring(0, fpxx.length() - 8) : null;
        String fphm = fpxx.length() > 8 ? fpxx.substring(fpxx.length() - 8) : fpxx;
        ao.setFpdm(fpdm);
        ao.setFphm(fphm);
        return ao;
    }

    private void fillDjxh(FjsbQueryDTO fjsbQueryDTO,String nsrsbh){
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
        fjsbQueryDTO.setDjxh(djxh);
    }

    private void fillSbidFjsl(List<FjsbTaskVo> dataList){
        for (FjsbTaskVo taskVo : dataList) {
            String lcslid = taskVo.getLcslid();
            int cnt  =otherMapper.selectCountFjsl(lcslid);
            taskVo.setFjsl(cnt);
        }
    }

    private RcglCqwsbDataModel checkRequestUserInfo(String nsrsbh, String contentRequest, String transno){

        if (StringUtils.isBlank(contentRequest)) {
            LOGGER.error("[transno:{},nsrsbh:{}]请求报文,缺少请求内容", transno, nsrsbh);
            throw new BusinessException("请求体中缺少内容信息");
        }
        RcglCqwsbDataModel model = GsonUtils.getDefaultGson().fromJson(contentRequest,RcglCqwsbDataModel.class);
        if (model == null) {
            LOGGER.info("[transno:{},nsrsbh:{}]请求报文,请求内容不能为空", transno, nsrsbh);
            throw new TlBusinessException("请求内容不能为空");
        }
        LOGGER.info("流水号:{},nsrsbh:{}-请求参数:{}", transno, nsrsbh, contentRequest);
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

        model.setDjxh(new BigDecimal(djxh));

        return model;
    }

    private void checkBizData(RcglCqwsbDataModel model) {
        if(StringUtils.isEmpty(model.getQyqrZt())){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }else {
            if(SysConst.CQWSB_QYQRZT_ZS.equals(model.getQyqrZt())){
                if(StringUtils.isEmpty(model.getZmsSbssq())){
                    throw new BusinessException("适用征税：申报所属期（必填）");
                }else if(model.getZsYsxse()==null){
                    throw new BusinessException("适用征税：应税销售额（必填）");
                }else if(model.getZsJtxxse()==null){
                    throw new BusinessException("适用征税：计提销项税额（必填）");
                }else if("是".equals(model.getZmsCkfpbz()) && StringUtils.isEmpty(model.getZmsCkfphm())){
                    throw new BusinessException("适用征税：选择开具出口发票时,出口发票号码必填");
                }
            }else if(SysConst.CQWSB_QYQRZT_MS.equals(model.getQyqrZt())){
                if(StringUtils.isEmpty(model.getZmsSbssq())){
                    throw new BusinessException("适用免税：申报所属期（必填）");
                }else if(model.getMsMsxse()==null){
                    throw new BusinessException("适用免税：免税销售额（必填）");
                }else if("有".equals(model.getMsJhpzhbz()) && StringUtils.isEmpty(model.getMsJhpzh())){
                    throw new BusinessException("适用免税：进货凭证号不能为空");
                }else if("是".equals(model.getMsJxzcbz()) &&
                        (StringUtils.isEmpty(model.getMsJxzcssq()) || model.getMsJxzcje()==null)){
                    throw new BusinessException("适用免税：进项转出所属期、进项转出金额不能为空");
                }
            }else if(SysConst.CQWSB_QYQRZT_DSB.equals(model.getQyqrZt())){
                if(StringUtils.isEmpty(model.getWsbYylx())){
                    throw new BusinessException("待申报退税：待申报原因类型不可为空");
                }else if("其他".equals(model.getWsbYylx()) && StringUtils.isEmpty(model.getWsbYysm())){
                    throw new BusinessException("待申报退税：待申报原因类型为【其他】时，待申报原因说明不可为空");
                }
            }
        }
    }
}
