package com.tl.bjts.swgl.cxfw.controller;

import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.domain.SysUser;
import com.tl.bjts.swgl.cxfw.model.dto.UuidDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxBaseQycxListDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkCkxxMulZbxqDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkCkxxZbDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkGyxxQueryReqDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkJhxxGysZbxqDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkJhxxSpOrFwZbxqDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkXqBaseDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkXqBaseListDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkXsxxKhZbxqDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxJyqkXsxxSpZbxqDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxQyjbxxMetaQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxTzAddDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxTzListDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxTzShDTO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.*;
import com.tl.bjts.swgl.cxfw.service.IAtfxGlsjBaseService;
import com.tl.bjts.swgl.cxfw.service.IAtfxGlsjJyqkService;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import com.tl.bjts.swgl.cxfw.utils.PerConst;
import com.tl.bjts.swgl.cxfw.utils.TlBeanUtils;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.utils.TlDateUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.List;

/**
 * @author : sxf
 * @description : 案头分析控制器
 * @date : 2025/10/28 10:58
 */
@RequestMapping("/atfx")
@RestController
public class AtfxGlsjController extends TLBaseController {

    @Autowired
    private CommonService commonService;
    @Autowired
    private IAtfxGlsjBaseService atfxGlsjBaseService;
    @Autowired
    private IAtfxGlsjJyqkService atfxGlsjJyqkService;


