package com.tl.bjts.fetch.data.service.fwzx.impl;

import com.tl.bjts.fetch.data.dao.BjtsMapper;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;
import com.tl.bjts.fetch.data.model.dto.fwzx.BgdSbztDTO;
import com.tl.bjts.fetch.data.model.dto.fwzx.GdzsBgdInnerDTO;
import com.tl.bjts.fetch.data.model.vo.NsrxxVO;
import com.tl.bjts.fetch.data.model.vo.fwzx.BgdSimpleVO;
import com.tl.bjts.fetch.data.model.vo.fwzx.GdzsBgdVO;
import com.tl.bjts.fetch.data.service.fwzx.GdzsService;
import com.tl.bjts.fetch.data.utils.DateUtils;
import com.tl.bjts.fetch.data.utils.ParamUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Stream;

/**
 * 说明：关单助手服务实现类
 * 作者：李坤
 * 时间：3/20/20
 */
@Service
public class GdzsServiceImpl implements GdzsService{
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    BjtsMapper bjtsMapper;

    @Autowired
    CrawlerServiceImpl crawlerServiceImpl;

    /**
     * 1、如果金三报关单表没有数据，直接返回
     * 2、判断是否为已完成(从金三结果表中获取)，如果是，直接返回
     * 3、再次判断是否为已完成-根据金三报关单表，如果数量大于0,并且报关单日期小于 基准日期，则为已完成，直接返回
     * 4、判断是否为已申报：如果数量大于0,则为已申报，直接返回
     * 5、判断是否为可申报：如果金三表中存在数据，则为可申报
     *
     * @param qyhgdm 企业海关代码
     * @param dtos 报关单信息
     * @return
     */
    @Override
    public List<GdzsBgdVO> gdzsBgdKsb(String qyhgdm,List<GdzsBgdInnerDTO> dtos) {
        GdzsServiceImpl proxy=(GdzsServiceImpl) AopContext.currentProxy();
        /**
         * 报关单基准日期(浙江金三并库的时间)
         * 用于查询海关报关单表数据，如果退税申报数量+退运数量+代理数量大于0，
         * 并且出口日期小于报关单基准日期，则置报关单状态为已完成，否则置为已申报
         * 解决不用查询外贸免退税老表(并库前数据存储在老表)，因为老表没有报关单的索引
         */
        Date ckrqStandard = DateUtils.strToDateTime("2021-06-01","yyyy-MM-dd");
        List<GdzsBgdVO> list = new ArrayList<>();
        // 登记序号
        String djxh = "";
        // 退税计算方式代码
        String tsjsfsDm = "";
        // 外综服标志
        String wmzhfwBz = ParamUtils.WHETHER_NO;
        NsrxxVO nsrxxVO = bjtsMapper.selectNsrxxByQyhgdm(qyhgdm);
        if (nsrxxVO == null){
             djxh = crawlerServiceImpl.getDjxhByQyhgdm(qyhgdm);
        }else {
            djxh = nsrxxVO.getDjxh();
            tsjsfsDm = nsrxxVO.getTsjsfsDm();
            wmzhfwBz = nsrxxVO.getWmzhfwqybz();
        }
        Stream<GdzsBgdInnerDTO> stream = dtos.stream();
        //登记序号为空，直接更新为最终状态:已完成
        if(StringUtils.isBlank(djxh)){
            logger.error("报关单申报状态企业海关代码={}的登记序号为空,状态设置为最终状态",qyhgdm);
            stream.forEach(item ->{
                GdzsBgdVO vo = new GdzsBgdVO();
                vo.setBgdflag(ParamUtils.GDZS_BGD_FLAG_YWC);
                vo.setHgbgdh(item.getHgbgdh());
                list.add(vo);
            });
        }else{
            for (GdzsBgdInnerDTO item : dtos){
                GdzsBgdVO vo = new GdzsBgdVO();
                // 报关单状态-请求
                String flagSource = item.getFlag();
                if (StringUtils.isBlank(flagSource)){
                    flagSource = ParamUtils.GDZS_BGD_FLAG_DCL;
                }
                // 报关单状态-返回
                String flagTarget = flagSource;

                /**
                 * 获取报关单信息(出口日期、总数量)
                 */
                BgdSimpleVO bgdSimpleVO = proxy.getBgdxxCkrqSl(djxh,item.getHgbgdh());

                /**
                 * 如果金三报关单表没有数据，直接返回
                 */
                if (bgdSimpleVO == null){
                    vo.setBgdflag(flagTarget);
                    vo.setHgbgdh(item.getHgbgdh());
                    list.add(vo);
                    continue;
                }

                // 组装报关单结果表的参数
                BgdSbztDTO sbztDTO = new BgdSbztDTO();
                sbztDTO.setDjxh(djxh);
                sbztDTO.setHgbgdh(item.getHgbgdh());
                sbztDTO.setTsjsfsDm(tsjsfsDm);
                sbztDTO.setWmzhfwBz(wmzhfwBz);
                /**
                 * 判断是否为已完成(从金三结果表中获取)，如果是，直接返回
                 */
                String ywcFlag = proxy.getBgdxxYwcFlag(sbztDTO);
                if (ParamUtils.WHETHER_YES.equals(ywcFlag)){
                    vo.setBgdflag(ParamUtils.GDZS_BGD_FLAG_YWC);
                    vo.setHgbgdh(item.getHgbgdh());
                    if (bgdSimpleVO != null && bgdSimpleVO.getCkrq() != null){
                        vo.setCkrq(bgdSimpleVO.getCkrq());
                    }
                    list.add(vo);
                    continue;
                }

                /**
                 * 判断是否为已完成-根据金三报关单表，如果数量大于0,并且报关单日期小于 基准日期，则为已完成，直接返回
                 * 已申报：如果数量大于0,则为已申报，直接返回
                 */
                if (bgdSimpleVO != null){
                    Date ckrq = bgdSimpleVO.getCkrq();
                    long sl = bgdSimpleVO.getSl().longValue();
                    // 如果数量大于0并且报关单日期小于 基准日期，直接置为已完成
                    if (ckrq != null && ckrq.before(ckrqStandard) && sl > 0){
                        vo.setBgdflag(ParamUtils.GDZS_BGD_FLAG_YWC);
                        vo.setHgbgdh(item.getHgbgdh());
                        vo.setCkrq(ckrq);
                        list.add(vo);
                        continue;
                    }

                    // 如果数量大于0,置为已申报，直接返回
                    if (sl > 0){
                        vo.setBgdflag(ParamUtils.GDZS_BGD_FLAG_YSB);
                        vo.setHgbgdh(item.getHgbgdh());
                        if (ckrq != null){
                            vo.setCkrq(ckrq);
                        }
                        list.add(vo);
                        continue;
                    }

                    /**
                     *   请求的报关单状态为待处理时，设置返回为可申报
                     */
                    if (ParamUtils.GDZS_BGD_FLAG_DCL.equals(flagSource)){
                        flagTarget = ParamUtils.GDZS_BGD_FLAG_KSB;
                    }
                    // 如果报关单出口日期不为空，则设置
                    if (ckrq != null){
                        vo.setCkrq(ckrq);
                    }
                }

                vo.setBgdflag(flagTarget);
                vo.setHgbgdh(item.getHgbgdh());
                list.add(vo);
            }
        }
        return list;
    }

    /**
     * 获取报关单信息(出口日期、总数量)
     * @param djxh 登记序号
     * @param hgbgdh   18位的报关单号
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public BgdSimpleVO getBgdxxCkrqSl(String djxh, String hgbgdh){
        return bjtsMapper.getBgdxxCkrqSl(djxh,hgbgdh);
    }

    /**
     * 查询报关单已完成状态
     * @param sbztDTO BgdSbztDTO {登记序号、报关单号、退税计算方式代码、外贸综合服务企业标志}
     * @return 大于0表示已完成
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public String getBgdxxYwcFlag(BgdSbztDTO sbztDTO){
        return bjtsMapper.getYwcFlagFromShxt(sbztDTO);
    }
}
