package com.tl.bjts.swgl.glfw.service.impl;

import com.tl.bjts.swgl.glfw.dao.DmXzqhQgModelMapper;
import com.tl.bjts.swgl.glfw.dao.JkglGyFxdqSwjgModelMapper;
import com.tl.bjts.swgl.glfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.glfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.SysUser;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.DmXzqhQgModel;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglGyFxdqSwjgModel;
import com.tl.bjts.swgl.glfw.model.dto.fxdq.FxdqCancelDTO;
import com.tl.bjts.swgl.glfw.model.dto.fxdq.FxdqListDTO;
import com.tl.bjts.swgl.glfw.model.dto.fxdq.FxdqSaveDTO;
import com.tl.bjts.swgl.glfw.model.vo.fxdq.DmXzqhQgResponseVo;
import com.tl.bjts.swgl.glfw.model.vo.fxdq.FxdqListVO;
import com.tl.bjts.swgl.glfw.service.FxdqService;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.CommonUtils;
import com.tl.common.ext.utils.StringUtils;
import com.tl.common.ext.utils.TlBeanUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author: whg
 * @date: 2022/7/20
 * @description 税务机关自定义：风险地区维护
 */
@Service
public class FxdqServiceImpl implements FxdqService {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private CommonService commonService;

    @Resource
    private JkglGyFxdqSwjgModelMapper jkglGyFxdqSwjgModelMapper;

    @Resource
    private DmXzqhQgModelMapper dmXzqhQgModelMapper;

    @Resource
    private CommonUtils commonUtils;

    /**
     * 新增或修改风险地区
     * @param dto
     */
    @Override
    //@Transactional
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void save(FxdqSaveDTO dto) {
        //获取当前登录用户对象
        SysUser currentUser = commonService.getCurrentUser();
        //获取当前登录用户的税务机关代码
        String swjgDm = currentUser.getSwjgDm();
        //获取当前操作人名称
        String czryMc = currentUser.getCzryMc();

        //校验表中是否已存在该税务机关代码和行政区划代码的组合
        JkglGyFxdqSwjgModel param = new JkglGyFxdqSwjgModel();
        param.setSwjgDm(swjgDm);
        param.setXzqhDm(dto.getXzqhDm());
        JkglGyFxdqSwjgModel jkglGyFxdqSwjgModel = jkglGyFxdqSwjgModelMapper.selectOne(param);
        if(null != jkglGyFxdqSwjgModel){
            //新增时上述组合已存在，或者修改时数据库中已存在上述组合，且id与入参中的不一致
            if(null == dto.getId() ||
                    (null != dto.getId() && !dto.getId().equals(jkglGyFxdqSwjgModel.getId()))){
                throw new BusinessException("已存在该风险地区");
            }
        }


        //新增或修改对象
        JkglGyFxdqSwjgModel model = null;
        //新增或修改标志，true表示插入，false表示修改
        Boolean flag = null;
        //主键id为null，表示新增
        if(null == dto.getId()){
            flag = true;
            logger.info("新增自定义风险地区");
            //获取该自定义风险地区的适用范围
            String preSwjgDm = TlUtils.getPreSwjgdm(swjgDm);
            //赋值
            model = new JkglGyFxdqSwjgModel();
            BeanUtils.copyProperties(dto,model);
            model.setSwjgDm(swjgDm);
            model.setSwjgSyfw(preSwjgDm);
            model.setCrCzrymc(czryMc);
            model.setCrTime(new Date());
            Long val = commonService.nextVal("JKGL_GY_FXDQ_SWJG");
            model.setId(new BigDecimal(val));
            //插入
            //jkglGyFxdqSwjgModelMapper.insert(model);
        }else { //主键id不为null，表示修改
            flag = false;
            logger.info("修改自定义风险地区，id:{}",dto.getId());
            //赋值
            model = jkglGyFxdqSwjgModelMapper.selectByPrimaryKey(dto.getId());
            if(null == model){
                throw new BusinessException("该自定义风险地区不存在");
            }
            //录入税务机关和当前用户的所属税务机关 不一致
            if(!swjgDm.equals(model.getSwjgDm())){
                throw new BusinessException("当前用户没有修改权限");
            }
            BeanUtils.copyProperties(dto,model);
            model.setUpCzrymc(czryMc);
            model.setUpTime(new Date());
            //更新
            //jkglGyFxdqSwjgModelMapper.updateByPrimaryKey(model);
        }
        //插入或更新
        FxdqService fxdqService = (FxdqService) AopContext.currentProxy();
        fxdqService.saveAction(model,flag);
    }