    /**
     * 台账列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/tz/list")
    public SimpleResult tzList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxTzListDTO dto = getAndCheckParam(request.getInputStream(), AtfxTzListDTO.class);
        dto.setCzrySwjgDm(commonService.getCurrentUser().getSwjgDm());
        List<AtfxTzListVO> list = atfxGlsjBaseService.atfxTzList(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }


    /**
     * 台账新增
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/tz/add")
    public SimpleResult tzAdd(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxTzAddDTO dto = getAndCheckParam(request.getInputStream(), AtfxTzAddDTO.class);
        SysUser user = commonService.getCurrentUser();
        atfxGlsjBaseService.atfxTzAdd(dto, user);
        return result;
    }


    /**
     * 台账审批
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/tz/sh")
    @RequiresPermissions(PerConst.F_ATFXTZ_SP)
    public SimpleResult tzSh(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxTzShDTO dto = getAndCheckParam(request.getInputStream(), AtfxTzShDTO.class);
        SysUser user = commonService.getCurrentUser();
        atfxGlsjBaseService.tzSh(dto, user);
        return result;
    }

    /**
     * 台账流程结束
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/tz/js")
    public SimpleResult tzJs(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        UuidDTO dto = getParam(request.getInputStream(), UuidDTO.class);
        SysUser user = commonService.getCurrentUser();
        atfxGlsjBaseService.tzJs(dto, user);
        return result;
    }


    /**
     * 查询企业信息
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/base/qycxList")
    public SimpleResult baseQycxList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxBaseQycxListDTO dto = getAndCheckParam(request.getInputStream(), AtfxBaseQycxListDTO.class);
        dto.setSwjgdm(commonService.getCurrentUser().getSwjgDm());
        dto.setQxdm(TlUtils.getPreSwjgdm(dto.getSwjgdm()));
        PageInfo pageInfo = dealPageInfo(atfxGlsjBaseService.queryBaseQycxList(dto));
        result.setData(pageInfo);
        return result;
    }


    /**
     * 查询操作人员信息
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/base/czryList")
    public SimpleResult baseCzryList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        SysUser currentUser = commonService.getCurrentUser();
        List<AtfxBaseCzryListVO> list = atfxGlsjBaseService.queryBaseCzryList(currentUser.getSwjgDm(),currentUser.getCzryDm());
        result.setData(list);
        return result;
    }


    /**
     * 查询企业基础信息-主信息
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/qyjbxx/meta")
    public SimpleResult qyjbxxMeta(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxQyjbxxMetaQueryDTO dto = getAndCheckParam(request.getInputStream(), AtfxQyjbxxMetaQueryDTO.class);
        SysUser user = commonService.getCurrentUser();
        dto.setCzrySwjgDm(user.getSwjgDm());
        dto.setCzryDm(user.getCzryDm());
        AtfxQyjbxxMetaVO metaVo = atfxGlsjBaseService.qyjbxxMeta(dto);
        result.setData(transferDictCode(metaVo));
        return result;
    }

    /**
     * 查询企业基础信息-股东信息
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/qyjbxx/gdxx")
    public SimpleResult qyjbxxGdxx(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        UuidDTO dto = getAndCheckParam(request.getInputStream(), UuidDTO.class);
        SysUser user = commonService.getCurrentUser();
        dto.setCzrySwjgDm(user.getSwjgDm());
        dto.setCzryDm(user.getCzryDm());
        List<AtfxQyjbxxGdxxVO> list = atfxGlsjBaseService.queryQyjbxxGdxxList(dto);
        result.setData(list);
        return result;
    }

    /**
     * 查询企业基础信息-变更信息
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/qyjbxx/bgxx")
    public SimpleResult qyjbxxBgxx(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        UuidDTO dto = getAndCheckParam(request.getInputStream(), UuidDTO.class);
        SysUser user = commonService.getCurrentUser();
        dto.setCzrySwjgDm(user.getSwjgDm());
        dto.setCzryDm(user.getCzryDm());
        List<AtfxQyjbxxBgjlBaseVO> list = atfxGlsjBaseService.queryQyjbxxBgjlList(dto);
        result.setData(list);
        return result;
    }

    /**
     * 查询企业基础信息-三员关联
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/qyjbxx/sygl")
    public SimpleResult qyjbxxSygl(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        UuidDTO dto = getAndCheckParam(request.getInputStream(), UuidDTO.class);
        SysUser user = commonService.getCurrentUser();
        dto.setCzrySwjgDm(user.getSwjgDm());
        dto.setCzryDm(user.getCzryDm());
        List<AtfxQyjbxxSyglVO> list = atfxGlsjBaseService.queryQyjbxxSyglList(dto);
        result.setData(list);
        return result;
    }

    /**
     * 查询企业基础信息-稽查立案
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/qyjbxx/jcla")
    public SimpleResult qyjbxxJcla(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        UuidDTO dto = getAndCheckParam(request.getInputStream(), UuidDTO.class);
        SysUser user = commonService.getCurrentUser();
        dto.setCzrySwjgDm(user.getSwjgDm());
        dto.setCzryDm(user.getCzryDm());
        List<AtfxQyjbxxJclaVO> list = atfxGlsjBaseService.queryQyjbxxJclaList(dto);
        result.setData(list);
        return result;
    }

    /**
     * 查询企业基础信息-行政处罚
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/qyjbxx/xzcf")
    public SimpleResult qyjbxxXzcf(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        UuidDTO dto = getAndCheckParam(request.getInputStream(), UuidDTO.class);
        SysUser user = commonService.getCurrentUser();
        dto.setCzrySwjgDm(user.getSwjgDm());
        dto.setCzryDm(user.getCzryDm());
        List<AtfxQyjbxxXzcfVO> list = atfxGlsjBaseService.queryQyjbxxXzcfList(dto);
        result.setData(list);
        return result;
    }

    /**
     * 查询企业经营情况-概要信息
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/jyqk/gyxx")
    public SimpleResult jyqkGyxx(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxJyqkGyxxQueryReqDTO dto = getAndCheckParam(request.getInputStream(), AtfxJyqkGyxxQueryReqDTO.class);
        SysUser user = commonService.getCurrentUser();
        dto.setCzrySwjgDm(user.getSwjgDm());
        dto.setCzryDm(user.getCzryDm());
        List<AtfxJyqkGyxxQueryResVO> list = atfxGlsjJyqkService.qureyJyqkGyxx(dto);
        result.setData(list);
        return result;
    }

    /**
     * 查询企业经营情况-进货信息-查询分类占比
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/jyqk/jhxx/zb")
    public SimpleResult jhxxZb(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxJyqkXqBaseDTO dto = getAndCheckParam(request.getInputStream(), AtfxJyqkXqBaseDTO.class);
        SysUser user = commonService.getCurrentUser();
        dto.setCzrySwjgDm(user.getSwjgDm());
        dto.setCzryDm(user.getCzryDm());
        List<AtfxJyqkZbTypeBaseVO> list = atfxGlsjJyqkService.jhxxZb(dto);
        result.setData(list);
        return result;
    }

    /**
     * 查询企业经营情况-进货信息-查询供应商占比详情
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/jyqk/jhxx/gysZbxq")
    public SimpleResult jhxxGysZbxq(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxJyqkJhxxGysZbxqDTO dto = getAndCheckParam(request.getInputStream(), AtfxJyqkJhxxGysZbxqDTO.class);
        SysUser user = commonService.getCurrentUser();
        UuidDTO uuidDto = new UuidDTO();
        dto.setUuidDto(uuidDto);
        uuidDto.setUuid(dto.getUuid());
        uuidDto.setCzrySwjgDm(user.getSwjgDm());
        uuidDto.setCzryDm(user.getCzryDm());
        List<AtfxJyqkJhxxGysZbxqVO> list = atfxGlsjJyqkService.jhxxGysZbxq(dto);
        result.setData(dealPageInfo(list));
        return result;
    }

    /**
     * 查询企业经营情况-进货信息-查询商品/服务占比详情
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/jyqk/jhxx/spOrFwZbxq")
    public SimpleResult jhxxSpOrFwZbxq(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxJyqkJhxxSpOrFwZbxqDTO dto = getAndCheckParam(request.getInputStream(), AtfxJyqkJhxxSpOrFwZbxqDTO.class);
        SysUser user = commonService.getCurrentUser();
        UuidDTO uuidDto = new UuidDTO();
        dto.setUuidDto(uuidDto);
        uuidDto.setUuid(dto.getUuid());
        uuidDto.setCzrySwjgDm(user.getSwjgDm());
        uuidDto.setCzryDm(user.getCzryDm());
        List<AtfxJyqkJhxxSpOrFwZbxqVO> list = atfxGlsjJyqkService.jhxxSpOrFwZbxq(dto);
        result.setData(dealPageInfo(list));
        return result;
    }

    /**
     * 查询企业经营情况-销售信息-查询分类占比
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/jyqk/xsxx/zb")
    public SimpleResult xsxxZb(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxJyqkXqBaseDTO dto = getAndCheckParam(request.getInputStream(), AtfxJyqkXqBaseDTO.class);
        SysUser user = commonService.getCurrentUser();
        dto.setCzrySwjgDm(user.getSwjgDm());
        dto.setCzryDm(user.getCzryDm());
        List<AtfxJyqkZbTypeBaseVO> list = atfxGlsjJyqkService.xsxxZb(dto);
        result.setData(list);
        return result;
    }

    /**
     * 查询企业经营情况-销售信息-查询客户占比详情
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/jyqk/xsxx/khZbxq")
    public SimpleResult xsxxKhZbxq(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxJyqkXsxxKhZbxqDTO dto = getAndCheckParam(request.getInputStream(), AtfxJyqkXsxxKhZbxqDTO.class);
        SysUser user = commonService.getCurrentUser();
        UuidDTO uuidDto = new UuidDTO();
        dto.setUuidDto(uuidDto);
        uuidDto.setUuid(dto.getUuid());
        uuidDto.setCzrySwjgDm(user.getSwjgDm());
        uuidDto.setCzryDm(user.getCzryDm());
        List<AtfxJyqkXsxxKhZbxqVO> list = atfxGlsjJyqkService.xsxxKhZbxq(dto);
        result.setData(dealPageInfo(list));
        return result;
    }

    /**
     * 查询企业经营情况-销售信息-查询商品占比详情
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/jyqk/xsxx/spZbxq")
    public SimpleResult xsxxSpZbxq(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxJyqkXsxxSpZbxqDTO dto = getAndCheckParam(request.getInputStream(), AtfxJyqkXsxxSpZbxqDTO.class);
        SysUser user = commonService.getCurrentUser();
        UuidDTO uuidDto = new UuidDTO();
        dto.setUuidDto(uuidDto);
        uuidDto.setUuid(dto.getUuid());
        uuidDto.setCzrySwjgDm(user.getSwjgDm());
        uuidDto.setCzryDm(user.getCzryDm());
        List<AtfxJyqkXsxxSpZbxqVO> list = atfxGlsjJyqkService.xsxxSpZbxq(dto);
        result.setData(dealPageInfo(list));
        return result;
    }

    /**
     * 查询企业经营情况-出口信息-查询分类占比
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/jyqk/ckxx/zb")
    public SimpleResult ckxxZb(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxJyqkCkxxZbDTO dto = getAndCheckParam(request.getInputStream(), AtfxJyqkCkxxZbDTO.class);
        SysUser user = commonService.getCurrentUser();
        dto.setCzrySwjgDm(user.getSwjgDm());
        dto.setCzryDm(user.getCzryDm());
        List<AtfxJyqkZbTypeBaseVO> list = atfxGlsjJyqkService.ckxxZb(dto);
        result.setData(list);
        return result;
    }

    /**
     * 查询企业经营情况-出口信息-查询按贸易国、目的国、出口口岸、监管、成交、运输方式展现占比详情
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/jyqk/ckxx/mulZbxq")
    public SimpleResult ckxxMulZbxq(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxJyqkCkxxMulZbxqDTO dto = getAndCheckParam(request.getInputStream(), AtfxJyqkCkxxMulZbxqDTO.class);
        SysUser user = commonService.getCurrentUser();
        UuidDTO uuidDto = new UuidDTO();
        dto.setUuidDto(uuidDto);
        uuidDto.setUuid(dto.getUuid());
        uuidDto.setCzrySwjgDm(user.getSwjgDm());
        uuidDto.setCzryDm(user.getCzryDm());
        List<AtfxJyqkCkxxMulZbxqVO> list = atfxGlsjJyqkService.ckxxMulZbxq(dto);
        result.setData(dealPageInfo(list));
        return result;
    }

    /**
     * 查询企业经营情况-出口信息-查询按出口商品占比详情
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/jyqk/ckxx/ckspZbxq")
    public SimpleResult ckxxCkspZbxq(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxJyqkXqBaseListDTO dto = getAndCheckParam(request.getInputStream(), AtfxJyqkXqBaseListDTO.class);
        SysUser user = commonService.getCurrentUser();
        UuidDTO uuidDto = new UuidDTO();
        dto.setUuidDto(uuidDto);
        uuidDto.setUuid(dto.getUuid());
        uuidDto.setCzrySwjgDm(user.getSwjgDm());
        uuidDto.setCzryDm(user.getCzryDm());
        List<AtfxJyqkCkxxCkspZbxqVO> list = atfxGlsjJyqkService.ckxxCkspZbxq(dto);
        result.setData(dealPageInfo(list));
        return result;
    }

    /**
     * 查询企业经营情况-出口信息-查询商品占比详情
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/jyqk/ckxx/ckkhZbxq")
    public SimpleResult ckxxCkkhZbxq(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxJyqkXqBaseListDTO dto = getAndCheckParam(request.getInputStream(), AtfxJyqkXqBaseListDTO.class);
        SysUser user = commonService.getCurrentUser();
        UuidDTO uuidDto = new UuidDTO();
        dto.setUuidDto(uuidDto);
        uuidDto.setUuid(dto.getUuid());
        uuidDto.setCzrySwjgDm(user.getSwjgDm());
        uuidDto.setCzryDm(user.getCzryDm());
        List<AtfxJyqkCkxxCkkhZbxqVO> list = atfxGlsjJyqkService.ckxxCkkhZbxq(dto);
        result.setData(dealPageInfo(list));
        return result;
    }

    /**
     * 查询企业经营情况-退税信息-查询分类占比
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/jyqk/tsxx/zb")
    public SimpleResult tsxxZb(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxJyqkXqBaseDTO dto = getAndCheckParam(request.getInputStream(), AtfxJyqkXqBaseDTO.class);
        SysUser user = commonService.getCurrentUser();
        dto.setCzrySwjgDm(user.getSwjgDm());
        dto.setCzryDm(user.getCzryDm());
        List<AtfxJyqkZbTypeBaseVO> list = atfxGlsjJyqkService.tsxxZb(dto);
        result.setData(list);
        return result;
    }

    /**
     * 查询企业经营情况-退税信息-查询按出口商品占比详情
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/jyqk/tsxx/ckspZbxq")
    public SimpleResult tsxxCkspZbxq(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxJyqkXqBaseListDTO dto = getAndCheckParam(request.getInputStream(), AtfxJyqkXqBaseListDTO.class);
        SysUser user = commonService.getCurrentUser();
        UuidDTO uuidDto = new UuidDTO();
        dto.setUuidDto(uuidDto);
        uuidDto.setUuid(dto.getUuid());
        uuidDto.setCzrySwjgDm(user.getSwjgDm());
        uuidDto.setCzryDm(user.getCzryDm());
        List<AtfxJyqkTsxxCkspZbxqVO> list = atfxGlsjJyqkService.tsxxCkspZbxq(dto);
        result.setData(dealPageInfo(list));
        return result;
    }

    /**
     * 查询企业经营情况-退税信息-查询按供货商占比详情
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/jyqk/tsxx/ghsZbxq")
    public SimpleResult tsxxGhsZbxq(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxJyqkXqBaseListDTO dto = getAndCheckParam(request.getInputStream(), AtfxJyqkXqBaseListDTO.class);
        SysUser user = commonService.getCurrentUser();
        UuidDTO uuidDto = new UuidDTO();
        dto.setUuidDto(uuidDto);
        uuidDto.setUuid(dto.getUuid());
        uuidDto.setCzrySwjgDm(user.getSwjgDm());
        uuidDto.setCzryDm(user.getCzryDm());
        List<AtfxJyqkTsxxGhsZbxqVO> list = atfxGlsjJyqkService.tsxxGhsZbxq(dto);
        result.setData(dealPageInfo(list));
        return result;
    }

    /**
     * 查询企业经营情况-退税信息-查询按货源地占比详情
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/jyqk/tsxx/hydZbxq")
    public SimpleResult tsxxHydZbxq(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxJyqkXqBaseListDTO dto = getAndCheckParam(request.getInputStream(), AtfxJyqkXqBaseListDTO.class);
        SysUser user = commonService.getCurrentUser();
        UuidDTO uuidDto = new UuidDTO();
        dto.setUuidDto(uuidDto);
        uuidDto.setUuid(dto.getUuid());
        uuidDto.setCzrySwjgDm(user.getSwjgDm());
        uuidDto.setCzryDm(user.getCzryDm());
        List<AtfxJyqkTsxxHydZbxqVO> list = atfxGlsjJyqkService.tsxxHydZbxq(dto);
        result.setData(dealPageInfo(list));
        return result;
    }

    /**
     * 查询企业经营情况-收汇信息-查询分类占比
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/jyqk/shxx/zb")
    public SimpleResult shxxZb(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxJyqkXqBaseDTO dto = getAndCheckParam(request.getInputStream(), AtfxJyqkXqBaseDTO.class);
        SysUser user = commonService.getCurrentUser();
        dto.setCzrySwjgDm(user.getSwjgDm());
        dto.setCzryDm(user.getCzryDm());
        List<AtfxJyqkZbTypeBaseVO> list = atfxGlsjJyqkService.shxxZb(dto);
        result.setData(list);
        return result;
    }

    /**
     * 查询企业经营情况-收汇信息-查询按收汇国别占比详情
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/jyqk/shxx/shgbZbxq")
    public SimpleResult shxxShgbZbxq(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxJyqkXqBaseListDTO dto = getAndCheckParam(request.getInputStream(), AtfxJyqkXqBaseListDTO.class);
        SysUser user = commonService.getCurrentUser();
        UuidDTO uuidDto = new UuidDTO();
        dto.setUuidDto(uuidDto);
        uuidDto.setUuid(dto.getUuid());
        uuidDto.setCzrySwjgDm(user.getSwjgDm());
        uuidDto.setCzryDm(user.getCzryDm());
        List<AtfxJyqkShxxShgbZbxqVO> list = atfxGlsjJyqkService.shxxShgbZbxq(dto);
        result.setData(dealPageInfo(list));
        return result;
    }

    /**
     * 查询企业经营情况-收汇信息-查询按收汇币种占比详情
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/jyqk/shxx/shbzZbxq")
    public SimpleResult shxxShbzZbxq(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxJyqkXqBaseListDTO dto = getAndCheckParam(request.getInputStream(), AtfxJyqkXqBaseListDTO.class);
        SysUser user = commonService.getCurrentUser();
        UuidDTO uuidDto = new UuidDTO();
        dto.setUuidDto(uuidDto);
        uuidDto.setUuid(dto.getUuid());
        uuidDto.setCzrySwjgDm(user.getSwjgDm());
        uuidDto.setCzryDm(user.getCzryDm());
        List<AtfxJyqkShxxShbzZbxqVO> list = atfxGlsjJyqkService.shxxShbzZbxq(dto);
        result.setData(dealPageInfo(list));
        return result;
    }



}
