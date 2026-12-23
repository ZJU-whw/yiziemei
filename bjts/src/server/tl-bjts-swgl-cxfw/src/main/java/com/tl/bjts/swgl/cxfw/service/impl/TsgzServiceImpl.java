package com.tl.bjts.swgl.cxfw.service.impl;

import com.google.common.reflect.TypeToken;
import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.dao.*;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.ResultCode;
import com.tl.bjts.swgl.cxfw.model.domain.TsgzDataHistoryModel;
import com.tl.bjts.swgl.cxfw.model.domain.TsgzDataModel;
import com.tl.bjts.swgl.cxfw.model.dto.fxgl.FxglQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.nkgl.NkglStatisticDTO;
import com.tl.bjts.swgl.cxfw.model.dto.tsgz.*;
import com.tl.bjts.swgl.cxfw.model.vo.collect.*;
import com.tl.bjts.swgl.cxfw.model.vo.fxgl.FxtjVo;
import com.tl.bjts.swgl.cxfw.model.vo.fxgl.FxydDataVo;
import com.tl.bjts.swgl.cxfw.model.vo.nkgl.NkglMxInfo;
import com.tl.bjts.swgl.cxfw.model.vo.tsgz.*;
import com.tl.bjts.swgl.cxfw.service.FxglService;
import com.tl.bjts.swgl.cxfw.service.TsgzService;
import com.tl.bjts.swgl.cxfw.utils.FilterNullUtil;
import com.tl.bjts.swgl.cxfw.utils.TlConst;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.CommonUtils;
import com.tl.common.ext.utils.GsonUtils;
import com.tl.common.ext.utils.TlDateUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.session.RowBounds;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import static com.tl.bjts.swgl.cxfw.utils.TlConst.*;

/**
 * @Author whg
 * @create 2023/6/6 10:23
 * @description：态势感知
 */
@Service
public class TsgzServiceImpl implements TsgzService {

    private static final Logger logger = LoggerFactory.getLogger(TsgzServiceImpl.class);

    private static final String PATH = "C:\\Users\\whg\\Desktop\\态势感知\\抽取数据信息\\";

    private static final String A = "A\\";

    private static final String B = "B\\";

    private static final String D = "D\\";

    private static final String E = "E\\";

    private static final String F = "F\\";

    /**
     * 省市税务机关代码
     */
    public static final List<String> PROVINCE_CITY = new ArrayList<String>() {{
        add("13300000000");
        add("13301000000");
        add("13302000000");
        add("13303000000");
        add("13304000000");
        add("13305000000");
        add("13306000000");
        add("13307000000");
        add("13308000000");
        add("13309000000");
        add("13310000000");
        add("13311000000");
    }};

    /**
     * 市税务机关代码
     */
    private static final List<String> CITY = new ArrayList<String>() {{
        add("13301000000");
        add("13302000000");
        add("13303000000");
        add("13304000000");
        add("13305000000");
        add("13306000000");
        add("13307000000");
        add("13308000000");
        add("13309000000");
        add("13310000000");
        add("13311000000");
    }};

    /**
     * 百
     */
    private static final BigDecimal HUNDRED = new BigDecimal(100);

    /**
     * 万
     */
    private static final BigDecimal TEN_THOUSAND = new BigDecimal(10000);

    /**
     * 业务类型-父级与子级的对应关系
     */
    private static final Map<String,List<Integer>> P_YWLX_MAP = new HashMap<String,List<Integer>>(){{
        //服务贸易
        put("1",new ArrayList<Integer>(){{add(YWLX_FWMY);}});
        //离境退税
        put("2",new ArrayList<Integer>(){{add(YWLX_LJTS);}});
        //新业态
        put("3",new ArrayList<Integer>(){{
            add(YWLX_KJDS6);
            add(YWLX_KJDS7);
            add(YWLX_KJDS8);
            add(YWLX_WZF);
            add(YWLX_SCCG);
        }});
        //特殊业务
        put("4",new ArrayList<Integer>(){{
            add(YWLX_GCSB);
            add(YWLX_SDQ);
            add(YWLX_ESC);
            add(YWLX_QYG);
        }});
        //新光电
        put("5",new ArrayList<Integer>(){{
            add(YWLX_XNY);
            add(YWLX_LDZ);
            add(YWLX_TYN);
        }});
    }};

    /**
     * 核心线程数
     */
    private static final int CORE_POOL_SIZE = 5;

    /**
     * 最大线程数
     */
    private static final int MAX_POOL_SIZE = 10;

    /**
     * 队列默认容量
     */
    private static final int QUEUE_SIZE = 120;

    /**
     * 省级税务机关代码
     */
    private static final String PROVINCE_SWJG_DM = "13300000000";

    /**
     * 内控-综合管理类
     */
    private static final String NK_ZHGL = "综合管理类";

    /**
     * 内控-申报管理类
     */
    private static final String NK_SBGL = "申报管理类";

    /**
     * 内控-函调管理类
     */
    private static final String NK_HDGL = "函调管理类";

    /**
     * 内控-风险管理类
     */
    private static final String NK_FXGL = "风险管理类";

    /**
     * 内控指标类别集合
     */
    private static final List<String> NKZBLB = new ArrayList<String>(){{
        add(NK_ZHGL);
        add(NK_SBGL);
        add(NK_HDGL);
        add(NK_FXGL);
    }};

    /**
     * 态势感知统计年份
     */
    private static int tsgzYear = 0;

    /**
     * 态势感知统计范围的最后一天
     */
    private static Date lastDay = null;

    @Autowired
    private TsgzMapper tsgzMapper;

    @Autowired
    private AppProperties appProperties;

    @Resource
    private TsgzDataModelMapper tsgzDataModelMapper;

    @Resource
    private CommonUtils commonUtils;

    @Resource
    private CommonService commonService;

    @Autowired
    private TsgzHistoryMapper tsgzHistoryMapper;

    @Autowired
    private FxglService fxglService;

    @Resource
    private TsgzDataHistoryModelMapper tsgzDataHistoryModelMapper;

    @Resource
    private NkglMapper nkglMapper;

    @Resource
    TlFxglMapper tlFxglMapper;

    /**
     * action：指定频次类型收集数据
     * result：将查询出来的数据保存在中间表中
     *
     * @param frequency 0-不收集 1-低频 2-高频
     */
    @Override
    public void collectData(String frequency) {
        //初始化参数
        this.tsgzYear = appProperties.getTsgzYear();
        this.lastDay = TlUtils.getLastDay(tsgzYear);
        //获取待抽取数据的税务机关代码集合
        List<String> swjgDmList = getImpl().swjgDmCollect();
        if (CollectionUtils.isEmpty(swjgDmList)) {
            logger.error("态势感知-未获取到抽取数据的税务机关。");
            return;
        }
        /**
         * 以下用于控制是否执行相关模块的抽取服务配置参数
         */
        List<String> tsgzList = new ArrayList<>();
        //退（免）税办理情况
        tsgzList.add(appProperties.getTsgzA());
        //绩效管理
        tsgzList.add(appProperties.getTsgzB());
        //风险管理
        tsgzList.add(appProperties.getTsgzD());
        //子屏：退（免）税办理情况
        tsgzList.add(appProperties.getTsgzChildA());
        //子屏：风险管理
        tsgzList.add(appProperties.getTsgzChildD());
        //子屏：一号开放工程
        tsgzList.add(appProperties.getTsgzChildF());
        //获取线程池执行器
        ThreadPoolExecutor executor = getExecutor(swjgDmList.size());
        //线程计数器
        CountDownLatch countDownLatch = new CountDownLatch(swjgDmList.size());

        //循环处理抽取的税务机关
        int count = 0;
        for (String swjgDm : swjgDmList) {
            count++;
            TsgzServiceImpl service = (TsgzServiceImpl) AopContext.currentProxy();
            try{
                executor.submit(() -> {
                    try{
                        service.collectData(tsgzList,swjgDm,frequency);
                    }finally {
                        countDownLatch.countDown();
                    }
                });
            }catch (Exception e){
                logger.error("第" + count + "次抽取数据出错：{}", e.getMessage(),e);
                countDownLatch.countDown();
            }
        }
        while (true){
            if (countDownLatch.getCount() == 0){
                //关闭线程池
                executor.shutdown();
                break;
            }
        }
    }

    /**
     * 抽取数据
     * @param list
     * @param swjgDm
     * @param frequency
     */
    @Override
    public void collectData(List<String> list,String swjgDm,String frequency){
        //税务机关代码为空，直接返回
        if (StringUtils.isBlank(swjgDm)) {
            return;
        }
        //1、查询首页-退免税办理情况
        if (list.get(0).equals(frequency)) {
            getImpl().collectA(swjgDm, frequency);
        }
        //2、查询首页-绩效管理
        if (list.get(1).equals(frequency)) {
            getImpl().collectB(swjgDm, frequency);
        }
        //3、查询首页-风险管理
        if (list.get(2).equals(frequency)) {
            getImpl().collectD(swjgDm, frequency);
        }
        //4、查询子屏-退免税办理情况
        if (list.get(3).equals(frequency)) {
            getImpl().collectChildA(swjgDm, frequency);
        }
        //5、查询子屏-风险管理
        if (list.get(4).equals(frequency)) {
            getImpl().collectChildD(swjgDm, frequency);
        }
        //6、查询子屏-一号开放工程
        if (list.get(5).equals(frequency)) {
            getImpl().collectChildF(swjgDm, frequency);
        }
    }


    /**
     * 获取线程池执行器
     * @return
     */
    private ThreadPoolExecutor getExecutor(int taskSize){
        int queueSize = QUEUE_SIZE;
        if (taskSize > QUEUE_SIZE + MAX_POOL_SIZE){
            queueSize = taskSize;
        }
        //工作队列长度
        LinkedBlockingQueue<Runnable> queue = new LinkedBlockingQueue<>(queueSize);
        //最大任务数量：最大线程数20+队列长度100=120 > 全省的所有税务机关119
        ThreadPoolExecutor threadPoolExecutor =
                new ThreadPoolExecutor(CORE_POOL_SIZE, MAX_POOL_SIZE,
                        3L, TimeUnit.SECONDS, queue);
        threadPoolExecutor.prestartAllCoreThreads();
        return threadPoolExecutor;
    }

    /**
     * 收集数据“首页-退免税办理情况”
     *
     * @param swjgDm
     * @param frequency
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    @Override
    public void collectA(String swjgDm, String frequency) {
        Boolean successFlag = false;
        long startTime = getStartTime();
        CollectAInfo info = new CollectAInfo();
        //区县标记
        Boolean countryFlag = getCountryFlag(swjgDm);
        try {
            String result = null;
            //查询办理情况信息
            if (countryFlag) {
                //区县，查询企业的退免税办理情况
                List<CollectAQyInfo> list = null;
                if(0 == tsgzYear){
                    list = tsgzMapper.collectAQy(swjgDm);
                }else {
                    list = tsgzHistoryMapper.collectAQy(swjgDm,lastDay);
                }
                info.setQyList(list);
            } else {
                //省市，查询地区的退免税办理情况
                List<CollectASwInfo> list = null;
                if(0 == tsgzYear){
                    list = tsgzMapper.collectASw(swjgDm);
                }else {
                    list = tsgzHistoryMapper.collectASw(swjgDm,lastDay);
                }
                info.setSwList(list);
            }
            //结果转json
            result = GsonUtils.getDefaultGson().toJson(info);
            TsgzDataModel model = getModel(swjgDm, AREA_A,
                    SCREEN_LEVEL_FIRST, result,
                    "首页-退免税办理情况",0);
            //保存数据信息
            saveData(model);
            successFlag = true;
        } catch (Exception e) {
            logger.error("swjgDm={}收集数据“首页-退免税办理情况【{}】”出错：{}",
                    swjgDm, TSGZ_SCHEDULE_MAP.get(frequency), e);
        }finally {
            calExecTime(startTime,successFlag,swjgDm + "收集数据“首页-退免税办理情况“");
        }
    }

    /**
     * 保存数据信息，根据swjgDm,area,screen_level,table_seq为唯一索引，
     * 存在就更新，不存在就插入
     * @param model
     */
    private void saveData(TsgzDataModel model){
        if (tsgzYear == 0){
            TsgzDataModel existModel = tsgzDataModelMapper.existData(model);
            if (null == existModel){
                tsgzDataModelMapper.insertData(model);
            }else {
                tsgzDataModelMapper.updateData(model);
            }
        }else {
            TsgzDataHistoryModel hisModel = new TsgzDataHistoryModel();
            BeanUtils.copyProperties(model,hisModel);
            hisModel.setDataDate(tsgzYear+"");
            TsgzDataHistoryModel profile = tsgzDataHistoryModelMapper.existData(hisModel);
            if (null == profile){
                tsgzDataHistoryModelMapper.insertData(hisModel);
            }else {
                tsgzDataHistoryModelMapper.updateData(hisModel);
            }
        }
    }
    

    /**
     * 查询数据“首页-绩效管理”
     *
     * @param dto
     */
    private CollectBInfo queryB(TsgzDTO dto) {
        CollectBInfo info = new CollectBInfo();
        String swjgDm = dto.getSwjgDm();
        //区县标记
        Boolean countryFlag = getCountryFlag(swjgDm);
        try {
            //查询绩效管理信息
            if (!countryFlag) {
                //省市，查询地区的绩效管理
                //查询即将逾期业务
                List<CollectSwJjyqInfo> swYwList = tsgzMapper.collectBSwYw(swjgDm);
                //查询即将逾期函调
                List<CollectSwJjyqInfo> swHdList = tsgzMapper.collectBSwHd(swjgDm);
                if (!equalCurrYear(dto.getDataDate())){
                    swYwList.forEach(obj -> obj.setJjyqnum(0));
                    swHdList.forEach(obj -> obj.setJjyqnum(0));
                }
                info.setSwYwList(swYwList);
                info.setSwHdList(swHdList);
            }
            //区县，查询企业的绩效管理
            //查询即将逾期业务
            List<CollectQyJjyqYwInfo> qyYwList = null;
            //查询即将逾期函调
            List<CollectQyJjyqHdInfo> qyHdList = null;
            if (equalCurrYear(dto.getDataDate())){
                qyYwList = tsgzMapper.collectBQyYw(swjgDm);
                if (!CollectionUtils.isEmpty(qyYwList)){
                    qyYwList.forEach(obj -> {
                        if (!StringUtils.isEmpty(obj.getKhjzsj())){
                            tsgzMapper.calBQyYwSyts(obj);
                            if (null != obj.getSyts()){
                                obj.setSyts(obj.getSyts().setScale(2,RoundingMode.HALF_UP));
                            }
                        }
                    });
                }
                qyHdList = tsgzMapper.collectBQyHd(swjgDm);
                if (!CollectionUtils.isEmpty(qyHdList)){
                    qyHdList.forEach(obj -> {
                        String jzrq = StringUtils.isEmpty(obj.getYqrq()) ?
                                obj.getFuhjzrq() : obj.getYqrq();
                        if (!StringUtils.isEmpty(jzrq)){
                            tsgzMapper.calBQyHdSyts(obj);
                            if (null != obj.getSyts()){
                                obj.setSyts(obj.getSyts().setScale(2,RoundingMode.HALF_UP));
                            }
                        }
                    });
                }
            }
            info.setQyYwList(qyYwList);
            info.setQyHdList(qyHdList);
            return info;
        } catch (Exception e) {
            logger.error("绩效管理查询出错：{}", e.getMessage(),e);
            throw new BusinessException("绩效管理查询出错");
        }
    }

