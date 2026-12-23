package com.tl.bjts.swgl.glfw.service.impl;


import com.tl.bjts.swgl.glfw.dao.*;
import com.tl.bjts.swgl.glfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.glfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.ResultCode;
import com.tl.bjts.swgl.glfw.model.domain.*;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JcfxDmHyProfile;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglDmYwflProfile;
import com.tl.bjts.swgl.glfw.model.dto.JkglZbglDTO;
import com.tl.bjts.swgl.glfw.model.dto.TblListDTO;
import com.tl.bjts.swgl.glfw.model.vo.JkmZbgl.JkmYcffMxVo;
import com.tl.bjts.swgl.glfw.model.vo.JkmZbgl.NsrJkmVo;
import com.tl.bjts.swgl.glfw.utils.FilterEmptyStrUtil;
import com.tl.bjts.swgl.glfw.utils.TlConst;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import com.tl.bjts.swgl.glfw.utils.TransLineAndHumpUtil;
import com.tl.common.ext.model.BaseListDTO;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.CommonUtils;
import com.tl.common.ext.utils.TlBeanUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tk.mybatis.mapper.entity.Example;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import static com.tl.bjts.swgl.glfw.utils.TlConst.*;

/**
 * 健康码指标管理服务
 */
@Service
public class JkmZbglServiceImpl {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    TlMapper tlMapper;

    @Autowired
    CommonService commonService;

    @Autowired
    JkglPzDsModelMapper jkglPzDsModelMapper;

    @Autowired
    private JkglPzTblModelMapper jkglPzTblModelMapper;

    @Autowired
    private JkglPzMetaModelMapper jkglPzMetaModelMapper;

    @Autowired
    private JkglPzZbuModelMapper jkglPzZbuModelMapper;

    @Autowired
    private JkglPzZbModelMapper jkglPzZbModelMapper;

    @Autowired
    private JkglPzZbYcffModelMapper jkglPzZbYcffModelMapper;

    @Autowired
    private JkglPzZbYcffSwjgModelMapper ycffSwjgModelMapper;

    @Autowired
    private JkglPzZbCsModelMapper jkglPzZbCsModelMapper;

    @Autowired
    private JkglPzZbCsSwjgModelMapper zbCsSwjgModelMapper;

    @Autowired
    private JkglPzJkmModelMapper jkglPzJkmModelMapper;

    @Autowired
    private JkglDmYwflProfileMapper jkglDmYwflProfileMapper;

    @Autowired
    private JcfxDmHyProfileMapper jcfxDmHyProfileMapper;

