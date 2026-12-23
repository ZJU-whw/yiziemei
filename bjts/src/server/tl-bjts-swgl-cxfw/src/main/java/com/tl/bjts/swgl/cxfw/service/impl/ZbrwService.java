package com.tl.bjts.swgl.cxfw.service.impl;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.dao.MsgPushPlanModelMapper;
import com.tl.bjts.swgl.cxfw.dao.MsgPushUserModelMapper;
import com.tl.bjts.swgl.cxfw.dao.TlMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.ResultCode;
import com.tl.bjts.swgl.cxfw.model.domain.MsgPushDataModel;
import com.tl.bjts.swgl.cxfw.model.domain.MsgPushPlanModel;
import com.tl.bjts.swgl.cxfw.model.domain.MsgPushUserModel;
import com.tl.bjts.swgl.cxfw.model.dto.NsrsbhDTO;
import com.tl.bjts.swgl.cxfw.model.dto.SysParamDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ZbrwCxDTO;
import com.tl.bjts.swgl.cxfw.model.dto.hdsj.FhcxDTO;
import com.tl.bjts.swgl.cxfw.model.dto.nkgl.MsgPushUserSaveDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ZbrwUserVo;
import com.tl.bjts.swgl.cxfw.model.vo.ZbrwVo;
import com.tl.bjts.swgl.cxfw.model.vo.hdsjvo.HdzbrwVo;
import com.tl.bjts.swgl.cxfw.utils.TlBeanUtils;
import com.tl.bjts.swgl.cxfw.utils.TlConst;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.StringUtils;
import com.tl.common.ext.utils.TlDateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.BufferOverflowException;
import java.util.*;
import java.util.stream.Collectors;


/**
 * @author: Mamf
 * @date: 2022/6/28
 * @description
 */
@Service
public class ZbrwService {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    CommonService commonService;

    @Autowired
    TlMapper tlMapper;

    @Autowired
    AppProperties appProperties;

    @Autowired
    MsgPushPlanModelMapper msgPushPlanModelMapper;

    @Autowired
    MsgPushUserModelMapper msgPushUserModelMapper;


