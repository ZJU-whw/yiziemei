package com.tl.bjts.swgl.glfw.service.impl;


import com.tl.bjts.swgl.glfw.dao.FxYwyModelMapper;
import com.tl.bjts.swgl.glfw.dao.TlMapper;
import com.tl.bjts.swgl.glfw.dao.YwyBaxxGcbMapper;
import com.tl.bjts.swgl.glfw.dao.YwyBaxxJgbMapper;
import com.tl.bjts.swgl.glfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.glfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.ResultCode;
import com.tl.bjts.swgl.glfw.model.domain.FxYwyModel;
import com.tl.bjts.swgl.glfw.model.domain.JkglPzZbModel;
import com.tl.bjts.swgl.glfw.model.domain.YwyBaxxGcb;
import com.tl.bjts.swgl.glfw.model.domain.YwyBaxxJgb;
import com.tl.bjts.swgl.glfw.model.dto.FxywyDTO;
import com.tl.bjts.swgl.glfw.model.dto.GetSfzjDto;
import com.tl.bjts.swgl.glfw.model.dto.YwyBashDTO;
import com.tl.bjts.swgl.glfw.model.dto.YwyQrDTO;
import com.tl.bjts.swgl.glfw.model.vo.YwyQrVo;
import com.tl.bjts.swgl.glfw.model.vo.ywyba.*;
import com.tl.bjts.swgl.glfw.utils.TlConst;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import com.tl.bjts.swgl.glfw.utils.TransLineAndHumpUtil;
import com.tl.common.ext.model.BaseListDTO;
import com.tl.common.ext.utils.CommonUtils;
import com.tl.common.ext.utils.TlBeanUtils;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import tk.mybatis.mapper.entity.Example;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import static com.tl.bjts.swgl.glfw.utils.TlConst.*;
import static com.tl.bjts.swgl.glfw.utils.TlConst.APPLY_QY;

/**
 * 业务员备案审核
 */
@Service
public class YwyBashServiceImpl {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    TlMapper tlMapper;

    @Autowired
    CommonService commonService;

    @Autowired
    private YwyBaxxGcbMapper ywyBaxxGcbMapper;

    @Autowired
    private YwyBaxxJgbMapper ywyBaxxJgbMapper;

    @Autowired
    private FxYwyModelMapper fxYwyModelMapper;

    @Resource
    private CommonUtils commonUtils;