    /**
     * 收集数据“首页-绩效管理”
     * @param swjgDm
     * @param frequency
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void collectB(String swjgDm, String frequency) {
        Boolean successFlag = false;
        long startTime = getStartTime();
        CollectBInfo info = new CollectBInfo();
        try{
            String result = null;
            //查询（一、二类平均办理天数）
            CollectPjblTsInfo pjblTsInfo = null;
            //查询子屏（一、二类平均办理天数）
            List<CollectChPjblTsInfo> zpPjblTsInfo = null;
            List<CollectChPjblTsInfo> zpABblTsInfo = null;

            //新办类企业查询列表
            List<CollectChPjblTsInfo> xblblTsInfo = null;
            if (tsgzYear == 0){
                pjblTsInfo = tsgzMapper.collectBPjblTs(swjgDm);
                zpPjblTsInfo = tsgzMapper.collectBZpPjblTs(swjgDm);
                zpABblTsInfo = tsgzMapper.collectBZpABblTs(swjgDm);
                xblblTsInfo = tsgzMapper.collectXblblTs(swjgDm);
            }else {
                pjblTsInfo = tsgzHistoryMapper.collectBPjblTs(swjgDm,lastDay);
                zpPjblTsInfo = tsgzHistoryMapper.collectBZpPjblTs(swjgDm,lastDay);
                zpABblTsInfo = tsgzHistoryMapper.collectBZpABblTs(swjgDm,lastDay);
                xblblTsInfo = tsgzHistoryMapper.collectXblblTs(swjgDm,lastDay);
            }
            info.setPjblTsInfo(pjblTsInfo);
            info.setZpPjblTsInfo(zpPjblTsInfo);
            info.setZpABblTsInfo(zpABblTsInfo);
            info.setXblblTsInfo(xblblTsInfo);
            //结果转json
            result = GsonUtils.getDefaultGson().toJson(info);
            TsgzDataModel model = getModel(swjgDm, AREA_B,
                    SCREEN_LEVEL_FIRST, result,
                    "首页-绩效管理",0);
            //保存数据信息
            saveData(model);
            successFlag = true;
        }catch (Exception e) {
            logger.error("swjgDm={}收集数据“首页-绩效管理【{}】”出错：{}",
                    swjgDm, TSGZ_SCHEDULE_MAP.get(frequency), e);
        }finally {
            calExecTime(startTime,successFlag,swjgDm + "收集数据“首页-绩效管理“");
        }
    }

    /**
     * 收集数据“首页-风险管理”
     *
     * @param swjgDm
     * @param frequency
     */
    @Override
    public void collectD(String swjgDm, String frequency) {
        Boolean successFlag = false;
        long startTime = getStartTime();
        CollectDInfo info = new CollectDInfo();
        try {
            BigDecimal byts=BigDecimal.ZERO;
            BigDecimal zhts=BigDecimal.ZERO;
            BigDecimal bjse=BigDecimal.ZERO;
            Integer ysjchs;
            CollectDHdInfo hdInfo;
            List<CollectSdhcInfo> sdhcList;
            //查询风险管理信息
            if (tsgzYear == 0){
                //1.风险应对成效

                //不予退税、 追回已退税款 、补税
                FxydDataVo fxydDataVo = fxglService.selectFxydData(swjgDm,null);
                if(fxydDataVo!=null){
                    byts = fxydDataVo.getByts();
                    zhts = fxydDataVo.getZhts();
                    bjse = fxydDataVo.getBjse();
                }

                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
                //1.4 移送稽查户数
                ysjchs = tsgzMapper.collectDYsjchs(swjgDm);
                //4.函调
                hdInfo = tsgzMapper.collectDHdV2(swjgDm, null);
                //5.实地核查
                sdhcList = tsgzMapper.collectSdhc2(swjgDm,null);
            }else {
                FxydDataVo fxydDataVo = fxglService.selectFxydData(swjgDm,lastDay);
                if(fxydDataVo!=null){
                    byts = fxydDataVo.getByts();
                    zhts = fxydDataVo.getZhts();
                    bjse = fxydDataVo.getBjse();
                }

                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
                //1.4 移送稽查户数
                ysjchs = tsgzHistoryMapper.collectDYsjchs(swjgDm,lastDay);
                //4.函调
                hdInfo = tsgzMapper.collectDHdV2(swjgDm,lastDay);
                //5.实地核查
                sdhcList = tsgzMapper.collectSdhc2(swjgDm,lastDay);
            }

            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
            /**
             * 以下是首页新增缓存改造的风险统计项
             */
            FxglQueryDTO fxglQueryDTO = new FxglQueryDTO();
            fxglQueryDTO.setSwjgdm(swjgDm);
            fxglQueryDTO.setQxdm(TlUtils.getPreSwjgdm(swjgDm));
            fxglQueryDTO.setStartDate(TlDateUtils.format(TlUtils.getFirstDay(tsgzYear),"yyyyMM"));
            fxglQueryDTO.setEndDate(TlDateUtils.format(TlUtils.getLastDay(tsgzYear),"yyyyMM"));
            List<FxtjVo> rows;
            List<FxtjVo> jkmxxList;
            List<FxtjVo> fxtjVos;
            if(TlUtils.getPreSwjgdm(swjgDm).length()<7){
                rows = tlFxglMapper.selectZxrcjgGroupSwjg(fxglQueryDTO);
                info.setFxtjSwList(rows);

                jkmxxList = tlFxglMapper.selectJkmGroupSwjg(fxglQueryDTO);
                fxtjVos = tlFxglMapper.selectFxjtGroupSwjg4Tsgz(fxglQueryDTO);
            }else {
                fxglQueryDTO.setPageNo(1);
                fxglQueryDTO.setPageSize(RowBounds.NO_ROW_LIMIT);
                commonService.setPageParam(fxglQueryDTO);
                rows = tlFxglMapper.selectZxrcjgGroupNsr(fxglQueryDTO.getSwjgdm(),fxglQueryDTO);
                info.setFxtjQyList(rows);

                jkmxxList =  tlFxglMapper.selectJkmGroupNsr(fxglQueryDTO.getSwjgdm(),fxglQueryDTO);
                fxtjVos =  tlFxglMapper.selectFxjtGroupNsr4Tsgz(fxglQueryDTO.getSwjgdm(),fxglQueryDTO);
            }

            for (FxtjVo vo : fxtjVos) {
                boolean isExist=false;
                for (FxtjVo fxtjVo : rows) {
                    if(vo.getSwjgdm().equals(fxtjVo.getSwjgdm())){
                        fxtjVo.setYjxx(vo.getYjxx());
                        fxtjVo.setFxdzxx(vo.getFxdzxx());
                        isExist =true;
                        break;
                    }
                }
                if(!isExist){
                    vo.setZxrcjg("0/0");
                    rows.add(vo);
                }
            }
            /*
             * 填充健康码
             */
            for (FxtjVo vo : jkmxxList) {
                boolean isExist=false;
                for (FxtjVo fxtjVo : rows) {
                    if(vo.getSwjgdm().equals(fxtjVo.getSwjgdm())){
                        fxtjVo.setJkmxx(vo.getJkmxx());
                        isExist =true;
                        break;
                    }
                }
                /*
                 * 针对按企业显示的情况进行特殊处理逻辑
                 */
                if(!isExist && "红码".equals(vo.getJkmxx())){
                    vo.setZxrcjg("0/0");
                    vo.setFxdzxx("0");
                    vo.setYjxx("0");
                    rows.add(vo);
                }
            }

            info.setByts(byts);
            info.setZhts(zhts);
            info.setBjse(bjse);
            info.setYsjchs(ysjchs);
            info.setHdInfo(hdInfo);
            info.setSdhcList(sdhcList);
            getImpl().saveD(swjgDm,info);
            successFlag = true;
        } catch (Exception e) {
            logger.error("swjgDm={}收集数据“首页-风险管理【{}】”出错：{}",
                    swjgDm, TSGZ_SCHEDULE_MAP.get(frequency), e);
        }finally {
            MultipleDataSourceHolder.clearDBType();
            calExecTime(startTime,successFlag,swjgDm + "收集数据“首页-风险管理“");
        }
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void saveD(String swjgDm, CollectDInfo info) {
        String result = null;
        List<CollectSszjInfo> sszjList;
        List<CollectDzbaInfo> dzbaList;
        if (tsgzYear == 0){
            //2.三三智检
            sszjList = tsgzMapper.collectSszj(swjgDm);
            //3.数字化单证备案
            dzbaList = tsgzMapper.collectDzba(swjgDm);
        }else {

            //2.三三智检
            sszjList = tsgzHistoryMapper.collectSszj(swjgDm,lastDay);
            //3.数字化单证备案
            dzbaList = tsgzHistoryMapper.collectDzba(swjgDm,lastDay);
        }
        info.setSszjList(sszjList);
        info.setDzbaList(dzbaList);
        //结果转json
        result = GsonUtils.getDefaultGson().toJson(info);
        TsgzDataModel model = getModel(swjgDm, AREA_D,
                SCREEN_LEVEL_FIRST, result,
                "首页-风险管理",0);
        //保存数据信息
        saveData(model);
    }

    /**
     * 收集数据“子屏-退免税办理情况”
     *
     * @param swjgDm
     * @param frequency
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void collectChildA(String swjgDm, String frequency) {
        Boolean successFlag = false;
        long startTime = getStartTime();
        CollectChAInfo info = new CollectChAInfo();
        Boolean countryFlag = getCountryFlag(swjgDm);
        try {
            String result = null;
            List<CollectAreaCktmsInfo> areaList;
            List<CollectQyPmInfo> scQyList;
            List<CollectQyPmInfo> wmQyList;
            List<CollectADqCkqkInfo> dqList;
            List<CollectADlCkqkInfo> dlList;
            List<CollectAKaCkqkInfo> kaList;
            List<CollectAJgCkqkInfo> jgList;
            List<CollectAJjCkqkInfo> jjList;
            List<CollectASwInfo> swblqkList=null;
            Map<String,List<CollectAGbCkqkInfo>> gbMap = new HashMap<>();
            long sTime = 0;
            //查询子屏-退免税办理情况
            if (tsgzYear == 0){
                //1.近三年出口退免税办理趋势
                sTime = getStartTimeDebug();
                areaList = tsgzMapper.collectAreaCktms(swjgDm);
                calExecTimeDebug(sTime,true,"近三年出口退免税办理趋势");
                //2.生产企业排名
                sTime = getStartTimeDebug();
                scQyList = tsgzMapper.collectChAQy(swjgDm, TSJSFSDM_SC);
                calExecTimeDebug(sTime,true,"生产企业排名");
                //3.外贸企业排名
                sTime = getStartTimeDebug();
                wmQyList = tsgzMapper.collectChAQy(swjgDm, TSJSFSDM_WM);
                calExecTimeDebug(sTime,true,"外贸企业排名");
                //4.出口情况统计分析
                //4.1 分地区出口情况
                sTime = getStartTimeDebug();
                dqList = tsgzMapper.collectChADq(swjgDm);
                calExecTimeDebug(sTime,true,"分地区出口情况");
                //4.2 分大类商品出口情况
                sTime = getStartTimeDebug();
                dlList = tsgzMapper.collectChADl(swjgDm);
                calExecTimeDebug(sTime,true,"分大类商品出口情况");
                //4.3 分口岸出口情况
                sTime = getStartTimeDebug();
                kaList = tsgzMapper.collectChAKa(swjgDm);
                calExecTimeDebug(sTime,true,"分口岸出口情况");
                //4.4 分监管出口情况
                sTime = getStartTimeDebug();
                jgList = tsgzMapper.collectChAJg(swjgDm);
                calExecTimeDebug(sTime,true,"分监管出口情况");
                //4.5 分经济体出口情况
                sTime = getStartTimeDebug();
                jjList = tsgzMapper.collectChAJj(swjgDm);
                calExecTimeDebug(sTime,true,"分经济体出口情况");
                //4.6 经济体下钻分国别出口情况
                if (null != jjList){
                    gbMap = new HashMap<>();
                    List<CollectAGbCkqkInfo> gbList = null;
                    //遍历经济体查询各经济体下的国别出口情况
                    for(CollectAJjCkqkInfo item : jjList){
                        sTime = getStartTimeDebug();
                        gbList = tsgzMapper.collectChAGb(swjgDm,item.getDqCode());
                        calExecTimeDebug(sTime,true,"分经济体"+item.getDqCode()+"出口情况");
                        gbMap.put(item.getDqCode(),gbList);
                    }
                    sTime = getStartTimeDebug();
                    gbList = tsgzMapper.collectChAGb(swjgDm,null);
                    calExecTimeDebug(sTime,true,"分国别所有国家出口情况");
                    gbMap.put(TlConst.DQ_ALL_FLAG,gbList);
                    //取前五的国家，将数据追加到经济体列表的末尾
                    addFiveToJjList(jjList,gbList);
                }

                if(!countryFlag && !swjgDm.equals("13300910000")){
                    //当年分地区出口退（免）税办理情况
                    sTime = getStartTimeDebug();
                    swblqkList = tsgzMapper.collectChATsblqkSw(swjgDm);
                    calExecTimeDebug(sTime,true,"出口退（免）税办理情况");
                }

                //增加全口径出口额统计节点
                BigDecimal ckeTotal = tsgzMapper.collectCkeBySwjg(swjgDm,new Date());
                info.setCkeTotal(ckeTotal);
            }else {
                //1.近三年出口退免税办理趋势
                sTime = getStartTimeDebug();
                areaList = tsgzHistoryMapper.collectAreaCktms(swjgDm,lastDay);
                calExecTimeDebug(sTime,true,"近三年出口退免税办理趋势");
                //2.生产企业排名
                sTime = getStartTimeDebug();
                scQyList = tsgzHistoryMapper.collectChAQy(swjgDm, TSJSFSDM_SC,lastDay);
                calExecTimeDebug(sTime,true,"生产企业排名");
                //3.外贸企业排名
                sTime = getStartTimeDebug();
                wmQyList = tsgzHistoryMapper.collectChAQy(swjgDm, TSJSFSDM_WM,lastDay);
                calExecTimeDebug(sTime,true,"外贸企业排名");
                //4.出口情况统计分析
                //4.1 分地区出口情况
                sTime = getStartTimeDebug();
                dqList = tsgzHistoryMapper.collectChADq(swjgDm,lastDay);
                calExecTimeDebug(sTime,true,"分地区出口情况");
                //4.2 分大类商品出口情况
                sTime = getStartTimeDebug();
                dlList = tsgzHistoryMapper.collectChADl(swjgDm,lastDay);
                calExecTimeDebug(sTime,true,"分大类商品出口情况");
                //4.3 分口岸出口情况
                sTime = getStartTimeDebug();
                kaList = tsgzHistoryMapper.collectChAKa(swjgDm,lastDay);
                calExecTimeDebug(sTime,true,"分口岸出口情况");
                //4.4 分监管出口情况
                sTime = getStartTimeDebug();
                jgList = tsgzHistoryMapper.collectChAJg(swjgDm,lastDay);
                calExecTimeDebug(sTime,true,"分监管出口情况");
                //4.5 分经济体出口情况
                sTime = getStartTimeDebug();
                jjList = tsgzHistoryMapper.collectChAJj(swjgDm,lastDay);
                calExecTimeDebug(sTime,true,"分经济体出口情况");
                //4.6 经济体下钻分国别出口情况
                if (null != jjList){
                    gbMap = new HashMap<>();
                    List<CollectAGbCkqkInfo> gbList = null;
                    //遍历经济体查询各经济体下的国别出口情况
                    for(CollectAJjCkqkInfo item : jjList){
                        sTime = getStartTimeDebug();
                        gbList = tsgzHistoryMapper.collectChAGb(swjgDm,item.getDqCode(),lastDay);
                        calExecTimeDebug(sTime,true,"分经济体"+item.getDqCode()+"出口情况");
                        gbMap.put(item.getDqCode(),gbList);
                    }
                    sTime = getStartTimeDebug();
                    gbList = tsgzHistoryMapper.collectChAGb(swjgDm,null,lastDay);
                    calExecTimeDebug(sTime,true,"分国别所有国家出口情况");
                    gbMap.put(TlConst.DQ_ALL_FLAG,gbList);
                    //取前五的国家，将数据追加到经济体列表的末尾
                    addFiveToJjList(jjList,gbList);
                }

                if(!countryFlag  && !swjgDm.equals("13300910000")){
                    //当年分地区出口退（免）税办理情况
                    sTime = getStartTimeDebug();
                    swblqkList = tsgzHistoryMapper.collectChATsblqkSw(swjgDm,lastDay);
                    calExecTimeDebug(sTime,true,"出口退（免）税办理情况");
                }

                //增加全口径出口额统计节点
                BigDecimal ckeTotal = tsgzMapper.collectCkeBySwjg(swjgDm,lastDay);
                info.setCkeTotal(ckeTotal);
            }
            info.setAreaList(areaList);
            info.setScQyList(scQyList);
            info.setWmQyList(wmQyList);
            info.setDqList(dqList);
            info.setDlList(dlList);
            info.setKaList(kaList);
            info.setJgList(jgList);
            info.setJjList(jjList);
            info.setSwblqkList(swblqkList);
            info.setGbMap(gbMap);
            //结果转json
            result = GsonUtils.getDefaultGson().toJson(info);
            TsgzDataModel model = getModel(swjgDm, AREA_A,
                    SCREEN_LEVEL_SECOND, result,
                    "子屏-退免税办理情况",0);
            //保存数据信息
            saveData(model);
            successFlag = true;
        } catch (Exception e) {
            logger.error("swjgDm={}收集数据“子屏-退免税办理情况【{}】”出错：{}",
                    swjgDm, TSGZ_SCHEDULE_MAP.get(frequency), e);
        }finally {
            calExecTime(startTime,successFlag,swjgDm + "收集数据“子屏-退免税办理情况“");
        }
    }

    /**
     * 取前五的国家，将数据追加到经济体列表的末尾
     * @param jjList
     * @param gbList
     */
    private void addFiveToJjList(List<CollectAJjCkqkInfo> jjList, List<CollectAGbCkqkInfo> gbList) {
        int i=0;
        for (CollectAGbCkqkInfo aGbCkqkInfo : gbList) {
            CollectAJjCkqkInfo jjtObj = new CollectAJjCkqkInfo();
            jjtObj.setDqCode(TlConst.DQ_GJ_FLAG);
            jjtObj.setDqName(aGbCkqkInfo.getGbmc());
            jjtObj.setCke(aGbCkqkInfo.getCke());
            jjtObj.setSncke(aGbCkqkInfo.getSncke());

            jjList.add(jjtObj);
            i++;
            if(i==5){
                return;
            }
        }
    }

    /**
     * 收集数据“子屏-风险管理”
     *
     * @param swjgDm
     * @param frequency
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    @Override
    public void collectChildD(String swjgDm, String frequency) {
        Boolean successFlag = false;
        long startTime = getStartTime();
        CollectChDInfo info = new CollectChDInfo();
        //区县标记
        Boolean countryFlag = getCountryFlag(swjgDm);
        try {
            List<CollectChDFxydQyInfo> fxydQyList;
            List<CollectChDFxydSwInfo> fxydSwList;


            FxglQueryDTO fxglQueryDTO = new FxglQueryDTO();
            fxglQueryDTO.setSwjgdm(swjgDm);
            fxglQueryDTO.setQxdm(TlUtils.getPreSwjgdm(swjgDm));
            fxglQueryDTO.setStartDate(TlDateUtils.format(TlUtils.getFirstDay(tsgzYear),"yyyyMM"));
            fxglQueryDTO.setEndDate(TlDateUtils.format(TlUtils.getLastDay(tsgzYear),"yyyyMM"));

            long sTime;
            //查询子屏-风险管理
            if (tsgzYear == 0){
                //1.风险应对成效
                if (countryFlag) {
                    //区县，按下属企业
                    sTime = getStartTimeDebug();
                    //fxydQyList = tsgzMapper.collectFxydQy(swjgDm);
                    //fxglService.fillBjseDataByDjxh(fxydQyList,null);
                    fxydQyList = fxglService.collectFxydQy(swjgDm,null);

                    calExecTimeDebug(sTime,true,"风险应对成效，按下属企业");
                    info.setFxydQyList(fxydQyList);
                } else {
                    //省市，按下属税局
                    sTime = getStartTimeDebug();

                    //fxydSwList = tsgzMapper.collectFxydSw(swjgDm);
                    //fxglService.fillBjseData(fxydSwList,null);

                    fxydSwList = fxglService.collectFxydSw(swjgDm,null);
                    calExecTimeDebug(sTime,true,"风险应对成效，按下属税局");
                    info.setFxydSwList(fxydSwList);
                }
                //2.移送稽查详细信息
                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
                List<CollectChDYsjcInfo> jcList = tsgzMapper.collectChDYsjc(swjgDm);
                info.setYsjcList(jcList);
            }else {
                //1.风险应对成效
                if (countryFlag) {
                    //区县，按下属企业
                    sTime = getStartTimeDebug();
                    //fxydQyList = tsgzHistoryMapper.collectFxydQy(swjgDm,lastDay);
                    //fxglService.fillBjseDataByDjxh(fxydQyList,lastDay);

                    fxydQyList = fxglService.collectFxydQy(swjgDm,lastDay);
                    calExecTimeDebug(sTime,true,"风险应对成效，按下属企业");
                    info.setFxydQyList(fxydQyList);
                } else {
                    //省市，按下属税局
                    sTime = getStartTimeDebug();

                    //fxydSwList = tsgzHistoryMapper.collectFxydSw(swjgDm,lastDay);
                    //fxglService.fillBjseData(fxydSwList,lastDay);

                    fxydSwList = fxglService.collectFxydSw(swjgDm,lastDay);
                    calExecTimeDebug(sTime,true,"风险应对成效，按下属税局");
                    info.setFxydSwList(fxydSwList);
                }
                //2.移送稽查详细信息
                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
                List<CollectChDYsjcInfo> jcList = tsgzHistoryMapper.collectChDYsjc(swjgDm,lastDay);
                info.setYsjcList(jcList);
            }
            List<FxtjVo> rows;
            if(countryFlag){
                sTime = getStartTimeDebug();
                fxglQueryDTO.setPageNo(1);
                fxglQueryDTO.setPageSize(100);
                commonService.setPageParam(fxglQueryDTO);
                info.setJclatjQyList(tlFxglMapper.selectJclatjGroupNsr(fxglQueryDTO.getQxdm(), fxglQueryDTO));
                calExecTimeDebug(sTime,true,"立案稽查，按下属企业");

                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
                fxglQueryDTO.setPageSize(RowBounds.NO_ROW_LIMIT);
                commonService.setPageParam(fxglQueryDTO);
                rows = tlFxglMapper.selectZxrcjgGroupNsr(fxglQueryDTO.getSwjgdm(),fxglQueryDTO);
                info.setFxtjQyList(rows);
            }else {
                sTime = getStartTimeDebug();
                info.setJclatjSwList(tlFxglMapper.selectJclatjGroupSwjg(fxglQueryDTO.getQxdm(), fxglQueryDTO));
                calExecTimeDebug(sTime,true,"立案稽查，按下属税局");

                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
                rows = tlFxglMapper.selectZxrcjgGroupSwjg(fxglQueryDTO);
                info.setFxtjSwList(rows);
            }

            List<FxtjVo> jkmxxList;
            List<FxtjVo> fxtjVos;
            if(TlUtils.getPreSwjgdm(swjgDm).length()<7){
                jkmxxList = tlFxglMapper.selectJkmGroupSwjg(fxglQueryDTO);
                fxtjVos = tlFxglMapper.selectFxjtGroupSwjg4Tsgz(fxglQueryDTO);
            }else {
                jkmxxList =  tlFxglMapper.selectJkmGroupNsr(fxglQueryDTO.getSwjgdm(),fxglQueryDTO);
                fxtjVos =  tlFxglMapper.selectFxjtGroupNsr4Tsgz(fxglQueryDTO.getSwjgdm(),fxglQueryDTO);
            }

            for (FxtjVo vo : fxtjVos) {
                boolean isExist=false;
                for (FxtjVo fxtjVo : rows) {
                    if(vo.getSwjgdm().equals(fxtjVo.getSwjgdm())){
                        fxtjVo.setYjxx(vo.getYjxx());
                        fxtjVo.setFxdzxx(vo.getFxdzxx());
                        isExist =true;
                        break;
                    }
                }
                if(!isExist){
                    vo.setZxrcjg("0/0");
                    rows.add(vo);
                }
            }
            /*
             * 填充健康码
             */
            for (FxtjVo vo : jkmxxList) {
                boolean isExist=false;
                for (FxtjVo fxtjVo : rows) {
                    if(vo.getSwjgdm().equals(fxtjVo.getSwjgdm())){
                        fxtjVo.setJkmxx(vo.getJkmxx());
                        isExist =true;
                        break;
                    }
                }
                /*
                 * 针对按企业显示的情况进行特殊处理逻辑
                 */
                if(!isExist && "红码".equals(vo.getJkmxx())){
                    vo.setZxrcjg("0/0");
                    vo.setFxdzxx("0");
                    vo.setYjxx("0");
                    rows.add(vo);
                }
            }

            getImpl().saveChD(swjgDm,info);
            successFlag = true;
        } catch (Exception e) {
            logger.error("swjgDm={}收集数据“子屏-风险管理【{}】”出错：{}",
                    swjgDm, TSGZ_SCHEDULE_MAP.get(frequency), e);
        }finally {
            MultipleDataSourceHolder.clearDBType();
            calExecTime(startTime,successFlag,swjgDm + "收集数据“子屏-风险管理“");
        }
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void saveChD(String swjgDm, CollectChDInfo info) {
        String result = null;
        List<CollectChDMgspInfo> mgspList;
        List<CollectChDYczzInfo> yczzList;
        List<CollectChDGhqyInfo> ghqyList;
        List<CollectChDCkspInfo> ckspList;
        long sTime = 0;
        //查询子屏-风险管理
        if (tsgzYear == 0){
            //2.敏感商品实时监控
            sTime = getStartTimeDebug();
            mgspList = tsgzMapper.collectChDMgsp(swjgDm);
            calExecTimeDebug(sTime,true,"敏感商品实时监控");
            //3.异常增长实时监控
            sTime = getStartTimeDebug();
            yczzList = tsgzMapper.collectChDYczz(swjgDm);
            calExecTimeDebug(sTime,true,"异常增长实时监控");
            //4.供货企业异常变动实时监控
            sTime = getStartTimeDebug();
            ghqyList = tsgzMapper.collectChDGhqy(swjgDm);
            calExecTimeDebug(sTime,true,"供货企业异常变动实时监控");
            //5.出口商品异常变动实时监控
            sTime = getStartTimeDebug();
            ckspList = tsgzMapper.collectChDCksp(swjgDm);
            calExecTimeDebug(sTime,true,"出口商品异常变动实时监控");
        }else {
            //2.敏感商品实时监控
            sTime = getStartTimeDebug();
            mgspList = tsgzHistoryMapper.collectChDMgsp(swjgDm,lastDay);
            calExecTimeDebug(sTime,true,"敏感商品实时监控");
            //3.异常增长实时监控
            sTime = getStartTimeDebug();
            yczzList = tsgzHistoryMapper.collectChDYczz(swjgDm,lastDay);
            calExecTimeDebug(sTime,true,"异常增长实时监控");
            //4.供货企业异常变动实时监控
            sTime = getStartTimeDebug();
            ghqyList = tsgzHistoryMapper.collectChDGhqy(swjgDm,lastDay);
            calExecTimeDebug(sTime,true,"供货企业异常变动实时监控");
            //5.出口商品异常变动实时监控
            sTime = getStartTimeDebug();
            ckspList = tsgzHistoryMapper.collectChDCksp(swjgDm,lastDay);
            calExecTimeDebug(sTime,true,"出口商品异常变动实时监控");
        }
        info.setMgspList(mgspList);
        info.setYczzList(yczzList);
        info.setGhqyList(ghqyList);
        info.setCkspList(ckspList);
        //结果转json
        result = GsonUtils.getDefaultGson().toJson(info);
        TsgzDataModel model = getModel(swjgDm, AREA_D,
                SCREEN_LEVEL_SECOND, result,
                "子屏-风险管理",0);
        //保存数据信息
        saveData(model);
    }