    @TargetDataSource(name= MultipleDataSourceHolder.SHXT)
    public List<ZbrwVo> queryZbrwList(ZbrwCxDTO dto) {

        List<ZbrwVo> retList = new ArrayList<>();

        dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));

        List<ZbrwVo> zbrwVos = tlMapper.queryZbrwList(dto);

        String blqx = dto.getBlqx();

        Map<String,String>  gllbMap=getGllbMap();

        for (ZbrwVo zbrwVo : zbrwVos) {

            String ckqygllb_dm = zbrwVo.getCkqygllb_dm();
            if(StringUtils.isEmpty(ckqygllb_dm)){
                continue;
            }


            int days  = calJobDays(zbrwVo.getQdsj(),new Date());

            BigDecimal workingdays;

            String hh = TlDateUtils.format(zbrwVo.getQdsj(), "HH");
            String hhNow = TlDateUtils.format(new Date(), "HH");
            BigDecimal first = new BigDecimal(hh).divide(new BigDecimal(24),1, RoundingMode.HALF_UP);
            BigDecimal end = new BigDecimal(hhNow).divide(new BigDecimal(24),1, RoundingMode.HALF_DOWN);

            workingdays=new BigDecimal(days-1).subtract(first).add(end);
            zbrwVo.setWorkingdays(workingdays);


            String profile = gllbMap.get(ckqygllb_dm);
            String[] split = profile.split(",");

            zbrwVo.setTxMidDay(new BigDecimal(split[1]).subtract(new BigDecimal(0.5)));

            if("1".equals(blqx) && workingdays.compareTo(new BigDecimal(split[0]))>=0
                    && workingdays.compareTo(new BigDecimal(split[1]))<=0){
                retList.add(zbrwVo);
            }else if("2".equals(blqx) && workingdays.compareTo(new BigDecimal(split[1]))>=0){
                retList.add(zbrwVo);
            }else if(StringUtils.isEmpty(blqx)){
                retList.add(zbrwVo);
            }

        }

        return retList;

    }

    private Map<String,String> getGllbMap() {

        ZbrwService currentProxy = (ZbrwService)AopContext.currentProxy();

        List<Map> zbrwYqcs = currentProxy.getZbrwYqcs();
        Map<String,String>  gllbMap = new HashMap<>();
        for (Map zbrwYqc : zbrwYqcs) {
            gllbMap.put((String)zbrwYqc.get("DCODE"),(String)zbrwYqc.get("DVALUE"));
        }

        return gllbMap;
    }



    public    int calJobDays(Date startTime, Date endTime) {

        int jobDays = 0;

        //从startTime开始循环，若该日期不是节假日或者不是周六日则天数+1
        Date flag = TlDateUtils.parseString2Date(TlDateUtils.format(startTime,"yyyy-MM-dd"),"yyyy-MM-dd");//设置循环开始日期
        Calendar cal = Calendar.getInstance();

        String holidays = appProperties.getHolidays();

        String weekJobs = appProperties.getWeekJobs();


        //循环遍历每个日期
        while (flag.compareTo(endTime) <0){

            String formatDay = TlDateUtils.format(flag, "yyyyMMdd");

            cal.setTime(flag);

            //判断是否为周六日
            int week = cal.get(Calendar.DAY_OF_WEEK) - 1;
            if (week == 0 || week == 6) {//0为周日，6为周六

                if(weekJobs.contains(formatDay)){
                    jobDays = jobDays + 1;
                }

                //跳出循环进入下一个日期
                cal.add(Calendar.DAY_OF_MONTH, +1);
                flag = cal.getTime();
                continue;
            }




            if(holidays.contains(formatDay)){
                //跳出循环进入下一个日期
                cal.add(Calendar.DAY_OF_MONTH, +1);
                flag = cal.getTime();
                continue;
            }

            //不是节假日，天数+1
            jobDays = jobDays + 1;
             //日期往后加一天
            cal.add(Calendar.DAY_OF_MONTH, +1);
            flag = cal.getTime();

        }

        return jobDays;

    }


    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<Map> getZbrwYqcs() {

        return tlMapper.selectSysPramByType(TlConst.SYSPARAM_YQCS);
    }

    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void updateYqcs(List<SysParamDTO> retlist) {

        for (SysParamDTO sysParamDTO : retlist) {

            if(StringUtils.isEmpty(sysParamDTO.getDcode())){
                return;
            }

            sysParamDTO.setDtype(TlConst.SYSPARAM_YQCS);

            tlMapper.updateYqcs(sysParamDTO);
        }

    }


    @TargetDataSource(name= MultipleDataSourceHolder.SHXT)
    public void processZbrwtxTask() {

        String gllb = "A,B,a,b";


        ZbrwCxDTO zbrwCxDTO = new ZbrwCxDTO();

        zbrwCxDTO.setBlqx("1");
        List<ZbrwVo> zbrwVos = queryZbrwList(zbrwCxDTO);

        //预警级消息提醒任务
        Map<String, List<ZbrwVo>>  maps = new HashMap<>();
        List<ZbrwVo> collect = zbrwVos.stream()
                .filter(zbrwVo -> zbrwVo.getWorkingdays().compareTo(zbrwVo.getTxMidDay())>=0 && gllb.contains(zbrwVo.getCkqygllb_dm()))
                .collect(Collectors.toList());
        fillSwjgPushMap(maps,collect);



        //提醒级消息提醒任务
        Map<String, List<ZbrwVo>>  maps2 = new HashMap<>();
        collect = zbrwVos.stream().filter(zbrwVo -> zbrwVo.getWorkingdays().compareTo(zbrwVo.getTxMidDay())<0 && gllb.contains(zbrwVo.getCkqygllb_dm()))
                .collect(Collectors.toList());
        fillSwjgPushMap(maps2,collect);


        /**
         * 触发预警级任务以及同时触发预警和提醒任务推送
         */
        ZbrwService currentProxy = (ZbrwService)AopContext.currentProxy();
        for (Map.Entry<String, List<ZbrwVo>> entry : maps.entrySet()) {

            String swjgDm = entry.getKey();

            int n1 = entry.getValue().size();

            if(maps2.containsKey(swjgDm)){

                int n2 = maps2.get(swjgDm).size();

                currentProxy.generatePushMsgPlan(n1,n2,swjgDm);

            }else {

                currentProxy.generatePushMsgPlan(n1,0,swjgDm);
            }

        }


        /**
         * 提醒级任务推送
         */
        for (Map.Entry<String, List<ZbrwVo>> entry : maps2.entrySet()) {

            String swjgDm = entry.getKey();
            int n2 = entry.getValue().size();

            if(!maps.containsKey(swjgDm)){
                currentProxy.generatePushMsgPlan(0,n2,swjgDm);

            }
        }


    }


    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void generatePushMsgPlan(int n1, int n2, String swjgDm) {

        List<ZbrwUserVo> zbrwUserVos = tlMapper.queryZbrwUserList(swjgDm);


        for (ZbrwUserVo zbrwUserVo : zbrwUserVos) {

            String tips = StringUtils.isEmpty(zbrwUserVo.getSwjg_jc())?"您部门":zbrwUserVo.getSwjg_jc();

            String content;
            String tag ;
            if(n1!=0 && n2!=0){
                tag="0";
                content = appProperties.getContentN1N2().replace("#{N1}", n1 + "").replace("#{N2}", n2 + "").replace("#{swjgjc}", tips);
            }else if(n1!=0){
                tag="1";
                content = appProperties.getContentN1().replace("#{N1}", n1 + "").replace("#{swjgjc}", tips);
            }else {
                tag="2";
                content = appProperties.getContentN2().replace("#{N2}", n2 + "").replace("#{swjgjc}", tips);
            }

            String contentTag = TlDateUtils.format(new Date(),"yyyy-MM-dd")+"-"+tag;
            if("2".equals(zbrwUserVo.getJob_type()) && !existMsgTag(zbrwUserVo.getId(),contentTag)){

                MsgPushPlanModel msgPushPlanModel = new MsgPushPlanModel();
                msgPushPlanModel.setId(new BigDecimal(commonService.nextVal("msg_push_plan")));
                msgPushPlanModel.setUserid(zbrwUserVo.getId());

                msgPushPlanModel.setPlanFlag("0");
                msgPushPlanModel.setPlanTag(contentTag);
                msgPushPlanModel.setQybz("Y");

                msgPushPlanModel.setSendType("0");
                msgPushPlanModel.setSendTarg(zbrwUserVo.getPhone());
                msgPushPlanModel.setTscs(0L);
                msgPushPlanModel.setCrtime(new Date());



                msgPushPlanModel.setContent(content);

                msgPushPlanModelMapper.insertSelective(msgPushPlanModel);

            }

        }

    }


    private void fillSwjgPushMap(Map<String, List<ZbrwVo>>  maps, List<ZbrwVo> zbrwVos){

        for (ZbrwVo zbrwVo : zbrwVos) {

            if(maps.containsKey(zbrwVo.getSwjg_dm())) {
                List<ZbrwVo> zbrwVoList = maps.get(zbrwVo.getSwjg_dm());
                zbrwVoList.add(zbrwVo);
            }else{
                List<ZbrwVo> list = new ArrayList<>();
                list.add(zbrwVo);
                maps.put(zbrwVo.getSwjg_dm(),list);
            }

        }

    }

    @TargetDataSource(name= MultipleDataSourceHolder.SHXT)
    public void processHdrwtxTask() {

        FhcxDTO fhcxDTO = new FhcxDTO();
        fhcxDTO.setFuhStatus("3");

        List<HdzbrwVo> hdzbrwVos = tlMapper.queryHdzbrwcx(fhcxDTO);


        //预警级消息提醒任务
        Map<String, List<HdzbrwVo>>  maps = new HashMap<>();
        List<HdzbrwVo> collect = hdzbrwVos.stream().filter(hdzbrwVo -> calJobDays(new Date(),hdzbrwVo.getFuhjzrq_1())<=3).collect(Collectors.toList());
        fillSwjgPushHdrwMap(maps,collect);



        //提醒级消息提醒任务
        Map<String, List<HdzbrwVo>>  maps2 = new HashMap<>();
        List<HdzbrwVo> collect2 = new ArrayList<>();
        for (HdzbrwVo hdzbrwVo : hdzbrwVos) {
            int days = calJobDays(new Date(), hdzbrwVo.getFuhjzrq_1());

            if(days<=5 && days>3){
                collect2.add(hdzbrwVo);
            }
        }
        fillSwjgPushHdrwMap(maps2,collect2);



        ZbrwService currentProxy = (ZbrwService)AopContext.currentProxy();

        Set<String> hdbhs =  new HashSet<>();
        /**
         * 触发预警级任务以及同时触发预警和提醒任务推送
         */
        String yjLev = "0";
        currentProxy.processMutiPlan(maps,hdbhs,yjLev);

        /**
         * 提醒级任务推送
         */
        yjLev = "1";
        currentProxy.processMutiPlan(maps2,hdbhs,yjLev);


    }


    /**
     * 处理批量推送任务
     * @param maps
     * @param hdbhs
     * @param levl
     */
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void processMutiPlan(Map<String, List<HdzbrwVo>>  maps,Set<String> hdbhs ,String levl){

        for (Map.Entry<String, List<HdzbrwVo>> entry : maps.entrySet()) {

            String swjgDm = entry.getKey();
            for (HdzbrwVo hdzbrwVo : entry.getValue()) {

                if(!hdbhs.contains(hdzbrwVo.getWsbh())){
                    generatePushHdrwMsgPlan(swjgDm,hdzbrwVo,levl);
                }

            }
        }
    }

    /**
     * 生成单条推送任务消息
     * @param swjgDm
     * @param hdzbrwVo
     * @param levl
     */
    private void generatePushHdrwMsgPlan(String swjgDm, HdzbrwVo hdzbrwVo,String levl) {


        List<ZbrwUserVo> zbrwUserVos = tlMapper.queryZbrwUserList(swjgDm);

        String yn = TlDateUtils.format(new Date(),"yyyyMMdd");
        String zjrq = TlDateUtils.format(hdzbrwVo.getFuhjzrq_1(),"yyyyMMdd");


        for (ZbrwUserVo zbrwUserVo : zbrwUserVos) {

            String pre;
            if("1".equals(zbrwUserVo.getJob_type())){
                pre = "局长";
            }else {
                pre = "科（股）长";
            }

            String tag = hdzbrwVo.getWsbh()+"-"+zjrq+"-"+levl;

            if(!existMsgTag(zbrwUserVo.getId(),tag)){

                MsgPushPlanModel msgPushPlanModel = new MsgPushPlanModel();
                msgPushPlanModel.setId(new BigDecimal(commonService.nextVal("msg_push_plan")));
                msgPushPlanModel.setUserid(zbrwUserVo.getId());

                msgPushPlanModel.setPlanFlag("0");


                msgPushPlanModel.setPlanTag(tag);
                msgPushPlanModel.setQybz("Y");

                msgPushPlanModel.setSendType("0");
                msgPushPlanModel.setSendTarg(zbrwUserVo.getPhone());
                msgPushPlanModel.setTscs(0L);
                msgPushPlanModel.setCrtime(new Date());

                String content;
                if("0".equals(levl)){
                    content = appProperties.getHdcontent2().replace("#{swjgjc}",zbrwUserVo.getSwjg_jc()).replace("#{job}",pre)
                            .replace("#{jzrq}",zjrq).replace("#{bh}",hdzbrwVo.getWsbh());
                }else {
                    content = appProperties.getHdcontent1().replace("#{swjgjc}",zbrwUserVo.getSwjg_jc()).replace("#{job}",pre)
                            .replace("#{jzrq}",zjrq).replace("#{bh}",hdzbrwVo.getWsbh());
                }


                msgPushPlanModel.setContent(content);

                msgPushPlanModelMapper.insertSelective(msgPushPlanModel);
            }

        }

    }

    /**
     * 判断是否已经存在同样的短信
     * @param id
     * @param tag
     * @return
     */

    private boolean existMsgTag(BigDecimal id, String tag) {



        MsgPushPlanModel p = new MsgPushPlanModel();
        p.setUserid(id);
        p.setPlanTag(tag);

        MsgPushPlanModel planModel = msgPushPlanModelMapper.selectOne(p);

        return planModel!=null;
    }

    private void fillSwjgPushHdrwMap(Map<String, List<HdzbrwVo>>  maps, List<HdzbrwVo> hdzbrwVos){

        for (HdzbrwVo zbrwVo : hdzbrwVos) {

            if(maps.containsKey(zbrwVo.getGhfzgswjg_dm())) {
                List<HdzbrwVo> zbrwVoList = maps.get(zbrwVo.getGhfzgswjg_dm());
                zbrwVoList.add(zbrwVo);
            }else{
                List<HdzbrwVo> list = new ArrayList<>();
                list.add(zbrwVo);
                maps.put(zbrwVo.getGhfzgswjg_dm(),list);
            }

            if(zbrwVo.getGhfzgswjg_dm().equals(zbrwVo.getZgswskfj_dm())){
                continue;
            }

            if(maps.containsKey(zbrwVo.getZgswskfj_dm())) {
                List<HdzbrwVo> zbrwVoList = maps.get(zbrwVo.getZgswskfj_dm());
                zbrwVoList.add(zbrwVo);
            }else{
                List<HdzbrwVo> list = new ArrayList<>();
                list.add(zbrwVo);
                maps.put(zbrwVo.getZgswskfj_dm(),list);
            }

        }

    }


    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List getPushDataList(NsrsbhDTO dto, String qxdm) {
        if(StringUtils.isEmpty(dto.getOrderSql())){
            dto.setOrderSql("nsrsbh asc");
        }

        String preSwjgdm = TlUtils.getPreSwjgdm(dto.getSwjgDm());

        dto.setSwjgDm(preSwjgdm);

        //PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        commonService.setPageParamWithOrder(dto);

        return tlMapper.queryPushDataList(dto.getSwjgDm(),dto.getQybs(),dto.getBiztype(),qxdm,dto.getStartTbDate(),dto.getEndTbDate());


    }

    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void addMsgPlanUser(MsgPushUserSaveDTO dto) {
        MsgPushUserModel model = new MsgPushUserModel();
        BeanUtils.copyProperties(dto,model);
        model.setCrtime(new Date());
        model.setUptime(new Date());
        model.setId(new BigDecimal(commonService.nextVal("MSG_PUSH_USER")));
        msgPushUserModelMapper.insertSelective(model);
    }

    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void updateMsgPlanUser(MsgPushUserSaveDTO dto,String qxSwjg) {
        MsgPushUserModel model = msgPushUserModelMapper.selectByPrimaryKey(dto.getId());
        if (null != model && model.getSwjgDm().startsWith(qxSwjg)){
            BeanUtils.copyProperties(dto,model);
            model.setUptime(new Date());
            msgPushUserModelMapper.updateByPrimaryKeySelective(model);
        }

    }

    /**
     * 校验手机号号码是否已存在
     * @param dto
     */
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void checkPhone(MsgPushUserSaveDTO dto) {
        MsgPushUserModel param = new MsgPushUserModel();
        param.setSwjgDm(dto.getSwjgDm());
        param.setPhone(dto.getPhone());
        List<MsgPushUserModel> list = msgPushUserModelMapper.select(param);
        if (!CollectionUtils.isEmpty(list)){
            if (null != dto.getId()){
                if (list.size() == 1 && list.get(0).getId().equals(dto.getId())){
                }else {
                    throw new BusinessException("手机号码已存在");
                }
            }else {
                throw new BusinessException("手机号码已存在");
            }
        }

    }

    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<MsgPushUserModel> getPushUserList(String qxdm) {

        Example ep = new Example(MsgPushUserModel.class);
        Example.Criteria criteria = ep.createCriteria();

        criteria.andLike("swjgDm",qxdm+"%");
        ep.setOrderByClause(" SWJG_DM,USERNAME ");

        return msgPushUserModelMapper.selectByExample(ep);
    }

    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void delMsgPlanUser(BigDecimal id, String qxSwjg) {

        MsgPushUserModel userModel = msgPushUserModelMapper.selectByPrimaryKey(id);

        if(userModel==null || !userModel.getSwjgDm().startsWith(qxSwjg)){
            throw new BusinessException(ResultCode.AUTH_ERROR);
        }

        msgPushUserModelMapper.deleteByPrimaryKey(id);
    }
}
