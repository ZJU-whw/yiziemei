package com.tl.bjts.swgl.dzba.dao;

import com.tl.bjts.swgl.dzba.model.domain.RcglCqwsbDataModel;
import com.tl.bjts.swgl.dzba.model.domain.SbSbxxHzProfile;
import com.tl.bjts.swgl.dzba.model.domain.inspect.DmGbcodeModel;
import com.tl.bjts.swgl.dzba.model.domain.inspect.DmXzqhModel;
import com.tl.bjts.swgl.dzba.model.domain.inspect.HgcodeXzqhModel;
import com.tl.bjts.swgl.dzba.model.dto.rcgl.CqWsbDTO;
import com.tl.bjts.swgl.dzba.model.vo.cqwsb.CkbgdSyslVo;
import com.tl.bjts.swgl.dzba.model.vo.cqwsb.CqwsbSumaryInfo;
import com.tl.bjts.swgl.dzba.model.vo.cqwsb.DocQueryVO;
import com.tl.bjts.swgl.dzba.model.vo.cqwsb.JxfpxxVo;
import com.tl.bjts.swgl.dzba.model.vo.interchange.WlxxVO;
import com.tl.bjts.swgl.dzba.model.vo.qt.GsHbzlHlvVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * @author : likun
 * @description : 其他功能mapper
 * @date : 2024/8/2 15:19
 */
@Repository
public interface OtherMapper {
    /**
     *  根据汇率年月查询税务汇率信息
     * @param hlYm 汇率年月
     * @return
     */
    List<GsHbzlHlvVO> listGsHbzlHlv(@Param("hlYm") String hlYm);

    /**
     * 查询长期未申报数据列表
     * @param cqWsbDTO
     * @return
     */
    List<RcglCqwsbDataModel> selectCqwsbDataList(CqWsbDTO cqWsbDTO);


    BigDecimal selectSyslCkbgd(@Param("djxh") BigDecimal djxh, @Param("ckbgdh") String ckbgdh);

    BigDecimal selectSyslDlzm(@Param("djxh") BigDecimal djxh, @Param("ckbgdh") String ckbgdh);

    List<DocQueryVO> selectFjDocList(CqWsbDTO cqWsbDTO);

    /**
     * 清除上一次确认信息字段
     * @param selectOne
     */
    void updateSwshInfo(@Param("model") RcglCqwsbDataModel selectOne);

    int selectCountFjsl(@Param("lcslid") String lcslid);

    /**
     *  更新文件信息业务类型
     * @param nsrdzdah 纳税人电子档案号
     * @param busiTypeOld 旧的业务类型
     * @param busiTypeNew 新的业务类型
     * @param busiKey 业务主键
     * @return
     */
    int updateDocfileinfoBusitype(@Param("nsrdzdah") Long nsrdzdah, @Param("busiTypeOld") String busiTypeOld, @Param("busiTypeNew") String busiTypeNew, @Param("busiKey") Long busiKey);

    /**
     *  更新文件信息业务主键
     * @param nsrdzdah 纳税人电子档案号
     * @param busiType 业务类型
     * @param busiKeyNew 新的业务主键
     * @param busiKeyOld 旧的业务主键
     * @return
     */
    int updateDocfileinfoBusiKey(@Param("nsrdzdah") Long nsrdzdah, @Param("busiType") String busiType, @Param("busiKeyNew") Long busiKeyNew, @Param("busiKeyOld") Long busiKeyOld);
    /**
     *  更新汇总表信息
     * @param profile SbSbxxHzProfile
     * @return
     */
    int updateSbSbxxHz(SbSbxxHzProfile profile);

    /**
     * 查询合计数，人民币和美元离岸价
     * @param cqWsbDTO
     * @return
     */
    Map<String, BigDecimal> selectCqwsbSummaryData(CqWsbDTO cqWsbDTO);

    /**
     * 查询数电发票查询库查询出口日期
     * @param nsrsbh
     * @param ckpzhm
     * @return
     */
    String queryCkfprq(@Param("nsrsbh") String nsrsbh, @Param("ckpzhm") String ckpzhm);

