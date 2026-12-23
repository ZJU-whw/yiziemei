package com.tl.bjts.swgl.glfw.service.impl;

import com.tl.bjts.swgl.glfw.dao.JkglFxYbqyTmpModelMapper;
import com.tl.bjts.swgl.glfw.dao.JkglFxZhzbsxMbqyModelMapper;
import com.tl.bjts.swgl.glfw.dao.JkglFxZhzbsxModelMapper;
import com.tl.bjts.swgl.glfw.dao.JkglFxZhzbsxYstjModelMapper;
import com.tl.bjts.swgl.glfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.glfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.SysUser;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglFxYbqyTmpModel;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglFxZhzbsxModel;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglFxZhzbsxYstjModel;
import com.tl.bjts.swgl.glfw.model.dto.xmgl.XmglMbqyylDTO;
import com.tl.bjts.swgl.glfw.model.dto.xmgl.XmglSaveDTO;
import com.tl.bjts.swgl.glfw.model.vo.xmgl.XmglMbqyylVO;
import com.tl.bjts.swgl.glfw.service.XmglService;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import com.tl.common.ext.utils.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import tk.mybatis.mapper.entity.Example;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import static com.tl.bjts.swgl.glfw.utils.TlConst.XM_STATUS_ONE;
import static com.tl.bjts.swgl.glfw.utils.TlConst.XM_STATUS_ZERO;


/**
 * @author: whg
 * @date: 2022/8/1
 * @description 筛选项目管理
 */
@Service
public class XmglServiceImpl implements XmglService {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private CommonService commonService;

    @Autowired
    private CommonUtils commonUtils;

    @Resource
    private JkglFxZhzbsxModelMapper jkglFxZhzbsxModelMapper;

    @Resource
    private JkglFxZhzbsxYstjModelMapper jkglFxZhzbsxYstjModelMapper;

    @Resource
    private JkglFxYbqyTmpModelMapper jkglFxYbqyTmpModelMapper;

    @Resource
    private JkglFxZhzbsxMbqyModelMapper jkglFxZhzbsxMbqyModelMapper;

    /**
     * 保存项目信息
     * @param dto
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void save(XmglSaveDTO dto) {
        //获取当前登录用户对象
        SysUser currentUser = commonService.getCurrentUser();
        //获取当前登录用户的税务机关代码
        String swjgDm = currentUser.getSwjgDm();
        //获取当前操作人名称
        String czryMc = currentUser.getCzryMc();
        //新增或修改对象
        JkglFxZhzbsxModel model = null;
        JkglFxZhzbsxYstjModel ystjModel = null;

        //项目启动标志
        Boolean startFlag = true;
        if("0".equals(dto.getAction())){
            //仅保存项目信息，不启动项目
            startFlag = false;
        }
        //新增或修改标志，true表示插入，false表示修改
        Boolean flag = true;
        //新增
        if(null == dto.getId()){
            model = new JkglFxZhzbsxModel();
            ystjModel = new JkglFxZhzbsxYstjModel();
            //项目主键ID
            Long val = commonService.nextVal("JKGL_FX_ZHZBSX");
            //给项目对象赋值
            model.setId(new BigDecimal(val));
            model.setXmmc(dto.getXmmc());
            model.setTsjsfsDm(dto.getTsjsfsDm());
            model.setNote(dto.getNote());
            if(startFlag){
                //设置项目状态为 1-初始化完成
                model.setStatus(XM_STATUS_ONE);
            }else {
                //设置项目状态为 0-项目新建
                model.setStatus(XM_STATUS_ZERO);
            }
            model.setCrUser(czryMc);
            model.setCrTime(new Date());
            model.setSwjgDm(swjgDm);
            //给约束条件对象项目id
            ystjModel.setZid(new BigDecimal(val));
        }else { //修改
            flag = false;
            model = jkglFxZhzbsxModelMapper.selectByPrimaryKey(dto.getId());
            ystjModel = jkglFxZhzbsxYstjModelMapper.selectByPrimaryKey(dto.getId());
            //给项目对象赋值
            model.setXmmc(dto.getXmmc());
            model.setTsjsfsDm(dto.getTsjsfsDm());
            model.setNote(dto.getNote());
            if(startFlag){
                //设置项目状态为 1-初始化完成
                model.setStatus(XM_STATUS_ONE);
            }else {
                //设置项目状态为 0-项目新建
                model.setStatus(XM_STATUS_ZERO);
            }
            model.setUpTime(new Date());
        }
        //给约束条件对象赋值
        BeanUtils.copyProperties(dto,ystjModel);
        if(startFlag){
            //todo 目标企业落地

        }

        //执行插入或修改动作
        saveAction(model,ystjModel,flag,dto.getYbqy());
    }

    /**
     * 执行插入或修改动作
     * @param model1
     * @param model2
     * @param flag true表示插入，false表示修改
     * @param ids
     */
    @Transactional
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void saveAction(JkglFxZhzbsxModel model1,
                           JkglFxZhzbsxYstjModel model2,
                           Boolean flag, List<String> ids){
        try{
            //新增项目时，需要样本企业临时表 关联 项目id
            if(!CollectionUtils.isEmpty(ids) && flag){
                JkglFxYbqyTmpModel ybqyTmpModel = new JkglFxYbqyTmpModel();
                ybqyTmpModel.setZid(model1.getId());
                Example example = new Example(JkglFxYbqyTmpModel.class);
                Example.Criteria criteria = example.createCriteria();
                criteria.andIn("id",ids);
                jkglFxYbqyTmpModelMapper.updateByExample(ybqyTmpModel,example);
            }


            //新增项目
            if(flag){
                //插入项目主表
                jkglFxZhzbsxModelMapper.insert(model1);
                //插入项目子表——（目标企业）约束条件
                jkglFxZhzbsxYstjModelMapper.insert(model2);
            }else { //修改项目
                //修改项目主表
                jkglFxZhzbsxModelMapper.updateByPrimaryKey(model1);
                //修改项目子表——（目标企业）约束条件
                jkglFxZhzbsxYstjModelMapper.updateByPrimaryKey(model2);
            }
        }catch (Exception e){
            logger.error("保存项目信息失败：{}",e.getMessage());
            throw new BusinessException("保存项目信息失败");
        }
    }

    /**
     * 目标企业预览
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<XmglMbqyylVO> mbqyyl(XmglMbqyylDTO dto) {
        List<XmglMbqyylVO> list = null;
        try{
            //设置约束条件中的税务机关代码前缀
            if(StringUtils.isEmpty(dto.getSwjg())){
                dto.setSwjg(TlUtils.getPreSwjgdm(dto.getSwjg()));
            }
            commonUtils.setPageParam(dto);
            //查询目标企业预览信息
            list = jkglFxZhzbsxMbqyModelMapper.mbqyyl(dto);
        }catch (Exception e){
            logger.error("目标企业预览失败：{}",e.getMessage());
            throw new BusinessException("目标企业预览失败");
        }
        return list;
    }
}
