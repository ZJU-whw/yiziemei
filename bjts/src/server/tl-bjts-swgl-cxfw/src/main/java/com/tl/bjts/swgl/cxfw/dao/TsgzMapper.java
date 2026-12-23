package com.tl.bjts.swgl.cxfw.dao;

import com.tl.bjts.swgl.cxfw.model.dto.tsgz.*;
import com.tl.bjts.swgl.cxfw.model.vo.collect.*;
import com.tl.bjts.swgl.cxfw.model.vo.tsgz.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @Author whg
 * @create 2022/12/16 10:57
 * @description：
 */
@Repository
public interface TsgzMapper {

    /**
     * 查询所有的税务机关信息
     * @return
     */
    List<CollectSwjgInfo> getAllSwjgDm();

    /**
     * 获取上级税务机关代码
     * @param swjgDm
     * @return
     */
    String getPSwjgDm(@Param("swjgDm") String swjgDm);

    /**
     * 获取税务机关所对应的地区名称
     * @param swjgDm
     * @return
     */
    String getArea(@Param("swjgDm") String swjgDm);

    /**
     * 首页：查询下属税务机关的退免税办理情况
     * @param swjgDm
     * @return
     */
    List<CollectASwInfo> collectASw(@Param("swjgDm") String swjgDm);

    /**
     * 首页：查询下属企业的退免税办理情况
     * @param swjgDm
     * @return
     */
    List<CollectAQyInfo> collectAQy(@Param("swjgDm") String swjgDm);

    /**
     * 查询即将逾期业务（税务）
     * @param swjgDm
     * @return
     */
    List<CollectSwJjyqInfo> collectBSwYw(@Param("swjgDm") String swjgDm);

    /**
     * 查询即将逾期函调（税务）
     * @param swjgDm
     * @return
     */
    List<CollectSwJjyqInfo> collectBSwHd(@Param("swjgDm") String swjgDm);

    /**
     * 查询即将逾期业务（企业）
     * @param swjgDm
     * @return
     */
    List<CollectQyJjyqYwInfo> collectBQyYw(@Param("swjgDm") String swjgDm);

    /**
     * 计算即将逾期业务剩余天数（企业）
     * @param info
     */
    void calBQyYwSyts(CollectQyJjyqYwInfo info);

    /**
     * 计算即将逾期函调剩余天数（企业）
     * @param info
     */
    void calBQyHdSyts(CollectQyJjyqHdInfo info);

    /**
     * 查询即将逾期函调（企业）
     * @param swjgDm
     * @return
     */
    List<CollectQyJjyqHdInfo> collectBQyHd(@Param("swjgDm") String swjgDm);

    /**
     * 查询（一、二类平均办理天数）
     * @param swjgDm
     * @return
     */
    CollectPjblTsInfo collectBPjblTs(@Param("swjgDm") String swjgDm);

    /**
     * 查询子屏（平均办理天数）
     * @param swjgDm
     * @return
     */
    List<CollectChPjblTsInfo> collectBZpPjblTs(@Param("swjgDm") String swjgDm);

    /**
     * 查询子屏（一、二类平均办理天数）
     * @param swjgDm
     * @return
     */
    List<CollectChPjblTsInfo> collectBZpABblTs(@Param("swjgDm") String swjgDm);

    /**
     * 不予退税
     * @param swjgDm
     * @return
     */
    @Deprecated
    BigDecimal collectDByts(@Param("swjgDm") String swjgDm);

    /**
     * 追回已退税款
     * @param swjgDm
     * @return
     */
    @Deprecated
    BigDecimal collectDZhts(@Param("swjgDm") String swjgDm);

    /**
     * 移送稽查户数
     * @param swjgDm
     * @return
     */
    Integer collectDYsjchs(@Param("swjgDm") String swjgDm);

    /**
     * 三三智检
     * @param swjgDm
     * @return
     */
    List<CollectSszjInfo> collectSszj(@Param("swjgDm") String swjgDm);

