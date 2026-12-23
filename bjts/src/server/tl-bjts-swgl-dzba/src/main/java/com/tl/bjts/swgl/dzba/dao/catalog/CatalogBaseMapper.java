package com.tl.bjts.swgl.dzba.dao.catalog;

import com.tl.bjts.swgl.dzba.model.domain.inspect.InspectBusinessCollect;
import com.tl.bjts.swgl.dzba.model.domain.inspect.InspectBusinessDB;
import com.tl.bjts.swgl.dzba.model.domain.trigger.EntryIdDeclareInfo;
import com.tl.bjts.swgl.dzba.model.domain.trigger.RecordJeSeTotal;
import com.tl.bjts.swgl.dzba.model.dto.inspect.edit.InspectAvailableListDTO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.edit.InspectAvailableListVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CatalogBaseMapper {

    /**
     * 根据申报id获取18位的报关单列表 (便捷退税4.0版本-从金三获取)
     * @param djxh  申报id
     * @param sssq  所属时期
     * @param sbpc  申报批次
     * @return
     */
    List<String> entryIdListBjts4Js(@Param("djxh") String djxh,@Param("sssq") String sssq,@Param("sbpc") Integer sbpc);

    /**
     * 获取18位的报关单或者代理证明号对应的申报明细列表(便捷退税4.0版本-从金三获取)
     * @param djxh  申报id
     * @param sssq  所属时期
     * @param sbpc  申报批次
     * @param entryId  18位的报关单或者代理证明号
     * @return  List<EntryIdDeclareInfo>
     */
    List<EntryIdDeclareInfo> oneEntryIdDeclareBjts4Js(@Param("djxh") String djxh,@Param("sssq") String sssq,@Param("sbpc") Integer sbpc,@Param("entryId") String entryId);

    /**
     * 获取可用的出口业务数据(18位报关单或者代理证明号)(便捷退税4.0版本从金三获取)
     * @param dto InspectAvailableListDTO
     * @return
     */
    List<InspectAvailableListVO> inspectAvailableListBjts4Js(InspectAvailableListDTO dto);

    /**
     * 获取某个年度下所有的出口业务数据
     * @param djxh 登记序号
     * @param year 年度
     * @return
     */
    List<InspectBusinessCollect> listAllEntryIdByYear(@Param("djxh") String djxh, @Param("year") String year);

    /**
     * 依据报关单号获取出口业务明细
     * @param dto InspectAvailableListDTO
     * @return
     */
    List<InspectBusinessDB> listBusinessBasedBgdh(InspectAvailableListDTO dto);

    /**
     * 依据代理证明号获取出口业务明细
     * @param dto InspectAvailableListDTO
     * @return
     */
    List<InspectBusinessDB> listBusinessBasedDlzmh(InspectAvailableListDTO dto);
}