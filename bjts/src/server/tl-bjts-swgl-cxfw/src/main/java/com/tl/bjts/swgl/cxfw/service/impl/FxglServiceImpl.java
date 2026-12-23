package com.tl.bjts.swgl.cxfw.service.impl;

import com.tl.bjts.swgl.cxfw.dao.*;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.domain.*;
import com.tl.bjts.swgl.cxfw.model.dto.fxgl.*;
import com.tl.bjts.swgl.cxfw.model.vo.collect.CollectChDFxydQyInfo;
import com.tl.bjts.swgl.cxfw.model.vo.collect.CollectChDFxydSwInfo;
import com.tl.bjts.swgl.cxfw.model.vo.fxgl.*;
import com.tl.bjts.swgl.cxfw.service.FxglService;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tk.mybatis.mapper.entity.Example;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @description 风险管理服务类
 * @author: Mamf
 * @date: 2024/7/11 15:32
 */
@Service
public class FxglServiceImpl implements FxglService {

    private static final Logger LOGGER = LoggerFactory.getLogger(FxglServiceImpl.class);

    @Autowired
    FxglDataFxydjgModelMapper dataFxydjgModelMapper;
    @Autowired
    FxglSpfxckModelMapper spfxckModelMapper;
    @Autowired
    FxglfxgysModelMapper fxgysModelMapper;
    @Autowired
    FxnkCsJjyqModelMapper fxnkCsJjyqModelMapper;
    @Autowired
    CktsWbsjCkyzsModelMapper cktsWbsjCkyzsModelMapper;

    @Autowired
    TlFxglMapper tlFxglMapper;

    @Autowired
    TsgzMapper tsgzMapper;

