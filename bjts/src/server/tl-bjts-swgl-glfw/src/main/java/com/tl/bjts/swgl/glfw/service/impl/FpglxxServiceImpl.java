package com.tl.bjts.swgl.glfw.service.impl;

import com.tl.bjts.swgl.glfw.dao.JdglMapper;
import com.tl.bjts.swgl.glfw.dao.TlSbdrFilemodeProfileMapper;
import com.tl.bjts.swgl.glfw.dao.TlUserFpglProfileMapper;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.SysUser;
import com.tl.bjts.swgl.glfw.model.TreeNode;
import com.tl.bjts.swgl.glfw.model.domain.jdgl.TlSbdrFilemodeProfile;
import com.tl.bjts.swgl.glfw.model.domain.jdgl.TlSbdrFilemodeProfileExample;
import com.tl.bjts.swgl.glfw.model.domain.jdgl.TlUserFpglProfile;
import com.tl.bjts.swgl.glfw.model.vo.QxSwjgVo;
import com.tl.bjts.swgl.glfw.model.vo.UserInfoVo;
import com.tl.bjts.swgl.glfw.model.vo.jdgl.JdModeVo;
import com.tl.bjts.swgl.glfw.service.FpglxxService;
import com.tl.bjts.swgl.glfw.service.SysBaseService;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.subject.Subject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.*;

/**
 * @Author：Mamf
 * @Date: 2017/7/17.
 * @Description:
 */

@Service
public class FpglxxServiceImpl implements FpglxxService {

    private Logger LOGGER = LoggerFactory.getLogger(this.getClass());

    @Autowired
    JdglMapper jdglMapper;

    @Autowired
    private TlUserFpglProfileMapper fpglMapper;

    @Autowired
    private TlSbdrFilemodeProfileMapper filemodeMapper;

    @Autowired
    private CommonService commonService;
    @Autowired
    SysBaseService sysBaseService;

    @Override
    public List<UserInfoVo> queryFpglxx(String czryDm, String swjgDm, String zsjgDm, String flgl, String jsMode) {

        List<UserInfoVo> userInfoVos;
        Map<String ,String> parmMap=new HashMap<>();
        parmMap.put("czryDm",czryDm);
        if (swjgDm!=null){
            parmMap.put("swjgDm", TlUtils.getPreSwjgdm(swjgDm)); //根据权限税务机关代码取值
        }
        parmMap.put("zsjgDm",zsjgDm);
        parmMap.put("flgl",flgl);
        parmMap.put("jsMode",jsMode);
        LOGGER.info("【queryFpglxx】："+parmMap);
        userInfoVos = jdglMapper.queryfpglView(parmMap);
        return userInfoVos;
    }

    @Override
    @Transactional
    public int addFpglxx(TlUserFpglProfile fpglxx) {
        
        if(fpglxx.getId()==null||fpglxx.getId()==0L){
            fpglxx.setId(commonService.nextVal("SYS_CFG_CZRY_FPGL"));
            fpglxx.setQybz("Y");
            fpglxx.setUptime(null);
            fpglxx.setUpname(null);
            LOGGER.info("【addFpglxx】："+fpglxx);
            return fpglMapper.insert(fpglxx);
        }else{
            LOGGER.info("【updateFpglxx】："+fpglxx);
            TlUserFpglProfile userFpglProfile = fpglMapper.selectByPrimaryKey(fpglxx.getId());
            userFpglProfile.setCzryDm(fpglxx.getCzryDm());
            if (fpglxx.getSwjgDm()!=null){
                userFpglProfile.setSwjgDm(fpglxx.getSwjgDm()); // 2018 12-25 zhouxi
            }

            userFpglProfile.setZsjgDmSet(fpglxx.getZsjgDmSet());
            userFpglProfile.setFlglSet(fpglxx.getFlglSet());
            userFpglProfile.setJsmodeSet(fpglxx.getJsmodeSet());
            userFpglProfile.setQybz(fpglxx.getQybz());
            userFpglProfile.setUpname(fpglxx.getUpname());
            userFpglProfile.setUptime(fpglxx.getUptime());

            userFpglProfile.setLimitSc(fpglxx.getLimitSc());
            userFpglProfile.setLimitQt(fpglxx.getLimitQt());
            userFpglProfile.setLimitWm(fpglxx.getLimitWm());
            userFpglProfile.setCntWm(fpglxx.getCntWm());
            userFpglProfile.setCntQt(fpglxx.getCntQt());
            userFpglProfile.setCntSc(fpglxx.getCntSc());
            return fpglMapper.updateByPrimaryKey(userFpglProfile);
        }

    }

    @Override
    public int delteFpglxx(Long id) {
        LOGGER.info("【delteFpglxx】："+id);
        return fpglMapper.deleteByPrimaryKey(id);
    }

    @Override
    public Integer getJdfs(String swjgDm) {
        LOGGER.info("【getJdfs】："+swjgDm);
        return jdglMapper.checkJdMode(swjgDm);
    }