    /**
     * 收集数据“子屏-一号开放工程”
     * @param swjgDm
     * @param frequency
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    @Override
    public void collectChildF(String swjgDm, String frequency) {
        Boolean successFlag = false;
        long startTime = getStartTime();
        CollectChFInfo info = new CollectChFInfo();
        Map<Integer,List<CollectFSwInfo>> swMap = new HashMap<>();
        info.setSwMap(swMap);
        //区县标记
        Boolean countryFlag = getCountryFlag(swjgDm);
        try {
            String result = null;
            List wzfSw,kjds6Sw,kjds7Sw,kjds8Sw,kjds8SwSdqy,fwmySw,
                    ljtsSw,gcsbSw,sdqSw,sccgSw,escSw,xnySw,ldzSw,tynSw,qygSw;

            List<TsgzSecFKjdsVO> kjds918List;
            List<TsgzSecFKjdsVO> zero9810List = new ArrayList<>();
            long sTime = 0;
            if (!countryFlag){
                //地市标记
                Boolean cityFlag = swjgDm.equals(PROVINCE_SWJG_DM) ? false : true;
                List<CollectFSwInfo> zeroList = new ArrayList<>();
                //省市，按照下属税局统计
                if (tsgzYear == 0){
                    //1.查询外综服信息
                    sTime = getStartTimeDebug();
                    wzfSw = tsgzMapper.collectFWzfSw(swjgDm,cityFlag);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询外综服信息");
                    //2.跨境电商（9610）
                    sTime = getStartTimeDebug();
                    kjds6Sw = tsgzMapper.collectFKjd6sSw(swjgDm,cityFlag);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询跨境电商（9610）");
                    //3.跨境电商（9710）
                    sTime = getStartTimeDebug();
                    kjds7Sw = tsgzMapper.collectFKjd7sSw(swjgDm,cityFlag);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询跨境电商（9710）");
                    //4.跨境电商（9810）
                    sTime = getStartTimeDebug();
                    kjds8Sw = tsgzMapper.collectKjds9180Sw(swjgDm, null,cityFlag);
                    kjds918List = tsgzMapper.collectKjds9180Sw(swjgDm, null,cityFlag);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询跨境电商（9810）");

                    //14.跨境电商（9810）试点 (取消试点企业 2025.07.15)
//                   sTime = getStartTimeDebug();
//                   kjds8SwSdqy = tsgzMapper.collectFKjd8sSw(swjgDm,cityFlag,true);
//                   calExecTimeDebug(sTime,true,"按照下属税局，查询跨境电商（9810）试点企业");
                    //5.服务贸易
                    sTime = getStartTimeDebug();
                    fwmySw = tsgzMapper.collectFFwmySw(swjgDm,cityFlag);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询服务贸易");
                    //6.离境退税
                    sTime = getStartTimeDebug();
                    ljtsSw = tsgzMapper.collectFLjtsSw(swjgDm,cityFlag);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询离境退税");
                    //7.国产设备
                    sTime = getStartTimeDebug();
                    gcsbSw = tsgzMapper.collectFGcsbSw(swjgDm,cityFlag);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询国产设备");
                    //8.水电气退税
                    sTime = getStartTimeDebug();
                    sdqSw = tsgzMapper.collectFSdqSw(swjgDm,cityFlag);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询水电气退税");
                    //9.市场采购（免税）
                    sTime = getStartTimeDebug();
                    //sccgSw = tsgzMapper.collectFSccgSw(swjgDm,cityFlag);
                    sccgSw = tsgzMapper.collectFSccgSwV2(swjgDm,null);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询市场采购（免税）");
                    //10.二手车出口
                    sTime = getStartTimeDebug();
                    escSw = tsgzMapper.collectFEscSw(swjgDm,cityFlag);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询二手车出口");
                    //11.新能源汽车
                    sTime = getStartTimeDebug();
                    xnySw = tsgzMapper.collectFXnySw(swjgDm,cityFlag);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询新能源汽车");
                    //12.锂电子蓄电池
                    sTime = getStartTimeDebug();
                    ldzSw = tsgzMapper.collectFLdzSw(swjgDm,cityFlag);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询锂电子蓄电池");
                    //13.太阳能电池
                    sTime = getStartTimeDebug();
                    tynSw = tsgzMapper.collectFTynSw(swjgDm,cityFlag);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询太阳能电池");
                    //14.启运港
                    sTime = getStartTimeDebug();
                    qygSw = tsgzMapper.collectFQygSw(swjgDm,cityFlag);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询启运港");
                }else {
                    //1.查询外综服信息
                    sTime = getStartTimeDebug();
                    wzfSw = tsgzHistoryMapper.collectFWzfSw(swjgDm,cityFlag,lastDay);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询外综服信息");
                    //2.跨境电商（9610）
                    sTime = getStartTimeDebug();
                    kjds6Sw = tsgzHistoryMapper.collectFKjd6sSw(swjgDm,cityFlag,lastDay);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询跨境电商（9610）");
                    //3.跨境电商（9710）
                    sTime = getStartTimeDebug();
                    kjds7Sw = tsgzHistoryMapper.collectFKjd7sSw(swjgDm,cityFlag,lastDay);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询跨境电商（9710）");
                    //4.跨境电商（9810）
                    sTime = getStartTimeDebug();
                    kjds8Sw = tsgzMapper.collectKjds9180Sw(swjgDm,lastDay,cityFlag);
                    kjds918List = tsgzMapper.collectKjds9180Sw(swjgDm,lastDay,cityFlag);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询跨境电商（9810）");
                    //14.跨境电商（9810）
                    //sTime = getStartTimeDebug();
                    //kjds8SwSdqy = tsgzHistoryMapper.collectFKjd8sSw(swjgDm,cityFlag,lastDay,true);
                    //calExecTimeDebug(sTime,true,"按照下属税局，查询跨境电商（9810）试点企业");
                    //5.服务贸易
                    sTime = getStartTimeDebug();
                    fwmySw = tsgzHistoryMapper.collectFFwmySw(swjgDm,cityFlag,lastDay);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询服务贸易");
                    //6.离境退税
                    sTime = getStartTimeDebug();
                    ljtsSw = tsgzHistoryMapper.collectFLjtsSw(swjgDm,cityFlag,lastDay);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询离境退税");
                    //7.国产设备
                    sTime = getStartTimeDebug();
                    gcsbSw = tsgzHistoryMapper.collectFGcsbSw(swjgDm,cityFlag,lastDay);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询国产设备");
                    //8.水电气退税
                    sTime = getStartTimeDebug();
                    sdqSw = tsgzHistoryMapper.collectFSdqSw(swjgDm,cityFlag,lastDay);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询水电气退税");
                    //9.市场采购（免税）
                    sTime = getStartTimeDebug();
                    //sccgSw = tsgzHistoryMapper.collectFSccgSw(swjgDm,cityFlag,lastDay);
                    sccgSw = tsgzMapper.collectFSccgSwV2(swjgDm,lastDay);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询市场采购（免税）");
                    //10.二手车出口
                    sTime = getStartTimeDebug();
                    escSw = tsgzHistoryMapper.collectFEscSw(swjgDm,cityFlag,lastDay);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询二手车出口");
                    //11.新能源汽车
                    sTime = getStartTimeDebug();
                    xnySw = tsgzHistoryMapper.collectFXnySw(swjgDm,cityFlag,lastDay);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询新能源汽车");
                    //12.锂电子蓄电池
                    sTime = getStartTimeDebug();
                    ldzSw = tsgzHistoryMapper.collectFLdzSw(swjgDm,cityFlag,lastDay);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询锂电子蓄电池");
                    //13.太阳能电池
                    sTime = getStartTimeDebug();
                    tynSw = tsgzHistoryMapper.collectFTynSw(swjgDm,cityFlag,lastDay);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询太阳能电池");
                    //14.启运港
                    sTime = getStartTimeDebug();
                    qygSw = tsgzHistoryMapper.collectFQygSw(swjgDm,cityFlag,lastDay);
                    calExecTimeDebug(sTime,true,"按照下属税局，查询启运港");
                }
                swMap.put(YWLX_WZF,Optional.ofNullable(wzfSw).orElse(zeroList));
                swMap.put(YWLX_KJDS6,Optional.ofNullable(kjds6Sw).orElse(zeroList));
                swMap.put(YWLX_KJDS7,Optional.ofNullable(kjds7Sw).orElse(zeroList));
                swMap.put(YWLX_KJDS8,Optional.ofNullable(kjds8Sw).orElse(zeroList));
                //swMap.put(YWLX_KJDS8_SDQY,Optional.ofNullable(kjds8SwSdqy).orElse(zeroList));
                swMap.put(YWLX_FWMY,Optional.ofNullable(fwmySw).orElse(zeroList));
                swMap.put(YWLX_LJTS,Optional.ofNullable(ljtsSw).orElse(zeroList));
                swMap.put(YWLX_GCSB,Optional.ofNullable(gcsbSw).orElse(zeroList));
                swMap.put(YWLX_SDQ,Optional.ofNullable(sdqSw).orElse(zeroList));
                swMap.put(YWLX_SCCG,Optional.ofNullable(sccgSw).orElse(zeroList));
                swMap.put(YWLX_ESC,Optional.ofNullable(escSw).orElse(zeroList));
                swMap.put(YWLX_XNY,Optional.ofNullable(xnySw).orElse(zeroList));
                swMap.put(YWLX_LDZ,Optional.ofNullable(ldzSw).orElse(zeroList));
                swMap.put(YWLX_TYN,Optional.ofNullable(tynSw).orElse(zeroList));
                swMap.put(YWLX_QYG,Optional.ofNullable(qygSw).orElse(zeroList));
            }else{
                if (tsgzYear == 0){
                    kjds918List = tsgzMapper.collectKjds9180Qy(swjgDm,null);
                }else {
                    kjds918List = tsgzMapper.collectKjds9180Qy(swjgDm,lastDay);
                }
            }
            //YWLX_KJDS8 独立查询返回字段
            info.setSwList(Optional.ofNullable(kjds918List).orElse(zero9810List));

            //省局税务机关收集所有的下属企业信息
            if (swjgDm.equals(PROVINCE_SWJG_DM)){
                List<CollectFQyInfo> wzfQy;
                List<CollectFQyInfo> kjds6Qy;
                List<CollectFQyInfo> kjds7Qy;
                List<CollectFQyInfo> kjds8Qy;
                List<CollectFQyInfo> kjds8QySdqy;
                List<CollectFQyInfo> fwmyQy;
                List<CollectFQyInfo> gcsbQy;
                List<CollectFQyInfo> sdqQy;
                List<CollectFQyInfo> escQy;
                List<CollectFQyInfo> xnyQy;
                List<CollectFQyInfo> ldzQy;
                List<CollectFQyInfo> tynQy;
                List<CollectFQyInfo> qygQy;
                List<CollectFQyInfo> sccgQy;
                //按照下属企业统计
                if (tsgzYear == 0){
                    //1.查询外综服信息
                    sTime = getStartTimeDebug();
                    wzfQy = tsgzMapper.collectFWzfQy(swjgDm);
                    calExecTimeDebug(sTime,true,"按下属企业，查询外综服信息");
                    //2.跨境电商（9610）
                    sTime = getStartTimeDebug();
                    kjds6Qy = tsgzMapper.collectFKjd6sQy(swjgDm);
                    calExecTimeDebug(sTime,true,"按下属企业，查询跨境电商（9610）");
                    //3.跨境电商（9710）
                    sTime = getStartTimeDebug();
                    kjds7Qy = tsgzMapper.collectFKjd7sQy(swjgDm);
                    calExecTimeDebug(sTime,true,"按下属企业，查询跨境电商（9710）");
                    //4.跨境电商（9810）
                    sTime = getStartTimeDebug();
                    //kjds8Qy = tsgzMapper.collectFKjd8sQy(swjgDm,false);
                    calExecTimeDebug(sTime,true,"按下属企业，查询跨境电商（9810）");
                    //14.跨境电商（9810）
                    sTime = getStartTimeDebug();
                    kjds8QySdqy = tsgzMapper.collectFKjd8sQy(swjgDm,true);
                    calExecTimeDebug(sTime,true,"按下属企业，查询跨境电商（9810）试点企业");
                    //5.服务贸易
                    sTime = getStartTimeDebug();
                    fwmyQy = tsgzMapper.collectFFwmyQy(swjgDm);
                    calExecTimeDebug(sTime,true,"按下属企业，查询服务贸易");
                    //6.离境退税
                    //ljtsQy = tsgzMapper.collectFLjtsQy(swjgDm);
                    //7.国产设备
                    sTime = getStartTimeDebug();
                    gcsbQy = tsgzMapper.collectFGcsbQy(swjgDm);
                    calExecTimeDebug(sTime,true,"按下属企业，查询国产设备");
                    //8.水电气退税
                    sTime = getStartTimeDebug();
                    sdqQy = tsgzMapper.collectFSdqQy(swjgDm);
                    calExecTimeDebug(sTime,true,"按下属企业，查询水电气退税");
                    //9.市场采购（免税）
                    sccgQy = tsgzMapper.collectFSccgQy(swjgDm,null);
                    //10.二手车出口
                    sTime = getStartTimeDebug();
                    escQy = tsgzMapper.collectFEscQy(swjgDm);
                    calExecTimeDebug(sTime,true,"按下属企业，查询二手车出口");
                    //11.新能源
                    sTime = getStartTimeDebug();
                    xnyQy = tsgzMapper.collectFXnyQy(swjgDm);
                    calExecTimeDebug(sTime,true,"按下属企业，查询新能源");
                    //12.锂电子蓄电池
                    sTime = getStartTimeDebug();
                    ldzQy = tsgzMapper.collectFLdzQy(swjgDm);
                    calExecTimeDebug(sTime,true,"按下属企业，查询锂电子蓄电池");
                    //13.太阳能电池
                    sTime = getStartTimeDebug();
                    tynQy = tsgzMapper.collectFTynQy(swjgDm);
                    calExecTimeDebug(sTime,true,"按下属企业，查询太阳能电池");
                    //14.启运港
                    sTime = getStartTimeDebug();
                    qygQy = tsgzMapper.collectFQygQy(swjgDm);
                    calExecTimeDebug(sTime,true,"按下属企业，查询启运港");
                }else {
                    //1.查询外综服信息
                    sTime = getStartTimeDebug();
                    wzfQy = tsgzHistoryMapper.collectFWzfQy(swjgDm,lastDay);
                    calExecTimeDebug(sTime,true,"按下属企业，查询外综服信息");
                    //2.跨境电商（9610）
                    sTime = getStartTimeDebug();
                    kjds6Qy = tsgzHistoryMapper.collectFKjd6sQy(swjgDm,lastDay);
                    calExecTimeDebug(sTime,true,"按下属企业，查询跨境电商（9610）");
                    //3.跨境电商（9710）
                    sTime = getStartTimeDebug();
                    kjds7Qy = tsgzHistoryMapper.collectFKjd7sQy(swjgDm,lastDay);
                    calExecTimeDebug(sTime,true,"按下属企业，查询跨境电商（9710）");
                    //4.跨境电商（9810）
                    sTime = getStartTimeDebug();
                    kjds8Qy = tsgzHistoryMapper.collectFKjd8sQy(swjgDm,lastDay,false);
                    calExecTimeDebug(sTime,true,"按下属企业，查询跨境电商（9810）");
                    //14.跨境电商（9810）
                    sTime = getStartTimeDebug();
                    kjds8QySdqy = tsgzHistoryMapper.collectFKjd8sQy(swjgDm,lastDay,true);
                    calExecTimeDebug(sTime,true,"按下属企业，查询跨境电商（9810）试点企业");
                    //5.服务贸易
                    sTime = getStartTimeDebug();
                    fwmyQy = tsgzHistoryMapper.collectFFwmyQy(swjgDm,lastDay);
                    calExecTimeDebug(sTime,true,"按下属企业，查询服务贸易");
                    //6.离境退税
                    //ljtsQy = tsgzHistoryMapper.collectFLjtsQy(swjgDm,lastDay);
                    //7.国产设备
                    sTime = getStartTimeDebug();
                    gcsbQy = tsgzHistoryMapper.collectFGcsbQy(swjgDm,lastDay);
                    calExecTimeDebug(sTime,true,"按下属企业，查询国产设备");
                    //8.水电气退税
                    sTime = getStartTimeDebug();
                    sdqQy = tsgzHistoryMapper.collectFSdqQy(swjgDm,lastDay);
                    calExecTimeDebug(sTime,true,"按下属企业，查询水电气退税");
                    //9.市场采购（免税）
                    sccgQy = tsgzMapper.collectFSccgQy(swjgDm,lastDay);
                    //10.二手车出口
                    sTime = getStartTimeDebug();
                    escQy = tsgzHistoryMapper.collectFEscQy(swjgDm,lastDay);
                    calExecTimeDebug(sTime,true,"按下属企业，查询二手车出口");
                    //11.新能源
                    sTime = getStartTimeDebug();
                    xnyQy = tsgzHistoryMapper.collectFXnyQy(swjgDm,lastDay);
                    calExecTimeDebug(sTime,true,"按下属企业，查询新能源");
                    //12.锂电子蓄电池
                    sTime = getStartTimeDebug();
                    ldzQy = tsgzHistoryMapper.collectFLdzQy(swjgDm,lastDay);
                    calExecTimeDebug(sTime,true,"按下属企业，查询锂电子蓄电池");
                    //13.太阳能电池
                    sTime = getStartTimeDebug();
                    tynQy = tsgzHistoryMapper.collectFTynQy(swjgDm,lastDay);
                    calExecTimeDebug(sTime,true,"按下属企业，查询太阳能电池");
                    //14.启运港
                    sTime = getStartTimeDebug();
                    qygQy = tsgzHistoryMapper.collectFQygQy(swjgDm,lastDay);
                    calExecTimeDebug(sTime,true,"按下属企业，查询启运港");
                }
                saveFQyData(swjgDm,wzfQy,YWLX_WZF,YWLX_WZF_ZW);
                saveFQyData(swjgDm,kjds6Qy,YWLX_KJDS6,YWLX_KJDS6_ZW);
                saveFQyData(swjgDm,kjds7Qy,YWLX_KJDS7,YWLX_KJDS7_ZW);
                //saveFQyData(swjgDm,kjds8Qy,YWLX_KJDS8,YWLX_KJDS8_ZW);
                saveFQyData(swjgDm,kjds8QySdqy,YWLX_KJDS8_SDQY,YWLX_KJDS8_ZW_SDQY);
                saveFQyData(swjgDm,fwmyQy,YWLX_FWMY,YWLX_FWMY_ZW);
                //saveFQyData(swjgDm,ljtsQy,YWLX_LJTS,YWLX_LJTS_ZW);
                saveFQyData(swjgDm,gcsbQy,YWLX_GCSB,YWLX_GCSB_ZW);
                saveFQyData(swjgDm,sdqQy,YWLX_SDQ,YWLX_SDQ_ZW);
                saveFQyData(swjgDm,sccgQy,YWLX_SCCG,YWLX_SCCG_ZW);
                saveFQyData(swjgDm,escQy,YWLX_ESC,YWLX_ESC_ZW);
                saveFQyData(swjgDm,xnyQy,YWLX_XNY,YWLX_XNY_ZW);
                saveFQyData(swjgDm,ldzQy,YWLX_LDZ,YWLX_LDZ_ZW);
                saveFQyData(swjgDm,tynQy,YWLX_TYN,YWLX_TYN_ZW);
                saveFQyData(swjgDm,qygQy,YWLX_QYG,YWLX_QYG_ZW);
            }
            //结果转json
            result = GsonUtils.getDefaultGson().toJson(info);
            TsgzDataModel model = getModel(swjgDm, AREA_F,
                    SCREEN_LEVEL_SECOND, result,
                    "子屏-一号开放工程",0);
            //保存数据信息
            saveData(model);
            successFlag = true;
        } catch (Exception e) {
            logger.error("swjgDm={}收集数据“子屏-一号开放工程【{}】”出错：{}",
                    swjgDm, TSGZ_SCHEDULE_MAP.get(frequency), e);
        }finally {
            calExecTime(startTime,successFlag,swjgDm + "收集数据“子屏-一号开放工程“");
        }
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.JDGL)
    public List<TaxRefundRankVO> queryTaxRefundRankSc(String qxdm) {
        return tsgzMapper.selectTaxRefundRank(qxdm,"1");
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.JDGL)
    public List<TaxRefundRankVO> queryTaxRefundRankWm(String qxdm) {
        return tsgzMapper.selectTaxRefundRank(qxdm,"2");
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    public List<TsgzSecAQyckSbVO> queryQyckSbList(String qxdm,int size) {
        List<TsgzSecAQyckSbVO> list = tsgzDataModelMapper.getQyckSbList(qxdm, size);
        if (CollectionUtils.isEmpty(list)) {
            return list;
        }
        // 批量查询DISPSX
        MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JDGL);
        List<SwjgDispsxVO> dispsxList = tsgzDataModelMapper.getDispsxMapBySwjgDms(qxdm);
        Map<String, String> dispsxMap = dispsxList.stream().collect(Collectors.toMap(SwjgDispsxVO::getSwjgDm, SwjgDispsxVO::getDispsx, (v1, v2) -> v1));

        // 内存中匹配填充area
        for (TsgzSecAQyckSbVO vo : list) {
            String dispsx = dispsxMap.get(vo.getTsswjgDm1());
            vo.setArea(dispsx);
        }
        return list;
    }

    /**
     * 保存一号开放工程企业信息
     * @param swjgDm
     * @param list
     * @param tableSeq
     */
    private void saveFQyData(String swjgDm,List<CollectFQyInfo> list,int tableSeq,String ywlx){
        if (null == list){
            list = new ArrayList<>();
        }
        String result = GsonUtils.getDefaultGson().toJson(list);
        TsgzDataModel model = getModel(swjgDm, AREA_F,
                SCREEN_LEVEL_SECOND, result,
                "子屏-一号开放工程-" + ywlx,tableSeq);
        saveData(model);

    }

