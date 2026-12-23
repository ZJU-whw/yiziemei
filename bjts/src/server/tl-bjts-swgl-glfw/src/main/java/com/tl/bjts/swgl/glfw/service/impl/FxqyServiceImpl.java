package com.tl.bjts.swgl.glfw.service.impl;

import com.tl.bjts.swgl.glfw.dao.JkglGyFxqySwjgModelMapper;
import com.tl.bjts.swgl.glfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.glfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.SysUser;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglGyFxqySwjgModel;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglGyMgspSwjgModel;
import com.tl.bjts.swgl.glfw.model.dto.fxqy.FxqyCancelDTO;
import com.tl.bjts.swgl.glfw.model.dto.fxqy.FxqyImportDTO;
import com.tl.bjts.swgl.glfw.model.dto.fxqy.FxqyListDTO;
import com.tl.bjts.swgl.glfw.model.dto.fxqy.FxqySaveDTO;
import com.tl.bjts.swgl.glfw.model.dto.mgsp.MgspImportDTO;
import com.tl.bjts.swgl.glfw.model.vo.fxqy.FxqyListVO;
import com.tl.bjts.swgl.glfw.service.FxqyService;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import com.tl.common.ext.utils.CommonUtils;
import com.tl.common.ext.utils.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.tl.bjts.swgl.glfw.utils.TlConst.QYBZ_YN;

/**
 * @author: whg
 * @date: 2022/7/25
 * @description 税务机关自定义：风险企业维护
 */
@Service
public class FxqyServiceImpl implements FxqyService {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private CommonService commonService;

    @Resource
    private JkglGyFxqySwjgModelMapper jkglGyFxqySwjgModelMapper;

    @Resource
    private CommonUtils commonUtils;

    /**
     * 新增或修改风险企业
     * @param dto
     */
    @Override
    //@Transactional
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void save(FxqySaveDTO dto) {
        //获取当前登录用户对象
        SysUser currentUser = commonService.getCurrentUser();
        //获取当前登录用户的税务机关代码
        String swjgDm = currentUser.getSwjgDm();
        //获取当前操作人名称
        String czryMc = currentUser.getCzryMc();

        //校验表中是否已存在该税务机关代码和企业税号的组合
        JkglGyFxqySwjgModel param = new JkglGyFxqySwjgModel();
        param.setSwjgDm(swjgDm);
        param.setQysbh(dto.getQysbh());
        isExist(param,dto.getId());

        //新增或修改对象
        JkglGyFxqySwjgModel model = null;
        //新增或修改标志，true表示插入，false表示修改
        Boolean flag = null;
        //主键id为null，表示新增
        if(null == dto.getId()){
            flag = true;
            logger.info("新增自定义风险企业");
            //获取该自定义风险企业的适用范围
            String preSwjgDm = TlUtils.getPreSwjgdm(swjgDm);
            //赋值
            model = new JkglGyFxqySwjgModel();
            BeanUtils.copyProperties(dto,model);
            model.setSwjgDm(swjgDm);
            model.setSwjgSyfw(preSwjgDm);
            model.setCrCzrymc(czryMc);
            model.setCrTime(new Date());
            Long val = commonService.nextVal("JKGL_GY_FXQY_SWJG");
            model.setId(new BigDecimal(val));
        }else { //主键id不为null，表示修改
            flag = false;
            logger.info("修改自定义风险企业，id:{}",dto.getId());
            //赋值
            model = jkglGyFxqySwjgModelMapper.selectByPrimaryKey(dto.getId());
            if(null == model){
                throw new BusinessException("该自定义风险企业不存在");
            }
            //录入税务机关和当前用户的所属税务机关 不一致
            if(!swjgDm.equals(model.getSwjgDm())){
                throw new BusinessException("当前用户没有修改权限");
            }
            BeanUtils.copyProperties(dto,model);
            model.setUpCzrymc(czryMc);
            model.setUpTime(new Date());
        }
        //插入或更新
        FxqyService fxqyService = (FxqyService) AopContext.currentProxy();
        fxqyService.saveAction(model,flag);
    }

