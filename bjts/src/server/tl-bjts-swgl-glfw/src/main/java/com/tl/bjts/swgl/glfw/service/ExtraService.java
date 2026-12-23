package com.tl.bjts.swgl.glfw.service;

import com.tl.bjts.swgl.glfw.model.dto.extra.TszbcsDTO;
import com.tl.bjts.swgl.glfw.model.vo.extra.*;

import java.util.List;
import java.util.Map;

/**
 * 描述:附加功能接口
 * 1、退税指标测算
 * 作者 likun
 * 时间 2020-06-04 14:25
 */
public interface ExtraService {

    /**
     * 退税指标测算调表-查询列表
     * @param dto
     * @return
     */
    List<TszbcsListVO> queryTszbcsList(TszbcsDTO dto);

    /**
     * 退税指标测算调表-查询列表合计栏
     * @param dto
     * @return
     */
    Map queryTszbcsListSum(TszbcsDTO dto);

    /**
     * 退税指标测算调表-查询上报状态
     * @param dto
     * @return
     */
    List<TszbcsSbztVO> queryTszbcsSbzt(TszbcsDTO dto);

    /**
     * 退税指标测算调表-统计-订单变动
     * @param dto
     * @return
     */
    List<TszbcsTjDdbdVO> statTszbcsDdbz(TszbcsDTO dto);

    /**
     * 退税指标测算调表-统计-退税需求
     * @param dto
     * @return
     */
    List<TszbcsTjTsxqVO> statTszbcsTsxq(TszbcsDTO dto);

    /**
     * 税指标测算调表-定时统计局端数据
     */
    void scheduleTszbcsStat();

    /**
     * 退税指标测算调表-统计-使用情况
     * @param dto
     * @return
     */
    List<TszbcsTjSyqkVO> statTszbcsSyqk(TszbcsDTO dto);

}
