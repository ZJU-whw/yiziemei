package com.tl.bjts.fetch.data.service.fwzx.impl;

import com.tl.bjts.fetch.data.dao.BjtsMapper;
import com.tl.bjts.fetch.data.dao.JsxtMapper;
import com.tl.bjts.fetch.data.dao.TlHistoryMxDataMapper;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;
import com.tl.bjts.fetch.data.exception.BusinessException;
import com.tl.bjts.fetch.data.model.dto.fwzx.*;
import com.tl.bjts.fetch.data.model.vo.fwzx.*;
import com.tl.bjts.fetch.data.service.fwzx.CrawlerService;
import com.tl.bjts.fetch.data.utils.DateUtils;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.GsonUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @描述: 易税云服务
 * @作者: likun
 * @时间: 2021/1/21 15:34
 */
@Service("crawlerServiceImpl")
public class CrawlerServiceImpl implements CrawlerService{
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    BjtsMapper bjtsMapper;
    @Autowired
    TlHistoryMxDataMapper tlHistoryMxDataMapper;
    @Autowired
    JsxtMapper jsxtMapper;

    /**
     * 获取下户结果信息
     * @param dto  {税号,流水号}
     * @return
     */
    public XhjgRequestVO getXhjg(XhjgRequestDTO dto) {
        CrawlerServiceImpl proxy=(CrawlerServiceImpl) AopContext.currentProxy();
        //根据税号获取企业海关代码
        String nsrsbh= dto.getNsrsbh();
        String transno = dto.getTransno();
        XhjgRequestVO xhjgRequestVO = new XhjgRequestVO();
        try{
            String qyhgdm = proxy.getQyhgdmByNsrsbh(nsrsbh);
            if(StringUtils.isBlank(qyhgdm)){
                throw new BusinessException("税号【" + nsrsbh + "】不存在企业海关代码。");
            }
            //根据海关代码获取登记序号
            String djxh = proxy.getDjxhByQyhgdm(qyhgdm);
            if(StringUtils.isBlank(djxh)){
                throw new BusinessException("税号【" + nsrsbh + "】不存在登记序号。");
            }
            //根据登记序号获取下户结果
            xhjgRequestVO = proxy.getXhjgFromShxt(djxh);
            logger.info("{}-获取下户结果数据为{}：{}",transno, GsonUtils.getDefaultGson().toJson(xhjgRequestVO));
            xhjgRequestVO.setNsrsbh(nsrsbh);
        }catch (BusinessException e){
            logger.error("{}-获取下户结果出错：{}",transno,e.getMsg());
            throw e;
        }catch (Exception e){
            logger.error("{}-获取下户结果出错：{}",transno,e.toString());
            throw new BusinessException(e.toString());
        }
        return xhjgRequestVO;
    }

    @Override
    public List<SjtsVO> sjtsxxList(SjtsRequestDTO dto) {
        CrawlerServiceImpl proxy=(CrawlerServiceImpl) AopContext.currentProxy();
        //根据税号获取企业海关代码
        String nsrsbh= dto.getNsrsbh();
        String transno = dto.getTransno();
        List<SjtsVO> sjtsVOS = null;

        try{
            String qyhgdm = proxy.getQyhgdmByNsrsbh(nsrsbh);
            if(StringUtils.isBlank(qyhgdm)){
                throw new BusinessException("税号【" + nsrsbh + "】不存在企业海关代码。");
            }
            //根据海关代码获取登记序号
            String djxh = proxy.getDjxhByQyhgdm(qyhgdm);
            if(StringUtils.isBlank(djxh)){
                throw new BusinessException("税号【" + nsrsbh + "】不存在登记序号。");
            }
            //获取实际退税信息数据
            dto.setDjxh(djxh);
            sjtsVOS = proxy.sjtsxxListFromShxt(dto);
            logger.info("{}-查询实际退税信息数据为{}：{}",transno, GsonUtils.getDefaultGson().toJson(sjtsVOS));
        }catch (BusinessException e){
            logger.error("{}-查询实际退税信息出错：{}",transno,e.getMsg());
            throw e;
        }catch (Exception e){
            logger.error("{}-查询实际退税信息出错：{}",transno,e.toString());
            throw new BusinessException(e.toString());
        }
        return sjtsVOS;
    }

