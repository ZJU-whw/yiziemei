package com.tl.bjts.fetch.data.service.hisdata;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.fetch.data.conf.AppProperties;
import com.tl.bjts.fetch.data.dao.BjtsMapper;
import com.tl.bjts.fetch.data.dao.jdgl.CktsSbMdtCkmxProfileMapper;
import com.tl.bjts.fetch.data.dao.jdgl.CktsSbMdtHzbProfileMapper;
import com.tl.bjts.fetch.data.dao.jdgl.CktsSbMtsCkmxProfileMapper;
import com.tl.bjts.fetch.data.dao.jdgl.CktsSbMtsJhmxProfileMapper;
import com.tl.bjts.fetch.data.dao.scjljg.JljgHxMapper;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;
import com.tl.bjts.fetch.data.exception.BusinessException;
import com.tl.bjts.fetch.data.model.ResultCode;
import com.tl.bjts.fetch.data.model.TLITEListInfo;
import com.tl.bjts.fetch.data.model.bo.*;
import com.tl.bjts.fetch.data.model.domain.jljghx.Rwtxb;
import com.tl.bjts.fetch.data.model.dto.HisDataDownloadDTO;
import com.tl.bjts.fetch.data.model.jdgl.domain.CktsSbMdtCkmxProfile;
import com.tl.bjts.fetch.data.model.jdgl.domain.CktsSbMdtHzbProfile;
import com.tl.bjts.fetch.data.model.jdgl.domain.CktsSbMtsCkmxProfile;
import com.tl.bjts.fetch.data.model.jdgl.domain.CktsSbMtsJhmxProfile;
import com.tl.bjts.fetch.data.service.CommonServiceImpl;
import com.tl.bjts.fetch.data.service.hisdata.shxt.GcYwlcInfoHisService;
import com.tl.bjts.fetch.data.service.jljghx.impl.JljgHxServiceImpl;
import com.tl.bjts.fetch.data.utils.GZipUitl;
import com.tl.bjts.fetch.data.utils.ParamUtils;
import com.tl.bjts.fetch.data.utils.SnippetUtils;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.GsonUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * @描述: 历史数据下载服务实现类
 * @作者: likun
 * @时间: 2023/7/7 10:23
 */
@Service
public class HisDataDownloadService {
    private Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private JljgHxServiceImpl jljgHxService;
    @Autowired
    private GcYwlcInfoHisService gcYwlcInfoHisService;
    @Autowired
    private CommonServiceImpl commonService;
    @Autowired
    private AppProperties appProperties;
    @Autowired
    private JljgHxMapper jljgHxMapper;
    @Autowired
    private BjtsMapper bjtsMapper;
    @Autowired
    private CktsSbMdtCkmxProfileMapper cktsSbMdtCkmxProfileMapper;
    @Autowired
    private CktsSbMdtHzbProfileMapper cktsSbMdtHzbProfileMapper;
    @Autowired
    private CktsSbMtsCkmxProfileMapper cktsSbMtsCkmxProfileMapper;
    @Autowired
    private CktsSbMtsJhmxProfileMapper cktsSbMtsJhmxProfileMapper;

    /**
     *  执行下载历史申报数据
     *  1、根据请求中申请时间区间查询相应的所属期批次列表，然后封装数据写入到sb_his_sjfk表中，供请求方调用
     * @param rwtxb 任务提醒表
     * @param nsrMap 纳税人信息
     */
    public void executeDownloadHisData(Rwtxb rwtxb, Map nsrMap) {
        String qyhgdm = (String)nsrMap.get("qyhgdm"); // 企业海关代码
        String djxh = jljgHxService.getDjxhByQyhgdm(qyhgdm); // 登记序号
        String ywqx = rwtxb.getYwqx();// 申请下载历史申报数据的时间范围（json格式）
        Long applyId = rwtxb.getYwgjz();//业务关键字（这里是调用方申请id）
        String sbywbDm = rwtxb.getYwlx_dm(); // 申报业务表代码
        try {
            if (applyId == null || StringUtils.isBlank(ywqx) || StringUtils.isBlank(sbywbDm)) {
                throw new BusinessException(ResultCode.INVALID_PARAM);
            }
            // 金三审核系统中流程税务事项代码
            String lcswsxDm = "LCSXA081038001";
            if (Objects.equals(sbywbDm,"A0301001")) {
                lcswsxDm = "LCSXA081039001";
            }
            // 获取请求下载的时间范围
            DateIntervalBO dateIntervalBO = GsonUtils.getDefaultGson().fromJson(ywqx, DateIntervalBO.class);
            if (dateIntervalBO == null) {
                throw new BusinessException(ResultCode.INVALID_PARAM.getMsg() + ":请求下载的时间范围不合规。");
            }
            String startDate = dateIntervalBO.getStartDate();
            String endDate = dateIntervalBO.getEndDate();

            /**
             *  从审核系统中获取历史申报数据-业务办理信息表
             */
            HisDataDownloadDTO downloadDTO = new HisDataDownloadDTO();
            downloadDTO.setDjxh(djxh);
            downloadDTO.setQyhgdm(qyhgdm);
            downloadDTO.setLcswsx(lcswsxDm);
            downloadDTO.setStartDate(startDate);
            downloadDTO.setEndDate(endDate);
            downloadDTO.setApplyId(applyId);
            String transno = SnippetUtils.getTransNo(); // 流水号，便于后续日志记录信息
            downloadDTO.setTransno(transno);

            logger.info("流水号:{},[qyhgdm:{}, applyId:{}, startDate:{}, endDate{}]从金三系统获取所属期批次列表", transno, qyhgdm, applyId, startDate, endDate);
            List<Map> list = ListHisSbDataFromShxt(downloadDTO);
            if (CollectionUtils.isEmpty(list)) {
                logger.info("流水号:{},未获取到数据", transno);
                return;
            }

            /**
             *  处理每个所属期批次内的数据
             */
            buildHisSbData(downloadDTO, list);
        } catch (BusinessException be) {
            throw be;
        } catch (Exception e) {
            throw new BusinessException(e.toString());
        }
    }

