package com.tl.bjts.swgl.glfw.service.impl;

import com.github.pagehelper.PageHelper;
import com.google.gson.Gson;
import com.tl.bjts.swgl.glfw.dao.NoticeMapper;
import com.tl.bjts.swgl.glfw.dao.RbacMapper;
import com.tl.bjts.swgl.glfw.dao.TlSWJGProfileMapper;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.ResultCode;
import com.tl.bjts.swgl.glfw.model.SysUser;
import com.tl.bjts.swgl.glfw.model.TreeNode;
import com.tl.bjts.swgl.glfw.model.domain.TlSWJGProfile;
import com.tl.bjts.swgl.glfw.model.domain.TlSWJGProfileExample;
import com.tl.bjts.swgl.glfw.model.vo.TbsjVo;
import com.tl.bjts.swgl.glfw.utils.TlConst;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import com.tl.common.ext.model.BaseListDTO;
//import com.tl.mq.biz.MQClient;
//import com.tl.mq.model.TLMessage;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.subject.Subject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Service
public class CommonService {
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private RbacMapper rbacMapper;

    @Autowired
    NoticeMapper noticeMapper;

    @Autowired
    TlSWJGProfileMapper swjgProfileMapper;

    @Autowired
    Environment evn;

//    @Autowired
//    MQClient mqclient;

    public <T extends BaseListDTO> void setPageParam(T t){
        PageHelper.startPage(t.getPageNo(),t.getPageSize(),t.getOrderSql());
    }

    public Long nextVal(String tblname) {
        Long nextval=null;
        boolean f = true;

        try {
            while (f) {
                /*
                * 首先获取该数据库表对应的序列号
                * */
                nextval = rbacMapper.selectCurvalue(tblname);
                if (nextval == null || nextval <= 0) {//不存在，则插入
                    try {
                        nextval = 10000L;
                        int r = rbacMapper.insert( tblname, nextval);
                        /*
                        * 插入成功，则表面获取序列号成功
                        * */
                        if (r > 0){
                            f = false;
                        }else{
                            logger.error("插入失败(" + tblname + "),然后重新尝试获取学序列号");
                        }

                    } catch (Exception e) {
                        logger.error("插入失败(" + tblname + "),然后重新尝试获取学序列号:", e);
                    }
                } else {//已经存在

                    try {
                        int rows = rbacMapper.updateToNextVal(tblname, nextval);
                        nextval = nextval + 1;
                        if (rows == 1) {
                            /*
                            * 更新成功，及获取序列号成功
                            * */
                            f = false;
                        } else {
                            logger.error("更新获取序列号失败(" + tblname + "),然后重新尝试获取学序列号");
                        }
                    } catch (Exception e) {
                        logger.error("更新获取序列号失败(" + tblname + "),然后重新尝试获取学序列号：", e);
                    }
                }
            }
        } catch (Exception e) {

            logger.error("主键获取失败",e);
            throw new BusinessException(ResultCode.SERVICE_BUSY);
        }

        return nextval;
    }

    public SysUser getCurrentUser(){
        Subject subject = SecurityUtils.getSubject();
        String userStr = (String) subject.getSession().getAttribute(TlConst.USER);
        if(StringUtils.isBlank(userStr)){
            logger.error("获取不到缓存中的用户信息");
            throw new BusinessException(ResultCode.NO_LOGIN);
        }
        return new Gson().fromJson(userStr,SysUser.class);

    }



    public String getQxdm( ){
        String swjgDm = getCurrentUser().getSwjgDm();
        return TlUtils.getPreSwjgdm(swjgDm);
    }

    /**
     * 当前环境是否支持数据库
     *  生产环境 全部返回true
     * @return
     *
     */
    public boolean supportDb(){
        String profiles = evn.getProperty("spring.profiles.active");
        return profiles.equals("pro");
    }


//    public void pushGatewayByMqMsg(String nsrsbh,String routkey,String gsonMsg,String pushType){
//        TLMessage msg = new TLMessage();
//        msg.setTopic(TlConst.gateWayTopic);
//        msg.setTag(TlConst.gateWayTag);
//        msg.setNsrsbh(nsrsbh);
//        msg.setRebackTopic(TlConst.glDMgtTopic);
//        msg.setRebackTag(TlConst.glDMgtTag);
//        msg.setTransno(String.valueOf(System.nanoTime())+":"+pushType+":"+routkey);
//        msg.setHash("");
//        msg.setBody(gsonMsg);
//
//        logger.info("向网关推送MQ数据：{}",msg.getTransno());
//
//        try {
//            mqclient.postASync(msg);
//        } catch (Exception e) {
//            logger.info("向网关推送MQ数据出错：",e);
//            throw new BusinessException("向网关推送MQ数据出错");
//        }
//    }

