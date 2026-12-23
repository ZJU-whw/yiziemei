package com.tl.bjts.fetch.data.service.hisdata.shxt;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.tl.bjts.fetch.data.conf.AppProperties;
import com.tl.bjts.fetch.data.dao.TlHistoryBaseDataQueryMapper;
import com.tl.bjts.fetch.data.dao.TlHistoryMxDataMapper;
import com.tl.bjts.fetch.data.dao.qtyw.SbFlpdScnlqkMapper;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;
import com.tl.bjts.fetch.data.exception.BusinessException;
import com.tl.bjts.fetch.data.model.TLITEListInfo;
import com.tl.bjts.fetch.data.utils.ParamUtils;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.binding.BindingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 说明：历史数据查询（历史库-从审核系统ckts_ty_ywblxx表中获取数据）
 * 作者：李坤
 * 时间：6/20/19
 */
@Service
public class GcYwlcInfoHisService {
    private Logger LOGGER = LoggerFactory.getLogger(this.getClass());

    @Autowired
    TlHistoryBaseDataQueryMapper tlHistoryBaseDataQueryMapper;

    @Autowired
    TlHistoryMxDataMapper tlHistoryMxDataMapper;

    @Autowired
    SbFlpdScnlqkMapper sbFlpdScnlqkMapper;

    @Autowired
    AppProperties appProperties;
    /**
     * 获取历史数据执行方法
     * @param parampMap
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public TLITEListInfo selectHisSbDataFromShxt(Map parampMap){
        //加入登记序号
        addDjxh(parampMap);
        //是否union历史表gc_ywlc_info_his表查询数据
        parampMap.put("hasYwlcHis",appProperties.getHasYwlcHis());
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("limit")).intValue();
        TLITEListInfo res=new TLITEListInfo();
        PageHelper.offsetPage(offset,size);

        List<Map> resList =  tlHistoryBaseDataQueryMapper.selectHisSbDataFromShxt(parampMap);

        //切换数据源
        MultipleDataSourceHolder.clearDBType();
        MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.SHZS);

        changeLcsxDm2SbwyDm(resList);

        MultipleDataSourceHolder.clearDBType();

        Page<Map> page = (Page<Map>) resList;
        res.setDetails(page.getResult());
        res.setOffset(offset);
        res.setSize(size);
        res.setTotal(Integer.valueOf((int)page.getTotal()));
        try {
            res.setStat(null);
        }catch (BindingException E){

        }
        return res;
    }

    private void changeLcsxDm2SbwyDm(List<Map> resList){
//        for (Map map : resList) {
//            Object lc_id = map.get("lc_id");
//            String sbywbDm=tlHistoryMxDataMapper.selectSbywDmFromGT3Config(lc_id.toString());
//            if(!StringUtils.isBlank(sbywbDm)){
//                map.put("lc_id",sbywbDm);
//            }
//        }
        //2020-09-29 使用迭代器，删除匹配不到的数据，循环查询数据库可优化
        Iterator<Map> iterator = resList.iterator();
        while (iterator.hasNext()){
            Map next = iterator.next();
            Object lc_id = next.get("lc_id");
            String sbywbDm=tlHistoryMxDataMapper.selectSbywDmFromGT3Config(lc_id.toString());
            if(!StringUtils.isBlank(sbywbDm)){
                next.put("lc_id",sbywbDm);
            }else {
                iterator.remove();
            }
        }
    }

    /**
     * 从审核系统中获取申报表（即附表）
     * @param paramMap
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public TLITEListInfo selectSbbdmFromShxt(Map paramMap,List<Map<String,String>> gt3ConfigList){
        TLITEListInfo res=new TLITEListInfo();

        String lcslid = (String)paramMap.get("lcslid");//流程实例id
        String djxh =(String)paramMap.get("djxh"); //登记序号
        String sbYm = (String)paramMap.get("sbYm");//申报年月
        String sbPc = (String)paramMap.get("sbPc");//申报批次
        List<Map> sbbdmList = new ArrayList<>();

        for (Map<String, String> map : gt3ConfigList) {

            String tablenames = map.get("TABLENAME");
            if(StringUtils.isBlank(tablenames)){
                continue;
            }
            //外贸的进货和出口明细需要在相应的老表中查询
            if(tablenames.equals(ParamUtils.CKTS_SB_MTS_TSJH_JGB)){ //进货
                tablenames = tablenames.concat(ParamUtils.IDENTIFIER_VERTICAL).concat(ParamUtils.CKTS_SB_MTS_TSJH_LB);
            }else if(tablenames.equals(ParamUtils.CKTS_SB_MTS_TSSB_JGB)){
                tablenames = tablenames.concat(ParamUtils.IDENTIFIER_VERTICAL).concat(ParamUtils.CKTS_SB_MTS_TSSB_LB);
            }
            //数据库表名以竖线分割，支持多次查询,原因：外贸企业的数据可能在老表中
            String [] tablenameArr = tablenames.split("\\|");
            String fbdm = map.get("FBDM");
            //申报业务代码
            String sbywbDm = map.get("SBYW_DM");
            for(String tablename : tablenameArr){
                /**
                 * 获取附表采用djxh+sbym+sbpc的方式，之前采用lcslid。因为金三并库后分流的原因，采用lcslid会出现问题
                 */
                int ret;
                if(sbywbDm.equals("A0301001") || sbywbDm.equals("A0305001") || sbywbDm.equals("A0310001")){
                     ret = tlHistoryBaseDataQueryMapper.countTableMxDataBySbymSbpc(tablename,sbywbDm,djxh,sbYm,Integer.parseInt(sbPc));
                }else {
                     ret = tlHistoryBaseDataQueryMapper.countTableMxData(tablename,lcslid);
                }


                if(ret==1){
                    Map temp=new HashMap();
                    temp.put("SB_TABLE_NAME",fbdm);
                    sbbdmList.add(temp);
                    break;
                }
            }
        }

        if(CollectionUtils.isEmpty(sbbdmList)){
            return  null;
        }

        res.setDetails(sbbdmList);
        return res;
    }

    private void  addDjxh(Map parampMap){
        parampMap.put("djxh",tlHistoryMxDataMapper.selectCpcodeByQyhgdm((String) parampMap.get("qyhgdm")));
        if(parampMap.get("djxh")==null){
            throw new BusinessException("未查询到企业海关代码，"+parampMap.get("qyhgdm")+"的纳税人登记信息");
        }
    }



    public void repleaceLcid(Map parampMap) {

        Object lc_id = parampMap.get("lc_id");
        if(lc_id==null){
            return;
        }

        String lcsxdm=tlHistoryMxDataMapper.selectLcsxDmFromGT3Config(lc_id.toString());

        if(StringUtils.isBlank(lcsxdm)){
            throw new BusinessException("未查询到配置表的税务事项代码，业务代码："+parampMap.get("lc_id"));
        }else{
            parampMap.put("lcswsx_dm",lcsxdm);
        }

    }

    public List<Map<String,String>> getGt3Tbls(String sbywdm) {
        return tlHistoryMxDataMapper.getGt3Tbls(sbywdm);
    }
}