    /**
     * 执行插入或修改动作
     * @param model
     * @param flag
     */
    @Transactional
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void saveAction(JkglGyFxqySwjgModel model,Boolean flag){
        try{
            //主键id为null，表示新增
            if(flag){
                logger.info("新增自定义风险企业，id:{}",model.getId());
                //插入
                jkglGyFxqySwjgModelMapper.insert(model);
            }else if(!flag) { //主键id不为null，表示修改
                logger.info("修改自定义风险企业，id:{}",model.getId());
                //更新
                jkglGyFxqySwjgModelMapper.updateByPrimaryKey(model);
            }
        }catch (Exception e){
            logger.info("新增或修改自定义风险企业出错：{}",e.getMessage());
            throw new BusinessException("保存自定义风险企业出错");
        }
    }

    /**
     * 风险企业列表查询
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<FxqyListVO> list(FxqyListDTO dto) {
        List<FxqyListVO> list = null;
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
            commonUtils.setPageParam(dto);
            list = jkglGyFxqySwjgModelMapper.list(dto);
        }catch (Exception e){
            logger.error("自定义风险企业列表查询出错：{}",e.getMessage());
            throw new BusinessException("自定义风险企业列表查询出错");
        }
        return list;
    }

    /**
     * (批量)注销风险企业
     * @param dto
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void cancel(FxqyCancelDTO dto) {
        try{
            jkglGyFxqySwjgModelMapper.cancel(dto);
        }catch (Exception e){
            logger.info("(批量)注销风险企业出错：{}",e.getMessage());
            throw new BusinessException("注销自定义风险企业出错");
        }
    }


    /**
     * 校验导入的风险企业数据格式是否正确
     * @param list
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<JkglGyFxqySwjgModel> check(List<FxqyImportDTO> list) {
        //校验文档中是否存在相同的企业税号
        Map<String,Long> map = list.stream()
                .collect(Collectors.groupingBy(FxqyImportDTO::getQysbh,Collectors.counting()));
        if(map.size() < list.size()){
            List<String> qysbhs = new ArrayList<>();
            for (Map.Entry<String,Long> entry : map.entrySet()){
                if(entry.getValue() != 1){
                    qysbhs.add(entry.getKey());
                }
            }
            String str = qysbhs.stream().collect(Collectors.joining(","));
            throw new BusinessException("导入的数据中存在相同的企业税号：" + str);
        }


        List<JkglGyFxqySwjgModel> result = new ArrayList<>();
        //获取当前登录用户对象
        SysUser currentUser = commonService.getCurrentUser();
        //获取当前登录用户的税务机关代码
        String swjgDm = currentUser.getSwjgDm();
        //获取当前操作人名称
        String czryMc = currentUser.getCzryMc();
        //获取该自定义风险企业的适用范围
        String preSwjgDm = TlUtils.getPreSwjgdm(swjgDm);
        //插入对象
        JkglGyFxqySwjgModel model = null;
        //记录当前所在行
        int count = 2;
        //时间格式
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
        Date yxqQ = null;
        Date yxqZ = null;
        //风险企业名称
        String fxqyMc = "";
        //启用标志代码
        String qybz = "";
        //风险描述
        String fxms = null;
        //查询组合是否已存在参数
        JkglGyFxqySwjgModel param = new JkglGyFxqySwjgModel();
        for(FxqyImportDTO item : list){
            //1、校验风险企业税号是否正确
            fxqyMc = jkglGyFxqySwjgModelMapper.getQymcByQysbh(item.getQysbh());
            if(StringUtils.isEmpty(fxqyMc)){
                throw new BusinessException("文档第"+count+"行中：风险企业税号不存在");
            }

            //2、校验有效期起、止的格式是否正确
            /*if(StringUtils.isEmpty(item.getYxqQ())){
                throw new BusinessException("文档第"+count+"行中：有效期起不能为空");
            }
            if(StringUtils.isEmpty(item.getYxqZ())){
                throw new BusinessException("文档第"+count+"行中：有效期止不能为空");
            }*/
            if(!StringUtils.isEmpty(item.getYxqQ())){
                try{
                    yxqQ = df.parse(item.getYxqQ());
                }catch (Exception e){
                    throw new BusinessException("文档第"+count+"行中：有效期起格式不正确");
                }
            }
            if(!StringUtils.isEmpty(item.getYxqZ())){
                try{
                    yxqZ = df.parse(item.getYxqZ());
                }catch (Exception e){
                    throw new BusinessException("文档第"+count+"行中：有效期止格式不正确");
                }
            }
            if(null != yxqQ && null != yxqZ){
                if(yxqQ.compareTo(yxqZ) > 0){
                    throw new BusinessException("文档第"+count+"行中：有效期起大于有效期止");
                }
            }

