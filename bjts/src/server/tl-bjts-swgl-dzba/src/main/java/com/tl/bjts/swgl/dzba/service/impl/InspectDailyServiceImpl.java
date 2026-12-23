package com.tl.bjts.swgl.dzba.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.google.common.base.Splitter;
import com.tl.bjts.swgl.dzba.cache.LocalCache;
import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.dao.*;
import com.tl.bjts.swgl.dzba.dao.profile.*;
import com.tl.bjts.swgl.dzba.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.dzba.datasource.TargetDataSource;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.Enum.EdocExamineBusinessStatusEnum;
import com.tl.bjts.swgl.dzba.model.ResultCode;
import com.tl.bjts.swgl.dzba.model.SysUser;
import com.tl.bjts.swgl.dzba.model.domain.*;
import com.tl.bjts.swgl.dzba.model.domain.inspect.InspectBackDB;
import com.tl.bjts.swgl.dzba.model.domain.task.TaskReq;
import com.tl.bjts.swgl.dzba.model.domain.tree.DzbaClientCatalogFileVo;
import com.tl.bjts.swgl.dzba.model.domain.tree.DzbaClientFileVo;
import com.tl.bjts.swgl.dzba.model.domain.trigger.HgbgdInfo;
import com.tl.bjts.swgl.dzba.model.dto.IdDTO;
import com.tl.bjts.swgl.dzba.model.dto.common.SwjgdmDTO;
import com.tl.bjts.swgl.dzba.model.dto.file.FileViewPdfDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.*;
import com.tl.bjts.swgl.dzba.model.dto.inspect.back.QueryInsepctBackDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.daily.*;
import com.tl.bjts.swgl.dzba.model.dto.inspect.edit.InspectAvailableListDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.edit.InspectTaskAddDTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.InspectStatV2DTO;
import com.tl.bjts.swgl.dzba.model.dto.inspect.stat.StatGroupDTO;
import com.tl.bjts.swgl.dzba.model.vo.common.IdVO;
import com.tl.bjts.swgl.dzba.model.vo.common.SwjgInfo;
import com.tl.bjts.swgl.dzba.model.vo.file.FileViewPdfVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.*;
import com.tl.bjts.swgl.dzba.model.vo.inspect.back.InspectBackVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.daily.*;
import com.tl.bjts.swgl.dzba.model.vo.inspect.edit.InspectAvailableListVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.edit.InspectTaskOpenVO;
import com.tl.bjts.swgl.dzba.model.vo.interchange.InspectYjxxChangeVO;
import com.tl.bjts.swgl.dzba.model.vo.stat.StatInspectDailyMonthVO;
import com.tl.bjts.swgl.dzba.model.vo.stat.StatInspectDailySepVO;
import com.tl.bjts.swgl.dzba.model.vo.stat.StatInspectDailyVO;
import com.tl.bjts.swgl.dzba.service.IFileService;
import com.tl.bjts.swgl.dzba.service.IInspectDailyService;
import com.tl.bjts.swgl.dzba.service.ITaskService;
import com.tl.bjts.swgl.dzba.service.ddoc.ALYunOssHandle;
import com.tl.bjts.swgl.dzba.service.strategy.catalog.CatalogStrategyContext;
import com.tl.bjts.swgl.dzba.service.strategy.catalog.ICatalogStrategy;
import com.tl.bjts.swgl.dzba.utils.*;
import com.tl.bjts.swgl.general.service.TPCommonService;
import com.tl.bjts.swgl.general.util.TPSysDictTransferDoor;
import com.tl.common.ext.exception.TlBusinessException;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.utils.AnnoUtil;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.GsonUtils;
import com.tl.common.ext.utils.TlBeanUtils;
import com.tl.common.utils.SpringContextUtil;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tk.mybatis.mapper.entity.Example;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @描述: 日常审单核查服务实现类
 * @作者: likun
 * @时间: 2022/1/28 9:14
 */
@Service
public class InspectDailyServiceImpl extends TPSysDictTransferDoor implements IInspectDailyService {
    private  final Logger logger = LoggerFactory.getLogger(InspectServiceImpl.class);

    @Autowired
    private CommonService commonService;
    @Autowired
    InspectDailyMapper inspectDailyMapper;
    @Autowired
    InspectServiceImpl inspectOldService;
    @Autowired
    InspectYearServiceImpl inspectYearService;
    @Autowired
    ShxtMapper shxtMapper;
    @Autowired
    AppProperties appProperties;
    @Autowired
    ExamineBusinessProfileMapper examineBusinessProfileMapper;
    @Autowired
    TPCommonService tpCommonService;
    @Autowired
    ApplyProfileMapper applyProfileMapper;
    @Autowired
    EntryMainProfileMapper mainProfileMapper;
    @Autowired
    private CommonMapper commonMapper;
    @Autowired
    private ITaskService taskService;
    @Autowired
    private ALYunOssHandle aLYunOssHandle;
    @Autowired
    private CatalogSecondProfileMapper catalogSecondMapper;
    @Autowired
    private CatalogFileProfileMapper fileProfileMapper;
    @Autowired
    LocalCache localCache;
    @Autowired
    ApplyServiceImpl applyService;
    @Autowired
    YjWlxxService yjWlxxService;
    @Autowired
    IFileService fileService;
    @Autowired
    private InspectMapper inspectMapper;
    @Autowired
    YjxxDataProfileMapper yjxxDataProfileMapper;
    @Autowired
    InspectYjxxProfileMapper inspectYjxxProfileMapper;
    @Autowired
    InspectProjectProfileMapper inspectProjectProfileMapper;
    @Autowired
    InspectBusinessProfileMapper inspectBusinessProfileMapper;
    @Autowired
    private InspectBackProfileMapper inspectBackProfileMapper;
    @Autowired
    private InspectBackIndexProfileMapper inspectBackIndexProfileMapper;

    @Override
    public PageInfo listInspectDailyProcess(InspectDailyQueryDTO dailyQueryDTO) {
        //设置权限税务机关代码
        if(StringUtils.isBlank(dailyQueryDTO.getSwjgdm())){
            dailyQueryDTO.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dailyQueryDTO.setSwjgdm(TlUtils.getPreSwjgdm(dailyQueryDTO.getSwjgdm()));
        }

        // 设置为任务模式中的在办(非已审核)
        dailyQueryDTO.setStatusMode(TlConsUtilV2.INSPECT_DAILY_STATUSMODE_RW);
        dailyQueryDTO.setStatus(TlConsUtilV2.INSPECT_DAILY_STATUS_ZB);

        String czryMc = commonService.getCurrentUser().getCzryMc();

        // 日常审单核查在办-查询-获取列表
        List<InspectDailyProcessVO> inspectDailyProcessVOS =  inspectDailyMapper.listInspectDailyProcess(dailyQueryDTO);
        PageInfo pageInfo = dealPageInfo(inspectDailyProcessVOS);

        List<InspectDailyProcessVO> retList = new ArrayList<>();
        //特殊处理返回前端的一些显示
        if(!CollectionUtils.isEmpty(inspectDailyProcessVOS)){
            inspectDailyProcessVOS.stream().forEach( item ->{
                // 在办业务数
                Integer ywsWork = inspectDailyMapper.countInspectDailyProcess(item.getNsrsbh(),item.getSbywzl(),item.getSbnypc(),"ywsWork",czryMc);
                if (ywsWork.intValue() == 0){
                    return;
                }
                item.setYwsWork(ywsWork);

                // 核查业务数
                item.setYwsTotal(inspectDailyMapper.countInspectDailyProcess(item.getNsrsbh(),item.getSbywzl(),item.getSbnypc(),"ywsTotal",null));

                // 已上报业务数
                item.setYwsReport(inspectDailyMapper.countInspectDailyProcess(item.getNsrsbh(),item.getSbywzl(),item.getSbnypc(),"ywsReport",null));

                // 三新预警数
                item.setYjTotal(inspectDailyMapper.countInspectDailyProcess(item.getNsrsbh(),item.getSbywzl(),item.getSbnypc(),"yjTotal",null));
                // 总金额
                item.setJe(inspectDailyMapper.totalInspectDailyProcess(item.getNsrsbh(),item.getSbywzl(),item.getSbnypc(),"je"));
                // 总税额
                item.setSe(inspectDailyMapper.totalInspectDailyProcess(item.getNsrsbh(),item.getSbywzl(),item.getSbnypc(),"se"));
                // 获取某个所属期批次下的非“已审核”下的最小逾期时间
                item.setOverdule(inspectDailyMapper.minOverduleInspectDailyProcess(item.getNsrsbh(),item.getSbywzl(),item.getSbnypc()));

                item.setSbywzlName(CommonService.swywbDm2Name(item.getSbywzl()));
                Nsrxx nsrxx = commonService.getNsrxx(item.getNsrsbh());
                if (nsrxx != null){
                    item.setSwjgdm(nsrxx.getSwjgdm());
                    item.setSwjgmc(nsrxx.getSwjgjc());
                    item.setNsrmc(nsrxx.getNsrmc());
                    item.setQyhgdm(nsrxx.getQyhgdm());
                    item.setFlglcd(nsrxx.getGllb());
                }

                //  判断处理申报日期是否在单证备案开通之前
                /**
                 *  从单证备案登记表中获取审核时间，与申报日期进行比较，用于确定申报日期是否在单证备案开通之前标志
                 */
                ApplyProfile applyProfile = applyService.getEdocApplyByNsrsbh(item.getNsrsbh());
                Date applyTime = null;
                if (applyProfile != null) {
                    applyTime = applyProfile.getApplyTime();
                }
                Date sbrq = item.getSbrq();
                if (applyTime != null && sbrq != null && sbrq.before(applyTime)) {
                    item.setSbrqBeforeApply(TlConstUtil.WHETHER_YES);
                } else {
                    item.setSbrqBeforeApply(TlConstUtil.WHETHER_NO);
                }

                InspectDailyProcessVO dailyProcessVO = new InspectDailyProcessVO();
                BeanUtils.copyProperties(item,dailyProcessVO);
                retList.add(dailyProcessVO);
            });
        }
        pageInfo.setRows(retList);
        return pageInfo;
    }

    @Override
    public List<InspectDailyQueryVO> listInspectDailyQuery(InspectDailyQueryDTO dailyQueryDTO) {
        //设置权限税务机关代码
        if(StringUtils.isBlank(dailyQueryDTO.getSwjgdm())){
            dailyQueryDTO.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dailyQueryDTO.setSwjgdm(TlUtils.getPreSwjgdm(dailyQueryDTO.getSwjgdm()));
        }
        // 日常审单核查在办-查询-获取列表
        List<InspectDailyQueryVO> inspectDailyQueryVOS =  inspectDailyMapper.listInspectDailyQuery(dailyQueryDTO);
        /**
         * 状态-已退回，如果退回数量大于0，并且状态为已下达，前端展示为已退回
         */
        if (!CollectionUtils.isEmpty(inspectDailyQueryVOS)){
            inspectDailyQueryVOS.stream().forEach( item ->{
                //如果状态为已下达(已退回),
                if(TlConstUtil.INSPECT_STATUS_RELEASE_YES.equals(item.getStatus())  && item.getBackCount() != null && item.getBackCount() > 0){
                    item.setStatusName(TlConstUtil.INSPECT_STATUS_NAME_BACK);
                }
            });
        }
        return  inspectDailyQueryVOS;
    }

    @Override
    public Long countInspectDailyQuery(InspectDailyQueryDTO dailyQueryDTO) {
        //设置权限税务机关代码
        if(StringUtils.isBlank(dailyQueryDTO.getSwjgdm())){
            dailyQueryDTO.setSwjgdm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dailyQueryDTO.setSwjgdm(TlUtils.getPreSwjgdm(dailyQueryDTO.getSwjgdm()));
        }
        return inspectDailyMapper.listInspectDailyQuery_Stat(dailyQueryDTO);
    }

    @Override
    public InspectDailyBaseinfoVO getInspectDailyBaseinfo(InspectDailyBaseinfoDTO dailyBaseinfoDTO) {
        InspectDailyBaseinfoVO baseinfoVO = new InspectDailyBaseinfoVO();
        String nsrsbh = dailyBaseinfoDTO.getNsrsbh();
        String sbywzl = dailyBaseinfoDTO.getSbywzl();
        String sbnypc = dailyBaseinfoDTO.getSbnypc();

        baseinfoVO.setNsrsbh(nsrsbh);
        baseinfoVO.setSbywzl(CommonService.swywbDm2Name(sbywzl));
        baseinfoVO.setSbnypc(sbnypc);
        Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
        if (nsrxx != null){
            baseinfoVO.setNsrmc(nsrxx.getNsrmc());
            baseinfoVO.setSwjgmc(nsrxx.getSwjgjc());
        }

        // 在办业务数
        int ywsWork = dailyBaseinfoDTO.getYwsWork();
        /**
         * 在办业务数大于0表示在办
         */
        if (ywsWork > 0){
            baseinfoVO.setStatusName(TlConsUtilV2.INSPECT_DAILY_STATUS_ZB_CN);
        } else {
            baseinfoVO.setStatusName(TlConsUtilV2.INSPECT_DAILY_STATUS_BJ_CN);
        }
        baseinfoVO.setBalxName(dailyBaseinfoDTO.getBalxName());
        return baseinfoVO;
    }

    @Override
    public List<InspectDailyBusinessVO> listInspectDailyDetails(InspectDailyQueryDTO dailyQueryDTO) {
        String nsrsbh = dailyQueryDTO.getNsrsbh();
        String sbywzl = dailyQueryDTO.getSbywzl();
        String sbnypc = dailyQueryDTO.getSbnypc();
        if (StringUtils.isBlank(nsrsbh) || StringUtils.isBlank(sbywzl) || StringUtils.isBlank(sbnypc)){
            throw new BusinessException("请求参数不能为空");
        }

        // 设置下达人为当前登录人
        dailyQueryDTO.setReleaser(commonService.getCurrentUser().getCzryMc());

        // 模式为空时，默认为任务模式(在办)
        if (StringUtils.isBlank(dailyQueryDTO.getStatusMode())) {
            // 设置为任务模式中的在办(非已审核)
            dailyQueryDTO.setStatusMode(TlConsUtilV2.INSPECT_DAILY_STATUSMODE_RW);
            dailyQueryDTO.setStatus(TlConsUtilV2.INSPECT_DAILY_STATUS_ZB);
        }

        List<InspectDailyBusinessVO> businessVOS = inspectDailyMapper.listInspectDailyDetails(dailyQueryDTO);
        /**
         * 处理核查类型范围-转换为中文
         * 状态-已退回，如果退回数量大于0，并且状态为已下达，前端展示为已退回
         */
        if (!CollectionUtils.isEmpty(businessVOS)){
            businessVOS.stream().forEach( item ->{
                //处理核查类型范围，从代码转换为中文
                if (StringUtils.isNotBlank(item.getRange())){
                    item.setRangeName(inspectOldService.transferInspectRange(item.getRange()));
                }

                //如果状态为已下达(已退回),
                if(TlConstUtil.INSPECT_STATUS_RELEASE_YES.equals(item.getStatus())  && item.getBackCount() != null && item.getBackCount() > 0){
                    item.setStatusName(TlConstUtil.INSPECT_STATUS_NAME_BACK);
                }
            });
        }
        return businessVOS;
    }

    @Override
    public List<InspectSbnypcVO> listSbnypcFromJs(InspectGetSbnypcDTO dto) {
        // 申报年度
        String sbnd = dto.getSbnd();
        // 根据企业标识获取纳税人信息
        Nsrxx nsrxx = commonService.getNsrxxByQybs(dto.getQybs());
        String djxh = nsrxx.getDjxh();
        String tsjsfs = nsrxx.getTsjsfs();
        // 退税计算方式变更字段（不为空时，说明请求的是变跟前的数据，则优先使用）
        String tsjsfsChg = dto.getTsjsfsChg();
        if (StringUtils.isNotBlank(tsjsfsChg)) {
            tsjsfs = tsjsfsChg;
        }
        String sbywzl = TlConstUtil.SBYWBDM_WM_MTS;
        // 根据退税计算方式转换为申报业务种类
        if (TlConstUtil.JSMODE_SC_CODE.equals(tsjsfs)){
            sbywzl = TlConstUtil.SBYWBDM_SC_MDT;
        }

        List<InspectSbnypcVO> sbnypcVOS = new ArrayList<>();
        InspectDailyServiceImpl proxy=(InspectDailyServiceImpl) AopContext.currentProxy();

        // 如果传值申报年度，则取该年度所有的申报年月批次
        if (StringUtils.isNotBlank(sbnd)){
            sbnypcVOS = proxy.listSbnypcFromJs(djxh,sbywzl,sbnd);
        } else {
            // 显示的申报年月批次的条数
            Integer showLine = appProperties.getShowSbnypcLine();
            sbnypcVOS = proxy.listSbnypcFromJs(djxh,sbywzl,showLine);
        }
        return sbnypcVOS;
    }

