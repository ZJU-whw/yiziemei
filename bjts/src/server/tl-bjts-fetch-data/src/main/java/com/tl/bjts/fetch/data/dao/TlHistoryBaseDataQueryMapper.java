package com.tl.bjts.fetch.data.dao;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * 历史数据查询 基础数据
 */
@Repository
public interface TlHistoryBaseDataQueryMapper {


    List<Map> TsBgdQueryListFormInner(Map parampMap);
    Map TsBgdQueryListFormInnerStat(Map parampMap);

    List<Map> TsDlzmQueryListFormInner(Map parampMap);
    Map TsDlzmQueryListFormInnerStat(Map parampMap);

    List<Map> TsFpQueryListFormInner(Map parampMap);
    Map TsFpQueryListFormInnerStat(Map parampMap);

    List<Map> TsSpQueryListFormInner(Map parampMap);
    Map TsSpQueryListFormInnerStat(Map parampMap);

    List<Map> TsHgjksQueryListFormInner(Map parampMap);
    Map TsHgjksQueryListFormInnerStat(Map parampMap);




    List<Map> SptzdQueryListFormInner(Map parampMap);

    /**
     *  审批通知单获取 分为两类
     *  1.从结果表获取 对应云平台历史数据查询
     *  2.从审核表获取 对应云平台申报数据查询（在途，未申报结束）
     * @param parampMap
     * @return
     */
    List<Map> TsthsQueryListFormInner(Map parampMap);
    List<Map> TsthsQueryDetailFormInner(Map parampMap);

    /**
     * 历史申报数据查询（历史库）
     * @param paramMap
     * @return
     */
    List<Map> selectHisSbDataFromShxt(Map paramMap);


    /**
     * 卷烟计划查询
     * @param parampMap
     * @return
     */
    List<Map<String, Object>> getJyjhDetailList(Map parampMap);

    /**
     * 来料加工手册查询
     * @param parampMap
     * @return
     */
    List<Map<String, Object>> getJljgscDetailList(Map parampMap);

    /**
     * 来料加工账册查询
     * @param parampMap
     * @return
     */
    List<Map<String, Object>> getJljgzcDetailList(Map parampMap);


    List<Map> getSptzdFormJgb(Map parampMap);

    int countTableMxData(@Param("tablename") String tablename, @Param("lcslid") String lcslid);

    /**
     * 根据登记序号+申报年月+申报批次查询附表是否存在记录
     * 这里的附表是指，例如生产免抵退、外贸免退税向导页
     * @param tablename 在金三中的附表名称
     * @param sbywbDm 申报业务表代码
     * @param djxh 登记序号
     * @param sbym 申报年月
     * @param sbpc 申报批次
     * @return  大于0表示存在，等于0表示不存在
     */
    int countTableMxDataBySbymSbpc(@Param("tablename") String tablename,@Param("sbywbDm") String sbywbDm,@Param("djxh") String djxh, @Param("sbym") String sbym,@Param("sbpc") Integer sbpc);

    List<Map<String,Object>> queryScqybaList(Map<String, Object> parampMap);

    List<Map<String,Object>> queryZfqybaList(Map<String, Object> parampMap);

    /**
     * 免抵退税申报汇总表及对审情况历史查询（申报来源包含申报数和审核数）
     * @param parampMap
     * @return
     */
    List<Map<String,Object>> queryScmdthzbDsqkList(Map<String, Object> parampMap);

    /**
     * 免抵退税申报汇总表及对审情况历史查询（申报来源包含申报数）
     * @param parampMap
     * @return
     */
    List<Map<String,Object>> queryScmdthzbDsqkList4Sbhz(Map<String, Object> parampMap);

    /**
     * 免抵退税申报汇总表及对审情况历史查询（申报来源包含申报数）
     * @param parampMap
     * @return
     */
    List<Map<String,Object>> queryScmdthzbDsqkList4Dshz(Map<String, Object> parampMap);
}
