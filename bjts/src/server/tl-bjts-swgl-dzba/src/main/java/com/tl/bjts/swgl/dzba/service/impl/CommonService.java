package com.tl.bjts.swgl.dzba.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.google.gson.Gson;
import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.dao.CommonMapper;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.PageInfoIncludeSum;
import com.tl.bjts.swgl.dzba.model.ResultCode;
import com.tl.bjts.swgl.dzba.model.SysUser;
import com.tl.bjts.swgl.dzba.model.domain.Nsrxx;
import com.tl.bjts.swgl.dzba.model.domain.TreeNode;
import com.tl.bjts.swgl.dzba.model.vo.common.SwjgInfo;
import com.tl.bjts.swgl.dzba.utils.TlConsUtilV2;
import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import com.tl.bjts.swgl.dzba.utils.TlUtils;
import com.tl.common.ext.model.BaseListDTO;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.utils.StringUtils;
import com.tl.common.utils.DateTimeUtils;
import com.tl.common.utils.MD5;
import com.tl.common.utils.SpringContextUtil;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @描述: 通用服务
 * @作者: likun
 * @时间: 2021/3/8 18:18
 */
@Service
public class CommonService {
    @Autowired
    CommonMapper commonMapper;
    @Autowired
    AppProperties appProperties;

    private static final ThreadLocal<String> FLAG_CONTEXT = new ThreadLocal<>();

    /**
     * 设置flag标识到当前线程
     */
    public static void setFlag(String flag) {
        FLAG_CONTEXT.set(flag);
    }

    /**
     * 从当前线程获取flag标识
     */
    public static String getFlag() {
        return FLAG_CONTEXT.get();
    }

    /**
     * 清除当前线程的flag标识（必须手动清除，避免内存泄漏）
     */
    public static void clearFlag() {
        FLAG_CONTEXT.remove();
    }

    /**
     * 计算任务请求hash
     * @param taskReq 请求参数
     * @return
     */
    public static String getTaskHash(String taskReq){
         if(StringUtils.isEmpty(taskReq)){
             return null;
         }
        try{
            byte[] bytes = taskReq.getBytes(StandardCharsets.UTF_8);
            return MD5.digest(bytes);
        }catch (Exception e){
            throw new BusinessException("计算任务Hash值出错");
        }
    }

    /**
     * 获取提取标志
     *   提取标志规则为:服务器ip+时间戳
     * @return
     */
    public static String getTqbz(){
        String s = String.valueOf(System.nanoTime());
        InetAddress addr = null;
        try {
            addr = InetAddress.getLocalHost();
            String hostAddress = addr.getHostAddress();
            if(org.apache.commons.lang3.StringUtils.isNotBlank(hostAddress) && hostAddress.length()<24){
                return hostAddress+"-"+s;
            }else {
                return s;
            }
        } catch (Exception e) {
            return s;
        }
    }

    public String getQxdm( ){
        String swjgDm = getCurrentUser().getSwjgDm();
        return TlUtils.getPreSwjgdm(swjgDm);
    }

    public SysUser getCurrentUser(){
        Subject subject = SecurityUtils.getSubject();
        String userStr = (String) subject.getSession().getAttribute(TlConstUtil.USER);
        if(org.apache.commons.lang3.StringUtils.isBlank(userStr)){
            throw new BusinessException(ResultCode.NO_LOGIN);
        }
        return new Gson().fromJson(userStr,SysUser.class);

    }

    /**
     * 创建使用threadLocal方式的对象实例
     * @param threadLocal ThreadLocal
     * @param target 目标类
     * @param <T>
     * @return 拥有副本的目标对象实例
     */
    public static  <T> T getInstance(ThreadLocal threadLocal,Class<T> target){
        //获得泛型类型参数;
        T instance = (T)threadLocal.get();
        if (instance == null) {
            try {
                instance = target.newInstance();
            } catch (Exception e) {
                throw new BusinessException("创建实例失败");
            }
            threadLocal.set(instance);
        }
        return instance;
    }

    /**
     * 根据文件路径校验文件是否存在
     * @param filePath 文件路径
     * @return
     */
    public static boolean checkFile(String filePath){
        File file = new File(filePath);
        return file.exists();
    }

    /*
   * 获取文件流
   * */
    public static byte[] getFile(String localFilePath){
        byte[] bytes = null;
        FileInputStream fis = null;
        try {
            fis = new FileInputStream(new File(localFilePath));
            bytes  = new byte[fis.available()];
            fis.read(bytes);
        }catch (Exception e) {
            e.printStackTrace();
        }finally {
            try {
                if(fis !=null){
                    fis.close();
                }
            }catch (IOException e){
                e.printStackTrace();
            }
        }
        return bytes;
    }