    @Override
    public  List<InspectBusinessAvailableVO> listBusinessAvaiable(InspectBusinessAvailableDTO dto) {
        List<InspectBusinessAvailableVO>  businessAvailableVOS = new ArrayList<>();
        // 税号
        String nsrsbh = dto.getNsrsbh();
        // 申报年月批次
        String sbnypc = dto.getSbnypc();
        // 根据税号获取纳税人信息
        Nsrxx nsrxx = commonService.getNsrxxByQybs(nsrsbh);
        // 登记序号
        String djxh = nsrxx.getDjxh();
        // 退税计算方式
        String tsjsfs = nsrxx.getTsjsfs();
        // 退税计算方式变更字段（不为空时，说明请求的是变跟前的数据，则优先使用）
        String tsjsfsChg = dto.getTsjsfsChg();
        if (StringUtils.isNotBlank(tsjsfsChg)) {
            tsjsfs = tsjsfsChg;
        }
        // 所属时期(申报年月)
        String sssq = "";
        // 申报批次
        String sbpc = "";

        // 根据退税计算方式转换为申报业务种类
        String sbywzl = TlConstUtil.SBYWBDM_WM_MTS;
        if (TlConstUtil.JSMODE_SC_CODE.equals(tsjsfs)){
            sbywzl = TlConstUtil.SBYWBDM_SC_MDT;
        }

        /**
         * 申报年月批次不为空，抽取申报年月和申报批次
         */
        if (StringUtils.isNotBlank(sbnypc)){
            String [] sbnypcArr = sbnypc.split("-");
            sssq = sbnypcArr[0];
            sbpc = sbnypcArr[1];
        }

        /**
         *  组装查询出口业务的参数（使用1.0版本的dto）
         */
        InspectAvailableListDTO availableListDTO = new InspectAvailableListDTO();
        availableListDTO.setDjxh(djxh);
        availableListDTO.setSssq(sssq);
        availableListDTO.setSbpc(sbpc);
        availableListDTO.setCkbgdh(dto.getEntryId());
        availableListDTO.setCkrqq(dto.getCkrqq());
        availableListDTO.setCkrqz(dto.getCkrqz());
        availableListDTO.setSbnd(dto.getSbnd());
        availableListDTO.setSbxh(dto.getSbxh());
        availableListDTO.setGlh(dto.getGlh());
        availableListDTO.setSpdm(dto.getSpdm());
        availableListDTO.setGhfnsrsbh(dto.getGhfnsrsbh());
        availableListDTO.setPageNo(dto.getPageNo());
        availableListDTO.setPageSize(dto.getPageSize());


        // 查询结果是否包含过程表数据
        String includeGcb = TlConstUtil.WHETHER_YES;
        // 查询结果是否包含代理证明号数据
        String includeDlzmh = TlConstUtil.WHETHER_YES;

        // 年度单证核查时，查询结果不需要包含过程表数据和代理证明号数据
        if (StringUtils.isNotBlank(dto.getSbnd())){
            includeGcb = TlConstUtil.WHETHER_NO;
            includeDlzmh = TlConstUtil.WHETHER_NO;
        }

        ICatalogStrategy catalogStrategy = CatalogStrategyContext.getStrategy(TlConstUtil.BJTS_VERSION_4JS);
        List<InspectAvailableListVO> availableListVOS = catalogStrategy.inspectAvailableListV2(availableListDTO,sbywzl,includeGcb,includeDlzmh);
        if (availableListVOS == null || CollectionUtils.isEmpty(availableListVOS)){
            return null;
        }


        /**
         *  如果在日常审单核查业务表或者年度单证核查业务表中已经存在，这里过滤掉，不再展示给前端
         *  判断存在的依据：
         *  1、日常审单核查（根据nsrsbh+sbnypc查询edoc_examine_business表）
         *  2、年度单证核查(根据nsrsbh+sbnd查询edoc_inspect_project表，存在项目表时，根据项目序号查询edoc_inspect_business表)
         */
        // 日常审单核查
        if (StringUtils.isBlank(dto.getSbnd())){
            ExamineBusinessProfile businessProfileReq = new ExamineBusinessProfile();
            businessProfileReq.setNsrsbh(nsrsbh);
            if(StringUtils.isNotBlank(dto.getEntryId())){
                businessProfileReq.setEntryId(dto.getEntryId());
            }
            businessProfileReq.setVoidFlag(TlConsUtilV2.VOID_FLAG_WZF);
            List<ExamineBusinessProfile>  businessProfileList = examineBusinessProfileMapper.select(businessProfileReq);
            if (!CollectionUtils.isEmpty(businessProfileList)){
                List<String> entryIdList = businessProfileList.stream().map(ExamineBusinessProfile::getEntryId).collect(Collectors.toList());
                availableListVOS = availableListVOS.stream()
                        .filter(pe -> SnippetUtils.listContains(pe.getEntryId(), entryIdList) == -1).collect(Collectors.toList());
            }
        } else { // 年度单证核查
            InspectProjectProfile projectProfileReq = new InspectProjectProfile();
            projectProfileReq.setNsrsbh(nsrsbh);
            projectProfileReq.setYear(dto.getSbnd());
            InspectProjectProfile projectProfileRes = inspectProjectProfileMapper.selectOne(projectProfileReq);
            if (projectProfileRes != null){
                InspectBusinessProfile businessProfileReq = new  InspectBusinessProfile();
                businessProfileReq.setProjectId(projectProfileRes.getId());
                List<InspectBusinessProfile> businessProfileList = inspectBusinessProfileMapper.select(businessProfileReq);
                if (!CollectionUtils.isEmpty(businessProfileList)){
                    List<String> entryIdList = businessProfileList.stream().map(InspectBusinessProfile::getEntryId).collect(Collectors.toList());
                    availableListVOS = availableListVOS.stream()
                            .filter(pe -> SnippetUtils.listContains(pe.getEntryId(), entryIdList) == -1).collect(Collectors.toList());
                }
            }
        }
        // 组装返回的出口业务对象信息
        for (InspectAvailableListVO item : availableListVOS){
            InspectBusinessAvailableVO  businessAvailableVO = new InspectBusinessAvailableVO();
            BeanUtils.copyProperties(item,businessAvailableVO);
            businessAvailableVOS.add(businessAvailableVO);
        }
        return businessAvailableVOS;
    }

    @Override
    public String judgeSbnypcApply(JudgeSbnypcApplyDTO dto) {
        String nsrsbh = dto.getNsrsbh();
        Date sbrq = dto.getSbrq();
        /**
         * 申报年月批次是否在开通单证备案前 Y(是) N（否）
         */
        String judgeFlag = TlConstUtil.WHETHER_NO;
        /**
         *  从单证备案登记表中获取审核时间，与申报日期作比较
         */
        ApplyProfile applyProfile = applyService.getEdocApplyByNsrsbh(nsrsbh);
        if (applyProfile != null) {
            Date applyTime = applyProfile.getApplyTime();
            if (applyTime != null) {
                if (sbrq.before(applyTime)) {
                    judgeFlag = TlConstUtil.WHETHER_YES;
                }
            }
        }
        return judgeFlag;
    }

    @Override
    public List<IdVO> addDailyBusiness(InspectTaskAddDTO dto, String czryMc) {

        checkIsSingleWlhc(dto.getRange());
        // 税号
        String nsrsbh = dto.getNsrsbh();
        // 核查类型范围(以逗号隔开)
        String range = dto.getRange();
        List<InspectTaskAddDTO.AvailableAddDTO> availableAddDTOS = dto.getInspectDatas();
        // 根据税号获取纳税人信息
        Nsrxx nsrxx = commonService.getNsrxxByQybs(nsrsbh);
        /**
         * 处理备案类型 （0-数字化备案 1-纸质备案）
         *  如果在单证备案登记表中，则为数字化备案，否则为纸质备案
         */
        ApplyProfile  applyProfileRes = applyService.getEdocApplyByNsrsbh(nsrxx.getNsrsbh());
        if(applyProfileRes != null){
            nsrxx.setBalx(TlConsUtilV2.INSPECT_BALX_SZH);
        }else {
            nsrxx.setBalx(TlConsUtilV2.INSPECT_BALX_ZZ);
        }

        /**
         *  前置校验
         *  1、请求参数非空，最大长度
         *  2、日常审单核查业务表中：根据nsrsbh+sbywzl+sbnypc+entryid查询是否存在数据，如果存在，直接返回
         *  3、判断并生成报关单主表数据(edoc_entry_main)
         */
        for (InspectTaskAddDTO.AvailableAddDTO  availableAddDTO : availableAddDTOS){
            try{
                // 校验请求参数非空，最大长度
                AnnoUtil.checkParam(availableAddDTO);
                availableAddDTO.setQtxgzlMsg(dto.getQtxgzlMsg());
                availableAddDTO.setHwysdlclMsg(dto.getHwysdlclMsg());
            }catch (TlBusinessException te){
                throw new BusinessException(String.format("报关单号【%s】的%s",availableAddDTO.getEntryId(),te.getSubMsg()));
            }

            // 校验日常审单核查业务表唯一性
            checkUnique4DailyBusiness(nsrsbh,availableAddDTO.getSbywzl(),availableAddDTO.getSbnypc(),availableAddDTO.getEntryId());

            //判断并生成报关单主表数据(edoc_entry_main)
            inspectOldService.checkExistEntryMain(nsrsbh,availableAddDTO.getEntryId(),availableAddDTO.getSbywzl(),
                    availableAddDTO.getSbnypc(),false,TlConstUtil.WHETHER_YES,TlConstUtil.WHETHER_YES);
        }

        // 生成预警信息数据
        // 获取局端bjts同户名前缀
        String dbUserBjts = appProperties.getDbUserBjts();
        BigDecimal nsrdzdah = commonMapper.getNsrdzdahByNsrsbh(nsrsbh, dbUserBjts);
        List<InspectYjxxProfile> inspectYjxxProfiles = new ArrayList<>();

        // 退税计算方式
        String tsjsfs = nsrxx.getTsjsfs();
        // 退税计算方式变更字段（不为空时，说明请求的是变跟前的数据，则优先使用）
        String tsjsfsChg = dto.getTsjsfsChg();
        if (StringUtils.isNotBlank(tsjsfsChg)) {
            tsjsfs = tsjsfsChg;
        }

        // 生产企业标识
        boolean scqyCheck = TlConstUtil.JSMODE_SC_CODE.equals(tsjsfs);
        for (InspectTaskAddDTO.AvailableAddDTO  addDTO : availableAddDTOS){
            List<InspectYjxxProfile> itemList = generateInspectYjxx(nsrxx.getDjxh(),nsrdzdah,addDTO.getSbywzl(),addDTO.getSbnypc(),addDTO.getEntryId());
            if (itemList != null && !CollectionUtils.isEmpty(itemList)){
                inspectYjxxProfiles.addAll(itemList);
                addDTO.setYjsl(itemList.size());
            }else {
                addDTO.setYjsl(0);
            }

            /**
             *校正核查类型范围，并把结果写入到核查数据中
             * 特别注意：单笔18位报关单是否包含新增业务说明表，根据itemList进行判断，如果itemList不为空，代表包含
             */
            String targetRange = correctingRange(scqyCheck,range,addDTO.getYwlxCode(),!CollectionUtils.isEmpty(itemList),  false);
            if (StringUtils.isNotBlank(targetRange)){
                dto.setRange(targetRange);
            }else {
                dto.setRange(range);
            }
            addDTO.setRange(targetRange);
        }

        // 执行生成日常审单核查业务
        InspectDailyServiceImpl proxy=(InspectDailyServiceImpl) AopContext.currentProxy();
        return proxy.addDailyBusinessExecutor(nsrxx,availableAddDTOS,inspectYjxxProfiles, czryMc, tsjsfsChg);
    }

    /**
     *  生成或获取日常审单预警信息
     * @param djxh 登记序号
     * @param nsrdzdah 纳税人电子档案号
     * @param sbywzl 申报业务种类
     * @param sbnypc 申报年月批次
     * @param entryId 18位报关单号
     * @return
     */
    public List<InspectYjxxProfile> generateInspectYjxx(String djxh, BigDecimal nsrdzdah, String sbywzl, String sbnypc, String entryId){
        if (StringUtils.isBlank(djxh) || StringUtils.isBlank(sbywzl) || StringUtils.isBlank(sbnypc) || StringUtils.isBlank(entryId) || nsrdzdah == null){
            return null;
        }
        // 返回的列表数据
        List<InspectYjxxProfile> retList = new ArrayList<>();

        String [] sbnypcArr = sbnypc.split("-");
        String sssq = sbnypcArr[0];
        Integer sbpc = Integer.valueOf(sbnypcArr[1]);
        // 根据nsrdzdah + 申报业务种类代码 + 所属时期 + 申报批次获取申报id
        String dbUserBjts = appProperties.getDbUserBjts();
        Long sbid = commonMapper.getSbidBySssqSbpc(nsrdzdah,sbywzl,sssq,String.valueOf(sbpc), dbUserBjts);
        if (sbid == null){
            return null;
        }

        // 存在预警信息列表数据
        List<YjxxDataProfile> yjxxDataProfiles = new ArrayList<>();

        InspectDailyServiceImpl proxy=(InspectDailyServiceImpl) AopContext.currentProxy();
        /**
         * 根据申报业务种类获取预警信息需要的数据
         * 外贸免退回: 商品代码、供货方税号
         * 生产免抵退：商品代码
         */
        if (TlConstUtil.SBYWBDM_WM_MTS.equals(sbywzl)){
            // 获取外贸免退税预警信息需要的商品代码(已去重)
            List<String> yjxxWmmtsSpdms = proxy.listDailyYjxxWmmts4Spdm(djxh,sssq,sbpc,entryId);
            if (!CollectionUtils.isEmpty(yjxxWmmtsSpdms)){
                for (String spdm : yjxxWmmtsSpdms){
                    // 根据sbid+nsrdzdah+yjcode+zbcode+yjobject=spdm（取前6位）查询预警信息表中是否存在预警数据
                    if (StringUtils.isNotBlank(spdm) ){
                        YjxxDataProfile spdmProfile = new YjxxDataProfile();
                        spdmProfile.setSbid(sbid);
                        spdmProfile.setNsrdzdah(nsrdzdah);
                        spdmProfile.setYjcode(TlConsUtilV2.YJXX_TYPE_101);
                        spdmProfile.setZbcode(TlConsUtilV2.YJXX_ZBCODE_XXSP);
                        // 外贸新增商品代码，预警表中存储的是商品代码前6位
                        String spdmYj = (spdm.length() >= 6 ? spdm.substring(0,6) : spdm);
                        spdmProfile.setYjObject(spdmYj);
                        List<YjxxDataProfile> spdmYjxxList = yjxxDataProfileMapper.select(spdmProfile);

                        if (!CollectionUtils.isEmpty(spdmYjxxList)){
                            yjxxDataProfiles.addAll(spdmYjxxList);
                        }
                    }
                }
            }

            // 获取外贸免退税预警信息需要的供货方税号(已去重)
            List<String> yjxxWmmtsGhfnsrsbhs = proxy.listDailyYjxxWmmts4Ghfnsrsbh(djxh,sssq,sbpc,entryId);
            if (!CollectionUtils.isEmpty(yjxxWmmtsGhfnsrsbhs)){
                for (String ghfnsrsbh : yjxxWmmtsGhfnsrsbhs){
                    // 根据sbid+srdzdah+yjcode+zbcode+yjobject=ghfnsrsbh查询预警信息表中是否存在预警数据
                    if (StringUtils.isNotBlank(ghfnsrsbh)){
                        YjxxDataProfile ghfnsrsbhProfile = new YjxxDataProfile();
                        ghfnsrsbhProfile.setSbid(sbid);
                        ghfnsrsbhProfile.setNsrdzdah(nsrdzdah);
                        ghfnsrsbhProfile.setYjcode(TlConsUtilV2.YJXX_TYPE_102);
                        ghfnsrsbhProfile.setZbcode(TlConsUtilV2.YJXX_ZBCODE_XXGHF);
                        ghfnsrsbhProfile.setYjObject(ghfnsrsbh);
                        List<YjxxDataProfile> ghfnsrsbhYjxxList = yjxxDataProfileMapper.select(ghfnsrsbhProfile);
                        if (!CollectionUtils.isEmpty(ghfnsrsbhYjxxList)){
                            yjxxDataProfiles.addAll(ghfnsrsbhYjxxList);
                        }
                    }
                }
            }
        } else {
            List<String>  yjxxScmdts = proxy.listDailyYjxxScmts(djxh,sssq,entryId);
            if (CollectionUtils.isEmpty(yjxxScmdts)){
                return null;
            }
            for (String spdm : yjxxScmdts){
                // 根据sbid+nsrdzdah+yjcode+zbcode+yjobject=spdm(取前8位)查询预警信息表中是否存在预警数据
                if (StringUtils.isNotBlank(spdm)){
                    YjxxDataProfile spdmProfile = new YjxxDataProfile();
                    spdmProfile.setSbid(sbid);
                    spdmProfile.setNsrdzdah(nsrdzdah);
                    spdmProfile.setYjcode(TlConsUtilV2.YJXX_TYPE_101);
                    spdmProfile.setZbcode(TlConsUtilV2.YJXX_ZBCODE_XXSP);
                    // 生产新增商品代码，预警表中存储的是商品代码前8位
                    String spdmYj = (spdm.length() >= 8 ? spdm.substring(0,8) : spdm);
                    spdmProfile.setYjObject(spdmYj);
                    List<YjxxDataProfile> spdmYjxxList = yjxxDataProfileMapper.select(spdmProfile);
                    if (!CollectionUtils.isEmpty(spdmYjxxList)){
                        yjxxDataProfiles.addAll(spdmYjxxList);
                    }
                }
            }
        }

        /**
         *  生成单证核查预警信息
         */
        if (!CollectionUtils.isEmpty(yjxxDataProfiles)){
            for (YjxxDataProfile yjxxDataProfile : yjxxDataProfiles){
                InspectYjxxProfile inspectYjxxProfile = new InspectYjxxProfile();
                BeanUtils.copyProperties(yjxxDataProfile,inspectYjxxProfile);
                inspectYjxxProfile.setId(null);
                inspectYjxxProfile.setYjId(BigDecimal.valueOf(yjxxDataProfile.getId()));
                inspectYjxxProfile.setYjSbid(BigDecimal.valueOf(yjxxDataProfile.getSbid()));
                inspectYjxxProfile.setYjTime(yjxxDataProfile.getCjDate());
                inspectYjxxProfile.setEntryId(entryId);
                retList.add(inspectYjxxProfile);
            }
        }
        return retList;
    }