            //3、校验启用标志
            /*if(StringUtils.isEmpty(item.getQybz())){
                throw new BusinessException("文档第"+count+"行中：启用标志不能为空");
            }*/
            qybz = QYBZ_YN.get(item.getQybz());
            if(StringUtils.isEmpty(qybz)){
                qybz = "Y";
                //throw new BusinessException("文档第"+count+"行中：启用标志不正确");
            }
            //4、校验风险描述的字段长度
            if(!StringUtils.isEmpty(item.getFxms())){
                fxms = item.getFxms();
                if(250 < fxms.length()){
                    throw new BusinessException("文档第"+count+"行中：风险描述字段超长，最大不能超过250个汉字");
                }
            }

            //5、校验导入的数据在数据库中是否已存在
            param.setSwjgDm(swjgDm);
            param.setQysbh(item.getQysbh());
            try{
                isExist(param,null);
            }catch (BusinessException e){
                throw new BusinessException("文档第"+count+"行，已存在该风险企业");
            }

            //主键id
            //Long val = commonService.nextVal("JKGL_GY_fxqy_SWJG");

            //6、赋值
            model = new JkglGyFxqySwjgModel();
            model.setSwjgDm(swjgDm);
            model.setSwjgSyfw(preSwjgDm);
            model.setQysbh(item.getQysbh());
            model.setQymc(fxqyMc);
            model.setYxqQ(yxqQ);
            model.setYxqZ(yxqZ);
            model.setFxms(item.getFxms());
            model.setQybz(qybz);
            model.setCrCzrymc(czryMc);
            model.setCrTime(new Date());
            //model.setId(new BigDecimal(val));
            result.add(model);
            count++;
        }
        return result;
    }


    /**
     * 批量插入风险企业
     * @param list
     */
    @Override
    @Transactional
    //@TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void batchInsert(List<JkglGyFxqySwjgModel> list) {
        list.forEach(obj -> {
            //主键id
            Long val = commonService.nextVal("JKGL_GY_FXQY_SWJG");
            obj.setId(new BigDecimal(val));
        });
        try{
            jkglGyFxqySwjgModelMapper.insertBatch(list);
        }catch (Exception e){
            logger.error("导入风险企业出错：{}",e.getMessage());
            throw new BusinessException("导入风险企业出错");
        }
    }

    /**
     * 校验表中是否已存在该税务机关代码和企业税号的组合
     * @param param
     * @param id
     */
    private void isExist(JkglGyFxqySwjgModel param,BigDecimal id){
        JkglGyFxqySwjgModel jkglGyFxqySwjgModel = jkglGyFxqySwjgModelMapper.selectOne(param);
        if(null != jkglGyFxqySwjgModel){
            //新增时上述组合已存在，或者修改时数据库中已存在上述组合，且id与入参中的不一致
            if(null == id ||
                    (null != id && !id.equals(jkglGyFxqySwjgModel.getId()))){
                throw new BusinessException("已存在该风险企业");
            }
        }
    }
}