    /**
     * 查询业务备案信息结果表数据
     * @param ywybaDTO
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<YwybaVo> queryYwybaJgbList(YwyBashDTO ywybaDTO) {

        ywybaDTO = orderSqlHandle(ywybaDTO);
        commonUtils.setPageParam(ywybaDTO);
        if(StringUtils.isBlank(ywybaDTO.getSwjg_dm())){
            ywybaDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getCurrentUser().getSwjgDm()));
        }else {
            ywybaDTO.setSwjg_dm(TlUtils.getPreSwjgdm(ywybaDTO.getSwjg_dm()));
        }
        List<YwybaVo> list = tlMapper.queryYwybaJgbList(ywybaDTO);
        if(!CollectionUtils.isEmpty(list)){
            list.forEach(obj -> {
                if(StringUtils.isNotEmpty(obj.getGzrqQ())){
                    obj.setGzrqQ(obj.getGzrqQ().split(" ")[0]);
                }
                if(StringUtils.isNotEmpty(obj.getGzrqZ())){
                    obj.setGzrqZ(obj.getGzrqZ().split(" ")[0]);
                }
                if(StringUtils.isNotEmpty(obj.getThsj())){
                    obj.setThsj(obj.getThsj().substring(0,obj.getThsj().length()-2));
                }
                if(StringUtils.isNotEmpty(obj.getTjsj())){
                    obj.setTjsj(obj.getTjsj().substring(0,obj.getTjsj().length()-2));
                }
                if(StringUtils.isNotEmpty(obj.getBasj())){
                    obj.setBasj(obj.getBasj().substring(0,obj.getBasj().length()-2));
                }
                if(StringUtils.isNotEmpty(obj.getZfsj())){
                    obj.setZfsj(obj.getZfsj().substring(0,obj.getZfsj().length()-2));
                }
                if(StringUtils.isNotEmpty(obj.getZjlx())){
                    obj.setZjlx(YWY_ZJLX.get(obj.getZjlx()));
                }
            });
        }
        return list;
    }


    /**
     * 业务员备案审核待确认查询列表
     * @param ywybaDTO
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<YwybaQrqyVo> queryYwybaGcbList(YwyBashDTO ywybaDTO) {

        commonUtils.setPageParam(ywybaDTO);
        if(StringUtils.isBlank(ywybaDTO.getSwjg_dm())){
            ywybaDTO.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getCurrentUser().getSwjgDm()));
        }else {
            ywybaDTO.setSwjg_dm(TlUtils.getPreSwjgdm(ywybaDTO.getSwjg_dm()));
        }

        return tlMapper.queryYwybaGcbList(ywybaDTO);

    }

    /**
     * 业务员单户确认列表查询
     * @param dto
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<YwyQrVo> dhqrlist(YwyQrDTO dto) {
        try{
            commonUtils.setPageParam(dto);
            List<YwyQrVo> list = tlMapper.dhqrlist(dto);
            list.forEach(obj -> {
                if(StringUtils.isNotEmpty(obj.getZjlx())){
                    obj.setZjlx(YWY_ZJLX.get(obj.getZjlx()));
                }
            });
            return list;
        }catch (Exception e){
            logger.error("业务员单户确认列表查询出错：" + e.getMessage());
            throw new BusinessException("业务员单户确认列表查询出错");
        }

    }

    /**
     * 业务员备案审核待确认(支持批量企业确认、批量业务员确认)
     * @param dto
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void mutiShqr(YwyBashDTO dto) {

        if(StringUtils.isEmpty(dto.getFlag())){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }

        /**
         * 处理更新内容
         */
        YwyBaxxGcb save = new YwyBaxxGcb();
        if("1".equals(dto.getFlag())){
            save.setBazt(TlConst.YWYBA_BAZT_2);
            save.setBasj(new Date());
            save.setUpTime(new Date());
        }else {
            save.setBazt(TlConst.YWYBA_BAZT_3);
            save.setThsj(new Date());
            save.setThyy(dto.getThyy());
            save.setUpTime(new Date());
        }

