package com.tl.bjts.swgl.glfw.service.impl;

import com.tl.bjts.swgl.glfw.dao.*;
import com.tl.bjts.swgl.glfw.dao.JkglDataBgqModelMapper;
import com.tl.bjts.swgl.glfw.dao.JkglDataTjZbuQyxxModelMapper;
import com.tl.bjts.swgl.glfw.dao.TlMapper;
import com.tl.bjts.swgl.glfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.glfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglDataTjZbuModel;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglDataTjZbuQyxxModel;
import com.tl.bjts.swgl.glfw.model.dto.zbdata.ZbDataDTO;
import com.tl.bjts.swgl.glfw.model.dto.zbdata.ZbDataResultListDTO;
import com.tl.bjts.swgl.glfw.model.vo.zbdata.*;
import com.tl.bjts.swgl.glfw.model.vo.zbdata.ZbDataCkkaVo;
import com.tl.bjts.swgl.glfw.model.vo.zbdata.ZbDataResultListVO;
import com.tl.bjts.swgl.glfw.model.vo.zbdata.ZbDataTsspVo;
import com.tl.bjts.swgl.glfw.service.ZbDataService;
import com.tl.bjts.swgl.glfw.utils.HandleDataUtil;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author: whg
 * @date: 2022/7/25
 * @description 税务机关自定义：出口企业指标统计结果查询
 */
@Service
public class ZbDataServiceImpl implements ZbDataService {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Resource
    private JkglDataBgqModelMapper jkglDataBgqModelMapper;

    @Resource
    private CommonUtils commonUtils;

    @Autowired
    private TlMapper tlMapper;

    @Resource
    private CommonService commonService;

    @Autowired

    @Resource
    private JkglDataTjZbuQyxxModelMapper jkglDataTjZbuQyxxModelMapper;

    @Resource
    private JkglDataTjZbMapper jkglDataTjZbMapper;

    @Resource
    private JkglDataTjZbuModelMapper jkglDataTjZbuModelMapper;

    @Resource
    private JkglDataTjZbuCkgbModelMapper jkglDataTjZbuCkgbModelMapper;

    @Resource
    private JkglDataTjZbuCkspModelMapper jkglDataTjZbuCkspModelMapper;