    @Override
    public List<KtsbgdVo> ktsbgdList(KtsbgdDto dto) {
        CrawlerServiceImpl proxy=(CrawlerServiceImpl) AopContext.currentProxy();
        //根据税号获取企业海关代码
        String nsrsbh= dto.getNsrsbh();
        String transno = dto.getTransno();
        List<KtsbgdVo> ktsbgdVos = null;
        try{
            String qyhgdm = proxy.getQyhgdmByNsrsbh(nsrsbh);
            if(StringUtils.isBlank(qyhgdm)){
                throw new BusinessException("税号【" + nsrsbh + "】不存在企业海关代码。");
            }
            //根据海关代码获取登记序号
            String djxh = proxy.getDjxhByQyhgdm(qyhgdm);
            if(StringUtils.isBlank(djxh)){
                throw new BusinessException("税号【" + nsrsbh + "】不存在登记序号。");
            }
            //获取可退税报关单提醒数据
            dto.setDjxh(djxh);
            //获取系统当前时间的前一天
            Date timeF = DateUtils.getTime(new Date(),0,0,-dto.getPeriod(),"yyyy-MM-dd HH:mm:ss");
            dto.setTimeF(timeF);
            ktsbgdVos = proxy.ktsbgdListFromShxt(dto);
            logger.info("{}-查询可退税报关单提醒数据为{}：{}",transno, GsonUtils.getDefaultGson().toJson(ktsbgdVos));
        }catch (BusinessException e){
            logger.error("{}-查询可退税报关单提醒数据出错：{}",transno,e.getMsg());
            throw e;
        }catch (Exception e){
            logger.error("{}-查询可退税报关单提醒数据出错：{}",transno,e.toString());
            throw new BusinessException(e.toString());
        }
        return ktsbgdVos;
    }

    @Override
    public TstzBgdVo getTstzbgd(TstzBgdDto dto) {
        CrawlerServiceImpl proxy=(CrawlerServiceImpl) AopContext.currentProxy();
        //根据税号获取企业海关代码
        String nsrsbh= dto.getNsrsbh();
        String transno = dto.getTransno();
        TstzBgdVo tstzBgdVo = new TstzBgdVo();
        try{
            String qyhgdm = proxy.getQyhgdmByNsrsbh(nsrsbh);
            if(StringUtils.isBlank(qyhgdm)){
                throw new BusinessException("税号【" + nsrsbh + "】不存在企业海关代码。");
            }
            //根据海关代码获取登记序号
            String djxh = proxy.getDjxhByQyhgdm(qyhgdm);
            if(StringUtils.isBlank(djxh)){
                throw new BusinessException("税号【" + nsrsbh + "】不存在登记序号。");
            }
            //获取可退税报关单提醒数据
            dto.setDjxh(djxh);
            //赋值出口年月起止
            dto.setYmQ(transferSssq(dto.getRequestQ()));
            dto.setYmZ(transferSssq(dto.getRequestZ()));
            List<BgdMainVo> bgdMainVos = proxy.tstzbgdMainList(dto);
            List<BgdSubVo> bgdSubVos = proxy.tstzbgdSubList(dto);
            tstzBgdVo.setBgdMainListVo(bgdMainVos);
            tstzBgdVo.setBgdSubListVo(bgdSubVos);
            logger.info("{}-退税台账-获取报关单信息为{}：{}",transno, GsonUtils.getDefaultGson().toJson(tstzBgdVo));
        }catch (BusinessException e){
            logger.error("{}-退税台账-获取报关单信息出错：{}",transno,e.getMsg());
            throw e;
        }catch (Exception e){
            logger.error("{}-退税台账-获取报关单信息出错：{}",transno,e.toString());
            throw new BusinessException(e.toString());
        }
        return tstzBgdVo;
    }

