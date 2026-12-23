package com.tl.bjts.swgl.dzba.dao;

import com.tl.bjts.swgl.dzba.model.domain.ExamineBusinessProfile;
import com.tl.bjts.swgl.dzba.model.domain.RecordTaskProfile;
import com.tl.bjts.swgl.dzba.model.dto.record.RecordQueryDTO;
import com.tl.bjts.swgl.dzba.model.dto.tsgl.InpectDzqqbzSaveDTO;
import com.tl.bjts.swgl.dzba.model.dto.record.SdhcQueryDTO;
import com.tl.bjts.swgl.dzba.model.vo.record.RecordQueryVO;
import com.tl.bjts.swgl.dzba.model.vo.tsgl.catalog.CatalogResult;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface RecordMapper {
    /**
     * 备案申请列表
     * @param dto RecordQueryDTO
     * @return List<RecordQueryVO>
     */
    List<RecordQueryVO> queryRecordList(RecordQueryDTO dto);

    /**
     *
     * @param dto
     * @return
     */
    Long queryRecordList_Stat(RecordQueryDTO dto);

    /**
     * 根据备案序号更新
     * @param profile RecordTaskProfile
     * @return
     */
    int updateByBaxh(RecordTaskProfile profile);

    /**
     * 根据报关单号和核查范围获取备案目录信息
     * @param nsrsbh 纳税人识别号
     * @param entryId 报关单号
     * @param list
     * @return
     */
    List<CatalogResult> listCatalogByEntryIdAndType(@Param("nsrsbh") String nsrsbh, @Param("entryId") String entryId,  @Param("list") List list);

    /**
     * 更新核查齐全标志触发时间
     * @param dzqqbzDto
     * @return
     */
    int updateInspectDzqqbz(InpectDzqqbzSaveDTO dzqqbzDto);

    /**
     * 获取在单证类型列表中的记录数量
     * @param nsrsbh 纳税人识别号
     * @param entryId 报关单号
     * @param list 单证类型列表
     * @return
     */
    int countAndDistinctByEdocType(@Param("nsrsbh") String nsrsbh, @Param("entryId") String entryId,  @Param("list") List list);

    /**
     *  查询审单核查情况列表数据
     * @param dto SdhcQueryDTO
     * @return
     */
    List<ExamineBusinessProfile> querySdhcList(SdhcQueryDTO dto);
}