    @Autowired
    CommonService commonService;

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List queryFxydList(FxglQueryDTO dto) {
        if(StringUtils.isNotEmpty(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }
        return tlFxglMapper.selectFxydList(dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void saveFxydModel(FxglDataFxydjgModel revData) {
        if(revData.getId()==null){
            BigDecimal djxh = tlFxglMapper.selectDjxhByNsrsbh(revData.getShxyno());
            if(djxh==null){
                throw new BusinessException("统一社会信用代码不存在，请确认是否维护正确？");
            }
            revData.setDjxh(djxh);
            revData.setId(new BigDecimal(commonService.nextVal("FXGL_DATA_FXYDJG")));
            dataFxydjgModelMapper.insertSelective(revData);
        }else {
            Example ep = new Example(FxglDataFxydjgModel.class);
            Example.Criteria criteria = ep.createCriteria();
            criteria.andEqualTo("tsswjgDm",revData.getTsswjgDm());
            criteria.andEqualTo("id",revData.getId());

            dataFxydjgModelMapper.updateByExampleSelective(revData,ep);
        }
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void delFxydModel(BigDecimal id, String czryMc) {

        Example ep = new Example(FxglDataFxydjgModel.class);
        Example.Criteria criteria = ep.createCriteria();
        criteria.andEqualTo("tbr",czryMc);
        criteria.andEqualTo("id",id);

        dataFxydjgModelMapper.deleteByExample(ep);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List queryFxspList(FxspQueryDTO dto) {

        Example ep = new Example(FxglSpfxckModel.class);
        Example.Criteria criteria = ep.createCriteria();

        criteria.andEqualTo("tsswjgDm",dto.getQxdm());
        if(StringUtils.isNotEmpty(dto.getGzmc())){
            criteria.andLike("gzMc","%"+dto.getGzmc()+"%");
        }
        if(StringUtils.isNotEmpty(dto.getSpdm())){
            criteria.andLike("gzSpdm","%"+dto.getSpdm()+"%");
        }
        if(StringUtils.isNotEmpty(dto.getSpmc())){
            criteria.andLike("gzSpmc","%"+dto.getSpmc()+"%");
        }
        if(StringUtils.isNotEmpty(dto.getFwlx())){
            criteria.andEqualTo("gzFwData",dto.getFwlx());
        }
        if(StringUtils.isNotEmpty(dto.getOrderSql())){
            ep.setOrderByClause(dto.getOrderSql());
        }

        return spfxckModelMapper.selectByExample(ep);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List queryFxspList4Other(FxspQueryDTO dto, String swjgDm) {

        String qxdm = TlUtils.getPreSwjgdm(swjgDm);

        String topQxdm=null;
        if(qxdm.length()>=5){
            if("1330091".equals(qxdm)){
                topQxdm="133";
            }else {
                topQxdm = qxdm.substring(0,qxdm.length()-2);
            }
        }

        return tlFxglMapper.selectFxspList4Other(dto,swjgDm,qxdm,topQxdm);

    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void saveFxspModel(FxglSpfxckModel revData) {
        if(revData.getId()==null){
            revData.setId(new BigDecimal(commonService.nextVal("FXGL_SZ_SPFXCK")));
            spfxckModelMapper.insertSelective(revData);
        }else {
            Example ep = new Example(FxglSpfxckModel.class);
            Example.Criteria criteria = ep.createCriteria();
            criteria.andEqualTo("tbr",revData.getTbr());
            criteria.andEqualTo("id",revData.getId());

            spfxckModelMapper.updateByExampleSelective(revData,ep);
        }
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void delFxspModel(BigDecimal id, String czryMc) {

        Example ep = new Example(FxglSpfxckModel.class);
        Example.Criteria criteria = ep.createCriteria();
        criteria.andEqualTo("tbr",czryMc);
        criteria.andEqualTo("id",id);

        spfxckModelMapper.deleteByExample(ep);

    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List queryFxgysList(FxgysQueryDTO dto) {

        Example ep = new Example(FxglfxgysModel.class);
        Example.Criteria criteria = ep.createCriteria();

        criteria.andEqualTo("tsswjgDm",dto.getQxdm());
        if(StringUtils.isNotEmpty(dto.getGzmc())){
            criteria.andLike("gzMc","%"+dto.getGzmc()+"%");
        }
        if(StringUtils.isNotEmpty(dto.getSpdm())){
            criteria.andLike("gzSpdm","%"+dto.getSpdm()+"%");
        }
        if(StringUtils.isNotEmpty(dto.getSpmc())){
            criteria.andLike("gzSpmc","%"+dto.getSpmc()+"%");
        }
        if(StringUtils.isNotEmpty(dto.getFwlx())){
            criteria.andEqualTo("gzFwData",dto.getFwlx());
        }
        if(StringUtils.isNotEmpty(dto.getGhdqdm())){
            criteria.andLike("gzGhdqdm","%"+dto.getGhdqdm()+"%");
        }
        if(StringUtils.isNotEmpty(dto.getGhqysh())){
            criteria.andLike("gzGhqysh","%"+dto.getGhqysh()+"%");
        }
        if(StringUtils.isNotEmpty(dto.getGhqymc())){
            criteria.andLike("gzGhqymc","%"+dto.getGhqymc()+"%");
        }

        return fxgysModelMapper.selectByExample(ep);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List queryFxgysList4Other(FxgysQueryDTO dto, String swjgDm) {

        String qxdm = TlUtils.getPreSwjgdm(swjgDm);

        String topQxdm=null;
        if(qxdm.length()>=5){
            if("1330091".equals(qxdm)){
                topQxdm="133";
            }else {
                topQxdm = qxdm.substring(0,qxdm.length()-2);
            }
        }

        return tlFxglMapper.selectFxgysList4Other(dto,swjgDm,qxdm,topQxdm);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void saveFxgysModel(FxglfxgysModel revData) {
        if(revData.getId()==null){
            revData.setId(new BigDecimal(commonService.nextVal("FXGL_SZ_SPFXJH")));

            fxgysModelMapper.insertSelective(revData);
        }else {
            Example ep = new Example(FxglfxgysModel.class);
            Example.Criteria criteria = ep.createCriteria();
            criteria.andEqualTo("tbr",revData.getTbr());
            criteria.andEqualTo("id",revData.getId());

            fxgysModelMapper.updateByExampleSelective(revData,ep);
        }
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void delFxgysModel(BigDecimal id, String czryMc) {
        Example ep = new Example(FxglfxgysModel.class);
        Example.Criteria criteria = ep.createCriteria();
        criteria.andEqualTo("tbr",czryMc);
        criteria.andEqualTo("id",id);
        fxgysModelMapper.deleteByExample(ep);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public List fxtjGroupData(FxglQueryDTO dto, String swjgDm) {
        String qxdm = TlUtils.getPreSwjgdm(swjgDm);

        String querySwjgQxdm = TlUtils.getPreSwjgdm(dto.getSwjgdm());
        dto.setQxdm(qxdm);
        if(querySwjgQxdm.length()<7){
            return tlFxglMapper.selectFxjtGroupSwjg(dto);
        }else {
            return tlFxglMapper.selectFxjtGroupNsr(dto.getSwjgdm(),dto);
        }
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public void tsgzFxtjGroupData(List rows, FxglQueryDTO dto, String swjgDm) {
        String qxdm = TlUtils.getPreSwjgdm(swjgDm);

        String querySwjgQxdm = TlUtils.getPreSwjgdm(dto.getSwjgdm());
        dto.setQxdm(qxdm);

        List<FxtjVo> fxtjVos;
        if(querySwjgQxdm.length()<7){
            fxtjVos = tlFxglMapper.selectFxjtGroupSwjg4Tsgz(dto);
        }else {
            fxtjVos =  tlFxglMapper.selectFxjtGroupNsr4Tsgz(dto.getSwjgdm(),dto);
        }

        for (FxtjVo vo : fxtjVos) {
            boolean isExist=false;
            for (Object fxtjVo : rows) {
                if(vo.getSwjgdm().equals(((FxtjVo)fxtjVo).getSwjgdm())){
                    ((FxtjVo)fxtjVo).setYjxx(vo.getYjxx());
                    ((FxtjVo)fxtjVo).setFxdzxx(vo.getFxdzxx());
                    isExist =true;
                    break;
                }
            }
            if(!isExist){
                vo.setZxrcjg("0/0");
                rows.add(vo);
            }
        }
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.SHXT)
    public List queryJjyqList(FxglQueryDTO dto, String swjgDm) {

        String qxdm = TlUtils.getPreSwjgdm(swjgDm);

        Example ep = new Example(FxnkCsJjyqModel.class);
        Example.Criteria criteria = ep.createCriteria();

        criteria.andLike("tsswjgDm1",qxdm+"%");

        if(StringUtils.isNotEmpty(dto.getSwjgdm())){
            String querySwjgQxdm = TlUtils.getPreSwjgdm(dto.getSwjgdm());
            criteria.andLike("tsswjgDm1",querySwjgQxdm+"%");
        }

        return fxnkCsJjyqModelMapper.selectByExample(ep);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.SHXT)
    public void saveJyyqModel(FxnkCsJjyqModel saveData) {
        FxnkCsJjyqModel model = fxnkCsJjyqModelMapper.selectByPrimaryKey(saveData.getTsswjgDm1());
        if(model==null){
            fxnkCsJjyqModelMapper.insertSelective(saveData);
        }else {
            fxnkCsJjyqModelMapper.updateByPrimaryKeySelective(saveData);
        }
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.SHXT)
    public List queryCkyzshwList(FxglQueryDTO dto) {
        dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        return tlFxglMapper.selectCkyzshwList(dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.SHXT)
    @Transactional
    public void saveCkyzshwList(CkyzsUpdateDTO dto, SysUser sysUser) {
        for (CkyzsUpdateDTO.CkyzsUpdate ckyzsUpdate : dto.getSaveList()) {

            CktsWbsjCkyzsModel p = new CktsWbsjCkyzsModel();
            p.setRemark(dto.getRemark());
            p.setXgr(sysUser.getCzryMc());
            p.setXgsj(new Date());


            Example ep = new Example(CktsWbsjCkyzsModel.class);
            Example.Criteria criteria = ep.createCriteria();
            criteria.andEqualTo("ckbgdh",ckyzsUpdate.getCkbgdh());
            criteria.andEqualTo("djxh",ckyzsUpdate.getDjxh());
            criteria.andEqualTo("tsswjgDm1",sysUser.getSwjgDm());

            cktsWbsjCkyzsModelMapper.updateByExampleSelective(p,ep);
        }
    }

    @Override
    public List<HdtjVo> hdtjGroupData(HdQueryyDTO dto) {

        String querySwjg = dto.getSwjgdm();
        String querySwjgQxdm = TlUtils.getPreSwjgdm(querySwjg);

        if(querySwjgQxdm.length()<7){
            return tlFxglMapper.selectHdtjGroupSwjg(querySwjgQxdm, dto);
        }else {
            return tlFxglMapper.selectHdtjGroupNsr(querySwjgQxdm,dto);
        }

    }

    @Override
    public List<HdtjMxVo> hdtjMxData(HdQueryyDTO dto) {

        String querySwjg = dto.getSwjgdm();
        String querySwjgQxdm = TlUtils.getPreSwjgdm(querySwjg);

        return tlFxglMapper.selectHdtjMx(querySwjgQxdm, dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JSXT)
    public List<SdhctjMxVo> sdhctjMxData(FxglQueryDTO dto) {

        String querySwjg = dto.getSwjgdm();
        String querySwjgQxdm = TlUtils.getPreSwjgdm(querySwjg);

        return tlFxglMapper.selectSdhctjMx(querySwjgQxdm, dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JSXT)
    public List<JclatjMxVo> jclatjMxData(FxglQueryDTO dto) {

        String querySwjg = dto.getSwjgdm();
        String querySwjgQxdm = TlUtils.getPreSwjgdm(querySwjg);

        return tlFxglMapper.selectJclatjMx(querySwjgQxdm, dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public BigDecimal selectSumBjse(String swjgDm) {
        return  tsgzMapper.collectDBjse(swjgDm);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public BigDecimal selectSumBjse(String swjgDm, Date lastDay) {
        return  tsgzMapper.collectDBjseByRq(swjgDm,lastDay);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public List<Map<String, String>> queryFxlyList() {
        return tlFxglMapper.selectFxlyList("fxly");
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<FxysNsrVo> queryFxydNsrList(String shxyno) {
        return tlFxglMapper.selectNsrByShxyno(shxyno);
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void fillBjseData(List<CollectChDFxydSwInfo> fxydSwList,Date dataDate) {
        for (CollectChDFxydSwInfo fxydSwInfo : fxydSwList) {
            String qxdm = fxydSwInfo.getSwjgDm();
            BigDecimal bjse = tlFxglMapper.selectBjseByQxdm(qxdm,dataDate);
            fxydSwInfo.setBjse(bjse);
        }
    }

    @Override
    public void fillBjseDataByDjxh(List<CollectChDFxydQyInfo> fxydQyList, Date dataDate) {
        for (CollectChDFxydQyInfo qyInfo : fxydQyList) {
            String djxh = qyInfo.getDjxh();
            BigDecimal bjse = tlFxglMapper.selectBjseByDjxh(djxh,dataDate);
            qyInfo.setBjse(bjse);
        }
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public FxydDataVo selectFxydData(String swjgDm, Date lastDay) {
        return tlFxglMapper.selectFxydData(swjgDm,lastDay);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<CollectChDFxydQyInfo> collectFxydQy(String swjgDm, Date dataDate) {
        return tlFxglMapper.selectFxydData4Qy(swjgDm,dataDate);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<CollectChDFxydSwInfo> collectFxydSw(String swjgDm, Date dataDate) {
        return tlFxglMapper.selectFxydData4Sw(swjgDm,dataDate);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public FxglDataFxydjgModel queryFxydSum(FxglQueryDTO dto) {
        if(StringUtils.isNotEmpty(dto.getSwjgdm())){
            dto.setSwjgdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        }
        return tlFxglMapper.selectFxydSum(dto);
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List queryZxrcjgGroupSwjg(FxglQueryDTO dto, String swjgDm) {
        String qxdm = TlUtils.getPreSwjgdm(swjgDm);

        String querySwjgQxdm = TlUtils.getPreSwjgdm(dto.getSwjgdm());
        dto.setQxdm(qxdm);
        if(querySwjgQxdm.length()<7){
            return tlFxglMapper.selectZxrcjgGroupSwjg(dto);
        }else {
            return tlFxglMapper.selectZxrcjgGroupNsr(dto.getSwjgdm(),dto);
        }
    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public void jkmGroupData(List rows, FxglQueryDTO dto, String swjgDm) {
        String qxdm = TlUtils.getPreSwjgdm(swjgDm);

        String querySwjgQxdm = TlUtils.getPreSwjgdm(dto.getSwjgdm());
        dto.setQxdm(qxdm);

        List<FxtjVo> jkmxxList;
        if(querySwjgQxdm.length()<7){
            jkmxxList = tlFxglMapper.selectJkmGroupSwjg(dto);
        }else {
            jkmxxList =  tlFxglMapper.selectJkmGroupNsr(dto.getSwjgdm(),dto);
        }

        for (FxtjVo vo : jkmxxList) {
            boolean isExist=false;
            for (Object fxtjVo : rows) {
                if(vo.getSwjgdm().equals(((FxtjVo)fxtjVo).getSwjgdm())){
                    ((FxtjVo)fxtjVo).setJkmxx(vo.getJkmxx());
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
    }

    @Override
    public List sdhctjHcyysmDics() {
        return tlFxglMapper.selectsdhctjHcyysmDics();
    }

    @Override
    public List<SdhctjVo> sdhctjGroupData(FxglQueryDTO dto) {

        String querySwjg = dto.getSwjgdm();
        String querySwjgQxdm = TlUtils.getPreSwjgdm(querySwjg);

        if(querySwjgQxdm.length()<7){
            return tlFxglMapper.selectSdhctjGroupSwjg(querySwjgQxdm, dto);
        }else {
            return tlFxglMapper.selectSdhctjGroupNsr(querySwjgQxdm,dto);
        }

    }

    @Override
    @TargetDataSource(name= MultipleDataSourceHolder.JSXT)
    public List<JclatjVo> jclatjGroupData(FxglQueryDTO dto) {
        String querySwjg = dto.getSwjgdm();
        String querySwjgQxdm = TlUtils.getPreSwjgdm(querySwjg);

        if(querySwjgQxdm.length()<7){
            return tlFxglMapper.selectJclatjGroupSwjg(querySwjgQxdm, dto);
        }else {
            return tlFxglMapper.selectJclatjGroupNsr(querySwjgQxdm,dto);
        }
    }



}
