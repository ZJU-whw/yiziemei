package com.tl.bjts.swgl.glfw.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.general.util.TPSysDictTransferDoor;
import com.tl.bjts.swgl.glfw.dao.CdMapper;
import com.tl.bjts.swgl.glfw.dao.FgSbCancelDzmxMapper;
import com.tl.bjts.swgl.glfw.dao.FgSbCancelFxbMapper;
import com.tl.bjts.swgl.glfw.dao.FgSbCancelMapper;
import com.tl.bjts.swgl.glfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.glfw.model.domain.FgSbCancel;
import com.tl.bjts.swgl.glfw.model.domain.FgSbCancelDzmx;
import com.tl.bjts.swgl.glfw.model.domain.FgSbCancelFxb;
import com.tl.bjts.swgl.glfw.model.dto.LcslidDTO;
import com.tl.bjts.swgl.glfw.model.dto.cdgl.CddzfxglCxDTO;
import com.tl.bjts.swgl.glfw.model.dto.cdgl.CdsqSzfxDTO;
import com.tl.bjts.swgl.glfw.model.dto.cdgl.CdsqzhcxDTO;
import com.tl.bjts.swgl.glfw.model.dto.cdgl.CdsqzhcxThirdDTO;
import com.tl.bjts.swgl.glfw.model.vo.cdgl.*;
import com.tl.bjts.swgl.glfw.service.CdService;
import com.tl.bjts.swgl.glfw.service.CommonQuerySevice;
import com.tl.bjts.swgl.glfw.utils.SnippetUtils;
import com.tl.bjts.swgl.glfw.utils.TlConstUtil;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import com.tl.common.ext.model.PageInfo;
import javautil.ResultException;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.util.*;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-16
 * 描述：  撤单管理
 */
@Service
public class CdServiceImpl extends TPSysDictTransferDoor implements CdService{
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    CdMapper cdMapper;

    @Autowired
    FgSbCancelFxbMapper fgSbCancelFxbMapper;

    @Autowired
    CommonService commonService;

    @Autowired
    @Qualifier("jdbcCommonQuerySevice")
    CommonQuerySevice jdbcCommonQuerySevice;

    @Autowired
    FgSbCancelDzmxMapper fgSbCancelDzmxMapper;

    @Autowired
    FgSbCancelMapper fgSbCancelMapper;

