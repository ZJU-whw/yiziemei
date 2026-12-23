package com.tl.bjts.swgl.cxfw.service.impl;

import com.github.pagehelper.PageHelper;
import com.google.gson.Gson;

import com.tl.bjts.swgl.cxfw.dao.RbacMapper;
import com.tl.bjts.swgl.cxfw.dao.TlMapper;
import com.tl.bjts.swgl.cxfw.dao.TlSWJGProfileMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.ResultCode;
import com.tl.bjts.swgl.cxfw.model.StreetTreeNode;
import com.tl.bjts.swgl.cxfw.model.TreeNode;
import com.tl.bjts.swgl.cxfw.model.domain.*;
import com.tl.bjts.swgl.cxfw.utils.SnippetUtils;
import com.tl.bjts.swgl.cxfw.utils.TlConst;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.common.ext.model.BaseListDTO;
import com.tl.common.utils.SpringContextUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.subject.Subject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class CommonService {
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private RbacMapper rbacMapper;

    @Autowired
    TlSWJGProfileMapper tlSWJGProfileMapper;

    @Autowired
    TlMapper tlMapper;

    public <T extends BaseListDTO> void setPageParamWithOrder(T t){
        PageHelper.startPage(t.getPageNo(),t.getPageSize(),t.getOrderSql());
    }

    public <T extends BaseListDTO> void setPageParam(T t){
        PageHelper.startPage(t.getPageNo(),t.getPageSize());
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

    /**
     * 获取本地ip地址
     * @return
     */
    public static String getLocalhostIp(){
        InetAddress addr = null;
        String hostAddress = "";
        try {
            addr = InetAddress.getLocalHost();
            hostAddress = addr.getHostAddress();
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
        return hostAddress;
    }


    /**
     * 获取当前数据库时间戳（mysql）
     * @return 当前数据库时间戳
     */
    public static Long getCurrentTimeMillisMysql(){
        try {
            Long timeMillis = ((TlMapper) SpringContextUtil.getBean("tlMapper")).getCurrentTimeMillis();
            return timeMillis;
        }catch (Exception e){
            return System.currentTimeMillis();
        }
    }



    public String getQxdm( ){
        String swjgDm = getCurrentUser().getSwjgDm();
        return TlUtils.getPreSwjgdm(swjgDm);
    }


    /**
     * 根据权限税务机关代码获取退税机关代码列表
     *
     * @param swjgDm 权限税务机关代码
     * @return
     */
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public List<TlSWJGProfile> getTsjgList(String swjgDm,String nodeType) {
        TlSWJGProfileExample exp = new TlSWJGProfileExample();
        TlSWJGProfileExample.Criteria criteria = exp.createCriteria();
        criteria.andQybzEqualTo("Y");
        //如果税务机关树为三级，则需要加上退税机关标志等于1的限制条件
        if(StringUtils.isNotBlank(nodeType) && nodeType.equals(TlConst.SWJG_TREE_THREE)){
            criteria.andTsjgBzEqualTo("1");
        }
        criteria.andSwjgDmLike(swjgDm + "%");
        exp.setOrderByClause(" swjg_dm");
        List<TlSWJGProfile> swjgProfiles = tlSWJGProfileMapper.selectByExample(exp);
        return swjgProfiles;
    }

    /**
     * 获取税务机关树
     * @param swjgDm  税务机关代码
     * @param nodeType  树节点种类
     * @return
     */
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public List<TreeNode> getTsjgTree(String swjgDm,String nodeType) {
        List<TreeNode> third = new ArrayList<>();
        List<TreeNode> five = new ArrayList<>();
        List<TreeNode> seven = new ArrayList<>();
        List<TreeNode> nine = new ArrayList<>();
        List<TreeNode> eleven = new ArrayList<>();
        int dmlength = swjgDm.length();
        List<TlSWJGProfile> swjgProfileList = getTsjgList(swjgDm,nodeType);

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
     * item如果为空数据，则赋值null
     * @param trs
     */
    private void transferEmptyArr2Null(List<TreeNode> trs) {
        for (TreeNode tr : trs) {
            tr.setItem(null);
        }
    }

    /**
     * 获取街道乡镇树
     * @param swjgDm  税务机关代码 例如13301000000
     * @param preSwjgdm  权限税务机关  例如13301
     * @return
     */
    @TargetDataSource(name= MultipleDataSourceHolder.JDGL)
    public List<StreetTreeNode> getStreetTree(String swjgDm,String preSwjgdm) {
        List<StreetTreeNode> proviceList = new ArrayList<>(); //省
        List<StreetTreeNode> cityList = new ArrayList<>(); //市
        List<StreetTreeNode> districtList = new ArrayList<>(); //区、县
        List<StreetTreeNode> streetTreeList = new ArrayList<>(); //街道、乡镇

        //根据税务机关代码查询行政区划列表
        List<DmXzqhModel> xzqhList = tlMapper.queryXzqhList(preSwjgdm);
        StreetTreeNode tn;
        for(DmXzqhModel xzqhModel: xzqhList){
            tn = new StreetTreeNode();
            int length = TlUtils.getPreSwjgdm(xzqhModel.getXzqhDm()).length();
            covert2Street4Xzqh(xzqhModel,tn);
            switch (length) {
                case 2:
                    proviceList.add(tn);
                    break;
                case 4:
                    cityList.add(tn);
                    break;
                case 6:
                    districtList.add(tn);
                    break;
            }
        }

        //查询街道乡镇列表
        List<DmJdxzModel> jdxzList = tlMapper.queryJdxzList();
        for(DmJdxzModel jdxzModel: jdxzList){
            tn = new StreetTreeNode();
            covert2Street4Jdxz(jdxzModel,tn);
            streetTreeList.add(tn);
        }
        //下级添加到升级
        appendChild2Parent4Street(cityList,proviceList);
        appendChild2Parent4Street(districtList,cityList);
        appendChild2Parent4Street(streetTreeList,districtList);
        appendChild2Parent4Street(new ArrayList<>(),streetTreeList);

        //根据税务机关获取行政区划
        DmXzqhModel  xzqhModel = tlMapper.queryXzqhBySwjgdm(swjgDm);
        if(xzqhModel == null){
            return new ArrayList<>();
        }
        //获取行政区划的返回标志，如果行政区划代码为省级代码如330000，调用getPreSwjgdm后，返回33;如果市级代码330100，调用后返回3301
        int retFlag = TlUtils.getPreSwjgdm(xzqhModel.getXzqhDm()).length();
        if(retFlag == 2){
            return proviceList;
        }else if(retFlag == 4){
            return cityList;
        }else if(retFlag == 6){
            return districtList;
        }else{
            return new ArrayList<>();
        }
    }

    /**
     * 省市区转为树节点
     * @param profile
     * @param tn
     */
    private void covert2Street4Xzqh(DmXzqhModel profile, StreetTreeNode tn) {
        tn.setId(profile.getXzqhDm());
        tn.setText(profile.getXzqhMc());
        tn.setSjDm(profile.getSjxzqhDm());
    }

    /**
     * 街道乡镇转为树节点
     * @param profile
     * @param tn
     */
    private void covert2Street4Jdxz(DmJdxzModel profile, StreetTreeNode tn) {
        tn.setId(profile.getJdxzDm());
        tn.setText(profile.getJdxzMc());
        tn.setSjDm(profile.getXzqhxzDm());
    }

    /**
     * 把下级的街道信息加入上级中
     * @param trs  下级
     * @param ptrs  上级
     */
    private void appendChild2Parent4Street(List<StreetTreeNode> trs, List<StreetTreeNode> ptrs) {
        if(CollectionUtils.isEmpty(trs)){//如果没有子类，父类的item空数组转为null
            transferEmptyArr2Null4Street(ptrs);
            return;
        }
        for (StreetTreeNode tr : trs) {
            for (StreetTreeNode ptr : ptrs) {
                if (ptr.getId().equals(tr.getSjDm())) {
                    ptr.getItem().add(tr);
                }
            }
        }
    }

    /**
     * item如果为空数据，则赋值null
     * @param trs
     */
    private void transferEmptyArr2Null4Street(List<StreetTreeNode> trs) {
        for (StreetTreeNode tr : trs) {
            tr.setItem(null);
        }
    }
}