    /**
     * 同步数据
     * 将状态变动的数据同步到云端
     * @param mainId
     * @param tblx
     */
    public  void insertDtbsj(Long mainId, String tblx) {
        TbsjVo dtbsj = new TbsjVo();
        dtbsj.setMainid(mainId);
        dtbsj.setTblxDm(tblx);
        dtbsj.setCjsj(new Date());
        dtbsj.setTbcs(0);
        dtbsj.setYxj(0);//优先级设置为0：表示最优先
        rbacMapper.insertDbsj(dtbsj);
    }

    /**
     * 同步数据
     * 将状态变动的数据同步到云端
     * @param mainId
     * @param tblx 同步类型
     * @param yxj 优先级
     */
    public  void insertDtbsj(Long mainId, String tblx, Integer yxj) {
        TbsjVo dtbsj = new TbsjVo();
        dtbsj.setMainid(mainId);
        dtbsj.setTblxDm(tblx);
        dtbsj.setCjsj(new Date());
        dtbsj.setTbcs(0);
        dtbsj.setYxj(yxj);//优先级设置为0：表示最优先
        rbacMapper.insertDbsj(dtbsj);
    }

    public List<TreeNode> getTsjgTree(String swjgDm) {
        List<TreeNode> third = new ArrayList<>();
        List<TreeNode> five = new ArrayList<>();
        List<TreeNode> seven = new ArrayList<>();
        List<TreeNode> nine = new ArrayList<>();
        List<TreeNode> eleven = new ArrayList<>();
        int dmlength = swjgDm.length();
        List<TlSWJGProfile> swjgProfileList = getTsjgList(swjgDm);

        TreeNode tn;
        for (TlSWJGProfile profile : swjgProfileList) {
            tn = new TreeNode();
            int length = TlUtils.getPreSwjgdm(profile.getSwjgDm()).length();
            switch (length) {
                case 3:
                    covert2TreeNode(profile, tn);
                    third.add(tn);
                    break;
                case 5:
                    covert2TreeNode(profile, tn);
                    five.add(tn);
                    break;
                case 7:
                    covert2TreeNode(profile, tn);
                    seven.add(tn);
                    break;
                case 9:
                    covert2TreeNode(profile, tn);
                    nine.add(tn);
                    break;
                case 11:
                    covert2TreeNode(profile, tn);
                    eleven.add(tn);
                    break;
            }
        }
        appendChild2Parent(five, third);
        appendChild2Parent(seven, five);
        appendChild2Parent(nine, seven);
        appendChild2Parent(eleven, nine);

        if (dmlength >= 11) {
            return eleven;
        }
        if (dmlength >= 9) {
            return nine;
        }
        if (dmlength >= 7) {
            return seven;
        }
        if (dmlength >= 5) {
            return five;
        }
        if (dmlength >= 3) {
            return third;
        }
        return new ArrayList<>();
    }

    /**
     * 根据权限税务机关代码获取退税机关代码列表
     *
     * @param swjgDm 权限税务机关代码
     * @return
     */
    public List<TlSWJGProfile> getTsjgList(String swjgDm) {
        TlSWJGProfileExample exp = new TlSWJGProfileExample();
        TlSWJGProfileExample.Criteria criteria = exp.createCriteria();
        criteria.andQybzEqualTo("Y");
        criteria.andTsjgBzEqualTo("1");
        criteria.andSwjgDmLike(swjgDm + "%");
        exp.setOrderByClause(" swjg_dm");
        List<TlSWJGProfile> swjgProfiles = swjgProfileMapper.selectByExample(exp);
        return swjgProfiles;
    }

    private void covert2TreeNode(TlSWJGProfile profile, TreeNode tn) {
        tn.setId(profile.getSwjgDm());
        tn.setText(profile.getSwjgJc());
        tn.setSjSwjgDm(profile.getSwjgDmSj());
    }

    private void appendChild2Parent(List<TreeNode> trs, List<TreeNode> ptrs) {
        if(CollectionUtils.isEmpty(trs)){//如果没有子类，父类的item空数组转为null
            transferEmptyArr2Null(ptrs);
            return;
        }

        for (TreeNode tr : trs) {
            for (TreeNode ptr : ptrs) {
                if (ptr.getId().equals(tr.getSjSwjgDm())) {
                    ptr.getItem().add(tr);
                }
            }
        }
    }

    /**
     * 根据税务机关代码查询名称
     * @param swjgdm
     * @return
     */
    public String getSwjgmcByDm(String swjgdm){
        if(StringUtils.isBlank(swjgdm)){
            return null;
        }
        return noticeMapper.getSwjgmcBySwjgdm(swjgdm);
    }

    /**
     * item如果为空数据，则赋值null
     * @param trs
     */
    private void transferEmptyArr2Null(List<TreeNode> trs) {
        for (TreeNode tr : trs) {
            tr.setItem(null);
        }
    }

}