    @Override
    @Transactional
    public void addJdMode(JdModeVo jdModeVo) {
        List<TlSbdrFilemodeProfile> filemodes = getFilemodeBySwjgDm(jdModeVo.getSwjgDm());
        if(!CollectionUtils.isEmpty(filemodes)){
            LOGGER.error("当前税务机关已存在接单方式配置:"+jdModeVo.toString());
            throw new BusinessException("当前税务机关已存在接单方式配置");
        }
        TlSbdrFilemodeProfile fileMode = vo2po(jdModeVo);
        Long id = commonService.nextVal("SYS_CFG_SBDR_FILEMODE");
        fileMode.setId(id);
        SysUser user = commonService.getCurrentUser();
        fileMode.setCrtime(new Date());
        fileMode.setCrname(user.getCzryDm());

        int row = filemodeMapper.insert(fileMode);
        if(row < 1){
            LOGGER.error("新增分单方式失败:"+fileMode.toString());
            throw new BusinessException("新增分单方式失败");
        }
        LOGGER.info("新增分单方式成功:"+fileMode.toString());
    }

    @Override
    public void updateJdMode(JdModeVo jdModeVo) {
        TlSbdrFilemodeProfile fileMode = vo2po(jdModeVo);
        SysUser user = commonService.getCurrentUser();
        fileMode.setUptime(new Date());
        fileMode.setUpname(user.getCzryDm());
        int row = filemodeMapper.updateByPrimaryKeySelective(fileMode);
        if(row < 1){
            LOGGER.error("更新分单方式失败:"+fileMode.toString());
            throw new BusinessException("更新分单方式失败");
        }
    }


    @Override
    public JdModeVo getJdModeVo(String swjgDm) {
        JdModeVo vo = new JdModeVo();
        List<TlSbdrFilemodeProfile> filemodes = getFilemodeBySwjgDm(swjgDm);
        if(CollectionUtils.isEmpty(filemodes) ){
            return null;
        }
        if( filemodes.size()>1){
            throw new BusinessException("查询出多条记录");
        }
        TlSbdrFilemodeProfile filemode = filemodes.get(0);

        vo.setFlgl(filemode.getFlglSet());
        vo.setId(filemode.getId());
        vo.setJdMode(filemode.getJdMode());
        vo.setJsMode(filemode.getJsmodeSet());
        vo.setSbywbDm(filemode.getSbywbSet());
        vo.setQybz(filemode.getQybz());
        vo.setSwjgDm(filemode.getCode());
        vo.setYjClose(filemode.getYjClose());

        return vo;
    }

    @Override
    public List<TreeNode> getQxswjgdmList(SysUser u) {
        List<TreeNode> list=new ArrayList<>();
        QxSwjgVo qxSwjgVo = jdglMapper.getQxswjgVo(u.getCzryDm());
        String qxSwjd="";
        if (StringUtils.isNotBlank(qxSwjgVo.getQxSwjg())){
            qxSwjd=qxSwjgVo.getQxSwjg();
        }else {
            qxSwjd=qxSwjgVo.getSwjgDm();
        }
        String[] var1=qxSwjd.split(",");
        if (var1.length>1){
            for (int i=0;i<var1.length;i++){
                list.addAll(commonService.getTsjgTree(TlUtils.getPreSwjgdm(var1[i])));
            }
        }else {
             list=commonService.getTsjgTree(TlUtils.getPreSwjgdm(qxSwjd));
        }
        return list;
    }


    private List<TlSbdrFilemodeProfile> getFilemodeBySwjgDm(String swjgDm){

        TlSbdrFilemodeProfileExample example = new TlSbdrFilemodeProfileExample();
        TlSbdrFilemodeProfileExample.Criteria criteria = example.createCriteria();
        criteria.andCodeEqualTo(swjgDm);
        List<TlSbdrFilemodeProfile> filemodes = filemodeMapper.selectByExample(example);
        return filemodes;

    }

    private TlSbdrFilemodeProfile vo2po(JdModeVo vo){
        TlSbdrFilemodeProfile filemode = new TlSbdrFilemodeProfile();
        filemode.setCode(vo.getSwjgDm());
        filemode.setCodetype("GS");
        filemode.setFlglSet(vo.getFlgl());
        filemode.setId(vo.getId());
        filemode.setJdMode(vo.getJdMode());
        filemode.setJsmodeSet(vo.getJsMode());
        filemode.setSbywbSet(vo.getSbywbDm());
        filemode.setQybz(vo.getQybz());
        filemode.setYjClose(vo.getYjClose());

        return filemode;
    }

    @Override
    public int queryUsersByFpglCount(Map parmMap) {
        List<UserInfoVo> retList;
        retList= jdglMapper.queryUsersWithFpgl(parmMap);
        return retList.size();
    }

    @Override
    public List<UserInfoVo> queryUsersByFpgl(Map<String,String> parmMap) {
        List<UserInfoVo> retList;

        String offset=parmMap.get("offset");
        String size=parmMap.get("size");
        if(StringUtils.isNotBlank(offset)&&StringUtils.isNotBlank(size)) {
            String start = offset;
            int temp = Integer.parseInt(offset) + Integer.parseInt(size) - 1;
            String end = Integer.valueOf(temp) + "";
            parmMap.put("start", start);
            parmMap.put("end", end);
        }
        LOGGER.info("【queryUsersByFpgl】："+parmMap);
        retList = jdglMapper.queryUsersWithFpgl(parmMap);
        return retList;
    }


}
