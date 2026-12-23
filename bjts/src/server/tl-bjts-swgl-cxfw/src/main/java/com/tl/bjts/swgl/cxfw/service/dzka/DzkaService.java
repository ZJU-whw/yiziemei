package com.tl.bjts.swgl.cxfw.service.dzka;

import cn.hutool.core.date.StopWatch;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.tl.bjts.swgl.cxfw.dao.*;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.DzkaEnum;
import com.tl.bjts.swgl.cxfw.model.domain.InterfacePushNsrsbhModel;
import com.tl.bjts.swgl.cxfw.model.domain.InterfaceSendLogModel;
import com.tl.bjts.swgl.cxfw.model.domain.InterfaceServiceProfile;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.ApiBizMsg;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.DzkaResultCode;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.NewQyxxDTO;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.ReponseData;
import com.tl.bjts.swgl.cxfw.service.InterfaceLogService;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import com.tl.bjts.swgl.cxfw.utils.TlBeanUtils;
import com.tl.common.ext.utils.TlDateUtils;
import org.apache.shiro.util.CollectionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @description 电子口岸数据接口服务类
 * @author: Mamf
 * @date: 2025/10/10 13:42
 */
@Service
public class DzkaService extends RemoteBaseService{

    private static final Logger LOGGER = LoggerFactory.getLogger(DzkaService.class);

    @Resource
    TlJsxtMapper tlJsxtMapper;

    @Resource
    TlFxglMapper tlFxglMapper;

    @Resource
    InterfaceServiceProfileMapper interfaceServiceProfileMapper;

    @Resource
    InterfacePushNsrsbhModelMapper nsrsbhModelMapper;

    @Resource
    InterfaceLogService interfaceLogService;

    @Resource
    CommonService commonService;


    private static  <R> R parser(String resp,Class<R> clz){
        R r ;
        try {
            r = new Gson().fromJson(resp,clz);
        } catch (JsonSyntaxException e) {
            LOGGER.error("json error:",e);
            throw new BusinessException("平台接口访问异常！");
        }
        return r;
    }


    /**
     * 新增企业名单推送给电子口岸
     * @param profile
     * @param newQyxxDTO
     */
    public void pushNewQyxxTask(InterfaceServiceProfile profile, NewQyxxDTO newQyxxDTO) {

        StopWatch stopWatch = new StopWatch("【推送数据环节】");

        Date now = new Date();
        String pushTime = TlDateUtils.format(now, "yyyy-MM-dd HH:mm:ss");
        newQyxxDTO.setPushTime(pushTime);

        stopWatch.start("生成报文");
        //1、组织请求报文
        ApiBizMsg requestBody = getRequestBody(DzkaEnum.JKF_0_0001.getCode(), new Gson().toJson(newQyxxDTO));
        stopWatch.stop();

        //2、发送请求前记录日志
        InterfaceSendLogModel interfaceSendLogModel = interfaceLogService.saveSendLog(now,requestBody,null);

        stopWatch.start("发送请求");
        //3、调用接口，发送请求
        String reponse = doRequestFormDataPost(requestBody);
        ReponseData result = parser(reponse, ReponseData.class);
        stopWatch.stop();


        //4、更新日志记录，记录返回时间和返回报文信息
        //5、更新返回报文
        stopWatch.start("更新报文");
        interfaceLogService.updateLogResponseDate(interfaceSendLogModel.getBizid(),reponse, result.getCode(), new Date());
        stopWatch.stop();

        if(!DzkaResultCode.SUCCESS.getCode().equals(result.getCode())){
            throw new BusinessException(result.getMessage()!=null?"接口调用失败，返回平台层错误信息："+result.getMessage():"接口调用失败");
        }else {
            String innerJson = new Gson().fromJson(result.getMessage(), String.class);
            ReponseData bizResult = parser(innerJson, ReponseData.class);
            if(!DzkaResultCode.SUCCESS.getCode().equals(bizResult.getStatus())){
                throw new BusinessException(bizResult.getMessage()!=null?"接口调用失败，返回业务层错误："+bizResult.getMessage():"接口调用失败");
            }
        }

        LOGGER.debug(stopWatch.prettyPrint());

        //填充推送的最新时间
        profile.setLasttime(now);
    }


    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public InterfaceServiceProfile getInterfaceProfile(String bizCode) {
        InterfaceServiceProfile profile = new InterfaceServiceProfile();
        profile.setAppid(dzkaProperties.getAppid());
        profile.setServname(bizCode);
        return interfaceServiceProfileMapper.selectOne(profile);
    }

    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void updateInterfaceServiceProfile(InterfaceServiceProfile interfaceProfile) {
        interfaceServiceProfileMapper.updateByPrimaryKeySelective(interfaceProfile);
    }

