package com.tl.bjts.swgl.glfw.dao;


import com.tl.bjts.swgl.glfw.model.domain.FgCktsfnTssh;
import com.tl.bjts.swgl.glfw.model.dto.SrthsqdDTO;
import com.tl.bjts.swgl.glfw.model.vo.SrthsqdVO;
import com.tl.bjts.swgl.glfw.model.vo.cdgl.CdDzmxShxtVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.sjtsgwry.CzryxxVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;


@Repository
public interface ShxtMapper {

    // 收入退还书查询(列表)
    List<SrthsqdVO> querySrthsqd(SrthsqdDTO srthsqdDTO);

    //收入退还书查询(记录数)
    Long querySrthsqd_Stat(SrthsqdDTO srthsqdDTO);

    //收入退还书查询(合计)
    Map querySrthsqdSum(SrthsqdDTO srthsqdDTO);

    List<FgCktsfnTssh> queryFgCktsfn();

    /**
     * 根据cpcode查找企业类型
     * @param cpcode
     * @return
     */
    String getQylxByCpcode(String cpcode);

    /**
     * 根据根据cpcode查询企业备案状态
     * @param cpcode
     * @return
     */
    String getBaztByCpcode(String cpcode);

    /**
     * 根据cpcode查询分类管理等级
     * @param cpcode
     * @return
     */
    String getFlglcdByCpcode(String cpcode);

    /**
     * 根据cpcode查询自首笔申报出口退（免）税之日起至评定时未满12个月
     * @param cpcode
     * @return
     */
    Integer getScsbzjljysByCpcode(String cpcode);

    /**
     * 根据cpcode查询上年度出口退税额(退库数)
     * @param paramMap
     * @return
     */
    BigDecimal getSeTksByCpcode(Map paramMap);

    /**
     * 根据cpcode查询上年度出口退税额（返纳数）
     * @param paramMap
     * @return
     */
    BigDecimal getSeFnsByCpcode(Map paramMap);

    /**
     * 获取单证明细数据
     * @param lcslid
     * @return
     */
    List<CdDzmxShxtVO> getCancelDzmxData(String lcslid);

    /**
     * 税务机关代码取本机关的某岗位的全部有效人员列表
     * @param paramMap
     * @return
     */
    List<CzryxxVO> queryCzryFromShxt(Map paramMap);

    /**
     *根据操作员代码和岗位代码查询信息
     * @param paramMap
     * @return
     */
    Map queryFromShxtByUserId(Map paramMap);

    /**
     * 根据行业代码查询行业信息
     * @param code
     * @return
     */
    Map queryHyxxByCode(String code);

    /**
     * 退税指标测算-获取可申报出口额
     * @param paramMap
     * @return
     */
    BigDecimal getKsbtse4Tszbcs(Map paramMap);

    /**
     * 退税指标测算-获取申报出口额、申报免抵额、申报退税额
     * @param paramMap
     * @return
     */
    Map getSbckeSbmdeSbtse4Tszbcs(Map paramMap);

    /**
     * 退税指标测算-近六个月内收到的未申报进项发票
     * @param paramMap
     * @return
     */
    BigDecimal getWsbJxfpse4Tszbcs(Map paramMap);

    /**
     * 退税指标测算-上个月已审批的免抵退已退税额
     * @param paramMap
     * @return
     */
    BigDecimal getMdtytse4Tszbcs(Map paramMap);

}
