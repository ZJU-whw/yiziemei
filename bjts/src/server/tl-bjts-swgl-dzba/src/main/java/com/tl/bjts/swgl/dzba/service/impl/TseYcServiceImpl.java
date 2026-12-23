package com.tl.bjts.swgl.dzba.service.impl;

import com.google.gson.reflect.TypeToken;
import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.dao.CommonMapper;
import com.tl.bjts.swgl.dzba.dao.tseyc.TseYcMapper;
import com.tl.bjts.swgl.dzba.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.dto.tseyc.QuerySbTseDTO;
import com.tl.bjts.swgl.dzba.model.dto.tseyc.SaveTseYcDTO;
import com.tl.bjts.swgl.dzba.model.vo.tseyc.QuerySbTseVO;
import com.tl.bjts.swgl.dzba.model.vo.tseyc.TseYcQyInfoVO;
import com.tl.bjts.swgl.dzba.model.vo.tseyc.TseycSbTseAndMdeOfScVO;
import com.tl.bjts.swgl.dzba.service.ITseYcService;
import com.tl.bjts.swgl.dzba.utils.SysConst;
import com.tl.bjts.swgl.general.service.TPCommonService;
import com.tl.common.ext.utils.GsonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @Author whg
 * @create 2024/5/10 10:10
 * @description：
 */
@Service
public class TseYcServiceImpl implements ITseYcService {

    private static final Logger logger = LoggerFactory.getLogger(TseYcServiceImpl.class);

    @Autowired
    private TseYcMapper tseYcMapper;

    @Autowired
    CommonService commonService;
    @Autowired
    AppProperties appProperties;
    @Autowired
    private CommonMapper commonMapper;
    @Autowired
    TPCommonService tpCommonService;

    /**
     * 保存退税额预测上报信息
     * @param nsrsbh 纳税人识别号
     * @param content 请求内容
     */
    @Override
    public void saveTseYc(String nsrsbh, String content, String transno) {
        SaveTseYcDTO dto = GsonUtils.getDefaultGson().fromJson(content,SaveTseYcDTO.class);
        try {
            String dbUserBjts = appProperties.getDbUserBjts();
            BigDecimal nsrdzdahBig = commonMapper.getNsrdzdahByNsrsbh(nsrsbh, dbUserBjts);
            if (nsrdzdahBig == null) {
                logger.error("transno->{},nsrsbh->{},从gs_dj_cktmsdab中获取信息为空：", transno, nsrsbh);
                throw new BusinessException(String.format("在税务局端不存在%s用户对应的纳税人电子档案号", nsrsbh));
            }
            Long nsrdzdah = nsrdzdahBig.longValue();
            dto.setCurrTime(new Date());
            dto.setNsrdzdah(nsrdzdah);
            //查询统计年月的退税额预测记录是否已存在
            Long id = tseYcMapper.queryTseYcId(dto);
            if (null == id) {
                //不存在，新增
                id = tpCommonService.nextVal(SysConst.SEQUENCE_TSEYC);
                dto.setId(id);
                tseYcMapper.insertTseYc(dto);
            } else {
                //已存在，修改预测退税额
                dto.setId(id);
                tseYcMapper.updateTseYc(dto);
            }
        } catch (Exception e) {
            logger.error("transno->{},nsrsbh->{},content->{},保存退税额预测上报信息出错：", transno, nsrsbh, content, e);
            throw new BusinessException("保存退税额预测上报信息出错");
        }
    }

    /**
     * 查询申报退税额
     * @param nsrsbh 纳税人识别号
     * @param content 请求内容
     * @return
     */
    @Override
    public List<QuerySbTseVO> querySbTse(String nsrsbh, String content, String transno) {
        List<QuerySbTseVO> list = new ArrayList<>();
        List<QuerySbTseDTO> dtoList = GsonUtils.getDefaultGson().fromJson(content,
                new TypeToken<List<QuerySbTseDTO>>(){}.getType());
        try {

            String dbUserBjts = appProperties.getDbUserBjts();
            BigDecimal nsrdzdahBig = commonMapper.getNsrdzdahByNsrsbh(nsrsbh, dbUserBjts);
            if (nsrdzdahBig == null) {
                logger.error("transno->{},nsrsbh->{},从gs_dj_cktmsdab中获取信息为空：", transno, nsrsbh);
                throw new BusinessException(String.format("在税务局端不存在%s用户对应的纳税人电子档案号", nsrsbh));
            }
            Long nsrdzdah = nsrdzdahBig.longValue();

            //查询企业的DJXH与TSJSFS
            TseYcQyInfoVO qyInfo = tseYcMapper.queryQyInfo(nsrdzdah);
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
            for (QuerySbTseDTO item : dtoList) {
                QuerySbTseVO vo = new QuerySbTseVO();
                list.add(vo);
                BeanUtils.copyProperties(item,vo);
                //起始时间
                String firstDay = getFirstDayOfMonth(item.getTjnd(),item.getTjyf());
                //结束时间
                String lastDay = getLastDayOfMonth(item.getTjnd(),item.getTjyf());
                try {
                    if (qyInfo.getTsjsfs().equals(SysConst.TSJSFS_SC)) {
                        //生产
                        TseycSbTseAndMdeOfScVO scVo = tseYcMapper.queryQySbSc(qyInfo.getDjxh(),firstDay,lastDay);
                        if (null != scVo) {
                            vo.setSbTse(scVo.getSbTse());
                            vo.setSbMde(scVo.getSbMde());
                        }
                    } else {
                        //外贸
                        BigDecimal sbTse = tseYcMapper.queryQySbWm(qyInfo.getDjxh(),firstDay,lastDay);
                        vo.setSbTse(sbTse);
                    }
                } catch (Exception e) {
                    logger.error("transno->{},nsrsbh->{},firstDay->{},lastDay->{},统计申报退税额失败：", transno, nsrsbh, firstDay, lastDay, e);
                }
            }
        } catch (Exception e) {
            logger.error("transno->{},nsrsbh->{},content->{},查询申报退税额出错：", transno, nsrsbh, content, e);
            throw new BusinessException("查询申报退税额出错");
        } finally {
            MultipleDataSourceHolder.clearDBType();
        }
        return list;
    }

    /**
     * 获取统计年月的第一天
     * @param tjnd 统计年度
     * @param tjyf 统计月份
     * @return
     */
    private String getFirstDayOfMonth(String tjnd, String tjyf){
        LocalDate localDate = LocalDate.of(Integer.valueOf(tjnd),Integer.valueOf(tjyf),1);
        DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return df.format(localDate);
    }

    /**
     * 获取统计年月（下个月）的第一天
     * @param tjnd 统计年度
     * @param tjyf 统计月份
     * @return
     */
    private String getLastDayOfMonth(String tjnd,String tjyf){
        LocalDate localDate = LocalDate.of(Integer.valueOf(tjnd),Integer.valueOf(tjyf),1);
        localDate = LocalDate.of(localDate.getYear(),localDate.getMonthValue(),localDate.lengthOfMonth());
        DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return df.format(localDate);
    }
}