    /**
     * 查询出口企业指标统计报告期主线表
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<ZbDataResultListVO> getResultList(ZbDataResultListDTO dto) {
        List<ZbDataResultListVO> list = null;
        try{
            //获取税务机关代码前缀
            String swjgDm = commonService.getCurrentUser().getSwjgDm();
            String preSwjgDm = TlUtils.getPreSwjgdm(swjgDm);
            dto.setPreSwjgDm(preSwjgDm);
            commonUtils.setPageParam(dto);
            list = jkglDataBgqModelMapper.getResultList(dto);
        }catch (Exception e){
            logger.error("查询出口企业指标统计报告期出错：[{}]",e.getMessage());
            throw new BusinessException("查询出口企业指标统计报告期出错");
        }
        return list;
    }

    /**
     * 查询报告期与基期的基础信息
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<ZbDataVO> getQyxx(ZbDataDTO dto) {
        List<ZbDataVO> list = new ArrayList<>();
        try{

            //查询表中所有字段
            list = jkglDataBgqModelMapper.getAllColumnInfo("JKGL_DATA_TJ_ZBU_QYXX");
            //查询报告期与基期的数据信息
            Example ep = new Example(JkglDataTjZbuQyxxModel.class);
            Example.Criteria criteria = ep.createCriteria();
            criteria.andIn("bgqid", Arrays.asList(dto.getBgqId(),dto.getBgqIdJq()));
            ep.setOrderByClause("BGQID DESC");
            List<JkglDataTjZbuQyxxModel> dataList = jkglDataTjZbuQyxxModelMapper.selectByExample(ep);
            if(!CollectionUtils.isEmpty(dataList)){
                HandleDataUtil<JkglDataTjZbuQyxxModel> handleDataUtil = new HandleDataUtil<>();
                try{
                    handleDataUtil.handleData(list,dataList);
                }catch (Exception e){
                    logger.error("处理基期与报告期数据出错：{}",e.getMessage());
                    throw e;
                }
            }
        }catch (Exception e){
            logger.error("查询出口企业的基础信息出错：[{}]",e.getMessage());
            throw new BusinessException("查询出口企业的基础信息出错");
        }
        return list;
    }

    /**
     * 查询报告期与基期的指标数据
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<ZbDataZbxxVO> getZbxx(ZbDataResultListDTO dto) {
        List<ZbDataZbxxVO> list = null;
        try{
            commonService.setPageParam(dto);
            list = jkglDataTjZbMapper.getZbxx(dto);
        }catch (Exception e){
            logger.error("查询出口企业的指标数据出错：{}",e.getMessage());
            throw new BusinessException("查询出口企业的指标数据出错");
        }
        return list;
    }


    /**
     * 查询报告期与基期的年度单项数据
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<ZbDataVO> getZbu4year(ZbDataDTO dto) {
        List<ZbDataVO> list = new ArrayList<>();
        try{
            //查询表中所有字段
            list = jkglDataBgqModelMapper.getAllColumnInfo("JKGL_DATA_TJ_ZBU");
            //查询报告期与基期的数据信息
            Example ep = new Example(JkglDataTjZbuModel.class);
            Example.Criteria criteria = ep.createCriteria();
            criteria.andIn("bgqid", Arrays.asList(dto.getBgqId(),dto.getBgqIdJq()));
            ep.setOrderByClause("BGQID DESC");
            List<JkglDataTjZbuModel> dataList = jkglDataTjZbuModelMapper.selectByExample(ep);
            if(!CollectionUtils.isEmpty(dataList)){
                HandleDataUtil<JkglDataTjZbuModel> handleDataUtil = new HandleDataUtil<>();
                try{
                    handleDataUtil.handleData(list,dataList);
                }catch (Exception e){
                    logger.error("处理基期与报告期数据出错：{}",e.getMessage());
                    throw e;
                }
            }
        }catch (Exception e){
            logger.error("查询出口企业的年度单项数据出错：[{}]",e.getMessage());
            throw new BusinessException("查询出口企业的年度单项数据出错");
        }
        return list;
    }

    /**
     * 查询出口企业报告期的出口国别
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<ZbDataCkgbVO> getCkgb(ZbDataResultListDTO dto) {
        List<ZbDataCkgbVO> list = null;
        try{
            commonUtils.setPageParam(dto);
            list = jkglDataTjZbuCkgbModelMapper.getCkgbxx(dto);
        }catch (Exception e){
            logger.error("查询出口企业报告期的出口国别出错：{}",e.getMessage());
            throw new BusinessException("查询出口企业报告期的出口国别出错");
        }
        return list;
    }

    /**
     * 查询出口企业报告期的出口商品
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<ZbDataCkspVO> getCksp(ZbDataResultListDTO dto) {
        List<ZbDataCkspVO> list = null;
        try{
            commonUtils.setPageParam(dto);
            list = jkglDataTjZbuCkspModelMapper.getCkspxx(dto);
        }catch (Exception e){
            logger.error("查询出口企业报告期的出口商品出错：{}",e.getMessage());
            throw new BusinessException("查询出口企业报告期的出口商品出错");
        }
        return list;
    }


    /**
     * 查询出口口岸基期数据
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<ZbDataCkkaVo> getCkkaResultList(ZbDataResultListDTO dto) {
        List<ZbDataCkkaVo> list ;
        try{
            commonUtils.setPageParam(dto);
            list = tlMapper.selectCkkaZbdataList(dto.getBgqId());
        }catch (Exception e){
            logger.error("-按出口口岸查询出错：[{}]",e.getMessage());
            throw new BusinessException("查询出口口岸统计报告期数据出错");
        }
        return list;
    }


    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public BigDecimal queryDjxhByBgqid(BigDecimal bgqid) {

        return tlMapper.selectDjxhByBgqid(bgqid,commonService.getQxdm());
    }


    /**
     * 查询退税商品基期数据
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<ZbDataTsspVo> getTsspResultList(ZbDataResultListDTO dto) {
        List<ZbDataTsspVo> list ;
        try{
            commonUtils.setPageParam(dto);
            list = tlMapper.selectTsspResultList(dto.getBgqId());
        }catch (Exception e){
            logger.error("-按退税商品查询出错：[{}]",e.getMessage());
            throw new BusinessException("查询退税商品统计报告期数据出错");
        }
        return list;
    }

    /**
     * 查询退税供货基期数据
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<ZbDataTsghVO> getTsghResultList(ZbDataResultListDTO dto) {
        List<ZbDataTsghVO> list ;
        try{
            commonUtils.setPageParam(dto);
            list = tlMapper.selectTsghResultList(dto.getBgqId());
        }catch (Exception e){
            logger.error("-按退税供货查询出错：[{}]",e.getMessage());
            throw new BusinessException("查询退税供货统计报告期数据出错");
        }
        return list;
    }

    /**
     * 查询按底账商品基期数据
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<ZbDataDzspVO> getDzspResultList(ZbDataResultListDTO dto) {
        List<ZbDataDzspVO> list ;
        try{
            commonUtils.setPageParam(dto);
            list = tlMapper.selectDzspResultList(dto.getBgqId());
        }catch (Exception e){
            logger.error("-按底账商品查询出错：[{}]",e.getMessage());
            throw new BusinessException("查询按底账商品统计报告期数据出错");
        }
        return list;
    }

    /**
     * 按发票上游查询基期数据
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<ZbDataDzxfVO> getDzxfResultList(ZbDataResultListDTO dto) {
        List<ZbDataDzxfVO> list ;
        try{
            commonUtils.setPageParam(dto);
            list = tlMapper.selectDzxfResultList(dto.getBgqId());
        }catch (Exception e){
            logger.error("-按发票上游查询基期数据出错：[{}]",e.getMessage());
            throw new BusinessException("按发票上游查询基期数据出错");
        }
        return list;
    }

    /**
     * 按发票下游查询基期数据
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<ZbDataDzgfVO> getDzgfResultList(ZbDataResultListDTO dto) {
        List<ZbDataDzgfVO> list ;
        try{
            commonUtils.setPageParam(dto);
            list = tlMapper.selectDzgfResultList(dto.getBgqId());
        }catch (Exception e){
            logger.error("-按发票上游查询基期数据出错：[{}]",e.getMessage());
            throw new BusinessException("按发票上游查询基期数据出错");
        }
        return list;
    }
}