    /**
     * 该方法的目的是以数据库时间为准，不以服务器时间为准（多台服务器的情况下，可能不同服务器的时间不同）
     * 从数据库中获取系统当前时间
     * @return 系统当前时间
     */
    public static Date getCurrentTime(){
        try {
            Date date = DateTimeUtils.parseFullTime(((CommonMapper)SpringContextUtil.getBean("commonMapper")).getCurrentTimeStr());
            try {
                /**
                 *  由于获取的数据库的时间可能存在误差，所以这里使用服务器时间再次获取，并作比较，如果前后时间相差两天，则使用服务器时间
                 */
                Date severDate = new Date();
                if (date.after(DateUtils.addDays(severDate, 1))) {
                    return severDate;
                } else if (date.before(DateUtils.addDays(severDate, -1))) {
                    return severDate;
                }
            } catch (Exception e) {
                 return new Date();
            }
            return date;
        }catch (Exception e){
            return new Date();
        }
    }

    /**
     * 获取当前数据库时间戳（mysql）
     * @return 当前数据库时间戳
     */
    public static Long getCurrentTimeMillis(){
        try {
            Long timeMillis = ((CommonMapper) SpringContextUtil.getBean("commonMapper")).getCurrentTimeMillis();
            return timeMillis;
        }catch (Exception e){
            return System.currentTimeMillis();
        }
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

    public static String swywbDm2Name(String sbywbDm) {
        if(org.apache.commons.lang3.StringUtils.isBlank(sbywbDm)){
            return null;
        }
        if(TlConstUtil.SBYWBDM_WM_MTS.equals(sbywbDm)){
            return TlConstUtil.SBYWBDM_WM_MTS_NAME;
        }else if(TlConstUtil.SBYWBDM_SC_MDT.equals(sbywbDm)){
            return TlConstUtil.SBYWBDM_SC_MDT_NAME;
        }else if(TlConstUtil.SBYWBDM_WZF_DBTS.equals(sbywbDm)){
            return TlConstUtil.SBYWBDM_WZF_DBTS_NAME;
        }
        return null;
    }

    /**
     * 核查类型转化
     * @param inspectType 核查类型
     * @return
     */
    public static String inspectTypeCode2Name(String inspectType) {
        if(org.apache.commons.lang3.StringUtils.isBlank(inspectType)){
            return null;
        }
        if(TlConstUtil.INSPECT_TYPE_HC.equals(inspectType)){
            return TlConstUtil.INSPECT_TYPE_HC_NAME;
        }else if(TlConstUtil.INSPECT_TYPE_SD.equals(inspectType)){
            return TlConstUtil.INSPECT_TYPE_SD_NAME;
        }
        return null;
    }

    /**
     * 文书类型转化
     * @param wslx 文书类型类型
     * @return
     */
    public static String wslxCode2Name(String wslx) {
        if(org.apache.commons.lang3.StringUtils.isBlank(wslx)){
            return null;
        }
        if(TlConstUtil.INSPECT_NOTICE_WSLX_DZHC.equals(wslx)){
            return TlConstUtil.INSPECT_NOTICE_WSLX_DZHC_NAME;
        }else if(TlConstUtil.INSPECT_NOTICE_WSLX_DZSD.equals(wslx)){
            return TlConstUtil.INSPECT_NOTICE_WSLX_DZSD_NAME;
        }else if(TlConstUtil.INSPECT_NOTICE_WSLX_NDDZHC.equals(wslx)){
            return TlConstUtil.INSPECT_NOTICE_WSLX_NDDZHC_NAME;
        }
        return null;
    }

    /**
     * 态势感知-定时抽取服务执行频次
     * @param frequency 频次代码
     * @return 频次名称
     */
    public static String tsgzFrequency2Name(String frequency) {
        if(org.apache.commons.lang3.StringUtils.isBlank(frequency)){
            return null;
        }
        if(TlConstUtil.TSGZ_SCHEDULE_SLOW.equals(frequency)){
            return TlConstUtil.TSGZ_SCHEDULE_SLOW_NAME;
        }else if(TlConstUtil.TSGZ_SCHEDULE_FAST.equals(frequency)){
            return TlConstUtil.TSGZ_SCHEDULE_FAST_NAME;
        }
        return null;
    }

    /**
     * 获取税务机关信息
     * @param swjgDm 税务机关名称
     * @return
     */
    public SwjgInfo getSwjgInfo(String swjgDm){
        return  commonMapper.selectSwjgByDm(swjgDm);
    }

    /**
     * 获取税务机关简称
     * @param swjgDm 税务机关代码
     * @return 税务机关简称
     */
    public String getSwjgJcBySwjgDm(String swjgDm){
        SwjgInfo swjgInfo = getSwjgInfo(swjgDm);
        if(swjgInfo != null){
            return swjgInfo.getSwjgJc();
        }
        return null;
    }

    /**
     * 获取税务机关缩写
     * @param swjgDm 税务机关代码
     * @return 税务机关缩写
     */
    public String getSwjgSxBySwjgDm(String swjgDm){
        SwjgInfo swjgInfo = getSwjgInfo(swjgDm);
        if(swjgInfo != null){
            return swjgInfo.getSwjgSx();
        }
        return null;
    }

    /**
     * 根据退税计算方式获取申报业务表代码
     * @param tsjsfs 退税计算方式
     * @return 税务机关缩写
     */
    public String getSbywbByTsjsfs(String tsjsfs){
        if(StringUtils.isEmpty(tsjsfs)){
            return null;
        }
        if(TlConstUtil.JSMODE_SC_CODE.equals(tsjsfs)){
            return TlConstUtil.SBYWBDM_SC_MDT;
        }else{
            return TlConstUtil.SBYWBDM_WM_MTS;
        }
    }

    /**
     * 根据企业标识获取纳税人信息
     * @param qybs 企业标识, 税号、社会信用代码、海关代码
     * @return 纳税人信息
     */
    public Nsrxx getNsrxxByQybs(String qybs){
        //获取权限税务机关代码
        String swjgDm = TlUtils.getPreSwjgdm(getQxdm());
        Nsrxx nsrxx = getNsrxxByQybs(qybs,swjgDm);
        if(nsrxx == null){
            throw new BusinessException(String.format("{%s}找不到对应的纳税人信息或不属于登录人所属税务机关{%s},请确认。",qybs,getCurrentUser().getSwjgDm()));
        }
        return nsrxx;
    }

    /**
     * 获取指定税务机关的纳税人信息
     * @param qybs 企业标识, 税号、社会信用代码、海关代码
     * @param swjgDm 税务机关代码
     * @return 纳税人信息
     */
    public Nsrxx getNsrxxByQybs(String qybs,String swjgDm){
        String dbUserTssh = appProperties.getDbUserTssh();
        Nsrxx nsrxx = commonMapper.getNsrxxByQybs(qybs,swjgDm, dbUserTssh);
        return nsrxx;
    }

    /**
     * 根据税号查询纳税人信息
     * @param nsrsbh 纳税人识别号
     * @return
     */
    public Nsrxx getNsrxx(String nsrsbh){
        String dbUserTssh = appProperties.getDbUserTssh();
        String dbUserAdmin = appProperties.getDbUserAdmin();
        return commonMapper.getNsrxxByNsrsbh(nsrsbh, dbUserTssh, dbUserAdmin);
    }

    /**
     * 根据税号查询纳税人信息
     * 包含备案撤销的企业
     * @param nsrsbh 纳税人识别号
     * @return
     */
    public Nsrxx getNsrxxV2(String nsrsbh){
        String dbUserTssh = appProperties.getDbUserTssh();
        String dbUserAdmin = appProperties.getDbUserAdmin();
        return commonMapper.getNsrxxByNsrsbhV2(nsrsbh, dbUserTssh, dbUserAdmin);
    }

    /**
     * 退税计算方式代码转中文
     * @param code 代码
     * @return 中文
     */
    public String tsjsfs2Name(String code){
        if(StringUtils.isEmpty(code)){
            return null;
        }
        if(code.equals(TlConstUtil.JSMODE_SC_CODE)){
            return TlConstUtil.JSMODE_SC_NAME_FULL;
        }else if(code.equals(TlConstUtil.JSMODE_WM_CODE)){
            return TlConstUtil.JSMODE_WM_NAME_FULL;
        }else if(code.equals(TlConstUtil.JSMODE_MS_CODE)){
            return TlConstUtil.JSMODE_MS_NAME_FULL;
        }else if(code.equals(TlConstUtil.JSMODE_QT_CODE)){
            return TlConstUtil.JSMODE_QT_NAME_FULL;
        }
        return null;
    }

    /**
     *  审核结论代码转中文
     * @param code 代码
     * @return 中文
     */
    public static String examineResultCode2Name(String code){
        if(StringUtils.isEmpty(code)){
            return null;
        }
        if(code.equals(TlConsUtilV2.EXAMINE_RESULT_SUCCESS)){
            return TlConsUtilV2.EXAMINE_RESULT_NAME_SUCCESS;
        }else if(code.equals(TlConsUtilV2.EXAMINE_RESULT_FAILURE)){
            return TlConsUtilV2.EXAMINE_RESULT_NAME_FAILURE;
        }
        return null;
    }

    /**
     * 管理类别代码转中文
     * @param code 代码
     * @return 中文
     */
    public String gllb2Name(String code){
        if(StringUtils.isEmpty(code)){
            return null;
        }
        if(code.equals(TlConstUtil.GLLB_A)){
            return TlConstUtil.GLLB_A_NAME;
        }else if(code.equals(TlConstUtil.GLLB_B)){
            return TlConstUtil.GLLB_B_NAME;
        }else if(code.equals(TlConstUtil.GLLB_C)){
            return TlConstUtil.GLLB_C_NAME;
        }else if(code.equals(TlConstUtil.GLLB_D)){
            return TlConstUtil.GLLB_D_NAME;
        }
        return null;
    }

    /**
     * 年度单证核查-参数配置代码转中文
     * @param code 代码
     * @return 中文
     */
    public static String configCode2Name(String code){
        if(StringUtils.isEmpty(code)){
            return null;
        }
        if(code.equals(TlConsUtilV2.INSPECT_CONFIG_QYCCBL)){
            return TlConsUtilV2.INSPECT_CONFIG_QYCCBL_NAME;
        }else if(code.equals(TlConsUtilV2.INSPECT_CONFIG_CKYWCCBL)){
            return TlConsUtilV2.INSPECT_CONFIG_CKYWCCBL_NAME;
        }else if(code.equals(TlConsUtilV2.INSPECT_CONFIG_ZDYWCCS)){
            return TlConsUtilV2.INSPECT_CONFIG_ZDYWCCS_NAME;
        }else if(code.equals(TlConsUtilV2.INSPECT_CONFIG_SPDM)){
            return TlConsUtilV2.INSPECT_CONFIG_SPDM_NAME;
        }else if(code.equals(TlConsUtilV2.INSPECT_CONFIG_MYJDQMZ)){
            return TlConsUtilV2.INSPECT_CONFIG_MYJDQMZ_NAME;
        }else if(code.equals(TlConsUtilV2.INSPECT_CONFIG_FOBQD)){
            return TlConsUtilV2.INSPECT_CONFIG_FOBQD_NAME;
        }
        return null;
    }

    /**
     * 日常审单核查状态代码转中文
     * @param code 代码
     * @return 中文
     */
    public static String inspectStateCode2Name(String code){
        if(StringUtils.isEmpty(code)){
            return null;
        }
        if(code.equals(TlConstUtil.INSPECT_STATUS_RELEASE_NOT)){
            return TlConstUtil.INSPECT_STATUS_NAME_RELEASE_NOT;
        }else if(code.equals(TlConstUtil.INSPECT_STATUS_RELEASE_YES)){
            return TlConstUtil.INSPECT_STATUS_NAME_RELEASE_YES;
        }else if(code.equals(TlConstUtil.INSPECT_STATUS_ACCEPT)){
            return TlConstUtil.INSPECT_STATUS_NAME_ACCEPT;
        }else if(code.equals(TlConstUtil.INSPECT_STATUS_REPORT)){
            return TlConstUtil.INSPECT_STATUS_NAME_REPORT;
        }else if(code.equals(TlConstUtil.INSPECT_STATUS_VERITY)){
            return TlConstUtil.INSPECT_STATUS_NAME_VERITY;
        }
        return null;
    }

    /**
     * 获取税务机关树
     * @param swjgDm  税务机关代码
     * @param nodeType  树节点种类
     * @return
     */
    public List<TreeNode> getTsjgTree(String swjgDm, String nodeType) {
        List<TreeNode> third = new ArrayList<>();
        List<TreeNode> five = new ArrayList<>();
        List<TreeNode> seven = new ArrayList<>();
        List<TreeNode> nine = new ArrayList<>();
        List<TreeNode> eleven = new ArrayList<>();
        int dmlength = swjgDm.length();

        //如果税务机关树为三级，则需要加上退税机关标志等于1的限制条件
        String tsjgBz = null;
        if(org.apache.commons.lang3.StringUtils.isNotBlank(nodeType) && nodeType.equals(TlConstUtil.SWJG_TREE_THREE)){
            tsjgBz = "1";
        }
        List<SwjgInfo> swjgInfoList = commonMapper.swjgdmTree(swjgDm, tsjgBz);

        TreeNode tn;
        for (SwjgInfo swjgInfo : swjgInfoList) {
            tn = new TreeNode();
            int length = TlUtils.getPreSwjgdm(swjgInfo.getSwjgDm()).length();
            switch (length) {
                case 3:
                    covert2TreeNode(swjgInfo, tn);
                    third.add(tn);
                    break;
                case 5:
                    covert2TreeNode(swjgInfo, tn);
                    five.add(tn);
                    break;
                case 7:
                    covert2TreeNode(swjgInfo, tn);
                    seven.add(tn);
                    break;
                case 9:
                    covert2TreeNode(swjgInfo, tn);
                    nine.add(tn);
                    break;
                case 11:
                    covert2TreeNode(swjgInfo, tn);
                    eleven.add(tn);
                    break;
            }
        }
        if(dmlength==3){ //如果权限税务机关代码 是省局 手动放入第三分局
            //因为浙江省国家税务局直属分局的税务特殊性，手动将税务机关代码塞入
            TreeNode treeNode=new TreeNode();
            treeNode.setId("13300910000");
            treeNode.setText("浙江省第三税务分局");
            treeNode.setSjSwjgDm("13300000000");
            five.add(treeNode);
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

    private void covert2TreeNode(SwjgInfo swjgInfo, TreeNode tn) {
        tn.setId(swjgInfo.getSwjgDm());
        tn.setText(swjgInfo.getSwjgJc());
        tn.setSjSwjgDm(swjgInfo.getSwjgDmSj());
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
    public <T extends com.tl.bjts.swgl.dzba.model.dto.BaseListDTO> void setPageParam(T t){
        PageHelper.startPage(t.getPageNo(),t.getPageSize());
    }

    public PageInfo dealPageInfo(List list) {
        Page page = (Page)list;
        PageInfo<List> pageInfo = new PageInfo();
        if(list != null && !list.isEmpty()) {
            com.github.pagehelper.PageInfo pi = page.toPageInfo();
            pageInfo.setPage(Integer.valueOf(pi.getPageNum()));
            pageInfo.setRecords((int)pi.getTotal()); //前端记录总数用的是records接收，覆盖BaseController中的数据
            pageInfo.setCount(Long.valueOf(pi.getTotal()));
            pageInfo.setTotal(Integer.valueOf(pi.getPages()));
            pageInfo.setRows(pi.getList());
        } else {
            pageInfo.setPage(Integer.valueOf(1));
            pageInfo.setRecords(Integer.valueOf(0));
            pageInfo.setTotal(Integer.valueOf(0));
            pageInfo.setCount(Long.valueOf(0L));
            pageInfo.setRows(new ArrayList());
        }
        return pageInfo;
    }

    /**
     * 包含合计的页面元素
     * @param list
     * @return
     */
    public PageInfoIncludeSum dealPageInfoIncludeSum(List list, Object sum) {
        Page page = (Page)list;
        PageInfoIncludeSum<Object> pageInfo = new PageInfoIncludeSum();
        if(list != null && !list.isEmpty()) {
            com.github.pagehelper.PageInfo pi = page.toPageInfo();
            pageInfo.setPage(Integer.valueOf(pi.getPageNum()));
            pageInfo.setRecords((int)pi.getTotal()); //前端记录总数用的是records接收，覆盖BaseController中的数据
            pageInfo.setCount(Long.valueOf(pi.getTotal()));
            pageInfo.setTotal(Integer.valueOf(pi.getPages()));
            pageInfo.setRows(pi.getList());
            pageInfo.setSumData(sum);
        } else {
            pageInfo.setPage(Integer.valueOf(1));
            pageInfo.setRecords(Integer.valueOf(0));
            pageInfo.setTotal(Integer.valueOf(0));
            pageInfo.setCount(Long.valueOf(0L));
            pageInfo.setRows(new ArrayList());
            pageInfo.setSumData(sum);
        }

        return pageInfo;
    }

    /**
     * 校验是否是指定的税号
     * @param nsrsbh 指定的税号
     * @return 如果是指定的税号返回true,不是指定的税号返回false
     */
    public static Boolean checkNsrsbhSpecial(String nsrsbh){
        if (org.apache.commons.lang3.StringUtils.isBlank(nsrsbh)){
            return false;
        }
        return AppProperties.specialNsrsbhSet.contains(nsrsbh.trim());
    }

}