    /**
     * 数字化单证备案
     * @param swjgDm
     * @return
     */
    List<CollectDzbaInfo> collectDzba(@Param("swjgDm") String swjgDm);

    /**
     * 函调
     * @param swjgDm
     * @return
     */
    @Deprecated
    CollectDHdInfo collectDHd(@Param("swjgDm") String swjgDm);

    /**
     * 实地核查
     * @param swjgDm
     * @return
     */
    @Deprecated
    List<CollectSdhcInfo> collectSdhc(@Param("swjgDm") String swjgDm);

    /**
     * 近三年出口退免税办理趋势
     * @param swjgDm
     * @return
     */
    List<CollectAreaCktmsInfo> collectAreaCktms(@Param("swjgDm") String swjgDm);

    /**
     * 企业排名
     * @param swjgDm
     * @param qylx
     * @return
     */
    List<CollectQyPmInfo> collectChAQy(@Param("swjgDm") String swjgDm,@Param("qylx") String qylx);

    /**
     * 分地区出口情况
     * @param swjgDm
     * @return
     */
    List<CollectADqCkqkInfo> collectChADq(@Param("swjgDm") String swjgDm);

    /**
     * 分大类出口情况
     * @param swjgDm
     * @return
     */
    List<CollectADlCkqkInfo> collectChADl(@Param("swjgDm") String swjgDm);

    /**
     * 分国别出口情况
     * @param swjgDm
     * @return
     */
    List<CollectAGbCkqkInfo> collectChAGb(@Param("swjgDm") String swjgDm,
                                          @Param("dqCode") String dqCode);

    /**
     * 分口岸出口情况
     * @param swjgDm
     * @return
     */
    List<CollectAKaCkqkInfo> collectChAKa(@Param("swjgDm") String swjgDm);

    /**
     * 分监管出口情况
     * @param swjgDm
     * @return
     */
    List<CollectAJgCkqkInfo> collectChAJg(@Param("swjgDm") String swjgDm);

    /**
     * 分经济体出口情况
     * @param swjgDm
     * @return
     */
    List<CollectAJjCkqkInfo> collectChAJj(@Param("swjgDm") String swjgDm);

    /**
     * 风险应对成效（下属税局）
     * @param swjgDm
     * @return
     */
    List<CollectChDFxydSwInfo> collectFxydSw(@Param("swjgDm") String swjgDm);

    /**
     * 风险应对成效（下属企业）
     * @param swjgDm
     * @return
     */
    List<CollectChDFxydQyInfo> collectFxydQy(@Param("swjgDm") String swjgDm);

    /**
     * 移送稽查详细信息
     * @param swjgDm
     * @return
     */
    List<CollectChDYsjcInfo> collectChDYsjc(@Param("swjgDm") String swjgDm);

    /**
     * 敏感商品实时监控
     * @param swjgDm
     * @return
     */
    List<CollectChDMgspInfo> collectChDMgsp(@Param("swjgDm") String swjgDm);

    /**
     * 异常增长实时监控
     * @param swjgDm
     * @return
     */
    List<CollectChDYczzInfo> collectChDYczz(@Param("swjgDm") String swjgDm);

    /**
     * 供货企业异常变动实时监控
     * @param swjgDm
     * @return
     */
    List<CollectChDGhqyInfo> collectChDGhqy(@Param("swjgDm") String swjgDm);

    /**
     * 出口商品异常变动实时监控
     * @param swjgDm
     * @return
     */
    List<CollectChDCkspInfo> collectChDCksp(@Param("swjgDm") String swjgDm);

    /**
     * 办理特殊核准退税业务
     * @param swjgDm
     * @return
     */
    Integer collectZh1(@Param("swjgDm") String swjgDm);

    /**
     * 不相容岗位人员存在兼岗
     * @param swjgDm
     * @return
     */
    Integer collectZh2(@Param("swjgDm") String swjgDm);

