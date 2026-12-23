package com.tl.bjts.swgl.cxfw.dao;

import com.tl.bjts.swgl.cxfw.model.domain.FxglDataFxydjgModel;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.FieldInfo;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.TableInfo;
import com.tl.bjts.swgl.cxfw.model.dto.fxgl.FxglQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.fxgl.FxgysQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.fxgl.FxspQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.fxgl.HdQueryyDTO;
import com.tl.bjts.swgl.cxfw.model.vo.collect.CollectChDFxydQyInfo;
import com.tl.bjts.swgl.cxfw.model.vo.collect.CollectChDFxydSwInfo;
import com.tl.bjts.swgl.cxfw.model.vo.fxgl.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;


@Repository
public interface TlFxglMapper {

    List<FxglDataFxydjgModel> selectFxydList(FxglQueryDTO dto);

    List selectFxspList4Other(@Param("dto") FxspQueryDTO dto, @Param("swjgDm") String swjgDm, @Param("qxdm") String qxdm, @Param("topQxdm") String topQxdm);

    List selectFxgysList4Other(@Param("dto") FxgysQueryDTO dto, @Param("swjgDm") String swjgDm, @Param("qxdm") String qxdm, @Param("topQxdm") String topQxdm);

    List<FxtjVo> selectFxjtGroupSwjg(@Param("dto") FxglQueryDTO dto);

    List<FxtjVo> selectFxjtGroupSwjg4Tsgz(@Param("dto") FxglQueryDTO dto);

    List<FxtjVo> selectFxjtGroupNsr(@Param("swjgdm") String swjgdm, @Param("dto") FxglQueryDTO dto);

    List selectCkyzshwList(FxglQueryDTO dto);

    List<HdtjVo> selectHdtjGroupSwjg(@Param("querySwjgQxdm") String querySwjgQxdm, @Param("dto") HdQueryyDTO dto);

    List<HdtjVo> selectHdtjGroupNsr(@Param("querySwjgQxdm") String querySwjgQxdm, @Param("dto") HdQueryyDTO dto);

    List<SdhctjVo> selectSdhctjGroupSwjg(@Param("querySwjgQxdm") String querySwjgQxdm, @Param("dto") FxglQueryDTO dto);

    List<SdhctjVo> selectSdhctjGroupNsr(@Param("querySwjgQxdm") String querySwjgQxdm, @Param("dto") FxglQueryDTO dto);

    List<HdtjMxVo> selectHdtjMx(@Param("querySwjgQxdm") String querySwjgQxdm, @Param("dto") HdQueryyDTO dto);

    List<SdhctjMxVo> selectSdhctjMx(@Param("querySwjgQxdm") String querySwjgQxdm, @Param("dto") FxglQueryDTO dto);

    List<JclatjVo> selectJclatjGroupSwjg(@Param("querySwjgQxdm") String querySwjgQxdm, @Param("dto") FxglQueryDTO dto);

    List<JclatjVo> selectJclatjGroupNsr(@Param("querySwjgQxdm") String querySwjgQxdm, @Param("dto") FxglQueryDTO dto);

    List<JclatjMxVo> selectJclatjMx(@Param("querySwjgQxdm") String querySwjgQxdm, @Param("dto") FxglQueryDTO dto);

    BigDecimal selectDjxhByNsrsbh(@Param("shxyno") String shxyno);

    List<Map<String,String>> selectFxlyList(@Param("dtype") String dtype);

    List<FxysNsrVo> selectNsrByShxyno(@Param("shxyno") String shxyno);

    BigDecimal selectBjseByQxdm(@Param("qxdm") String qxdm, @Param("dataDate") Date dataDate);

    BigDecimal selectBjseByDjxh(@Param("djxh") String djxh, @Param("dataDate") Date dataDate);

    FxydDataVo selectFxydData(@Param("swjgDm") String swjgDm, @Param("dataDate") Date lastDay);

    List<CollectChDFxydQyInfo> selectFxydData4Qy(@Param("swjgDm") String swjgDm, @Param("dataDate") Date dataDate);

    List<CollectChDFxydSwInfo> selectFxydData4Sw(@Param("swjgDm") String swjgDm, @Param("dataDate") Date dataDate);

    FxglDataFxydjgModel selectFxydSum(FxglQueryDTO dto);

    List<FxtjVo> selectZxrcjgGroupSwjg(@Param("dto") FxglQueryDTO dto);

    List<FxtjVo> selectJkmGroupSwjg(@Param("dto") FxglQueryDTO dto);

    List<FxtjVo> selectFxjtGroupNsr4Tsgz(@Param("swjgdm") String swjgdm, @Param("dto") FxglQueryDTO dto);

    List<FxtjVo> selectZxrcjgGroupNsr(@Param("swjgdm") String swjgdm, @Param("dto") FxglQueryDTO dto);

    List<FxtjVo> selectJkmGroupNsr(@Param("swjgdm") String swjgdm, @Param("dto") FxglQueryDTO dto);

    List<Map> selectsdhctjHcyysmDics();

    List<String> selectRecordInterfacePushNsrsbh();

    List<String> selectDeclareInterfacePushNsrsbh();

    List<Map<String, Object>> selectDataWithCodeTranslate(@Param("finalSql") String finalSql);
}