    /**
     * 处理数据“子屏-内控管理”集合
     *
     * @param num
     * @param map
     */
    private void handleChildEList(Integer num,Integer wcNum,
                                  Integer zgNum,Integer wwcNum,Integer xh,
                                  Map<Integer,CollectChEZbInfo> map) {
        CollectChEZbInfo info = new CollectChEZbInfo();
        info.setWcNum(Optional.ofNullable(wcNum).orElse(0));
        info.setZgNum(Optional.ofNullable(zgNum).orElse(0));
        info.setWwcNum(Optional.ofNullable(wwcNum).orElse(0));
        info.setTotalNum(Optional.ofNullable(num).orElse(0));
        map.put(xh,info);
    }

    private String getJsonStr(Object obj) {
        if (null == obj) {
            return null;
        }
        if (obj instanceof Collection) {
            if (CollectionUtils.isEmpty((Collection) obj)) {
                return null;
            }
        }
        return GsonUtils.getDefaultGson().toJson(obj);
    }

    /**
     * 获取区县标记
     *
     * @param swjgDm
     * @return
     */
    @Override
    public Boolean getCountryFlag(String swjgDm) {
        //区县标记
        Boolean countryFlag = false;
        if (!PROVINCE_CITY.contains(swjgDm)) {
            countryFlag = true;
        }
        return countryFlag;
    }

    private TsgzDataModel getModel(String swjgDm, String area,
                                   String screenLevel, String content,
                                   String remark,int tableSeq) {
        TsgzDataModel model = new TsgzDataModel();
        model.setSwjgDm(swjgDm);
        model.setArea(area);
        model.setScreenLevel(screenLevel);
        model.setTableSeq(tableSeq);
        model.setContent(content);
        model.setUptime(new Date());
        model.setRemark(remark);
        return model;
    }

