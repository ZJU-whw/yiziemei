package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.domain.*;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.FgSrthsQdProfile;
import com.tl.bjts.swgl.glfw.model.domain.shfhfz.FgTktzsQdProfile;
import com.tl.bjts.swgl.glfw.model.dto.*;
import com.tl.bjts.swgl.glfw.model.dto.cktsfn.FndzClDTO;
import com.tl.bjts.swgl.glfw.model.vo.*;
import com.tl.bjts.swgl.glfw.model.vo.JkmZbgl.JkmYcffMxVo;
import com.tl.bjts.swgl.glfw.model.vo.JkmZbgl.NsrJkmVo;
import com.tl.bjts.swgl.glfw.model.vo.common.SysDictVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.FztsNsrxxVO;
import com.tl.bjts.swgl.glfw.model.vo.ywyba.FxywyVo;
import com.tl.bjts.swgl.glfw.model.vo.ywyba.YwybaQrqyVo;
import com.tl.bjts.swgl.glfw.model.vo.ywyba.YwybaVo;
import com.tl.bjts.swgl.glfw.model.vo.zbdata.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;


@Repository
public interface TlMapper {

    List<DzzmrzcxVO> queryDzzmrz(DzzmrzcxDTO dzzmrzcxDTO);

    Long queryDzzmrz_Stat(DzzmrzcxDTO dzzmrzcxDTO);

    List<YwybaVO> queryYwyba(YwybaDTO ywybaDTO);

    Long queryYwyba_Stat(YwybaDTO ywybaDTO);

    List<BlqyxxwhMxVO> queryBlqyxxwhMx(BlqyxxcxDTO blqyxxcxDTO);

    Long queryBlqyxxwhMx_Stat(BlqyxxcxDTO blqyxxcxDTO);

    BlqyxxwhQyxxVO queryQyxx(BlqyxxcxDTO blqyxxcxDTO);


    List<CktsfndzCxVO> queryfndz(FnxxcxDTO fnxxcxDTO);

    Map queryfndzSum(FnxxcxDTO fnxxcxDTO);

    Long queryfndz_Stat(FnxxcxDTO fnxxcxDTO);

    List<Fnxxcx4zgCxVO> queryFnxxcx4zg(FnxxcxDTO fnxxcxDTO);

    Map queryFnxxcx4zgSum(FnxxcxDTO fnxxcxDTO);

    Long queryFnxxcx4zg_Stat(FnxxcxDTO fnxxcxDTO);

    Long cktsfndzDz_Stat();

    int delDzjgb();

    int cktsfndzDz();

    int cktsfndzClbz(FndzClDTO dto);

    int deletFnHxzg();

    int deletFnTssh();

    List<Fnxxcx4ckVO> queryFnxxcx4ck(FnxxcxDTO fnxxcxDTO);

    Map queryFnxxcx4ckSum(FnxxcxDTO fnxxcxDTO);

    Long queryFnxxcx4ck_Stat(FnxxcxDTO fnxxcxDTO);

    int insertFntssh(List<FgCktsfnTssh> list);

    int insertFnhxzg(List<FgCktsfnHxzg> list);

    CktmsdabVO getNsrxxByNsrsbh(String nsrsbh); //根据纳税人识别号查找纳税人备案信息

    SysUserVO getUserByCzrydm(String czrydm); //根据操作人员代码获取用户信息

    CktmsdabVO getNsrxxByQyhgdm(String qyhgdm); //根据企业海关代码查找纳税人备案信息

    CktmsdabVO getNsrxxByNsrmc(String nsrmc); //根据纳税人名称查找纳税人备案信息

    CktmsdabVO getNsrxxByNsrdzdah(BigDecimal nsrdzdah); //根据纳税人电子档案号查找纳税人备案信息

    FztsNsrxxVO getNsrxxByQyhgdmFromTssh(String qyhgdm); //从tl_tssh的登记表中根据海关代码获取纳税人信息

    /**
     * 根据字典类型获取字典信息
     * @param dtype
     * @return
     */
    List<SysDictVO> getDictInfoByDtype(String dtype);

    List<SrthsqdVO> querySrthsqd(SrthsqdDTO dto);

    List<TktzsqdVO> queryTktzsqd(TktzsqdDTO dto);

    Long querySrthsqd_Stat(SrthsqdDTO dto);

    Long queryTktzsqd_Stat(TktzsqdDTO dto);

    /**
     * 查询税务机关当月的退税指标计划余额
     * @param tszbYn 退税指标年月
     * @param zbjgDm 指标机关代码
     * @return  退税指标计划余额
     */
    BigDecimal getSrthsByjhye(@Param("tszbYn") String tszbYn,@Param("zbjgDm") String zbjgDm);

    Map querySrthsqdSum(SrthsqdDTO dto);
    //收入退还书清单-设置清单操作

    Map queryTktzsqdSum(TktzsqdDTO dto);

    int  srthsqdSetQdcz(Map paramMap);

    int  tktzsqdSetQdcz(Map paramMap);

    //更新收入退税书清单
    int updateSrthsQdByPrimaryKey(FgSrthsQdProfile profile);

    int updateTktzsQdByPrimaryKey(FgTktzsQdProfile profile);

    /**
     * 根据税务机关代码查询税务机关详细信息
     * @param swjgDm
     * @return
     */
    Map selectSwjgByDm(@Param("swjgDm") String swjgDm);

    List<YwybaVo> queryYwybaJgbList(YwyBashDTO ywybaDTO);

    List<YwybaQrqyVo> queryYwybaGcbList(YwyBashDTO ywybaDTO);

    List<String> selectDjxhsByQyhgdms(@Param("qyhgs") List<String> qyhgs, @Param("qxdm") String qxdm);

    List<String> selectDjxhsByQxdm(@Param("qxdm") String qxdm);

    List<FxywyVo> selectFxywyList(FxywyDTO dto);

    List<JkglPzZbYcffModel> selectZbYcffSwjgList(@Param("swjgDm") String swjgDm, @Param("zbId") String zbId);

    List<JkglPzZbCsModel> selectZbCsSwjgList(@Param("swjgDm") String swjgDm, @Param("zbId") String zbId);

    List<NsrJkmVo> selectQyjkmList(JkglZbglDTO dto);

    List<NsrJkmVo> selectQyjkmHistoryList(JkglZbglDTO dto);

    List<JkmYcffMxVo> selectQyjkmMxList(JkglZbglDTO dto);

    List<JkglPzZbModel> selectJkglPzZbList(JkglPzZbModel dto);

    List<YwyQrVo> dhqrlist(YwyQrDTO dto);

    List<YwyZjhmAndDjxhVo> getYwyInfo();

    YwybaVo getSfzj(String ywyId);

    BigDecimal selectDjxhByBgqid(@Param("bgqid") BigDecimal bgqid, @Param("qxdm") String qxdm);

    List<ZbDataCkkaVo> selectCkkaZbdataList(@Param("bgqId") String bgqId);

    List<ZbDataTsspVo> selectTsspResultList(@Param("bgqId") String bgqId);

    List<ZbDataTsghVO> selectTsghResultList(@Param("bgqId") String bgqId);

    List<ZbDataDzspVO> selectDzspResultList(@Param("bgqId") String bgqId);

    List<ZbDataDzxfVO> selectDzxfResultList(@Param("bgqId") String bgqId);

    List<ZbDataDzgfVO> selectDzgfResultList(@Param("bgqId") String bgqId);
}