    /**
     * 未按规定办理备案撤回
     * @param swjgDm
     * @return
     */
    Integer collectZh3(@Param("swjgDm") String swjgDm);

    /**
     * 未按规定时限办理退税
     * @param swjgDm
     * @return
     */
    Integer collectZh4(@Param("swjgDm") String swjgDm);

    /**
     * 未按规定期限完成分类管理评定
     * @param swjgDm
     * @return
     */
    Integer collectZh5(@Param("swjgDm") String swjgDm);

    /**
     * 未按规定期限动态调整分类管理评定
     * @param swjgDm
     * @return
     */
    Integer collectZh6_1(@Param("swjgDm") String swjgDm);

    /**
     * 未按规定期限动态调整分类管理评定
     * @param swjgDm
     * @return
     */
    Integer collectZh6_2(@Param("swjgDm") String swjgDm);

    /**
     * 违规调整被停止出口退税权企业分类管理等级
     * @param swjgDm
     * @return
     */
    Integer collectZh7(@Param("swjgDm") String swjgDm);

    /**
     * 违规调整四类出口企业管理类别
     * @param swjgDm
     * @return
     */
    Integer collectZh8(@Param("swjgDm") String swjgDm);

    /**
     * 两次发生违法行为未调整使用免税政策
     * @param swjgDm
     * @return
     */
    Integer collectZh9(@Param("swjgDm") String swjgDm);

    /**
     * 存在异常供货企业的出口企业24个月出口使用免税
     * @param swjgDm
     * @return
     */
    Integer collectZh10(@Param("swjgDm") String swjgDm);

    /**
     * 未按规定对首次申报退（免）税开展实地核查
     * @param swjgDm
     * @return
     */
    List<Integer> collectSb1(@Param("swjgDm") String swjgDm);

    /**
     * 实地核查少于2人或复函实地核查后未制作工作底稿
     * @param swjgDm
     * @return
     */
    Integer collectSb2(@Param("swjgDm") String swjgDm);

    /**
     * 未按规定对先退税后核销业务开展实地核查
     * @param swjgDm
     * @return
     */
    Integer collectSb3(@Param("swjgDm") String swjgDm);

    /**
     * 未按规定对超期申报进料加工核销进行处罚
     * @param swjgDm
     * @return
     */
    Integer collectSb4(@Param("swjgDm") String swjgDm);

    /**
     * 未按规定对四类出口企业申报的出口退（免）税发函调查
     * @param swjgDm
     * @return
     */
    Integer collectHd1(@Param("swjgDm") String swjgDm);

    /**
     * 未按规定对不予退税函件追溯发函
     * @param swjgDm
     * @return
     */
    Integer collectHd2(@Param("swjgDm") String swjgDm);

    /**
     * 未按规定对非本地区管辖的函件重新发函
     * @param swjgDm
     * @return
     */
    Integer collectHd3(@Param("swjgDm") String swjgDm);

    /**
     * 未在规定期限内复函
     * @param swjgDm
     * @return
     */
    Integer collectHd4(@Param("swjgDm") String swjgDm);

    /**
     * 违规对正在接受纳税评估、稽查的供货企业按“正常业务”复函
     * @param swjgDm
     * @return
     */
    Integer collectHd5(@Param("swjgDm") String swjgDm);

    /**
     * 未核查供货企业发票为虚开或伪造，违规按“正常业务”类型复函
     * @param swjgDm
     * @return
     */
    Integer collectHd6(@Param("swjgDm") String swjgDm);

    /**
     * 无合理理由再次复函改变原复函类型
     * @param swjgDm
     * @return
     */
    Integer collectHd7(@Param("swjgDm") String swjgDm);

    /**
     * 违规对未收到复函的业务提前办理退（免）税
     * @param swjgDm
     * @return
     */
    Integer collectHd8(@Param("swjgDm") String swjgDm);