    /**
     * 获取待抽取数据的税务机关代码集合
     *
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JDGL)
    public List<String> swjgDmCollect() {
        //待抽取数据的税务机关代码集合
        List<String> swjgDmList = new ArrayList<>();
        //是否开启抽取指定的税务机关代码开关
        String openFlag = appProperties.getTsgzOpenDirectSwjg();
        //如果开启，则从配置中读取税务机关代码
        if (YES.equals(openFlag)) {
            String swjgDmStr = appProperties.getTsgzOpenSwjgDmSet();
            if (StringUtils.isBlank(swjgDmStr)) {
                logger.error("未配置抽取指定的税务机关代码集合。");
            } else {
                swjgDmList = Arrays.asList(swjgDmStr.split(","));
            }
        } else {
            //如果未开启，则从数据库中读取
            List<CollectSwjgInfo> list = tsgzMapper.getAllSwjgDm();
            swjgDmList = list.stream().map(CollectSwjgInfo::getSwjgDm)
                    .collect(Collectors.toList());
        }
        return swjgDmList;
    }

    /**
     * 查询首页-出口退（免）税情况
     *
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<TsgzFirstAVO> firstA(TsgzDTO dto) {
        List<TsgzFirstAVO> list = new ArrayList<>();
        //处理入参信息
        handleDto(dto, AREA_A, SCREEN_LEVEL_FIRST);
        //区县标志
        Boolean countryFlag = getCountryFlag(dto.getSwjgDm());
        try {
            //查询中间表信息
            String data = getTsgzData(dto);
            if (null == data) {
                return list;
            }
            //json格式转对象
            CollectAInfo info = GsonUtils.getDefaultGson().fromJson(data, CollectAInfo.class);
            if (countryFlag) {
                if (!CollectionUtils.isEmpty(info.getQyList())) {
                    list = info.getQyList().stream().map(obj -> {
                        TsgzFirstAVO vo = new TsgzFirstAVO();
                        vo.setAreaOrMc(obj.getAreaOrMc());
                        vo.setTmse(calTmse(obj.getBntse(), obj.getBnmde(), obj.getBnfne()));
                        BigDecimal snTmse = calTmse(obj.getSntse(), obj.getSnmde(), obj.getSnfne());
                        vo.setTmseTb(calTb(vo.getTmse(), snTmse));
                        return vo;
                    }).collect(Collectors.toList());
                }
            } else {
                if (!CollectionUtils.isEmpty(info.getSwList())) {
                    list = info.getSwList().stream().map(obj -> {
                        TsgzFirstAVO vo = new TsgzFirstAVO();
                        vo.setAreaOrMc(obj.getAreaOrMc());
                        vo.setTmse(calTmse(obj.getBntse(), obj.getBnmde(), obj.getBnfne()));
                        BigDecimal snTmse = calTmse(obj.getSntse(), obj.getSnmde(), obj.getSnfne());
                        vo.setTmseTb(calTb(vo.getTmse(), snTmse));
                        vo.setTsjhlv(calTsjhlv(obj.getBntse(), obj.getBnfne(), obj.getTsjh()));
                        return vo;
                    }).collect(Collectors.toList());
                }
            }
            if (!CollectionUtils.isEmpty(list)){
                list = list.stream().sorted(Comparator
                                .comparing(TsgzFirstAVO::getTmse).reversed())
                        .collect(Collectors.toList());
            }
        } catch (Exception e) {
            logger.error("查询首页-出口退（免）税情况出错：", e);
            throw new BusinessException("查询首页-出口退（免）税情况出错");
        }
        return list;
    }

    private BigDecimal calTsjhlv(BigDecimal bntse, BigDecimal bnfne, BigDecimal tsjh) {

        if(tsjh==null || tsjh.compareTo(BigDecimal.ZERO)==0){
            return BigDecimal.ZERO;
        }else {
            bntse = Optional.ofNullable(bntse).orElse(new BigDecimal(0));
            bnfne = Optional.ofNullable(bnfne).orElse(new BigDecimal(0));

            return bntse.subtract(bnfne).
                    divide(tsjh, 4, RoundingMode.HALF_UP)
                    .multiply(HUNDRED);
        }
    }

    /**
     * 查询首页-绩效管理
     *
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public TsgzFirstBVO firstB(TsgzDTO dto) {
        TsgzFirstBVO vo = new TsgzFirstBVO();
        //处理入参信息
        handleDto(dto, AREA_B, SCREEN_LEVEL_FIRST);
        //区县标志
        Boolean countryFlag = getCountryFlag(dto.getSwjgDm());
        try {
            //查询绩效管理信息
            CollectBInfo info = queryB(dto);
            if (info == null){
                info = new CollectBInfo();
            }
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
            //获取swjgDm与area的对应关系
            Map<String, String> map = getAreaMap();
            //查询平均办理天数信息
            //查询中间表信息
            String data = getTsgzData(dto);
            if (null != data) {
                //json格式转对象
                CollectBInfo info1 = GsonUtils.getDefaultGson().fromJson(data, CollectBInfo.class);
                //info.setZpPjblTsInfo(info1.getZpPjblTsInfo());
                info.setPjblTsInfo(info1.getPjblTsInfo());
            }
            //处理（一、二类）平均办理天数
            if (null != info.getPjblTsInfo()) {
                vo.setAllDay(info.getPjblTsInfo().getAllDay());
                vo.setAbDay(info.getPjblTsInfo().getAbDay());
                vo.setXblDay(info.getPjblTsInfo().getXblDay());
            }
            //处理 即将逾期业务和即将逾期函调
            if (countryFlag) {
                //区县
                //即将逾期业务
                if (!CollectionUtils.isEmpty(info.getQyYwList())) {
                    List<TsgzFirstBQy> qyYwList = info.getQyYwList().stream()
                            .map(obj -> {
                                TsgzFirstBQy item = new TsgzFirstBQy();
                                item.setNsrmc(obj.getNsrmc());
                                item.setJzsj(obj.getKhjzsj());
                                return item;
                            }).collect(Collectors.toList());
                    vo.setQyYwList(qyYwList);
                    vo.setJjyqYw(qyYwList.size());
                }
                //即将逾期函调
                if (!CollectionUtils.isEmpty(info.getQyHdList())) {
                    List<TsgzFirstBQy> qyHdList = info.getQyHdList().stream()
                            .map(obj -> {
                                TsgzFirstBQy item = new TsgzFirstBQy();
                                item.setNsrmc(obj.getNsrmc());
                                item.setJzsj(obj.getFuhjzrq());
                                return item;
                            }).collect(Collectors.toList());
                    vo.setQyHdList(qyHdList);
                    vo.setJjyqHd(qyHdList.size());
                }
            } else {
                //省市
                //即将逾期业务
                if (!CollectionUtils.isEmpty(info.getSwYwList())) {
                    List<TsgzFirstBSw> swYwList = info.getSwYwList().stream()
                            .map(obj -> {
                                TsgzFirstBSw item = new TsgzFirstBSw();
                                item.setArea(map.get(obj.getSwjgDm()));
                                item.setJjyqnum(obj.getJjyqnum());
                                return item;
                            }).filter(obj -> !StringUtils.isEmpty(obj.getArea()))
                            .collect(Collectors.toList());
                    vo.setSwYwList(swYwList);
                    vo.setJjyqYw(swYwList.stream().collect(
                            Collectors.summingInt(obj -> Optional
                                    .ofNullable(obj.getJjyqnum()).orElse(0))));
                }
                //即将逾期函调
                if (!CollectionUtils.isEmpty(info.getSwHdList())) {
                    List<TsgzFirstBSw> swHdList = info.getSwHdList().stream()
                            .map(obj -> {
                                TsgzFirstBSw item = new TsgzFirstBSw();
                                item.setArea(map.get(obj.getSwjgDm()));
                                item.setJjyqnum(obj.getJjyqnum());
                                return item;
                            }).filter(obj -> !StringUtils.isEmpty(obj.getArea()))
                            .collect(Collectors.toList());
                    vo.setSwHdList(swHdList);
                    vo.setJjyqHd(swHdList.stream().collect(
                            Collectors.summingInt(obj -> Optional
                                    .ofNullable(obj.getJjyqnum()).orElse(0))));
                }
            }
        } catch (Exception e) {
            logger.error("查询首页-绩效管理出错：", e);
            throw new BusinessException("查询首页-绩效管理出错");
        }
        return vo;
    }

    /**
     * 查询首页-地图
     *
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public TsgzFirstCVO firstC(TsgzDTO dto) {
        TsgzFirstCVO vo = new TsgzFirstCVO();
        //处理入参信息
        handleDto(dto, AREA_A, SCREEN_LEVEL_FIRST);
        //区县标记
        Boolean countryFlag = getCountryFlag(dto.getSwjgDm());
        String swjgDm = dto.getSwjgDm();
        try {
            if (countryFlag){
                //查询上级税局机关的数据
                dto.setSwjgDm(tsgzMapper.getPSwjgDm(dto.getSwjgDm()));
            }
            //查询中间表信息
            String data = getTsgzData(dto);
            if (null == data) {
                return vo;
            }
            //json格式转对象
            CollectAInfo info = GsonUtils.getDefaultGson().fromJson(data, CollectAInfo.class);
            if (countryFlag){
                List<CollectASwInfo> infoList = info.getSwList().stream().filter(obj ->
                        obj.getSwjgDm().equals(swjgDm)).collect(Collectors.toList());
                info.setSwList(infoList);
            }
            if (!CollectionUtils.isEmpty(info.getSwList())) {
                List<TsgzFirstCInfo> list = info.getSwList().stream().map(obj -> {
                    TsgzFirstCInfo item = new TsgzFirstCInfo();
                    item.setBahs(obj.getBahs());
                    item.setSbhs(obj.getSbhs());
                    item.setTse(calTmse(obj.getBntse(), null, obj.getBnfne()));
                    item.setDke(obj.getBnmde());
                    item.setTmse(calTmse(obj.getBntse(), obj.getBnmde(), obj.getBnfne()));
                    item.setSwjgDm(obj.getSwjgDm());
                    BigDecimal snTse = calTmse(obj.getSntse(), null, obj.getSnfne());
                    item.setTseTb(calTb(item.getTse(), snTse));
                    item.setDkeTb(calTb(obj.getBnmde(), obj.getSnmde()));
                    item.setJhsys(calJhsys(obj.getTsjh(), obj.getBntse(), obj.getBnfne()));
                    return item;
                }).collect(Collectors.toList());
                vo.setInfoList(list);
                //计算汇总：备案户数、申报户数、退免税额
                for (TsgzFirstCInfo item : list) {
                    vo.setBahs(vo.getBahs() + Optional.ofNullable(item.getBahs()).orElse(0));
                    vo.setSbhs(vo.getSbhs() + Optional.ofNullable(item.getSbhs()).orElse(0));
                    vo.setTmse(vo.getTmse().add(Optional.ofNullable(item.getTmse()).orElse(BigDecimal.ZERO)));
                    vo.setJhsys(vo.getJhsys().add(Optional.ofNullable(item.getJhsys()).orElse(BigDecimal.ZERO)));
                }
            }
        } catch (Exception e) {
            logger.error("查询首页-地图信息出错：", e);
            throw new BusinessException("查询首页-地图信息出错");
        }
        return vo;
    }

    private BigDecimal calJhsys(BigDecimal tsjh, BigDecimal bntse, BigDecimal bnfne) {
        tsjh = Optional.ofNullable(tsjh).orElse(new BigDecimal(0));
        bntse = Optional.ofNullable(bntse).orElse(new BigDecimal(0));
        bnfne = Optional.ofNullable(bnfne).orElse(new BigDecimal(0));
        return tsjh.subtract(bntse).add(bnfne);
    }


    /**
     * 查询首页-风险管理信息
     *
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public CollectDInfo firstD(TsgzDTO dto) {
        CollectDInfo vo = null;
        //处理入参信息
        handleDto(dto, AREA_D, SCREEN_LEVEL_FIRST);
        try {
            //查询中间表信息
            String data = getTsgzData(dto);
            if (null != data) {
                //json格式转对象
                vo = GsonUtils.getDefaultGson().fromJson(data, CollectDInfo.class);
            }
        } catch (Exception e) {
            logger.error("查询首页-风险管理信息出错：", e);
            throw new BusinessException("查询首页-风险管理信息出错");
        }
        return vo;
    }

    /**
     * 查询首页-内控管理信息
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<TsgzFirstEVO> firstE(TsgzDTO dto) {
        List<TsgzFirstEVO> list = null;
        try {
            list = tsgzMapper.queryNk(dto.getSwjgDm(),dto.getDataDate());
            NkglStatisticDTO nkglDto = new NkglStatisticDTO();
            nkglDto.setSwjgDmPre(new ArrayList<String>(){{add(TlUtils.getPreSwjgdm(dto.getSwjgDm()));}});
            nkglDto.setStartDate(dto.getDataDate() + "-01-01");
            nkglDto.setEndDate(dto.getDataDate() + "-12-31");
            //事前明细
            List<NkglMxInfo> sqList = nkglMapper.sqMxQuery(nkglDto);
            //事中明细
            List<NkglMxInfo> szList = nkglMapper.szMxQuery(nkglDto);
            Map<String, Integer> sqMap = getNkNumByLb(sqList);
            Map<String, Integer> szMap = getNkNumByLb(szList);
            for (TsgzFirstEVO item : list){
                if (item.getNkzblb().equals(NK_ZHGL)){
                    item.setSqNum(sqMap.get(NK_ZHGL));
                    item.setSzNum(szMap.get(NK_ZHGL));
                }else if (item.getNkzblb().equals(NK_SBGL)){
                    item.setSqNum(sqMap.get(NK_SBGL));
                    item.setSzNum(szMap.get(NK_SBGL));
                }else if (item.getNkzblb().equals(NK_HDGL)){
                    item.setSqNum(sqMap.get(NK_HDGL));
                    item.setSzNum(szMap.get(NK_HDGL));
                }else {
                    item.setSqNum(sqMap.get(NK_FXGL));
                    item.setSzNum(szMap.get(NK_FXGL));
                }
            }
        } catch (Exception e) {
            logger.error("查询首页-内控管理信息出错：", e);
            throw new BusinessException("查询首页-内控管理信息出错");
        }
        return list;
    }

    /**
     * 按指标类别计算内控数量
     * @param list
     * @return
     */
    private Map<String, Integer> getNkNumByLb(List<NkglMxInfo> list){
        Map<String, Integer> map = new HashMap<>();
        if (!CollectionUtils.isEmpty(list)){
            Map<String, List<NkglMxInfo>> lbMap = list.stream().collect(Collectors.groupingBy(NkglMxInfo::getNkzblb));
            for (Map.Entry<String, List<NkglMxInfo>> entry : lbMap.entrySet()){
                map.put(entry.getKey(),entry.getValue().size());
            }
        }
        for (String nkzblb : NKZBLB){
            if (null == map.get(nkzblb)){
                map.put(nkzblb,0);
            }
        }
        return map;
    }


    /**
     * 查询首页-一号开放工程
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<TsgzFirstFVO> firstF(TsgzDTO dto) {
        List<TsgzFirstFVO> list = new ArrayList<>();
        //处理入参信息
        handleDto(dto, AREA_F, SCREEN_LEVEL_SECOND);
        //区县标记
        Boolean countryFlag = getCountryFlag(dto.getSwjgDm());
        try {
            List<CollectFSwInfo> fwmySwList = null;
            List<CollectFSwInfo> ljtsSwList = null;
            List<CollectFSwInfo> xytSwList = null;
            List<CollectFSwInfo> tsywSwList = null;
            List<CollectFSwInfo> xgdSwList = null;
            String swjgDm = dto.getSwjgDm();
            if (countryFlag){
                //查询上级税局机关的数据
                dto.setSwjgDm(tsgzMapper.getPSwjgDm(dto.getSwjgDm()));
            }
            //查询中间表信息
            String data = getTsgzData(dto);
            if (null == data) {
                return null;
            }
            //json格式转对象
            CollectChFInfo info = GsonUtils.getDefaultGson().fromJson(data, CollectChFInfo.class);
            Map<Integer,List<CollectFSwInfo>> swMap = info.getSwMap();
            //1.服务贸易
            fwmySwList = swMap.get(YWLX_FWMY);
            //2.离境退税
            ljtsSwList = swMap.get(YWLX_LJTS);
            //3.新业态
            xytSwList = new ArrayList<>();
            //跨境电商（9610）
            xytSwList.addAll(swMap.get(YWLX_KJDS6));
            //跨境电商（9710）
            xytSwList.addAll(swMap.get(YWLX_KJDS7));
            //跨境电商（9810）
            xytSwList.addAll(swMap.get(YWLX_KJDS8));
            //外综服
            xytSwList.addAll(swMap.get(YWLX_WZF));
            //市场采购（免税）
            xytSwList.addAll(swMap.get(YWLX_SCCG));
            //4.特殊业务
            tsywSwList = new ArrayList<>();
            //国产设备
            tsywSwList.addAll(swMap.get(YWLX_GCSB));
            //水电气退税
            tsywSwList.addAll(swMap.get(YWLX_SDQ));
            //二手车出口
            tsywSwList.addAll(swMap.get(YWLX_ESC));
            //启运港
            if (!CollectionUtils.isEmpty(swMap.get(YWLX_QYG))){
                tsywSwList.addAll(swMap.get(YWLX_QYG));
            }
            //5.新光电
            xgdSwList = new ArrayList<>();
            //新能源汽车
            xgdSwList.addAll(swMap.get(YWLX_XNY));
            //锂电子蓄电池
            xgdSwList.addAll(swMap.get(YWLX_LDZ));
            //太阳能电池
            xgdSwList.addAll(swMap.get(YWLX_TYN));

            //1.服务贸易
            handleFirstF(countryFlag,fwmySwList,"服务贸易",list,swjgDm);
            //2.离境退税
            handleFirstF(countryFlag,ljtsSwList,"离境退税",list,swjgDm);
            handleFirstF(countryFlag,xytSwList,"新业态",list,swjgDm);
            handleFirstF(countryFlag,tsywSwList,"特殊业务",list,swjgDm);
            handleFirstF(countryFlag,xgdSwList,"新光电",list,swjgDm);
        } catch (Exception e) {
            logger.error("查询首页-一号开放工程信息出错：", e);
            throw new BusinessException("查询首页-一号开放工程信息出错");
        }
        return list;
    }

    /**
     * 处理一号开放工程首页信息
     * @param countryFlag
     * @param swList
     * @param list
     */
    private void handleFirstF(Boolean countryFlag,
                         List<CollectFSwInfo> swList,
                         String ywlx,
                         List<TsgzFirstFVO> list,
                         String swjgDm){
        TsgzFirstFVO vo = new TsgzFirstFVO();
        vo.setYwlx(ywlx);
        //申报户数
        Integer sbhs = 0;
        //开单数
        Integer kds = 0;
        //出口额
        BigDecimal cke = BigDecimal.ZERO;
        //退免税额
        BigDecimal tmse = BigDecimal.ZERO;
        //上年退免税额
        BigDecimal snTmse = BigDecimal.ZERO;
        if (countryFlag){
            if (!CollectionUtils.isEmpty(swList)){
                swList = swList.stream().filter(obj -> obj.getSwjgDm().equals(swjgDm)).collect(Collectors.toList());
            }
        }
        if (!CollectionUtils.isEmpty(swList)){
            for (CollectFSwInfo item : swList){
                cke = cke.add(Optional.ofNullable(item.getCke()).orElse(BigDecimal.ZERO));
                tmse = tmse.add(Optional.ofNullable(item.getTmse()).orElse(BigDecimal.ZERO));
                snTmse = snTmse.add(Optional.ofNullable(item.getSntmse()).orElse(BigDecimal.ZERO));
                sbhs = sbhs + Optional.ofNullable(item.getSbhs()).orElse(0);
                kds = kds + Optional.ofNullable(item.getKds()).orElse(0);
            }
        }
        if (ywlx.equals(YWLX_LJTS_ZW)){
            vo.setSbhs(sbhs + "/" + kds);
        }else {
            vo.setSbhs(sbhs.toString());
        }
        vo.setCke(cke);
        vo.setTmse(tmse);
        vo.setTmseTb(calTb(tmse,snTmse));
        list.add(vo);
    }