    /**
     *  从审核系统中获取历史申报数据-业务办理信息表
     * @param dto
     * @return
     */
    public List<Map> ListHisSbDataFromShxt(HisDataDownloadDTO dto) {
        /**
         *  获取业务办理信息，用户获取启动时间内的所属期批次
         */
        Map paramMap = new HashMap();
        paramMap.put("qyhgdm", dto.getQyhgdm());
        paramMap.put("lcswsx_dm", dto.getLcswsx());
        paramMap.put("sbrqq", dto.getStartDate());
        paramMap.put("sbrqz", dto.getEndDate());
        paramMap.put("offset", 0);
        paramMap.put("limit", 1000);
        TLITEListInfo result= gcYwlcInfoHisService.selectHisSbDataFromShxt(paramMap);
        int total = result.getTotal();
        if (total == 0) {
            return null;
        }
        return (List<Map>)result.getDetails();
    }

    /**
     *  创建下载的历史申报数据
     * @param dto HisDataDownloadDTO
     * @param listMap 包含所属期、批次
     */
    public void buildHisSbData(HisDataDownloadDTO dto, List<Map> listMap) throws IOException {
        for (Map map : listMap) {
            String sssq = (String)map.get("sb_ym");
            String sbpc = (String)map.get("sb_pc");
            logger.info("流水号:{},开始创建下载[qyhgdm:{},sssq:{},sbpc:{}]的历史申报数据。",dto.getTransno(), dto.getQyhgdm(), sssq, sbpc);

            dto.setSssq(sssq);
            dto.setSbpc(sbpc);
            dto.setSbrq((String)map.get("firing"));

            // 生产免抵退
            if (Objects.equals("LCSXA081038001", dto.getLcswsx())) {
                /**
                 *  申报明细表
                 */
                buildHisSbDataForScmdt(dto);
                /**
                 *  申报汇总表
                 */
                buildHisSbDataForScmdtHzb(dto);
            } else if (Objects.equals("LCSXA081039001", dto.getLcswsx())) { // 外贸免退税
                /**
                 *  出口明细
                 */
                buildHisSbDataForWmmtsCkmx(dto);
                /**
                 *  进货明细
                 */
                buildHisSbDataForWmmtsJhmx(dto);
            }
            /**
             *  审批结果表
             */
            buildHisSbDataForSpjg(dto);
        }
    }

