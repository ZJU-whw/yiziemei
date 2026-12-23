package com.tl.bjts.swgl.cxfw.dao;

import com.tl.bjts.swgl.cxfw.model.domain.DmJdxzModel;
import com.tl.bjts.swgl.cxfw.model.domain.DmXzqhModel;
import com.tl.bjts.swgl.cxfw.model.domain.MsgPushDataModel;
import com.tl.bjts.swgl.cxfw.model.domain.SysDict;
import com.tl.bjts.swgl.cxfw.model.dto.*;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.FieldInfo;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.TableInfo;
import com.tl.bjts.swgl.cxfw.model.dto.hdsj.FhcxDTO;
import com.tl.bjts.swgl.cxfw.model.dto.hdsj.HdqktjfxDTO;
import com.tl.bjts.swgl.cxfw.model.dto.hdsj.JshshDTO;
import com.tl.bjts.swgl.cxfw.model.dto.rcgl.SdqyDTO;
import com.tl.bjts.swgl.cxfw.model.vo.*;
import com.tl.bjts.swgl.cxfw.model.vo.hdsjvo.FhxxVO;
import com.tl.bjts.swgl.cxfw.model.vo.hdsjvo.HdzbrwVo;
import com.tl.bjts.swgl.cxfw.model.vo.hdsjvo.JshshVO;
import com.tl.bjts.swgl.cxfw.model.vo.sbsjvo.*;
import com.tl.bjts.swgl.cxfw.model.vo.sbxxvo.SbxxFirstVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Map;


@Repository
public interface TlMapper {


    /**
     * 获取当前时间戳（oracle）
     * @return
     */
    Long getCurrentTimeMillis();



    List<SbxxFirstVO> querySbxxFirst(SbxxDTO dto);

    /**
     * 查询生产企业明细信息(二级)-申报数据
     * @param dto
     * @return
     */
    List<ScqySbsjVO> queryScSecondSbsj(SbsjDTO dto);

    /**
     * 查询外贸企业明细信息(二级)-申报数据
     * @param dto
     * @return
     */
    List<WmqySbsjVO> queryWmSecondSbsj(SbsjDTO dto);

    /**
     * 查询外综服企业明细信息(二级)-申报数据
     * @param dto
     * @return
     */
    List<WzfqySbsjVO> queryWzfSecondSbsj(SbsjDTO dto);

    /**
     * 查询服务贸易明细信息(二级)-申报数据（生产免抵退）
     * @param dto
     * @return
     */
    List<FwmySbsjScVO> queryFwmySecondSbsjSc(SbsjDTO dto);

    /**
     * 查询服务贸易明细信息(二级)-申报数据（外贸免退税）
     * @param dto
     * @return
     */
    List<FwmySbsjWmVO> queryFwmySecondSbsjWm(SbsjDTO dto);

    /**
     * 查询其他业务明细信息(二级)-申报数据（出口非自产）
     * @param dto
     * @return
     */
    List<QtywSbsjFzcVO> queryQtywSecondSbsjFzc(SbsjDTO dto);

    /**
     * 查询其他业务明细信息(二级)-申报数据（已使用旧设备）
     * @param dto
     * @return
     */
    List<QtywSbsjYsyVO> queryQtywSecondSbsjYsy(SbsjDTO dto);

    /**
     * 查询其他业务明细信息(二级)-申报数据（购进自用货物）
     * @param dto
     * @return
     */
    List<QtywSbsjGjVO> queryQtywSecondSbsjGj(SbsjDTO dto);

    Long querySbxx_Stat(SbxxDTO dto);

    List<LljgzmVo> lljgzmcx(LljgzmDTO dto);

    Long lljgzmcx_Stat(LljgzmDTO dto);

    List<JljgMxVO> jljgcx(LljgzmDTO dto);

    Map jljgcxSum(LljgzmDTO dto);

    Long jljgcx_Stat(LljgzmDTO dto);

    Map querySbxxSum(SbxxDTO dto);


    List<WsbbgdVO> queryHgbgd(WsbbgdCxDTO wsbbgdCxDTO);

    Long queryHgbgd_Stat(WsbbgdCxDTO wsbbgdCxDTO);

    /**
     * 根据流程受理id获取申报信息
     * @param lcslid 流程受理id
     * @return 申报信息
     */
    SbxxFirstVO querySbxxByLcslid(@Param("lcslid") String lcslid);

    List<ZktsVo> zkskcx(ZktsDTO dto);

    Long zkskcx_Stat(ZktsDTO dto);

    List<BytsVo> byts(ZktsDTO dto);

    Long byts_Stat(ZktsDTO dto);

    List<QyBasisInfoVo> queryQyjcxx(QyxxDTO dto);

