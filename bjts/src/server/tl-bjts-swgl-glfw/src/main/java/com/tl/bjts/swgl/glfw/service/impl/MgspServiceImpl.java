package com.tl.bjts.swgl.glfw.service.impl;

import com.tl.bjts.swgl.glfw.dao.JcfxDmCksptreeModelMapper;
import com.tl.bjts.swgl.glfw.dao.JkglGyMgspSwjgModelMapper;
import com.tl.bjts.swgl.glfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.glfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.SysUser;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglGyFxdqSwjgModel;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.JkglGyMgspSwjgModel;
import com.tl.bjts.swgl.glfw.model.dto.mgsp.MgspCancelDTO;
import com.tl.bjts.swgl.glfw.model.dto.mgsp.MgspImportDTO;
import com.tl.bjts.swgl.glfw.model.dto.mgsp.MgspListDTO;
import com.tl.bjts.swgl.glfw.model.dto.mgsp.MgspSaveDTO;
import com.tl.bjts.swgl.glfw.model.vo.mgsp.MgspListVO;
import com.tl.bjts.swgl.glfw.service.MgspService;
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
 * @date: 2022/7/20
 * @description 税务机关自定义：敏感商品维护
 */
@Service
public class MgspServiceImpl implements MgspService {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private CommonService commonService;

    @Resource
    private JkglGyMgspSwjgModelMapper jkglGyMgspSwjgModelMapper;

    @Resource
    private JcfxDmCksptreeModelMapper jcfxDmCksptreeModelMapper;

    @Resource
    private CommonUtils commonUtils;

