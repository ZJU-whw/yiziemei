package com.tl.bjts.swgl.cxfw.service.impl;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.cxfw.dao.AtfxGlsjDataTzModelMapper;
import com.tl.bjts.swgl.cxfw.dao.AtfxGlsjJyqkMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.domain.AtfxGlsjDataTzModel;
import com.tl.bjts.swgl.cxfw.model.domain.SysUser;
import com.tl.bjts.swgl.cxfw.model.dto.UuidDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.*;
import com.tl.bjts.swgl.cxfw.model.enu.AtfxJyqkCkxxZbEnum;
import com.tl.bjts.swgl.cxfw.model.enu.AtfxJyqkGyxxTjlxEnum;
import com.tl.bjts.swgl.cxfw.model.enu.AtfxJyqkGyxxTjwdEnum;
import com.tl.bjts.swgl.cxfw.model.enu.AtfxJyqkJhxxZbEnum;
import com.tl.bjts.swgl.cxfw.model.enu.AtfxJyqkShxxZbEnum;
import com.tl.bjts.swgl.cxfw.model.enu.AtfxJyqkTsxxZbEnum;
import com.tl.bjts.swgl.cxfw.model.enu.AtfxJyqkXsxxZbEnum;
import com.tl.bjts.swgl.cxfw.model.enu.YesOrNoStrEnum;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.*;
import com.tl.bjts.swgl.cxfw.service.IAtfxGlsjAuthService;
import com.tl.bjts.swgl.cxfw.service.IAtfxGlsjJyqkService;
import com.tl.bjts.swgl.cxfw.service.ITlAdminAccessService;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.bjts.swgl.general.util.TPSysDictTransferDoor;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.TlBeanUtils;
import com.tl.common.ext.utils.TlDateUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @author : sxf
 * @description : 案头分析-经营情况 接口实现类
 * @date : 2025/10/31 11:02
 */
@Service
public class AtfxGlsjJyqkServiceImpl extends TPSysDictTransferDoor implements IAtfxGlsjJyqkService {