    /**
     * 查询进货凭证发票信息
     * @param nsrsbh
     * @param ckpzhm
     * @return
     */
    JxfpxxVo queryJxfpxx(@Param("nsrsbh") String nsrsbh, @Param("ckpzhm") String ckpzhm);

    /**
     * 查询申报剩余数量
     * @param djxh
     * @param ckbgdh
     * @return
     */
    CkbgdSyslVo selectSyslCkbgdInfo(@Param("djxh") BigDecimal djxh, @Param("ckbgdh") String ckbgdh);

    /**
     * 查询代理证明申报剩余数量
     * @param djxh
     * @param ckbgdh
     * @return
     */
    CkbgdSyslVo selectSyslDlzmInfo(@Param("djxh") BigDecimal djxh, @Param("ckbgdh") String ckbgdh);

    /**
     * 根据发票号码查询开票日期
     * @param nsrsbh
     * @param fphm
     * @return
     */
    String queryCkfprq4Dzdz(@Param("nsrsbh") String nsrsbh, @Param("fpdm") String fpdm, @Param("fphm") String fphm);

    /**
     * 查询发票票种信息
     * @param nsrsbh
     * @param ckpzhm
     * @return
     */
    JxfpxxVo queryJxfpxxFromSzdp(@Param("nsrsbh") String nsrsbh, @Param("ckpzhm") String ckpzhm);

    /**
     * 查询全电票认证信息
     * @param nsrsbh
     * @param fphm
     * @return
     */
    JxfpxxVo queryRzxxFromSzdp(@Param("nsrsbh") String nsrsbh, @Param("fphm") String fphm);

    /**
     * 查询电子底账库认证信息
     * @param nsrsbh
     * @param fpdm
     * @param fphm
     * @return
     */
    JxfpxxVo queryRzxxFromDzdz(@Param("nsrsbh") String nsrsbh, @Param("fpdm") String fpdm, @Param("fphm") String fphm);

    /**
     * 查询电子底账库发票信息
     * @param nsrsbh
     * @param fpdm
     * @param fphm
     * @return
     */
    JxfpxxVo queryJxfpxx4Dzdz(@Param("nsrsbh") String nsrsbh, @Param("fpdm") String fpdm, @Param("fphm") String fphm);

    /**
     * 查询长期未申报概要信息
     * @param djxh
     * @param queryDate
     * @return
     */
    CqwsbSumaryInfo queryCqwsbSumary(@Param("djxh") String djxh, @Param("queryDate") String queryDate);

    /**
     * 查询行政区划代码
     * @return
     */
    List<DmXzqhModel> selectDmXzqhModels();

    /**
     * 查询海关行政区划代码
     * @return
     */
    List<HgcodeXzqhModel> selectHgcodeXzqhModels();

    /**
     * 查询国家标准代码
     * @return
     */
    List<DmGbcodeModel> selectGbcodeXzqhModels();

    /**
     * 插入物流信息链路管理表
     * @param params
     */
    void insertBgdwl(Map<String, Object> params);

    String selectXzqhHydDm(@Param("hghydDm") String hzdwdqDm);

    /**
     * 获取风险等级信息
     * @param swjgdm
     * @param ysfsDm
     * @param spdlDm
     * @param qycodeHyd
     * @param qycodeHg
     * @param qycodeMdg
     * @return
     */
    Map<String, String> getRiskInfo(@Param("swjgdm") String swjgdm, @Param("ysfsDm") String ysfsDm, @Param("spdlDm") String spdlDm,
                                    @Param("qycodeHyd") String qycodeHyd, @Param("qycodeHg") String qycodeHg, @Param("qycodeMdg") String qycodeMdg);

    /**
     * 更新物流信息（企业端报送的物流信息覆盖更新）
     * @param wlxxVO 物流信息VO
     * @return 影响行数
     */
    int updateWlxx(WlxxVO wlxxVO);

    /**
     * 插入物流信息历史表
     * @param wlxxVO 物流信息VO
     */
    void insertWlxxHistory(WlxxVO wlxxVO);
}
