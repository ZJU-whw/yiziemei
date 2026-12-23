package com.tl.bjts.swgl.cxfw.service;

import com.tl.bjts.swgl.cxfw.model.dto.*;
import com.tl.bjts.swgl.cxfw.model.dto.hdsj.*;
import com.tl.bjts.swgl.cxfw.model.vo.*;
import com.tl.bjts.swgl.cxfw.model.vo.hdsjvo.FhxxVO;
import com.tl.bjts.swgl.cxfw.model.vo.hdsjvo.HdqktjfxVO;
import com.tl.bjts.swgl.cxfw.model.vo.hdsjvo.HdzbrwVo;
import com.tl.bjts.swgl.cxfw.model.vo.hdsjvo.JshshVO;
import com.tl.bjts.swgl.cxfw.model.vo.sbsjvo.*;
import com.tl.bjts.swgl.cxfw.model.vo.sbxxvo.*;

import java.util.List;
import java.util.Map;

/**
 * Created by THINK on 2019/12/14.
 */
public interface SbQueryService {

    /**
     * 查询申报信息(一级)
     * @param dto
     * @return
     */
    List<SbxxFirstVO> querySbxxFirst(SbxxDTO dto);

    /**
     * 查询申报信息(二级)
     * @param lcslid  流程受理id
     * @return
     */
    SbxxcxSecondVO querySbxxcxSecond(String lcslid);

    //查询申报信息(合计)
    Map querySbxxSum(SbxxDTO dto);

    // 查询申报信息一级列表输出(记录数)
    Long querySbxxCount(SbxxDTO dto);


    // 查询生产企业申报信息二级-申报数据
    List<ScqySbsjVO> queryScSecondSbsj(SbsjDTO dto);

    // 查询外贸企业申报信息二级-申报数据
    List<WmqySbsjVO> queryWmSecondSbsj(SbsjDTO dto);

    // 查询外综服企业申报信息二级-申报数据
    List<WzfqySbsjVO> queryWzfSecondSbsj(SbsjDTO dto);

    // 查询服务贸易申报信息二级-申报数据(生产免抵退)
    List<FwmySbsjScVO> queryFwmySecondScSbsj(SbsjDTO dto);

    // 查询服务贸易申报信息二级-申报数据(外贸免退税)
    List<FwmySbsjWmVO> queryFwmySecondWmSbsj(SbsjDTO dto);

    // 查询其他业务申报信息二级-申报数据（购进自用货物）
    List<QtywSbsjGjVO> queryQtywSecondSbsjGj(SbsjDTO dto);

    // 查询其他业务申报信息二级-申报数据（非自产）
    List<QtywSbsjFzcVO> queryQtywSecondSbsjFzc(SbsjDTO dto);

    // 查询其他业务申报信息二级-申报数据（已使用旧设备）
    List<QtywSbsjYsyVO> queryQtywSecondSbsjYsy(SbsjDTO dto);

    // 进料加工查询(明细)
    List<JljgMxVO> jljgcx(LljgzmDTO dto);

    // 进料加工查询(合计)
    Map jljgcxSum(LljgzmDTO dto);

    // 进料加工查询(记录数)
    Long jljgcxStat(LljgzmDTO dto);


    // 来料加工查询(列表)
    List<LljgzmVo> lljgzmcx(LljgzmDTO dto);

    // 来料加工查询（记录数）
    Long lljgzmcxStat(LljgzmDTO dto);

    // 不予退税
    List<BytsVo> bytscx(ZktsDTO dto);
    // 不予退税（记录数）
    Long bytscxStat(ZktsDTO dto);
    // 暂扣税款查询
    List<ZktsVo> zkskcx(ZktsDTO dto);

    // 暂扣税款查询
   Long zkskcxStat(ZktsDTO dto);

    // 未申报报关单列表查询
    List<WsbbgdVO> queryWsbbgd(WsbbgdCxDTO dto);

    // 未申报报关单列表查询（记录数）
    Long queryWsbbgdStat(WsbbgdCxDTO dto);

    // 发函查询列表
    List<FhxxVO> queryFhcxList(FhcxDTO dto);
    //发函查询记录数
    Long queryFhcxStat(FhcxDTO dto);

    // 接收核实函查询 列表
    List<JshshVO> queryJshshList(JshshDTO dto);
    //接收核实函查询 记录数
    Long queryJshshStat(JshshDTO dto);

    // 函调情况统计
    HdqktjfxVO queryHdqktjfx(HdqktjfxDTO dto);

    //查询办理情况
    List<BlqkcxVO> queryBlqkcxList(BlqkcxListDTO dto);

    //查询办理情况(记录)
    Long queryBlqkcxStat(BlqkcxListDTO dto);

    //保存办理情况
    int saveBlqkcxList(BlqkcxSaveListDTO dto);

    /**
     * 超期即将超期办理业务查询列表
     * @param dto ExceedDTO
     * @return List<ExceedVO>
     */
    List<ExceedVO> queryExceedList(ExceedDTO dto);

    /**
     * 超期即将超期办理业务查询合计数
     * @param dto ExceedDTO
     * @return
     */
    Map queryExceedSum(ExceedDTO dto);

    /**
     * 超期即将超期办理业务查询列表(统计)
     * @param dto
     * @return
     */
    Long queryExceedStat(ExceedDTO dto);

    /**
     * 获取税务机关接单分组信息
     * @return
     */
    List<SwjgJdGroupVO> querySwjgGroupList(String swjgdm,String qxdm);

    /**
     *函调在办任务查询
     * @param dto
     * @return
     */
    List<HdzbrwVo> queryHdzbrwcx(FhcxDTO dto);

    /**
     * 函调在办任务查询总数
     * @param dto
     * @return
     */
    Long queryHdzbrwcxCount(FhcxDTO dto);

    /**
     * 函调在办任查询汇总
     * @param dto
     * @return
     */
    Map queryHdzbrwcxSum(FhcxDTO dto);
}
