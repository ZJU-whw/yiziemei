package com.tl.bjts.swgl.cxfw.service;

import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkCkxxMulZbxqDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkCkxxZbDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkGyxxQueryReqDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkJhxxGysZbxqDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkJhxxSpOrFwZbxqDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkXqBaseDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkXqBaseListDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkXsxxKhZbxqDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkXsxxSpZbxqDTO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxJyqkCkxxCkkhZbxqVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxJyqkCkxxCkspZbxqVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxJyqkCkxxMulZbxqVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxJyqkGyxxQueryResVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxJyqkJhxxGysZbxqVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxJyqkJhxxSpOrFwZbxqVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxJyqkShxxShbzZbxqVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxJyqkShxxShgbZbxqVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxJyqkTsxxCkspZbxqVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxJyqkTsxxGhsZbxqVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxJyqkTsxxHydZbxqVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxJyqkXsxxKhZbxqVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxJyqkXsxxSpZbxqVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxJyqkZbTypeBaseVO;

import java.util.List;

/**
 * @author : sxf
 * @description : 案头分析-经营情况 接口
 * @date : 2025/10/31 11:00
 */
public interface IAtfxGlsjJyqkService {

    /**
     * 案头分析-经营情况-概要信息查询
     * @param dto
     * @return
     */
    List<AtfxJyqkGyxxQueryResVO> qureyJyqkGyxx(AtfxJyqkGyxxQueryReqDTO dto);

    /**
     * 案头分析-经营情况-进货信息-详情占比内容
     * @param dto
     * @return
     */
    List<AtfxJyqkZbTypeBaseVO> jhxxZb(AtfxJyqkXqBaseDTO dto);

    /**
     * 案头分析-经营情况-供应商占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkJhxxGysZbxqVO> jhxxGysZbxq(AtfxJyqkJhxxGysZbxqDTO dto);

    /**
     * 案头分析-经营情况-查询商品/服务占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkJhxxSpOrFwZbxqVO> jhxxSpOrFwZbxq(AtfxJyqkJhxxSpOrFwZbxqDTO dto);

    /**
     * 案头分析-经营情况-销售信息-详情占比内容
     * @param dto
     * @return
     */
    List<AtfxJyqkZbTypeBaseVO> xsxxZb(AtfxJyqkXqBaseDTO dto);

    /**
     * 案头分析-经营情况-销售信息-客户占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkXsxxKhZbxqVO> xsxxKhZbxq(AtfxJyqkXsxxKhZbxqDTO dto);

    /**
     * 案头分析-经营情况-销售信息-查询商品占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkXsxxSpZbxqVO> xsxxSpZbxq(AtfxJyqkXsxxSpZbxqDTO dto);

    /**
     * 案头分析-经营情况-出口信息-详情占比内容
     * @param dto
     * @return
     */
    List<AtfxJyqkZbTypeBaseVO> ckxxZb(AtfxJyqkCkxxZbDTO dto);

    /**
     * 案头分析-经营情况-出口信息-查询多分类通用占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkCkxxMulZbxqVO> ckxxMulZbxq(AtfxJyqkCkxxMulZbxqDTO dto);

    /**
     * 案头分析-经营情况-出口信息-查询出口商品占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkCkxxCkspZbxqVO> ckxxCkspZbxq(AtfxJyqkXqBaseListDTO dto);

    /**
     * 案头分析-经营情况-出口信息-查询出口客户占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkCkxxCkkhZbxqVO> ckxxCkkhZbxq(AtfxJyqkXqBaseListDTO dto);

    /**
     * 案头分析-经营情况-退税信息-详情占比内容
     * @param dto
     * @return
     */
    List<AtfxJyqkZbTypeBaseVO> tsxxZb(AtfxJyqkXqBaseDTO dto);

    /**
     * 案头分析-经营情况-出口信息-查询按出口商品占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkTsxxCkspZbxqVO> tsxxCkspZbxq(AtfxJyqkXqBaseListDTO dto);

    /**
     * 案头分析-经营情况-退税信息-查询按供货商占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkTsxxGhsZbxqVO> tsxxGhsZbxq(AtfxJyqkXqBaseListDTO dto);

    /**
     * 案头分析-经营情况-退税信息-查询按货源地占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkTsxxHydZbxqVO> tsxxHydZbxq(AtfxJyqkXqBaseListDTO dto);

    /**
     * 案头分析-经营情况-收汇信息-详情占比内容
     * @param dto
     * @return
     */
    List<AtfxJyqkZbTypeBaseVO> shxxZb(AtfxJyqkXqBaseDTO dto);

    /**
     * 案头分析-经营情况-收汇信息-查询按收汇国别占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkShxxShgbZbxqVO> shxxShgbZbxq(AtfxJyqkXqBaseListDTO dto);

    /**
     * 案头分析-经营情况-收汇信息-查询按收汇币种占比详情
     * @param dto
     * @return
     */
    List<AtfxJyqkShxxShbzZbxqVO> shxxShbzZbxq(AtfxJyqkXqBaseListDTO dto);

}
