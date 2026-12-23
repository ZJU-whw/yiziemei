package com.tl.bjts.fetch.data.service.hisdata;

import com.github.pagehelper.Page;
import com.tl.bjts.fetch.data.biz.HisDataFieldCache;
import com.tl.bjts.fetch.data.biz.HisDataNameSpaceCache;
import com.tl.bjts.fetch.data.exception.BusinessException;
import com.tl.bjts.fetch.data.model.TLITEListInfo;
import com.tl.bjts.fetch.data.model.domain.DmGt3FieldConfig;
import com.tl.bjts.fetch.data.model.domain.DmGt3TblConfig;
import com.tl.bjts.fetch.data.utils.DateUtils;
import com.tl.bjts.fetch.data.utils.ParamUtils;
import com.tl.bjts.fetch.data.utils.SnippetUtils;
import com.tl.bjts.inner.general.util.ParamsUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.ibatis.binding.BindingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;

import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-06-06
 * 描述：     ITE 返回数据抽象方法
 */
public abstract class AbstractHisData {
    private Logger LOGGER = LoggerFactory.getLogger(this.getClass());

    @Autowired
    HisDataFieldCache hisDataFieldCache;

    @Autowired
    HisDataNameSpaceCache hisDataNameSpaceCache;

    /** 此处可能切换数据源 可能到时候会使用历史库数据源 历史库数据源待定
     * 获取具体业务表明细
     */
    public  abstract List<Map> getList(Map parampMap);
    /** 此处可能切换数据源 可能到时候会使用历史库数据源 历史库数据源待定
     * 获取具体业务表统计值（常见如 生产明细表金额统计值等）
     */
    public abstract Map getStat(Map parampMap) ;


    public TLITEListInfo getITEList(Map parampMap){
        AbstractHisData proxy=(AbstractHisData) AopContext.currentProxy();
        String sbbdm=(String) parampMap.get("sbbdm");
        DmGt3TblConfig dmGt3TblConfig=hisDataNameSpaceCache.getCacheKeyloadingCache(sbbdm);
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("limit")).intValue();
        parampMap.put("namespace",dmGt3TblConfig.getFksqlid());
        TLITEListInfo res=new TLITEListInfo();

        /* 1.获取局端与云平台对应字段的对应关系
         * 2.处理查询条件与排序参数
         * 3.处理查询结果
         */
        //1.获取局端与云平台对应字段的对应关系
        List<DmGt3FieldConfig> fields=hisDataFieldCache.getCacheKeyloadingCache(sbbdm);
        //对于按条件查询所有批次的历史数据并且有主从表的情况，fields需要合并主从的字段
        mergeGt3FieldsMasterAndSlave(fields,parampMap,sbbdm);

        //2.处理查询条件与排序参数
        dealwithParam(parampMap,fields);