    @Resource
    private CommonUtils commonUtils;


    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List queryZbyList(BaseListDTO dto) {
        dto = orderSqlHandle(dto);
        commonUtils.setPageParam(dto);

        Example example = new Example(JkglPzDsModel.class);
        example.setOrderByClause("SHOWORDER");
        return jkglPzDsModelMapper.selectByExample(example);

    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void updateZbyData(JkglPzDsModel jkglPzDsModel) {

        if(StringUtils.isEmpty(jkglPzDsModel.getDsId())){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }

        JkglPzDsModel pzDsModel = jkglPzDsModelMapper.selectByPrimaryKey(jkglPzDsModel.getDsId());

        if(pzDsModel==null){
            jkglPzDsModelMapper.insert(jkglPzDsModel);
        }else {
            jkglPzDsModelMapper.updateByPrimaryKeySelective(jkglPzDsModel);
        }

    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void delZbyData(JkglPzDsModel jkglPzDsModel) {

        if(StringUtils.isEmpty(jkglPzDsModel.getDsId())){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }


        jkglPzDsModelMapper.deleteByPrimaryKey(jkglPzDsModel);
    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<JkglPzTblModel> queryTblList(TblListDTO dto) {
        //dto = orderSqlHandle(dto);
        commonUtils.setPageParam(dto);
        try{
            //过滤参数中的空字符串
            FilterEmptyStrUtil<TblListDTO> util = new FilterEmptyStrUtil<>();
            dto = util.changeEmptyStr2Null(dto);
            JkglPzTblModel param = new JkglPzTblModel();
            TlBeanUtils.copyPropertiesIgnoreNull(dto,param);
            //return jkglPzTblModelMapper.select(param);
            return jkglPzTblModelMapper.queryTblList(param);
        }catch (Exception e){
            logger.error("数据表查询出错：" + e.getMessage());
            throw new BusinessException("数据表查询出错");
        }
    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void updateTblData(JkglPzTblModel jkglPzTblModel) {

        if(StringUtils.isEmpty(jkglPzTblModel.getDsId())
                || StringUtils.isEmpty(jkglPzTblModel.getTablename())){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }

        if("1".equals(jkglPzTblModel.getAction())){
            JkglPzTblModel pzTblModel = jkglPzTblModelMapper.selectByPrimaryKey(jkglPzTblModel);
            if(null != pzTblModel){
                throw new BusinessException("该数据表已存在");
            }
        }
        if("1".equals(jkglPzTblModel.getAction())){
            jkglPzTblModelMapper.insert(jkglPzTblModel);
        }else if("2".equals(jkglPzTblModel.getAction())) {
            jkglPzTblModelMapper.updateByPrimaryKey(jkglPzTblModel);
        }
    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void delTblData(JkglPzTblModel jkglPzTblModel) {

        if(StringUtils.isEmpty(jkglPzTblModel.getDsId())
                || StringUtils.isEmpty(jkglPzTblModel.getTablename())){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }



        jkglPzTblModelMapper.deleteByPrimaryKey(jkglPzTblModel);
    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List queryFieldList(JkglZbglDTO dto) {

        //dto = orderSqlHandle(dto);
        commonUtils.setPageParam(dto);
        //过滤参数中的空字符串
        FilterEmptyStrUtil<JkglZbglDTO> util = new FilterEmptyStrUtil<>();
        dto = util.changeEmptyStr2Null(dto);
        JkglPzMetaModel param = new JkglPzMetaModel();
        TlBeanUtils.copyPropertiesIgnoreNull(dto,param);
        //return jkglPzMetaModelMapper.select(param);
        return jkglPzMetaModelMapper.queryMetaList(param);

    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void updateFieldData(JkglPzMetaModel jkglPzFieldModel) {

        if(StringUtils.isEmpty(jkglPzFieldModel.getDsId())
                || StringUtils.isEmpty(jkglPzFieldModel.getTablename())
                || StringUtils.isEmpty(jkglPzFieldModel.getFieldname())){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }

        if("1".equals(jkglPzFieldModel.getAction())){
            JkglPzMetaModel pzFiledModel = jkglPzMetaModelMapper.selectByPrimaryKey(jkglPzFieldModel);
            if(null != pzFiledModel){
                throw new BusinessException("该数据项已存在");
            }
        }

        if("1".equals(jkglPzFieldModel.getAction())){
            jkglPzMetaModelMapper.insert(jkglPzFieldModel);
        }else {
            jkglPzMetaModelMapper.updateByPrimaryKey(jkglPzFieldModel);
        }
    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void delFieldData(JkglPzMetaModel jkglPzFieldModel) {

        if(StringUtils.isEmpty(jkglPzFieldModel.getDsId())
                || StringUtils.isEmpty(jkglPzFieldModel.getTablename())
                || StringUtils.isEmpty(jkglPzFieldModel.getFieldname())){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }

        jkglPzMetaModelMapper.deleteByPrimaryKey(jkglPzFieldModel);
    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List queryZbuList(JkglZbglDTO dto) {

        dto = orderSqlHandle(dto);
        commonUtils.setPageParam(dto);
        //过滤参数中的空字符串
        FilterEmptyStrUtil<JkglZbglDTO> util = new FilterEmptyStrUtil<>();
        dto = util.changeEmptyStr2Null(dto);
        JkglPzZbuModel param = new JkglPzZbuModel();
        TlBeanUtils.copyPropertiesIgnoreNull(dto,param);

        List<JkglPzZbuModel> list = jkglPzZbuModelMapper.select(param);
        list = translateQueryZbu(list);

        return list;
    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void updateZbuData(JkglPzZbuModel jkglPzZbuModel) {

        if(StringUtils.isEmpty(jkglPzZbuModel.getZbuId())){
            Long val = commonService.nextVal("JKGL_PZ_ZBU");
            jkglPzZbuModel.setZbuId(val.toString());
            jkglPzZbuModelMapper.insert(jkglPzZbuModel);
        }else {
            jkglPzZbuModelMapper.updateByPrimaryKey(jkglPzZbuModel);
        }

    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void delZbuData(JkglPzZbuModel jkglPzZbuModel) {

        if(StringUtils.isEmpty(jkglPzZbuModel.getZbuId())){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }

        jkglPzZbuModelMapper.deleteByPrimaryKey(jkglPzZbuModel);
    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List queryZbList(JkglZbglDTO dto) {
        dto = orderSqlHandle(dto);
        commonUtils.setPageParam(dto);
        try{
            //过滤参数中的空字符串
            FilterEmptyStrUtil<JkglZbglDTO> util = new FilterEmptyStrUtil<>();
            dto = util.changeEmptyStr2Null(dto);
            JkglPzZbModel param = new JkglPzZbModel();
            TlBeanUtils.copyPropertiesIgnoreNull(dto,param);
            //List<JkglPzZbModel> list = jkglPzZbModelMapper.select(param);
            List<JkglPzZbModel> list = tlMapper.selectJkglPzZbList(param);
            //翻译字段对应的代码值
            list = translate(list);
            return list;
        }catch (Exception e){
            logger.error("指标配置列表查询出错：" + e.getMessage());
            throw new BusinessException("指标配置列表查询出错");
        }


    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void updateZbData(JkglPzZbModel jkglPzZbModel) {

        //新增操作
        if(OPERATION_INSERT.equals(jkglPzZbModel.getOperation())){
            JkglPzZbModel model = jkglPzZbModelMapper.selectByPrimaryKey(jkglPzZbModel.getZbId());
            if(null != model){
                throw new BusinessException("该指标标识已存在，请重新输入");
            }
            jkglPzZbModelMapper.insert(jkglPzZbModel);
        }else if(OPERATION_UPDATE.equals(jkglPzZbModel.getOperation())){
            //修改操作
            jkglPzZbModelMapper.updateByPrimaryKey(jkglPzZbModel);
        }
    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void delZbData(JkglPzZbModel jkglPzZbModel) {

        if(StringUtils.isEmpty(jkglPzZbModel.getZbId())){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }

        jkglPzZbModelMapper.deleteByPrimaryKey(jkglPzZbModel);
    }

    /**
     * 查询税务机关配置异常赋分情况
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List queryZbYcffList(JkglZbglDTO dto) {

        dto = orderSqlHandle(dto);
        commonUtils.setPageParam(dto);
        String swjgDm = commonService.getCurrentUser().getSwjgDm();

        return tlMapper.selectZbYcffSwjgList(swjgDm,dto.getZbId());

    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void updateZbYcffData(JkglPzZbYcffModel jkglPzZbYcffModel) {

        if(StringUtils.isEmpty(jkglPzZbYcffModel.getZbId())){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }

        try{
            JkglPzZbYcffModel pzZbYcffModel = jkglPzZbYcffModelMapper.selectByPrimaryKey(jkglPzZbYcffModel);

            if(pzZbYcffModel==null){
                BigDecimal val = queryZbYcffMaxXh(jkglPzZbYcffModel);
                jkglPzZbYcffModel.setXh(val);
                jkglPzZbYcffModelMapper.insert(jkglPzZbYcffModel);
            }else {
                jkglPzZbYcffModelMapper.updateByPrimaryKey(jkglPzZbYcffModel);
            }
        }catch (Exception e){
            logger.error("指标异常赋分配置出错：",e.getMessage());
            throw new BusinessException("指标异常赋分配置出错");
        }
    }

    /**
     * 删除异常赋分配置以及关联税局配置项
     * @param jkglPzZbYcffModel
     */
    public void delZbYcffData(JkglPzZbYcffModel jkglPzZbYcffModel) {

        if(StringUtils.isEmpty(jkglPzZbYcffModel.getZbId())
                || jkglPzZbYcffModel.getXh()==null){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        JkmZbglServiceImpl service = (JkmZbglServiceImpl) AopContext.currentProxy();
        service.delZbYcffDataDb(jkglPzZbYcffModel);

    }

    /**
     * 删除异常赋分配置以及关联税局配置项（数据库处理）
     * @param jkglPzZbYcffModel
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    @Transactional
    public void delZbYcffDataDb(JkglPzZbYcffModel jkglPzZbYcffModel) {

        jkglPzZbYcffModelMapper.deleteByPrimaryKey(jkglPzZbYcffModel);

        JkglPzZbYcffSwjgModel delObjCon = new JkglPzZbYcffSwjgModel();
        delObjCon.setZbId(jkglPzZbYcffModel.getZbId());
        delObjCon.setXh(jkglPzZbYcffModel.getXh());
        ycffSwjgModelMapper.delete(delObjCon);

    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void updateYcffSwjgData(JkglPzZbYcffSwjgModel ycffSwjgModel) {

        String swjgDm = commonService.getCurrentUser().getSwjgDm();

        if(StringUtils.isEmpty(ycffSwjgModel.getZbId())
                || ycffSwjgModel.getXh()==null){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }

        ycffSwjgModel.setSwjgDm(swjgDm);

        JkglPzZbYcffSwjgModel zbYcffSwjgModel = ycffSwjgModelMapper.selectByPrimaryKey(ycffSwjgModel);

        if(zbYcffSwjgModel==null){
            ycffSwjgModelMapper.insert(ycffSwjgModel);
        }else {
            ycffSwjgModelMapper.updateByPrimaryKey(ycffSwjgModel);
        }

    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List queryZbCsList(JkglZbglDTO dto) {

        dto = orderSqlHandle(dto);
        commonUtils.setPageParam(dto);
        String swjgDm = commonService.getCurrentUser().getSwjgDm();

        return tlMapper.selectZbCsSwjgList(swjgDm,dto.getZbId());
    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void updateZbCsData(JkglPzZbCsModel jkglPzZbCsModel) {

        if(StringUtils.isEmpty(jkglPzZbCsModel.getZbId())
                || StringUtils.isEmpty(jkglPzZbCsModel.getCsbm())){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }

        //新增操作
        if(OPERATION_INSERT.equals(jkglPzZbCsModel.getOperation())){
            JkglPzZbCsModel model = jkglPzZbCsModelMapper.selectByPrimaryKey(jkglPzZbCsModel.getCsbm());
            if(null != model){
                throw new BusinessException("该指标标识已存在，请重新输入");
            }
            jkglPzZbCsModelMapper.insert(jkglPzZbCsModel);
        }else if(OPERATION_UPDATE.equals(jkglPzZbCsModel.getOperation())){
            //修改操作
            jkglPzZbCsModelMapper.updateByPrimaryKey(jkglPzZbCsModel);
        }
    }

    /**
     * 删除指标参数配置及关联配置
     * @param jkglPzZbCsModel
     */
    public void delZbCsData(JkglPzZbCsModel jkglPzZbCsModel) {

        if(StringUtils.isEmpty(jkglPzZbCsModel.getCsbm())){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        JkmZbglServiceImpl service = (JkmZbglServiceImpl) AopContext.currentProxy();
        service.delZbCsDataDb(jkglPzZbCsModel);
    }

    /**
     * 删除指标参数配置及关联配置（数据库处理）
     * @param jkglPzZbCsModel
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    @Transactional
    public void delZbCsDataDb(JkglPzZbCsModel jkglPzZbCsModel) {

        jkglPzZbCsModelMapper.deleteByPrimaryKey(jkglPzZbCsModel);

        JkglPzZbCsSwjgModel jkglPzZbCsSwjgModel = new JkglPzZbCsSwjgModel();
        jkglPzZbCsSwjgModel.setCsbm(jkglPzZbCsModel.getCsbm());

        zbCsSwjgModelMapper.delete(jkglPzZbCsSwjgModel);
    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void updateCsSwjgData(JkglPzZbCsSwjgModel csSwjgModel) {

        String swjgDm = commonService.getCurrentUser().getSwjgDm();

        if(StringUtils.isEmpty(csSwjgModel.getCsbm())){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }

        csSwjgModel.setSwjgDm(swjgDm);

        JkglPzZbCsSwjgModel zbCsSwjgModel = zbCsSwjgModelMapper.selectByPrimaryKey(csSwjgModel);

        if(zbCsSwjgModel==null){
            zbCsSwjgModelMapper.insert(csSwjgModel);
        }else {
            zbCsSwjgModelMapper.updateByPrimaryKey(csSwjgModel);
        }
    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<NsrJkmVo> queryQyjkmList(JkglZbglDTO dto) {

        commonUtils.setPageParam(dto);
        //dto = orderSqlHandle(dto);
        /*commonUtils.setPageParam(dto);
        String qxdm = commonService.getQxdm();

        dto.setQxdm(qxdm);*/
        if(StringUtils.isBlank(dto.getSwjg_dm())){
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getCurrentUser().getSwjgDm()));
        }else {
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(dto.getSwjg_dm()));
        }
        try{
            List<NsrJkmVo> list = tlMapper.selectQyjkmList(dto);
            if(!CollectionUtils.isEmpty(list)){
                giveColor(list);
            }
            return list;
        }catch (Exception e){
            logger.error("企业健康码查询出错：" + e.getMessage());
            throw new BusinessException("企业健康码查询出错");
        }

    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List queryQyjkmHistoryList(JkglZbglDTO dto) {

        String qxdm = commonService.getQxdm();

        dto.setQxdm(qxdm);

        List<NsrJkmVo> list = tlMapper.selectQyjkmHistoryList(dto);

        if(!CollectionUtils.isEmpty(list)){
            giveColor(list);
        }
        return list;
    }

    /**
     * 企业健康码赋分明细查询
     * @param dto
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<JkmYcffMxVo> queryQyjkmMxList(JkglZbglDTO dto) {

        return tlMapper.selectQyjkmMxList(dto);

    }

    /**
     * 健康码配置表查询
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<JkglPzJkmModel> queryQyjkmpzList(String tsjsfs) {

        Example ep = new Example(JkglPzJkmModel.class);
        Example.Criteria criteria = ep.createCriteria();
        criteria.andEqualTo("tsjsfs",tsjsfs);

        ep.setOrderByClause("ywfl_dm");

        return jkglPzJkmModelMapper.selectByExample(ep);
    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void updateJkmPzData(List<JkglPzJkmModel> list) {

        for (JkglPzJkmModel pzJkmModel : list) {
            jkglPzJkmModelMapper.updateByPrimaryKeySelective(pzJkmModel);
        }

    }

    /**
     * 查询业务分类信息
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<JkglDmYwflProfile> getYwfl(){
        try{
            List<JkglDmYwflProfile> list = jkglDmYwflProfileMapper.selectAll();
            return list;
        }catch (Exception e){
            logger.error("查询业务分类信息失败：" + e);
            throw new BusinessException("查询业务分类信息失败");
        }
    }

    /**
     * 查询行业分类信息
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    private List<JcfxDmHyProfile> getHy(){
        try{
            //获取一级行业的所有代码
            Example example = new Example(JcfxDmHyProfile.class);
            Example.Criteria criteria = example.createCriteria();
            criteria.andEqualTo("pid","0");
            List<String> firstDmStr = jcfxDmHyProfileMapper
                    .selectByExample(example).stream()
                    .map(JcfxDmHyProfile::getHyDm)
                    .collect(Collectors.toList());
            String s = firstDmStr.stream().collect(Collectors.joining(","));
            //获取所有的二级行业
            Example example1 = new Example(JcfxDmHyProfile.class);
            Example.Criteria criteria1 = example1.createCriteria();
            criteria1.andIn("pid",firstDmStr);
            List<JcfxDmHyProfile> list = jcfxDmHyProfileMapper.selectByExample(example1);
            return list;
        }catch (Exception e){
            logger.error("查询行业分类信息失败：" + e);
            throw new BusinessException("查询行业分类信息失败");
        }
    }

    /**
     * 翻译字段代码值
     * @param list
     * @return
     */
    private List<JkglPzZbModel> translate(List<JkglPzZbModel> list){
        if(!CollectionUtils.isEmpty(list)){
            //查询业务分类信息
            List<JkglDmYwflProfile> ywflList = getYwfl();
            Map<String,String> ywflMap = ywflList.stream()
                    .collect(Collectors.toMap(
                            JkglDmYwflProfile::getYwflDm,JkglDmYwflProfile::getYwflJc));
            //查询行业分类信息
            /*List<JcfxDmHyProfile> hyList = getHy();
            Map<String,String> hyMap = hyList.stream()
                    .collect(Collectors.toMap(
                            JcfxDmHyProfile::getHyDm,JcfxDmHyProfile::getHyMc));*/
            list.forEach(obj -> {
                //翻译业务分类
                if(StringUtils.isNotEmpty(obj.getYwflDm())){
                    /*List<String> objYwfl = Arrays.asList(obj.getYwflDm().split(","));
                    StringBuffer ywfl = new StringBuffer("");
                    objYwfl.forEach(item -> ywfl.append(ywflMap.get(item)).append(","));
                    obj.setYwflDmName(ywfl.toString().substring(0,ywfl.length()-1));*/
                    obj.setYwflDmName(ywflMap.get(obj.getYwflDm()));
                }
                //翻译行业分类
                /*if(StringUtils.isNotEmpty(obj.getApplyHy())){
                    List<String> objHy = Arrays.asList(obj.getApplyHy().split(","));
                    StringBuffer hy = new StringBuffer("");
                    objHy.forEach(item -> hy.append(hyMap.get(item)).append(","));
                    obj.setApplyHyName(hy.toString().substring(0,hy.length()-1));
                }*/
            });
        }
        return list;
    }

    /**
     * 指标数据源-导出(翻译)
     * @param list
     * @return
     */
    public List<JkglPzDsModel> translateDs(List<JkglPzDsModel> list){
        if(CollectionUtils.isEmpty(list)){
            return list;
        }
        list.forEach(obj -> {
            obj.setYxbz(YXBZ.get(obj.getYxbz()));
        });
        return list;
    }

    /**
     * 指标数据表-导出(翻译)
     * @param list
     * @return
     */
    public List<JkglPzTblModel> translateTbl(List<JkglPzTblModel> list){
        if(CollectionUtils.isEmpty(list)){
            return list;
        }
        list.forEach(obj -> {
            obj.setIsDict(SHI_FOU_YN.get(obj.getIsDict()));
            obj.setYxbz(YXBZ.get(obj.getYxbz()));
        });
        return list;
    }

    /**
     * 指标数据项-导出(翻译)
     * @param list
     * @return
     */
    public List<JkglPzMetaModel> translateField(List<JkglPzMetaModel> list){
        if(CollectionUtils.isEmpty(list)){
            return list;
        }
        list.forEach(obj -> {
            obj.setDatatype(DATA_TYPE.get(obj.getDatatype()));
            obj.setShowformat(SHOW_FORMAT.get(obj.getShowformat()));
            obj.setYxbz(YXBZ.get(obj.getYxbz()));
        });
        return list;
    }


    /**
     * 指标元配置-查询(翻译)
     * @param list
     * @return
     */
    public List<JkglPzZbuModel> translateQueryZbu(List<JkglPzZbuModel> list){
        if(!CollectionUtils.isEmpty(list)){
            //查询业务分类信息
            List<JkglDmYwflProfile> ywflList = getYwfl();
            Map<String,String> ywflMap = ywflList.stream()
                    .collect(Collectors.toMap(
                            JkglDmYwflProfile::getYwflDm,JkglDmYwflProfile::getYwflJc));
            list.forEach(obj -> {
                //翻译业务分类
                obj.setYwflDmName(ywflMap.get(obj.getYwflDm()));
            });
        }
        return list;
    }

    /**
     * 指标元配置-导出(翻译)
     * @param list
     * @return
     */
    public List<JkglPzZbuModel> translateZbu(List<JkglPzZbuModel> list){
        if(!CollectionUtils.isEmpty(list)){
            list.forEach(obj -> {
                obj.setDatatype(DATA_TYPE.get(obj.getDatatype()));
                obj.setShowformat(SHOW_FORMAT.get(obj.getShowformat()));
                obj.setYxbz(YXBZ.get(obj.getYxbz()));
            });
        }
        return list;
    }

    /**
     * 指标-导出(翻译)
     * @param list
     * @return
     */
    public List<JkglPzZbModel> translateZb(List<JkglPzZbModel> list){
        if(CollectionUtils.isEmpty(list)){
            return list;
        }
        list.forEach(obj -> {
            obj.setDatatype(DATA_TYPE.get(obj.getDatatype()));
            obj.setShowformat(SHOW_FORMAT.get(obj.getShowformat()));
            obj.setYxbz(YXBZ.get(obj.getYxbz()));
            obj.setApplyQy(APPLY_QY.get(obj.getApplyQy()));
        });
        return list;
    }

    /**
     * 企业健康码查询-导出(翻译)
     * @param list
     * @return
     */
    public List<NsrJkmVo> translateJkm(List<NsrJkmVo> list){
        if(CollectionUtils.isEmpty(list)){
            return list;
        }
        list.forEach(obj -> {

        });
        return list;
    }

    /**
     * 处理BaseListDTO类中的orderSql字段，将其格式由驼峰转为下划线
     * @param t
     * @param <T>
     * @return
     */
    public <T extends BaseListDTO> T orderSqlHandle(T t){
        String orderSql = t.getOrderSql();
        if(StringUtils.isNotEmpty(orderSql)){
            orderSql = TransLineAndHumpUtil.hump2Line(orderSql);
            t.setOrderSql(orderSql);
        }
        return t;
    }


    /**
     * 返回 指标异常规则及赋分配置 对应指标的最大序号加一
     * @param dto
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public BigDecimal queryZbYcffMaxXh(JkglPzZbYcffModel dto) {
        JkglPzZbYcffModel param = new JkglPzZbYcffModel();
        param.setZbId(dto.getZbId());
        List<JkglPzZbYcffModel> list = jkglPzZbYcffModelMapper.select(param);
        if(CollectionUtils.isEmpty(list)){
            return new BigDecimal(10001);
        }else {
            Optional<JkglPzZbYcffModel> optional= list.stream().max(
                    Comparator.comparingInt(obj -> obj.getXh().intValue()));
            JkglPzZbYcffModel model = optional.get();
            return model.getXh().add(new BigDecimal(1));
        }
    }

    /**
     * 查询所有数据源的标识和名称
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<JkglPzDsModel> queryDsIdAndName(){
        return jkglPzDsModelMapper.queryDsIdAndName();
    }

    /**
     * 查询指定数据源内所有数据表的表名和中文名
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<JkglPzTblModel> queryTblName(JkglPzTblModel dto){
        return jkglPzTblModelMapper.queryTblName(dto);
    }

    /**
     * 查询指定数据源内所有数据表的表名和中文名
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<JkglPzMetaModel> queryFieldName(JkglPzMetaModel dto){
        return jkglPzMetaModelMapper.queryFieldName(dto);
    }

    /**
     * 计算得分颜色
     * @param score
     * @param redScore
     * @param yellowScore
     * @return
     */
    public String calculateColor(int score,int redScore,int yellowScore){
        if(score < yellowScore){
            return COLOR_GREEN;
        }else if(score < redScore){
            return COLOR_YELLOW;
        }else {
            return COLOR_RED;
        }
    }

    /**
     * 将得分转换为颜色
     * @param obj
     * @param list
     */
    public void changeScore2Color(NsrJkmVo obj,List<JkglPzJkmModel> list){
        if(StringUtils.isNotEmpty(obj.getScore10())){
            obj.setColor10(calculateColor(Integer.valueOf(obj.getScore10()),
                    list.get(0).getLineRed().intValue(),
                    list.get(0).getLineYellow().intValue()));
        }
        if(StringUtils.isNotEmpty(obj.getScore20())){
            obj.setColor20(calculateColor(Integer.valueOf(obj.getScore20()),
                    list.get(1).getLineRed().intValue(),
                    list.get(1).getLineYellow().intValue()));
        }
        if(StringUtils.isNotEmpty(obj.getScore30())){
            obj.setColor30(calculateColor(Integer.valueOf(obj.getScore30()),
                    list.get(2).getLineRed().intValue(),
                    list.get(2).getLineYellow().intValue()));
        }
        if(StringUtils.isNotEmpty(obj.getScore40())){
            obj.setColor40(calculateColor(Integer.valueOf(obj.getScore40()),
                    list.get(3).getLineRed().intValue(),
                    list.get(3).getLineYellow().intValue()));
        }
        if(StringUtils.isNotEmpty(obj.getScore50())){
            obj.setColor50(calculateColor(Integer.valueOf(obj.getScore50()),
                    list.get(4).getLineRed().intValue(),
                    list.get(4).getLineYellow().intValue()));
        }
        if(StringUtils.isNotEmpty(obj.getScore60())){
            obj.setColor60(calculateColor(Integer.valueOf(obj.getScore60()),
                    list.get(5).getLineRed().intValue(),
                    list.get(5).getLineYellow().intValue()));
        }
        if(StringUtils.isNotEmpty(obj.getScoreZh())){
            obj.setColorZh(calculateColor(Integer.valueOf(obj.getScoreZh()),
                    list.get(6).getLineRed().intValue(),
                    list.get(6).getLineYellow().intValue()));
        }
    }


    /**
     * 赋予企业健康码各项得分颜色
     * @param list
     * @return
     */
    public void giveColor(List<NsrJkmVo> list){
        List<JkglPzJkmModel> retScList = queryQyjkmpzList(TlConst.TSJSFS_SC);
        List<JkglPzJkmModel> retWmList = queryQyjkmpzList(TlConst.TSJSFS_WM);
        for(NsrJkmVo obj : list){
            if(TSJSFS_SC_NAME.equals(obj.getCkqylx())){
                changeScore2Color(obj,retScList);
            }else if(TSJSFS_WM_NAME.equals(obj.getCkqylx())){
                changeScore2Color(obj,retWmList);
            }
        }
    }

}