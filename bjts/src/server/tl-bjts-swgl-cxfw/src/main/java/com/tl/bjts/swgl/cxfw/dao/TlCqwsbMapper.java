package com.tl.bjts.swgl.cxfw.dao;


import com.tl.bjts.swgl.cxfw.model.domain.RcglCqwsbDataModel;
import com.tl.bjts.swgl.cxfw.model.domain.SysDict;
import com.tl.bjts.swgl.cxfw.model.dto.cqwsb.CqWsbDTO;
import com.tl.bjts.swgl.cxfw.model.dto.cqwsb.FjUpdateDTO;
import com.tl.bjts.swgl.cxfw.model.vo.cqwsb.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;


@Repository
public interface TlCqwsbMapper {
    List<YzqcItemVo> selectYzqclList(CqWsbDTO dto);

    List<RcglCqwsbDataModel> selectCqwsbDataList(CqWsbDTO dto);

    List<ShmxTjVo> selectShmxTjBySwjg(CqWsbDTO dto);

    List<ShmxTjVo> selectShmxTjByNsrqy(CqWsbDTO dto);

    ZdshConditionVo selectCkbgdConsData(@Param("djxh") BigDecimal djxh, @Param("ckbgdh") String ckbgdh);

    ZdshConditionVo selectDlzmConsData(@Param("djxh") BigDecimal djxh, @Param("ckbgdh") String ckbgdh);

    String selectDlzm(@Param("djxh") BigDecimal djxh, @Param("ckbgdh") String ckbgdh);

    String selectTyCktszmbh(@Param("djxh") BigDecimal djxh, @Param("ckbgdh") String ckbgdh);

    List<DocQueryVO> selectFjDocList(CqWsbDTO dto);

    void updateFjLockStatus(FjUpdateDTO dto);

    void updateRcglDataByPrimaryKey(@Param("model") RcglCqwsbDataModel cqwsbDataModel, @Param("ckbgdh") String ckbgdh, @Param("djxh") BigDecimal djxh, @Param("zmtbz") String zmtbz);

    void updateQyqyrqNull(@Param("djxh") BigDecimal djxh, @Param("ckbgdh") String ckbgdh);

    BsyzmsVo selectCkbgdBsytmsData(@Param("djxh") BigDecimal djxh, @Param("ckbgdh") String ckbgdh);

    BsyzmsVo selectDlzmBsytmsData(@Param("djxh") BigDecimal djxh, @Param("dlzmh") String dlzmh);

    List<CkfpxxVo> selectZsCkfpByFphm(@Param("nsrsbh") String nsrsbh, @Param("fphms") List<String> fphms);

    List<CkfpxxVo> selectZsCkfpByFwfphm(@Param("nsrsbh") String nsrsbh,@Param("fpdm") String fpdm, @Param("fphm") String fphm);

    List<CkfpxxVo> selectMsCkfpByFphm(@Param("nsrsbh") String nsrsbh, @Param("fphms") List<String> fphms);

    List<CkfpxxVo> selectMsCkfpByFwfphm(@Param("nsrsbh") String nsrsbh, @Param("fpdm") String fpdm, @Param("fphm") String fphm);

    List<RcglCqwsbDataModel> selectCkbgdByFphmAndQyqrzt(@Param("djxh") BigDecimal djxh,@Param("qyqrzt") String qyqrzt,@Param("fphms") List<String> fphms);

    WkpSbfbxxVo selectZsSbfbxx(@Param("djxh") BigDecimal djxh, @Param("ssqtodate") Date ssqtodate);

    WkpSbfbxxVo selectMsSbfbxx(@Param("djxh") BigDecimal djxh, @Param("ssqtodate") Date ssqtodate);

    BgdxxVo selectWpxsBgdDataByssq(@Param("djxh") BigDecimal djxh, @Param("zmsSbssq") String zmsSbssq, @Param("qyqrzt") String qyqrzt);

    BgdxxVo selectCkbgdByJxzcssq(@Param("djxh") BigDecimal djxh, @Param("msJxzcssq") String msJxzcssq);

    List<JhpzxxVo> selectJhpzxxByFphm(@Param("nsrsbh") String nsrsbh, @Param("fphms") List<String> fphms);

    List<JhpzMxxxVo> selectJhpzMxxxByFphm(@Param("fphm") String fphm);

    List<JhpzMxxxVo> selectJhpzMxxxByFwFphm(@Param("fpdm") String fpdm,@Param("fphm") String fphm,@Param("tableName") String tableName);

    Nssbfb2xxVo selectNssbfb2BySsq(@Param("djxh") BigDecimal djxh, @Param("ssqtodate") Date ssqtodate);

    JhpzxxVo queryJxfpxxFromSzdp(@Param("nsrsbh") String nsrsbh, @Param("ckpzhm") String ckpzhm);

    JhpzxxVo queryRzxxFromSzdp(@Param("nsrsbh") String nsrsbh, @Param("fphm") String fphm);

    JhpzxxVo queryRzxxFromDzdz(@Param("nsrsbh") String nsrsbh, @Param("fpdm") String fpdm, @Param("fphm") String fphm);

    JhpzxxVo queryJxfpxx4Dzdz(@Param("nsrsbh") String nsrsbh, @Param("fpdm") String fpdm, @Param("fphm") String fphm);

    ZssbbxxVO queryZsssbssqData(@Param("djxh") BigDecimal djxh, @Param("rqq") Date rqq, @Param("rqz") Date rqz);

    List<Map> selectBsyckTjBySwjg(CqWsbDTO dto);

    List<Map> selectBsyckTjMx(CqWsbDTO dto);

    int lockCqwsbDataList(@Param("tqbz") String tqbz, @Param("flag") String flag);

    int lockCqwsbDataByDjxhCkbgdh(@Param("tqbz") String tqbz, @Param("djxh") BigDecimal djxh, @Param("ckbgdh") String ckbgdh);

    List<SysDict> selectJsydList();

    /**
     * 锁定长期未申报附件
     * @param ckbgdh
     * @param nsrsbh
     * @param lockFlag
     */
    void lockDocFileByZmbh(@Param("ckbgdh") String ckbgdh, @Param("nsrsbh") String nsrsbh, @Param("lockFlag") String lockFlag);


    /**
     * 查询任务锁定数据
     * @param tqsj
     * @param qxdm
     * @return
     */
    List<RcglCqwsbDataModel> selectLockCqwsbDataList(@Param("tqsj") String tqsj, @Param("qxdm") String qxdm);

    /**
     * 锁定任务数据
     * @param dataModels
     * @param tqbz
     * @param tqsj
     */
    void lockCqwsbDataListByTqsj(@Param("dataModels") List<RcglCqwsbDataModel> dataModels, @Param("tqbz") String tqbz, @Param("tqsj") Date tqsj);

    /**
     * 查询数量
     * @param dto
     * @return
     */
    int selectCountCqwsbDataList(CqWsbDTO dto);

    int selectCountShmxTjByNsrqy(CqWsbDTO dto);

    /**
     * 查询hx_ckts.ckts_wbsj_hg_bgd203中存在数量
     * @param djxh
     * @param ckbgdh
     * @return
     */
    int selectCountCktsWbsjHgBgd203(@Param("djxh") BigDecimal djxh, @Param("ckbgdh") String ckbgdh);
}
