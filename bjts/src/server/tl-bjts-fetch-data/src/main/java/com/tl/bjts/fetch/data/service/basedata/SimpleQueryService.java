package com.tl.bjts.fetch.data.service.basedata;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.tl.bjts.fetch.data.dao.JsxtMapper;
import com.tl.bjts.fetch.data.dao.TlHistoryBaseDataQueryMapper;
import com.tl.bjts.fetch.data.dao.TlHistoryMxDataMapper;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;
import com.tl.bjts.fetch.data.exception.BusinessException;
import com.tl.bjts.fetch.data.model.TLITEListInfo;
import com.tl.bjts.fetch.data.utils.SnippetUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * @Author：Mamf
 * @Date: 2020/9/18.
 * @Description:通用简单查询服务
 */
@Service
public class SimpleQueryService {
    @Autowired
    TlHistoryBaseDataQueryMapper historyMapper;
    @Autowired
    TlHistoryMxDataMapper tlHistoryMxDataMapper;
    @Autowired
    JsxtMapper jsxtMapper;

    /**
     * 卷烟计划查询
     * @param parampMap
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
   // @ToLowerMapKey
    public TLITEListInfo getJyjhDetailList(Map<String, Object> parampMap) {
        addDjxh(parampMap);
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("limit")).intValue();
        PageHelper.offsetPage(offset,size);
        List<Map<String, Object>> resList=historyMapper.getJyjhDetailList(parampMap);
        Page<Map<String, Object>> page = (Page<Map<String, Object>>) resList;
        return returnResult(page,offset,size);
    }

    /**
     * 进料加工手册号
     * @param parampMap
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
   // @ToLowerMapKey
    public TLITEListInfo getJljgscDetailList(Map<String, Object> parampMap) {
        addDjxh(parampMap);
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("limit")).intValue();
        PageHelper.offsetPage(offset,size);
        List<Map<String, Object>> resList=historyMapper.getJljgscDetailList(parampMap);
        Page<Map<String, Object>> page = (Page<Map<String, Object>>) resList;
        return returnResult(page,offset,size);
    }

    /**
     *  进料加工账册查询
     * @param parampMap
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
   // @ToLowerMapKey
    public TLITEListInfo getJljgzcDetailList(Map<String, Object> parampMap) {
        addDjxh(parampMap);
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("limit")).intValue();
        PageHelper.offsetPage(offset,size);
        List<Map<String, Object>> resList=historyMapper.getJljgzcDetailList(parampMap);
        Page<Map<String, Object>> page = (Page<Map<String, Object>>) resList;
        return returnResult(page,offset,size);
    }

    /**
     * 生产企业委托代办退税备案结果查询
     * @param parampMap
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public TLITEListInfo queryScqybaList(Map<String, Object> parampMap) {
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("limit")).intValue();
        PageHelper.offsetPage(offset,size);
        List<Map<String, Object>> resList=historyMapper.queryScqybaList(parampMap);
        Page<Map<String, Object>> page = (Page<Map<String, Object>>) resList;
        return returnResult(page,offset,size);
    }

    /**
     * 外贸企业代办退税备案结果查询
     * @param parampMap
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public TLITEListInfo queryZfqybaList(Map<String, Object> parampMap) {
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("limit")).intValue();
        PageHelper.offsetPage(offset,size);
        List<Map<String, Object>> resList=historyMapper.queryZfqybaList(parampMap);
        Page<Map<String, Object>> page = (Page<Map<String, Object>>) resList;
        return returnResult(page,offset,size);
    }

    private TLITEListInfo returnResult(Page<Map<String, Object>> page,int offset,int size){
        TLITEListInfo res=new TLITEListInfo();
        res.setDetails(SnippetUtils.transformUpperCase4List(page.getResult()));
        res.setOffset(offset);
        res.setSize(size);
        res.setTotal(Integer.valueOf(page.getTotal()+""));
        return res;
    }

    /**
     * 生产企业-免抵退税申报汇总数据查询
     * @param parampMap
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public TLITEListInfo queryScmdthzbDsqkList(Map<String, Object> parampMap) {
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("limit")).intValue();
        List<Map<String, Object>> resList = null;
        PageHelper.offsetPage(offset,size);
        //申报来源
        String querySbly = (String)parampMap.get("query_sbly");
        if(StringUtils.isBlank(querySbly)){
            resList = historyMapper.queryScmdthzbDsqkList(parampMap);
        }else{
            //申报数
            if("SBHZ".equals(querySbly)){
                resList = historyMapper.queryScmdthzbDsqkList4Sbhz(parampMap);
            }else if("DSHZ".equals(querySbly)){ //审核数
                resList = historyMapper.queryScmdthzbDsqkList4Dshz(parampMap);
            }
        }
        Page<Map<String, Object>> page = (Page<Map<String, Object>>) resList;
        return returnResult(page,offset,size);
    }

    /**
     * 加入登记序号
     * @param parampMap
     */
    private void  addDjxh(Map parampMap){
        String s = tlHistoryMxDataMapper.selectCpcodeByQyhgdm((String) parampMap.get("qyhgdm"));
        if(StringUtils.isBlank(s)){
            throw new BusinessException("未查询到企业海关代码，"+parampMap.get("qyhgdm")+"的纳税人登记信息");
        }
        parampMap.put("djxh",new BigDecimal(s));
    }


    /**
     * 根据登记序号查询外综服企业信息
     * @param parampMap
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public Map queryWzfqyByDjxh(Map<String, Object> parampMap) {
        return jsxtMapper.queryWzfqyByDjxh(parampMap);
    }
}
