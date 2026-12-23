package com.tl.bjts.swgl.cxfw.service;

import com.tl.bjts.swgl.cxfw.model.domain.SysUser;
import com.tl.bjts.swgl.cxfw.model.dto.UuidDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxBaseQycxListDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxQyjbxxMetaQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxTzAddDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxTzListDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxTzShDTO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxBaseCzryListVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxBaseQycxListVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxBgjlBaseVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxGdxxVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxJclaVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxMetaVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxSyglVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxXzcfVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxTzListVO;

import java.util.List;

/**
 * @author : sxf
 * @description : 案头分析 接口
 * @date : 2025/10/28 13:37
 */
public interface IAtfxGlsjBaseService {

    /**
     * 查询案头分析台账数据
     * @param dto
     * @return
     */
    List<AtfxTzListVO> atfxTzList(AtfxTzListDTO dto);

    /**
     * 案头分析新增申请
     * @param dto
     * @param user
     */
    void atfxTzAdd(AtfxTzAddDTO dto, SysUser user);

    /**
     * 台账申请数据审批
     * @param dto
     * @param user
     */
    void tzSh(AtfxTzShDTO dto, SysUser user);

    /**
     * 查询企业信息
     * @param dto
     * @return
     */
    List<AtfxBaseQycxListVO> queryBaseQycxList(AtfxBaseQycxListDTO dto);

    /**
     * 根据税务机关代码查询税务机关的管理用户
     * @param czrySwjgDm
     * @param czryDm
     * @return
     */
    List<AtfxBaseCzryListVO> queryBaseCzryList(String czrySwjgDm, String czryDm);

    /**
     * 案头分析基本信息查询
     * @param dto
     * @return
     */
    AtfxQyjbxxMetaVO qyjbxxMeta(AtfxQyjbxxMetaQueryDTO dto);

    /**
     * 案头分析-企业基本信息-股东信息查询
     * @param dto
     * @return
     */
    List<AtfxQyjbxxGdxxVO> queryQyjbxxGdxxList(UuidDTO dto);

    /**
     * 案头分析-企业基本信息-变更记录查询
     * @param dto
     * @return
     */
    List<AtfxQyjbxxBgjlBaseVO> queryQyjbxxBgjlList(UuidDTO dto);

    /**
     * 案头分析-企业基本信息-三员关联查询
     * @param dto
     * @return
     */
    List<AtfxQyjbxxSyglVO> queryQyjbxxSyglList(UuidDTO dto);

    /**
     * 案头分析-企业基本信息-稽查立案查询
     * @param dto
     * @return
     */
    List<AtfxQyjbxxJclaVO> queryQyjbxxJclaList(UuidDTO dto);

    /**
     * 案头分析-企业基本信息-行政处罚查询
     * @param dto
     * @return
     */
    List<AtfxQyjbxxXzcfVO> queryQyjbxxXzcfList(UuidDTO dto);


    /**
     * 结束流程，放发通知
     * @param dto
     * @param user
     */
    void tzJs(UuidDTO dto, SysUser user);
}