        /**
         * 根据条件处理更新
         */
        if(!CollectionUtils.isEmpty(dto.getQyhgs())){

            mutiShqrByQyhgs(dto.getQyhgs(),save);

        }else if(!CollectionUtils.isEmpty(dto.getYwyids())){

            mutiShqrByYwyids(dto.getYwyids(),save);

        }else {
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }

    }

    /**
     * 根据企业海关代码处理
     * @param qyhgs
     * @param save
     */
    private void mutiShqrByQyhgs(List<String> qyhgs,YwyBaxxGcb save) {

        String qxdm = commonService.getQxdm();

        List<String> djxhs = tlMapper.selectDjxhsByQyhgdms(qyhgs,qxdm);

        if(CollectionUtils.isEmpty(djxhs)){
            throw new BusinessException("未查询到匹配的记录");
        }

        Example ep = new Example(YwyBaxxGcb.class);
        Example.Criteria criteria = ep.createCriteria();
        criteria.andIn("djxh",djxhs);


        ywyBaxxGcbMapper.updateByExampleSelective(save,ep);

    }

    /**
     * 根据业务员Id处理
     * @param ywyids
     * @param save
     */
    private void mutiShqrByYwyids(List<String> ywyids,YwyBaxxGcb save) {

        String qxdm = commonService.getQxdm();

        List<String> djxhs = tlMapper.selectDjxhsByQxdm(qxdm);

        if(CollectionUtils.isEmpty(djxhs)){
            throw new BusinessException("未查询到匹配的记录");
        }


        Example ep = new Example(YwyBaxxGcb.class);
        Example.Criteria criteria = ep.createCriteria();
        criteria.andIn("id",ywyids);
        criteria.andIn("djxh",djxhs);

        ywyBaxxGcbMapper.updateByExampleSelective(save,ep);

    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<FxywyVo> queryFxywyList(FxywyDTO dto) {

        commonUtils.setPageParam(dto);
        String qxdm = commonService.getQxdm();
        dto.setQxdm(qxdm);
        List<FxywyVo> list = null;
        try{
            list = tlMapper.selectFxywyList(dto);
        }catch (Exception e){
            logger.error("查询风险业务员出错：" + e.getMessage());
            throw new BusinessException("查询风险业务员出错");
        }
        return list;

    }

    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public String queryNameByZjhm(String zjhm) {

        YwyBaxxJgb ywyBaxxJgb = new YwyBaxxJgb();

        ywyBaxxJgb.setZjhm(zjhm);

        List<YwyBaxxJgb> select = ywyBaxxJgbMapper.select(ywyBaxxJgb);

        if(!select.isEmpty()){
            return select.get(0).getXm();
        }else {
            return null;
        }

    }
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void updateFxywy(FxYwyModel model) {

        BigDecimal id = model.getId();

        if(id==null){
            Long val = commonService.nextVal("YWY_FXMC");
            model.setId(new BigDecimal(val));
            model.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
            model.setLrsj(new Date());
            model.setYxbz("Y");
            model.setLrrDm(commonService.getCurrentUser().getCzryDm());
            fxYwyModelMapper.insert(model);

        }else {
            model.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
            model.setLrrDm(commonService.getCurrentUser().getCzryDm());

            fxYwyModelMapper.updateByPrimaryKeySelective(model);
        }


    }
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void delFxywy(FxYwyModel model) {


        if(model.getId()!=null){

            Example ep = new Example(FxYwyModel.class);
            Example.Criteria criteria = ep.createCriteria();
            criteria.andEqualTo("id",model.getId());
            criteria.andEqualTo("swjgDm",commonService.getCurrentUser().getSwjgDm());


            fxYwyModelMapper.deleteByExample(ep);
        }
    }

    /**
     * 导入风险业务员数据
     * @param allData
     */
    //@TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    //@Transactional
    public void importFxywyData(List<FxywyExcelVo> allData) {
        List<FxYwyModel> list = new ArrayList<>();
        try{
            for (FxywyExcelVo excelVo : allData) {
                FxYwyModel model = new FxYwyModel();
                TlBeanUtils.copyPropertiesIgnoreNull(excelVo,model);
                Long val = commonService.nextVal("YWY_FXMC");
                model.setId(new BigDecimal(val));
                model.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
                model.setLrsj(new Date());
                model.setYxbz("Y");
                model.setLrrDm(commonService.getCurrentUser().getCzryDm());
                list.add(model);
            }
            YwyBashServiceImpl proxy = (YwyBashServiceImpl) AopContext.currentProxy();
            proxy.insertFxYwyList(list);
        }catch (Exception e){
            logger.error("导入风险业务员数据出错：" + e.getMessage());
            throw new BusinessException("导入风险业务员数据出错");
        }
    }

    /**
     * 批量插入风险业务员信息
     * @param list
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    @Transactional
    public void insertFxYwyList(List<FxYwyModel> list){
        list.forEach(obj -> fxYwyModelMapper.insert(obj));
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
     * 指标-导出(翻译)
     * @param list
     * @return
     */
    public List<YwybaVo> translateYwy(List<YwybaVo> list){
        if(CollectionUtils.isEmpty(list)){
            return list;
        }
        list.forEach(obj -> {
            obj.setSex(YWY_SEX.get(obj.getSex()));
            obj.setStatus(YWY_STATUS.get(obj.getStatus()));
            obj.setYwyly(YWY_SOURCE.get(obj.getYwyly()));
            obj.setBazt(YWY_BAZT.get(obj.getBazt()));
            obj.setSfqdldht(SHI_FOU_YN.get(obj.getSfqdldht()));
            obj.setSfdjsb(SHI_FOU_YN.get(obj.getSfdjsb()));
            obj.setZfbz(SHI_FOU_YN.get(obj.getZfbz()));
            obj.setSffxywy(SHI_FOU_YN.get(obj.getSffxywy()));
        });
        return list;
    }

    /**
     * 获取业务员证件信息
     * @param dto
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public GetSfzjVo getSfzj(GetSfzjDto dto){
        GetSfzjVo vo = new GetSfzjVo();
        YwybaVo result = tlMapper.getSfzj(dto.getYwyId());
        if(null != result && null != result.getSfzjnr() && 0 != result.getSfzjnr().length){
            String sfzjnr64 = Base64.encodeBase64String(result.getSfzjnr());
            vo.setSfzjnr64(sfzjnr64);
        }
        return vo;
    }
}