    /**
     *   创建下载的历史申报数据(生产免抵退)
     *   1、采用分包的方式
     * @param dto
     */
    public void buildHisSbDataForScmdt(HisDataDownloadDTO dto) throws IOException {
        int offset = 0; //偏移量
        int limit = appProperties.getHisSjfkPacket(); // 每次分包数据量
        int cs = 0; //请求次数

        boolean goon = false; //是否继续请求
        HisDataDownloadService proxy=(HisDataDownloadService) AopContext.currentProxy();
        //采用少量多次的方法
        do {
            offset = cs * limit;
            PageHelper.offsetPage(offset,limit);
            List<CktsSbMdtCkmxProfile>  list = proxy.listCktsSbMdtCkmx(dto);
            cs ++;
            if(!CollectionUtils.isEmpty(list) ) {//说明还有
                if(list.size() == limit) {//没使用分页，并且刚好放回的等于limit
                    goon = true;
                } else{
                    goon = false;
                }
            }else {
                goon = false;
            }
            logger.info("流水号:{},第{}次封装{}笔生产免抵退明细数据。", dto.getTransno(), cs, list.size());
            try {
                if (!CollectionUtils.isEmpty(list)) {
                    /**
                     *  生成json格式的压缩数据
                     */
                    SbMdtsMxbShxtBO bo = new SbMdtsMxbShxtBO();
                    bo.setTableName(ParamUtils.TABLE_CKTS_SB_MDT_CKMX);
                    bo.setSbrq(dto.getSbrq());
                    bo.setList(list);
                    String jsonStr = GsonUtils.getDefaultGson().toJson(bo);
                    // 采用压缩的方式
                    byte[] zipBytes = GZipUitl.compress(jsonStr);
                    insertSbHisSjfk(dto.getQyhgdm(), dto.getApplyId(), zipBytes);
                }
            } catch (Exception e) {
                logger.info("流水号:{},第{}次封装生产免抵退明细数据失败:", dto.getTransno(), cs, e);
                throw e;
            }
        }while(goon);
    }

    /**
     *   创建下载的历史申报数据(生产免抵退汇总表)
     * @param dto
     */
    public void buildHisSbDataForScmdtHzb(HisDataDownloadDTO dto) throws IOException {
        try {
            HisDataDownloadService proxy=(HisDataDownloadService) AopContext.currentProxy();
            List<CktsSbMdtHzbProfile>  list = proxy.listCktsSbMdtHzb(dto);
            if (!CollectionUtils.isEmpty(list)) {
                /**
                 *  生成json格式的压缩数据
                 */
                SbMdtsHzbShxtBO bo = new SbMdtsHzbShxtBO();
                bo.setTableName(ParamUtils.TABLE_CKTS_SB_MDT_HZB);
                bo.setSbrq(dto.getSbrq());
                bo.setList(list);
                String jsonStr = GsonUtils.getDefaultGson().toJson(bo);
                // 采用压缩的方式
                byte[] zipBytes = GZipUitl.compress(jsonStr);
                insertSbHisSjfk(dto.getQyhgdm(), dto.getApplyId(), zipBytes);
            }
        } catch (Exception e) {
            logger.info("流水号:{},封装生产免抵退汇总数据失败:", dto.getTransno(), e);
            throw e;
        }
    }

    /**
     *   创建下载的历史申报数据(外贸免退税-出口明细)
     * @param dto
     */
    public void buildHisSbDataForWmmtsCkmx(HisDataDownloadDTO dto) throws IOException {
        int offset = 0; //偏移量
        int limit = appProperties.getHisSjfkPacket(); // 每次分包数据量
        int cs = 0; //请求次数

        boolean goon = false; //是否继续请求
        HisDataDownloadService proxy=(HisDataDownloadService) AopContext.currentProxy();
        //采用少量多次的方法
        do {
            offset = cs * limit;
            PageHelper.offsetPage(offset,limit);
            List<CktsSbMtsCkmxProfile>  list = proxy.listCktsSbMtsCkmx(dto);
            cs ++;
            if(!CollectionUtils.isEmpty(list) ) {//说明还有
                if(list.size() == limit) {//没使用分页，并且刚好放回的等于limit
                    goon = true;
                } else{
                    goon = false;
                }
            }else {
                goon = false;
            }
            logger.info("流水号:{},第{}次封装{}笔外贸免退税出口明细数据。", dto.getTransno(), cs, list.size());
            try {
                if (!CollectionUtils.isEmpty(list)) {
                    /**
                     *  生成json格式的压缩数据
                     */
                    SbMtsCkmxShxtBO bo = new SbMtsCkmxShxtBO();
                    bo.setTableName(ParamUtils.TABLE_CKTS_SB_MTS_CKMX);
                    bo.setSbrq(dto.getSbrq());
                    bo.setList(list);
                    String jsonStr = GsonUtils.getDefaultGson().toJson(bo);
                    // 采用压缩的方式
                    byte[] zipBytes = GZipUitl.compress(jsonStr);
                    insertSbHisSjfk(dto.getQyhgdm(), dto.getApplyId(), zipBytes);
                }
            } catch (Exception e) {
                logger.info("流水号:{},第{}次封装外贸免退税出口明细数据失败:", dto.getTransno(), cs, e);
                throw e;
            }
        }while(goon);
    }