    /**
     * 执行插入或修改动作
     * @param model
     * @param flag
     */
    @Transactional
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void saveAction(JkglGyFxdqSwjgModel model,Boolean flag){
        try{
            //主键id为null，表示新增
            if(flag){
                logger.info("新增自定义风险地区，id:{}",model.getId());
                //插入
                jkglGyFxdqSwjgModelMapper.insert(model);
            }else if(!flag) { //主键id不为null，表示修改
                logger.info("修改自定义风险地区，id:{}",model.getId());
                //更新
                jkglGyFxdqSwjgModelMapper.updateByPrimaryKey(model);
            }
        }catch (Exception e){
            logger.info("新增或修改自定义风险地区出错：{}",e.getMessage());
            throw new BusinessException("保存自定义风险地区出错");
        }
    }

    /**
     * 获取行政区划代码
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<DmXzqhQgResponseVo> getXzqh() {
        try{
            //查询所有的行政区划代码
            List<DmXzqhQgModel> list = dmXzqhQgModelMapper.selectAll();
            List<DmXzqhQgResponseVo> voList = new ArrayList<>();
            //赋值
            list.forEach(item -> {
                DmXzqhQgResponseVo itemVo = new DmXzqhQgResponseVo();
                TlBeanUtils.copyPropertiesIgnoreNull(item,itemVo);
                voList.add(itemVo);
            });
            //过滤出省级的区划代码
            List<DmXzqhQgResponseVo> provinceList = voList.stream()
                    .filter(obj -> null == obj.getSjxzqhDm())
                    .collect(Collectors.toList());
            //添加省级下的子集
            provinceList.forEach(province -> {
                //过滤出市级的区划代码
                List<DmXzqhQgResponseVo> cityList = voList.stream()
                        .filter(city -> province.getXzqhDm().equals(city.getSjxzqhDm()))
                        .collect(Collectors.toList());
                //添加市级下的子集
                cityList.forEach(city -> {
                    //过滤出区级的区划代码
                    List<DmXzqhQgResponseVo> areaList = voList.stream()
                            .filter(area -> city.getXzqhDm().equals(area.getSjxzqhDm()))
                            .collect(Collectors.toList());
                    //将区级代码列表添加到对应的市级
                    if(CollectionUtils.isEmpty(areaList)){
                        city.setItem(null);
                    }else {
                        city.setItem(areaList);
                    }
                });
                //将市级代码列表添加到对应的省级
                province.setItem(cityList);
            });
            return provinceList;
        }catch (Exception e){
            logger.error("获取行政区划信息失败：{}",e.getMessage());
            throw new BusinessException("获取行政区划信息失败");
        }
    }

    /**
     * 风险地区列表查询
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<FxdqListVO> list(FxdqListDTO dto) {
        List<FxdqListVO> list = null;
        try{
            //处理参数：如果入参中swjgDm为空，则
            // 得到当前登录系统的税务机关 以及 其上级的税务机关
            // 的税务机关代码前缀
            List<String> preSwjgList = new ArrayList<>();
            String preSwjgDm = "";
            if(StringUtils.isEmpty(dto.getSwjgDm())){
                String swjgDm = commonService.getCurrentUser().getSwjgDm();
                preSwjgDm = TlUtils.getPreSwjgdm(swjgDm);
                while (preSwjgDm.length()>=3){
                    preSwjgList.add(preSwjgDm);
                    preSwjgDm = preSwjgDm.substring(0,preSwjgDm.length()-2);
                }
                dto.setPreSwjgList(preSwjgList);
            }
            logger.info("处理后的preSwjgList=[{}]",preSwjgList);
            /*else { //如果入参中swjgDm不为空，得到其前缀
                preSwjgDm = TlUtils.getPreSwjgdm(dto.getSwjgDm());
                preSwjgList.add(preSwjgDm);
            }*/
            commonUtils.setPageParam(dto);
            list = jkglGyFxdqSwjgModelMapper.list(dto);
        }catch (Exception e){
            logger.error("自定义风险地区列表查询出错：{}",e.getMessage());
            throw new BusinessException("自定义风险地区列表查询出错");
        }
        return list;
    }

    /**
     * (批量)注销风险地区
     * @param dto
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void cancel(FxdqCancelDTO dto) {
        try{
            jkglGyFxdqSwjgModelMapper.cancel(dto);
        }catch (Exception e){
            logger.info("(批量)注销风险地区出错：{}",e.getMessage());
            throw new BusinessException("注销自定义风险地区出错");
        }
    }
}
