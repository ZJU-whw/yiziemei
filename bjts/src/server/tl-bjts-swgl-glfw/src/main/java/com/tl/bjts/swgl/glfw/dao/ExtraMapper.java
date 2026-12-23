package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.domain.extra.TszbcsStatData;
import com.tl.bjts.swgl.glfw.model.dto.extra.TszbcsDTO;
import com.tl.bjts.swgl.glfw.model.vo.extra.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * 描述:附加功能mapper
 * 作者 likun
 * 时间 2020-06-04 14:36
 */
@Repository
public interface ExtraMapper {
    /**
     * 退税指标测算调表-查询列表
     * @param dto {年份tjnd,月份tjyf,税务机关代码swjgdm}
     * @return TszbcsListVO集合
     */
    List<TszbcsListVO> queryTszbcsList(TszbcsDTO dto);

    /**
     * 退税指标测算调表-查询列表合计
     * @param dto {年份tjnd,月份tjyf,税务机关代码swjgdm}
     * @return Map
     */
    Map queryTszbcsListSum(TszbcsDTO dto);

    /**
     * 退税指标测算调表-查询上报状态
     * @param dto {年份tjnd,月份tjyf,税务机关代码swjgdm}
     * @return
     */
    List<TszbcsSbztVO> queryTszbcsSbzt(TszbcsDTO dto);

    /**
     * 税指标测算调表-订单变动情况统计-查询
     * @param dto {年份tjnd,税务机关代码swjgdm}
     * @return
     */
    List<TszbcsTjDdbdVO> statTszbcsDdbz(TszbcsDTO dto);

    /**
     * 退税指标测算调表-退税需求情况统计-查询
     * @param dto {年份tjnd,税务机关代码swjgdm}
     * @return
     */
    List<TszbcsTjTsxqVO> statTszbcsTsxq(TszbcsDTO dto);

    /**
     * 获取退税指标测算待统计的列表数据
     * dtb_tszbcs_ddbdckxq表中jdtl_flag=0(待统计)并且非当前年月的数据
     * @param tjnd  统计年度
     * @param tjyf  统计月份
     * @param jdtjFlag  局端统计标志
     * @return
     */
    List<Map> getTszbcsDtjList(@Param("tjnd") String tjnd,@Param("tjyf") String tjyf,@Param("jdtjFlag") String jdtjFlag);

    /**
     * 退税指标算调表-根据id更新统计的数据
     * @param statData
     * @return
     */
    int updateTszbcsStatByid(TszbcsStatData statData);

    /**
     * 获取应申报清册的纳税人信息
     * @return
     */
    List<Map> getNsrYsbqcList();

    /**
     * 根据税务机关代码模糊查询税务机关集合
     * @param swjgdm 权限税务机关代码
     * @return
     */
    List<TszbcsTjSyqkVO> swjgTjlistBySwjgdm(@Param("swjgdm") String swjgdm);

    /**
     * 根据税务机关代码、统计年月查询使用户数和退税额合计
     * @param swjgdm 权限税务机关代码
     * @param tjnd 统计年度
     * @param tjyf 统计鱼粉
     * @return 使用用户、退税额合计
     */
    Map getTjSyqkSyhsTseHj(@Param("swjgdm") String swjgdm,@Param("tjnd") String tjnd,@Param("tjyf") String tjyf);

    /**
     * 根据税务机关代码、所属时期查询申报户数
     * @param swjgdm 权限税务机关代码
     * @param sssq 所属时期
     * @return 申报户数
     */
    Integer getTjSyqkSbhs(@Param("swjgdm") String swjgdm,@Param("sssq") String sssq);


}
