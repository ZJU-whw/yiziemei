package com.tl.bjts.swgl.dzba.dao;

import com.tl.bjts.swgl.dzba.model.bo.NsrxxKzxxBO;
import com.tl.bjts.swgl.dzba.model.bo.ShxtDjxxBO;
import com.tl.bjts.swgl.dzba.model.domain.trigger.HgbgdInfo;
import com.tl.bjts.swgl.dzba.model.dto.interchange.RecordEliminateDTO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.InspectSbnypcVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.daily.Bgxx121VO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface ShxtMapper {

    /**
     * 获取报关单数据(便捷退税3.0版本)
     * @param bgdh 18位报关单号
     * @return 报关单信息
     */
    HgbgdInfo getBgdDataBjts3(@Param("bgdh") String bgdh);

    /**
     * 获取报关单数据(便捷退税4.0版本)
     * @param djxh 登记序号
     * @param bgdh 18位报关单号
     * @return 报关单信息
     */
    HgbgdInfo getBgdDataBjts4(@Param("djxh") String djxh,@Param("bgdh") String bgdh);

    /**
     * 从代理证明表中获取报关单数据(便捷退税4.0版本)
     * @param djxh 登记序号
     * @param dlzmhm 18位代理证明号码
     * @return 报关单信息
     */
    HgbgdInfo getBgdDataBjts4FromDlzm(@Param("djxh") String djxh,@Param("dlzmhm") String dlzmhm);

    /**
     * 根据所属时期获取申报批次列表
     * @param djxh 登记序号
     * @param sbywzl 申报业务种类
     * @param sssq 所属时期
     * @return
     */
    List<String> getSbpcsBySssq(@Param("djxh") String djxh,@Param("sbywzl") String sbywzl,@Param("sssq") String sssq);

    /**
     * 根据登记序号和申报业务种类获取申报年月批次列表
     * @param djxh  登记序号
     * @param sbywzl 申报业务种类
     * @param limit 显示记录数
     * @return 申报年月批次列表
     */
    List<InspectSbnypcVO> listSbnypcByDjxh(@Param("djxh") String djxh, @Param("sbywzl") String sbywzl,@Param("limit") Integer limit);

    /**
     * 根据登记序号和申报业务种类获取申报年月批次列表(某个年度)
     * @param djxh 登记序号
     * @param sbywzl 申报业务种类
     * @param sbnd 申报年度
     * @return 申报年月批次列表
     */
    List<InspectSbnypcVO> listSbnypcByDjxhSbnd(@Param("djxh") String djxh, @Param("sbywzl") String sbywzl,@Param("sbnd") String sbnd);

    /**
     * 是否存在不予退税(生产)
     * @param dto
     * @return
     */
    int bytsCheck4Sc(RecordEliminateDTO.EliminateQueryDTO dto);

    /**
     * 是否存在不予退税(外贸)
     * 依据出口明细判断
     * @param dto
     * @return
     */
    int bytsCheck4Wm(RecordEliminateDTO.EliminateQueryDTO dto);

    /**
     * 是否存在不予退税(外贸)
     * 依据进货明细判断
     * @param dto
     * @return
     */
    int bytsCheck4WmGlJhmx(RecordEliminateDTO.EliminateQueryDTO dto);

    /**
     *  获取外贸免退税预警信息需要的商品代码(已去重)
     * @param djxh 登记序号
     * @param sssq 所属时期
     * @param sbpc 申报批次
     * @param entryId 18位报关单号或代理证明号
     * @return
     */
    List<String> listDailyYjxxWmmts4Spdm(@Param("djxh") String djxh, @Param("sssq") String sssq,
                                              @Param("sbpc") Integer sbpc, @Param("entryId") String entryId);

    /**
     *  获取外贸免退税预警信息需要的供货方纳税人识别号(已去重)
     * @param djxh 登记序号
     * @param sssq 所属时期
     * @param sbpc 申报批次
     * @param entryId 18位报关单号或代理证明号
     * @return
     */
    List<String> listDailyYjxxWmmts4Ghfnsrsbh(@Param("djxh") String djxh, @Param("sssq") String sssq,
                                         @Param("sbpc") Integer sbpc, @Param("entryId") String entryId);

    /**
     *  获取生产免抵退预警信息需要的重要数据（商品代码-已去重）
     * @param djxh 登记序号
     * @param sssq 所属时期
     * @param entryId 18位报关单号或代理证明号
     * @return
     */
    List<String> listDailyYjxxScmts(@Param("djxh") String djxh, @Param("sssq") String sssq, @Param("entryId") String entryId);

    /**
     *  根据18位的报关单
     * @param djxh 登记序号
     * @param ckbgdh 18位报关单号
     * @return 18位代理证明号
     */
    List<String> listDlzmhByCkbgdhFromJsxt(@Param("djxh") String djxh, @Param("ckbgdh") String ckbgdh);

    /**
     *  根据税号从金三系统获取纳税人登记信息
     * @param nsrsbh 纳税人识别号
     * @return
     */
    List<ShxtDjxxBO> getNsrDjxxFromJsxt(@Param("nsrsbh") String nsrsbh);

    /**
     *  根据登记序号和扩展类型从金三系统获取扩展内容
     * @param djxh 登记序号
     * @param kzlxList 扩展类型列表
     * @return
     */
    List<NsrxxKzxxBO> getKznrFromJsxt(@Param("djxh") String djxh, @Param("kzlxList") List<String> kzlxList);

    /**
     * 根据登记序号和18位报关单号或代理证明号获取报关单信息
     * @param djxh 登记序号
     * @param entryId 18位报关单号或代理证明号
     * @return
     */
    List<Bgxx121VO> selectMdtBgxx121(@Param("djxh") String djxh, @Param("entryId") String entryId);

    /**
     * 根据登记序号和18位报关单号或代理证明号获取报关单信息
     * @param djxh
     * @param entryId
     * @return
     */
    List<Bgxx121VO> selectMtsBgxx121(@Param("djxh") String djxh, @Param("entryId") String entryId);

    /**
     * 根据供应商电话获取供应商信息
     * @param jhpzh
     * @return
     */
    Map<String, Object> selectGysxx121(@Param("fphm") String jhpzh);

    /**
     * 未申报物流信息 - 查询集装箱号和数量
     * @param bgdhgbh 18位报关单号
     * @return 包含jzxh和jzxsl
     */
    Map<String, Object> selectJzxh121(@Param("bgdhgbh") String bgdhgbh);

    /**
     * 未申报物流信息 - 查询发货模式
     * @param bgdhgbh 18位报关单号
     * @return 发货模式数量
     */
    int selectFhms121(@Param("bgdhgbh") String bgdhgbh);
}