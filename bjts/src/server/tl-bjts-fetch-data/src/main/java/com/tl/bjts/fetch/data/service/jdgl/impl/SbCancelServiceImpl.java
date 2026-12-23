package com.tl.bjts.fetch.data.service.jdgl.impl;

import com.tl.bjts.fetch.data.dao.BjtsMapper;
import com.tl.bjts.fetch.data.dao.jdgl.FgSbCancelMapper;
import com.tl.bjts.fetch.data.dao.jdgl.ShxtMapper;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;
import com.tl.bjts.fetch.data.exception.BusinessException;
import com.tl.bjts.fetch.data.model.jdgl.domain.FgSbCancel;
import com.tl.bjts.fetch.data.model.jdgl.dto.SbCancelDto;
import com.tl.bjts.fetch.data.service.jdgl.SbCancelService;
import com.tl.bjts.fetch.data.utils.ParamUtils;
import com.tl.bjts.fetch.data.utils.SnippetUtils;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Map;

/**
 * 说明：撤单申报主线表服务类
 * 作者：李坤
 * 时间：2/23/20
 */
@Service
public class SbCancelServiceImpl implements SbCancelService{
    @Autowired
    BjtsMapper bjtsMapper;

    @Autowired
    FgSbCancelMapper fgSbCancelMapper;

    @Autowired
    ShxtMapper shxtMapper;

    /**
     * 处理申报撤单主表
     * @param dto
     */
    public void dealSbCancel(SbCancelDto dto) {
        SbCancelServiceImpl proxy=(SbCancelServiceImpl) AopContext.currentProxy();
        FgSbCancel sbCancel = new FgSbCancel();
        Long sbid = dto.getSbid();
        //根据申报id查询申报信息
        Map hzMap = bjtsMapper.selectSbxxBySbid(sbid);
        if(hzMap == null){
            throw new BusinessException("局端不存在汇总表！");
        }
        hzMap = SnippetUtils.transformUpperCase(hzMap);
        String lcslid = (String) hzMap.get("lcslid");
        if(StringUtils.isEmpty(lcslid)){
            throw new BusinessException("获取的流程受理id为空！");
        }
        //根据纳税人电子档案号查询纳税人信息
        Map retNsrxxMap = bjtsMapper.selectNsrxxByNsrdzdah(hzMap);
        if(retNsrxxMap == null){
            throw new BusinessException("局端不存在档案表信息！");
        }
        retNsrxxMap = SnippetUtils.transformUpperCase(retNsrxxMap);

        sbCancel.setLcslid(lcslid);
        sbCancel.setNsrsbh((String)retNsrxxMap.get("nsrsbh"));
        sbCancel.setNsrmc((String)retNsrxxMap.get("nsrmc"));
        sbCancel.setQyhgdm((String)retNsrxxMap.get("qyhgdm"));
        sbCancel.setQylx((String)retNsrxxMap.get("qylx_dm"));
        sbCancel.setCpcode((String)retNsrxxMap.get("cpcode"));
        sbCancel.setSwjgDm((String)retNsrxxMap.get("swjg_dm"));
        sbCancel.setGllb(getGllbFromDabkz((BigDecimal) retNsrxxMap.get("nsrdzdah"),"FLGLCD"));
        sbCancel.setYjbz(getYjbz(sbid));
        sbCancel.setSjly(dto.getSjly());
        sbCancel.setSqReason(dto.getSq_reason());
        sbCancel.setSqDate(new Date());
        if(!StringUtils.isEmpty(dto.getSjly()) && dto.getSjly().equals(ParamUtils.SC_SJLY_QYSQ)){ //企业申请时，撤单处理标志设置为未处理
            sbCancel.setClbz(ParamUtils.SC_CLBZ_WCL);
        }else{//系统同步时，撤单处理标志设置为已撤单处理，同时开启待同步，同步明细表和放行表
            sbCancel.setClbz(ParamUtils.SC_CLBZ_YCDCL);
            sbCancel.setSjtbBz(ParamUtils.SC_TBBZ_DTB);
            sbCancel.setSjtbDate(new Date());
        }
        sbCancel.setTqbz(null);
        sbCancel.setTqcs(new Short("0"));
        //审核系统获取相关数据
        Map shxtMap = proxy.getCancelDataFromShxt(lcslid);
        shxtMap = SnippetUtils.transformUpperCase(shxtMap);
        if(shxtMap != null){
            sbCancel.setLcId((String)shxtMap.get("lc_id"));
            sbCancel.setSbym((String)shxtMap.get("sbym"));
            sbCancel.setSbpc((String)shxtMap.get("sbpc"));
            sbCancel.setScUser((String)shxtMap.get("ht_name"));
            sbCancel.setScDate((Date)shxtMap.get("ht_date"));
            sbCancel.setScReason((String)shxtMap.get("ht_reason"));
            sbCancel.setCkamtUsd((BigDecimal) shxtMap.get("ckamt_usd"));
            sbCancel.setTsjsje((BigDecimal) shxtMap.get("tsjsje"));
            sbCancel.setJljgdje((BigDecimal) shxtMap.get("jljgdje"));
            sbCancel.setTseAmt((BigDecimal) shxtMap.get("tse_amt"));
            sbCancel.setTseZzs((BigDecimal) shxtMap.get("tse_zzs"));
            sbCancel.setTseXfs((BigDecimal) shxtMap.get("tse_xfs"));
            sbCancel.setMdse((BigDecimal) shxtMap.get("mdse"));
            sbCancel.setSlDate((Date)shxtMap.get("sl_date"));
            sbCancel.setShUser((String)shxtMap.get("sh_user"));
            sbCancel.setTseZh((BigDecimal) shxtMap.get("tse_zh"));
            sbCancel.setTseBy((BigDecimal) shxtMap.get("tse_by"));
        }
       //写入或更新撤单主线表
        proxy.addUpdateFgSbCancel(sbCancel);

    }