    /**
     * 未按规定处理“存在不予退（免）税的情形”、“暂缓办理退（免）税”的复函
     * @param swjgDm
     * @return
     */
    Integer collectHd9(@Param("swjgDm") String swjgDm);

    /**
     * 未按规定对停权出口企业录入停止退税标志
     * @param swjgDm
     * @return
     */
    Integer collectFx1(@Param("swjgDm") String swjgDm);

    /**
     * 稽查立案后未进行暂缓或暂扣税款处理
     * @param swjgDm
     * @return
     */
    Integer collectFx2(@Param("swjgDm") String swjgDm);

    /**
     * 收到异常抵扣凭证未按照规定处理
     * @param swjgDm
     * @return
     */
    Integer collectFx3(@Param("swjgDm") String swjgDm);

    /**
     * 不应撤回而撤回存在不予退税情形的出口退（免）税申报
     * @param swjgDm
     * @return
     */
    Integer collectFx4(@Param("swjgDm") String swjgDm);

    /**
     * 未按规定结清出口退（免）税款
     * @param swjgDm
     * @return
     */
    List<Integer> collectFx5(@Param("swjgDm") String swjgDm);

    /**
     * 小规模期间出口货物已办理退税
     * @param swjgDm
     * @return
     */
    Integer collectFx6(@Param("swjgDm") String swjgDm);

    //1.查询外综服信息
    List<CollectFQyInfo> collectFWzfQy(@Param("swjgDm") String swjgDm);
    //2.跨境电商（9610）
    List<CollectFQyInfo> collectFKjd6sQy(@Param("swjgDm") String swjgDm);
    //3.跨境电商（9710）
    List<CollectFQyInfo> collectFKjd7sQy(@Param("swjgDm") String swjgDm);
    //4.跨境电商（9810）
    List<CollectFQyInfo> collectFKjd8sQy(@Param("swjgDm") String swjgDm, @Param("isSdqy") boolean isSdqy);
    //5.服务贸易
    List<CollectFQyInfo> collectFFwmyQy(@Param("swjgDm") String swjgDm);
    //6.离境退税
    List<CollectFQyInfo> collectFLjtsQy(@Param("swjgDm") String swjgDm);
    //7.国产设备
    List<CollectFQyInfo> collectFGcsbQy(@Param("swjgDm") String swjgDm);
    //8.水电气退税
    List<CollectFQyInfo> collectFSdqQy(@Param("swjgDm") String swjgDm);
    //9.市场采购（免税）
    List<CollectFQyInfo> collectFSccgQy(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);
    //10.二手车出口
    List<CollectFQyInfo> collectFEscQy(@Param("swjgDm") String swjgDm);
    //11.新能源汽车
    List<CollectFQyInfo> collectFXnyQy(@Param("swjgDm") String swjgDm);
    //12.锂电子蓄电池
    List<CollectFQyInfo> collectFLdzQy(@Param("swjgDm") String swjgDm);
    //13.太阳能电池
    List<CollectFQyInfo> collectFTynQy(@Param("swjgDm") String swjgDm);
    //14.启运港退税
    List<CollectFQyInfo> collectFQygQy(@Param("swjgDm") String swjgDm);

