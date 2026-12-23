package com.tl.bjts.swgl.dzba.service.strategy.catalog;

import com.tl.bjts.swgl.dzba.model.domain.trigger.RecordFirst;
import com.tl.bjts.swgl.dzba.model.dto.inspect.edit.InspectAvailableListDTO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.edit.InspectAvailableListVO;

import java.util.List;

/**
 * @描述: 产生备案目录的策略类
 * @作者: likun
 * @时间: 2021/3/18 19:19
 */
public interface ICatalogStrategy {


    /**
     * 生成单证备案主目录-1.0版本
     * @param jsCombo 业务主键 （规则：登记序号|所属时期|申报批次）
     * @param sbywbDm 申报业务表代码
     */
    List<RecordFirst> generateCatalogFirst(String jsCombo, String sbywbDm);

    /**
     * 获取可用的出口业务数据(18位报关单)-1.0版本
     * @param dto InspectAvailableListDTO
     * @param sbywbDm 申报业务表代码
     * @return
     */
    List<InspectAvailableListVO> inspectAvailableList(InspectAvailableListDTO dto, String sbywbDm);


    /**
     * 生成单证备案主目录-2.0版本使用
     * @param dto InspectAvailableListDTO
     * @param sbywbDm 申报业务表代码
     * @param includeGcb  是否包含过程表
     * @param includeDlzm 是否包含代理证明号
     */
    List<RecordFirst> generateCatalogFirstV2(InspectAvailableListDTO dto, String sbywbDm,String includeGcb, String includeDlzm);

    /**
     * 生成单证备案主目录-2.0版本使用
     * @param jsCombo （规则：登记序号|所属时期|申报批次）
     * @param sbywbDm 申报业务表代码
     * @param includeGcb  是否包含过程表
     * @param includeDlzm 是否包含代理证明号
     */
    List<RecordFirst> generateCatalogFirstV2(String jsCombo, String sbywbDm,String includeGcb, String includeDlzm);


    /**
     * 获取可用的出口业务数据(18位报关单)-2.0版本使用
     * @param dto InspectAvailableListDTO
     * @param sbywbDm 申报业务表代码
     * @param includeGcb  是否包含过程表
     * @param includeDlzm 是否包含代理证明号
     */
    List<InspectAvailableListVO> inspectAvailableListV2(InspectAvailableListDTO dto, String sbywbDm,String includeGcb, String includeDlzm);


}