    @TargetDataSource(name= MultipleDataSourceHolder.JSXT)
    public NewQyxxDTO getNewPushDatalist(Date lasttime, List<String> nsrs, int pageSize, String lastDjxh, Date endDay) {

        NewQyxxDTO newQyxxDTO = new NewQyxxDTO();
        newQyxxDTO.setLastMaxDjxh(lastDjxh);

        StopWatch stopWatch = new StopWatch("【提取数据】");
        stopWatch.start("查询分页数据");
        List<NewQyxxDTO.DzkaPushQyxx> companyList = tlJsxtMapper.selectNewQyxx(lasttime, pageSize,lastDjxh,endDay);
        if(!CollectionUtils.isEmpty(companyList)){
            NewQyxxDTO.DzkaPushQyxx dzkaPushQyxx = companyList.get(companyList.size() - 1);
            newQyxxDTO.setLastMaxDjxh(dzkaPushQyxx.getDjxh());
        }
        stopWatch.stop();

        if (!CollectionUtils.isEmpty(nsrs)) {
            stopWatch.start("查询纳税人补偿数据");
            List<NewQyxxDTO.DzkaPushQyxx> missionlist = tlJsxtMapper.selectQyxxByNsrs(nsrs);
            stopWatch.stop();

            //合并后去重
            stopWatch.start("数据合并");
            List<NewQyxxDTO.DzkaPushQyxx> mergedList = Stream.concat(
                    companyList.stream(),
                    missionlist.stream()
            ).collect(Collectors.toList());
            stopWatch.stop();

            stopWatch.start("去重复处理");
            newQyxxDTO.setCompanyList(deduplicateCompanyList(mergedList));
            stopWatch.stop();
        } else {
            stopWatch.start("去重复处理");
            newQyxxDTO.setCompanyList(deduplicateCompanyList(companyList));
            stopWatch.stop();
        }

        LOGGER.info("【本批最大的登记序号】："+newQyxxDTO.getLastMaxDjxh()+" "+stopWatch.prettyPrint());
        if(CollectionUtils.isEmpty(newQyxxDTO.getCompanyList())){
            return null;
        } else {
            return newQyxxDTO;
        }
    }

    // 单独对 companyList 去重：按scc去重，相同scc保留rgDate最大的对象
    public  List<NewQyxxDTO.DzkaPushQyxx> deduplicateCompanyList(List<NewQyxxDTO.DzkaPushQyxx> companyList) {
        // 日期格式（根据实际rgDate格式调整，例如"yyyy-MM-dd"、"yyyyMMdd"等）
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        return companyList.stream()
                .collect(Collectors.toMap(
                        // 1. 以scc为key（去重依据）
                        NewQyxxDTO.DzkaPushQyxx::getScc,
                        // 2. 以对象本身为value
                        dto -> dto,
                        // 3. 冲突策略：scc相同时，保留rgDate最大的对象
                        (existingDto, newDto) -> {
                            // 解析现有对象和新对象的rgDate
                            LocalDate existingDate = parseRgDate(existingDto.getRgDate(), dateFormatter);
                            LocalDate newDate = parseRgDate(newDto.getRgDate(), dateFormatter);
                            // 保留日期更大的对象
                            return existingDate.isAfter(newDate) ? existingDto : newDto;
                        }
                ))
                .values() // 提取去重后的对象集合
                .stream()
                // 可选：按rgDate从大到小排序（整体排序）
                .sorted((dto1, dto2) -> {
                    LocalDate date1 = parseRgDate(dto1.getRgDate(), dateFormatter);
                    LocalDate date2 = parseRgDate(dto2.getRgDate(), dateFormatter);
                    return date2.compareTo(date1); // 降序
                })
                .collect(Collectors.toList());
    }

    // 辅助方法：解析rgDate，处理null和格式错误
    private   LocalDate parseRgDate(String rgDate, DateTimeFormatter formatter) {
        if (rgDate == null || rgDate.trim().isEmpty()) {
            return LocalDate.MIN; // 空值视为最小日期（优先保留非空值）
        }
        try {
            return LocalDate.parse(rgDate, formatter);
        } catch (Exception e) {
            // 格式错误时也视为最小日期（避免解析失败）
            return LocalDate.MIN;
        }
    }


    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<String> fillMissionPushData() {

        Example ep = new Example(InterfacePushNsrsbhModel.class);
        Example.Criteria criteria = ep.createCriteria();
        criteria.andIsNull("pushTime");
        List<InterfacePushNsrsbhModel> nsrsbhModels = nsrsbhModelMapper.selectByExample(ep);

        List<String> nsrxx = new ArrayList<>();
        for (InterfacePushNsrsbhModel nsrsbhModel : nsrsbhModels) {
            nsrxx.add(nsrsbhModel.getNsrsbh());
        }

        return nsrxx;
    }

    /**
     * 更新纳税人推送记录和时间，包括补偿更新的数据
     * @param pushTime
     * @param newQyxxDTO
     */
    public void updatePusNsrxx(Date pushTime, NewQyxxDTO newQyxxDTO) {
        List<NewQyxxDTO.DzkaPushQyxx> companyList = newQyxxDTO.getCompanyList();
        for (NewQyxxDTO.DzkaPushQyxx qyxx : companyList) {
            String scc = qyxx.getScc();

            InterfacePushNsrsbhModel nsrsbhModel = new InterfacePushNsrsbhModel();
            nsrsbhModel.setNsrsbh(scc);
            InterfacePushNsrsbhModel selectOne = nsrsbhModelMapper.selectOne(nsrsbhModel);
            if(selectOne==null){
                nsrsbhModel.setId(commonService.nextVal("INTERFACE_PUSH_NSRSBH"));
                nsrsbhModel.setPushTime(pushTime);
                nsrsbhModelMapper.insert(nsrsbhModel);
            }else {
                selectOne.setPushTime(pushTime);
                nsrsbhModelMapper.updateByPrimaryKeySelective(selectOne);
            }
        }
    }

    public void executePushJob(InterfaceServiceProfile interfaceProfile, NewQyxxDTO newQyxxDTO, Integer pushSize) {


        List<List> lists = TlBeanUtils.splitList(newQyxxDTO.getCompanyList(), pushSize);
        for (List<NewQyxxDTO.DzkaPushQyxx> list : lists) {
            newQyxxDTO.setCompanyList(list);
            //2、增量推送新增企业,推送成功之后返回流水号，同时填充更新最新一次推送时间
            pushNewQyxxTask(interfaceProfile,newQyxxDTO);

            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
            updatePusNsrxx(interfaceProfile.getLasttime(),newQyxxDTO);
        }
    }
}
