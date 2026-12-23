package com.tl.bjts.swgl.dzba.biz.schedule;

import com.tl.bjts.swgl.dzba.dao.catalog.CatalogBaseMapper;
import com.tl.bjts.swgl.dzba.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.domain.inspect.InspectBusinessCollect;
import com.tl.bjts.swgl.dzba.model.domain.inspect.InspectBusinessDB;
import com.tl.bjts.swgl.dzba.model.domain.trigger.EntryIdDeclareInfo;
import com.tl.bjts.swgl.dzba.model.domain.trigger.RecordFirst;
import com.tl.bjts.swgl.dzba.model.domain.trigger.RecordJeSeTotal;
import com.tl.bjts.swgl.dzba.model.dto.inspect.edit.InspectAvailableListDTO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.edit.InspectAvailableListVO;
import com.tl.common.ext.utils.GsonUtils;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.sql.BatchUpdateException;
import java.util.List;

/**
 * @描述: 生成备案主目录服务类
 * @作者: likun
 * @时间: 2021/3/18 20:05
 */
@Service
public class CatalogDataAccess  <T extends CatalogBaseMapper>{
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    /**
     * 获取18位的报关单或者代理证明号列表(便捷退税4.0版本从金三获取)
     * @param jsCombo 金三查询参数组合(命名规范：登记序号|所属时期|申报批次)
     * @param catalogMapper
     * @return
     */
    @Transactional(propagation= Propagation.NOT_SUPPORTED)
    public List<String> entryIdListBjts4Js(String jsCombo,T catalogMapper){
        try{
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
            String [] jsComboArr = jsCombo.split("\\|");
            return catalogMapper.entryIdListBjts4Js(jsComboArr[0],jsComboArr[1],Integer.valueOf(jsComboArr[2]));
        }catch (Exception e){
            logger.error("获取18位的报关单或者代理证明号列表 (从金三获取)出错,参数-{}-错误信息-{}",jsCombo,e);
        }finally {
            MultipleDataSourceHolder.clearDBType();
        }
        return null;
    }

    /**
     * 获取18位的报关单或者代理证明号对应的申报明细列表(便捷退税4.0版本从金三获取)
     * @param jsCombo 金三查询参数组合(命名规范：登记序号|所属时期|申报批次)
     * @param entryId  18位的报关单或者代理证明号
     * @param catalogMapper
     * @return
     */
    @Transactional(propagation= Propagation.NOT_SUPPORTED)
    public List<EntryIdDeclareInfo> oneEntryIdDeclareBjts4Js(String jsCombo,String entryId, T catalogMapper){
        try{
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
            String [] jsComboArr = jsCombo.split("\\|");
            return catalogMapper.oneEntryIdDeclareBjts4Js(jsComboArr[0],jsComboArr[1],Integer.valueOf(jsComboArr[2]),entryId);
        }catch (Exception e){
            logger.error("获取18位的报关单或者代理证明号对应的申报明细列表 (从金三获取)出错,参数-{}-错误信息-{}",jsCombo,e);
        }finally {
            MultipleDataSourceHolder.clearDBType();
        }
        return null;
    }

    /**
     * 获取可用的出口业务数据(18位报关单或者代理证明号)(便捷退税4.0版本从金三获取)
     * @param dto InspectAvailableListDTO
     * @param catalogMapper
     * @return
     */
    @Transactional(propagation= Propagation.NOT_SUPPORTED)
    public List<InspectAvailableListVO> inspectAvailableListBjts4Js(InspectAvailableListDTO dto, T catalogMapper){
        try{
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);

            return catalogMapper.inspectAvailableListBjts4Js(dto);
        }catch (Exception e){
            logger.error("获取可用的出口业务数据(18位报关单或者代理证明号)- (从金三获取)出错,参数-{}-错误信息-{}", ToStringBuilder.reflectionToString(dto),e);
            throw new BusinessException("查询数据出错");
        }finally {
            MultipleDataSourceHolder.clearDBType();
        }
    }

    /**
     * 获取某个年度下所有的出口业务数据
     * @param djxh 登记序号
     * @param year 年度
     * @param catalogMapper
     * @return
     */
    @Transactional(propagation= Propagation.NOT_SUPPORTED)
    public List<InspectBusinessCollect> listAllEntryIdByYear(String djxh, String year, T catalogMapper){
        try{
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
            return catalogMapper.listAllEntryIdByYear(djxh,year);
        }catch (Exception e){
            logger.error("获取某个年度下所有的出口业务数据 (从金三获取)出错,参数djxh={}-year={}-错误信息-{}",djxh,year,e);
        }finally {
            MultipleDataSourceHolder.clearDBType();
        }
        return null;
    }

    /**
     * 依据报关单号获取出口业务明细
     * @param dto InspectAvailableListDTO
     * @param catalogMapper
     * @return
     */
    @Transactional(propagation= Propagation.NOT_SUPPORTED)
    public List<InspectBusinessDB> listBusinessBasedBgdh(InspectAvailableListDTO dto, T catalogMapper){
        try{
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
            return catalogMapper.listBusinessBasedBgdh(dto);
        }catch (Exception e){
            logger.error("依据报关单号获取出口业务明细出错,参数-错误信息-{}", GsonUtils.getDefaultGson().toJson(dto),e);
        }finally {
            MultipleDataSourceHolder.clearDBType();
        }
        return null;
    }

    /**
     * 依据代理证明号获取出口业务明细
     * @param dto InspectAvailableListDTO
     * @param catalogMapper
     * @return
     */
    @Transactional(propagation= Propagation.NOT_SUPPORTED)
    public List<InspectBusinessDB> listBusinessBasedDlzmh(InspectAvailableListDTO dto, T catalogMapper){
        try{
            MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
            return catalogMapper.listBusinessBasedDlzmh(dto);
        }catch (Exception e){
            logger.error("依据报关单号获取出口业务明细出错,参数-错误信息-{}", GsonUtils.getDefaultGson().toJson(dto),e);
        }finally {
            MultipleDataSourceHolder.clearDBType();
        }
        return null;
    }

}