    /**
     * 查询子屏-出口退（免）税情况
     *
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public TsgzSecondAVo secondA(TsgzDTO dto) {
        TsgzSecondAVo vo = new TsgzSecondAVo();
        //处理入参信息
        handleDto(dto, AREA_A, SCREEN_LEVEL_SECOND);
        try {
            //查询中间表信息
            String data = getTsgzData(dto);
            if (null == data) {
                return vo;
            }
            //json格式转对象
            CollectChAInfo info = GsonUtils.getDefaultGson().fromJson(data, CollectChAInfo.class);
            //近三年地区退免税办理趋势
            if (!CollectionUtils.isEmpty(info.getAreaList())) {
                List<TsgzSecAArea> areaList = calYearSeason2(info.getAreaList());
                /*if (!CollectionUtils.isEmpty(areaList)){
                    areaList.forEach(obj -> {
                        if (null != obj.getTmse()){
                            //万元转亿元
                            obj.setTmse(obj.getTmse().divide(TEN_THOUSAND,0,RoundingMode.HALF_UP));
                        }
                    });
                }*/
                vo.setAreaList(areaList);
            }
            //生产企业排名
            if (!CollectionUtils.isEmpty(info.getScQyList())) {
                List<TsgzSecAQy> scQyList = info.getScQyList().stream().map(obj -> {
                    TsgzSecAQy item = new TsgzSecAQy();
                    item.setNsrmc(obj.getNsrmc());
                    item.setArea(obj.getArea());
                    item.setTmse(calTmse(obj.getBntse(), obj.getBnmde(), obj.getBnfne()));
                    item.setPm(obj.getPm());
                    item.setNsrsbh(obj.getNsrsbh());
                    BigDecimal snTmse = calTmse(obj.getSntse(), obj.getSnmde(), obj.getSnfne());
                    item.setTmseTb(calTb(item.getTmse(), snTmse,4));
                    return item;
                }).collect(Collectors.toList());
                vo.setScQyList(scQyList);
            }
            //外贸企业排名
            if (!CollectionUtils.isEmpty(info.getWmQyList())) {
                List<TsgzSecAQy> wmQyList = info.getWmQyList().stream().map(obj -> {
                    TsgzSecAQy item = new TsgzSecAQy();
                    item.setNsrmc(obj.getNsrmc());
                    item.setArea(obj.getArea());
                    item.setTmse(calTmse(obj.getBntse(), obj.getBnmde(), obj.getBnfne()));
                    item.setPm(obj.getPm());
                    item.setNsrsbh(obj.getNsrsbh());
                    BigDecimal snTmse = calTmse(obj.getSntse(), obj.getSnmde(), obj.getSnfne());
                    item.setTmseTb(calTb(item.getTmse(), snTmse,4));
                    return item;
                }).collect(Collectors.toList());
                vo.setWmQyList(wmQyList);
            }

            TsgzServiceImpl currentProxy = (TsgzServiceImpl)AopContext.currentProxy();
            vo.setQyckSbList(currentProxy.queryQyckSbList(commonService.getQxdm(),100));
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
            //分地区出口情况
            if (!CollectionUtils.isEmpty(info.getDqList())) {
                //计算总出口额
                BigDecimal totalCke = BigDecimal.ZERO;
                for (CollectADqCkqkInfo item : info.getDqList()) {
                    totalCke = totalCke.add(Optional.ofNullable(item.getCke()).orElse(BigDecimal.ZERO));
                }
                final BigDecimal totalCke2 = totalCke;
                List<TsgzSecADq> dqList = info.getDqList().stream().map(obj -> {
                    TsgzSecADq item = new TsgzSecADq();
                    item.setCke(obj.getCke());
                    item.setSncke(obj.getSncke());
                    item.setSwjgDm(obj.getSwjgDm());
                    item.setArea(obj.getArea());
                    item.setCkeTb(calTb(obj.getCke(), obj.getSncke(),4));
                    item.setCkeZb(calZb(obj.getCke(), totalCke2,4));
                    return item;
                }).collect(Collectors.toList());
                vo.setDqList(dqList);
            }
            //分大类商品出口情况
            if (!CollectionUtils.isEmpty(info.getDlList())) {
                //计算总出口额
                BigDecimal totalCke = BigDecimal.ZERO;
                for (CollectADlCkqkInfo item : info.getDlList()) {
                    totalCke = totalCke.add(Optional.ofNullable(item.getCke()).orElse(BigDecimal.ZERO));
                }
                final BigDecimal totalCke2 = totalCke;
                List<TsgzSecADl> dlList = info.getDlList().stream().map(obj -> {
                    TsgzSecADl item = new TsgzSecADl();
                    item.setCke(obj.getCke());
                    item.setSncke(obj.getSncke());
                    item.setSpmc(obj.getSpmc());
                    item.setSpdl(obj.getSpdl());
                    item.setCkeTb(calTb(obj.getCke(), obj.getSncke(),4));
                    item.setCkeZb(calZb(obj.getCke(), totalCke2,4));
                    return item;
                }).collect(Collectors.toList());
                vo.setDlList(dlList);
            }
            //分经济体出口情况
            if (!CollectionUtils.isEmpty(info.getJjList())) {
                //计算总出口额
                BigDecimal totalCke = BigDecimal.ZERO;
                for (CollectAJjCkqkInfo item : info.getJjList()) {
                    //遇上追加的5个国家则跳出，不需要累加
                    if(DQ_GJ_FLAG.equals(item.getDqCode())){
                        break;
                    }
                    totalCke = totalCke.add(Optional.ofNullable(item.getCke()).orElse(BigDecimal.ZERO));
                }
                final BigDecimal totalCke2 = totalCke;
                List<TsgzSecAJj> jjList = info.getJjList().stream().map(obj -> {
                    TsgzSecAJj item = new TsgzSecAJj();
                    item.setCke(obj.getCke());
                    item.setSncke(obj.getSncke());
                    item.setDqCode(obj.getDqCode());
                    item.setDqName(obj.getDqName());
                    item.setCkeTb(calTb(obj.getCke(), obj.getSncke(),4));
                    if(DQ_GJ_FLAG.equals(item.getDqCode())){
                        item.setCkeZb(calZb(obj.getCke(), info.getCkeTotal(),4));
                    }else {
                        item.setCkeZb(calZb(obj.getCke(), totalCke2,4));
                    }
                    return item;
                }).collect(Collectors.toList());
                vo.setJjList(jjList);
            }
            //分口岸出口情况
            if (!CollectionUtils.isEmpty(info.getKaList())) {
                //计算总出口额
                BigDecimal totalCke = BigDecimal.ZERO;
                for (CollectAKaCkqkInfo item : info.getKaList()) {
                    totalCke = totalCke.add(Optional.ofNullable(item.getCke()).orElse(BigDecimal.ZERO));
                }
                final BigDecimal totalCke2 = totalCke;
                List<TsgzSecAKa> kaList = info.getKaList().stream().map(obj -> {
                    TsgzSecAKa item = new TsgzSecAKa();
                    item.setCke(obj.getCke());
                    item.setSncke(obj.getSncke());
                    item.setHgmc(obj.getHgmc());
                    item.setHgdm(obj.getHgdm());
                    item.setCkeTb(calTb(obj.getCke(), obj.getSncke(),4));
                    item.setCkeZb(calZb(obj.getCke(), totalCke2,4));
                    return item;
                }).collect(Collectors.toList());
                vo.setKaList(kaList);
            }
            //分监管方式出口情况
            if (!CollectionUtils.isEmpty(info.getJgList())) {
                //计算总出口额
                BigDecimal totalCke = BigDecimal.ZERO;
                for (CollectAKaCkqkInfo item : info.getKaList()) {
                    totalCke = totalCke.add(Optional.ofNullable(item.getCke()).orElse(BigDecimal.ZERO));
                }
                final BigDecimal totalCke2 = totalCke;
                List<TsgzSecAJg> jgList = info.getJgList().stream().map(obj -> {
                    TsgzSecAJg item = new TsgzSecAJg();
                    item.setCke(obj.getCke());
                    item.setSncke(obj.getSncke());
                    item.setJgfsdm(obj.getJgfsdm());
                    item.setJgfsmc(obj.getJgfsmc());
                    item.setCkeTb(calTb(obj.getCke(), obj.getSncke(),4));
                    item.setCkeZb(calZb(obj.getCke(), totalCke2,4));
                    return item;
                }).collect(Collectors.toList());
                vo.setJgList(jgList);
            }

            if (!CollectionUtils.isEmpty(info.getSwblqkList())) {
                //计算总出口额
                BigDecimal totalCke = BigDecimal.ZERO;
                for (CollectAKaCkqkInfo item : info.getKaList()) {
                    totalCke = totalCke.add(Optional.ofNullable(item.getCke()).orElse(BigDecimal.ZERO));
                }
                final BigDecimal totalCke2 = totalCke;


                List<CollectChABlqkSwInfo> swjBlqkList=new ArrayList<>();

                CollectChABlqkSwInfo sumObject = new CollectChABlqkSwInfo();
                sumObject.setTkzy(BigDecimal.ZERO);
                sumObject.setYblTmse(BigDecimal.ZERO);
                sumObject.setTsjh(BigDecimal.ZERO);
                sumObject.setBltse(BigDecimal.ZERO);
                sumObject.setJhsys(BigDecimal.ZERO);
                sumObject.setBlmde(BigDecimal.ZERO);
                for (CollectASwInfo swInfo : info.getSwblqkList()) {
                    CollectChABlqkSwInfo chABlqkSwInfo = new CollectChABlqkSwInfo();

                    chABlqkSwInfo.setAreaOrMc(swInfo.getAreaOrMc());
                    chABlqkSwInfo.setSwjgDm(swInfo.getSwjgDm());
                    chABlqkSwInfo.setYblTmse(swInfo.getBntse().subtract(swInfo.getBnfne()).add(swInfo.getBnmde()));

                    BigDecimal snyblTmse = swInfo.getSntse().subtract(swInfo.getSnfne()).add(swInfo.getSnmde());
                    chABlqkSwInfo.setYblTmseTb(calTb(chABlqkSwInfo.getYblTmse(), snyblTmse,4));
                    chABlqkSwInfo.setTsjh(swInfo.getTsjh());
                    chABlqkSwInfo.setBltse(swInfo.getBntse().subtract(swInfo.getBnfne()));
                    chABlqkSwInfo.setBltseTb(calTb(chABlqkSwInfo.getBltse(), swInfo.getSntse().subtract(swInfo.getSnfne()),4));
                    chABlqkSwInfo.setJhsys(swInfo.getTsjh().subtract(chABlqkSwInfo.getBltse()));

                    if(swInfo.getTsjh().compareTo(BigDecimal.ZERO)==0){
                        chABlqkSwInfo.setJhwcl(BigDecimal.ZERO);
                    }else {
                        chABlqkSwInfo.setJhwcl(chABlqkSwInfo.getBltse().divide(chABlqkSwInfo.getTsjh(),4,RoundingMode.HALF_UP).multiply(new BigDecimal(100L)));
                    }
                    chABlqkSwInfo.setBlmde(swInfo.getBnmde());
                    chABlqkSwInfo.setBlmdeTb(calTb(swInfo.getBnmde(),swInfo.getSnmde(),4));
                    chABlqkSwInfo.setTkzy(swInfo.getTkzy());

                    sumObject.setTkzy(sumObject.getTkzy().add(chABlqkSwInfo.getTkzy()));
                    sumObject.setYblTmse(sumObject.getYblTmse().add(chABlqkSwInfo.getYblTmse()));
                    sumObject.setTsjh(sumObject.getTsjh().add(chABlqkSwInfo.getTsjh()));
                    sumObject.setBltse(sumObject.getBltse().add(chABlqkSwInfo.getBltse()));
                    sumObject.setJhsys(sumObject.getJhsys().add(chABlqkSwInfo.getJhsys()));
                    sumObject.setBlmde(sumObject.getBlmde().add(chABlqkSwInfo.getBlmde()));

                    swjBlqkList.add(chABlqkSwInfo);

                }
                sumObject.setAreaOrMc("合计");
                //添加合计行
                swjBlqkList.add(sumObject);
                vo.setSwjBlqkList(swjBlqkList);
            }

        } catch (Exception e) {
            logger.error("查询子屏-出口退（免）税情况出错：", e);
            throw new BusinessException("查询子屏-出口退（免）税情况出错");
        }
        return vo;
    }

    /**
     * 按经济体查询分国别出口情况
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<TsgzSecAGb> secondAGb(TsgzSecAGbDTO dto) {
        List<TsgzSecAGb> list = null;
        //处理入参信息
        handleDto(dto, AREA_A, SCREEN_LEVEL_SECOND);
        try {
            //查询中间表信息
            String data = getTsgzData(dto);
            if (null == data) {
                return list;
            }
            //json格式转对象
            CollectChAInfo info = GsonUtils.getDefaultGson().fromJson(data, CollectChAInfo.class);
            if (null != info.getGbMap()){
                List<CollectAGbCkqkInfo> gbList = info.getGbMap().get(dto.getDqCode());
                if (!CollectionUtils.isEmpty(gbList)){
                    list = new ArrayList<>();
                    BigDecimal totalCke = info.getCkeTotal();
                    TsgzSecAGb gb;
                    for (CollectAGbCkqkInfo item : gbList){
                        gb = new TsgzSecAGb();
                        gb.setCke(item.getCke());
                        gb.setSncke(item.getSncke());
                        gb.setGbdm(item.getGbdm());
                        gb.setGbmc(item.getGbmc());
                        gb.setCkeTb(calTb(item.getCke(), item.getSncke(),4));
                        gb.setCkeZb(calZb(item.getCke(), totalCke,4));
                        list.add(gb);
                    }
                }

            }
        } catch (Exception e) {
            logger.error("按经济体查询分国别出口情况出错：", e);
            throw new BusinessException("按经济体查询分国别出口情况出错");
        }
        return list;
    }

    /**
     * 查询子屏-绩效管理
     *
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public TsgzSecondBVO secondB(TsgzDTO dto) {
        TsgzSecondBVO vo = new TsgzSecondBVO();
        //处理入参信息
        handleDto(dto, AREA_B, SCREEN_LEVEL_FIRST);
        try {
            //查询绩效管理信息
            CollectBInfo info = queryB(dto);
            if (info == null){
                info = new CollectBInfo();
            }
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
            //查询平均办理天数信息
            //查询中间表信息
            String data = getTsgzData(dto);
            if (null != data) {
                //json格式转对象
                CollectBInfo info1 = GsonUtils.getDefaultGson().fromJson(data, CollectBInfo.class);
                vo.setQyYwList(info.getQyYwList());
                vo.setQyHdList(info.getQyHdList());
                vo.setZpPjblTsInfo(info1.getZpPjblTsInfo());
                vo.setZpABblTsInfo(info1.getZpABblTsInfo());
                vo.setXblblTsInfo(info1.getXblblTsInfo());
            }
        } catch (Exception e) {
            logger.error("查询子屏-绩效管理信息出错：", e);
            throw new BusinessException("查询子屏-绩效管理信息出错");
        }
        return vo;
    }

    /**
     * 查询子屏-风险管理
     *
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public CollectChDInfo secondD(TsgzDTO dto) {
        CollectChDInfo vo = null;
        //处理入参信息
        handleDto(dto, AREA_D, SCREEN_LEVEL_SECOND);
        //区县标志
        Boolean countryFlag = getCountryFlag(dto.getSwjgDm());
        try {
            Map<String,String> map = getAreaMap2();
            //查询中间表信息
            String data = getTsgzData(dto);
            if (null == data) {
                return vo;
            }
            //json格式转对象
            vo = GsonUtils.getDefaultGson().fromJson(data, CollectChDInfo.class);
            //风险应对成效
            if (countryFlag) {
                //区县
                if (!CollectionUtils.isEmpty(vo.getFxydQyList())) {
                    vo.getFxydQyList().forEach(obj -> {
                        obj.setLjts(calTmse(obj.getByts(), obj.getZhts(), null));
                    });
                    //按照累计退税倒序
                    List<CollectChDFxydQyInfo> fxydQyList = vo.getFxydQyList();
                    fxydQyList = fxydQyList.stream().sorted(Comparator
                                    .comparing(CollectChDFxydQyInfo::getLjts).reversed())
                            .collect(Collectors.toList());
                    vo.setFxydQyList(fxydQyList);
                }
            } else {
                //省市
                if (!CollectionUtils.isEmpty(vo.getFxydSwList())) {
                    vo.getFxydSwList().forEach(obj -> {
                        obj.setLjts(calTmse(obj.getByts(), obj.getZhts(), null));
                        obj.setUnit(map.get(obj.getSwjgDm().replace("%","")));
                    });
                    //按照累计退税倒序
                    List<CollectChDFxydSwInfo> fxydSwList = vo.getFxydSwList();
                    fxydSwList = fxydSwList.stream().sorted(Comparator
                                    .comparing(CollectChDFxydSwInfo::getLjts).reversed())
                            .collect(Collectors.toList());
                    vo.setFxydSwList(fxydSwList);
                }
            }
            //移送稽查详细信息（无需处理）
            //敏感商品实时监控
            if (!CollectionUtils.isEmpty(vo.getMgspList())) {
                vo.getMgspList().forEach(obj -> {
                    obj.setCkeTb(calTb(obj.getCke(), obj.getSncke()));
                    obj.setCke(calWan(obj.getCke()));
                    obj.setSncke(calWan(obj.getSncke()));
                });
            }
            //异常增长实时监控
            if (!CollectionUtils.isEmpty(vo.getYczzList())) {
                vo.getYczzList().forEach(obj -> {
                    obj.setCkeTb(calTb(obj.getCke(), obj.getSncke()));
                    obj.setCke(calWan(obj.getCke()));
                    obj.setSncke(calWan(obj.getSncke()));
                    obj.setZzcke(calWan(obj.getZzcke()));
                });
            }
        } catch (Exception e) {
            logger.error("查询子屏-风险管理信息出错：", e);
            throw new BusinessException("查询子屏-风险管理信息出错");
        }
        return vo;
    }

    /**
     * 查询子屏-风险管理
     *
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public PageInfo secondC(TsgzDTO dto) {
        PageInfo vo = null;
        //处理入参信息
        handleDto(dto, AREA_D, SCREEN_LEVEL_SECOND);
        //区县标志
        Boolean countryFlag = getCountryFlag(dto.getSwjgDm());
        try {
            Map<String,String> map = getAreaMap2();
            //查询中间表信息
            String data = getTsgzData(dto);
            if (null == data) {
                return vo;
            }
            //json格式转对象
            vo = GsonUtils.getDefaultGson().fromJson(data, PageInfo.class);
            //风险应对成效
            if (countryFlag) {

            } else {

            }

        } catch (Exception e) {
            logger.error("查询子屏-风险管理信息出错：", e);
            throw new BusinessException("查询子屏-风险管理信息出错");
        }
        return vo;
    }

    /**
     * 查询子屏-内控管理信息
     *
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public TsgzSecEListVO secondE(TsgzDTO dto) {
        TsgzSecEListVO vo = new TsgzSecEListVO();
        try {
            //事后明细
            List<TsgzSecEVO> shList = tsgzMapper.querySecNk(dto.getSwjgDm(),dto.getDataDate());
            //事前明细
            List<TsgzSecEVO> sqList = nkglMapper.sqMxCount(dto.getSwjgDm(),dto.getDataDate());
            //事中明细
            List<TsgzSecEVO> szList = nkglMapper.szMxCount(dto.getSwjgDm(),dto.getDataDate());
            //按照指标类别进行分组
            Map<String, List<TsgzSecEVO>> shMap = shList.stream().collect(Collectors.groupingBy(TsgzSecEVO::getNkzblb));
            Map<String, List<TsgzSecEVO>> sqMap = sqList.stream().collect(Collectors.groupingBy(TsgzSecEVO::getNkzblb));
            Map<String, List<TsgzSecEVO>> szMap = szList.stream().collect(Collectors.groupingBy(TsgzSecEVO::getNkzblb));
            for (Map.Entry<String, List<TsgzSecEVO>> entry : shMap.entrySet()){
                List<TsgzSecEVO> sqEntry = sqMap.get(entry.getKey());
                List<TsgzSecEVO> szEntry = szMap.get(entry.getKey());
                for (int i = 0; i < entry.getValue().size(); i++) {
                    TsgzSecEVO item = entry.getValue().get(i);
                    item.setSqNum(sqEntry.get(i).getSqNum());
                    item.setSzNum(szEntry.get(i).getSzNum());
                }
            }
            vo.setZhList(shMap.get(NK_ZHGL));
            vo.setSbList(shMap.get(NK_SBGL));
            vo.setHdList(shMap.get(NK_HDGL));
            vo.setFxList(shMap.get(NK_FXGL));
        } catch (Exception e) {
            logger.error("查询子屏-内控管理信息出错：", e);
            throw new BusinessException("查询子屏-内控管理信息出错");
        }
        return vo;
    }

    /**
     * 查询内控风险点树结构信息
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public TsgzSecETreeVO secondETree(TsgzSecondETreeDTO dto) {
        //根节点
        TsgzSecETreeVO vo = new TsgzSecETreeVO();
        vo.setZbmc(TREE_ROOT);
        vo.setZbbh(TREE_ROOT);
        int rootYhsNum = 0;
        int rootWhsNum = 0;
        int rootTotalNum = 0;
        List<TsgzSecETreeVO> rootItems = new ArrayList<>();
        vo.setItems(rootItems);
        try{
            //统计并查询所有子指标类型的未完成数量、已完成数量和总数
            List<TsgzSecETreeInfo> list = null;
            if (StringUtils.isEmpty(dto.getNklx())){
                throw new BusinessException("内控类型不能为空");
            }
            if (dto.getNklx().equals("1")){
                list = tsgzMapper.nkZbSqTree(dto);
            }else if (dto.getNklx().equals("2")){
                list = tsgzMapper.nkZbSzTree(dto);
            }else if (dto.getNklx().equals("3")){
                list = tsgzMapper.nkZbShTree(dto);
            }else {
                throw new BusinessException("内控类型不存在");
            }
            if (!CollectionUtils.isEmpty(list)){
                //根据指标类型进行分类
                Map<String,List<TsgzSecETreeInfo>> map = list.stream()
                        .collect(Collectors.groupingBy(TsgzSecETreeInfo::getNkzblb));
                for (Map.Entry<String,List<TsgzSecETreeInfo>> entry : map.entrySet()){
                    //指标类型节点
                    TsgzSecETreeVO ywlxVo = new TsgzSecETreeVO();
                    rootItems.add(ywlxVo);
                    ywlxVo.setZbmc(entry.getKey());
                    ywlxVo.setZbbh(entry.getKey());
                    int ywlxYwcNum = 0;
                    int ywlxWwcNum = 0;
                    int ywlxTotalNum = 0;
                    List<TsgzSecETreeVO> ywlxItems = new ArrayList<>();
                    ywlxVo.setItems(ywlxItems);
                    for (TsgzSecETreeInfo info : entry.getValue()){
                        //子指标类型节点
                        TsgzSecETreeVO chYwlxVo = new TsgzSecETreeVO();
                        ywlxItems.add(chYwlxVo);
                        chYwlxVo.setZbmc(info.getNkzbmc());
                        chYwlxVo.setZbbh(info.getZbbh());
                        chYwlxVo.setWwcNum(info.getWwcNum());
                        chYwlxVo.setYwcNum(info.getYwcNum());
                        chYwlxVo.setTotalNum(info.getTotalNum());
                        ywlxWwcNum += info.getWwcNum();
                        ywlxYwcNum += info.getYwcNum();
                        ywlxTotalNum += info.getTotalNum();
                    }
                    ywlxVo.setYwcNum(ywlxYwcNum);
                    ywlxVo.setWwcNum(ywlxWwcNum);
                    ywlxVo.setTotalNum(ywlxTotalNum);
                    rootWhsNum += ywlxWwcNum;
                    rootYhsNum += ywlxYwcNum;
                    rootTotalNum += ywlxTotalNum;

                }
                vo.setWwcNum(rootWhsNum);
                vo.setYwcNum(rootYhsNum);
                vo.setTotalNum(rootTotalNum);
            }
            //处理树结构名称
            handleTreeVo(vo,dto.getNklx());
            if (!CollectionUtils.isEmpty(vo.getItems())){
                for (TsgzSecETreeVO item : vo.getItems()){
                    handleTreeVo(item,dto.getNklx());
                    if (!CollectionUtils.isEmpty(item.getItems())){
                        item.getItems().forEach(obj -> handleTreeVo(obj,dto.getNklx()));
                    }
                }
            }
        }catch (BusinessException e){
            throw e;
        }catch (Exception e){
            logger.error("查询内控风险点树结构信息出错：", e);
            throw new BusinessException("查询内控风险点树结构信息出错");
        }
        return vo;
    }

    /**
     * 处理树节点名称
     * @param vo
     * @param nklx
     * @return
     */
    private void handleTreeVo(TsgzSecETreeVO vo,String nklx){
        if (nklx.equals("2")){
            vo.setZbmc(vo.getZbmc() + "（" + vo.getTotalNum() + "）");
        }else {
            vo.setZbmc(vo.getZbmc() + "（" + vo.getYwcNum() + "/" + vo.getTotalNum() + "）");
        }
    }

    /**
     * 查询内控风险处理明细信息
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<TsgzSecEClMxVO> secondEClMx(TsgzSecEClMxDTO dto) {
        List<TsgzSecEClMxVO> list = null;
        try{
            if (dto.getZbbh().equals(TREE_ROOT)){
                dto.setNkzblb(null);
                dto.setNkzbbh(null);
            }else if (TlUtils.isContainsChinese(dto.getZbbh())){
                dto.setNkzblb(dto.getZbbh());
                dto.setNkzbbh(null);
            }else {
                dto.setNkzblb(null);
                dto.setNkzbbh(dto.getZbbh());
            }
            commonUtils.setPageParam(dto);
            list = tsgzMapper.secondEClMx(dto);
        }catch (Exception e){
            logger.error("查询内控风险处理明细信息出错：", e);
            throw new BusinessException("查询内控风险处理明细信息出错");
        }
        return list;
    }

    /**
     * 查询内控风险处理单条明细信息
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public TsgzSecESingleMxVO singleMx(TsgzSecESingleMxDTO dto) {
        TsgzSecESingleMxVO vo = null;
        try{
            dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
            vo = tsgzMapper.singleMx(dto);
            if (null == vo){
                throw new BusinessException("内控风险处理明细不存在");
            }
            FilterNullUtil<TsgzSecESingleMxVO> util = new FilterNullUtil<>();
            util.changeNull2EmptyStr(vo);
        }catch (BusinessException e){
            throw e;
        }catch (Exception e){
            logger.error("查询内控风险处理单条明细信息出错：", e);
            throw new BusinessException("查询内控风险处理单条明细信息出错");
        }
        return vo;
    }

    /**
     * 保存内控风险处理结果
     * @param dto
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void saveResult(TsgzSecESaveResultDTO dto) {
        try{
            String swjgDm = commonService.getCurrentUser().getSwjgDm();
            if (!"13300910000".equals(swjgDm) && PROVINCE_CITY.contains(swjgDm)){
                throw new BusinessException(ResultCode.AUTH_ERROR);
            }
            dto.setNkclry(commonService.getCurrentUser().getCzryMc());
            dto.setSwjgDm(swjgDm);
            dto.setNkclsj(new Date());
            tsgzMapper.saveResult(dto);
        }catch (BusinessException e){
            throw e;
        }catch (Exception e){
            logger.error("保存内控风险处理结果出错：", e);
            throw new BusinessException("保存内控风险处理结果出错");
        }
    }

    /**
     * 查询子屏-内控管理明细信息
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<TsgzSecEMxVO> secondEMx(TsgzSecEMxDTO dto) {
        List<TsgzSecEMxVO> list = null;
        try {
            if (dto.getNklx().equals("1")){
                list = nkglMapper.getSqMx(dto);
            }else if (dto.getNklx().equals("2")){
                list = nkglMapper.getSzMx(dto);
            }else if (dto.getNklx().equals("3")){
                list = tsgzMapper.querySecNkMx(dto);
            }
        } catch (Exception e) {
            logger.error("查询子屏-内控管理明细信息出错：", e);
            throw new BusinessException("查询子屏-内控管理明细信息出错");
        }
        return list;
    }

    /**
     * 查询子屏-一号开发工程
     *
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public TsgzSecFVO secondF(TsgzSecFDTO dto) {
        String swjgDm = dto.getSwjgDm();
        TsgzSecFVO vo = new TsgzSecFVO();
        //区县标志
        Boolean countryFlag = getCountryFlag(dto.getSwjgDm());
        //处理入参信息
        handleDto(dto, AREA_F, SCREEN_LEVEL_SECOND);
        if(countryFlag){
            dto.setSwjgDm(tsgzMapper.getPSwjgDm(swjgDm));
        }
        try {
            List<Integer> ywlxList = null;
            vo.setSupportDown(true);
            //父级业务类型不为空
            if(!StringUtils.isEmpty(dto.getpYwlx())){
                //离境退税不支持查询下属企业
                if (dto.getpYwlx().equals("2")){
                    vo.setSupportDown(false);
                }
                ywlxList = P_YWLX_MAP.get(dto.getpYwlx());
            }else { //选定子级业务类型
                ywlxList = new ArrayList<>();
                ywlxList.add(dto.getYwlx());
            }
            //查询统计信息
            if (dto.getType().equals("1")){
                //特殊处理跨境电商9810
                if(StringUtils.isEmpty(dto.getpYwlx()) && dto.getYwlx()== YWLX_KJDS8){
                    //查询业务类型对应的企业信息
                    dto.setSwjgDm(swjgDm);
                    dto.setArea(AREA_F);
                    dto.setScreenLevel(SCREEN_LEVEL_SECOND);
                    dto.setTableSeq(0);
                    String content = getTsgzData(dto);
                    if(StringUtils.isNotBlank(content)){
                        CollectChFInfo collectChFInfo = GsonUtils.getDefaultGson().fromJson(content,CollectChFInfo.class);
                        if(collectChFInfo.getSwList()!=null){
                            List<TsgzSecFKjdsVO> list = new ArrayList<>();
                            if(!countryFlag){
                                TsgzSecFKjdsVO hzModel = generateHzModel(collectChFInfo.getSwList(),swjgDm);
                                list.add(hzModel);
                            }
                            list.addAll(collectChFInfo.getSwList());
                            vo.setKjds980List(list);
                            return vo;
                        }
                    }
                }

                //查询中间表信息
                String data = getTsgzData(dto);
                if (null == data) {
                    return vo;
                }
                List<TsgzSecFSw> swListVo = new ArrayList<>();
                vo.setSwList(swListVo);
                //json格式转对象
                CollectChFInfo info = GsonUtils.getDefaultGson().fromJson(data, CollectChFInfo.class);
                List<CollectFSwInfo> swList = new ArrayList<>();
                ywlxList.forEach(obj -> {
                    if (null != info.getSwMap().get(obj)){
                        swList.addAll(info.getSwMap().get(obj));
                    }
                });
                if (ywlxList.size() > 1 && !CollectionUtils.isEmpty(swList)){
                    vo.setSupportDown(false);
                    //按照税务机关进行分组
                    Map<String, List<CollectFSwInfo>> listMap = swList.stream().collect(
                            Collectors.groupingBy(CollectFSwInfo::getSwjgDm));
                    //省市增加汇总记录
                    if (!countryFlag){
                        listMap.put(swjgDm,swList);
                    }
                    Integer sbhs = 0;
                    TsgzSecFSw swVo = null;
                    BigDecimal cke = null;
                    BigDecimal tmse = null;
                    BigDecimal snTmse = null;
                    //不同的业务类型进行汇总计算
                    for (Map.Entry<String,List<CollectFSwInfo>> entry : listMap.entrySet()){
                        //区县，只统计当前税务机关
                        if (countryFlag){
                            if (!entry.getKey().equals(swjgDm)){
                                continue;
                            }
                        }
                        swVo = new TsgzSecFSw();
                        sbhs = 0;
                        cke = BigDecimal.ZERO;
                        tmse = BigDecimal.ZERO;
                        snTmse = BigDecimal.ZERO;
                        swVo.setSwjgDm(entry.getKey());
                        if (!CollectionUtils.isEmpty(entry.getValue())){
                            //省市汇总记录，设置地区名称
                            if (!countryFlag && swjgDm.equals(entry.getKey())){
                                swVo.setArea(tsgzMapper.getArea(swjgDm));
                            }else {
                                swVo.setArea(entry.getValue().get(0).getArea());
                            }
                            for (CollectFSwInfo item : entry.getValue()){
                                sbhs = sbhs + Optional.ofNullable(item.getSbhs()).orElse(0);
                                cke = cke.add(Optional.ofNullable(item.getCke()).orElse(BigDecimal.ZERO));
                                tmse = tmse.add(Optional.ofNullable(item.getTmse()).orElse(BigDecimal.ZERO));
                                snTmse = snTmse.add(Optional.ofNullable(item.getSntmse()).orElse(BigDecimal.ZERO));
                            }
                        }
                        swVo.setSbhs(sbhs);
                        swVo.setCke(cke);
                        if(StringUtils.isEmpty(dto.getpYwlx()) && dto.getYwlx()== YWLX_SCCG){
                            swVo.setTmse(null);
                            swVo.setTmseTb(null);
                        }else {
                            swVo.setTmse(tmse);
                            swVo.setTmseTb(calTb(tmse,snTmse));
                        }
                        swListVo.add(swVo);
                    }
                }else {
                    if (!CollectionUtils.isEmpty(swList)){
                        TsgzSecFSw item = null;
                        for (CollectFSwInfo obj : swList){
                            //区县，只统计当前税务机关
                            if (countryFlag){
                                if (!obj.getSwjgDm().equals(swjgDm)){
                                    continue;
                                }
                            }
                            item = new TsgzSecFSw();
                            BeanUtils.copyProperties(obj,item);
                            item.setTmseTb(calTb(obj.getTmse(),obj.getSntmse()));
                            swListVo.add(item);
                        }
                        if (!countryFlag){
                            if (!CollectionUtils.isEmpty(swList)){
                                item = new TsgzSecFSw();
                                Integer kds = 0;
                                Integer sbhs = 0;
                                BigDecimal cke = BigDecimal.ZERO;
                                BigDecimal tmse = BigDecimal.ZERO;
                                BigDecimal snTmse = BigDecimal.ZERO;
                                //省市汇总记录，设置地区名称
                                item.setArea(tsgzMapper.getArea(swjgDm));
                                item.setSwjgDm(swjgDm);
                                for (CollectFSwInfo swItem : swList){
                                    kds = kds + Optional.ofNullable(swItem.getKds()).orElse(0);
                                    sbhs = sbhs + Optional.ofNullable(swItem.getSbhs()).orElse(0);
                                    cke = cke.add(Optional.ofNullable(swItem.getCke()).orElse(BigDecimal.ZERO));
                                    tmse = tmse.add(Optional.ofNullable(swItem.getTmse()).orElse(BigDecimal.ZERO));
                                    snTmse = snTmse.add(Optional.ofNullable(swItem.getSntmse()).orElse(BigDecimal.ZERO));
                                }
                                item.setKds(kds);
                                item.setSbhs(sbhs);
                                item.setCke(cke);
                                if(StringUtils.isEmpty(dto.getpYwlx()) && dto.getYwlx()== YWLX_SCCG){
                                    item.setTmse(null);
                                    item.setTmseTb(null);
                                }else {
                                    item.setTmse(tmse);
                                    item.setTmseTb(calTb(tmse,snTmse));
                                }
                                swListVo.add(item);
                            }
                        }
                    }
                }
                if (!CollectionUtils.isEmpty(vo.getSwList())){
                    vo.setSwList(vo.getSwList().stream().sorted(
                            Comparator.comparing(TsgzSecFSw::getSwjgDm))
                            .collect(Collectors.toList()));
                }
            }else {
                //特殊处理跨境电商9810
                if(StringUtils.isEmpty(dto.getpYwlx()) && dto.getYwlx()== YWLX_KJDS8){
                    //查询业务类型对应的企业信息
                    dto.setSwjgDm(swjgDm);
                    dto.setArea(AREA_F);
                    dto.setScreenLevel(SCREEN_LEVEL_SECOND);
                    dto.setTableSeq(0);
                    String content = getTsgzData(dto);
                    if(StringUtils.isNotBlank(content)){
                        CollectChFInfo collectChFInfo = GsonUtils.getDefaultGson().fromJson(content,CollectChFInfo.class);
                        vo.setKjds980List(collectChFInfo.getSwList());
                    }
                }

                vo.setSupportDown(false);
                //区县机关或者指定查询下属企业
                if (!StringUtils.isEmpty(dto.getpYwlx())
                        && null == dto.getYwlx()){
                    dto.setYwlx(P_YWLX_MAP.get(dto.getpYwlx()).get(0));
                }
                //查询业务类型对应的企业信息
                dto.setSwjgDm(PROVINCE_SWJG_DM);
                dto.setArea(AREA_F);
                dto.setScreenLevel(SCREEN_LEVEL_SECOND);
                dto.setTableSeq(dto.getYwlx());
                String content = getTsgzData(dto);
                if (!StringUtils.isEmpty(content)){
                    List<CollectFQyInfo> qyList = GsonUtils.getDefaultGson().fromJson(content,
                            new TypeToken<List<CollectFQyInfo>>(){}.getType());
                    if(!CollectionUtils.isEmpty(qyList)){
                        String pre = TlUtils.getPreSwjgdm(swjgDm);
                        qyList = qyList.stream().filter(obj -> obj.getSwjgDm().startsWith(pre))
                                .collect(Collectors.toList());
                    }
                    List<TsgzSecFQy> qyListVo = new ArrayList<>();
                    if (!CollectionUtils.isEmpty(qyList)){
                        TsgzSecFQy qy = null;
                        for (CollectFQyInfo item : qyList){
                            qy = new TsgzSecFQy();
                            BeanUtils.copyProperties(item,qy);
                            qy.setTmseTb(calTb(item.getTmse(),item.getSntmse()));
                            if (countryFlag){
                                qy.setPm(item.getQxPm());
                            }else {
                                qy.setPm(item.getDsPm());
                            }
                            qyListVo.add(qy);
                        }
                    }
                    vo.setQyList(qyListVo);
                }
            }
        }catch (BusinessException e){
            throw e;
        }catch (Exception e) {
            logger.error("查询子屏-一号开发工程信息出错：", e);
            throw new BusinessException("查询子屏-一号开发工程信息出错");
        }
        return vo;
    }

    /**
     * 添加一行汇总行数据
     * @param swList
     * @return
     */
    private TsgzSecFKjdsVO generateHzModel(List<TsgzSecFKjdsVO> swList,String swjgdm) {

        TsgzSecFKjdsVO hzModel = new TsgzSecFKjdsVO();
        hzModel.setSwjgdm(swjgdm);
        hzModel.setSwjgmc(tsgzMapper.getArea(swjgdm));


        int ckHs=0;             // 出口户数
         BigDecimal ckMylaj= BigDecimal.ZERO;       // 出口美元累计
         BigDecimal ckRmblaj= BigDecimal.ZERO;      // 出口人民币累计

        // 合并 SB_SC 和 SB_WM 的总申报字段（非预退）
        int zsbhs=0;             // 总申报户数（SB_SC.sbHs + SB_WM.sbHs）
         BigDecimal sbMyxse= BigDecimal.ZERO;       // 总申报美元销售额（SB_SC.sbMyxse + SB_WM.sbMyxse）
         BigDecimal sbJsje= BigDecimal.ZERO;        // 总申报计税金额（SB_SC.sbJsje + SB_WM.sbJsje）
         BigDecimal sbTmse= BigDecimal.ZERO;        // 总申报退免税额（SB_SC.sbTmse + SB_WM.sbTmse）

        // 合并 SB_SC 和 SB_WM 的预退申报字段（CKTMSYWLXDMJH 以 'HWC-YT' 开头）
        int sbHsYt=0;           // 预退申报户数
         BigDecimal sbMyxseYt= BigDecimal.ZERO;     // 预退申报美元销售额
         BigDecimal sbJsjeYt= BigDecimal.ZERO;      // 预退申报计税金额
         BigDecimal sbTmseYt= BigDecimal.ZERO;      // 预退申报退免税额

        // 合并 BL_SC 和 BL_WM 的总办理字段（非预退）
        int blHs=0;             // 总办理户数（BL_SC.blHs + BL_WM.blHs）
         BigDecimal blMyxse= BigDecimal.ZERO;       // 总办理美元销售额
         BigDecimal blJsje= BigDecimal.ZERO;        // 总办理计税金额
         BigDecimal blTmse= BigDecimal.ZERO;        // 总办理退免税额

        // 合并 BL_SC 和 BL_WM 的预退办理字段（CKTMSYWLXDMJH 以 'HWC-YT' 开头）
         int blHsYt=0;           // 预退办理户数
         BigDecimal blMyxseYt= BigDecimal.ZERO;     // 预退办理美元销售额
         BigDecimal blJsjeYt= BigDecimal.ZERO;      // 预退办理计税金额
         BigDecimal blTmseYt= BigDecimal.ZERO;      // 预退办理退免税额

        int hxHs=0;
        BigDecimal hxTmse =  BigDecimal.ZERO;
        for (TsgzSecFKjdsVO item : swList) {
            ckHs = ckHs + Optional.ofNullable(item.getCkHs()).orElse(0);
            zsbhs = zsbhs + Optional.ofNullable(item.getZsbhs()).orElse(0);
            sbHsYt = sbHsYt + Optional.ofNullable(item.getSbHsYt()).orElse(0);
            blHs = blHs + Optional.ofNullable(item.getBlHs()).orElse(0);
            blHsYt = blHsYt + Optional.ofNullable(item.getBlHsYt()).orElse(0);
            hxHs = hxHs + Optional.ofNullable(item.getHxHs()).orElse(0);

            ckMylaj = ckMylaj.add(Optional.ofNullable(item.getCkMylaj()).orElse(BigDecimal.ZERO));
            ckRmblaj = ckRmblaj.add(Optional.ofNullable(item.getCkRmblaj()).orElse(BigDecimal.ZERO));

            sbMyxse = sbMyxse.add(Optional.ofNullable(item.getSbMyxse()).orElse(BigDecimal.ZERO));
            sbJsje = sbJsje.add(Optional.ofNullable(item.getSbJsje()).orElse(BigDecimal.ZERO));
            sbTmse = sbTmse.add(Optional.ofNullable(item.getSbTmse()).orElse(BigDecimal.ZERO));
            sbMyxseYt = sbMyxseYt.add(Optional.ofNullable(item.getSbMyxseYt()).orElse(BigDecimal.ZERO));
            sbJsjeYt = sbJsjeYt.add(Optional.ofNullable(item.getSbJsjeYt()).orElse(BigDecimal.ZERO));
            sbTmseYt = sbTmseYt.add(Optional.ofNullable(item.getSbTmseYt()).orElse(BigDecimal.ZERO));

            blMyxse = blMyxse.add(Optional.ofNullable(item.getBlMyxse()).orElse(BigDecimal.ZERO));
            blJsje = blJsje.add(Optional.ofNullable(item.getBlJsje()).orElse(BigDecimal.ZERO));
            blTmse = blTmse.add(Optional.ofNullable(item.getBlTmse()).orElse(BigDecimal.ZERO));
            blMyxseYt = blMyxseYt.add(Optional.ofNullable(item.getBlMyxseYt()).orElse(BigDecimal.ZERO));
            blJsjeYt = blJsjeYt.add(Optional.ofNullable(item.getBlJsjeYt()).orElse(BigDecimal.ZERO));
            blTmseYt = blTmseYt.add(Optional.ofNullable(item.getBlTmseYt()).orElse(BigDecimal.ZERO));

            hxTmse = hxTmse.add(Optional.ofNullable(item.getHxTmse()).orElse(BigDecimal.ZERO));

        }

        hzModel.setZsbhs(zsbhs);
        hzModel.setCkHs(ckHs);
        hzModel.setSbHsYt(sbHsYt);
        hzModel.setBlHs(blHs);
        hzModel.setBlHsYt(blHsYt);

        hzModel.setCkMylaj(ckMylaj);
        hzModel.setCkRmblaj(ckRmblaj);

        hzModel.setSbMyxse(sbMyxse);
        hzModel.setSbJsje(sbJsje);
        hzModel.setSbTmse(sbTmse);

        hzModel.setSbMyxseYt(sbMyxseYt);
        hzModel.setSbJsjeYt(sbJsjeYt);
        hzModel.setSbTmseYt(sbTmseYt);

        hzModel.setBlMyxse(blMyxse);
        hzModel.setBlJsje(blJsje);
        hzModel.setBlTmse(blTmse);

        hzModel.setBlMyxseYt(blMyxseYt);
        hzModel.setBlJsjeYt(blJsjeYt);
        hzModel.setBlTmseYt(blTmseYt);

        hzModel.setHxHs(hxHs);
        hzModel.setHxTmse(hxTmse);

        return hzModel;
    }

    /**
     * 处理子屏-一号开发工程数据
     * @param swList
     * @param qyList
     * @param countryFlag
     */
    private TsgzSecFVO handleChF(TsgzDTO dto,List<CollectFSwInfo> swList,
                           List<CollectFQyInfo> qyList,
                           Boolean countryFlag){
        //处理企业信息
        if (!CollectionUtils.isEmpty(qyList)){
            TsgzSecFVO vo = new TsgzSecFVO();
            List<TsgzSecFQy> list = qyList.stream().map(obj -> {
                TsgzSecFQy qy = new TsgzSecFQy();
                BeanUtils.copyProperties(obj,qy);
                qy.setTmseTb(calTb(obj.getTmse(),obj.getSntmse()));
                return qy;
            }).collect(Collectors.toList());
            vo.setQyList(list);
            return vo;
        }
        //处理税局信息
        if (!CollectionUtils.isEmpty(swList)){
            TsgzSecFVO vo = new TsgzSecFVO();
            List<TsgzSecFSw> list = null;
            if (!countryFlag){
                list = swList.stream().map(obj -> {
                    TsgzSecFSw qy = new TsgzSecFSw();
                    BeanUtils.copyProperties(obj,qy);
                    qy.setTmseTb(calTb(obj.getTmse(),obj.getSntmse()));
                    return qy;
                }).collect(Collectors.toList());
            }else {
                //区县，数据库中存储的是上级税局下的所有下级税局的统计信息，
                // 在此处做过滤，仅显示当前区县信息
                list = swList.stream().filter(obj -> {
                    if (obj.getSwjgDm().equals(dto.getSwjgDm())){
                        return true;
                    }else {
                        return false;
                    }
                }).map(obj -> {
                    TsgzSecFSw qy = new TsgzSecFSw();
                    BeanUtils.copyProperties(obj,qy);
                    qy.setTmseTb(calTb(obj.getTmse(),obj.getSntmse()));
                    return qy;
                }).collect(Collectors.toList());
            }
            vo.setSwList(list);
            return vo;
        }
        return null;
    }

    /**
     * 计算年份与季度信息
     *
     * @param list
     * @return
     */
    private List<TsgzSecAArea> calYearSeason(List<CollectAreaCktmsInfo> list) {
        List<TsgzSecAArea> result = new ArrayList<>();
        //按照年份分组
        Map<String, List<CollectAreaCktmsInfo>> map = list.stream().collect(
                Collectors.groupingBy(obj -> obj.getTjny().substring(0, 4)));
        for (Map.Entry<String, List<CollectAreaCktmsInfo>> entry : map.entrySet()) {
            result.add(calSeason(entry.getValue(), entry.getKey(), "4"));
            result.add(calSeason(entry.getValue(), entry.getKey(), "3"));
            result.add(calSeason(entry.getValue(), entry.getKey(), "2"));
            result.add(calSeason(entry.getValue(), entry.getKey(), "1"));
        }
        //计算当前不存在的季度信息
        //取当前年月
        LocalDate today = LocalDate.now();
        int year = today.getYear();
        int month = today.getMonthValue();
        List<String> seasonList = new ArrayList<>();
        if (month <= 9){
            seasonList.add(year + "\r\n" +  "四季度");
        }
        if (month <= 6){
            seasonList.add(year + "\r\n" +  "三季度");
        }
        if (month <= 3){
            seasonList.add(year + "\r\n" +  "二季度");
        }
        if (!CollectionUtils.isEmpty(seasonList)){
            result = result.stream().filter(obj -> !seasonList.contains(obj.getYearSeason()))
                    .collect(Collectors.toList());
        }
        return result;
    }

    /**
     * 计算年份与季度信息
     *
     * @param list
     * @return
     */
    private List<TsgzSecAArea> calYearSeason2(List<CollectAreaCktmsInfo> list) {
        List<TsgzSecAArea> result = new ArrayList<>();
        for (CollectAreaCktmsInfo info : list){
            String year = info.getTjny().substring(0,4);
            String season = "";
            switch (info.getTjny().substring(4)){
                case "01" :
                    season = "一季度";
                    break;
                case "04" :
                    season = "二季度";
                    break;
                case "07" :
                    season = "三季度";
                    break;
                case "10" :
                    season = "四季度";
                    break;
                default:
                    break;
            }
            result.add(new TsgzSecAArea(year + "\r\n" + season,info.getTmse()));
        }
        return result;
    }


    /**
     * 计算季度信息
     *
     * @param list
     * @param season
     * @return
     */
    private TsgzSecAArea calSeason(List<CollectAreaCktmsInfo> list, String year, String season) {
        //季度中文
        String seasonStr = "";
        //当季最大月份
        String maxMonth = "";
        //当季最小月份
        String minMonth = "";
        switch (season) {
            case "1":
                seasonStr = "一季度";
                maxMonth = "03";
                minMonth = "01";
                break;
            case "2":
                seasonStr = "二季度";
                maxMonth = "06";
                minMonth = "04";
                break;
            case "3":
                seasonStr = "三季度";
                maxMonth = "09";
                minMonth = "07";
                break;
            case "4":
                seasonStr = "四季度";
                maxMonth = "12";
                minMonth = "10";
                break;
            default:
                throw new BusinessException("季度无效");
        }
        BigDecimal tmse = BigDecimal.ZERO;
        String maxYearMonth = year + maxMonth;
        String minYearMonth = year + minMonth;
        //计算季度的退免税额
        for (CollectAreaCktmsInfo info : list) {
            if (info.getTjny().compareTo(maxYearMonth) <= 0 &&
            info.getTjny().compareTo(minYearMonth) >= 0) {
                tmse = tmse.add(Optional.ofNullable(info.getTmse()).orElse(BigDecimal.ZERO));
            }
        }
        TsgzSecAArea area = new TsgzSecAArea((year + "\r\n" + seasonStr), tmse);
        return area;
    }


    /**
     * 计算退免税额
     *
     * @param tse
     * @param mde
     * @param fne
     * @return 退免税额 = 退税额 + 免抵额 - 返纳额
     * 退税额 = 退税额 - 返纳额
     */
    private BigDecimal calTmse(BigDecimal tse, BigDecimal mde, BigDecimal fne) {
        tse = Optional.ofNullable(tse).orElse(new BigDecimal(0));
        mde = Optional.ofNullable(mde).orElse(new BigDecimal(0));
        fne = Optional.ofNullable(fne).orElse(new BigDecimal(0));
        return tse.add(mde).subtract(fne);
    }

    /**
     * 计算同比
     *
     * @param bnNum
     * @param snNum
     * @return
     */
    private BigDecimal calTb(BigDecimal bnNum, BigDecimal snNum) {
        bnNum = Optional.ofNullable(bnNum).orElse(new BigDecimal(0));
        snNum = Optional.ofNullable(snNum).orElse(new BigDecimal(0));
        if (snNum.compareTo(BigDecimal.ZERO) == 0) {
            return null;
        } else {
            return bnNum.subtract(snNum).
                    divide(snNum, 2, RoundingMode.HALF_UP)
                    .multiply(HUNDRED).setScale(0);
        }
    }

    private BigDecimal calTb(BigDecimal bnNum, BigDecimal snNum,int pointLen) {
        bnNum = Optional.ofNullable(bnNum).orElse(new BigDecimal(0));
        snNum = Optional.ofNullable(snNum).orElse(new BigDecimal(0));
        if (snNum.compareTo(BigDecimal.ZERO) == 0) {
            return null;
        } else {
            return bnNum.subtract(snNum).
                    divide(snNum, pointLen, RoundingMode.HALF_UP)
                    .multiply(HUNDRED);
        }
    }

    /**
     * 元转万元
     * @param num
     * @return
     */
    private BigDecimal calWan(BigDecimal num){
        if (null == num){
            return null;
        }
        return num.divide(new BigDecimal(10000),0,RoundingMode.HALF_UP);
    }

    /**
     * 计算占比值
     *
     * @param num
     * @param totalNum
     * @return
     */
    private BigDecimal calZb(BigDecimal num, BigDecimal totalNum) {
        if (null == totalNum || totalNum.compareTo(BigDecimal.ZERO) == 0) {
            return null;
        }
        return num.divide(totalNum, 2, RoundingMode.HALF_UP)
                .multiply(HUNDRED).setScale(0);
    }

    private BigDecimal calZb(BigDecimal num, BigDecimal totalNum,int pointLen) {
        if (null == totalNum || totalNum.compareTo(BigDecimal.ZERO) == 0) {
            return null;
        }
        return num.divide(totalNum, pointLen, RoundingMode.HALF_UP)
                .multiply(HUNDRED);
    }

    /**
     * 处理入参信息
     *
     * @param dto
     * @param area
     * @param screenLevel
     */
    private void handleDto(TsgzDTO dto, String area, String screenLevel) {
        dto.setArea(area);
        dto.setScreenLevel(screenLevel);
        logger.info("态势感知入参信息：{}",GsonUtils.getDefaultGson().toJson(dto));
    }

    /**
     * 查询态势感知数据信息
     *
     * @return
     */
    private String getTsgzData(TsgzDTO dto) {
        if (StringUtils.isEmpty(dto.getDataDate()) ||
                dto.getDataDate().equals(LocalDate.now().getYear()+"")){
            TsgzDataModel param = new TsgzDataModel();
            BeanUtils.copyProperties(dto, param);
            TsgzDataModel model = tsgzDataModelMapper.selectOne(param);
            if (model != null) {
                return model.getContent();
            }
        }else {
            TsgzDataHistoryModel param = new TsgzDataHistoryModel();
            BeanUtils.copyProperties(dto, param);
            TsgzDataHistoryModel model = tsgzDataHistoryModelMapper.selectOne(param);
            if (model != null) {
                return model.getContent();
            }
        }
        return null;
    }

    /**
     * 获取税务机关代码和简称的map
     *
     * @return
     */
    private Map<String, String> getAreaMap() {
        List<CollectSwjgInfo> list = tsgzMapper.getAllSwjgDm();
        Map<String, String> map = list.stream().collect(
                Collectors.toMap(CollectSwjgInfo::getSwjgDm,
                        CollectSwjgInfo::getArea));
        return map;
    }

    /**
     * 获取税务机关代码前缀和简称的map
     *
     * @return
     */
    private Map<String, String> getAreaMap2() {
        List<CollectSwjgInfo> list = tsgzMapper.getAllSwjgDm();
        Map<String, String> map = list.stream().collect(
                Collectors.toMap(obj -> TlUtils.getPreSwjgdm(obj.getSwjgDm()),
                        CollectSwjgInfo::getArea));
        return map;
    }

    /**
     * 查询一号开放工程下属企业信息
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<TsgzSecFQy> queryFQy(TsgzSecFDTO dto) {
        List<TsgzSecFQy> qyList = new ArrayList<>();
        dto.setArea(AREA_F);
        dto.setScreenLevel(SCREEN_LEVEL_SECOND);
        dto.setTableSeq(dto.getYwlx());
        String data = getTsgzData(dto);
        List<CollectFQyInfo> list = GsonUtils.getDefaultGson().fromJson(data,
                new TypeToken<List<CollectFQyInfo>>(){}.getType());
        if (!CollectionUtils.isEmpty(list)){
            qyList = list.stream().map(obj -> {
                TsgzSecFQy qy = new TsgzSecFQy();
                BeanUtils.copyProperties(obj,qy);
                qy.setTmseTb(calTb(obj.getTmse(),obj.getSntmse()));
                return qy;
            }).collect(Collectors.toList());
        }
        return qyList;
    }

    private TsgzServiceImpl getImpl(){
        TsgzServiceImpl service = (TsgzServiceImpl) AopContext.currentProxy();
        return service;
    }

    private long getStartTime(){
        return System.currentTimeMillis();
    }

    private long getStartTimeDebug(){
        if (logger.isDebugEnabled()){
            return System.currentTimeMillis();
        }else {
            return 0;
        }
    }

    private void calExecTime(long startTime,Boolean successFlag,String msg){
        long endTime = System.currentTimeMillis();
        long execTime = (endTime - startTime)/1000;
        logger.info((successFlag ? "执行成功，" : "执行失败，") + msg + "，耗时" + execTime + "秒");
    }

    private void calExecTimeDebug(long startTime,Boolean successFlag,String msg){
        if (logger.isDebugEnabled()){
            long endTime = System.currentTimeMillis();
            long execTime = (endTime - startTime)/1000;
            logger.debug((successFlag ? "执行成功，" : "执行失败，") + msg + "，耗时" + execTime + "秒");
        }
    }

    /**
     * 统计日期是否是当前年
     * @param date
     * @return
     */
    private Boolean equalCurrYear(String date){
        if (StringUtils.isEmpty(date) ||
                date.equals(LocalDate.now().getYear()+"")){
            return true;
        }else {
            return false;
        }
    }



}
