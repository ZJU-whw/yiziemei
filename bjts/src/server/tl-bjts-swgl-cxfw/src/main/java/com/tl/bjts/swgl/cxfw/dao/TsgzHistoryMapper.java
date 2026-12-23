package com.tl.bjts.swgl.cxfw.dao;

import com.tl.bjts.swgl.cxfw.model.vo.collect.*;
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
public interface TsgzHistoryMapper {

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
    List<CollectASwInfo> collectASw(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 首页：查询下属企业的退免税办理情况
     * @param swjgDm
     * @return
     */
    List<CollectAQyInfo> collectAQy(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 查询（一、二类平均办理天数）
     * @param swjgDm
     * @return
     */
    CollectPjblTsInfo collectBPjblTs(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 查询子屏（平均办理天数）
     * @param swjgDm
     * @return
     */
    List<CollectChPjblTsInfo> collectBZpPjblTs(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 查询子屏（一、二类平均办理天数）
     * @param swjgDm
     * @return
     */
    List<CollectChPjblTsInfo> collectBZpABblTs(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 不予退税
     * @param swjgDm
     * @return
     */
    @Deprecated
    BigDecimal collectDByts(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 追回已退税款
     * @param swjgDm
     * @return
     */
    @Deprecated
    BigDecimal collectDZhts(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 移送稽查户数
     * @param swjgDm
     * @return
     */
    Integer collectDYsjchs(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 三三智检
     * @param swjgDm
     * @return
     */
    List<CollectSszjInfo> collectSszj(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 数字化单证备案
     * @param swjgDm
     * @return
     */
    List<CollectDzbaInfo> collectDzba(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 函调
     * @param swjgDm
     * @return
     */
    @Deprecated
    CollectDHdInfo collectDHd(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 实地核查
     * @param swjgDm
     * @return
     */
    @Deprecated
    List<CollectSdhcInfo> collectSdhc(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 近三年出口退免税办理趋势
     * @param swjgDm
     * @return
     */
    List<CollectAreaCktmsInfo> collectAreaCktms(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 企业排名
     * @param swjgDm
     * @param qylx
     * @return
     */
    List<CollectQyPmInfo> collectChAQy(@Param("swjgDm") String swjgDm,@Param("qylx") String qylx, @Param("dataDate")Date dataDate);

    /**
     * 分地区出口情况
     * @param swjgDm
     * @return
     */
    List<CollectADqCkqkInfo> collectChADq(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 分大类出口情况
     * @param swjgDm
     * @return
     */
    List<CollectADlCkqkInfo> collectChADl(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 分国别出口情况
     * @param swjgDm
     * @return
     */
    List<CollectAGbCkqkInfo> collectChAGb(@Param("swjgDm") String swjgDm,
                                          @Param("dqCode") String dqCode, @Param("dataDate")Date dataDate);

    /**
     * 分口岸出口情况
     * @param swjgDm
     * @return
     */
    List<CollectAKaCkqkInfo> collectChAKa(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 分监管出口情况
     * @param swjgDm
     * @return
     */
    List<CollectAJgCkqkInfo> collectChAJg(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 分经济体出口情况
     * @param swjgDm
     * @return
     */
    List<CollectAJjCkqkInfo> collectChAJj(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 风险应对成效（下属税局）
     * @param swjgDm
     * @return
     */
    List<CollectChDFxydSwInfo> collectFxydSw(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 风险应对成效（下属企业）
     * @param swjgDm
     * @return
     */
    List<CollectChDFxydQyInfo> collectFxydQy(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 移送稽查详细信息
     * @param swjgDm
     * @return
     */
    List<CollectChDYsjcInfo> collectChDYsjc(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 敏感商品实时监控
     * @param swjgDm
     * @return
     */
    List<CollectChDMgspInfo> collectChDMgsp(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 异常增长实时监控
     * @param swjgDm
     * @return
     */
    List<CollectChDYczzInfo> collectChDYczz(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 供货企业异常变动实时监控
     * @param swjgDm
     * @return
     */
    List<CollectChDGhqyInfo> collectChDGhqy(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    /**
     * 出口商品异常变动实时监控
     * @param swjgDm
     * @return
     */
    List<CollectChDCkspInfo> collectChDCksp(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    //1.查询外综服信息
    List<CollectFQyInfo> collectFWzfQy(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);
    //2.跨境电商（9610）
    List<CollectFQyInfo> collectFKjd6sQy(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);
    //3.跨境电商（9710）
    List<CollectFQyInfo> collectFKjd7sQy(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);
    //4.跨境电商（9810）
    List<CollectFQyInfo> collectFKjd8sQy(@Param("swjgDm") String swjgDm, @Param("dataDate") Date dataDate, @Param("isSdqy") boolean isSdqy);
    //5.服务贸易
    List<CollectFQyInfo> collectFFwmyQy(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);
    //6.离境退税
    List<CollectFQyInfo> collectFLjtsQy(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);
    //7.国产设备
    List<CollectFQyInfo> collectFGcsbQy(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);
    //8.水电气退税
    List<CollectFQyInfo> collectFSdqQy(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);
    //9.市场采购（免税）
    List<CollectFQyInfo> collectFSccgQy(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);
    //10.二手车出口
    List<CollectFQyInfo> collectFEscQy(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);
    //11.新能源汽车
    List<CollectFQyInfo> collectFXnyQy(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);
    //12.锂电子蓄电池
    List<CollectFQyInfo> collectFLdzQy(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);
    //13.太阳能电池
    List<CollectFQyInfo> collectFTynQy(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);
    //14.启运港退税
    List<CollectFQyInfo> collectFQygQy(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    //1.查询外综服信息
    List<CollectFSwInfo> collectFWzfSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag, @Param("dataDate")Date dataDate);
    //2.跨境电商（9610）
    List<CollectFSwInfo> collectFKjd6sSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag, @Param("dataDate")Date dataDate);
    //3.跨境电商（9710）
    List<CollectFSwInfo> collectFKjd7sSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag, @Param("dataDate")Date dataDate);
    //4.跨境电商（9810）
    List<CollectFSwInfo> collectFKjd8sSw(@Param("swjgDm") String swjgDm, @Param("cityFlag") Boolean cityFlag, @Param("dataDate") Date dataDate, @Param("isSdqy") boolean isSdqy);
    //5.服务贸易
    List<CollectFSwInfo> collectFFwmySw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag, @Param("dataDate")Date dataDate);
    //6.离境退税
    List<CollectFSwInfo> collectFLjtsSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag, @Param("dataDate")Date dataDate);
    //7.国产设备
    List<CollectFSwInfo> collectFGcsbSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag, @Param("dataDate")Date dataDate);
    //8.水电气退税
    List<CollectFSwInfo> collectFSdqSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag, @Param("dataDate")Date dataDate);
    //9.市场采购（免税）
    List<CollectFSwInfo> collectFSccgSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag, @Param("dataDate")Date dataDate);
    //10.二手车出口
    List<CollectFSwInfo> collectFEscSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag, @Param("dataDate")Date dataDate);
    //11.新能源汽车
    List<CollectFSwInfo> collectFXnySw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag, @Param("dataDate")Date dataDate);
    //12.锂电子蓄电池
    List<CollectFSwInfo> collectFLdzSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag, @Param("dataDate")Date dataDate);
    //13.太阳能电池
    List<CollectFSwInfo> collectFTynSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag, @Param("dataDate")Date dataDate);
    //14.启运港退税
    List<CollectFSwInfo> collectFQygSw(@Param("swjgDm") String swjgDm,@Param("cityFlag") Boolean cityFlag, @Param("dataDate")Date dataDate);

    //出口退（免）税办理情况
    List<CollectASwInfo> collectChATsblqkSw(@Param("swjgDm") String swjgDm, @Param("dataDate")Date dataDate);

    //新办类历史
    List<CollectChPjblTsInfo> collectXblblTs(@Param("swjgDm") String swjgDm, @Param("dataDate") Date dataDate);
}
