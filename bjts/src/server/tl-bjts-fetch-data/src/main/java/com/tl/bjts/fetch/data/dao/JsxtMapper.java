package com.tl.bjts.fetch.data.dao;


import com.tl.bjts.fetch.data.model.dto.fwzx.KtsbgdDto;
import com.tl.bjts.fetch.data.model.dto.fwzx.SbxxSpsjRpcDTO;
import com.tl.bjts.fetch.data.model.dto.fwzx.SjtsRequestDTO;
import com.tl.bjts.fetch.data.model.dto.fwzx.TstzBgdDto;
import com.tl.bjts.fetch.data.model.vo.fwzx.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;


@Repository
public interface JsxtMapper {

    List<Map<String,Object>> selectDjNrsxxByNsrsbh(String nsrsbh);

    List<Map<String,Object>> selectDjNrsxxByNsrsbhJgb(String nsrsbh);

    List<Map<String,String>> selectYhxxByNsrsbh(@Param("nsrsbh") String nsrsbh, @Param("djxh") BigDecimal djxh);

    List<Map<String,String>> selectYhxxByNsrsbhJgb(String nsrsbh);

    String selectDjxhByNsrsbh(String nsrsbh);

    List<Map<String,Object>> selectSbxxByDjxh(Map<String, Object> paramMap);

    BigDecimal selectJzsqMdtjseLj(Map<String, Object> paramMap);

    BigDecimal selectJzsqBdmdseLj(Map<String, Object> paramMap);

    Map selectBdmdse(Map<String, Object> paramMap);

    Map selectMdtjseQmldse(Map<String, Object> paramMap);

    Map queryWzfqyByDjxh(Map paramMap);

    List<Map<String,Object>> getJljgHxbgd(Map paramMap);

    /**
     * 获取销售额、调整免抵退抵减额、调整不得免征和抵扣抵减额
     * @param paramMap
     * @return
     */
    Map getJljgHxData(Map paramMap);

    /**
     * 根据登记序号过去下户结果
     * @param djxh  登记序号
     * @return 下户结果
     */
    XhjgRequestVO getXhjg(String djxh);

    /**
     * 查询实际退税信息
     * @param dto
     * @return
     */
    List<SjtsVO> sjtsxxList(SjtsRequestDTO dto);

    /**
     * 查询可退税报关单列表
     * @param dto
     * @return
     */
    List<KtsbgdVo> ktsbgdList(KtsbgdDto dto);


    /**
     * 退税台账-获取报关单主表
     * @param dto
     * @return
     */
    List<BgdMainVo> tstzbgdMainList(TstzBgdDto dto);


    /**
     * 退税台账-获取报关单字表
     * @param dto
     * @return
     */
    List<BgdSubVo> tstzbgdSubList(TstzBgdDto dto);

    /**
     * 智能退税-获取审批通知单
     * @param dto
     * @return
     */
    ZntsSptzdVO getZntsSptzd(SbxxSpsjRpcDTO dto);

    /**
     * 智能退税-获取审批结束后的申报明细表数据
     * @param dto
     * @return
     */
    List<ZntsMxbVO> listZntsMxb(SbxxSpsjRpcDTO dto);

}