    @Autowired
    private IAtfxGlsjAuthService atfxGlsjAuthService;
    @Autowired
    private AtfxGlsjDataTzModelMapper atfxGlsjDataTzModelMapper;
    @Autowired
    private AtfxGlsjJyqkMapper atfxGlsjJyqkMapper;
    @Autowired
    private ITlAdminAccessService tlAdminAccessService;


    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxJyqkGyxxQueryResVO> qureyJyqkGyxx(AtfxJyqkGyxxQueryReqDTO dto) {
        List<AtfxJyqkGyxxQueryResVO> rtn = new ArrayList<>();
        //查询申请信息
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        //数据校验
        this.checkForQureyJyqkGyxx(dto, model);
        List<AtfxJyqkGyxxQueryResVO> unitList = null;
        //构建进货信息趋势数据
        unitList = this.buildJyqkGyxxResOfJhtj(dto, model);
        if (!CollectionUtils.isEmpty(unitList)) {
            rtn.addAll(unitList);
        }
        //构建销售信息趋势数据
        unitList = this.buildJyqkGyxxResOfXstj(dto, model);
        if (!CollectionUtils.isEmpty(unitList)) {
            rtn.addAll(unitList);
        }
        //构建出口信息趋势数据
        unitList = this.buildJyqkGyxxResOfCktj(dto, model);
        if (!CollectionUtils.isEmpty(unitList)) {
            rtn.addAll(unitList);
        }
        //构建退税信息趋势数据
        unitList = this.buildJyqkGyxxResOfTstj(dto, model);
        if (!CollectionUtils.isEmpty(unitList)) {
            rtn.addAll(unitList);
        }
        //构建收汇信息趋势数据
        unitList = this.buildJyqkGyxxResOfShtj(dto, model);
        if (!CollectionUtils.isEmpty(unitList)) {
            rtn.addAll(unitList);
        }

        return rtn;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxJyqkZbTypeBaseVO> jhxxZb(AtfxJyqkXqBaseDTO dto) {
        //查询基本信息 及 校验
        AtfxGlsjDataTzModel model = this.getAndCheckModelForCk(dto);

        List<AtfxJyqkZbTypeBaseVO> rtn = new ArrayList<>();
        //查询供应商占比
        List<AtfxJyqkZbBaseVO> zbList = this.buildJhxxGysZb(dto, model);
        rtn.add(new AtfxJyqkZbTypeBaseVO(AtfxJyqkJhxxZbEnum.GYS.getCode(), zbList));
        //查询商品占比
        zbList = this.buildJhxxSpZb(dto, model);
        rtn.add(new AtfxJyqkZbTypeBaseVO(AtfxJyqkJhxxZbEnum.SP.getCode(), zbList));

        return rtn;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxJyqkJhxxGysZbxqVO> jhxxGysZbxq(AtfxJyqkJhxxGysZbxqDTO dto) {
        //查询基本信息 及 校验
        AtfxGlsjDataTzModel model = this.getAndCheckModelForCk(dto.getUuidDto());

        //获取当期数据
        List<AtfxJyqkJhxxGysZbxqVO> rtn = this.jhxxGysZbxqStep(dto, model);

        //计算同比
        //获取同比数据
        if (!CollectionUtils.isEmpty(rtn)) {
            AtfxJyqkJhxxGysZbxqDTO dto1 = new AtfxJyqkJhxxGysZbxqDTO();
            TlBeanUtils.copyPropertiesIgnoreNull(dto, dto1);
            this.processTbListDto(dto1, rtn.stream().map(AtfxJyqkJhxxGysZbxqVO::getGyssbh).collect(Collectors.toList()));
            List<AtfxJyqkJhxxGysZbxqVO> tbList = this.jhxxGysZbxqStep(dto1, model);
            this.computeTb(rtn, tbList.stream().collect(Collectors.toMap(AtfxJyqkJhxxGysZbxqVO::getGyssbh, obj -> obj, (v1, v2) -> v1)),
                    "gyssbh", "fzZje", "jeTb");
        }

        //字典转换
        this.convertOfJhxxGysZbxqVoList(rtn);

        return rtn;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxJyqkJhxxSpOrFwZbxqVO> jhxxSpOrFwZbxq(AtfxJyqkJhxxSpOrFwZbxqDTO dto) {
        //查询基本信息 及 校验
        AtfxGlsjDataTzModel model = this.getAndCheckModelForCk(dto.getUuidDto());
        //返回数据
        List<AtfxJyqkJhxxSpOrFwZbxqVO> rtn = this.jhxxSpOrFwZbxqStep(dto, model);
        //计算同比
        if (!CollectionUtils.isEmpty(rtn)) {
            AtfxJyqkJhxxSpOrFwZbxqDTO dto1 = new AtfxJyqkJhxxSpOrFwZbxqDTO();
            TlBeanUtils.copyPropertiesIgnoreNull(dto, dto1);
            this.processTbListDto(dto1, rtn.stream().map(AtfxJyqkJhxxSpOrFwZbxqVO::getSphfwssflhbbm).collect(Collectors.toList()));
            List<AtfxJyqkJhxxSpOrFwZbxqVO> tbList = this.jhxxSpOrFwZbxqStep(dto1, model);
            this.computeTb(rtn, tbList.stream().collect(Collectors.toMap(AtfxJyqkJhxxSpOrFwZbxqVO::getSphfwssflhbbm, obj -> obj, (v1, v2) -> v1)),
                    "sphfwssflhbbm", "fzZje", "jeTb");
        }

        return rtn;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxJyqkZbTypeBaseVO> xsxxZb(AtfxJyqkXqBaseDTO dto) {
        //查询基本信息 及 校验
        AtfxGlsjDataTzModel model = this.getAndCheckModelForCk(dto);

        List<AtfxJyqkZbTypeBaseVO> rtn = new ArrayList<>();
        //查询客户占比
        List<AtfxJyqkZbBaseVO> zbList = this.buildXsxxKhZb(dto, model);
        rtn.add(new AtfxJyqkZbTypeBaseVO(AtfxJyqkXsxxZbEnum.KH.getCode(), zbList));
        //查询商品占比
        zbList = this.buildXsxxSpZb(dto, model);
        rtn.add(new AtfxJyqkZbTypeBaseVO(AtfxJyqkXsxxZbEnum.SP.getCode(), zbList));

        return rtn;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxJyqkXsxxKhZbxqVO> xsxxKhZbxq(AtfxJyqkXsxxKhZbxqDTO dto) {
        //查询基本信息 及 校验
        AtfxGlsjDataTzModel model = this.getAndCheckModelForCk(dto.getUuidDto());

        //获取当期数据
        List<AtfxJyqkXsxxKhZbxqVO> rtn = this.xsxxKhZbxqStep(dto, model);

        //计算同比
        //获取同比数据
        if (!CollectionUtils.isEmpty(rtn)) {
            AtfxJyqkXsxxKhZbxqDTO dto1 = new AtfxJyqkXsxxKhZbxqDTO();
            TlBeanUtils.copyPropertiesIgnoreNull(dto, dto1);
            this.processTbListDto(dto1, rtn.stream().map(AtfxJyqkXsxxKhZbxqVO::getKhmc).collect(Collectors.toList()));
            List<AtfxJyqkXsxxKhZbxqVO> tbList = this.xsxxKhZbxqStep(dto1, model);
            this.computeTb(rtn, tbList.stream().collect(Collectors.toMap(AtfxJyqkXsxxKhZbxqVO::getKhmc, obj -> obj, (v1, v2) -> v1)),
                    "khmc", "fzZje", "jeTb");
        }

        return rtn;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxJyqkXsxxSpZbxqVO> xsxxSpZbxq(AtfxJyqkXsxxSpZbxqDTO dto) {
        //查询基本信息 及 校验
        AtfxGlsjDataTzModel model = this.getAndCheckModelForCk(dto.getUuidDto());

        //获取当期数据
        List<AtfxJyqkXsxxSpZbxqVO> rtn = this.xsxxSpZbxqStep(dto, model);

        //计算同比
        //获取同比数据
        if (!CollectionUtils.isEmpty(rtn)) {
            AtfxJyqkXsxxSpZbxqDTO dto1 = new AtfxJyqkXsxxSpZbxqDTO();
            TlBeanUtils.copyPropertiesIgnoreNull(dto, dto1);
            this.processTbListDto(dto1, rtn.stream().map(AtfxJyqkXsxxSpZbxqVO::getSphfwssflhbbm).collect(Collectors.toList()));
            List<AtfxJyqkXsxxSpZbxqVO> tbList = this.xsxxSpZbxqStep(dto1, model);
            this.computeTb(rtn, tbList.stream().collect(Collectors.toMap(AtfxJyqkXsxxSpZbxqVO::getSphfwssflhbbm, obj -> obj, (v1, v2) -> v1)),
                    "sphfwssflhbbm", "fzZje", "jeTb");
        }

        return rtn;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxJyqkZbTypeBaseVO> ckxxZb(AtfxJyqkCkxxZbDTO dto) {
        //查询基本信息 及 校验
        AtfxGlsjDataTzModel model = this.getAndCheckModelForCk(dto);

        List<AtfxJyqkZbTypeBaseVO> rtn = new ArrayList<>();
        Set<AtfxJyqkCkxxZbEnum> enuSet = AtfxJyqkCkxxZbEnum.getSetByCodeList(dto.getTypeList());
        if (enuSet.isEmpty()) {
            throw new BusinessException("类型参数错误");
        }

        enuSet.forEach(enu -> {
            if (AtfxJyqkCkxxZbEnum.MUL_LIST.contains(enu.getCode())) {
                rtn.add(new AtfxJyqkZbTypeBaseVO(enu.getCode(), this.buildCkxxMulZb(dto, model, enu)));
            } else if (enu == AtfxJyqkCkxxZbEnum.CKSP) {
                rtn.add(new AtfxJyqkZbTypeBaseVO(enu.getCode(), this.buildCkxxCkspZb(dto, model)));
            } else if (enu == AtfxJyqkCkxxZbEnum.CKKH) {
                rtn.add(new AtfxJyqkZbTypeBaseVO(enu.getCode(), this.buildCkxxCkkhZb(dto, model)));
            }
        });

        return rtn;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxJyqkCkxxMulZbxqVO> ckxxMulZbxq(AtfxJyqkCkxxMulZbxqDTO dto) {
        //查询基本信息 及 校验
        AtfxGlsjDataTzModel model = this.getAndCheckModelForCk(dto.getUuidDto());

        if (!AtfxJyqkCkxxZbEnum.MUL_LIST.contains(dto.getType())) {
            throw new BusinessException("类型参数错误");
        }

        //获取当期数据
        List<AtfxJyqkCkxxMulZbxqVO> rtn = this.ckxxMulZbxqStep(dto, model);

        //计算同比
        //获取同比数据
        if (!CollectionUtils.isEmpty(rtn)) {
            AtfxJyqkCkxxMulZbxqDTO dto1 = new AtfxJyqkCkxxMulZbxqDTO();
            TlBeanUtils.copyPropertiesIgnoreNull(dto, dto1);
            this.processTbListDto(dto1, rtn.stream().map(AtfxJyqkCkxxMulZbxqVO::getBm).collect(Collectors.toList()));
            List<AtfxJyqkCkxxMulZbxqVO> tbList = this.ckxxMulZbxqStep(dto1, model);
            this.computeTb(rtn, tbList.stream().collect(Collectors.toMap(AtfxJyqkCkxxMulZbxqVO::getBm, obj -> obj, (v1, v2) -> v1)),
                    "bm", "fzZckeRmb", "ckeTb");
        }

        return rtn;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxJyqkCkxxCkspZbxqVO> ckxxCkspZbxq(AtfxJyqkXqBaseListDTO dto) {
        //查询基本信息 及 校验
        AtfxGlsjDataTzModel model = this.getAndCheckModelForCk(dto.getUuidDto());

        //获取当期数据
        List<AtfxJyqkCkxxCkspZbxqVO> rtn = this.ckxxCkspZbxqStep(dto, model);

        //计算同比
        //获取同比数据
        if (!CollectionUtils.isEmpty(rtn)) {
            AtfxJyqkXqBaseListDTO dto1 = new AtfxJyqkXqBaseListDTO();
            TlBeanUtils.copyPropertiesIgnoreNull(dto, dto1);
            this.processTbListDto(dto1, rtn.stream().map(AtfxJyqkCkxxCkspZbxqVO::getBm).collect(Collectors.toList()));
            List<AtfxJyqkCkxxCkspZbxqVO> tbList = this.ckxxCkspZbxqStep(dto1, model);
            this.computeTb(rtn, tbList.stream().collect(Collectors.toMap(AtfxJyqkCkxxCkspZbxqVO::getBm, obj -> obj, (v1, v2) -> v1)),
                    "bm", "fzZckeRmb", "ckeTb");
        }

        return rtn;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxJyqkCkxxCkkhZbxqVO> ckxxCkkhZbxq(AtfxJyqkXqBaseListDTO dto) {
        //查询基本信息 及 校验
        AtfxGlsjDataTzModel model = this.getAndCheckModelForCk(dto.getUuidDto());

        //获取当期数据
        List<AtfxJyqkCkxxCkkhZbxqVO> rtn = this.ckxxCkkhZbxqStep(dto, model);

        //计算同比
        //获取同比数据
        if (!CollectionUtils.isEmpty(rtn)) {
            AtfxJyqkXqBaseListDTO dto1 = new AtfxJyqkXqBaseListDTO();
            TlBeanUtils.copyPropertiesIgnoreNull(dto, dto1);
            this.processTbListDto(dto1, rtn.stream().map(AtfxJyqkCkxxCkkhZbxqVO::getBm).collect(Collectors.toList()));
            List<AtfxJyqkCkxxCkkhZbxqVO> tbList = this.ckxxCkkhZbxqStep(dto1, model);
            this.computeTb(rtn, tbList.stream().collect(Collectors.toMap(AtfxJyqkCkxxCkkhZbxqVO::getBm, obj -> obj, (v1, v2) -> v1)),
                    "bm", "fzZckeRmb", "ckeTb");
        }

        //字典转换
        this.convertOfCkxxCkkhZbxqVoList(rtn);

        return rtn;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxJyqkZbTypeBaseVO> tsxxZb(AtfxJyqkXqBaseDTO dto) {
        //查询基本信息 及 校验
        AtfxGlsjDataTzModel model = this.getAndCheckModelForCk(dto);

        List<AtfxJyqkZbTypeBaseVO> rtn = new ArrayList<>();
        //查询出口商品占比
        List<AtfxJyqkZbBaseVO> zbList = this.buildTsxxCkspZb(dto, model);
        rtn.add(new AtfxJyqkZbTypeBaseVO(AtfxJyqkTsxxZbEnum.SP.getCode(), zbList));
        //查询供货商占比
        zbList = this.buildTsxxGhsZb(dto, model);
        rtn.add(new AtfxJyqkZbTypeBaseVO(AtfxJyqkTsxxZbEnum.GHS.getCode(), zbList));
        //查询货源地占比
        zbList = this.buildTsxxHydZb(dto, model);
        rtn.add(new AtfxJyqkZbTypeBaseVO(AtfxJyqkTsxxZbEnum.HYD.getCode(), zbList));

        return rtn;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxJyqkTsxxCkspZbxqVO> tsxxCkspZbxq(AtfxJyqkXqBaseListDTO dto) {
        //查询基本信息 及 校验
        AtfxGlsjDataTzModel model = this.getAndCheckModelForCk(dto.getUuidDto());

        //构建dto
        AtfxJyqkBaseDTO qDto = this.buildBaseDaoDtoOfZbxqByXqBaseList(dto, model);

        if (null != dto.getPageNo() && null != dto.getPageSize()) {
            PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        }
        List<AtfxJyqkTsxxCkspZbxqVO> rtn = atfxGlsjJyqkMapper.queryTsxxCkspZbxqList(qDto);

        return rtn;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxJyqkTsxxGhsZbxqVO> tsxxGhsZbxq(AtfxJyqkXqBaseListDTO dto) {
        //查询基本信息 及 校验
        AtfxGlsjDataTzModel model = this.getAndCheckModelForCk(dto.getUuidDto());

        //构建dto
        AtfxJyqkBaseDTO qDto = this.buildBaseDaoDtoOfZbxqByXqBaseList(dto, model);

        if (null != dto.getPageNo() && null != dto.getPageSize()) {
            PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        }
        return atfxGlsjJyqkMapper.queryTsxxGhsZbxqList(qDto);
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxJyqkTsxxHydZbxqVO> tsxxHydZbxq(AtfxJyqkXqBaseListDTO dto) {
        //查询基本信息 及 校验
        AtfxGlsjDataTzModel model = this.getAndCheckModelForCk(dto.getUuidDto());

        //构建dto
        AtfxJyqkBaseDTO qDto = this.buildBaseDaoDtoOfZbxqByXqBaseList(dto, model);

        if (null != dto.getPageNo() && null != dto.getPageSize()) {
            PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        }
        List<AtfxJyqkTsxxHydZbxqVO> rtn = atfxGlsjJyqkMapper.queryTsxxHydZbxqList(qDto);

        //字典转换
        this.convertOfTsxxHydZbxq(rtn);

        return rtn;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxJyqkZbTypeBaseVO> shxxZb(AtfxJyqkXqBaseDTO dto) {
        //查询基本信息 及 校验
        AtfxGlsjDataTzModel model = this.getAndCheckModelForCk(dto);

        List<AtfxJyqkZbTypeBaseVO> rtn = new ArrayList<>();
        //查询收汇国别占比
        List<AtfxJyqkZbBaseVO> zbList = this.buildShxxShgbZb(dto, model);
        rtn.add(new AtfxJyqkZbTypeBaseVO(AtfxJyqkShxxZbEnum.GB.getCode(), zbList));

        //查询收汇币种占比
        MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.TLTSSH);
        zbList = this.buildShxxShbzZb(dto, model);
        rtn.add(new AtfxJyqkZbTypeBaseVO(AtfxJyqkShxxZbEnum.BZ.getCode(), zbList));

        return rtn;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxJyqkShxxShgbZbxqVO> shxxShgbZbxq(AtfxJyqkXqBaseListDTO dto) {
        //查询基本信息 及 校验
        AtfxGlsjDataTzModel model = this.getAndCheckModelForCk(dto.getUuidDto());

        //获取当期数据
        List<AtfxJyqkShxxShgbZbxqVO> rtn = this.shxxShgbZbxqStep(dto, model);

        //计算同比
        //获取同比数据
        if (!CollectionUtils.isEmpty(rtn)) {
            AtfxJyqkXqBaseListDTO dto1 = new AtfxJyqkXqBaseListDTO();
            TlBeanUtils.copyPropertiesIgnoreNull(dto, dto1);
            this.processTbListDto(dto1, rtn.stream().map(AtfxJyqkShxxShgbZbxqVO::getHggjhdqszDm).collect(Collectors.toList()));
            List<AtfxJyqkShxxShgbZbxqVO> tbList = this.shxxShgbZbxqStep(dto1, model);
            this.computeTb(rtn, tbList.stream().collect(Collectors.toMap(AtfxJyqkShxxShgbZbxqVO::getHggjhdqszDm, obj -> obj, (v1, v2) -> v1)),
                    "hggjhdqszDm", "fzZckshjermb", "tb");
        }

        //字典转换
        this.convertOfGbdqVoList(rtn, "hggjhdqszDm", "hggjhdqszMc");

        return rtn;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AtfxJyqkShxxShbzZbxqVO> shxxShbzZbxq(AtfxJyqkXqBaseListDTO dto) {
        //查询基本信息 及 校验
        AtfxGlsjDataTzModel model = this.getAndCheckModelForCk(dto.getUuidDto());

        //获取当期数据
        List<AtfxJyqkShxxShbzZbxqVO> rtn = this.shxxShbzZbxqStep(dto, model);

        //计算同比
        //获取同比数据
        if (!CollectionUtils.isEmpty(rtn)) {
            AtfxJyqkXqBaseListDTO dto1 = new AtfxJyqkXqBaseListDTO();
            TlBeanUtils.copyPropertiesIgnoreNull(dto, dto1);
            this.processTbListDto(dto1, rtn.stream().map(AtfxJyqkShxxShbzZbxqVO::getCkshhbzmDm).collect(Collectors.toList()));
            List<AtfxJyqkShxxShbzZbxqVO> tbList = this.shxxShbzZbxqStep(dto1, model);
            this.computeTb(rtn, tbList.stream().collect(Collectors.toMap(AtfxJyqkShxxShbzZbxqVO::getCkshhbzmDm, obj -> obj, (v1, v2) -> v1)),
                    "ckshhbzmDm", "fzZckshjermb", "tb");
        }

        return rtn;
    }


    /**------------------------------ Transactional ------------------------------*/


    /**-------------------------------- private methods ----------------------------------*/


    /**
     * 经营情况查询校验
     * @param dto
     * @param model
     */
    private void checkForQureyJyqkGyxx(AtfxJyqkGyxxQueryReqDTO dto, AtfxGlsjDataTzModel model) {
        if (null == model) {
            throw new BusinessException("该分析申请数据已不存在");
        }
        if (dto.getFxqz().before(dto.getFxqq())) {
            throw new BusinessException("分析期止不能小于分析期起");
        }

        if (!this.checkAuthCk(model, dto.getCzryDm())) {
            throw new BusinessException("当前数据无法查看");
        }
    }

    /**
     * 校验当前数据是否支持查看
     * @param model
     * @param czyrDm
     * @return
     */
    private boolean checkAuthCk(AtfxGlsjDataTzModel model, String czyrDm) {
        SysUser user = new SysUser();
        user.setCzryDm(czyrDm);
        String ckFlag = atfxGlsjAuthService.atfxtzAuthCk(model, user);
        return YesOrNoStrEnum.是.getCode().equals(ckFlag);
    }

    /**
     * 构建进货统计数据
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkGyxxQueryResVO> buildJyqkGyxxResOfJhtj(AtfxJyqkGyxxQueryReqDTO dto, AtfxGlsjDataTzModel model) {
        List<AtfxJyqkGyxxQueryResVO> rtn = new ArrayList<>();
        //校验是否继续查询
        if (!this.checkDoQueryForJyqkUnit(dto.getTypeList(), AtfxJyqkGyxxTjlxEnum.jh)) {
            return rtn;
        }
        //汇总纬度（年季月）
        AtfxJyqkGyxxTjwdEnum hzwdEnum = this.checkAndGetHzwd(dto.getHzwd());
        //构建查询参数
        AtfxJyqkBaseDTO queryDto = this.buildQueryDtoForBuildJyqkGyxx(AtfxJyqkGyxxTjlxEnum.jh, dto, model);
        //结果数据
        List<AtfxJyqkGyxxQssjVO> hwList = new ArrayList<>();
        List<AtfxJyqkGyxxQssjVO> fwList = new ArrayList<>();
        List<AtfxJyqkJhtjVO> list = new ArrayList<>();
        switch (hzwdEnum) {
            case n:
                list = atfxGlsjJyqkMapper.queryJhtjOfNd(queryDto);
                break;
            case j:
                list = atfxGlsjJyqkMapper.queryJhtjOfJd(queryDto);
                break;
            case y:
                list = atfxGlsjJyqkMapper.queryJhtjOfNy(queryDto);
                break;
            default:
                break;
        }
        for (AtfxJyqkJhtjVO ajj : list) {
            AtfxJyqkGyxxQssjVO ajgq = new AtfxJyqkGyxxQssjVO();
            ajgq.setNd(ajj.getNd());
            ajgq.setJd(ajj.getJd());
            ajgq.setNy(ajj.getNy());
            ajgq.setTjjg(ajj.getFzZjeHw());
            hwList.add(ajgq);
            ajgq = new AtfxJyqkGyxxQssjVO();
            ajgq.setNd(ajj.getNd());
            ajgq.setJd(ajj.getJd());
            ajgq.setNy(ajj.getNy());
            ajgq.setTjjg(ajj.getFzZjeFw());
            fwList.add(ajgq);
        }

        //补充数据缺失值
        hwList = this.completeGyxxQssj(hzwdEnum, hwList, queryDto);
        fwList = this.completeGyxxQssj(hzwdEnum, fwList, queryDto);

        //构建返回值
        AtfxJyqkGyxxQueryResVO hwRtn = new AtfxJyqkGyxxQueryResVO();
        hwRtn.setType(AtfxJyqkGyxxTjlxEnum.JH_HW);
        hwRtn.setQssjMetaList(hwList);
        rtn.add(hwRtn);
        AtfxJyqkGyxxQueryResVO fwRtn = new AtfxJyqkGyxxQueryResVO();
        fwRtn.setType(AtfxJyqkGyxxTjlxEnum.JH_FW);
        fwRtn.setQssjMetaList(fwList);
        rtn.add(fwRtn);

        return rtn;
    }

    /**
     * 构建销售统计数据
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkGyxxQueryResVO> buildJyqkGyxxResOfXstj(AtfxJyqkGyxxQueryReqDTO dto, AtfxGlsjDataTzModel model) {
        List<AtfxJyqkGyxxQueryResVO> rtn = new ArrayList<>();
        //校验是否继续查询
        if (!this.checkDoQueryForJyqkUnit(dto.getTypeList(), AtfxJyqkGyxxTjlxEnum.xs)) {
            return rtn;
        }
        //汇总纬度（年季月）
        AtfxJyqkGyxxTjwdEnum hzwdEnum = this.checkAndGetHzwd(dto.getHzwd());

        //构建查询参数
        AtfxJyqkBaseDTO queryDto = this.buildQueryDtoForBuildJyqkGyxx(AtfxJyqkGyxxTjlxEnum.xs, dto, model);
        //结果数据
        List<AtfxJyqkGyxxQssjVO> nxList = new ArrayList<>();
        List<AtfxJyqkGyxxQssjVO> wxList = new ArrayList<>();
        List<AtfxJyqkXstjVO> list = new ArrayList<>();
        switch (hzwdEnum) {
            case n:
                list = atfxGlsjJyqkMapper.queryXstjOfNd(queryDto);
                break;
            case j:
                list = atfxGlsjJyqkMapper.queryXstjOfJd(queryDto);
                break;
            case y:
                list = atfxGlsjJyqkMapper.queryXstjOfNy(queryDto);
                break;
            default:
                break;
        }
        for (AtfxJyqkXstjVO tjsj : list) {
            AtfxJyqkGyxxQssjVO ajgq = new AtfxJyqkGyxxQssjVO();
            ajgq.setNd(tjsj.getNd());
            ajgq.setJd(tjsj.getJd());
            ajgq.setNy(tjsj.getNy());
            ajgq.setTjjg(tjsj.getFzZjeNx());
            nxList.add(ajgq);
            ajgq = new AtfxJyqkGyxxQssjVO();
            ajgq.setNd(tjsj.getNd());
            ajgq.setJd(tjsj.getJd());
            ajgq.setNy(tjsj.getNy());
            ajgq.setTjjg(tjsj.getFzZjeWx());
            wxList.add(ajgq);
        }

        //补充数据缺失值
        nxList = this.completeGyxxQssj(hzwdEnum, nxList, queryDto);
        wxList = this.completeGyxxQssj(hzwdEnum, wxList, queryDto);

        //构建返回值
        AtfxJyqkGyxxQueryResVO nxRtn = new AtfxJyqkGyxxQueryResVO();
        nxRtn.setType(AtfxJyqkGyxxTjlxEnum.XS_NX);
        nxRtn.setQssjMetaList(nxList);
        rtn.add(nxRtn);
        AtfxJyqkGyxxQueryResVO wxRtn = new AtfxJyqkGyxxQueryResVO();
        wxRtn.setType(AtfxJyqkGyxxTjlxEnum.XS_WX);
        wxRtn.setQssjMetaList(wxList);
        rtn.add(wxRtn);

        return rtn;
    }

    /**
     * 构建出口统计数据
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkGyxxQueryResVO> buildJyqkGyxxResOfCktj(AtfxJyqkGyxxQueryReqDTO dto, AtfxGlsjDataTzModel model) {
        List<AtfxJyqkGyxxQueryResVO> rtn = new ArrayList<>();
        //校验是否继续查询
        if (!this.checkDoQueryForJyqkUnit(dto.getTypeList(), AtfxJyqkGyxxTjlxEnum.ck)) {
            return rtn;
        }
        //汇总纬度（年季月）
        AtfxJyqkGyxxTjwdEnum hzwdEnum = this.checkAndGetHzwd(dto.getHzwd());

        //构建查询参数
        AtfxJyqkBaseDTO queryDto = this.buildQueryDtoForBuildJyqkGyxx(AtfxJyqkGyxxTjlxEnum.ck, dto, model);
        //结果数据
        List<AtfxJyqkGyxxQssjVO> sjList = new ArrayList<>();
        List<AtfxJyqkCktjVO> list = new ArrayList<>();
        switch (hzwdEnum) {
            case n:
                list = atfxGlsjJyqkMapper.queryCktjOfNd(queryDto);
                break;
            case j:
                list = atfxGlsjJyqkMapper.queryCktjOfJd(queryDto);
                break;
            case y:
                list = atfxGlsjJyqkMapper.queryCktjOfNy(queryDto);
                break;
            default:
                break;
        }
        for (AtfxJyqkCktjVO tjsj : list) {
            AtfxJyqkGyxxQssjVO ajgq = new AtfxJyqkGyxxQssjVO();
            ajgq.setNd(tjsj.getNd());
            ajgq.setJd(tjsj.getJd());
            ajgq.setNy(tjsj.getNy());
            ajgq.setTjjg(tjsj.getFzZrmblaj());
            sjList.add(ajgq);
        }

        //补充数据缺失值
        sjList = this.completeGyxxQssj(hzwdEnum, sjList, queryDto);

        //构建返回值
        AtfxJyqkGyxxQueryResVO oneRtn = new AtfxJyqkGyxxQueryResVO();
        oneRtn.setType(AtfxJyqkGyxxTjlxEnum.ck.getCode());
        oneRtn.setQssjMetaList(sjList);
        rtn.add(oneRtn);

        return rtn;
    }

    /**
     * 构建退税统计数据
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkGyxxQueryResVO> buildJyqkGyxxResOfTstj(AtfxJyqkGyxxQueryReqDTO dto, AtfxGlsjDataTzModel model) {
        List<AtfxJyqkGyxxQueryResVO> rtn = new ArrayList<>();
        //校验是否继续查询
        if (!this.checkDoQueryForJyqkUnit(dto.getTypeList(), AtfxJyqkGyxxTjlxEnum.ts)) {
            return rtn;
        }
        //汇总纬度（年季月）
        AtfxJyqkGyxxTjwdEnum hzwdEnum = this.checkAndGetHzwd(dto.getHzwd());

        //构建查询参数
        AtfxJyqkBaseDTO queryDto = this.buildQueryDtoForBuildJyqkGyxx(AtfxJyqkGyxxTjlxEnum.ts, dto, model);
        //结果数据
        List<AtfxJyqkGyxxQssjVO> sjList = new ArrayList<>();
        List<AtfxJyqkTstjVO> list = new ArrayList<>();
        switch (hzwdEnum) {
            case n:
                list = atfxGlsjJyqkMapper.queryTstjOfNd(queryDto);
                break;
            case j:
                list = atfxGlsjJyqkMapper.queryTstjOfJd(queryDto);
                break;
            case y:
                list = atfxGlsjJyqkMapper.queryTstjOfNy(queryDto);
                break;
            default:
                break;
        }
        for (AtfxJyqkTstjVO tjsj : list) {
            AtfxJyqkGyxxQssjVO ajgq = new AtfxJyqkGyxxQssjVO();
            ajgq.setNd(tjsj.getNd());
            ajgq.setJd(tjsj.getJd());
            ajgq.setNy(tjsj.getNy());
            ajgq.setTjjg(tjsj.getFzZtseMde());
            sjList.add(ajgq);
        }

        //补充数据缺失值
        sjList = this.completeGyxxQssj(hzwdEnum, sjList, queryDto);

        //构建返回值
        AtfxJyqkGyxxQueryResVO oneRtn = new AtfxJyqkGyxxQueryResVO();
        oneRtn.setType(AtfxJyqkGyxxTjlxEnum.ts.getCode());
        oneRtn.setQssjMetaList(sjList);
        rtn.add(oneRtn);

        return rtn;
    }

    /**
     * 构建收汇统计数据
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkGyxxQueryResVO> buildJyqkGyxxResOfShtj(AtfxJyqkGyxxQueryReqDTO dto, AtfxGlsjDataTzModel model) {
        List<AtfxJyqkGyxxQueryResVO> rtn = new ArrayList<>();
        //校验是否继续查询
        if (!this.checkDoQueryForJyqkUnit(dto.getTypeList(), AtfxJyqkGyxxTjlxEnum.sh)) {
            return rtn;
        }
        //汇总纬度（年季月）
        AtfxJyqkGyxxTjwdEnum hzwdEnum = this.checkAndGetHzwd(dto.getHzwd());

        //构建查询参数
        AtfxJyqkBaseDTO queryDto = this.buildQueryDtoForBuildJyqkGyxx(AtfxJyqkGyxxTjlxEnum.sh, dto, model);
        //结果数据
        List<AtfxJyqkGyxxQssjVO> sjList = new ArrayList<>();
        List<AtfxJyqkShtjVO> list = new ArrayList<>();
        switch (hzwdEnum) {
            case n:
                list = atfxGlsjJyqkMapper.queryShtjOfNd(queryDto);
                break;
            case j:
                list = atfxGlsjJyqkMapper.queryShtjOfJd(queryDto);
                break;
            case y:
                list = atfxGlsjJyqkMapper.queryShtjOfNy(queryDto);
                break;
            default:
                break;
        }
        for (AtfxJyqkShtjVO tjsj : list) {
            AtfxJyqkGyxxQssjVO ajgq = new AtfxJyqkGyxxQssjVO();
            ajgq.setNd(tjsj.getNd());
            ajgq.setJd(tjsj.getJd());
            ajgq.setNy(tjsj.getNy());
            ajgq.setTjjg(tjsj.getFzZckshjermb());
            sjList.add(ajgq);
        }

        //补充数据缺失值
        sjList = this.completeGyxxQssj(hzwdEnum, sjList, queryDto);

        //构建返回值
        AtfxJyqkGyxxQueryResVO oneRtn = new AtfxJyqkGyxxQueryResVO();
        oneRtn.setType(AtfxJyqkGyxxTjlxEnum.sh.getCode());
        oneRtn.setQssjMetaList(sjList);
        rtn.add(oneRtn);

        return rtn;
    }

    /**
     * 构建趋势统计信息查询sql的dto
     * @param enu
     * @param dto
     * @param model
     * @return
     */
    private AtfxJyqkBaseDTO buildQueryDtoForBuildJyqkGyxx(AtfxJyqkGyxxTjlxEnum enu, AtfxJyqkGyxxQueryReqDTO dto, AtfxGlsjDataTzModel model) {
        AtfxJyqkBaseDTO rtn = new AtfxJyqkBaseDTO();
        Date dateStart = dto.getFxqq();
        Date dateEnd = dto.getFxqz();
        String hzwd = dto.getHzwd();
        Integer pyl = null;

        //获取偏移量
        List<AtfxJyqkGyxxQueryReqDTO.SelfParam> selfParamList = dto.getSelfParamList();
        if (!CollectionUtils.isEmpty(selfParamList)) {
            for (AtfxJyqkGyxxQueryReqDTO.SelfParam sp : selfParamList) {
                if (enu.getCode().equals(sp.getType())) {
                    AtfxJyqkGyxxQueryReqDTO.SelfParamInfo paramInfo = sp.getParamInfo();
                    if (null != paramInfo) {
                        pyl = paramInfo.getPyl();
                    }
                    break;
                }
            }
        }

        //根据偏移量计算起止时间
        if (null != pyl && 0 != pyl) {
            AtfxJyqkGyxxTjwdEnum hzwdEnum = AtfxJyqkGyxxTjwdEnum.getByCode(hzwd);
            switch (hzwdEnum) {
                case n:
                    dateStart = TlDateUtils.addTime(dateStart, Calendar.YEAR, pyl);
                    dateEnd = TlDateUtils.addTime(dateEnd, Calendar.YEAR, pyl);
                    break;
                case j:
                    /*
                        季度偏移量，按季度偏移
                        时间开始结束，只取年月yyyyMM，所以不用考虑日的问题
                        先算出当前年月所在的季度的第一个月，再增加/减少对应的偏移量*3
                        起始时间为偏移后季度的第一个月
                        截止时间为偏移后季度的最后一个月
                     */
                    dateStart = TlDateUtils.addTime(buildJdFirstMonth(dateStart), Calendar.MONTH, pyl * 3);
                    dateEnd = TlDateUtils.addTime(buildJdFirstMonth(dateEnd), Calendar.MONTH, pyl * 3);
                    dateEnd = TlDateUtils.addTime(dateEnd, Calendar.MONTH, 2);
                    break;
                case y:
                    dateStart = TlDateUtils.addTime(dateStart, Calendar.MONTH, pyl);
                    dateEnd = TlDateUtils.addTime(dateEnd, Calendar.MONTH, pyl);
                    break;
                default:
                    break;
            }
        }

        rtn.setDjxh(model.getDjxh());
        rtn.setNyStart(TlDateUtils.format(dateStart, "yyyyMM"));
        rtn.setNyEnd(TlDateUtils.format(dateEnd, "yyyyMM"));
        return rtn;
    }

    /**
     * 获取参数时间所在月当季度的第一个月
     * @param date
     * @return
     */
    private Date buildJdFirstMonth(Date date) {
        LocalDate localDate = TlDateUtils.date2LocalDate(date);
        int monthValue = localDate.getMonthValue();
        int newMonth = monthValue;
        if (monthValue < 4) {
            newMonth = 1;
        } else if (monthValue < 7) {
            newMonth = 4;
        } else if (monthValue < 10) {
            newMonth = 7;
        } else {
            newMonth = 10;
        }

        return TlDateUtils.localDate2Date(LocalDate.of(localDate.getYear(), newMonth, 1));

    }

    /**
     * 校验是否进行统计处理
     * @param typeList
     * @param enu
     * @return
     */
    private boolean checkDoQueryForJyqkUnit(List<String> typeList, AtfxJyqkGyxxTjlxEnum enu) {
        if (!CollectionUtils.isEmpty(typeList)) {
            if (!typeList.contains(enu.getCode())) {
                return false;
            }
        }
        return true;
    }

    /**
     * 构建完整的经营情况概要信息趋势数据
     * @param enu
     * @param sjList
     * @param dto
     * @return
     */
    private List<AtfxJyqkGyxxQssjVO> completeGyxxQssj(AtfxJyqkGyxxTjwdEnum enu, List<AtfxJyqkGyxxQssjVO> sjList, AtfxJyqkBaseDTO dto) {
        List<AtfxJyqkGyxxQssjVO> rtn = new ArrayList<>();

        Map<String, AtfxJyqkGyxxQssjVO> sjMap = null;
        AtfxJyqkGyxxQssjVO zeroVo = null;
        AtfxJyqkGyxxQssjVO currVo = null;
        switch (enu) {
            case n:
                //yyyy
                String ndStart = dto.getNyStart().substring(0, 4);
                String ndEnd = dto.getNyEnd().substring(0, 4);
                sjMap = sjList.stream()
                        .collect(Collectors.toMap(AtfxJyqkGyxxQssjVO::getNd, obj -> obj, (v1, v2) -> v1));
                do {
                    currVo = sjMap.get(ndStart);
                    if (null != currVo) {
                        rtn.add(currVo);
                    } else {
                        zeroVo = new AtfxJyqkGyxxQssjVO();
                        zeroVo.setNd(ndStart);
                        zeroVo.setTjjg(BigDecimal.ZERO);
                        rtn.add(zeroVo);
                    }
                } while (Integer.parseInt(ndStart = this.njyNextVal(AtfxJyqkGyxxTjwdEnum.n, ndStart))
                        <= Integer.parseInt(ndEnd));
                break;
            case j:
                //yyyyJ 20251
                String njStart = TlUtils.buildNjByNy(dto.getNyStart());
                String njEnd = TlUtils.buildNjByNy(dto.getNyEnd());
                sjMap = sjList.stream()
                        .collect(Collectors.toMap(obj -> obj.getNd() + obj.getJd(), obj -> obj, (v1, v2) -> v1));
                do {
                    currVo = sjMap.get(njStart);
                    if (null != currVo) {
                        rtn.add(currVo);
                    } else {
                        zeroVo = new AtfxJyqkGyxxQssjVO();
                        zeroVo.setNd(njStart.substring(0, 4));
                        zeroVo.setJd(njStart.substring(4));
                        zeroVo.setTjjg(BigDecimal.ZERO);
                        rtn.add(zeroVo);
                    }
                } while (Integer.parseInt(njStart = this.njyNextVal(AtfxJyqkGyxxTjwdEnum.j, njStart))
                        <= Integer.parseInt(njEnd));
                break;
            case y:
                //yyyyMM
                String nyStart = dto.getNyStart();
                String nyEnd = dto.getNyEnd();
                sjMap = sjList.stream()
                        .collect(Collectors.toMap(AtfxJyqkGyxxQssjVO::getNy, obj -> obj, (v1, v2) -> v1));
                do {
                    currVo = sjMap.get(nyStart);
                    if (null != currVo) {
                        rtn.add(currVo);
                    } else {
                        zeroVo = new AtfxJyqkGyxxQssjVO();
                        zeroVo.setNy(nyStart);
                        zeroVo.setTjjg(BigDecimal.ZERO);
                        rtn.add(zeroVo);
                    }
                } while (Integer.parseInt(nyStart = this.njyNextVal(AtfxJyqkGyxxTjwdEnum.y, nyStart))
                        <= Integer.parseInt(nyEnd));
                break;
            default:
                break;
        }

        return rtn;
    }

    /**
     * 获取下一个时间段(下一年/下一月/下一季度)
     * @param enu
     * @param str (年/季/月：yyyy/2025[1-4]/yyyyMM)
     * @return
     */
    private String njyNextVal(AtfxJyqkGyxxTjwdEnum enu, String str) {
        String rtn = null;
        switch (enu) {
            case n:
                rtn = String.valueOf(Integer.parseInt(str) + 1);
                break;
            case j:
                int yearNum = Integer.parseInt(str.substring(0, 4));
                int jdNum = Integer.parseInt(str.substring(4));
                if (jdNum < 4) {
                    rtn = String.valueOf(yearNum) + (jdNum + 1);
                } else {
                    rtn = (yearNum + 1) + "1";
                }
                break;
            case y:
                Date date = TlDateUtils.parseString2Date(str, TlDateUtils.YYYY_MM);
                date = TlDateUtils.addTime(date, Calendar.MONTH, 1);
                rtn = TlDateUtils.format(date, TlDateUtils.YYYY_MM);
                break;
            default:
                break;
        }

        return rtn;
    }

    /**
     * 校验及获取汇总纬度（年月季）
     * @param hzwd
     * @return
     */
    private AtfxJyqkGyxxTjwdEnum checkAndGetHzwd(String hzwd) {
        AtfxJyqkGyxxTjwdEnum hzwdEnum = AtfxJyqkGyxxTjwdEnum.getByCode(hzwd);
        if (null == hzwdEnum) {
            throw new BusinessException("汇总纬度参数错误");
        }
        return hzwdEnum;
    }

    /**
     * 查询model并校验是否允许查看
     * @param dto
     * @return
     */
    private AtfxGlsjDataTzModel getAndCheckModelForCk(UuidDTO dto) {
        AtfxGlsjDataTzModel model = atfxGlsjDataTzModelMapper.selectByPrimaryKey(dto.getUuid());
        if (null == model) {
            throw new BusinessException("该分析申请数据已不存在");
        }
        if (!this.checkAuthCk(model, dto.getCzryDm())) {
            throw new BusinessException("当前数据无法查看");
        }
        return model;
    }

    /**
     * 构建进货信息供应商占比(带其他)
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkZbBaseVO> buildJhxxGysZb(AtfxJyqkXqBaseDTO dto, AtfxGlsjDataTzModel model) {
        //构建sql请求参数
        AtfxJyqkJhxxGysZbxqDaoDTO qDto = new AtfxJyqkJhxxGysZbxqDaoDTO();
        qDto.setNyStart(this.d2sQueryParam(dto.getFxqq()));
        qDto.setNyEnd(this.d2sQueryParam(dto.getFxqz()));
        qDto.setDjxh(model.getDjxh());
        //查询数据
        PageHelper.startPage(1, 11);
        List<AtfxJyqkJhxxGysZbxqVO> gysZbxqVoList = atfxGlsjJyqkMapper.queryJhxxGysZbxqList(qDto);
        //赋值到返回参数
        List<AtfxJyqkZbBaseVO> rtn = new ArrayList<>();
        AtfxJyqkZbBaseVO vo = null;
        for (AtfxJyqkJhxxGysZbxqVO g : gysZbxqVoList) {
            vo = new AtfxJyqkZbBaseVO();
            vo.setTjz(g.getGysmc());
            vo.setTjjg(g.getJeZb());
            rtn.add(vo);
        }
        //构建其他
        rtn = this.buildZbQt(rtn);

        return rtn;
    }

    /**
     * 构建进货信息商品占比(带其他)
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkZbBaseVO> buildJhxxSpZb(AtfxJyqkXqBaseDTO dto, AtfxGlsjDataTzModel model) {
        //构建sql请求参数
        AtfxJyqkJhxxSpOrFwZbxqDaoDTO qDto = new AtfxJyqkJhxxSpOrFwZbxqDaoDTO();
        qDto.setNyStart(this.d2sQueryParam(dto.getFxqq()));
        qDto.setNyEnd(this.d2sQueryParam(dto.getFxqz()));
        qDto.setDjxh(model.getDjxh());
        qDto.setBmStart(AtfxJyqkJhxxZbEnum.SP_BM_START);
        //查询数据
        PageHelper.startPage(1, 11);
        List<AtfxJyqkJhxxSpOrFwZbxqVO> zbxqVoList = atfxGlsjJyqkMapper.queryJhxxSpOrFwZbxqList(qDto);
        //赋值到返回参数
        List<AtfxJyqkZbBaseVO> rtn = new ArrayList<>();
        AtfxJyqkZbBaseVO vo = null;
        for (AtfxJyqkJhxxSpOrFwZbxqVO zbxqVo : zbxqVoList) {
            vo = new AtfxJyqkZbBaseVO();
            vo.setTjz(zbxqVo.getHwhyslwfwmc());
            vo.setTjjg(zbxqVo.getJeZb());
            rtn.add(vo);
        }
        //构建其他
        rtn = this.buildZbQt(rtn);

        return rtn;
    }

    /**
     * 构建占比-其他
     * @param list
     * @return
     */
    private List<AtfxJyqkZbBaseVO> buildZbQt(List<AtfxJyqkZbBaseVO> list) {
        return this.buildZbQt(list, 11);
    }

    /**
     * 构建占比其他
     * @param list  待处理数据
     * @param size  返回list最大长度
     * @return
     * ps：
     *  1.默认传入的list按占比从大到小排序
     *  2.默认list传入前，查询的数量为size
     *  3.举例：当传入的list长度>=11，size为11，则返回的集合为：取list的前十，加上其他。
     *  4.当list长度小于size时，不增加“其他”，并计算总和与100的关系，进行数据找平。
     */
    private List<AtfxJyqkZbBaseVO> buildZbQt(List<AtfxJyqkZbBaseVO> list, int size) {
        if (CollectionUtils.isEmpty(list)) {
            return list;
        }

        BigDecimal yb = new BigDecimal("100");
        //小于对应的数量，保证总数为100%
        if (list.size() < size) {
            BigDecimal zbSum = list.stream().filter(obj -> null != obj.getTjjg())
                    .map(AtfxJyqkZbBaseVO::getTjjg).reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal subNumAbs = yb.subtract(zbSum).abs();
            if (zbSum.compareTo(yb) > 0) {
                //总数大于一百，从后向前找大于差值的数据，进行减法
                int i = list.size() - 1;
                while (i >= 0) {
                    BigDecimal zb = list.get(i).getTjjg();
                    if (zb.compareTo(subNumAbs) > 0) {
                        list.get(i).setTjjg(zb.subtract(subNumAbs));
                        break;
                    }
                    i--;
                }
            } else if (zbSum.compareTo(yb) < 0) {
                //总数小于一百，把第一个增加对应的差值
                list.get(0).setTjjg(list.get(0).getTjjg().add(subNumAbs));
            }
            return list;
        }

        List<AtfxJyqkZbBaseVO> rtn = new ArrayList<>();
        //大于等于规定数量，取前size-1个数据，之后用“其他”表示
        for (int i = 0; i < size - 1; i++) {
            rtn.add(list.get(i));
        }
        BigDecimal zbSum = rtn.stream().filter(obj -> null != obj.getTjjg())
                .map(AtfxJyqkZbBaseVO::getTjjg).reduce(BigDecimal.ZERO, BigDecimal::add);
        if (yb.compareTo(zbSum) > 0) {
            rtn.add(new AtfxJyqkZbBaseVO("其他", yb.subtract(zbSum)));
        }

        return rtn;
    }

    /**
     * sql查询参数date转string
     * @param date
     * @return
     */
    private String d2sQueryParam(Date date) {
        return TlDateUtils.format(date, TlDateUtils.YYYY_MM);
    }

    /**
     * 商品或服务占比查询
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkJhxxSpOrFwZbxqVO> jhxxSpOrFwZbxqStep(AtfxJyqkJhxxSpOrFwZbxqDTO dto, AtfxGlsjDataTzModel model) {
        //构建dto
        AtfxJyqkJhxxSpOrFwZbxqDaoDTO qDto = new AtfxJyqkJhxxSpOrFwZbxqDaoDTO();
        this.processZbxqDaoListDto(qDto, dto);
        qDto.setDjxh(model.getDjxh());
        String type = dto.getType();
        if (StringUtils.isNotBlank(type)) {
            if ("sp".equals(type)) {
                qDto.setBmStart(AtfxJyqkJhxxZbEnum.SP_BM_START);
            } else {
                qDto.setBmStart(AtfxJyqkJhxxZbEnum.FW_BM_START);
            }

        }
        qDto.setGyssbh(dto.getGyssbh());

        if (null != dto.getPageNo() && null != dto.getPageSize()) {
            PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        }
        List<AtfxJyqkJhxxSpOrFwZbxqVO> rtn = atfxGlsjJyqkMapper.queryJhxxSpOrFwZbxqList(qDto);

        return rtn;
    }

    /**
     * 供应商占比数据查询
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkJhxxGysZbxqVO> jhxxGysZbxqStep(AtfxJyqkJhxxGysZbxqDTO dto, AtfxGlsjDataTzModel model) {
        //构建dto
        AtfxJyqkJhxxGysZbxqDaoDTO qDto = new AtfxJyqkJhxxGysZbxqDaoDTO();
        this.processZbxqDaoListDto(qDto, dto);
        qDto.setDjxh(model.getDjxh());
        qDto.setSphfwssflhbbm(dto.getSphfwssflhbbm());

        if (null != dto.getPageNo() && null != dto.getPageSize()) {
            PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        }
        List<AtfxJyqkJhxxGysZbxqVO> rtn = atfxGlsjJyqkMapper.queryJhxxGysZbxqList(qDto);

        return rtn;
    }

    /**
     * 计算同比( (当期-上期)*100/|上期| )
     * @param rtn 要赋值的集合
     * @param tbMap 同比上期对象map，key为keyFn
     * @param keyFn key属性名，要求value值为string
     * @param jsFn  计算属性名称，支持BigDecimal
     * @param tbFn  同比赋值属性名
     * @param <T>
     */
    private <T> void computeTb(List<T> rtn, Map<String, T> tbMap, String keyFn, String jsFn, String tbFn) {
        rtn.forEach(item -> {
            //keyValue为空，跳过
            String keyValue = (String) TlBeanUtils.getter(item, keyFn);
            if (StringUtils.isBlank(keyValue)) {
                return;
            }
            //分组总计数
            BigDecimal fzZj = (BigDecimal) TlBeanUtils.getter(item, jsFn);
            //同比数据对象
            Object tbVo = tbMap.get(keyValue);
            //同比分组总计数
            BigDecimal tbFzZj = null;
            //同比对象为null、同比分组总计数为null或0，直接赋值同比百分比值为当前 分组总计数
            if (null == tbVo || null == (tbFzZj = (BigDecimal) TlBeanUtils.getter(tbVo, jsFn)) || BigDecimal.ZERO.compareTo(tbFzZj) == 0) {
                TlBeanUtils.setter(item, tbFn, fzZj, BigDecimal.class);
                return;
            }
            //计算 (当期-上期)*100/|上期|
            BigDecimal tbNum = (fzZj.subtract(tbFzZj)).multiply(new BigDecimal("100")).divide(tbFzZj.abs(), 2, BigDecimal.ROUND_HALF_UP);
            TlBeanUtils.setter(item, tbFn, tbNum, BigDecimal.class);
        });
    }

    /**
     * 构建销售信息客户占比(带其他)
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkZbBaseVO> buildXsxxKhZb(AtfxJyqkXqBaseDTO dto, AtfxGlsjDataTzModel model) {
        //构建sql请求参数
        AtfxJyqkXsxxKhZbxqDaoDTO qDto = new AtfxJyqkXsxxKhZbxqDaoDTO();
        qDto.setNyStart(this.d2sQueryParam(dto.getFxqq()));
        qDto.setNyEnd(this.d2sQueryParam(dto.getFxqz()));
        qDto.setDjxh(model.getDjxh());
        //查询数据
        PageHelper.startPage(1, 11);
        List<AtfxJyqkXsxxKhZbxqVO> zbxqVoList = atfxGlsjJyqkMapper.queryXsxxKhZbxqList(qDto);
        //赋值到返回参数
        List<AtfxJyqkZbBaseVO> rtn = new ArrayList<>();
        AtfxJyqkZbBaseVO vo = null;
        for (AtfxJyqkXsxxKhZbxqVO g : zbxqVoList) {
            vo = new AtfxJyqkZbBaseVO();
            vo.setTjz(g.getKhmc());
            vo.setTjjg(g.getJeZb());
            rtn.add(vo);
        }
        //构建其他
        rtn = this.buildZbQt(rtn);

        return rtn;
    }

    /**
     * 构建销售信息商品占比(带其他)
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkZbBaseVO> buildXsxxSpZb(AtfxJyqkXqBaseDTO dto, AtfxGlsjDataTzModel model) {
        //构建sql请求参数
        AtfxJyqkXsxxSpZbxqDaoDTO qDto = new AtfxJyqkXsxxSpZbxqDaoDTO();
        qDto.setNyStart(this.d2sQueryParam(dto.getFxqq()));
        qDto.setNyEnd(this.d2sQueryParam(dto.getFxqz()));
        qDto.setDjxh(model.getDjxh());
        //查询数据
        PageHelper.startPage(1, 11);
        List<AtfxJyqkXsxxSpZbxqVO> zbxqVoList = atfxGlsjJyqkMapper.queryXsxxSpZbxqList(qDto);
        //赋值到返回参数
        List<AtfxJyqkZbBaseVO> rtn = new ArrayList<>();
        AtfxJyqkZbBaseVO vo = null;
        for (AtfxJyqkXsxxSpZbxqVO g : zbxqVoList) {
            vo = new AtfxJyqkZbBaseVO();
            vo.setTjz(g.getHwhyslwfwmc());
            vo.setTjjg(g.getJeZb());
            rtn.add(vo);
        }
        //构建其他
        rtn = this.buildZbQt(rtn);

        return rtn;
    }

    /**
     * 销售信息-客户占比数据查询
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkXsxxKhZbxqVO> xsxxKhZbxqStep(AtfxJyqkXsxxKhZbxqDTO dto, AtfxGlsjDataTzModel model) {
        //构建dto
        AtfxJyqkXsxxKhZbxqDaoDTO qDto = new AtfxJyqkXsxxKhZbxqDaoDTO();
        this.processZbxqDaoListDto(qDto, dto);
        qDto.setDjxh(model.getDjxh());
        qDto.setSphfwssflhbbm(dto.getSphfwssflhbbm());

        if (null != dto.getPageNo() && null != dto.getPageSize()) {
            PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        }
        List<AtfxJyqkXsxxKhZbxqVO> rtn = atfxGlsjJyqkMapper.queryXsxxKhZbxqList(qDto);

        return rtn;
    }

    /**
     * 销售信息-商品占比数据查询
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkXsxxSpZbxqVO> xsxxSpZbxqStep(AtfxJyqkXsxxSpZbxqDTO dto, AtfxGlsjDataTzModel model) {
        //构建dto
        AtfxJyqkXsxxSpZbxqDaoDTO qDto = new AtfxJyqkXsxxSpZbxqDaoDTO();
        this.processZbxqDaoListDto(qDto, dto);
        qDto.setDjxh(model.getDjxh());
        qDto.setKhmc(dto.getKhmc());

        if (null != dto.getPageNo() && null != dto.getPageSize()) {
            PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        }
        List<AtfxJyqkXsxxSpZbxqVO> rtn = atfxGlsjJyqkMapper.queryXsxxSpZbxqList(qDto);

        return rtn;
    }

    /**
     * 构建出口信息通用分类占比(带其他)
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkZbBaseVO> buildCkxxMulZb(AtfxJyqkXqBaseDTO dto, AtfxGlsjDataTzModel model, AtfxJyqkCkxxZbEnum enu) {
        //构建sql请求参数
        AtfxJyqkCkxxMulZbxqDaoDTO qDto = new AtfxJyqkCkxxMulZbxqDaoDTO();
        qDto.setNyStart(this.d2sQueryParam(dto.getFxqq()));
        qDto.setNyEnd(this.d2sQueryParam(dto.getFxqz()));
        qDto.setDjxh(model.getDjxh());
        qDto.setMulTable(enu.getMulTable());
        qDto.setBmCol(enu.getBmCol());
        qDto.setMcCol(enu.getMcCol());
        //查询数据
        PageHelper.startPage(1, 11);
        List<AtfxJyqkCkxxMulZbxqVO> zbxqVoList = atfxGlsjJyqkMapper.queryCkxxMulZbxqList(qDto);
        //赋值到返回参数
        List<AtfxJyqkZbBaseVO> rtn = new ArrayList<>();
        AtfxJyqkZbBaseVO vo = null;
        for (AtfxJyqkCkxxMulZbxqVO g : zbxqVoList) {
            vo = new AtfxJyqkZbBaseVO();
            vo.setTjz(g.getMc());
            vo.setTjjg(g.getCkeZb());
            rtn.add(vo);
        }
        //构建其他
        rtn = this.buildZbQt(rtn);

        return rtn;
    }

    /**
     * 构建出口信息出口商品占比(带其他)
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkZbBaseVO> buildCkxxCkspZb(AtfxJyqkXqBaseDTO dto, AtfxGlsjDataTzModel model) {
        //构建sql请求参数
        AtfxJyqkBaseDTO qDto = this.buildBaseDaoDtoOfZbxqByXqBase(dto, model);
        //查询数据
        PageHelper.startPage(1, 11);
        List<AtfxJyqkCkxxCkspZbxqVO> zbxqVoList = atfxGlsjJyqkMapper.queryCkxxCkspZbxqList(qDto);
        //赋值到返回参数
        List<AtfxJyqkZbBaseVO> rtn = new ArrayList<>();
        AtfxJyqkZbBaseVO vo = null;
        for (AtfxJyqkCkxxCkspZbxqVO g : zbxqVoList) {
            vo = new AtfxJyqkZbBaseVO();
            vo.setTjz(g.getMc());
            vo.setTjjg(g.getCkeZb());
            rtn.add(vo);
        }
        //构建其他
        rtn = this.buildZbQt(rtn);

        return rtn;
    }

    /**
     * 构建出口信息出口客户占比(带其他)
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkZbBaseVO> buildCkxxCkkhZb(AtfxJyqkXqBaseDTO dto, AtfxGlsjDataTzModel model) {
        //构建sql请求参数
        AtfxJyqkBaseDTO qDto = this.buildBaseDaoDtoOfZbxqByXqBase(dto, model);
        //查询数据
        PageHelper.startPage(1, 11);
        List<AtfxJyqkCkxxCkkhZbxqVO> zbxqVoList = atfxGlsjJyqkMapper.queryCkxxCkkhZbxqList(qDto);
        //赋值到返回参数
        List<AtfxJyqkZbBaseVO> rtn = new ArrayList<>();
        AtfxJyqkZbBaseVO vo = null;
        for (AtfxJyqkCkxxCkkhZbxqVO g : zbxqVoList) {
            vo = new AtfxJyqkZbBaseVO();
            vo.setTjz(g.getMc());
            vo.setTjjg(g.getCkeZb());
            rtn.add(vo);
        }
        //构建其他
        rtn = this.buildZbQt(rtn);

        return rtn;
    }

    /**
     * 构建基础的占比详情sql查询dto
     * @param dto
     * @param model
     * @return
     */
    private AtfxJyqkBaseDTO buildBaseDaoDtoOfZbxqByXqBase(AtfxJyqkXqBaseDTO dto, AtfxGlsjDataTzModel model) {
        AtfxJyqkBaseDTO qDto = new AtfxJyqkCkxxMulZbxqDaoDTO();
        qDto.setNyStart(this.d2sQueryParam(dto.getFxqq()));
        qDto.setNyEnd(this.d2sQueryParam(dto.getFxqz()));
        qDto.setDjxh(model.getDjxh());
        return qDto;
    }

    /**
     * 构建基础的占比详情sql查询dto
     * @param dto
     * @param model
     * @return
     */
    private AtfxJyqkBaseDTO buildBaseDaoDtoOfZbxqByXqBaseList(AtfxJyqkXqBaseListDTO dto, AtfxGlsjDataTzModel model) {
        AtfxJyqkBaseDTO qDto = new AtfxJyqkCkxxMulZbxqDaoDTO();
        qDto.setNyStart(this.d2sQueryParam(dto.getFxqq()));
        qDto.setNyEnd(this.d2sQueryParam(dto.getFxqz()));
        qDto.setDjxh(model.getDjxh());
        qDto.setGjzList(dto.getGjzList());
        return qDto;
    }

    /**
     * 出口信息-通用多分类占比数据查询
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkCkxxMulZbxqVO> ckxxMulZbxqStep(AtfxJyqkCkxxMulZbxqDTO dto, AtfxGlsjDataTzModel model) {
        AtfxJyqkCkxxZbEnum enu = AtfxJyqkCkxxZbEnum.getByCode(dto.getType());

        //构建dto
        AtfxJyqkCkxxMulZbxqDaoDTO qDto = new AtfxJyqkCkxxMulZbxqDaoDTO();
        this.processZbxqDaoListDto(qDto, dto);
        qDto.setDjxh(model.getDjxh());
        qDto.setMulTable(enu.getMulTable());
        qDto.setBmCol(enu.getBmCol());
        qDto.setMcCol(enu.getMcCol());

        if (null != dto.getPageNo() && null != dto.getPageSize()) {
            PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        }
        List<AtfxJyqkCkxxMulZbxqVO> rtn = atfxGlsjJyqkMapper.queryCkxxMulZbxqList(qDto);

        return rtn;
    }

    /**
     * 出口信息-出口商品占比数据查询
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkCkxxCkspZbxqVO> ckxxCkspZbxqStep(AtfxJyqkXqBaseListDTO dto, AtfxGlsjDataTzModel model) {
        //构建dto
        AtfxJyqkBaseDTO qDto = this.buildBaseDaoDtoOfZbxqByXqBaseList(dto, model);

        if (null != dto.getPageNo() && null != dto.getPageSize()) {
            PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        }
        List<AtfxJyqkCkxxCkspZbxqVO> rtn = atfxGlsjJyqkMapper.queryCkxxCkspZbxqList(qDto);

        return rtn;
    }

    /**
     * 出口信息-出口客户占比数据查询
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkCkxxCkkhZbxqVO> ckxxCkkhZbxqStep(AtfxJyqkXqBaseListDTO dto, AtfxGlsjDataTzModel model) {
        //构建dto
        AtfxJyqkBaseDTO qDto = this.buildBaseDaoDtoOfZbxqByXqBaseList(dto, model);

        if (null != dto.getPageNo() && null != dto.getPageSize()) {
            PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        }
        List<AtfxJyqkCkxxCkkhZbxqVO> rtn = atfxGlsjJyqkMapper.queryCkxxCkkhZbxqList(qDto);

        return rtn;
    }

    /**
     * 加工同比查询sql的dto
     * @param dto1
     * @param gjzList
     */
    private void processTbListDto(AtfxJyqkXqBaseListDTO dto1, List<String> gjzList) {
        dto1.setFxqq(TlDateUtils.addTime(dto1.getFxqq(), Calendar.YEAR, -1));
        dto1.setFxqz(TlDateUtils.addTime(dto1.getFxqz(), Calendar.YEAR, -1));
        dto1.setGjzList(gjzList);
        dto1.setPageNo(null);
        dto1.setPageSize(null);
    }

    /**
     * 加工占比详情sql查询dto
     * @param qDto
     * @param dto
     */
    private void processZbxqDaoListDto(AtfxJyqkBaseDTO qDto, AtfxJyqkXqBaseListDTO dto) {
        qDto.setNyStart(this.d2sQueryParam(dto.getFxqq()));
        qDto.setNyEnd(this.d2sQueryParam(dto.getFxqz()));
        qDto.setGjzList(dto.getGjzList());
    }

    /**
     * 构建退税信息出口商品占比(带其他)
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkZbBaseVO> buildTsxxCkspZb(AtfxJyqkXqBaseDTO dto, AtfxGlsjDataTzModel model) {
        //构建sql请求参数
        AtfxJyqkBaseDTO qDto = this.buildBaseDaoDtoOfZbxqByXqBase(dto, model);
        //查询数据
        PageHelper.startPage(1, 11);
        List<AtfxJyqkTsxxCkspZbxqVO> zbxqVoList = atfxGlsjJyqkMapper.queryTsxxCkspZbxqList(qDto);
        //赋值到返回参数
        List<AtfxJyqkZbBaseVO> rtn = new ArrayList<>();
        AtfxJyqkZbBaseVO vo = null;
        for (AtfxJyqkTsxxCkspZbxqVO g : zbxqVoList) {
            vo = new AtfxJyqkZbBaseVO();
            vo.setTjz(g.getCkspmc());
            vo.setTjjg(g.getZb());
            rtn.add(vo);
        }
        //构建其他
        rtn = this.buildZbQt(rtn);

        return rtn;
    }

    /**
     * 构建退税信息供货商占比(带其他)
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkZbBaseVO> buildTsxxGhsZb(AtfxJyqkXqBaseDTO dto, AtfxGlsjDataTzModel model) {
        //构建sql请求参数
        AtfxJyqkBaseDTO qDto = this.buildBaseDaoDtoOfZbxqByXqBase(dto, model);
        //查询数据
        PageHelper.startPage(1, 11);
        List<AtfxJyqkTsxxGhsZbxqVO> zbxqVoList = atfxGlsjJyqkMapper.queryTsxxGhsZbxqList(qDto);

        //赋值到返回参数
        List<AtfxJyqkZbBaseVO> rtn = new ArrayList<>();
        AtfxJyqkZbBaseVO vo = null;
        for (AtfxJyqkTsxxGhsZbxqVO g : zbxqVoList) {
            vo = new AtfxJyqkZbBaseVO();
            vo.setTjz(g.getGysmc());
            vo.setTjjg(g.getZb());
            rtn.add(vo);
        }
        //构建其他
        rtn = this.buildZbQt(rtn);

        return rtn;
    }

    /**
     * 构建退税信息货源地占比(带其他)
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkZbBaseVO> buildTsxxHydZb(AtfxJyqkXqBaseDTO dto, AtfxGlsjDataTzModel model) {
        //构建sql请求参数
        AtfxJyqkBaseDTO qDto = this.buildBaseDaoDtoOfZbxqByXqBase(dto, model);
        //查询数据
        PageHelper.startPage(1, 11);
        List<AtfxJyqkTsxxHydZbxqVO> zbxqVoList = atfxGlsjJyqkMapper.queryTsxxHydZbxqList(qDto);

        //获取税务机关名称
        if (!CollectionUtils.isEmpty(zbxqVoList)) {
            this.convertOfTsxxHydZbxq(zbxqVoList);
        }

        //赋值到返回参数
        List<AtfxJyqkZbBaseVO> rtn = new ArrayList<>();
        AtfxJyqkZbBaseVO vo = null;
        for (AtfxJyqkTsxxHydZbxqVO g : zbxqVoList) {
            vo = new AtfxJyqkZbBaseVO();
            vo.setTjz(g.getSwjgMc());
            vo.setTjjg(g.getZb());
            rtn.add(vo);
        }
        //构建其他
        rtn = this.buildZbQt(rtn);

        return rtn;
    }

    /**
     * 字典转换：退税信息-货源地占比详情
     * @param rtn
     */
    private void convertOfTsxxHydZbxq(List<AtfxJyqkTsxxHydZbxqVO> rtn) {
        if (CollectionUtils.isEmpty(rtn)) {
            return;
        }
        List<String> swjgdmList = rtn.stream().map(AtfxJyqkTsxxHydZbxqVO::getSwjgDm).collect(Collectors.toList());
        Map<String, String> swjgMap = tlAdminAccessService.querySwjgMcBySwjgDm(swjgdmList);
        rtn.forEach(g -> {
            if(g.getSwjgDm()!=null && g.getSwjgDm().contains("-")){
                String[] split = g.getSwjgDm().split("-");
                g.setSwjgDm(split[0]);
                g.setSwjgMc(split[1]);
            }else {
                String swjgmc = StringUtils.isBlank(swjgmc = swjgMap.get(g.getSwjgDm())) ? g.getSwjgDm() : swjgmc;
                g.setSwjgMc(swjgmc);
            }
        });
    }

    /**
     * 构建收汇信息收汇国别占比(带其他)
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkZbBaseVO> buildShxxShgbZb(AtfxJyqkXqBaseDTO dto, AtfxGlsjDataTzModel model) {
        //构建sql请求参数
        AtfxJyqkBaseDTO qDto = this.buildBaseDaoDtoOfZbxqByXqBase(dto, model);
        //查询数据
        PageHelper.startPage(1, 11);
        List<AtfxJyqkShxxShgbZbxqVO> zbxqVoList = atfxGlsjJyqkMapper.queryShxxShgbZbxqList(qDto);

        //字典转换
        this.convertOfGbdqVoList(zbxqVoList, "hggjhdqszDm", "hggjhdqszMc");

        //赋值到返回参数
        List<AtfxJyqkZbBaseVO> rtn = new ArrayList<>();
        AtfxJyqkZbBaseVO vo = null;
        for (AtfxJyqkShxxShgbZbxqVO g : zbxqVoList) {
            vo = new AtfxJyqkZbBaseVO();
            vo.setTjz(g.getHggjhdqszMc());
            vo.setTjjg(g.getZb());
            rtn.add(vo);
        }
        //构建其他
        rtn = this.buildZbQt(rtn);

        return rtn;
    }

    /**
     * 构建收汇信息收汇币种占比(带其他)
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkZbBaseVO> buildShxxShbzZb(AtfxJyqkXqBaseDTO dto, AtfxGlsjDataTzModel model) {
        //构建sql请求参数
        AtfxJyqkBaseDTO qDto = this.buildBaseDaoDtoOfZbxqByXqBase(dto, model);
        //查询数据
        PageHelper.startPage(1, 11);
        List<AtfxJyqkShxxShbzZbxqVO> zbxqVoList = atfxGlsjJyqkMapper.queryShxxShbzZbxqList(qDto);

        //赋值到返回参数
        List<AtfxJyqkZbBaseVO> rtn = new ArrayList<>();
        AtfxJyqkZbBaseVO vo = null;
        for (AtfxJyqkShxxShbzZbxqVO g : zbxqVoList) {
            vo = new AtfxJyqkZbBaseVO();
            vo.setTjz(g.getCkshhbzmDm());
            vo.setTjjg(g.getZb());
            rtn.add(vo);
        }
        //构建其他
        rtn = this.buildZbQt(rtn);

        return rtn;
    }

    /**
     * 收汇信息-收汇国别占比数据查询
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkShxxShgbZbxqVO> shxxShgbZbxqStep(AtfxJyqkXqBaseListDTO dto, AtfxGlsjDataTzModel model) {
        //构建dto
        AtfxJyqkBaseDTO qDto = this.buildBaseDaoDtoOfZbxqByXqBaseList(dto, model);

        if (null != dto.getPageNo() && null != dto.getPageSize()) {
            PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        }
        List<AtfxJyqkShxxShgbZbxqVO> rtn = atfxGlsjJyqkMapper.queryShxxShgbZbxqList(qDto);

        return rtn;
    }


    /**
     * 收汇信息-收汇币种占比数据查询
     * @param dto
     * @param model
     * @return
     */
    private List<AtfxJyqkShxxShbzZbxqVO> shxxShbzZbxqStep(AtfxJyqkXqBaseListDTO dto, AtfxGlsjDataTzModel model) {
        //构建dto
        AtfxJyqkBaseDTO qDto = this.buildBaseDaoDtoOfZbxqByXqBaseList(dto, model);

        if (null != dto.getPageNo() && null != dto.getPageSize()) {
            PageHelper.startPage(dto.getPageNo(), dto.getPageSize());
        }
        List<AtfxJyqkShxxShbzZbxqVO> rtn = atfxGlsjJyqkMapper.queryShxxShbzZbxqList(qDto);

        return rtn;
    }

    /**
     * 进货信息-供应商占比详情字典转换
     * @param list
     */
    private void convertOfJhxxGysZbxqVoList(List<AtfxJyqkJhxxGysZbxqVO> list) {
        //默认字典转换
        this.convertListDefault(list);
    }

    /**
     * 进货信息-供应商占比详情字典转换
     * @param list
     */
    private void convertOfCkxxCkkhZbxqVoList(List<AtfxJyqkCkxxCkkhZbxqVO> list) {
        //转换国别地区（存在税务机关代码或国外国别代码）
        List<String> gbdmList = new ArrayList<>();
        List<String> swjgdmList = new ArrayList<>();
        list.forEach(item -> {
            String dm = item.getGmfGbdq();
            if (StringUtils.isBlank(dm)) {
                return;
            }
            dm = dm.trim();
            if (dm.length() == 11) {
                swjgdmList.add(dm);
            } else {
                gbdmList.add(dm);
            }
        });

        Map<String, String> swjgMap = tlAdminAccessService.querySwjgMcBySwjgDm(swjgdmList);
        Map<String, String> gbdqMap = tlAdminAccessService.queryGbcodeMcByDm(gbdmList);
        list.forEach(g -> {
            String dm = g.getGmfGbdq();
            if (StringUtils.isBlank(dm)) {
                return;
            }
            dm = dm.trim();
            if (dm.length() == 11) {
                g.setGmfGbdqMc(swjgMap.get(dm));
            } else {
                g.setGmfGbdqMc(gbdqMap.get(dm));
            }
        });

    }


    /**
     * 默认的字典转换
     * @param list
     */
    private void convertListDefault(List<?> list) {
        AtfxGlsjJyqkServiceImpl proxy = (AtfxGlsjJyqkServiceImpl) AopContext.currentProxy();
        proxy.transferDictCode2Name(list);
    }

    /**
     * 转换国别地区
     * @param list
     * @param kn
     * @param vn
     */
    private void convertOfGbdqVoList(List<?> list, String kn, String vn) {
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        List<String> gbcodeList = list.stream().map(item -> (String)TlBeanUtils.getter(item, kn)).collect(Collectors.toList());


        Map<String, String> map = tlAdminAccessService.queryGbcodeMcByDm(gbcodeList);
        list.forEach(g -> {
            String mc = map.get((String)TlBeanUtils.getter(g, kn));
            TlBeanUtils.setter(g, vn, mc, String.class);
        });
    }


}
