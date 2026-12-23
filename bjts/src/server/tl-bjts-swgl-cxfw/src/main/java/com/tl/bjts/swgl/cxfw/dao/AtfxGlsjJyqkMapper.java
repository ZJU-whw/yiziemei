package com.tl.bjts.swgl.cxfw.dao;

import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkBaseDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkCkxxMulZbxqDaoDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkJhxxGysZbxqDaoDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkJhxxSpOrFwZbxqDaoDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkXsxxKhZbxqDaoDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkXsxxSpZbxqDaoDTO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.*;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author : sxf
 * @description : 案头分析 经营情况 dao层
 * @date : 2025/10/28 13:45
 */
@Repository
public interface AtfxGlsjJyqkMapper {

    /**
     * 案头分析-经营情况-进货统计（年度）
     * @param dto
     * @return
     */
    List<AtfxJyqkJhtjVO> queryJhtjOfNd(AtfxJyqkBaseDTO dto);

    /**
     * 案头分析-经营情况-进货统计（季度）
     * @param dto
     * @return
     */
    List<AtfxJyqkJhtjVO> queryJhtjOfJd(AtfxJyqkBaseDTO dto);

    /**
     * 案头分析-经营情况-进货统计（年月）
     * @param dto
     * @return
     */
    List<AtfxJyqkJhtjVO> queryJhtjOfNy(AtfxJyqkBaseDTO dto);

    /**
     * 案头分析-经营情况-销售统计（年度）
     * @param dto
     * @return
     */
    List<AtfxJyqkXstjVO> queryXstjOfNd(AtfxJyqkBaseDTO dto);

    /**
     * 案头分析-经营情况-销售统计（季度）
     * @param dto
     * @return
     */
    List<AtfxJyqkXstjVO> queryXstjOfJd(AtfxJyqkBaseDTO dto);

    /**
     * 案头分析-经营情况-销售统计（年月）
     * @param dto
     * @return
     */
    List<AtfxJyqkXstjVO> queryXstjOfNy(AtfxJyqkBaseDTO dto);

    /**
     * 案头分析-经营情况-出口统计（年度）
     * @param dto
     * @return
     */
    List<AtfxJyqkCktjVO> queryCktjOfNd(AtfxJyqkBaseDTO dto);

    /**
     * 案头分析-经营情况-出口统计（季度）
     * @param dto
     * @return
     */
    List<AtfxJyqkCktjVO> queryCktjOfJd(AtfxJyqkBaseDTO dto);

    /**
     * 案头分析-经营情况-出口统计（年月）
     * @param dto
     * @return
     */
    List<AtfxJyqkCktjVO> queryCktjOfNy(AtfxJyqkBaseDTO dto);

    /**
     * 案头分析-经营情况-退税统计（年度）
     * @param dto
     * @return
     */
    List<AtfxJyqkTstjVO> queryTstjOfNd(AtfxJyqkBaseDTO dto);

    /**
     * 案头分析-经营情况-退税统计（季度）
     * @param dto
     * @return
     */
    List<AtfxJyqkTstjVO> queryTstjOfJd(AtfxJyqkBaseDTO dto);

    /**
     * 案头分析-经营情况-退税统计（年月）
     * @param dto
     * @return
     */
    List<AtfxJyqkTstjVO> queryTstjOfNy(AtfxJyqkBaseDTO dto);

    /**
     * 案头分析-经营情况-退税统计（年度）
     * @param dto
     * @return
     */
    List<AtfxJyqkShtjVO> queryShtjOfNd(AtfxJyqkBaseDTO dto);

    /**
     * 案头分析-经营情况-退税统计（季度）
     * @param dto
     * @return
     */
    List<AtfxJyqkShtjVO> queryShtjOfJd(AtfxJyqkBaseDTO dto);

    /**
     * 案头分析-经营情况-退税统计（年月）
     * @param dto
     * @return
     */
    List<AtfxJyqkShtjVO> queryShtjOfNy(AtfxJyqkBaseDTO dto);

    /**
     * 进货信息-供应商占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkJhxxGysZbxqVO> queryJhxxGysZbxqList(AtfxJyqkJhxxGysZbxqDaoDTO dto);

    /**
     * 进货信息-查询商品/服务占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkJhxxSpOrFwZbxqVO> queryJhxxSpOrFwZbxqList(AtfxJyqkJhxxSpOrFwZbxqDaoDTO dto);

    /**
     * 销售信息-查询客户占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkXsxxKhZbxqVO> queryXsxxKhZbxqList(AtfxJyqkXsxxKhZbxqDaoDTO dto);

    /**
     * 销售信息-查询商品占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkXsxxSpZbxqVO> queryXsxxSpZbxqList(AtfxJyqkXsxxSpZbxqDaoDTO dto);

    /**
     * 出口信息-查询多分类通用占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkCkxxMulZbxqVO> queryCkxxMulZbxqList(AtfxJyqkCkxxMulZbxqDaoDTO dto);

    /**
     * 出口信息-查询出口商品占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkCkxxCkspZbxqVO> queryCkxxCkspZbxqList(AtfxJyqkBaseDTO dto);

    /**
     * 出口信息-查询出口客户占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkCkxxCkkhZbxqVO> queryCkxxCkkhZbxqList(AtfxJyqkBaseDTO dto);

    /**
     * 退税信息-查询出口商品占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkTsxxCkspZbxqVO> queryTsxxCkspZbxqList(AtfxJyqkBaseDTO dto);

    /**
     * 退税信息-查询供货商占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkTsxxGhsZbxqVO> queryTsxxGhsZbxqList(AtfxJyqkBaseDTO dto);

    /**
     * 退税信息-查询货源地占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkTsxxHydZbxqVO> queryTsxxHydZbxqList(AtfxJyqkBaseDTO dto);

    /**
     * 退税信息-查询收汇国别占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkShxxShgbZbxqVO> queryShxxShgbZbxqList(AtfxJyqkBaseDTO dto);

    /**
     * 退税信息-查询收汇币种占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkShxxShbzZbxqVO> queryShxxShbzZbxqList(AtfxJyqkBaseDTO dto);



}
