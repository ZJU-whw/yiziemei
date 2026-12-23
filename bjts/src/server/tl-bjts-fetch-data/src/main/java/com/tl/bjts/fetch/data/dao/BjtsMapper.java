package com.tl.bjts.fetch.data.dao;


import com.tl.bjts.fetch.data.model.TbDtbsj;
import com.tl.bjts.fetch.data.model.bo.SpjgInfoBO;
import com.tl.bjts.fetch.data.model.dto.HisDataDownloadDTO;
import com.tl.bjts.fetch.data.model.dto.fwzx.BgdSbztDTO;
import com.tl.bjts.fetch.data.model.vo.NsrxxVO;
import com.tl.bjts.fetch.data.model.vo.QysbDsbdVo;
import com.tl.bjts.fetch.data.model.vo.ScsbwtsQcVO;
import com.tl.bjts.fetch.data.model.vo.fwzx.BgdSimpleVO;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;


@Repository
public interface BjtsMapper {

    Map selectJbxxByNsrdjNo(Map pramMap);

    Map  P_TB_GS_NSRXX(Map pramMap);

    void P_TB_GS_DJ_CKTMSDAB(Map pramMap);

    void P_TB_GS_DJ_CKTMSDAB_KZ(Map pramMap);

    String selectSwjgjcBySwjgdm(String swjg_dm);

    Map selectNsrxxByNsrsbh(Map<String, Object> paramMap);

    /**
     * 根据海关代码查询纳税人信息
     * @param qyhgdm 海关代码
     * @return
     */
    NsrxxVO selectNsrxxByQyhgdm(String qyhgdm);

    void insertGsDjCktmsdabForFirst(Map<String, Object> paramMap);

    void updateCktmsdabForFirst(Map<String, Object> paramMap);

    @MapKey("swjg_dm")
    Map<String, Map<String, Object>> selectBySwjgdm(Map pramMap);

    Map selectNameBySwjgDm(String zgswjgdm);

    void updateTsjgBzBySwjgdm(String swjg_dm);

    void insertMap(Map paramMap);

    Map selectByIdAndNsrdzdah(Map<String, Object> paramMap);

    void updateSbxxSh(Map<String, Object> paramMap);

    void updateQybjById(Map<String, Object> paramMap);

    Map selectNsrxxByNsrdzdah(Map<String, Object> paramMap);

    List<Map<String, Object>> getNsrxxByNsrdzdah(BigDecimal nsrdzdah);

    Map selectSptzdA0301001(Map paramMap);

    Map selectSptzdA0304001(Map paramMap);

    Map selectSptzdA0305001(Map paramMap);

    List<Map<String,Object>> selectKzxxByNsrdjNo(Map<String, Object> paramMap);

    void updateGsDjCktmsdab(Map<String, Object> nsrxxJbxxMap);

    Long selectDabKzSeq();

    void deleteKzByNsrdzdah(Map<String, Object> nsrxxJbxxMap);

    void insertGsDjCktmsdabKz(Map<String, Object> nsrxxKzMap);

    List<Map<String,Object>> selectBgdDzxxcxb(Map bgdMap);

    Map<String,Object> selectFpCorrectDzxxcxb(Map fpMap);

    String selectSbztDmById(Long sbid);

    void insertTbDtbsj(TbDtbsj ysfkdtbsj);

    Map<String,Object> selectNsrsbhByCpcode(Map<String, Object> paramMap);

    Map selectNsrxxByZjType(Map<String, Object> paramMap);

    String selectNsrxxQyhgdm(Map<String, String> paramMap);

    List<Map<String,Object>> selectGlhByJhpzh(Map dzdzParamMap);

    List<Map<String,Object>> selectGlhByBgd(Map dzdzParamMap);

    List<Map<String,Object>> selectJhByGlh(Map dzdzParamMap);

    List<Map<String,Object>> selectCkByGlh(Map dzdzParamMap);

    List<QysbDsbdVo> qysbdsbd(Map<String, String> pramMap);

    List<ScsbwtsQcVO> getScsbwtsQc(Map<String, String> pramMap);

    /**
     * 根据申报id查询
     * @param sbid
     * @return
     */
    Map selectSbxxBySbid(Long sbid);

    /**
     * 根据电子档案号和扩展信息查询分类管理等级
     * @param nsrdzdah
     * @param kzlx
     * @return
     */
    Map getGllbFromDabkz(@Param("nsrdzdah") BigDecimal nsrdzdah,@Param("kzlx") String kzlx);

    /**
     * 获取预警标志
     * @param sbid
     * @return
     */
    int getYjbz(Long sbid);

    /**
     * 根据报关单号查询报关单信息
     * @param djxh 登记序号
     * @param hgbgdh 报关单号（18位）
     * @return
     */
    Map getBgdxxFromShxt(@Param("djxh") String djxh,@Param("hgbgdh") String hgbgdh);

    /**
     * 根据登记序号+报关单号(18位)查询出口日期、数量
     * @param djxh  登记序号
     * @param hgbgdh 海关报关单好
     * @return 出口日期、总数量
     */
    BgdSimpleVO getBgdxxCkrqSl(@Param("djxh") String djxh, @Param("hgbgdh") String hgbgdh);

    /**
     * 获取报关单已完成标志
     * @param sbztDTO {登记序号、报关单号、退税计算方式代码、外贸综合服务企业标志}
     * @return Y：已完成
     */
    String getYwcFlagFromShxt(BgdSbztDTO sbztDTO);

    /**
     *  查询审批结果表列表
     * @param dto
     * @return
     */
    List<SpjgInfoBO> listSpjgInfo(HisDataDownloadDTO dto);
}