    @TargetDataSource(name = MultipleDataSourceHolder.JDGL)
    public int addUpdateFgSbCancel(FgSbCancel fgSbCancel){
        //先判断撤单表中是否存在数据，如果不存在，执行插入，否则更新
        FgSbCancel retSbcancel = fgSbCancelMapper.selectByPrimaryKey(fgSbCancel.getLcslid());
        if(retSbcancel == null){
            return fgSbCancelMapper.insertSelective(fgSbCancel);
        }else {
            return fgSbCancelMapper.updateByPrimaryKeySelective(fgSbCancel);
        }
    }

    /**
     * 根据电子档案号和扩展信息查询分类管理等级
     * @param nsrdzdah
     * @param kzlx
     * @return
     */
    public String getGllbFromDabkz(BigDecimal nsrdzdah,String kzlx){
        Map kzMap = bjtsMapper.getGllbFromDabkz(nsrdzdah,kzlx);
        kzMap = SnippetUtils.transformUpperCase(kzMap);
        return (String)kzMap.get("kzxx");
    }

    /**
     * 获取预警标志 （0/1）
     * @param sbid
     * @return
     */
    public String getYjbz(Long sbid){
        int count = bjtsMapper.getYjbz(sbid);
        return count > 0 ? "1" : "0";
    }


    /**
     * 从审核系统获取撤单主线表需要的数据
     * @param lcslid
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public Map getCancelDataFromShxt(String lcslid){
        Map ywlcMap = shxtMapper.selectFromYwlcInfo(lcslid);
        if(ywlcMap == null){
            return null;
        }else{
            ywlcMap = SnippetUtils.transformUpperCase(ywlcMap);
        }
        Map mainMap = shxtMapper.selectFromShMain(lcslid);
        if(mainMap != null){
            ywlcMap.putAll(mainMap);
        }
        return ywlcMap;
    }

}