    /**
     *  获取外贸免退税预警信息需要的商品代码(已去重)
     * @param djxh 登记序号
     * @param sssq 所属时期
     * @param sbpc 申报批次
     * @param entryId 18位报关单号或代理证明号
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    List<String> listDailyYjxxWmmts4Spdm(String djxh, String sssq, Integer sbpc, String entryId){
        return shxtMapper.listDailyYjxxWmmts4Spdm(djxh,sssq,sbpc,entryId);
   }

    /**
     *  获取外贸免退税预警信息需要的供货方纳税人识别号(已去重)
     * @param djxh 登记序号
     * @param sssq 所属时期
     * @param sbpc 申报批次
     * @param entryId 18位报关单号或代理证明号
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    List<String> listDailyYjxxWmmts4Ghfnsrsbh(String djxh, String sssq, Integer sbpc, String entryId){
        return shxtMapper.listDailyYjxxWmmts4Ghfnsrsbh(djxh,sssq,sbpc,entryId);
    }

    /**
     *   获取生产免抵退预警信息需要的重要数据
     * @param djxh 登记序号
     * @param sssq 所属时期
     * @param entryId 18位报关单号或代理证明号
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    List<String> listDailyYjxxScmts(String djxh, String sssq, String entryId){
        return shxtMapper.listDailyYjxxScmts(djxh,sssq,entryId);
    }

    @Override
    public InspectTaskOpenVO viewDailyBusiness(IdDTO dto) {
        InspectTaskOpenVO taskOpenVO = new InspectTaskOpenVO();
        // 日常审单核查业务序号
        Long id = dto.getId();
        ExamineBusinessProfile profileRequest = new ExamineBusinessProfile();
        profileRequest.setId(BigDecimal.valueOf(id));
        ExamineBusinessProfile profileResponse = examineBusinessProfileMapper.selectByPrimaryKey(id);
        if (profileResponse == null){
            throw new BusinessException(String.format("序号%s不存在日常审单任务",id));
        }
        String nsrsbh = profileResponse.getNsrsbh();
        //根据企业标识查询用户信息
        Nsrxx nsrxx = commonService.getNsrxxByQybs(nsrsbh);
        InspectTaskOpenVO.InspectOpenNsrxxVO nsrxxVO = new InspectTaskOpenVO().new InspectOpenNsrxxVO();
        BeanUtils.copyProperties(nsrxx,nsrxxVO);

        // 校正联系人信息(联系人、联系电话、经营地址)
        inspectOldService.correctLxrInfo(nsrxx);

        //退税计算方式代码转中文
        nsrxxVO.setTsjsfsName(commonService.tsjsfs2Name(nsrxxVO.getTsjsfs()));
        nsrxxVO.setLxr(nsrxx.getLxr());
        nsrxxVO.setLxrDh(nsrxx.getLxrDh());
        nsrxxVO.setJydz(nsrxx.getJydz());
        taskOpenVO.setNsrxx(nsrxxVO);

        // 处理核查单证类型范围
        taskOpenVO.setRange(profileResponse.getRange());

        //处理出口业务数据
        InspectTaskOpenVO.InspectOpenBusinessVO businessVO = new InspectTaskOpenVO().new InspectOpenBusinessVO();
        businessVO.setSbnypc(profileResponse.getSbnypc());
        businessVO.setTmse(profileResponse.getSe());
        businessVO.setEntryId(profileResponse.getEntryId());
        // 处理出口业务数据中的报关单数据
        HgbgdInfo hgbgdInfo = getHgbgdInfo(nsrsbh,nsrxx.getDjxh(),profileResponse.getEntryId());
        if (hgbgdInfo != null){
            BeanUtils.copyProperties(hgbgdInfo,businessVO);
        }
        taskOpenVO.setBusiness(businessVO);

        // 处理额外消息（审核结果、审核意见、备注）
        InspectTaskOpenVO.InspectOpenExtraVO extraVO = new InspectTaskOpenVO().new InspectOpenExtraVO();
        extraVO.setNote(profileResponse.getNote());
        extraVO.setExamineResult(CommonService.examineResultCode2Name(profileResponse.getExamineResult()));
        extraVO.setExamineNote(profileResponse.getExamineNote());
        extraVO.setBalx(profileResponse.getBalx());
        extraVO.setQtxgzlMsg(profileResponse.getQtxgzlMsg());
        extraVO.setHwysdlclMsg(profileResponse.getHwysdlclMsg());
        taskOpenVO.setExtra(extraVO);

        if(profileResponse.getRange().contains(TlConstUtil.DZLX_WLXX)){
            taskOpenVO.setWlxxVO(yjWlxxService.getWlxx(nsrxx.getDjxh(), profileResponse.getEntryId()));
        }
        return taskOpenVO;
    }

    @Override
    @Transactional
    public int saveDailyBusiness(InspectBusinessSaveDTO dto) {

        checkIsSingleWlhc(dto.getRange());

        ExamineBusinessProfile profile = new ExamineBusinessProfile();
        profile.setId(BigDecimal.valueOf(dto.getId()));
        profile.setRange(dto.getRange());
        profile.setNote(dto.getNote());
        profile.setQtxgzlMsg(dto.getQtxgzlMsg());
        profile.setHwysdlclMsg(dto.getHwysdlclMsg());
        return examineBusinessProfileMapper.updateByPrimaryKeySelective(profile);
    }

    @Override
    public void releaseSingleDailyBusiness(DailyReleaseSingleDTO dto) {
        /**
         * 执行前置校验
         */
        ExamineBusinessProfile profile = checkReleaseDailyBusinessPre(dto);

        // 执行一次三新预警的更新
        // 获取局端bjts同户名前缀
        String dbUserBjts = appProperties.getDbUserBjts();
        BigDecimal nsrdzdah = commonMapper.getNsrdzdahByNsrsbh(profile.getNsrsbh(), dbUserBjts);
        List<InspectYjxxProfile> inspectYjxxProfiles = new ArrayList<>();
        //根据企业标识查询用户信息
        Nsrxx nsrxx = commonService.getNsrxxByQybs(profile.getNsrsbh());
        List<InspectYjxxProfile> itemList = generateInspectYjxx(nsrxx.getDjxh(),nsrdzdah,profile.getSbywzl(),profile.getSbnypc(),profile.getEntryId());
        if (itemList != null && !CollectionUtils.isEmpty(itemList)){
            inspectYjxxProfiles.addAll(itemList);
        }

        // 为了确保核查类型范围的合规性，这里对其进行重置

        String tsjsfs = nsrxx.getTsjsfs();
        // 退税计算方式变更字段（不为空时，说明请求的是变跟前的数据，则优先使用）
        String tsjsfsChg = profile.getTsjsfsChg();
        if (StringUtils.isNotBlank(tsjsfsChg)) {
            tsjsfs = tsjsfsChg;
        }
        // 生产企业标识
        boolean scqyCheck = TlConstUtil.JSMODE_SC_CODE.equals(tsjsfs);
        String targetRange = correctingRange(scqyCheck,profile.getRange(),profile.getYwlxCode(),!CollectionUtils.isEmpty(itemList) , false);
        if (StringUtils.isNotBlank(targetRange)){
            dto.setRange(targetRange);
        }else {
            dto.setRange(profile.getRange());
        }

        // 执行下达核心逻辑
        InspectDailyServiceImpl proxy=(InspectDailyServiceImpl) AopContext.currentProxy();
        proxy.releaseDailyBusinessExecutor(dto,inspectYjxxProfiles);