    /**
     * 新增或修改敏感商品
     * @param dto
     */
    @Override
    //@Transactional
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void save(MgspSaveDTO dto) {
        //获取当前登录用户对象
        SysUser currentUser = commonService.getCurrentUser();
        //获取当前登录用户的税务机关代码
        String swjgDm = currentUser.getSwjgDm();
        //获取当前操作人名称
        String czryMc = currentUser.getCzryMc();

        //校验表中是否已存在该税务机关代码和敏感商品代码的组合
        JkglGyMgspSwjgModel param = new JkglGyMgspSwjgModel();
        param.setSwjgDm(swjgDm);
        param.setMgspDm(dto.getMgspDm());
        isExist(param,dto.getId());

        //新增或修改对象
        JkglGyMgspSwjgModel model = null;
        //新增或修改标志，true表示插入，false表示修改
        Boolean flag = null;
        //主键id为null，表示新增
        if(null == dto.getId()){
            flag = true;
            logger.info("新增自定义敏感商品");
            //获取该自定义敏感商品的适用范围
            String preSwjgDm = TlUtils.getPreSwjgdm(swjgDm);
            //赋值
            model = new JkglGyMgspSwjgModel();
            BeanUtils.copyProperties(dto,model);
            model.setSwjgDm(swjgDm);
            model.setSwjgSyfw(preSwjgDm);
            model.setCrCzrymc(czryMc);
            model.setCrTime(new Date());
            Long val = commonService.nextVal("JKGL_GY_MGSP_SWJG");
            model.setId(new BigDecimal(val));
        }else { //主键id不为null，表示修改
            flag = false;
            logger.info("修改自定义敏感商品，id:{}",dto.getId());
            //赋值
            model = jkglGyMgspSwjgModelMapper.selectByPrimaryKey(dto.getId());
            if(null == model){
                throw new BusinessException("该自定义敏感商品不存在");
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
        MgspService mgspService = (MgspService) AopContext.currentProxy();
        mgspService.saveAction(model,flag);
    }

    /**
     * 执行插入或修改动作
     * @param model
     * @param flag
     */
    @Transactional
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void saveAction(JkglGyMgspSwjgModel model,Boolean flag){
        try{
            //主键id为null，表示新增
            if(flag){
                logger.info("新增自定义敏感商品，id:{}",model.getId());
                //插入
                jkglGyMgspSwjgModelMapper.insert(model);
            }else if(!flag) { //主键id不为null，表示修改
                logger.info("修改自定义敏感商品，id:{}",model.getId());
                //更新
                jkglGyMgspSwjgModelMapper.updateByPrimaryKey(model);
            }
        }catch (Exception e){
            logger.info("新增或修改自定义敏感商品出错：{}",e.getMessage());
            throw new BusinessException("保存自定义敏感商品出错");
        }
    }

    /**
     * 敏感商品列表查询
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<MgspListVO> list(MgspListDTO dto) {
        List<MgspListVO> list = null;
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
            list = jkglGyMgspSwjgModelMapper.list(dto);
        }catch (Exception e){
            logger.error("自定义敏感商品列表查询出错：{}",e.getMessage());
            throw new BusinessException("自定义敏感商品列表查询出错");
        }
        return list;
    }

    /**
     * (批量)注销敏感商品
     * @param dto
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void cancel(MgspCancelDTO dto) {
        try{
            jkglGyMgspSwjgModelMapper.cancel(dto);
        }catch (Exception e){
            logger.info("(批量)注销敏感商品出错：{}",e.getMessage());
            throw new BusinessException("注销自定义敏感商品出错");
        }
    }


    /**
     * 校验导入的敏感商品数据格式是否正确
     * @param list
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<JkglGyMgspSwjgModel> check(List<MgspImportDTO> list) {
        //校验文档中是否存在相同的敏感商品代码
        Map<String,Long> map = list.stream()
                .collect(Collectors.groupingBy(MgspImportDTO::getMgspDm,Collectors.counting()));
        if(map.size() < list.size()){
            List<String> mgspDms = new ArrayList<>();
            for (Map.Entry<String,Long> entry : map.entrySet()){
                if(entry.getValue() != 1){
                    mgspDms.add(entry.getKey());
                }
            }
            String str = mgspDms.stream().collect(Collectors.joining(","));
            throw new BusinessException("导入的数据中存在相同的敏感商品代码：" + str);
        }

        List<JkglGyMgspSwjgModel> result = new ArrayList<>();
        //获取当前登录用户对象
        SysUser currentUser = commonService.getCurrentUser();
        //获取当前登录用户的税务机关代码
        String swjgDm = currentUser.getSwjgDm();
        //获取当前操作人名称
        String czryMc = currentUser.getCzryMc();
        //获取该自定义敏感商品的适用范围
        String preSwjgDm = TlUtils.getPreSwjgdm(swjgDm);
        //插入对象
        JkglGyMgspSwjgModel model = null;
        //记录当前所在行
        int count = 2;
        //时间格式
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
        Date yxqQ = null;
        Date yxqZ = null;
        //敏感商品名称
        String mgspMc = "";
        //启用标志代码
        String qybz = "";
        //风险描述
        String fxms = null;
        //查询组合是否已存在参数
        JkglGyMgspSwjgModel param = new JkglGyMgspSwjgModel();
        for(MgspImportDTO item : list){
            //1、校验敏感商品代码是否正确
            mgspMc = jcfxDmCksptreeModelMapper.getCkspMcByDm(item.getMgspDm());
            if(StringUtils.isEmpty(mgspMc)){
                throw new BusinessException("文档第"+count+"行中：敏感商品代码不存在");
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
            param.setMgspDm(item.getMgspDm());
            try{
                isExist(param,null);
            }catch (BusinessException e){
                throw new BusinessException("文档第"+count+"行，已存在该敏感商品");
            }

            //主键id
            //Long val = commonService.nextVal("JKGL_GY_MGSP_SWJG");

            //6、赋值
            model = new JkglGyMgspSwjgModel();
            model.setSwjgDm(swjgDm);
            model.setSwjgSyfw(preSwjgDm);
            model.setMgspDm(item.getMgspDm());
            model.setMgspMc(mgspMc);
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
     * 批量插入敏感商品
     * @param list
     */
    @Override
    @Transactional
    //@TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void batchInsert(List<JkglGyMgspSwjgModel> list) {
        list.forEach(obj -> {
            //主键id
            Long val = commonService.nextVal("JKGL_GY_MGSP_SWJG");
            obj.setId(new BigDecimal(val));
        });
        try{
            jkglGyMgspSwjgModelMapper.insertBatch(list);
        }catch (Exception e){
            logger.error("导入敏感商品出错：{}",e.getMessage());
            throw new BusinessException("导入敏感商品出错");
        }
    }

    /**
     * 校验表中是否已存在该税务机关代码和敏感商品代码的组合
     * @param param
     * @param id
     */
    private void isExist(JkglGyMgspSwjgModel param,BigDecimal id){
        JkglGyMgspSwjgModel jkglGyMgspSwjgModel = jkglGyMgspSwjgModelMapper.selectOne(param);
        if(null != jkglGyMgspSwjgModel){
            //新增时上述组合已存在，或者修改时数据库中已存在上述组合，且id与入参中的不一致
            if(null == id ||
                    (null != id && !id.equals(jkglGyMgspSwjgModel.getId()))){
                throw new BusinessException("已存在该敏感商品");
            }
        }
    }
}