    @Override
    public ZntsSbxxSpjsVO getSbxxSpjs(SbxxSpsjRpcDTO dto) {
        // 企业海关代码
        String qyhgdm = dto.getQyhgdm();
        String transno = dto.getTransno();
        ZntsSbxxSpjsVO zntsSbxxSpjsVO = new ZntsSbxxSpjsVO();
        try{
            CrawlerServiceImpl proxy=(CrawlerServiceImpl) AopContext.currentProxy();
            //根据海关代码获取登记序号
            String djxh = proxy.getDjxhByQyhgdm(qyhgdm);
            if(StringUtils.isBlank(djxh)){
                throw new BusinessException("企业海关代码【" + qyhgdm + "】不存在登记序号。");
            }
            // 登记序号赋值-用于查询
            dto.setDjxh(djxh);
            // 获取审批通知单
            ZntsSptzdVO zntsSptzdVO = proxy.getZntsSptzd(dto);
            // 获取申报明细数据
            List<ZntsMxbVO> zntsMxbVOS = proxy.listZntsMxb(dto);
            zntsSbxxSpjsVO.setSptzd(zntsSptzdVO);
            zntsSbxxSpjsVO.setMxbs(zntsMxbVOS);
            logger.info("{}-智能退税-获取审批结束后的申报信息为{}：{}",transno, GsonUtils.getDefaultGson().toJson(zntsSbxxSpjsVO));
        }catch (BusinessException e){
            logger.error("{}-智能退税-获取审批结束后的申报信息出错：{}",transno,e.getMsg());
            throw e;
        }catch (Exception e){
            logger.error("{}-智能退税-获取审批结束后的申报信息出错：{}",transno,e);
            throw new BusinessException(e.toString());
        }
        return zntsSbxxSpjsVO;
    }

    /**
     * yyyy-MM-dd格式的字符型数据转换为yyyyMM
     * @param source
     * @return
     */
    public  String transferSssq(String source){
        if(StringUtils.isBlank(source)){
            return null;
        }
        return source.substring(0,4) + source.substring(5,7);
    }


    /**
     * 根据税号获取企业海关代码
     * @param nsrsbh 税号
     * @return 企业海关代码
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHZS)
    public String getQyhgdmByNsrsbh(String nsrsbh){
        //根据税号获取企业海关代码
        Map pramMap = new HashMap<>();
        pramMap.put("nsrsbh",nsrsbh);
        String qyhgdm = bjtsMapper.selectNsrxxQyhgdm(pramMap);
        return qyhgdm;
    }

    /**
     * 根据税号获取企业海关代码
     * @param qyhgdm 企业海关代码
     * @return  登记序号
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public String getDjxhByQyhgdm(String qyhgdm){
        return tlHistoryMxDataMapper.selectCpcodeByQyhgdm(qyhgdm);
    }

    /**
     * 根据登记序号查询下户信息
     * @param djxh 登记序号
     * @return  下户结果
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public XhjgRequestVO getXhjgFromShxt(String djxh){
        return jsxtMapper.getXhjg(djxh);
    }

    /**
     * 查询实际退税信息
     * @param dto
     * @return  实际退税信息
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public List<SjtsVO> sjtsxxListFromShxt(SjtsRequestDTO dto){
        return jsxtMapper.sjtsxxList(dto);
    }

    /**
     * 查询可退税报关单列表
     * @param dto
     * @return  可退税报关单列表
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public List<KtsbgdVo> ktsbgdListFromShxt(KtsbgdDto dto){
        return jsxtMapper.ktsbgdList(dto);
    }

    /**
     * 退税台账-获取报关单主表
     * @param dto
     * @return  报关单主表
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public List<BgdMainVo> tstzbgdMainList(TstzBgdDto dto){
        return jsxtMapper.tstzbgdMainList(dto);
    }

    /**
     * 退税台账-获取报关单字表
     * @param dto
     * @return  报关单字表
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public List<BgdSubVo> tstzbgdSubList(TstzBgdDto dto){
        return jsxtMapper.tstzbgdSubList(dto);
    }

    /**
     * 智能退税-获取审批通知单
     * @param dto
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public ZntsSptzdVO getZntsSptzd(SbxxSpsjRpcDTO dto){
        return jsxtMapper.getZntsSptzd(dto);
    }

    /**
     * 智能退税-获取审批结束后的申报明细表数据
     * @param dto
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public List<ZntsMxbVO> listZntsMxb(SbxxSpsjRpcDTO dto){
        return jsxtMapper.listZntsMxb(dto);
    }
}