        // 如果未开通数字化单证备案，提示给企业
        if (TlConsUtilV2.INSPECT_BALX_ZZ.equals(dto.getBalx())){
            throw new BusinessException(String.format("温馨提醒:企业%s未开通数字化单证备案，无法在线下达审单任务",dto.getNsrmc()));
        }
    }

    @Override
    public void withdrawSingleDailyBusiness(IdDTO dto) {
        /**
         * 执行前置校验
         */
        ExamineBusinessProfile profile = checkWithdrawDailyBusinessPre(dto.getId());
        // 执行作废的核心逻辑
        InspectDailyServiceImpl proxy= (InspectDailyServiceImpl) AopContext.currentProxy();
        proxy.withdrawDailyBusinessExecutor(dto.getId(),profile);
    }

    @Override
    public void backSingleDailyBusiness(InspectBackSingleDTO dto,String czryMc) {
        /**
         * 执行前置校验
         */
        ExamineBusinessProfile profile = checkBackDailyBusinessPre(dto.getId(),czryMc);

        // 执行一次三新预警的更新
        // 获取局端bjts同户名前缀
        String dbUserBjts = appProperties.getDbUserBjts();
        BigDecimal nsrdzdah = commonMapper.getNsrdzdahByNsrsbh(profile.getNsrsbh(), dbUserBjts);
        List<InspectYjxxProfile> inspectYjxxProfiles = new ArrayList<>();
        //根据企业标识查询用户信息
        Nsrxx nsrxx;
        if(!TlConstUtil.RPC_FLAG.equals(czryMc)){
             nsrxx = commonService.getNsrxxByQybs(profile.getNsrsbh());
        }else {
             nsrxx = commonService.getNsrxxV2(profile.getNsrsbh());
        }
        List<InspectYjxxProfile> itemList = generateInspectYjxx(nsrxx.getDjxh(),nsrdzdah,profile.getSbywzl(),profile.getSbnypc(),profile.getEntryId());
        if (itemList != null && !CollectionUtils.isEmpty(itemList)){
            inspectYjxxProfiles.addAll(itemList);
        }

        /**
         *  生成核查任务退税数据
         *  2022-12-14  likun
         */
        InspectBackDB backDB = generateInspectBackInfo(profile.getNsrsbh(), profile.getEntryId(), TlConsUtilV2.HCLX_DAILY, dto.getId(), dto.getBackReason());

        // 执行退回的核心逻辑
        InspectDailyServiceImpl proxy= (InspectDailyServiceImpl) AopContext.currentProxy();
        proxy.backDailyBusinessExecutor(dto,profile,inspectYjxxProfiles, backDB);
    }

    /**
     *  生成核查任务退税数据
     *  包含退回表数据、退回文件索引数据
     * @param nsrsbh 税号
     * @param entryId 报关单号
     * @param hclx 核查类型
     * @param inspectNo 核查序号
     * @param backReason 退回原因
     * @return 核查任务退税数据
     */
    public InspectBackDB generateInspectBackInfo(String nsrsbh, String entryId, String hclx, Long inspectNo, String backReason) {
        /**
         *  生成核查任务退回数据
         */
        InspectBackProfile backProfile = generateInspectBack(nsrsbh, entryId, hclx, inspectNo, backReason);
        if (backProfile == null) {
            logger.warn("核查任务退回,未生成退回表数据,nsrsbh:{}-entryId:{}-hclx:{}-inspectNo:{}-backReason:{}",
                    nsrsbh, entryId, hclx, inspectNo, backReason);
            return null;
        }
        /**
         *  生成核查任务退回文件索引数据列表
         */
        List<InspectBackIndexProfile> backIndexList = generateInspectBackIndexList(nsrsbh, entryId, backProfile.getId());
        if (CollectionUtils.isEmpty(backIndexList)) {
            logger.warn("核查任务退回,未生成退回文件索引数据,nsrsbh:{}-entryId:{}-hclx:{}-inspectNo:{}-backReason:{}",
                    nsrsbh, entryId, hclx, inspectNo, backReason);
            return null;
        }
        InspectBackDB backDB = new InspectBackDB();
        backDB.setBack(backProfile);
        backDB.setBackIndexList(backIndexList);
        return backDB;
    }

    /**
     *  生成核查任务退回数据
     * @param nsrsbh 税号
     * @param entryId 报关单号
     * @param hclx 核查类型  1:日常审单 2:年度核查
     * @param inspectNo 核查序号
     * @param backReason 退回原因
     * @return 核查任务退回数据
     */
    public InspectBackProfile generateInspectBack(String nsrsbh, String entryId, String hclx, Long inspectNo, String backReason) {
        Date currentDate = CommonService.getCurrentTime();
        InspectBackProfile backProfile = new InspectBackProfile();
        // 获取核查任务退税表主键记录id
        Long backId = tpCommonService.nextVal(TlConstUtil.TABLE_INSEPCT_BACK);
        backProfile.setId(BigDecimal.valueOf(backId));
        backProfile.setHclx(hclx);
        backProfile.setInspectNo(BigDecimal.valueOf(inspectNo));
        backProfile.setNsrsbh(nsrsbh);
        backProfile.setEntryId(entryId);
        if(StringUtils.isNotBlank(CommonService.getFlag())){
            backProfile.setReturnee(CommonService.getFlag());
        }else {
            backProfile.setReturnee(commonService.getCurrentUser().getCzryMc());
        }
        backProfile.setBackReason(backReason);
        backProfile.setBackTime(currentDate);
        backProfile.setCjsj(currentDate);
        backProfile.setXgsj(currentDate);
        return backProfile;
    }

    /**
     *  生成核查任务退回文件索引数据列表
     * @param nsrsbh 税号
     * @param entryId 报关单号
     * @param backId 核查任务退回表id
     * @return 核查任务退回文件索引数据列表
     */
    public List<InspectBackIndexProfile> generateInspectBackIndexList(String nsrsbh, String entryId, BigDecimal backId) {
        Date currentDate = CommonService.getCurrentTime();
        // 根据税号和报关单号查询用于退回的单证文件信息列表
        List<InspectBackIndexProfile> backIndexList = inspectDailyMapper.selectFileIndexForBack(nsrsbh, entryId);
        if (CollectionUtils.isEmpty(backIndexList)) {
            return null;
        }
        // 赋值文件路径等字段
        for (InspectBackIndexProfile profile : backIndexList) {
            profile.setId(BigDecimal.valueOf(tpCommonService.nextVal(TlConstUtil.TABLE_INSEPCT_BACK_INDEX)));
            profile.setBackId(backId);
            profile.setCjsj(currentDate);
            profile.setXgsj(currentDate);
            // 获取文件路径
            FileViewPdfDTO dto = new FileViewPdfDTO();
            dto.setBizKey(profile.getEdocId().longValue());
            dto.setBizType(TlConstUtil.BUSITYPE_INSPECT);
            FileViewPdfVO vo = fileService.viewPdf(dto);
            if(vo != null){
                profile.setFileUrl(vo.getFileUrl());
            }
        }
        return backIndexList;
    }

    @Override
    public List<InspectBackPreVO> listBackInspectBusinessPre(InspectBackPreDTO dto) {
        // 退回类型，日常审单为daily，年度单证核查为year
        String backType = dto.getBackType();
        // 以逗号隔开,如果backType=daily,则是日常审单核查业务序号，如果backType=year，则为年度单证核查业务序号
        String ids = dto.getIds();
        String[] idArr = ids.split(",");

        List<InspectBackPreVO> backPreVOS = new ArrayList<>();
        for (String idStr : idArr) {
            InspectBackPreVO backPreVO = new InspectBackPreVO();
            Long id = Long.parseLong(idStr);
            backPreVO.setId(id);
            if (TlConsUtilV2.INSPECT_TYPE_DAILY.equals(backType)) { // 日常审单核查
                ExamineBusinessProfile profile = getIfExistExamineBusiness(id);
                backPreVO.setEntryId(profile.getEntryId());
                backPreVO.setNsrsbh(profile.getNsrsbh());
                backPreVO.setQtxgzlMsg(profile.getQtxgzlMsg());
                backPreVO.setHwysdlclMsg(profile.getHwysdlclMsg());
            } else if (TlConsUtilV2.INSPECT_TYPE_YEAR.equals(backType)) { // 年度单证核查
                InspectBusinessProfile profile = inspectYearService.getIfExistInspectBusiness(id);
                InspectProjectProfile projectProfile = inspectYearService.getIfExistInspectProject(profile.getProjectId().longValue());
                backPreVO.setEntryId(profile.getEntryId());
                backPreVO.setNsrsbh(projectProfile.getNsrsbh());
            }
            backPreVOS.add(backPreVO);
        }
        // 获取审核意见
        for (InspectBackPreVO backPreVO : backPreVOS) {
            backPreVO.setBackReason(getResultStateFromDzzs(backPreVO.getNsrsbh(),backPreVO.getEntryId()));
        }
        return backPreVOS;
    }

    /**
     * 校验当前操作人是否可以操作
     * 通过当前操作人与下达人做比较
     * 核查退回、核查撤回、审核结束需要校验
     * @param releaser 下达人
     * @param currentUser 当前操作人
     */
    @Override
    public void checkOpRight(Long inspectNo,String releaser,String currentUser,String opName){
        if(StringUtils.isBlank(releaser) || StringUtils.isBlank(currentUser)){
            return;
        }
        if(!releaser.equals(currentUser)){
            throw new BusinessException("序号【" + inspectNo + "】的下达人是" + releaser + ",您无权对该笔业务" + opName + ",请检查。");
        }
    }

    @Override
    public List<ReleaserVO> listReleaser(SwjgdmDTO dto) {
        String swjgdm = dto.getSwjgdm();
        // 权限税务机关代码
        String qxdm = TlUtils.getPreSwjgdm(commonService.getQxdm());
        //设置权限税务机关代码
        if(StringUtils.isNotBlank(swjgdm)){
            qxdm = TlUtils.getPreSwjgdm(swjgdm);
        }
        return inspectDailyMapper.listReleaser(qxdm);
    }

    @Override
    public List<InspectBackVO> listInspectBack(QueryInsepctBackDTO dto) {
        // 根据核查类型和核查序号倒序查询数据
        Example example = new Example(InspectBackProfile.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("hclx", dto.getHclx())
                .andEqualTo("inspectNo", BigDecimal.valueOf(dto.getInspectNo()));
        example.setOrderByClause("back_time desc");
        List<InspectBackProfile> backProfiles = inspectBackProfileMapper.selectByExample(example);
        if (CollectionUtils.isEmpty(backProfiles)) {
            return null;
        }
        List<InspectBackVO> list = new ArrayList<>();
        for (InspectBackProfile profile : backProfiles) {
            InspectBackVO backVO = new InspectBackVO();
            TlBeanUtils.copyPropertiesIgnoreNull(profile, backVO);
            backVO.setId(profile.getId().longValue());
            list.add(backVO);
        }
        return list;
    }

    @Override
    public DzbaClientCatalogFileVo viewBackFile(Long id) {
        DzbaClientCatalogFileVo dzbaClientCatalogFileVo = new DzbaClientCatalogFileVo();
        InspectBackProfile query = new InspectBackProfile();
        query.setId(BigDecimal.valueOf(id));
        InspectBackProfile result = inspectBackProfileMapper.selectByPrimaryKey(query);
        if (result == null) {
            throw new BusinessException("不存在退回数据");
        }
        String nsrsbh = result.getNsrsbh();
        String entryId = result.getEntryId();
        EntryMainProfile mainProfileRequest = new EntryMainProfile();
        mainProfileRequest.setNsrsbh(nsrsbh);
        mainProfileRequest.setEntryId(entryId);
        EntryMainProfile mainProfileResponse = mainProfileMapper.selectOne(mainProfileRequest);

        //根据备案业务主键查询业务信息
        if(mainProfileResponse != null){
            BeanUtils.copyProperties(mainProfileResponse,dzbaClientCatalogFileVo);
            dzbaClientCatalogFileVo.setBname(entryId);
        }else{
            throw new BusinessException("核查序号【" + result.getInspectNo() +"】不存在报关单/代理证明号=" + entryId + "的业务数据V2");
        }
        /**
         * 处理核查序号和显示模式
         */
        dzbaClientCatalogFileVo.setInspectNo(result.getInspectNo().longValue());
        dzbaClientCatalogFileVo.setMode(TlConstUtil.DZZS_MODE_VIEW);

        //根据税务机关代码获取数据库单证字典类型
        List<DmCatalog> list = (List<DmCatalog>) localCache.getValue(commonService.getCurrentUser().getSwjgDm(),LocalCache.CATALOG);

        //遍历单证字典，设置为文件目录
        List<DzbaClientCatalogFileVo.Catalog> voList = new ArrayList<>();

        //获取所有文件信息
        InspectBackIndexProfile indexQuery = new InspectBackIndexProfile();
        indexQuery.setBackId(result.getId());
        List<InspectBackIndexProfile> backIndexList = inspectBackIndexProfileMapper.select(indexQuery);
        if (CollectionUtils.isEmpty(backIndexList)) {
            //没有文件，目录结构为空
            return null;
        }

        list.forEach(dict->{
            //筛选移除一级目录
            if(dict.getCode().length()>1 && isExistFile4Back(backIndexList,dict.getCode())){
                //单证标志 0-必备1-市县局要求必备2-非必备
                DzbaClientCatalogFileVo.Catalog vo = new DzbaClientCatalogFileVo.Catalog();
                vo.setId(dict.getCode());//字典代码
                vo.setType(TlConstUtil.CATALOG_TYPE_DICT);//文件夹
                vo.setPcode(dict.getPcode());
                vo.setTitle(dict.getName());
                vo.setReadonly(true);//只读，不可编辑
                voList.add(vo);
            }
        });

        //遍历单证类型字典，生成目录信息
        List<DzbaClientCatalogFileVo.Catalog> tree = getCatalogTree4Back(voList,backIndexList);
        dzbaClientCatalogFileVo.setData(tree);
        return dzbaClientCatalogFileVo;
    }

    /**
     * 获取核查任务退回记录的树形结构数据
     * <p>
     * 该方法用于查询指定纳税人核查任务退回的单证文件信息,并以树形结构返回。
     * 树形结构按照单证大类 -> 单证类型 -> 文件信息的层级组织。
     * 备案单证(代码以"01"开头)默认选中且不可编辑,其他单证类型不可编辑但可根据实际退回情况选中。
     * </p>
     *
     * @param dto 核查任务退回树形查询条件,必须包含:
     *            - id: 核查任务退回记录ID
     *            - nsrsbh: 纳税人识别号
     * @return List<InspectTreeVO> 树形结构的单证文件列表,包含:
     *         - 单证大类节点(如报关单、进货凭证等)
     *         - 每个大类下的单证类型子节点
     *         - 每个单证类型下的具体文件信息
     *         如果没有可用的单证大类则返回null
     * @throws BusinessException 当不存在核查任务退回记录或没有单证文件数据时抛出业务异常
     */
    @Override
    public List<InspectTreeVO> inspectBackTree(InspectBackTreeDTO dto) {
        InspectBackProfile query = new InspectBackProfile();
        query.setId(BigDecimal.valueOf(dto.getId()));
        InspectBackProfile result = inspectBackProfileMapper.selectByPrimaryKey(query);
        if (result == null) {
            throw new BusinessException("不存在核查任务退回记录");
        }

        //获取所有文件信息
        InspectBackIndexProfile indexQuery = new InspectBackIndexProfile();
        indexQuery.setBackId(result.getId());
        List<InspectBackIndexProfile> backIndexList = inspectBackIndexProfileMapper.select(indexQuery);
        if (CollectionUtils.isEmpty(backIndexList)) {
            throw new BusinessException("不存在核查任务退回记录的单证文件数据");
        }

        String nsrsbh = dto.getNsrsbh();
        Nsrxx nsrxx = commonService.getNsrxxByQybs(nsrsbh);
        if (nsrxx == null || StringUtils.isBlank(nsrxx.getSwjgdm())) {
            throw new BusinessException("无法获取纳税人税务机关信息");
        }

        // 查询单证大类
        List<InspectTreeNodeVO> treeNodeVOS = inspectMapper.inspectTree(nsrxx.getSwjgdm(), "0");
        if (CollectionUtils.isEmpty(treeNodeVOS)) {
            return Collections.emptyList();
        }

        // 使用Set提升查询效率，并过滤掉null值
        Set<String> edocTypeSet = backIndexList.stream()
                .map(InspectBackIndexProfile::getEdocType)
                .filter(StringUtils::isNotBlank)
                .collect(Collectors.toSet());

        // 获取单证类型对应的单证信息
        Map<String, List<InspectBackIndexProfile>> edocTypeMap = backIndexList.stream()
                .collect(Collectors.groupingBy(InspectBackIndexProfile::getEdocType));

        List<InspectTreeVO> inspectTreeVOs = new ArrayList<>();
        for (InspectTreeNodeVO treeNode : treeNodeVOS) {
            InspectTreeVO inspectTreeVO = buildInspectTreeVO(treeNode, edocTypeSet, edocTypeMap, nsrxx.getSwjgdm(), nsrsbh);
            if (inspectTreeVO != null) {
                inspectTreeVOs.add(inspectTreeVO);
            }
        }

        return inspectTreeVOs;
    }

    /**
     * 查看核查任务退回记录的单证文件PDF
     * <p>
     * 该方法根据业务主键查询退回记录的单证文件信息，从阿里云OSS获取文件流并转换为Base64编码，
     * 返回包含文件名、文件URL和Base64编码文件流的视图对象，用于前端PDF预览。
     * </p>
     *
     * @param dto PDF查看请求参数，必须包含:
     *            - bizKey: 退回记录单证文件的业务主键ID
     *            - bizType: 业务类型（用于日志记录）
     * @return FileViewPdfVO PDF文件视图对象，包含:
     *         - fileName: 单证文件名称
     *         - fileUrl: 文件在OSS中的完整URL地址
     *         - fileStream: Base64编码的文件字节流，用于前端PDF展示
     * @throws BusinessException 当指定的退回记录单证文件不存在时抛出业务异常
     */
    @Override
    public FileViewPdfVO viewPdfForBackFile(FileViewPdfDTO dto) {
        if (dto == null || dto.getBizKey() == null) {
            throw new BusinessException("业务主键不能为空");
        }

        InspectBackIndexProfile indexQuery = new InspectBackIndexProfile();
        indexQuery.setId(BigDecimal.valueOf(dto.getBizKey()));
        InspectBackIndexProfile result = inspectBackIndexProfileMapper.selectByPrimaryKey(indexQuery);
        if (result == null) {
            throw new BusinessException("文件不存在");
        }

        String fileUrl = result.getFileUrl();
        if (StringUtils.isBlank(fileUrl)) {
            throw new BusinessException("文件URL为空");
        }

        FileViewPdfVO vo = new FileViewPdfVO();
        vo.setFileName(result.getEdocName());
        vo.setFileUrl(fileUrl);

        try {
            byte[] bytes = aLYunOssHandle.getYunDataByFullUrl(fileUrl);
            if (bytes == null || bytes.length == 0) {
                throw new BusinessException("文件内容为空或获取失败");
            }
            vo.setFileStream(SnippetUtils.base64Encode(bytes));
        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            logger.error("[bizType:{}, bizKey:{}]获取核查任务退回记录的单证文件流异常", dto.getBizType(), dto.getBizKey(), e);
            throw new BusinessException("获取文件流失败:" + e.getMessage());
        }

        return vo;
    }

    /**
     * 构建单个核查树节点
     *
     * @param treeNode 树节点数据
     * @param edocTypeSet 单证类型集合
     * @param edocTypeMap 单证类型与文件映射关系
     * @param swjgdm 税务机关代码
     * @param nsrsbh 纳税人识别号
     * @return 构建好的树节点，如果无有效子节点则返回null
     */
    private InspectTreeVO buildInspectTreeVO(InspectTreeNodeVO treeNode, Set<String> edocTypeSet,
                                             Map<String, List<InspectBackIndexProfile>> edocTypeMap,
                                             String swjgdm, String nsrsbh) {
        InspectTreeVO inspectTreeVO = new InspectTreeVO();
        inspectTreeVO.setName(treeNode.getName());

        // 备案单证默认已选，同时不能编辑
        boolean isBeiAn = treeNode.getValue() != null && treeNode.getValue().startsWith("01");
        inspectTreeVO.setChecked(isBeiAn);
        inspectTreeVO.setChkDisabled(true);

        // 查询单证大类下的单证类型
        List<InspectTreeNodeVO> treeNodeSubVOS = inspectMapper.inspectTree(swjgdm, treeNode.getValue());
        if (CollectionUtils.isEmpty(treeNodeSubVOS)) {
            return null;
        }

        List<InspectTreeVO.InspectTreeSubVO> inspectTreeSubVOS = new ArrayList<>();
        for (InspectTreeNodeVO treeSubNode : treeNodeSubVOS) {
            InspectTreeVO.InspectTreeSubVO treeSubVO = new InspectTreeVO().new InspectTreeSubVO();
            treeSubVO.setName(treeSubNode.getName());
            treeSubVO.setValue(treeSubNode.getValue());
            // 单证默认都不能编辑
            treeSubVO.setChkDisabled(true);

            // 单证类型包含某单证类型，则默认已选
            treeSubVO.setChecked(edocTypeSet.contains(treeSubNode.getValue()));

            List<InspectBackIndexProfile> backIndexItemList = edocTypeMap.get(treeSubNode.getValue());
            if (!CollectionUtils.isEmpty(backIndexItemList)) {
                List<InspectTreeVO.FileInfo> fileInfos = new ArrayList<>();
                for (InspectBackIndexProfile indexProfile : backIndexItemList) {
                    InspectTreeVO.FileInfo fileInfo = new InspectTreeVO().new FileInfo();
                    fileInfo.setNsrsbh(nsrsbh);
                    fileInfo.setEdocId(indexProfile.getId().longValue());
                    fileInfo.setTitle(indexProfile.getEdocName());
                    fileInfos.add(fileInfo);
                }
                treeSubVO.setFileInfos(fileInfos);
            }

            inspectTreeSubVOS.add(treeSubVO);
        }

        inspectTreeVO.setItem(inspectTreeSubVOS);
        return inspectTreeVO;
    }

    @Override
    public String queryDailyTaskListForTsgl(String nsrsbh, String content) {
        Nsrxx nsrxx = commonService.getNsrxx(nsrsbh);
        if (nsrxx == null) {
            throw new BusinessException(String.format("不存在税号%s,请核对", nsrsbh));
        }
        InspectDailyQueryDTO dto = GsonUtils.getDefaultGson().fromJson(content, InspectDailyQueryDTO.class);
        if (dto == null) {
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        // 设置税号
        dto.setNsrsbh(nsrsbh);
        // 设置税务机关代码
        dto.setSwjgdm(TlUtils.getPreSwjgdm(nsrxx.getSwjgdm()));
        // 设置状态模式为核查模式  status取值：0-未下达 1-已下达 1A-已退回，2，已收讫， 3-已上报，4-已审核
        dto.setStatusMode(TlConsUtilV2.INSPECT_DAILY_STATUSMODE_HC);
        //电子税务局特色应用标志 排除未下达的任务
        dto.setDzswjTsglFlag(TlConstUtil.WHETHER_YES);
        PageHelper.startPage(dto.getPageNo(), dto.getPageSize());

        // 日常审单核查在办-查询-获取列表
        List<InspectDailyQueryVO> retList =  inspectDailyMapper.listInspectDailyQuery(dto);
//        if (CollectionUtils.isEmpty(retList)) {
//            return GsonUtilsSelf.getDefaultGson().toJson(new SimpleResult<>());
//        }
        /**
         * 调整状态，如果是已下达调整为未处理，存在退回数量时，调整为已退回
         * 处理核查类型范围，从代码转换为中文
         */
        if (CollUtil.isNotEmpty(retList)) {
            retList.stream().forEach( item ->{
                //如果状态为已下达（修改为未处理，存在退回数量时调整为已退回）
                if (TlConstUtil.INSPECT_STATUS_RELEASE_YES.equals(item.getStatus()) ) {
                    if (item.getBackCount() != null && item.getBackCount() > 0) {
                        item.setStatusName(TlConstUtil.INSPECT_STATUS_NAME_BACK);
                    } else {
                        item.setStatusName(TlConstUtil.INSPECT_STATUS_NAME_RELEASE_YES_TSGL);
                    }
                }
                //处理核查类型范围，从代码转换为中文
                if (StringUtils.isNotBlank(item.getRange())){
                    item.setRangeName(inspectOldService.transferInspectRange(item.getRange()));
                }
            });
        }

        InspectDailyServiceImpl proxy=(InspectDailyServiceImpl) AopContext.currentProxy();
        PageInfo pageInfo = TlUtils.dealPageInfo(proxy.transferDictCode2Name(retList));
        return GsonUtilsSelf.getDefaultGson().toJson(pageInfo);
    }

    @Override
    public String getRangeByNsrsbhAndInspectNo(String nsrsbh, Long inspectNo) {
        ExamineBusinessProfile query = new ExamineBusinessProfile();
        query.setNsrsbh(nsrsbh);
        query.setId(new BigDecimal(inspectNo));
        ExamineBusinessProfile result = examineBusinessProfileMapper.selectOne(query);
        return result != null ? result.getRange() : null;
    }

    /**
     * @Description: 判断父节点下是否包含文件
     * @Param: [backIndexList, edocType]
     * @return: boolean
     * @Author: likun
     * @Date: 2022/12/14
     */
    private boolean isExistFile4Back(List<InspectBackIndexProfile> backIndexList,String edocType){
        boolean isExist = false;
        for (InspectBackIndexProfile file : backIndexList) {
            //单证类型存在并且从第一位开始匹配
            if(file.getEdocTypeSub().contains(edocType) && file.getEdocTypeSub().indexOf(edocType) == 0){
                isExist = true;
                return isExist;
            }
        }

        return isExist;
    }

    /**
     * @Description: 获取单证文件目录
     * @Param: [list] 单证类型字典，单证业务id
     * @return: java.util.List<com.tl.ztsoft.dzba.model.vo.DzbaClientCatalogFileVo.Catalog>
     * @Author: likun
     * @Date: 2022/12/14
     */
    public List<DzbaClientCatalogFileVo.Catalog> getCatalogTree4Back(List<DzbaClientCatalogFileVo.Catalog> list,
                                                                     List<InspectBackIndexProfile> backIndexList) {

        List<DzbaClientCatalogFileVo.Catalog> baseLists = new ArrayList<>();
        // 总菜单，出一级菜单，一级菜单没有父id，且包含文件节点
        for (DzbaClientCatalogFileVo.Catalog e : list) {
            if (e.getId().length() == 2) {
                baseLists.add(e);
            }
        }
        // 遍历一级菜单
        for (DzbaClientCatalogFileVo.Catalog e: baseLists) {
            // 将子元素 set进一级菜单里面
            e.setData( getCatalogChild4Back(e,list,backIndexList) );
        }

        return baseLists;
    }


    /**
     * @Description: 获取单证目录子节点
     * @Param: [v, elements]
     * @return: java.util.List<com.tl.ztsoft.dzba.model.vo.DzbaClientCatalogFileVo.Catalog>
     * @Author: likun
     * @Date: 2022/12/14
     */
    private List<DzbaClientCatalogFileVo.Catalog> getCatalogChild4Back(DzbaClientCatalogFileVo.Catalog v,
                                                                       List<DzbaClientCatalogFileVo.Catalog> elements,
                                                                       List<InspectBackIndexProfile> backIndexList){
        List<DzbaClientCatalogFileVo.Catalog> childs = new ArrayList<>();
        for (DzbaClientCatalogFileVo.Catalog e : elements) {
            if (e.getPcode() != null && e.getPcode().equals(v.getId())) {
                // 子菜单的下级菜单
                childs.add(e);
            }
        }
        // 把子菜单的子菜单再循环一遍
        for (DzbaClientCatalogFileVo.Catalog e : childs) {
            // 继续添加子元素
            e.setData(getCatalogChild4Back(e, elements, backIndexList));
        }

        //停下来的条件，如果没有子元素了，则停下来，获取单证文件
        if (childs.size() == 0) {
            List list = new ArrayList();
            for (InspectBackIndexProfile profile : backIndexList) {
                //属于当前子节点下的文件保存
                if(v.getId().equals(profile.getEdocTypeSub())){
                    DzbaClientFileVo fileVo = new DzbaClientFileVo();
                    fileVo.setTitle(v.getTitle());//单证名称
                    fileVo.setDocid(profile.getEdocId().longValue());//单证id
                    fileVo.setDocUrl(profile.getFileUrl());
                    fileVo.setType(TlConstUtil.CATALOG_TYPE_FILE);//type = file
                    fileVo.setState(profile.getEdocState());//文件说明
                    fileVo.setCode(profile.getEdocTypeSub());//文件类型
                    fileVo.setRemark(profile.getRemark());
                    list.add(fileVo);
                }
            }
            return list;
        }
        return childs;
    }


    @Override
    public void releaseBatchDailyBusiness(DailyReleaseBatchDTO dto) {
        String ids = dto.getIds();
        String[] idArr = ids.split(",");

        // 未开通数字化单证备案的企业名称、备案类型(只有一个企业)
        String nsrmc = null;
        String balx = null;

        /**
         * 单证核查项目{key=日常审单业务序号，value=日常审单下达dto}
         */
        Map<String,DailyReleaseSingleDTO> releaseSingleDTOMap = new HashMap();

        /**
         *  循环执行单笔下达前置校验
         */
        for (String idStr : idArr){
            DailyReleaseSingleDTO singleDTO = new DailyReleaseSingleDTO();
            singleDTO.setId(Long.valueOf(idStr));
            singleDTO.setOverdule(dto.getOverdule());
            singleDTO.setLxdh(dto.getLxdh());
            ExamineBusinessProfile businessProfile = checkReleaseDailyBusinessPre(singleDTO);

            singleDTO.setRange(businessProfile.getRange());
            singleDTO.setYwlxCode(businessProfile.getYwlxCode());
            singleDTO.setSbrq(businessProfile.getSbrq());
            singleDTO.setTsjsfsChg(businessProfile.getTsjsfsChg());

            releaseSingleDTOMap.put(idStr,singleDTO);
            // 未开通数字化单证备案的企业
            if (TlConsUtilV2.INSPECT_BALX_ZZ.equals(singleDTO.getBalx())){
                balx = singleDTO.getBalx();
                nsrmc = singleDTO.getNsrmc();
            }
        }

        // 批量下达调用列表
        List<DailyReleaseBatchCall> releaseBatchCalls = new ArrayList<>();
        BigDecimal nsrdzdah = null;
        String djxh = null;
        /**
         *  生成批量下达调用列表
         */
        for (Map.Entry<String, DailyReleaseSingleDTO> entry : releaseSingleDTOMap.entrySet()) {
            // 单笔下达dto
            DailyReleaseSingleDTO singleDTO = entry.getValue();

            // 执行一次三新预警的更新
            if (nsrdzdah == null){
                // 获取局端bjts同户名前缀
                String dbUserBjts = appProperties.getDbUserBjts();
                nsrdzdah = commonMapper.getNsrdzdahByNsrsbh(singleDTO.getNsrsbh(), dbUserBjts);
            }

            //根据企业标识查询用户信息
            Nsrxx nsrxx = commonService.getNsrxxByQybs(singleDTO.getNsrsbh());
            if (StringUtils.isBlank(djxh)){
                djxh = nsrxx.getDjxh();
            }

            // 生成预警信息数据
            List<InspectYjxxProfile> inspectYjxxProfiles = new ArrayList<>();
            List<InspectYjxxProfile> itemList = generateInspectYjxx(djxh,nsrdzdah,singleDTO.getSbywzl(),singleDTO.getSbnypc(),singleDTO.getEntryId());
            if (itemList != null && !CollectionUtils.isEmpty(itemList)){
                inspectYjxxProfiles.addAll(itemList);
            }

            // 为了确保核查类型范围的合规性，这里对其进行重置
            String tsjsfs = nsrxx.getTsjsfs();
            // 退税计算方式变更字段（不为空时，说明请求的是变跟前的数据，则优先使用）
            String tsjsfsChg = singleDTO.getTsjsfsChg();
            if (StringUtils.isNotBlank(tsjsfsChg)) {
                tsjsfs = tsjsfsChg;
            }
            // 生产企业标识
            boolean scqyCheck = TlConstUtil.JSMODE_SC_CODE.equals(tsjsfs);
            String targetRange = correctingRange(scqyCheck,singleDTO.getRange(),singleDTO.getYwlxCode(),!CollectionUtils.isEmpty(itemList),  false);
            if (StringUtils.isNotBlank(targetRange)){
                singleDTO.setRange(targetRange);
            }

            DailyReleaseBatchCall releaseBatchCall = new DailyReleaseBatchCall();
            releaseBatchCall.setSingleDTO(singleDTO);
            releaseBatchCall.setInspectYjxxs(inspectYjxxProfiles);
            releaseBatchCalls.add(releaseBatchCall);
        }

        /**
         *  执行批量下达
         */
        InspectDailyServiceImpl proxy= (InspectDailyServiceImpl) AopContext.currentProxy();
        proxy.releaseBatchDailyBusinessExecutor(releaseBatchCalls);

        // 如果未开通数字化单证备案，提示给企业
        if (TlConsUtilV2.INSPECT_BALX_ZZ.equals(balx)){
            throw new BusinessException(String.format("温馨提醒:企业%s未开通数字化单证备案，无法在线下达审单任务",nsrmc));
        }
    }

    @Override
    public void withdrawBatchDailyBusiness(InspectIdsDTO dto) {
        String ids = dto.getIds();
        String[] idArr = ids.split(",");

        /**
         * 单证核查项目{key=日常审单业务序号，value=日常审单业务}
         */
        Map<String,ExamineBusinessProfile> businessProfileMap = new HashMap();

        /**
         *  循环执行单笔作废前置校验
         */
        for (String idStr : idArr){
            ExamineBusinessProfile profile = checkWithdrawDailyBusinessPre(Long.valueOf(idStr));
            businessProfileMap.put(idStr,profile);
        }

        /**
         *  执行批量作废
         */
        InspectDailyServiceImpl proxy= (InspectDailyServiceImpl) AopContext.currentProxy();
        proxy.withdrawBatchDailyBusinessExecutor(businessProfileMap);
    }

    @Override
    public void backBatchDailyBusiness(InspectBackBatchDTO dto) {
        String ids = dto.getIds();
        String[] idArr = ids.split(",");

        /**
         * 单证核查项目{key=日常审单业务序号，value=日常审单业务}
         */
        Map<String,ExamineBusinessProfile> businessProfileMap = new HashMap();

        /**
         *  循环执行单笔退回前置校验
         */
        String czryMc = commonService.getCurrentUser().getCzryMc();
        for (String idStr : idArr){
            ExamineBusinessProfile profile = checkBackDailyBusinessPre(Long.valueOf(idStr),czryMc);
            businessProfileMap.put(idStr,profile);
        }

        // 批量退回调用列表
        List<DailyBackBatchCall> backBatchCalls = new ArrayList<>();
        BigDecimal nsrdzdah = null;
        String djxh = null;
        for (Map.Entry<String, ExamineBusinessProfile> entry : businessProfileMap.entrySet()) {
            // 日常审单核查业务序号
            Long id = Long.valueOf(entry.getKey());
            // 日常审单核查业务
            ExamineBusinessProfile businessProfile = entry.getValue();

            InspectBackSingleDTO backSingleDTO = new InspectBackSingleDTO();
            backSingleDTO.setId(id);
            backSingleDTO.setBackReason(dto.getBackReason());

            // 执行一次三新预警的更新
            if (nsrdzdah == null){
                // 获取局端bjts同户名前缀
                String dbUserBjts = appProperties.getDbUserBjts();
                nsrdzdah = commonMapper.getNsrdzdahByNsrsbh(businessProfile.getNsrsbh(), dbUserBjts);
            }
            if (StringUtils.isBlank(djxh)){
                //根据企业标识查询用户信息
                Nsrxx nsrxx = commonService.getNsrxxByQybs(businessProfile.getNsrsbh());
                djxh = nsrxx.getDjxh();
            }

            // 生成预警信息数据
            List<InspectYjxxProfile> inspectYjxxProfiles = new ArrayList<>();
            List<InspectYjxxProfile> itemList = generateInspectYjxx(djxh,nsrdzdah,businessProfile.getSbywzl(),
                    businessProfile.getSbnypc(),businessProfile.getEntryId());
            if (itemList != null && !CollectionUtils.isEmpty(itemList)){
                inspectYjxxProfiles.addAll(itemList);
            }

            DailyBackBatchCall backBatchCall = new DailyBackBatchCall();
            backBatchCall.setSingleDTO(backSingleDTO);
            backBatchCall.setProfile(businessProfile);
            backBatchCall.setInspectYjxxs(inspectYjxxProfiles);

            backBatchCalls.add(backBatchCall);
        }

        // 执行批量退回的核心逻辑
        InspectDailyServiceImpl proxy= (InspectDailyServiceImpl) AopContext.currentProxy();
        proxy.backBatchDailyBusinessExecutor(backBatchCalls);
    }

    @Override
    public InspectFinishPreVO getExamineBusinessPre(IdDTO dto) {
        ExamineBusinessProfile profile = getIfExistExamineBusiness(dto.getId());

        String nsrsbh = profile.getNsrsbh();
        String entryId = profile.getEntryId();

        // 获取日常审单核查信息
        InspectFinishPreVO finishPreMainVO = new InspectFinishPreVO();
        BeanUtils.copyProperties(profile,finishPreMainVO);
        finishPreMainVO.setTmse(profile.getSe());
        finishPreMainVO.setSbywzl(CommonService.swywbDm2Name(finishPreMainVO.getSbywzl()));

        // 处理企业相关信息(退税计算方式、分类管理)
        Nsrxx nsrxx = commonService.getNsrxxByQybs(nsrsbh);
        finishPreMainVO.setTsjsfs(nsrxx.getTsjsfs());
        finishPreMainVO.setGllb(nsrxx.getGllb());

        //审核意见
        String resultState = finishPreMainVO.getResultState();
        //如果审核意见为空，则从单证文件表中获取核查意见备注信息,以分号隔开
        if(StringUtils.isBlank(resultState)){
            resultState = getResultStateFromDzzs(nsrsbh,entryId);
        }
        //赋值审核意见（1.0版本）
        finishPreMainVO.setResultState(resultState);
        //赋值审核意见（2.0版本）
        finishPreMainVO.setExamineNote(resultState);

        //处理出口业务数据(报关单)
        HgbgdInfo hgbgdInfo = getHgbgdInfo(nsrsbh,nsrxx.getDjxh(),entryId);
        if (hgbgdInfo != null){
            BeanUtils.copyProperties(hgbgdInfo,finishPreMainVO);
        }

        if(profile.getRange().contains(TlConstUtil.DZLX_WLXX)){
            finishPreMainVO.setWlxxVO(yjWlxxService.getWlxx(nsrxx.getDjxh(), entryId));
            finishPreMainVO.setDjxh(nsrxx.getDjxh());
        }
        return finishPreMainVO;
    }

    /**
     * 从单证助手中获取审核意见
     * @param nsrsbh 税号
     * @param entryId 报关单号
     * @return 审核意见
     */
    public String getResultStateFromDzzs(String nsrsbh,String entryId){
        String resultState = "";
        //查询核查意见信息
        List<InspectDzzsVO> inspectDzzsVOS = inspectDailyMapper.getDzzsRemark(nsrsbh,entryId);
        if(!CollectionUtils.isEmpty(inspectDzzsVOS)){
            List<String> remarks = new ArrayList<>();
            inspectDzzsVOS.forEach(inspectDzzsVO -> {
                //获取单证类型名称
                String edocTypeName = (String)localCache.getValue(inspectDzzsVO.getEdocType(), LocalCache.DZLX);
                //单证类型
                String edocName = inspectDzzsVO.getEdocName();
                //单证编号
                String edocNo = inspectDzzsVO.getEdocNo();
                //录入的核查备注意见(来源于单证助手)
                String remarkDzzs = inspectDzzsVO.getRemark();

                //如果备注内容为空，则退出
                if(StringUtils.isBlank(remarkDzzs)){
                    return;
                }
                //组装单证核查意见=单证类型+单证名称+单证编号+录入的核查备注意见
                StringBuffer remarkBuffer = new StringBuffer();
                remarkBuffer.append("[");
                if(StringUtils.isNotBlank(edocTypeName)){
                    remarkBuffer.append(edocTypeName);
                }
                if(StringUtils.isNotBlank(edocName)){
                    remarkBuffer.append(TlConstUtil.IDENTIFIER_ROD).append(edocName);
                }

                if(StringUtils.isNotBlank(edocNo)){
                    remarkBuffer.append(TlConstUtil.IDENTIFIER_ROD).append(edocNo);
                }
                remarkBuffer.append("]");
                if(StringUtils.isNotBlank(remarkDzzs)){
                    remarkBuffer.append(TlConstUtil.IDENTIFIER_DOUBLE_QUOT).append(remarkDzzs);
                }
                remarks.add(remarkBuffer.toString());
            });
            if(!CollectionUtils.isEmpty(remarks)){
                resultState = remarks.stream().filter((String item) -> StringUtils.isNotBlank(item)).collect(Collectors.joining(";"));
            }
        }
        return resultState;
    }

    @Override
    public void examineSingleDailyBusiness(InspectExamineSingleDTO singleDTO) {
        /**
         * 执行前置校验
         */
        checkExamineDailyBusinessPre(singleDTO.getId());

        // 处理相关的参数，包含审核人，审核时间
        singleDTO.setExaminer(commonService.getCurrentUser().getCzryMc());
        singleDTO.setExamineTime(CommonService.getCurrentTime());
        // 执行审核的核心逻辑
        InspectDailyServiceImpl proxy= (InspectDailyServiceImpl) AopContext.currentProxy();
        proxy.examineDailyBusinessExecutor(singleDTO);
    }

    @Override
    public void examineBatchDailyBusiness(InspectExamineBatchDTO dto) {
        String ids = dto.getIds();
        String[] idArr = ids.split(",");

        /**
         *  循环执行单笔审核前置校验
         */
        for (String idStr : idArr){
            checkExamineDailyBusinessPre(Long.valueOf(idStr));
        }
        // 执行批量审核的核心逻辑
        InspectDailyServiceImpl proxy= (InspectDailyServiceImpl) AopContext.currentProxy();
        proxy.examineBatchDailyBusinessExecutor(idArr,dto);
    }

    @Override
    public void examineRevokeSingleDailyBusiness(IdDTO dto) {
        /**
         *  审核撤销前置校验
         */
        ExamineBusinessProfile profile = checkExamineRevokeDailyBusinessPre(dto.getId());

        // 执行退回的核心逻辑
        InspectDailyServiceImpl proxy= (InspectDailyServiceImpl) AopContext.currentProxy();
        proxy.examineRevokeDailyBusinessExecutor(dto,profile);

    }

    @Override
    public List<StatInspectDailyVO> statInspectDaily(InspectStatV2DTO dto) {
        //获取税务机关代码
        String sjSwjgDm = dto.getSwjgdm();
        Date timeStart = dto.getTimeStart();
        Date timeEnd = dto.getTimeEnd();
        if (StringUtils.isBlank(sjSwjgDm)){
            throw new BusinessException("税务机关代码不能为空");
        }
        if (timeStart == null){
            throw new BusinessException("开始时间不能为空");
        }

        if (timeEnd == null){
            throw new BusinessException("截止时间不能为空");
        }

        List<StatInspectDailyVO> inspectDailyVOS = new ArrayList<>();
        // 根据税务机关代码，查询下述的所有税务机关列表
        //查询税务机关代码包含的税务机关信息
        List<SwjgInfo> swjgInfos = commonMapper.selectSwjgBySjDm(sjSwjgDm);
        if(CollectionUtils.isEmpty(swjgInfos)){
            // 最末级的税务机关代码
            swjgInfos = new ArrayList<>();
            SwjgInfo swjgInfo = commonMapper.selectSwjgBySwjgdm(sjSwjgDm);
            swjgInfos.add(swjgInfo);
        }

        if(CollectionUtils.isEmpty(swjgInfos)){
            return null;
        }

        // 按税务机关循环处理
        swjgInfos.stream().forEach(swjgInfo -> {
            String swjgdm = swjgInfo.getSwjgDm();
            String qxdm = TlUtils.getPreSwjgdm(swjgdm);
            // 获取统计数据
            List<StatInspectDailyVO> dailyVOS = inspectDailyMapper.statInspectDaily(qxdm,timeStart,timeEnd);
            for (StatInspectDailyVO dailyVO: dailyVOS) {
                // 序号  1:生产  2：外贸  3：小计
                int xh = dailyVO.getXh().intValue();
                dailyVO.setSwjgdm(swjgdm);
                if (xh == 1 || xh == 2){
                    dailyVO.setSwjgmc(swjgInfo.getSwjgJc());
                }else {
                    dailyVO.setSwjgmc("");
                }
                inspectDailyVOS.add(dailyVO);
            }
        });

        /**
         * 处理合计
         * 使用上级税务机关再次查询
         */
        List<StatInspectDailyVO> dailyVOS = inspectDailyMapper.statInspectDaily(TlUtils.getPreSwjgdm(sjSwjgDm),timeStart,timeEnd);
        for (StatInspectDailyVO dailyVO: dailyVOS) {
            int xh = dailyVO.getXh().intValue();
            if (xh == 3){
                dailyVO.setQylx("合计");
                dailyVO.setSwjgdm(sjSwjgDm);
                dailyVO.setSwjgmc("");
                inspectDailyVOS.add(dailyVO);
            }
        }
        return inspectDailyVOS;
    }

    @Override
    public StatInspectDailyMonthVO statInspectDailyMonth(InspectStatV2DTO dto) {
        //获取税务机关代码
        String sjSwjgDm = dto.getSwjgdm();
        Date timeStart = dto.getTimeStart();
        Date timeEnd = dto.getTimeEnd();
        // 下达人
        String releaser = dto.getReleaser();
        // 分组分型，1：按月度分组，2：按下达人分组，如果多个的话，以英文状态逗号隔开
        String groupSet = dto.getGroupSet();
        if (StringUtils.isBlank(sjSwjgDm)){
            throw new BusinessException("请选择税务机关");
        }
        if (timeStart == null){
            throw new BusinessException("统计年月起不能为空");
        }

        if (timeEnd == null){
            throw new BusinessException("统计年月止不能为空");
        }

        /**
         *  分组查询类型列表
         */
        List<String> groupList = null;
        if (StringUtils.isNotBlank(groupSet)) {
            groupList = Splitter.on(",").splitToList(groupSet);
        }

        List<StatInspectDailyMonthVO.StatData> statDataList = new ArrayList<>();
        List<StatInspectDailyMonthVO.MergeInfo> mergeInfoList = new ArrayList<>();

        // 根据税务机关代码，查询下述的所有税务机关列表
        //查询税务机关代码包含的税务机关信息
        List<SwjgInfo> swjgInfos = commonMapper.selectSwjgBySjDm(sjSwjgDm);
        if(CollectionUtils.isEmpty(swjgInfos)){
            // 最末级的税务机关代码
            swjgInfos = new ArrayList<>();
            SwjgInfo swjgInfo = commonMapper.selectSwjgBySwjgdm(sjSwjgDm);
            swjgInfos.add(swjgInfo);
        }

        if(CollectionUtils.isEmpty(swjgInfos)){
            return null;
        }
        StatGroupDTO statGroupDTO = new StatGroupDTO();
        statGroupDTO.setTimeStart(timeStart);
        statGroupDTO.setTimeEnd(timeEnd);
        statGroupDTO.setReleaser(releaser);

        // 1：按月度分组，2：按下达人分组，如果多个的话，以英文状态逗号隔开
        if (!CollectionUtils.isEmpty(groupList)) {
            if (groupList.contains("1")) {
                statGroupDTO.setGroupByMonth("1");
            }
            if (groupList.contains("2")) {
                statGroupDTO.setGroupByReleaser("2");
            }
        }

        // 按税务机关循环处理
        for (SwjgInfo  swjgInfo : swjgInfos) {
            String swjgdm = swjgInfo.getSwjgDm();
            String qxdm = TlUtils.getPreSwjgdm(swjgdm);
            statGroupDTO.setQxdm(qxdm);

            // 获取统计数据
            List<StatInspectDailyMonthVO.StatData> statDatas = inspectDailyMapper.statInspectDailyMonth(statGroupDTO);
            // 存在统计数据标志
            Boolean includeXh1 = false;
            for (StatInspectDailyMonthVO.StatData statData: statDatas) {
                // 序号  1:正常  2：小计
                int xh = statData.getXh().intValue();
                statData.setSwjgdm(swjgdm);
                if (xh == 1){
                    includeXh1 = true;
                    statData.setSwjgmc(swjgInfo.getSwjgJc());
                }else {
                    if (includeXh1) {
                        statData.setSwjgmc("小计");
                        statData.setMonth("/");
                        statData.setReleaser("/");
                    }
                }
                if (includeXh1) {
                    statDataList.add(statData);
                }
            }

            /**
             *  只统计发生过的核查数据
             */
            // 发生过完成日常审单核查的月份集合(去掉小计)
            List<String> monthList = statDatas.stream().filter(item -> (StringUtils.isNotBlank(item.getMonth()) && !item.getMonth().startsWith("/"))).map(StatInspectDailyMonthVO.StatData :: getMonth).distinct().collect(Collectors.toList());

            // 税务机关名称合并所占的行数
            long swjgmcLine = statDatas.stream().filter(item -> item.getXh().intValue() == 1).count();

            // 月份合并所占的行数(元素map<key=月度，value：月度合并的行数>)
            List<Map> monthLineMapList = new ArrayList<>();

            if (!CollectionUtils.isEmpty(monthList)) {
               for (String month: monthList) {
                   long count = statDatas.stream().filter(item -> Objects.equals(month, item.getMonth())).count();
                   Map map = new HashMap();
                   map.put(month, count);
                   monthLineMapList.add(map);
               }
            }

            /**
             *  分装合并信息(前端使用)
             */
            StatInspectDailyMonthVO.MergeInfo mergeInfo = new StatInspectDailyMonthVO.MergeInfo();
            mergeInfo.setSwjgdm(swjgdm);
            mergeInfo.setSwjgmcLine(swjgmcLine);
            mergeInfo.setMonthLine(monthLineMapList);
            mergeInfoList.add(mergeInfo);
        }

        /**
         * 处理合计
         * 使用上级税务机关再次查询
         */
        statGroupDTO.setQxdm(TlUtils.getPreSwjgdm(sjSwjgDm));
        List<StatInspectDailyMonthVO.StatData> dailyVOS = inspectDailyMapper.statInspectDailyMonth(statGroupDTO);
        for (StatInspectDailyMonthVO.StatData dailyVO: dailyVOS) {
            int xh = dailyVO.getXh().intValue();
            if (xh == 2){
                dailyVO.setSwjgmc("合计");
                dailyVO.setMonth("/");
                dailyVO.setReleaser("/");
                dailyVO.setSwjgdm(sjSwjgDm);
                statDataList.add(dailyVO);
            }
        }

        StatInspectDailyMonthVO vo = new StatInspectDailyMonthVO();
        vo.setStatData(statDataList);
        vo.setMergeInfo(mergeInfoList);
        return vo;
    }

    @Override
    public List<StatInspectDailySepVO> statInspectDailySeparate(InspectStatV2DTO dto) {

        //增加未核查业务查询，分两条sql,未核查的不需要分组
        List<String> statusList = EdocExamineBusinessStatusEnum.YHC_LIST;
        List<StatInspectDailySepVO> dailySepVOS = null;
        if (TlConstUtil.INSPECT_STATV2_WHC.equals(dto.getHcqk())) {
            dailySepVOS = inspectDailyMapper.statInspectDailySeparateWhc(TlUtils.getPreSwjgdm(dto.getSwjgdm()),
                    dto.getTimeStart(),dto.getTimeEnd(),
                    dto.getFlglcd(), dto.getJsmode(), statusList, appProperties.getDbUserTssh());
        } else if (TlConstUtil.INSPECT_STATV2_YHC.equals(dto.getHcqk())) {
            dailySepVOS = inspectDailyMapper.statInspectDailySeparate(TlUtils.getPreSwjgdm(dto.getSwjgdm()),
                    dto.getTimeStart(),dto.getTimeEnd(),
                    dto.getFlglcd(), dto.getJsmode(), statusList, appProperties.getDbUserTssh());
        } else {
            throw new BusinessException("请输入正确的核查情况选项");
        }

        if (CollectionUtils.isEmpty(dailySepVOS)){
            return null;
        }
        // 设置税务机关代码名称
        for (StatInspectDailySepVO dailySepVO : dailySepVOS){
             String swjgmc = commonService.getSwjgJcBySwjgDm(dailySepVO.getSwjgdm());
            dailySepVO.setSwjgmc(swjgmc);

            //设置是否数字化单证备案已登记
            ApplyProfile applyProfile = applyService.getEdocApplyByNsrsbh(dailySepVO.getNsrsbh());
            if (null != applyProfile) {
                dailySepVO.setDjzt("已登记");
            } else {
                dailySepVO.setDjzt("未登记");
            }
        }
        return dailySepVOS;
    }

    @Override
    public void dailyResetYjxx(DailyYjxxResetDTO dto) {
        String nsrsbh = dto.getNsrsbh();
        Nsrxx nsrxx = commonService.getNsrxxByQybs(nsrsbh);
        // 获取局端bjts同户名前缀
        String dbUserBjts = appProperties.getDbUserBjts();
        BigDecimal nsrdzdah = commonMapper.getNsrdzdahByNsrsbh(nsrsbh, dbUserBjts);
        // 查询是否有预警信息(新增商品、新增供货方)
        List<InspectYjxxProfile> itemList = generateInspectYjxx(nsrxx.getDjxh(),nsrdzdah,dto.getSbywzl(),dto.getSbnypc(),dto.getEntryId());
        Map entryIdViaXhMap = new HashMap();
        entryIdViaXhMap.put(dto.getEntryId(),dto.getId());
        writeOrDeleteInspectYjxx(itemList,entryIdViaXhMap,true);
    }

    /**
     *  日常审单核查-下达核心处理
     *  1、如果时数字化备案：生成日常审单核查任务，交由任务线程池处理，待企业端同步
     *  2、更新日常审单核查任务的的状态(已下达)、下达时间、下达人、资料报送截止时间、联系人、联系电话
     * @param dto DailyReleaseSingleDTO
     */
    @Transactional
    public void releaseDailyBusinessExecutor(DailyReleaseSingleDTO dto, List<InspectYjxxProfile> inspectYjxxProfiles){
        String status = TlConstUtil.INSPECT_STATUS_RELEASE_YES; // 任务状态，默认已下达
        SysUser sysUser = commonService.getCurrentUser();
        /**
         * 如果开通单证备案登记，需要生成线程池任务处理,待企业端同步
         * 否则
         */
        if (TlConsUtilV2.INSPECT_BALX_SZH.equals(dto.getBalx())){
            //生成任务,交给线程池服务处理
            //组装任务请求报文{tblname:edoc_examine_business,mainid:id}
            TaskReq taskReq = new TaskReq();
            taskReq.setTblname(TlConstUtil.TABLE_EXAMINE_BUSINESS);
            taskReq.setMainid(dto.getId());
            taskReq.setTaskType(TlConstUtil.TASKTYPE_TASK_INSPECT_DAILY);
            //生成核查任务
            taskService.taskPush(TlConstUtil.TASK_INSPECT_DAILY_GENERATE,dto.getNsrsbh(), GsonUtils.getDefaultGson().toJson(taskReq));
        } else { // 纸质备案
            status = TlConstUtil.INSPECT_STATUS_VERITY;
        }


        /**
         * 核查状态改为已下达，赋值下达时间，下达人，资料报送截止时间、联系人、联系电话
         */

        Integer yjsl = 0;
        if (!CollectionUtils.isEmpty(inspectYjxxProfiles)){
            yjsl = inspectYjxxProfiles.size();
        }
        ExamineBusinessProfile profile = new ExamineBusinessProfile();
        profile.setId(BigDecimal.valueOf(dto.getId()));
        profile.setStatus(status);
        profile.setReleaseTime(CommonService.getCurrentTime());
        profile.setReleaser(sysUser.getCzryMc());
        profile.setOverdule(dto.getOverdule());
        profile.setLxr(sysUser.getCzryMc());
        profile.setLxdh(dto.getLxdh());
        profile.setRange(dto.getRange());
        profile.setYjsl(yjsl);
        profile.setQtxgzlMsg(dto.getQtxgzlMsg());
        profile.setHwysdlclMsg(dto.getHwysdlclMsg());
        examineBusinessProfileMapper.updateByPrimaryKeySelective(profile);

        /**
         * 存放18位报关单对应的日常审单核查业务序号
         * {key=18位报关单号或代理证明号，value:日常审单核查业务序号}
         */
        Map entryIdViaXhMap = new HashMap();
        entryIdViaXhMap.put(dto.getEntryId(),dto.getId());

        // 处理预警信息
        if (!entryIdViaXhMap.isEmpty()){
            writeOrDeleteInspectYjxx(inspectYjxxProfiles,entryIdViaXhMap,true);
        }

        // 更新操作员的联系电话信息
        if (StringUtils.isNotBlank(dto.getLxdh())){
            commonMapper.updateCzryLxdh(sysUser.getCzryDm(),dto.getLxdh());
        }
    }

    /**
     *  日常审单核查-批量下达核心处理
     *  调用单笔下达核心逻辑
     * @param releaseBatchCalls  批量下达调用列表
     */
    @Transactional
    public void releaseBatchDailyBusinessExecutor(List<DailyReleaseBatchCall> releaseBatchCalls){
        /**
         *  循环执行单笔下达
         */
        for (DailyReleaseBatchCall releaseBatchCall : releaseBatchCalls) {
            releaseDailyBusinessExecutor(releaseBatchCall.getSingleDTO(),releaseBatchCall.getInspectYjxxs());
        }
    }

    /**
     *  日常审单核查-作废核心处理
     * 1、修改edoc_examine_business表的作废标志、作废时间、作废人，
     * 2、如果状态为非"未下达"，生成日常审单核查的作废任务，交给线程池服务处理，待企业端获取
     * 3、如果状态为"已上报"，删除核查单证索引表和单证文件表
     * @param id {日常审单单证核查业务序号}
     */
    @Transactional
    public void withdrawDailyBusinessExecutor(Long id,ExamineBusinessProfile profile){
        String status = profile.getStatus(); // 任务状态
        /**
         * 修改edoc_examine_business表的作废标志、作废时间、作废人，
         */
        ExamineBusinessProfile update = new ExamineBusinessProfile();
        update.setId(new BigDecimal(id));
        update.setVoidFlag(TlConsUtilV2.VOID_FLAG_YZF);
        update.setVoider(commonService.getCurrentUser().getCzryMc());
        update.setVoidTime(CommonService.getCurrentTime());
        examineBusinessProfileMapper.updateByPrimaryKeySelective(update);

        /**
         * 状态非"未下达"，通知企业作废的任务
         */
        if (!TlConstUtil.INSPECT_STATUS_RELEASE_NOT.equals(status)){
            //生成作废任务,交给线程池服务处理
            //组装任务请求报文{tblname:edoc_examine_business,mainid:id,taskType:012}
            TaskReq taskReq = new TaskReq();
            taskReq.setTblname(TlConstUtil.TABLE_EXAMINE_BUSINESS);
            taskReq.setMainid(id);
            taskReq.setTaskType(TlConstUtil.TASKTYPE_INSPECT_DAILY_WITHDRAW);
            taskService.taskPush(TlConstUtil.TASK_INSPECT_DAILY_WITHDRAW_GENERATE,profile.getNsrsbh(), GsonUtils.getDefaultGson().toJson(taskReq));
        }

        /**
         * 状态"已上报"，删除核查单证索引表和单证文件表
         */
        if (TlConstUtil.INSPECT_STATUS_REPORT.equals(status)){
            // 根据nsrshb+entryId查询单证索引表信息
            CatalogSecondProfile secondProfileRequest = new CatalogSecondProfile();
            secondProfileRequest.setNsrsbh(profile.getNsrsbh());
            secondProfileRequest.setEntryId(profile.getEntryId());
            List<CatalogSecondProfile> secondProfiles = catalogSecondMapper.select(secondProfileRequest);
            if(!CollectionUtils.isEmpty(secondProfiles)){
                secondProfiles.stream().forEach(second ->{
                    catalogSecondMapper.deleteByPrimaryKey(second);
                    if(second.getEdocId() != null){
                        CatalogFileProfile fileProfileRequest = new CatalogFileProfile();
                        fileProfileRequest.setEdocId(second.getEdocId());
                        fileProfileMapper.deleteByPrimaryKey(fileProfileRequest);
                    }
                });
            }
        }
    }

    /**
     *  日常审单核查-批量作废
     *   调用单笔作废
     * @param businessProfileMap 单证核查项目{key=日常审单业务序号，value=日常审单业务}
     */
    @Transactional
    public void withdrawBatchDailyBusinessExecutor(Map<String,ExamineBusinessProfile> businessProfileMap){
        /**
         *  循环执行单笔作废
         */
        for (Map.Entry<String, ExamineBusinessProfile> entry : businessProfileMap.entrySet()) {
            // 日常审单核查业务序号
            Long id = Long.valueOf(entry.getKey());
            // 日常审单核查业务
            ExamineBusinessProfile businessProfile = entry.getValue();
            withdrawDailyBusinessExecutor(id,businessProfile);
        }
    }

    /**
     *  日常审单核查-作废核心处理
     * 1、任务状态改为“已下达”，同时备注写入退回原因、退回次数加1,、清空上报时间
     * 2、生成日常审单核查退回的线程池任务，交给线程池服务处理，待企业端获取
     * 3、记录退回数据，用于历史查询，进行对比
     * @param dto InspectBackSingleDTO
     * @param profile 核查业务数据
     * @param inspectYjxxProfiles 预警数据
     * @param inspectBackDB 退回记录数据
     */
    @Transactional
    public void backDailyBusinessExecutor(InspectBackSingleDTO dto,ExamineBusinessProfile profile,
                                          List<InspectYjxxProfile> inspectYjxxProfiles,
                                          InspectBackDB inspectBackDB){

        /**
         * 任务状态改为“已下达”，同时备注写入退回原因、清空上报时间
         * 特别注意：因为已下达和已退回使用了相同的status=1
         * 返回前端为了好区分，这里需要根据status=1和back_count确定显示的中文名，
         * 当back_count=0时，显示已下达，当back_count>0时，显示已退回
         * 本质上退回是下达的一种形式
         */
        // 预警数量
        Integer yjsl = 0;
        if (!CollectionUtils.isEmpty(inspectYjxxProfiles)){
            yjsl = inspectYjxxProfiles.size();
        }
        ExamineBusinessProfile update = new ExamineBusinessProfile();
        update.setId(new BigDecimal(dto.getId()));
        //退回次数
        Integer backCount = profile.getBackCount() == null ? 0 : profile.getBackCount();
        update.setStatus(TlConstUtil.INSPECT_STATUS_RELEASE_YES);
        update.setBackCount(backCount + 1); //退回次数+1
        update.setBackReason(SnippetUtils.cutStringByU8(dto.getBackReason(), TlConstUtil.MAX_LENGTH_1000)); // 退回原因
        update.setReportTime(null); //上报时间清空
        /**
         * 退回类型范围
         * 1、如果退回类型范围不为空，则使用退回类型范围
         * 2、如果退回类型范围为空，则使用原始类型范围
         */
        if (StringUtils.isNotBlank(dto.getRange())) {
            update.setRange(dto.getRange());
        } else {
            update.setRange(profile.getRange());
        }
        update.setQtxgzlMsg(dto.getQtxgzlMsg());
        update.setHwysdlclMsg(dto.getHwysdlclMsg());
        update.setYjsl(yjsl);
        inspectDailyMapper.updateBackByPrimaryKey(update);

        //生成核查任务退回的线程池任务，交给线程池服务处理
        //组装任务请求报文{tblname:edoc_examine_business,mainid:id,taskType:013}
        TaskReq taskReq = new TaskReq();
        taskReq.setTblname(TlConstUtil.TABLE_EXAMINE_BUSINESS);
        taskReq.setMainid(dto.getId());
        taskReq.setTaskType(TlConstUtil.TASKTYPE_INSPECT_DAILY_BACK);
        taskService.taskPush(TlConstUtil.TASK_INSPECT_DAILY_BACK_GENERATE,profile.getNsrsbh(), GsonUtils.getDefaultGson().toJson(taskReq));

        /**
         * 存放18位报关单对应的日常审单核查业务序号
         * {key=18位报关单号或代理证明号，value:日常审单核查业务序号}
         */
        Map entryIdViaXhMap = new HashMap();
        entryIdViaXhMap.put(profile.getEntryId(),dto.getId());

        // 处理预警信息
        if (!CollectionUtils.isEmpty(inspectYjxxProfiles) && !entryIdViaXhMap.isEmpty()){
            writeOrDeleteInspectYjxx(inspectYjxxProfiles,entryIdViaXhMap,true);
        }

        /**
         *  记录退回数据
         */
        insertInspectBack(inspectBackDB);
    }

    /**
     *  记录核查退回记录数据
     * @param inspectBackDB
     */
    public void insertInspectBack(InspectBackDB inspectBackDB) {
        if (inspectBackDB != null) {
            InspectBackProfile backProfile = inspectBackDB.getBack();
            List<InspectBackIndexProfile> backIndexList = inspectBackDB.getBackIndexList();
            if (backProfile != null) {
                inspectBackProfileMapper.insertSelective(backProfile);
            }
            if (!CollectionUtils.isEmpty(backIndexList)) {
                for (InspectBackIndexProfile backIndexProfile : backIndexList) {
                    inspectBackIndexProfileMapper.insertSelective(backIndexProfile);
                }
            }
        }
    }

    /**
     *  日常审单核查-批量退回
     *   调用单笔退回
     * @param backBatchCalls  批量退回调用列表
     */
    @Transactional
    public void backBatchDailyBusinessExecutor(List<DailyBackBatchCall> backBatchCalls){
        /**
         *  循环执行单笔退回
         */
        for (DailyBackBatchCall backBatchCall : backBatchCalls) {
            /**
             *  生成核查任务退税数据
             *  2022-12-14  likun
             */
            InspectBackDB backDB = generateInspectBackInfo(backBatchCall.getProfile().getNsrsbh(), backBatchCall.getProfile().getEntryId(),
                    TlConsUtilV2.HCLX_DAILY, backBatchCall.getSingleDTO().getId(), backBatchCall.getSingleDTO().getBackReason());
            backDailyBusinessExecutor(backBatchCall.getSingleDTO(),backBatchCall.getProfile(),backBatchCall.getInspectYjxxs(), backDB);
        }
    }

    /**
     *  日常审单核查-审核核心处理
     * 1、修改状态为已审核、填入审核信息（审核人，审核时间、审核结论、审核意见）
     * @param dto InspectExamineSingleDTO
     */
    @Transactional
    public void examineDailyBusinessExecutor(InspectExamineSingleDTO dto){
        ExamineBusinessProfile update = new ExamineBusinessProfile();
        update.setId(new BigDecimal(dto.getId()));
        update.setStatus(TlConstUtil.INSPECT_STATUS_VERITY);
        update.setExaminer(dto.getExaminer()); //审核人
        update.setExamineTime(dto.getExamineTime()); //审核时间
        update.setExamineResult(dto.getExamineResult()); // 审核结论
        update.setExamineNote(dto.getExamineNote()); // 审核意见
        examineBusinessProfileMapper.updateByPrimaryKeySelective(update);
    }

    /**
     *  日常审单核查-批量审核核心处理
     *  调用单笔审核
     * @param idArr {日常审单核查序号数组}
     * @param batchDTO 批量审核dto
     */
    @Transactional
    public void examineBatchDailyBusinessExecutor(String[] idArr,InspectExamineBatchDTO batchDTO){
        // 审核人
        String examiner = commonService.getCurrentUser().getCzryMc();
        // 审核时间
        Date examineTime = CommonService.getCurrentTime();
        /**
         *  循环执行单笔审核结束
         */
        for (String idStr : idArr){
            InspectExamineSingleDTO examineSingleDTO = new InspectExamineSingleDTO();
            examineSingleDTO.setId(Long.valueOf(idStr));
            examineSingleDTO.setExamineNote(batchDTO.getExamineNote());
            examineSingleDTO.setExamineResult(batchDTO.getExamineResult());
            examineSingleDTO.setExaminer(examiner);
            examineSingleDTO.setExamineTime(examineTime);
            examineDailyBusinessExecutor(examineSingleDTO);
        }
    }

    /**
     *  日常审单核查-审核撤销核心处理
     * 1、修改状态为已上报、清空日常审单核查任务表的审核结论、审核意见、审核人、审核时间
     * @param dto InspectExamineSingleDTO
     */
    @Transactional
    public void examineRevokeDailyBusinessExecutor(IdDTO dto,ExamineBusinessProfile profile){
        ExamineBusinessProfile update = new ExamineBusinessProfile();

        BeanUtils.copyProperties(profile,update);
        update.setId(new BigDecimal(dto.getId()));
        update.setStatus(TlConstUtil.INSPECT_STATUS_REPORT);
        update.setExamineResult(null);
        update.setExaminer(null);
        update.setExamineTime(null);
        update.setExamineNote(null);
        examineBusinessProfileMapper.updateByPrimaryKey(update);
    }

    /**
     * 日常审单核查-下达前置校验
     * 1、校验日常审单核查任务是否存在，不存在时，直接抛出错误
     * 2、校验报关单信息是否存在
     * @param dto {日常审单核查业务序号}
     */
    public ExamineBusinessProfile checkReleaseDailyBusinessPre(DailyReleaseSingleDTO dto){
        // 校验是否存在日常审单核查任务
        ExamineBusinessProfile profile = getIfExistExamineBusiness(dto.getId());
        // 状态不是"未下达"，不允许下达
        if (!TlConstUtil.INSPECT_STATUS_RELEASE_NOT.equals(profile.getStatus())){
            throw new BusinessException(String.format("序号%s的状态不是【未下达】，不允许下达，请检查",dto.getId()));
        }
        // 校验报关单信息是否存在
        inspectOldService.checkExistEntryMain(profile.getNsrsbh(),profile.getEntryId(),profile.getSbywzl(),profile.getSbnypc(),
                true,TlConstUtil.WHETHER_YES,TlConstUtil.WHETHER_YES);

        /**
         * 写入相关信息，在生成核查任务、生成预警信息时使用
         */
        dto.setNsrsbh(profile.getNsrsbh());
        dto.setNsrmc(profile.getNsrmc());
        dto.setBalx(profile.getBalx());
        dto.setEntryId(profile.getEntryId());
        dto.setSbywzl(profile.getSbywzl());
        dto.setSbnypc(profile.getSbnypc());

        // 如果联系人电话为空，则从用户表中获取，然后赋值
        if (StringUtils.isBlank(dto.getLxdh())){
            String lxrdh = commonMapper.getCzryLxdh(commonService.getCurrentUser().getCzryDm());
            if (StringUtils.isNotBlank(lxrdh)){
                dto.setLxdh(lxrdh);
            }
        }
        return profile;
    }

    private void checkIsSingleWlhc(String range){
        if(StringUtils.isNotBlank(range)){
            String[] split = range.split(",");
            if(split.length==1 && split[0].equals(TlConstUtil.DZLX_WLXX)){
                throw new BusinessException("仅勾选【物流信息】核查项的情况下，需同时勾选其他单证类型");
            }
        }
    }

    /**
     * 日常审单核查-作废前置校验
     * 1、校验日常审单核查任务是否存在，不存在时，直接抛出错误
     * 2、状态是"已审核"，不允许作废
     * 3、非登陆人下达的业务，不允许作废
     * @param id {日常审单核查业务序号}
     */
    public ExamineBusinessProfile checkWithdrawDailyBusinessPre(Long id){
        // 校验是否存在日常审单核查任务
        ExamineBusinessProfile businessProfile = getIfExistExamineBusiness(id);
        //校验是否有权操作
        String currentUser = commonService.getCurrentUser().getCzryMc();
        checkOpRight(id,businessProfile.getReleaser(),currentUser,TlConstUtil.OPNAME_WITHDRAW2);
        // 状态是"已审核"，不允许作废
        if (TlConstUtil.INSPECT_STATUS_VERITY.equals(businessProfile.getStatus())){
            throw new BusinessException(String.format("序号%s的状态是【已审核】，不允许作废，请检查",id));
        }
        return businessProfile;
    }

    /**
     * 日常审单核查-退回前置校验
     * 1、校验日常审单核查任务是否存在，不存在时，直接抛出错误
     * 2、状态非"已上报"，不允许退回
     * 3、非登陆人下达的业务，不允许审核
     * @param id 日常审单核查业务序号
     */
    public ExamineBusinessProfile checkBackDailyBusinessPre(Long id,String czryMc){
        // 校验是否存在日常审单核查任务
        ExamineBusinessProfile ret = getIfExistExamineBusiness(id);

        if(!TlConstUtil.RPC_FLAG.equals(czryMc)){
            //校验是否有权操作
            checkOpRight(id,ret.getReleaser(),czryMc,TlConstUtil.OPNAME_BACK);
        }

        // 状态非"已上报"，不允许退回
        if (!TlConstUtil.INSPECT_STATUS_REPORT.equals(ret.getStatus())){
            throw new BusinessException(String.format("序号%s的状态不是【已上报】，不允许退回，请检查",id));
        }
        return ret;
    }

    /**
     * 日常审单核查-审核前置校验
     * 1、校验日常审单核查任务是否存在，不存在时，直接抛出错误
     * 2、状态非"已上报"，不允许退回
     * 3、非登陆人下达的业务，不允许审核
     * @param id 日常审单核查业务序号
     */
    public ExamineBusinessProfile checkExamineDailyBusinessPre(Long id){
        // 校验是否存在日常审单核查任务
        ExamineBusinessProfile ret = getIfExistExamineBusiness(id);
        //校验是否有权操作
        String currentUser = commonService.getCurrentUser().getCzryMc();
        checkOpRight(id,ret.getReleaser(),currentUser,TlConstUtil.OPNAME_EXAMINE);

        // 状态非"已上报"，不允许审核
        if (!TlConstUtil.INSPECT_STATUS_REPORT.equals(ret.getStatus())){
            throw new BusinessException(String.format("序号%s的状态不是【已上报】，不允许审核，请检查",id));
        }
        return ret;
    }

    /**
     * 日常审单核查-审核撤销前置校验
     * 1、校验日常审单核查任务是否存在，不存在时，直接抛出错误
     * 2、纸质备案不允许审核撤销
     * 3、状态非"已审核"，不允许审核撤销
     * 4、非登陆人下达的业务，不允许审核撤销
     * @param id 日常审单核查业务序号
     */
    public ExamineBusinessProfile checkExamineRevokeDailyBusinessPre(Long id){
        // 校验是否存在日常审单核查任务
        ExamineBusinessProfile ret = getIfExistExamineBusiness(id);

        // 纸质备案不允许审核撤销
        if (TlConsUtilV2.INSPECT_BALX_ZZ.equals(ret.getBalx())){
            throw new BusinessException(String.format("税号%s是纸质备案企业，不允许审核撤销。",ret.getNsrsbh()));
        }

        //校验是否有权操作
        String currentUser = commonService.getCurrentUser().getCzryMc();
        checkOpRight(id,ret.getReleaser(),currentUser,TlConstUtil.OPNAME_FINISH_WITHDRAW);
        // 状态非"已审核"，不允许审核撤销
        if (!TlConstUtil.INSPECT_STATUS_VERITY.equals(ret.getStatus())){
            throw new BusinessException(String.format("序号%s的状态不是【已审核】，不允许审核撤销，请检查",id));
        }
        return ret;
    }


    /**
     * 校验是否存在日常审单核查任务，存在时返回
     * @param id 日常审单核查业务序号
     * @return 日常审单核查任务
     */
    @Override
    public ExamineBusinessProfile getIfExistExamineBusiness(Long id){
        ExamineBusinessProfile profileRequest = new ExamineBusinessProfile();
        profileRequest.setId(new BigDecimal(id));
        ExamineBusinessProfile profileResponse = examineBusinessProfileMapper.selectByPrimaryKey(profileRequest);
        if (profileResponse == null){
            throw new BusinessException(String.format("序号%s不存在日常审单核查任务，请检查",id));
        }
        // 如果已经作废，不允许执行相关操作
        if (TlConsUtilV2.VOID_FLAG_YZF.equals(profileResponse.getVoidFlag())){
            throw new BusinessException(String.format("序号%s的日常审单核查任务已经作废，不能执行相关操作，请检查",id));
        }
        return profileResponse;
    }

    /**
     * 根据报关单号获取报关单详细信息
     * 1、首先从edoc_entry_main表中获取报关单数据，如果不存在，执行2
     * 2、从金三数据库 hx_ckts.ckts_wbsj_hg_bgd201中获取
     * @param nsrsbh 税号
     * @param djxh 登记序号
     * @param entryId 18位报关单号
     * @return 报关单详细信息
     */
    public HgbgdInfo getHgbgdInfo(String nsrsbh,String djxh,String entryId){
        HgbgdInfo hgbgdInfo = new HgbgdInfo();
        EntryMainProfile mainProfileRequest = new EntryMainProfile();
        mainProfileRequest.setNsrsbh(nsrsbh);
        mainProfileRequest.setEntryId(entryId);
        EntryMainProfile mainProfileResponse = mainProfileMapper.selectOne(mainProfileRequest);
        if(mainProfileResponse != null){
            BeanUtils.copyProperties(mainProfileResponse,hgbgdInfo);
        }else{
             hgbgdInfo = SpringContextUtil.getBean(RecordTriggerServiceImpl.class).getBgdData4(djxh,entryId);
            if(hgbgdInfo != null){
                hgbgdInfo.setCusTrafModeName(SnippetUtils.cutStringByU8(commonMapper.getDnameByDtypeAndDcode(TlConstUtil.SYSDICT_YSFS,hgbgdInfo.getCusTrafMode()),TlConstUtil.MAX_LENGTH_30));
                hgbgdInfo.setSupvModeCodeName(SnippetUtils.cutStringByU8(commonMapper.getDnameByDtypeAndDcode(TlConstUtil.SYSDICT_MYFS,hgbgdInfo.getSupvModeCode()),TlConstUtil.MAX_LENGTH_30));
                hgbgdInfo.setCusTradeNationCodeName(SnippetUtils.cutStringByU8(commonMapper.getGbNameByCode(hgbgdInfo.getCusTradeNationCode()),TlConstUtil.MAX_LENGTH_70));
                hgbgdInfo.setTransModeName(commonMapper.getDnameByDtypeAndDcode(TlConstUtil.SYSDICT_CJFS,hgbgdInfo.getTransMode()));
            }
        }
        return  hgbgdInfo;
    }

    /**
     * 校验日常审单核查业务的唯一性（税号+申报业务种类代码+申报年月批次+报关单号）
     * 如果是未作废的情况下，提示已经存在，不允许重复添加
     * 如果是未作废的情况下，则先删除
     * @param nsrsbh 税号
     * @param sbywzl 申报业务种类
     * @param sbnypc 申报年月批次
     * @param entryId 报关单号
     */
    public void checkUnique4DailyBusiness(String nsrsbh,String sbywzl,String sbnypc,String entryId){
        ExamineBusinessProfile request = new ExamineBusinessProfile();
        request.setNsrsbh(nsrsbh);
        request.setSbywzl(sbywzl);
        request.setSbnypc(sbnypc);
        request.setEntryId(entryId);
        ExamineBusinessProfile response = examineBusinessProfileMapper.selectOne(request);
        if (response != null){
            // 未作废的情况下，提示
            if (TlConsUtilV2.VOID_FLAG_WZF.equals(response.getVoidFlag())){
                throw new BusinessException(String.format("%s的申报年月批次%s中的报关单%s，在日常审单业务中已经存在(序号为%s)，不允许重复添加，请检查。",nsrsbh,sbnypc,entryId,response.getId()));
            } else { // 已作废，删除,后续继续插入
                examineBusinessProfileMapper.delete(request);
            }
        }
    }

    /**
     *  执行生成日常审单核查业务
     * @param nsrxx 纳税人信息
     * @param inspectDatas 出口业务明细数据
     * @param inspectYjxxProfiles  预警信息
     * @param czryMc 操作员名称，用于赋值下达人(ps:19号需求变更，生成任务时就赋值下达人为当前操作人)
     * @param tsjsfsChg 退税计算方式变更字段
     * @return  日常审单核查业务序号列表
     */
    @Transactional
    public List<IdVO> addDailyBusinessExecutor(Nsrxx nsrxx, List<InspectTaskAddDTO.AvailableAddDTO> inspectDatas, List<InspectYjxxProfile> inspectYjxxProfiles, String czryMc, String tsjsfsChg) {
        // 返回对象
        List<IdVO> idVOS = new ArrayList<>();

        // 当前时间(数据库时间)
        Date currentDate = CommonService.getCurrentTime();
        /**
         * 存放18位报关单对应的日常审单核查业务序号
         * {key=18位报关单号或代理证明号，value:日常审单核查业务序号}
         */
        Map entryIdViaXhMap = new HashMap();
        inspectDatas.stream().forEach(item -> {
            //日常审单核查业务序号
            Long id = tpCommonService.nextVal(TlConstUtil.TABLE_EXAMINE_BUSINESS);
            //新增核查任务主表信息
            ExamineBusinessProfile profile = new ExamineBusinessProfile();
            profile.setId(BigDecimal.valueOf(id));
            BeanUtils.copyProperties(nsrxx,profile);
            BeanUtils.copyProperties(item,profile);
            profile.setStatus(TlConstUtil.INSPECT_STATUS_RELEASE_NOT); // 状态：未下达
            profile.setYjsl(item.getYjsl()); // 预警数量
            profile.setCjsj(currentDate); // 创建时间
            profile.setXgsj(currentDate); // 修改时间
            if (StringUtils.isNotBlank(czryMc)) {
                profile.setReleaser(czryMc.trim());
            }
            profile.setTsjsfsChg(tsjsfsChg);
            // 设置其他相关资料说明
            profile.setQtxgzlMsg(item.getQtxgzlMsg());
            // 设置货物运输代理资料说明
            profile.setHwysdlclMsg(item.getHwysdlclMsg());
            examineBusinessProfileMapper.insertSelective(profile);

            // 组装返回的日常审单核查业务序号
            IdVO idVO = new IdVO();
            idVO.setId(id);
            idVOS.add(idVO);
            entryIdViaXhMap.put(item.getEntryId(),id);
        });

        // 处理预警信息
        if (!entryIdViaXhMap.isEmpty()){
            writeOrDeleteInspectYjxx(inspectYjxxProfiles,entryIdViaXhMap,false);
        }
        return idVOS;
    }

    /**
     *  写入或删除预警信息
     * @param inspectYjxxProfiles 预警信息列表
     * @param entryIdViaXhMap 存放18位报关单对应的日常审单核查业务序号 {key=18位报关单号或代理证明号，value:日常审单核查业务序号}
     * @param deleteFlag  是否删除预警信息，新添加业务时，传值false。下达、退回时传值为true
     */
    public void writeOrDeleteInspectYjxx(List<InspectYjxxProfile> inspectYjxxProfiles, Map<String,Object> entryIdViaXhMap, Boolean deleteFlag){
        // 写入预警信息
        if (inspectYjxxProfiles != null && !CollectionUtils.isEmpty(inspectYjxxProfiles)){
            for (InspectYjxxProfile yjxxProfile : inspectYjxxProfiles){
                Long hxId = (Long)entryIdViaXhMap.get(yjxxProfile.getEntryId());
                if (hxId == null){
                    continue;
                }
                yjxxProfile.setHclx(TlConstUtil.INSPECT_TYPE_SD);
                yjxxProfile.setHxId(BigDecimal.valueOf(hxId));

                // 根据预警id和预警申报id先删除数据，再插入数据
                InspectYjxxProfile yjxxDelete = new InspectYjxxProfile();
                yjxxDelete.setYjId(yjxxProfile.getYjId());
                yjxxDelete.setYjSbid(yjxxProfile.getYjSbid());
                inspectYjxxProfileMapper.delete(yjxxDelete);
                yjxxProfile.setId(BigDecimal.valueOf(tpCommonService.nextVal(TlConstUtil.TABLE_INSPECT_YJXX)));
                inspectYjxxProfileMapper.insertSelective(yjxxProfile);
            }
        } else { // 删除预警信息
            if (deleteFlag){
                for (Map.Entry<String, Object> entry : entryIdViaXhMap.entrySet()) {
                    Long hxId = (Long) entry.getValue();
                    InspectYjxxProfile yjxxDelete = new InspectYjxxProfile();
                    yjxxDelete.setHclx(TlConstUtil.INSPECT_TYPE_SD);
                    yjxxDelete.setHxId(BigDecimal.valueOf(hxId));
                    inspectYjxxProfileMapper.delete(yjxxDelete);
                }
            }
        }
    }

    /**
     * 校正核查类型范围，并把结果写入到核查数据中
     * 1、若企业为生产类型，且该报关单的业务类型为视同自产时，购货合同和进项凭证类型可选；若非视同自产时，不可勾选；
     * 2、市县必备单证默认勾选；若业务类型为虚拟报关时，出口报关单不可勾选
     * 3、新增新增业务情况说明表标识（预警表中出口商品/供应商）,没有预警信息时，如果存在新增业务说明表，则删除
     * 4、2022年9号公告，新增必备单证：出口合同（0103）和委托报关单据（0105），如果新版单证备案启用日期 T在报关单退税申报日期之前，则不必备
     *  目前只有年度单证核查自动生成业务的时候(前端展示的核查类型范围选择页面，无法通过退税申报日期进行判断，默认的都是必备)，
     *  在自动创建的时候，如果退税申报日期在T之前，则需要把上述两个单证进行剔除操作
     * @param scqyCheck 生产企业标识
     * @param rangeSource 原核查类型范围
     * @param ywlxCode  业务类型代码
     * @param xzywsmCheck  需要判断新增业务情况说明表标识（预警表中出口商品/供应商）  false:不存在时，强制去掉新增业务说明表和自查表
     * @param ckhtWtbgdjDelCheck  出口合同（0103）和委托报关单据（0105）剔除标志
     */
    public String correctingRange(Boolean scqyCheck,String rangeSource, String ywlxCode,
                                  Boolean xzywsmCheck, Boolean ckhtWtbgdjDelCheck){
        //  业务类型代码是否包含视同自产
        boolean stzcCheck = true;
        // 业务类型代码是否包含虚拟报关单类型
        boolean  xnbgdCheck = true;
        List<String> rangeList =  Arrays.asList(rangeSource.split(","));
        // 业务类型代码
        if(StringUtils.isBlank(ywlxCode)){
            stzcCheck = false;
            xnbgdCheck = false;
        }else {
            String[] ywlxCodeStrList = ywlxCode.split(",");

            // 判断是否包含视同自产
            for (String ywlxCodeStr : ywlxCodeStrList){
                if (!SnippetUtils.judgeArrContainElement(InspectServiceImpl.ckywlxStzcArr,ywlxCodeStr)){
                    stzcCheck = false;
                }else {
                    stzcCheck = true;
                    break;
                }
            }
            // 判断是否包含虚拟报关单类型
            for (String ywlxCodeStr : ywlxCodeStrList){
                if (!SnippetUtils.judgeArrContainElement(InspectServiceImpl.ckywlxXnbgdArr,ywlxCodeStr)){
                    xnbgdCheck = false;
                }else {
                    xnbgdCheck = true;
                    break;
                }
            }
        }

        // 0101:购货合同  0203：进货凭证    0201:报关单
        /**
         * 1、若企业为生产类型，且该报关单的业务类型为视同自产时，购货合同和进项凭证类型可选；若非视同自产时，不可勾选；
         */
        if (scqyCheck && !stzcCheck){
            if (rangeList.contains(TlConstUtil.DZLX_GHHT)){
                // 删除购货合同
                rangeList = rangeList.stream().filter(e -> !TlConstUtil.DZLX_GHHT.equalsIgnoreCase(e)).collect(Collectors.toList());
            }
            if (rangeList.contains(TlConstUtil.DZLX_JHPZ)){
                // 删除进项凭证
                rangeList = rangeList.stream().filter(e -> !TlConstUtil.DZLX_JHPZ.equalsIgnoreCase(e)).collect(Collectors.toList());
            }
        }

        /**
         * 2、市县必备单证默认勾选；若业务类型为虚拟报关时，出口报关单不可勾选
         */
        if (xnbgdCheck){
            if (rangeList.contains(TlConstUtil.DZLX_BGD)){
                // 删除出口报关单
                rangeList = rangeList.stream().filter(e -> !TlConstUtil.DZLX_BGD.equalsIgnoreCase(e)).collect(Collectors.toList());
            }
        }

        // 3、校验新增业务情况说明表和新增业务自查表
        /**
         * xzywsmCheck: 日常审单校验新增业务标志  不为空并且没有预警信息时，强制去掉新增业务情况说明表和新增业务自查表
         */
        if (xzywsmCheck != null && !xzywsmCheck){
            if (rangeList.contains(TlConstUtil.DZLX_XZYWSMB)){
                // 删除新增业务说明表
                rangeList = rangeList.stream().filter(e -> !TlConstUtil.DZLX_XZYWSMB.equalsIgnoreCase(e)).collect(Collectors.toList());
            }
            if (rangeList.contains(TlConstUtil.DZLX_XZYWZCB)){
                // 删除新增业务自查表
                rangeList = rangeList.stream().filter(e -> !TlConstUtil.DZLX_XZYWZCB.equalsIgnoreCase(e)).collect(Collectors.toList());
            }
        }

        /**
         * 4、剔除单证出口合同（0103）和委托报关单据（0105）
         */
        if (ckhtWtbgdjDelCheck){
            if (rangeList.contains(TlConstUtil.DZLX_CKHT)){
                // 删除单证出口合同
                rangeList = rangeList.stream().filter(e -> !TlConstUtil.DZLX_CKHT.equalsIgnoreCase(e)).collect(Collectors.toList());
            }

            if (rangeList.contains(TlConstUtil.DZLX_WTBGDJ)){
                // 删除委托报关单据
                rangeList = rangeList.stream().filter(e -> !TlConstUtil.DZLX_WTBGDJ.equalsIgnoreCase(e)).collect(Collectors.toList());
            }
        }
        return rangeList.stream().map(String::valueOf).collect(Collectors.joining(","));
    }

    /**
     * 根据登记序号和申报业务种类获取申报年月批次列表
     * @param djxh 登记序号
     * @param sbywzl 申报业务种类
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    public List<InspectSbnypcVO> listSbnypcFromJs(String djxh,String sbywzl,Integer showLine){
        return shxtMapper.listSbnypcByDjxh(djxh,sbywzl,showLine);
    }

    /**
     * 根据登记序号和申报业务种类获取申报年月批次列表(某个年度)
     * @param djxh 登记序号
     * @param sbywzl 申报业务种类
     * @param sbnd 申报年度
     */
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    public List<InspectSbnypcVO> listSbnypcFromJs(String djxh,String sbywzl,String sbnd){
        return shxtMapper.listSbnypcByDjxhSbnd(djxh,sbywzl,sbnd);
    }

    /**
     *  获取日常审单核查预警信息
     * @param id 日常审单核查序号
     * @return 预警信息列表
     */
    public List<InspectYjxxChangeVO> listInspectDailyYjxx(Long id){
        List<InspectYjxxChangeVO> yjxxChangeVOS = inspectDailyMapper.listInspectDailyYjxx(id);
        return yjxxChangeVOS;
    }

    /**
     *  日常审单-申报撤回相关服务
     *  1、生成作废任务,交给线程池服务处理
     *  2、 状态"已上报"或者"已审核"，删除核查单证索引表和单证文件表
     * @param profile
     */
    public void declarationWithdraw4Daily(ExamineBusinessProfile profile){
        //生成作废任务,交给线程池服务处理
        //组装任务请求报文{tblname:edoc_examine_business,mainid:id,taskType:012}
        TaskReq taskReq012 = new TaskReq();
        taskReq012.setTblname(TlConstUtil.TABLE_EXAMINE_BUSINESS);
        taskReq012.setMainid(profile.getId().longValue());
        taskReq012.setTaskType(TlConstUtil.TASKTYPE_INSPECT_DAILY_WITHDRAW);
        taskService.taskPush(TlConstUtil.TASK_INSPECT_DAILY_WITHDRAW_GENERATE,profile.getNsrsbh(), GsonUtils.getDefaultGson().toJson(taskReq012));

        /**
         * 状态"已上报"或者"已审核"，删除核查单证索引表和单证文件表
         */
        if (TlConstUtil.INSPECT_STATUS_REPORT.equals(profile.getStatus()) || TlConstUtil.INSPECT_STATUS_VERITY.equals(profile.getStatus())){
            // 根据nsrshb+entryId查询单证索引表信息
            CatalogSecondProfile secondProfileRequest = new CatalogSecondProfile();
            secondProfileRequest.setNsrsbh(profile.getNsrsbh());
            secondProfileRequest.setEntryId(profile.getEntryId());
            List<CatalogSecondProfile> secondProfiles = catalogSecondMapper.select(secondProfileRequest);
            if(!CollectionUtils.isEmpty(secondProfiles)){
                secondProfiles.stream().forEach(second ->{
                    catalogSecondMapper.deleteByPrimaryKey(second);
                    if(second.getEdocId() != null){
                        CatalogFileProfile fileProfileRequest = new CatalogFileProfile();
                        fileProfileRequest.setEdocId(second.getEdocId());
                        fileProfileMapper.deleteByPrimaryKey(fileProfileRequest);
                    }
                });
            }
        }
    }

    public PageInfo dealPageInfo(List list) {
        PageInfo<List> pageInfo = new PageInfo();
        if(list != null && !list.isEmpty()) {
            Page page = (Page)list;
            com.github.pagehelper.PageInfo pi = page.toPageInfo();
            pageInfo.setPage(Integer.valueOf(pi.getPageNum())); // 当前页号
            pageInfo.setRecords((int)pi.getTotal()); // 总记录数
            pageInfo.setCount(Long.valueOf(pi.getTotal()));
            pageInfo.setTotal(Integer.valueOf(pi.getPages())); // 总页数
            pageInfo.setRows(pi.getList());
        } else {
            pageInfo.setPage(Integer.valueOf(1));
            pageInfo.setRecords(Integer.valueOf(0));
            pageInfo.setTotal(Integer.valueOf(0));
            pageInfo.setCount(Long.valueOf(0L));
            pageInfo.setRows(new ArrayList());
        }
        return pageInfo;
    }

    /**
     * @Description: 拆分ranges和noFileRanges
     * @Description: 将包含0306物流信息的ranges拆分为两部分：
     *               - ranges: 不包含0306的单证类型范围
     *               - noFileRanges: 0306物流信息（无文件调阅）
     * @Param: rangeSource 原始ranges字符串
     * @Return: Map<String, String> - 包含 "range" 和 "noFileRanges" 两个key
     * @Author: likun
     * @Date: 2026/9/22
     */
    public RangeSplitVO splitRangeAndNoFileRanges(String rangeSource) {
        String range = null;
        String noFileRanges = null;

        if (StringUtils.isNotBlank(rangeSource)) {
            List<String> rangeList = Arrays.asList(rangeSource.split(","));
            List<String> noFileList = new ArrayList<>();

            for (String r : rangeList) {
                if (TlConstUtil.DZLX_WLXX.equals(r)) {
                    // 物流信息归入noFileRanges
                    noFileList.add(r);
                }
            }

            if (!noFileList.isEmpty()) {
                noFileRanges = String.join(",", noFileList);
            }

            // ranges中移除物流信息
            List<String> finalRangeList = rangeList.stream()
                    .filter(r -> !TlConstUtil.DZLX_WLXX.equals(r))
                    .collect(Collectors.toList());
            if (!finalRangeList.isEmpty()) {
                range = String.join(",", finalRangeList);
            }
        }

        return new RangeSplitVO(range, noFileRanges);
    }

    /**
     * @Description: 合并ranges和noFileRanges
     * @Description: 将ranges和noFileRanges合并为完整的ranges，用于前端展示
     * @Param: range ranges字段（不含0306）
     * @Param: noFileRanges 无文件调阅单证类型范围
     * @Return: String 合并后的ranges
     * @Author: likun
     * @Date: 2026/9/22
     */
    public String mergeRangeAndNoFileRanges(String range, String noFileRanges) {
        List<String> rangeList = new ArrayList<>();

        // 添加ranges
        if (StringUtils.isNotBlank(range)) {
            rangeList.addAll(Arrays.asList(range.split(",")));
        }

        // 添加noFileRanges（如0306物流信息）
        if (StringUtils.isNotBlank(noFileRanges)) {
            rangeList.addAll(Arrays.asList(noFileRanges.split(",")));
        }

        return rangeList.isEmpty() ? null : String.join(",", rangeList);
    }
}