    /**
     *   创建下载的历史申报数据(外贸免退税-进货明细)
     * @param dto
     */
    public void buildHisSbDataForWmmtsJhmx(HisDataDownloadDTO dto) throws IOException {
        int offset = 0; //偏移量
        int limit = appProperties.getHisSjfkPacket(); // 每次分包数据量
        int cs = 0; //请求次数

        boolean goon = false; //是否继续请求
        HisDataDownloadService proxy=(HisDataDownloadService) AopContext.currentProxy();
        //采用少量多次的方法
        do {
            offset = cs * limit;
            PageHelper.offsetPage(offset,limit);
            List<CktsSbMtsJhmxProfile>  list = proxy.listCktsSbMtsJhmx(dto);
            cs ++;
            if(!CollectionUtils.isEmpty(list) ) {//说明还有
                if(list.size() == limit) {//没使用分页，并且刚好放回的等于limit
                    goon = true;
                } else{
                    goon = false;
                }
            }else {
                goon = false;
            }
            logger.info("流水号:{},第{}次封装{}笔外贸免退税进货明细数据。", dto.getTransno(), cs, list.size());
            try {
                if (!CollectionUtils.isEmpty(list)) {
                    /**
                     *  生成json格式的压缩数据
                     */
                    SbMtsJhmxShxtBO bo = new SbMtsJhmxShxtBO();
                    bo.setTableName(ParamUtils.TABLE_CKTS_SB_MTS_JHMX);
                    bo.setSbrq(dto.getSbrq());
                    bo.setList(list);
                    String jsonStr = GsonUtils.getDefaultGson().toJson(bo);
                    // 采用压缩的方式
                    byte[] zipBytes = GZipUitl.compress(jsonStr);
                    insertSbHisSjfk(dto.getQyhgdm(), dto.getApplyId(), zipBytes);
                }
            } catch (Exception e) {
                logger.info("流水号:{},第{}次封装外贸免退税进货明细数据失败:", dto.getTransno(), cs, e);
                throw e;
            }
        }while(goon);
    }

    /**
     *   创建下载的历史申报数据(审批结果表)
     * @param dto
     */
    public void buildHisSbDataForSpjg(HisDataDownloadDTO dto) throws IOException {
        try {
            HisDataDownloadService proxy=(HisDataDownloadService) AopContext.currentProxy();
            List<SpjgInfoBO>  list = proxy.listSpjgInfo(dto);
            if (!CollectionUtils.isEmpty(list)) {
                /**
                 *  生成json格式的压缩数据
                 */
                SbxxSpjgShxtBO bo = new SbxxSpjgShxtBO();
                bo.setTableName(ParamUtils.TABLE_CKTS_SBXX_SPJG);
                bo.setSbrq(dto.getSbrq());
                bo.setList(list);
                String jsonStr = GsonUtils.getDefaultGson().toJson(bo);
                // 采用压缩的方式
                byte[] zipBytes = GZipUitl.compress(jsonStr);
                insertSbHisSjfk(dto.getQyhgdm(), dto.getApplyId(), zipBytes);
            }
        } catch (Exception e) {
            logger.info("流水号:{},封装审批结果表数据失败:", dto.getTransno(), e);
            throw e;
        }
    }

    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public List<CktsSbMdtCkmxProfile> listCktsSbMdtCkmx(HisDataDownloadDTO dto) {
        return cktsSbMdtCkmxProfileMapper.selectList(dto);
    }

    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public List<CktsSbMdtHzbProfile> listCktsSbMdtHzb(HisDataDownloadDTO dto) {
        return cktsSbMdtHzbProfileMapper.selectList(dto);
    }

    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public List<CktsSbMtsCkmxProfile> listCktsSbMtsCkmx(HisDataDownloadDTO dto) {
        return cktsSbMtsCkmxProfileMapper.selectList(dto);
    }

    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public List<CktsSbMtsJhmxProfile> listCktsSbMtsJhmx(HisDataDownloadDTO dto) {
        return cktsSbMtsJhmxProfileMapper.selectList(dto);
    }

    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public List<SpjgInfoBO> listSpjgInfo(HisDataDownloadDTO dto) {
        return bjtsMapper.listSpjgInfo(dto);
    }

    /**
     * 表中插入历史数据反馈记录
     * @param qyhgdm 企业海关代码
     * @param applyId 申报id
     * @param sjbw  申报报文
     */
    public  void insertSbHisSjfk(String qyhgdm, Long applyId, byte[] sjbw) {
        Map<String, Object> param = new HashMap<String, Object>();
        long id = commonService.nextVal(ParamUtils.TABLE_SBHISSJFK);
        param.put("id", id);
        param.put("rwid", applyId);
        param.put("bwgs", ParamUtils.BWGS_LSSBSJ);
        param.put("sjbw", sjbw);
        param.put("clbz", "0");
        param.put("qyhgdm", qyhgdm);
        jljgHxMapper.insertHisSjfk(param);
    }

}