    @Override
    public List<CdsqzhcxVO> queryCdsqzhcx(CdsqzhcxDTO dto) {
        if (StringUtils.isBlank(dto.getSwjg_dm())){
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(dto.getSwjg_dm()));
        }
        return cdMapper.queryCdsqzhcx(dto);
    }

    @Override
    public CdsqzhcxSecondVO queryCdsqzhcxSecond(LcslidDTO dto) {
        CdServiceImpl proxy=(CdServiceImpl) AopContext.currentProxy();
        CdsqzhcxSecondVO secondVO=new CdsqzhcxSecondVO();
        secondVO.setSbxx(proxy.transferDictCode2Name(cdMapper.queryCdsqSbxx(dto.getLcslid())));
        PageHelper.startPage(dto.getPageNo(),dto.getPageSize());
        PageInfo pageInfo=dealPageInfo(proxy.transferDictCode2Name(cdMapper.queryCdsqPzmx(dto.getLcslid())));
        secondVO.setPzmx(pageInfo);
        return secondVO;
    }

    @Override
    public void cdsqzhcxSzfx(CdsqSzfxDTO dto) {
        FgSbCancelFxb fgSbCancelFxb=new FgSbCancelFxb();
        fgSbCancelFxb.setFxFlag(dto.getFx_flag());
        fgSbCancelFxb.setBz(dto.getBz());
        fgSbCancelFxb.setOpDate(new Date());
        fgSbCancelFxb.setOpUser(commonService.getCurrentUser().getCzryDm());
        for (CdsqSzfxDTO.Pzxx a:dto.getPzxx()) {
            BeanUtils.copyProperties(a,fgSbCancelFxb);
            if (fgSbCancelFxbMapper.selectByPrimaryKey(fgSbCancelFxb)!=null){
                fgSbCancelFxbMapper.updateByPrimaryKey(fgSbCancelFxb);
            }else {
                fgSbCancelFxbMapper.insert(fgSbCancelFxb);
            }
        }
    }

    @Override
    public List<CdsqzhcxThirdVO> queryCdsqzhcxThird(CdsqzhcxThirdDTO dto) {
        PageHelper.startPage(dto.getPageNo(),dto.getPageSize());
        return cdMapper.queryCdsqzhcxThird(dto);
    }

    @Override
    public List<CddzfxglCxFirstVO> queryCddzfxglCxFirst(CddzfxglCxDTO dto) {
        PageHelper.startPage(dto.getPageNo(),dto.getPageSize());
        if (StringUtils.isBlank(dto.getSwjg_dm())){
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(dto.getSwjg_dm()));

        }
        return cdMapper.queryCddzfxglCxFirst(dto);
    }

    @Override
    public CddzfxglCxSecondVO queryCddzfxglCxSecond(CddzfxglCxDTO dto) {
        return cdMapper.queryCddzfxglCxSecond(dto);
    }


    private PageInfo dealPageInfo(List list) {
        Page page = (Page)list;
        PageInfo<List> pageInfo = new PageInfo();
        if(list != null && !list.isEmpty()) {
            com.github.pagehelper.PageInfo pi = page.toPageInfo();
            pageInfo.setPage(Integer.valueOf(pi.getPageNum()));
            pageInfo.setRecords((int)pi.getTotal());
            pageInfo.setCount(Long.valueOf(pi.getTotal()));
            pageInfo.setTotal(Integer.valueOf(pi.getPages()));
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
     * 生成撤单明细表和放行表
     * @param list
     */
    @Transactional
    public boolean generateDzmxFxb(List<Map<String, Object>> list) {
        boolean f = false;
        for(Map<String,Object> map : list){
            map = SnippetUtils.transformUpperCase(map);
            String cpcode = (String)map.get("cpcode");
            String lcslid = (String)map.get("lcslid");
            String sjly = (String)map.get("sjly");
            Short tqcs = (short)(((BigDecimal) map.get("tqcs")).shortValue()+1);
            String scTbbz = TlConstUtil.SC_TBBZ_TBJS;
            try {
                //根据流程受理id和sjly删除
                cdMapper.deleteSbCancelDzmxByLcslid(lcslid, TlConstUtil.CANCEL_SJLY_ZDTB);

                //从审核系统数据库中查询单证明细数据
                List<CdDzmxShxtVO> shxtList = getCancelDzmxData(lcslid);
                if (CollectionUtils.isEmpty(shxtList)) {
                    continue;
                }
                for (CdDzmxShxtVO dzmxShxtVO : shxtList) {
                    String zhFlag = dzmxShxtVO.getZh_flag();
                    String byFlag = dzmxShxtVO.getBy_flag();
                    FgSbCancelDzmx dzmx = new FgSbCancelDzmx();
                    dzmx.setLcslid(lcslid);
                    dzmx.setCpcode(cpcode);
                    dzmx.setSbno(dzmxShxtVO.getSbno());
                    dzmx.setPzlx(dzmxShxtVO.getPzlx());
                    dzmx.setPzhm(dzmxShxtVO.getPzhm());
                    dzmx.setZhFlag(dzmxShxtVO.getZh_flag());
                    dzmx.setByFlag(dzmxShxtVO.getBy_flag());
                    dzmx.setTse(dzmxShxtVO.getTse());
                    dzmx.setSpdm(dzmxShxtVO.getSpdm());
                    dzmx.setSpmc(dzmxShxtVO.getSpmc());
                    dzmx.setJldw(dzmxShxtVO.getJldw());
                    dzmx.setSl(dzmxShxtVO.getSl());
                    dzmx.setJsje(dzmxShxtVO.getJsje());
                    dzmx.setSjly(sjly);

                    FgSbCancelDzmx dzmxExist = fgSbCancelDzmxMapper.selectByPrimaryKey(dzmx);
                    if(dzmxExist == null){
                        fgSbCancelDzmxMapper.insertSelective(dzmx);
                    }else{
                        fgSbCancelDzmxMapper.updateByPrimaryKeySelective(dzmx);
                    }

                    String fxFlag = "";//放行标志
                    if (StringUtils.isNotBlank(dzmxShxtVO.getZh_flag()) || StringUtils.isNotBlank(dzmxShxtVO.getBy_flag())) {
                        if (StringUtils.isNotBlank(byFlag) && byFlag.equals("1")) {
                            fxFlag = TlConstUtil.CANCELFXFLAG_REFUSE;
                        } else if (StringUtils.isNotBlank(zhFlag) && zhFlag.equals("1")) {
                            fxFlag = TlConstUtil.CANCELFXFLAG_GOANDWARN;
                        }
                    }
                    if (StringUtils.isNotBlank(fxFlag)) {
                        FgSbCancelFxb fxb = new FgSbCancelFxb();
                        fxb.setCpcode(cpcode);
                        fxb.setPzlx(dzmxShxtVO.getPzlx());
                        fxb.setPzhm(dzmxShxtVO.getPzhm());
                        fxb.setFxFlag(fxFlag);
                        fxb.setOpUser(null);
                        fxb.setOpDate(new Date());
                        fxb.setBz("系统同步");

                        fgSbCancelFxbMapper.deleteByPrimaryKey(fxb);
                        fgSbCancelFxbMapper.insertSelective(fxb);
                    }
                }
            } catch (Exception e){
                scTbbz = TlConstUtil.SC_TBBZ_DTB;
                f = true;
                logger.error("生成撤单明细表和放行表出错lcslid:{}-{}",lcslid,e);
            }finally {
                //更新撤单主表中的同步标志
                FgSbCancel sbCancel = new FgSbCancel();
                sbCancel.setLcslid(lcslid);
                sbCancel.setTqcs(tqcs );
                sbCancel.setSjtbBz(scTbbz);
                sbCancel.setSjtbDate(new Date());
                fgSbCancelMapper.updateByPrimaryKeySelective(sbCancel);
            }
        }
        return f;
    }

    /**
     * 获取单证明细数据
     * @param lcslid
     * @return
     */
    public List<CdDzmxShxtVO> getCancelDzmxData(String lcslid){
        String sqid="getCancelDzmxData";
        return jdbcCommonQuerySevice.commonQueryList(lcslid,sqid, MultipleDataSourceHolder.SHXT);
    }

}
