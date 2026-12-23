package com.tl.bjts.swgl.cxfw.service;

import com.tl.bjts.swgl.cxfw.model.domain.*;
import com.tl.bjts.swgl.cxfw.model.dto.fxgl.*;
import com.tl.bjts.swgl.cxfw.model.vo.collect.CollectChDFxydQyInfo;
import com.tl.bjts.swgl.cxfw.model.vo.collect.CollectChDFxydSwInfo;
import com.tl.bjts.swgl.cxfw.model.vo.fxgl.*;


import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

public interface FxglService {

    /**
     * 查询风险应对结果列表
     * @param dto
     * @return
     */
    List queryFxydList(FxglQueryDTO dto);

    /**
     * 保存含更新风险应对结果数据
     * @param revData
     */
    void saveFxydModel(FxglDataFxydjgModel revData);

    /**
     * 删除风险应对结果数据
     * @param id
     * @param czryMc
     */
    void delFxydModel(BigDecimal id, String czryMc);

    /**
     * 查询本级配置风险商品
     * @param dto
     * @return
     */
    List queryFxspList(FxspQueryDTO dto);

    /**
     * 查询上级和所属下级配置风险商品
     * @param dto
     * @param swjgDm
     * @return
     */
    List queryFxspList4Other(FxspQueryDTO dto, String swjgDm);

    /**
     * 编辑新增或更新风险商品维护
     * @param revData
     */
    void saveFxspModel(FxglSpfxckModel revData);

    /**
     * 删除风险商品信息
     * @param id
     * @param czryMc
     */
    void delFxspModel(BigDecimal id, String czryMc);

    /**
     * 查询本级配置风险供应商
     * @param dto
     * @return
     */
    List queryFxgysList(FxgysQueryDTO dto);

    /**
     * 查询上级和所属下级配置风险供应商
     * @param dto
     * @param swjgDm
     * @return
     */
    List queryFxgysList4Other(FxgysQueryDTO dto, String swjgDm);

    /**
     * 编辑新增或更新风险供应商维护
     * @param revData
     */
    void saveFxgysModel(FxglfxgysModel revData);

    /**
     * 删除风险供应商
     * @param id
     * @param czryMc
     */
    void delFxgysModel(BigDecimal id, String czryMc);

    /**
     * 风险数据统计分组查询
     *
     * @param rows
     * @param dto
     * @param swjgDm
     * @return
     */
    void tsgzFxtjGroupData(List rows, FxglQueryDTO dto, String swjgDm);


    List fxtjGroupData(FxglQueryDTO dto, String swjgDm);

    /**
     * 即将逾期退税审核提醒设置
     * @param dto
     * @param swjgDm
     * @return
     */
    List queryJjyqList(FxglQueryDTO dto, String swjgDm);

    /**
     * 增加或修改即将逾期提醒参数
     * @param saveData
     */
    void saveJyyqModel(FxnkCsJjyqModel saveData);

    /**
     * 出口应征税货物管理查询列表
     * @param dto
     * @return
     */
    List queryCkyzshwList(FxglQueryDTO dto);

    void saveCkyzshwList(CkyzsUpdateDTO dto, SysUser sysUser);

    /**
     * 函调数据统计查询
     * @param dto
     * @return
     */
    List hdtjGroupData(HdQueryyDTO dto);

    /**
     * 实地核查数据统计查询
     * @param dto
     * @return
     */
    List sdhctjGroupData(FxglQueryDTO dto);

    /**
     * 稽查立案数据统计查询
     * @param dto
     * @return
     */
    List jclatjGroupData(FxglQueryDTO dto);

    /**
     * 函调统计明细查询
     * @param dto
     * @return
     */
    List<HdtjMxVo> hdtjMxData(HdQueryyDTO dto);

    /**
     * 实地核查数据统计明细查询
     * @param dto
     * @return
     */
    List<SdhctjMxVo> sdhctjMxData(FxglQueryDTO dto);

    /**
     * 稽查立案数据统计明细查询
     * @param dto
     * @return
     */
    List<JclatjMxVo> jclatjMxData(FxglQueryDTO dto);

    /**
     * 汇总补交税额，根据税务机关
     * @param swjgDm
     * @return
     */
    @Deprecated
    BigDecimal selectSumBjse(String swjgDm);

    /**
     * 汇总补交税额，根据税务机关+日期
     * @param swjgDm
     * @return
     */
    @Deprecated
    BigDecimal selectSumBjse(String swjgDm, Date lastDay);

    List<Map<String,String>> queryFxlyList();

    List<FxysNsrVo> queryFxydNsrList(String shxyno);

    /**
     * 填充补交税额数据
     * @param fxydSwList
     * @param dataDate
     */
    void fillBjseData(List<CollectChDFxydSwInfo> fxydSwList,Date dataDate);

    /**
     * 填充企业补交税额
     * @param fxydQyList
     * @param lastDay
     */
    void fillBjseDataByDjxh(List<CollectChDFxydQyInfo> fxydQyList, Date lastDay);

    /**
     * 获取风险应对大屏数据
     * @param swjgDm
     * @param lastDay
     * @return
     */
    FxydDataVo selectFxydData(String swjgDm, Date lastDay);

    List<CollectChDFxydQyInfo> collectFxydQy(String swjgDm,Date dataDate);

    List<CollectChDFxydSwInfo> collectFxydSw(String swjgDm, Date dataDate);

    FxglDataFxydjgModel queryFxydSum(FxglQueryDTO dto);

    List queryZxrcjgGroupSwjg(FxglQueryDTO dto, String swjgDm);

    void jkmGroupData(List rows, FxglQueryDTO dto, String swjgDm);

    List sdhctjHcyysmDics();
}