        List<Map> resList=proxy.getList(parampMap);
        // 获取申报业务表代码 用于反向生产序号
        String sbywbdm=dmGt3TblConfig.getSbywDm();
        getInnerToYunList(resList,fields,sbywbdm);
//        Page<Map> page = (Page<Map>) resList;
//        res.setDetails(page.getResult());
        res.setDetails(resList);
        res.setOffset(offset);
        res.setSize(size);
//        res.setTotal(Integer.valueOf((int)page.getTotal()));
        /* 是否需要进行特殊统计
         * 若只是单纯的用来分页，则使用PageHelper
         * 若需要统计某些金额及特殊值，需要在inner 服务中插入参数
         *
         */
        try {
            Map stat=proxy.getStat(parampMap);
            // 将统计值map key 转小写
            Map afterMap = SnippetUtils.transformUpperCase(getInnerToYunStat(stat,fields,parampMap));
            res.setTotal(((Number)afterMap.get("reccount__")).intValue());
            res.setStat(afterMap);
        }catch (Exception e){
            LOGGER.error("查询统计值报错-sbbdm：{}-参数 :{}- msg: {}",sbbdm, ToStringBuilder.reflectionToString(parampMap),e);
        }finally {
            return res;
        }
    }

    /**
     * 对于按条件查询所有批次的历史数据并且有主从表的情况，fields需要合并主从的字段
     * 有主从表的情况，比如委托出口货物证明0201003001_02
     * @param fields 字段
     * @param paramMap 请求map
     * @param sbbdm 申报表代码
     */
    public void mergeGt3FieldsMasterAndSlave(List<DmGt3FieldConfig> fields,Map paramMap,String sbbdm){
        if(StringUtils.isBlank(sbbdm)){
            return;
        }
        //只有按条件查询所有批次明细数据的情况下，才合并主从表
        if(paramMap.containsKey("allMx") && paramMap.get("allMx").equals("Y")){
            String[] sbbdmSpl = sbbdm.split("_");
            if(sbbdmSpl.length > 1){
                List<DmGt3FieldConfig> masterList = hisDataFieldCache.getCacheKeyloadingCache(sbbdmSpl[0]);
                fields.addAll(masterList);
            }
        }
    }

    public TLITEListInfo getITEListStat(Map parampMap){
        AbstractHisData proxy=(AbstractHisData) AopContext.currentProxy();
        String sbbdm=(String) parampMap.get("sbbdm");
        DmGt3TblConfig dmGt3TblConfig=hisDataNameSpaceCache.getCacheKeyloadingCache(sbbdm);
        parampMap.put("namespace",dmGt3TblConfig.getFksqlid());
        TLITEListInfo res=new TLITEListInfo();
        //1.获取局端与云平台对应字段的对应关系
        List<DmGt3FieldConfig> fields=hisDataFieldCache.getCacheKeyloadingCache(sbbdm);
        //2.处理查询条件与排序参数
        dealwithParam(parampMap,fields);
        List<Map> resList=new ArrayList<>();
        Map stat=proxy.getStat(parampMap);
        resList.add(SnippetUtils.transformUpperCase(stat));
        res.setDetails(resList);
        return res;
    }

    /** 根据配置的对应关系
     * 将Oracle 数据库字段转化成云平台需要的字段
     *
     * @param resList
     * @param fieldList
     * @param sbywbdm
     */
    private  void getInnerToYunList(List<Map> resList,List<DmGt3FieldConfig>  fieldList,String sbywbdm){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for (Map var1 :resList) {
            Map yunMap= SnippetUtils.transformUpperCaseV2(var1);
            for (DmGt3FieldConfig var2:fieldList) {

                /*
                 * 将局端数据库查询出的数据 转换成云平台需要的字段
                 * 后续 可能会增加一些定制化的操作等
                 */
                String source=var2.getGt3fieldName();
                String target=var2.getFieldName();
                if (StringUtils.isBlank(source)||StringUtils.isBlank(target)){
                    throw new BusinessException("字段对应关系不存在或异常");
                }
                Object o=var1.get(source);
                if (target.equals("sbno")){
                    yunMap.put("xh",getSbno((String)o));
                    yunMap.put(target,o);
                }else if(sbywbdm.equals("A0201005") && target.equals("tmszt")){ //退运已补税(未退税)的退免税状态
                    if (o.equals("N")){ //未申报
                        yunMap.put(target,"1");
                    }else if(o.equals("Y")){//已办理
                        yunMap.put(target,"2");
                    }
                }else{
                    //时间类型  用字符串进行转换
                    if (o instanceof Date){
                        yunMap.put(target, sdf.format((Date)o));
                    }else {
                        yunMap.put(target,o);
                    }
                }
            }
            //增加处理申报批次和所属期(原因为dm_gt3_xml_field_config表没有配置sssq和sbpc)
            yunMap.put("sssq",var1.get("SSQ"));
            yunMap.put("sbpc",var1.get("SBPC"));

            if(sbywbdm.equals("A0310001") && yunMap.containsKey("bytsbz")){
                String bytsbz = (String)yunMap.get("bytsbz");
                if ("N".equals(bytsbz)){ //未申报
                    yunMap.put("byflag","0");
                }else if("Y".equals(bytsbz)){//已办理
                    yunMap.put("byflag","1");
                }
            }

            var1.clear();
            var1.putAll(yunMap);
        }
    }


    /** 根据配置的对应关系(用于合计字段)
     * 将Oracle 数据库字段转化成云平台需要的字段
     *
     * @param innerMap 局端数据{key=局端审核系统中数据库字段}
     * @param fieldList
     */
    private  Map getInnerToYunStat(Map innerMap,List<DmGt3FieldConfig>  fieldList,Map paramMap){
        //只有按条件查询所有批次明细数据的情况下，才转化统计值
        if(paramMap.containsKey("allMx") && paramMap.get("allMx").equals("Y")){
            Map yunMap = new HashMap();
            for (DmGt3FieldConfig var2:fieldList) {

                /*
                 * 将局端数据库查询出的数据 转换成云平台需要的字段
                 * 后续 可能会增加一些定制化的操作等
                 */
                String source=var2.getGt3fieldName();
                String target=var2.getFieldName();
                Object o = innerMap.get(source);
                if(o != null){
                    yunMap.put(target,o);
                }
            }
            //加入合计数，用于前端分页
            yunMap.put("reccount__",innerMap.get("RECCOUNT__"));
            return yunMap;
        }else{ //直接返回脚本中已经转化后的值
            return innerMap;
        }
    }

    /** 局端只有Sbno 根据Sbno 和Sbywbdm 反向生产序号
     *
     * @param sbno
     * @return
     */
    private  int getSbno(String sbno) {
        int len = 4;
        if(StringUtils.isBlank(sbno))
            return 0;
        if (StringUtils.isNumeric(sbno)){
            return Integer.valueOf(sbno);
        }
        if(!StringUtils.isNumeric(sbno.substring(1, len)))
            return 0;
        Integer xh = sbno.charAt(0)-(char) ('A') + 10;
        for(int i = 0; i <len -1; i++)
            xh = xh * 10;
        xh +=Integer.valueOf(sbno.substring(1, len));
        return xh;
    }

    /** 处理云平台传递过来的排序参数、查询条件、申报信息(所属时期、申报批次)
     *
     * @param paramMap
     * @param fieldList
     */
    private  void dealwithParam(Map paramMap,List<DmGt3FieldConfig>  fieldList){
        // 处理排序条件
        String sortname__=(String) paramMap.get("sortname__");
        //是否需要对前端传递过来的字段进行指定排序，默认不排序(即不设置sortname__)
        //当前端传递过来的字段在dm_gt3_xml_field_config中进行了配置(即在金三的审核系统中存在)，此时需要开启指定排序
        Boolean needSort4Direct = false;
        if (StringUtils.isNotBlank(sortname__)){
            for (DmGt3FieldConfig var2:fieldList) {
                String source=var2.getGt3fieldName();
                String target=var2.getFieldName();
                if (StringUtils.isBlank(source)||StringUtils.isBlank(target)){
                    throw new BusinessException("字段对应关系不存在或异常");
                }
                if (sortname__.equals(target)){
                    needSort4Direct = true;
                    sortname__= sortname__.replace(target,source);
                    break;
                }else {
                    continue;
                }
            }
            //处理序号
            if (sortname__.indexOf("xh")!=-1){
                needSort4Direct = true;
                sortname__=sortname__.replace("xh","sbxh");
            }
            //处理所属期
            if(sortname__.indexOf("sssq")!=-1){
                needSort4Direct = true;
                sortname__=sortname__.replace("sssq","ssq");
            }
            //当指定了排序，此时指定排序字段
            if(needSort4Direct){
                paramMap.put("sortname__",sortname__);
            }else{
                paramMap.put("sortname__","");
            }
        }
        // 处理查询条件
        String package_sql=(String) paramMap.get("package_sql");
        if (StringUtils.isNotBlank(package_sql)){
            for (DmGt3FieldConfig var2:fieldList) {
                String source=var2.getGt3fieldName();
                String target=var2.getFieldName();
                if (StringUtils.isBlank(source)||StringUtils.isBlank(target)){
                    throw new BusinessException("字段对应关系不存在或异常");
                }
                package_sql= package_sql.replace(target,source);
            }
            paramMap.put("package_sql",package_sql);
        }
        DateUtils.str2Date4English(paramMap);

        // 处理所属时期、申报批次
        String sssq = (String)paramMap.get("sssq");//所属时期
        String sbpc = (String)paramMap.get("sbpc");//申报批次
        /**
         * 对于生产免抵退、外贸免退税、外综服代办退税，如果传递的所属时期+申报批次不为空，则使用djxh+sssq+sbpc的方式进行查询，解决分流的问题
         */
        if(StringUtils.isNotBlank(sssq) && StringUtils.isNotBlank(sbpc)){
            // 查询脚本中申报批次采用to_number的用法，这里需要转换为数值型
            paramMap.put("sbpcI",Integer.parseInt(sbpc));
            //是否使用djxh+sssq+sbpc的方式进行查询，DSS为djxh+sssq+sbpc的缩写，如果useDSS不为Y，则采用lcslid的方式
            paramMap.put("useDSS", ParamUtils.WHETHER_YES);
        }else{
            paramMap.put("useDSS", ParamUtils.WHETHER_NO);
        }
    }
}