    Long queryQyjcxx_Stat(QyxxDTO dto);

    List<SysDict> getChildrenByType(String dtype);

    QyBasisInfoVo queryQyxxSecond(String nsrdj_no);

    List<FnqkcxVO> queryFnqkcx(FnqkcxDTO dto);

    Map queryFnqkcxSum(FnqkcxDTO dto);

    Long queryFnqkcx_Stat(FnqkcxDTO dto);

    /**
     * 获取用户默认的配置表格的字段
     * @param tcode 配置表的代码
     * @return
     */
    List<String> getCfgTableColunmnDefault(String tcode);

    /**
     * 根据税务机关代码查询行政区划
     * @param swjgDm
     * @return
     */
    DmXzqhModel queryXzqhBySwjgdm(@Param("swjgDm") String swjgDm);

    /**
     * 根据税务机关代码查询行政区划列表
     * @return
     */
    List<DmXzqhModel> queryXzqhList(@Param("swjgDm") String swjgDm);

    /**
     * 查询街道乡镇列表
     * @return
     */
    List<DmJdxzModel> queryJdxzList();

    /**
     * 发函查询列表
     * @param dto
     * @return
     */
    List<FhxxVO> queryFhcx(FhcxDTO dto);

    /**
     * 发函查询记录数
     * @param dto
     * @return
     */
    Long queryFhcx_Stat(FhcxDTO dto);


    /**
     * 接收核实函查询列表
     * @param dto
     * @return
     */
    List<JshshVO> queryJshsh(JshshDTO dto);

    /**
     * 接收核实函查询记录数
     * @param dto
     * @return
     */
    Long queryJshsh_Stat(JshshDTO dto);


    /**
     * 函调情况统计分析1
     * 包含以下：
     *     发出核实函
           其中：向上游发函
           收到复函
     * @param dto
     * @return
     */
    List<Map<String,Object>> queryHdqktjfx1(HdqktjfxDTO dto);

    /**
     * 函调情况统计分析2，包含以下：
     *    收到核实函
     *    已处理复函
     *    其中：逾期复函
     *    未处理复函
     *    其中：逾期未复函
     * @param dto
     * @return
     */
    List<Map<String,Object>> queryHdqktjfx2(HdqktjfxDTO dto);

    /**
     * 出口退税办理情况查询列表
     * @param dto
     * @return
     */
    List<BlqkcxVO> queryBlqkcx(BlqkcxListDTO dto);

    /**
     *出口退税办理情况查询(记录数)
     * @param dto
     * @return
     */
    Long queryBlqkcx_Stat(BlqkcxListDTO dto);

    /**
     * 新增出口退税办理情况
     * @param dto
     * @return
     */
    int insertBlqkcx(BlqkcxSaveDTO dto);

    /**
     * 更新出口退税办理情况
     * @param dto
     * @return
     */
    int updateBlqkcx(BlqkcxSaveDTO dto);

    /**
     * 超期即将超期办理业务查询列表
     * @param dto ExceedDTO
     * @return List<ExceedVO>
     */
    List<ExceedVO> queryExceedList(ExceedDTO dto);

    /**
     * 超期即将超期办理业务查询列表(记录数)
     * @param dto ExceedDTO
     * @return 记录数
     */
    Long queryExceedList_Stat(ExceedDTO dto);

    /**
     * 超期即将超期办理业务查询合计数
     * @param dto ExceedDTO
     * @return
     */
    Map queryExceedSum(ExceedDTO dto);

    /**
     * 函调在办任务查询
     * @param dto
     * @return
     */
    List<HdzbrwVo> queryHdzbrwcx(FhcxDTO dto);

    Long queryHdzbrwcxCount(FhcxDTO dto);

    Map queryHdzbrwcxSum(FhcxDTO dto);

    /**
     * 金三在办任务查询
     * @param dto
     * @return
     */
    List<ZbrwVo> queryZbrwList(ZbrwCxDTO dto);

    List<Map> selectSysPramByType(String yqcs);

    void updateYqcs(SysParamDTO paramDTO);

    List<ZbrwUserVo> queryZbrwUserList(String swjgDm);

    List<MsgPushDataModel> queryPushDataList(@Param("swjgDm") String swjgDm, @Param("qybs") String qybs, @Param("biztype") String biztype, @Param("qxdm") String qxdm, @Param("startTbDate") Date startTbDate, @Param("endTbDate") Date endTbDate);

    List selectSdqyList(SdqyDTO dto);

    NsrmcDjxhVo getQymcByQysbh(@Param("nsrsbh") String nsrsbh);

    List<TableInfo> selectAllTables();

    List<FieldInfo> selectFieldsByTableName(@Param("tableName") String tableName);
}
