package com.tl.bjts.swgl.cxfw.service;

import com.tl.bjts.swgl.cxfw.model.dto.tsgz.*;
import com.tl.bjts.swgl.cxfw.model.vo.collect.*;
import com.tl.bjts.swgl.cxfw.model.vo.tsgz.*;
import com.tl.common.ext.model.PageInfo;

import java.util.List;

/**
 * @Author whg
 * @create 2023/6/6 10:22
 * @description：态势感知
 */
public interface TsgzService {

    /**
     * 指定频次类型收集数据
     * @param frequency
     */
    void collectData(String frequency);

    /**
     * 抽取数据
     * @param list
     * @param swjgDm
     * @param frequency
      真实数据标志
     */
    void collectData(List<String> list,String swjgDm,String frequency);

    /**
     * 查询首页-出口退（免）税情况
     * @param dto
     * @return
     */
    List<TsgzFirstAVO> firstA(TsgzDTO dto);

    /**
     * 查询首页-绩效管理
     * @param dto
     * @return
     */
    TsgzFirstBVO firstB(TsgzDTO dto);

    /**
     * 查询首页-地图
     * @param dto
     * @return
     */
    TsgzFirstCVO firstC(TsgzDTO dto);

    /**
     * 查询首页-风险管理信息
     * @param dto
     * @return
     */
    CollectDInfo firstD(TsgzDTO dto);

    /**
     * 查询首页-内控管理信息
     * @param dto
     * @return
     */
    List<TsgzFirstEVO> firstE(TsgzDTO dto);

    /**
     * 查询首页-一号开放工程
     * @param dto
     * @return
     */
    List<TsgzFirstFVO> firstF(TsgzDTO dto);

    /**
     * 查询子屏-出口退（免）税情况
     * @param dto
     * @return
     */
    TsgzSecondAVo secondA(TsgzDTO dto);

    /**
     * 按经济体查询分国别出口情况
     * @param dto
     * @return
     */
    List<TsgzSecAGb> secondAGb(TsgzSecAGbDTO dto);

    /**
     * 查询子屏-绩效管理
     * @param dto
     * @return
     */
    TsgzSecondBVO secondB(TsgzDTO dto);

    /**
     * 查询子屏-立案稽查
     * @param dto
     * @return
     */
    PageInfo secondC(TsgzDTO dto);

    /**
     * 查询子屏-风险管理
     * @param dto
     * @return
     */
    CollectChDInfo secondD(TsgzDTO dto);

    /**
     * 查询子屏-内控管理
     * @param dto
     * @return
     */
    TsgzSecEListVO secondE(TsgzDTO dto);

    /**
     * 查询内控风险点树结构信息
     * @param
     * @return
     */
    TsgzSecETreeVO secondETree(TsgzSecondETreeDTO dto);

    /**
     * 查询内控风险处理明细信息
     * @param dto
     * @return
     */
    List<TsgzSecEClMxVO> secondEClMx(TsgzSecEClMxDTO dto);

    /**
     * 查询内控风险处理单条明细信息
     * @param dto
     * @return
     */
    TsgzSecESingleMxVO singleMx(TsgzSecESingleMxDTO dto);

    /**
     * 保存内控风险处理结果
     * @param dto
     */
    void saveResult(TsgzSecESaveResultDTO dto);

    /**
     * 查询子屏-内控管理明细信息
     * @param dto
     * @return
     */
    List<TsgzSecEMxVO> secondEMx(TsgzSecEMxDTO dto);

    /**
     * 查询子屏-一号开放工程
     * @param dto
     * @return
     */
    TsgzSecFVO secondF(TsgzSecFDTO dto);

    /**
     * 查询一号开放工程下属企业信息
     * @param dto
     * @return
     */
    List<TsgzSecFQy> queryFQy(TsgzSecFDTO dto);

    /**
     * 获取区县标志
     * @param swjgDm
     * @return
     */
    Boolean getCountryFlag(String swjgDm);

    /**
     * 获取待抽取数据的税务机关代码集合
     * @return
     */
    List<String> swjgDmCollect();

    /**
     * 收集数据“首页-退免税办理情况”
     * @param swjgDm
     * @param frequency
     */
    void collectA(String swjgDm, String frequency);

    /**
     * 收集数据“首页-绩效管理”
     * @param swjgDm
     * @param frequency
     */
    void collectB(String swjgDm, String frequency);

    /**
     * 收集数据“首页-风险管理”
     * @param swjgDm
     * @param frequency
     */
    void collectD(String swjgDm, String frequency);

    void saveD(String swjgDm, CollectDInfo info);

    /**
     * 收集数据“子屏-退免税办理情况”
     * @param swjgDm
     * @param frequency
     */
    void collectChildA(String swjgDm, String frequency);

    /**
     * 收集数据“子屏-风险管理”
     * @param swjgDm
     * @param frequency
     */
    void collectChildD(String swjgDm, String frequency);

    void saveChD(String swjgDm, CollectChDInfo info);

    /**
     * 收集数据“子屏-一号开放工程”
     * @param swjgDm
     * @param frequency
     */
    void collectChildF(String swjgDm, String frequency);

    /**
     * 生产企业退免税办理排名
     * @return
     * @param qxdm
     */
    List<TaxRefundRankVO> queryTaxRefundRankSc(String qxdm);

    /**
     *  外贸企业退免税办理排名
     * @param qxdm
     * @return
     */
    List<TaxRefundRankVO> queryTaxRefundRankWm(String qxdm);

    /**
     * 企业出口退税办理情况
     * @param qxdm
     * @param size
     * @return
     */
    List<TsgzSecAQyckSbVO> queryQyckSbList(String qxdm, int size);
}