    //1.查询外综服信息
    List<CollectFSwInfo> collectFWzfSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag);
    //2.跨境电商（9610）
    List<CollectFSwInfo> collectFKjd6sSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag);
    //3.跨境电商（9710）
    List<CollectFSwInfo> collectFKjd7sSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag);
    //4.跨境电商（9810）
    List<CollectFSwInfo> collectFKjd8sSw(@Param("swjgDm") String swjgDm, @Param("cityFlag") Boolean cityFlag, @Param("isSdqy") boolean isSdqy);
    //5.服务贸易
    List<CollectFSwInfo> collectFFwmySw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag);
    //6.离境退税
    List<CollectFSwInfo> collectFLjtsSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag);
    //7.国产设备
    List<CollectFSwInfo> collectFGcsbSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag);
    //8.水电气退税
    List<CollectFSwInfo> collectFSdqSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag);
    //9.市场采购（免税）
    List<CollectFSwInfo> collectFSccgSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag);
    //10.二手车出口
    List<CollectFSwInfo> collectFEscSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag);
    //11.新能源汽车
    List<CollectFSwInfo> collectFXnySw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag);
    //12.锂电子蓄电池
    List<CollectFSwInfo> collectFLdzSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag);
    //13.太阳能电池
    List<CollectFSwInfo> collectFTynSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag);
    //14.启运港退税
    List<CollectFSwInfo> collectFQygSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag);

    /**
     * 查询首页内控情况
     * @param swjgDm
     * @return
     */
    List<TsgzFirstEVO> queryNk(@Param("swjgDm") String swjgDm,@Param("dataDate")String dataDate);

    /**
     * 查询子屏内控情况
     * @param swjgDm
     * @return
     */
    List<TsgzSecEVO> querySecNk(@Param("swjgDm") String swjgDm,@Param("dataDate")String dataDate);

    /**
     * 查询子屏-内控管理明细信息
     * @param dto
     * @return
     */
    List<TsgzSecEMxVO> querySecNkMx(TsgzSecEMxDTO dto);

    /**
     * 查询内控指标树结构，并统计事前已完成和未完成数量
     * @param dto
     * @return
     */
    List<TsgzSecETreeInfo> nkZbSqTree(TsgzSecondETreeDTO dto);

    /**
     * 查询内控指标树结构，并统计事中总数量
     * @param dto
     * @return
     */
    List<TsgzSecETreeInfo> nkZbSzTree(TsgzSecondETreeDTO dto);

    /**
     * 查询内控指标树结构，并统计事后已完成和未完成数量
     * @param dto
     * @return
     */
    List<TsgzSecETreeInfo> nkZbShTree(TsgzSecondETreeDTO dto);

    /**
     * 查询子屏-内控风险处理明细信息
     * @return
     */
    List<TsgzSecEClMxVO> secondEClMx(TsgzSecEClMxDTO dto);

    /**
     *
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
     * 补税
     * @param swjgDm
     * @return
     */
    BigDecimal collectDBjse(@Param("swjgDm") String swjgDm);

    BigDecimal collectDBjseByRq(@Param("swjgDm") String swjgDm, @Param("dataDate") Date dataDate);

    /**
     * 函调
     * @param swjgDm
     * @param lastDay
     * @return
     */
    CollectDHdInfo collectDHdV2(@Param("swjgDm") String swjgDm, @Param("lastDay") Date lastDay);

    List<CollectSdhcInfo> collectSdhc2(@Param("swjgDm") String swjgDm, @Param("lastDay") Date lastDay);

    /**
     * 子屏-当年分地区出口退（免）税办理情况
     * @param swjgDm
     * @return
     */
    List<CollectASwInfo> collectChATsblqkSw(String swjgDm);

    /**
     * 新办类企业平均办理
     * @param swjgDm
     * @return
     */
    List<CollectChPjblTsInfo> collectXblblTs(String swjgDm);

    BigDecimal collectCkeBySwjg(@Param("swjgDm") String swjgDm, @Param("dataDate") Date dataDate);

    List<TsgzSecFKjdsVO> collectKjds9180Sw(@Param("swjgDm") String swjgDm, @Param("dataDate") Date dataDate, @Param("cityFlag") Boolean cityFlag);

    List<TsgzSecFKjdsVO> collectKjds9180Qy(@Param("swjgDm") String swjgDm, @Param("dataDate") Date lastDay);

    /**
     * 市场采购
     * @param swjgDm
     * @param dataDate
     * @return
     */
    List<CollectFSwInfo> collectFSccgSwV2(@Param("swjgDm") String swjgDm,@Param("dataDate") Date dataDate);

    List<TaxRefundRankVO> selectTaxRefundRank(@Param("qxdm") String qxdm, @Param("jsmode") String jsmode);
}
