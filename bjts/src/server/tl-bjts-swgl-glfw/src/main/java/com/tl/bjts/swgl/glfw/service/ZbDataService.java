package com.tl.bjts.swgl.glfw.service;

import com.tl.bjts.swgl.glfw.model.dto.zbdata.ZbDataDTO;
import com.tl.bjts.swgl.glfw.model.dto.zbdata.ZbDataResultListDTO;
import com.tl.bjts.swgl.glfw.model.vo.zbdata.*;
import com.tl.bjts.swgl.glfw.model.vo.zbdata.ZbDataCkkaVo;
import com.tl.bjts.swgl.glfw.model.vo.zbdata.ZbDataResultListVO;
import com.tl.bjts.swgl.glfw.model.vo.zbdata.ZbDataTsspVo;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author: whg
 * @date: 2022/7/25
 * @description 税务机关自定义：出口企业指标统计结果查询
 */
public interface ZbDataService {

    List<ZbDataResultListVO> getResultList(ZbDataResultListDTO dto);

    List<ZbDataVO> getQyxx(ZbDataDTO dto);

    List<ZbDataZbxxVO> getZbxx(ZbDataResultListDTO dto);

    List<ZbDataVO> getZbu4year(ZbDataDTO dto);

    List<ZbDataCkgbVO> getCkgb(ZbDataResultListDTO dto);

    List<ZbDataCkspVO> getCksp(ZbDataResultListDTO dto);

    List<ZbDataCkkaVo> getCkkaResultList(ZbDataResultListDTO dto);

    BigDecimal queryDjxhByBgqid(BigDecimal bgqid);

    List<ZbDataTsspVo> getTsspResultList(ZbDataResultListDTO dto);

    List<ZbDataTsghVO> getTsghResultList(ZbDataResultListDTO dto);

    List<ZbDataDzspVO> getDzspResultList(ZbDataResultListDTO dto);

    List<ZbDataDzxfVO> getDzxfResultList(ZbDataResultListDTO dto);

    List<ZbDataDzgfVO> getDzgfResultList(ZbDataResultListDTO dto);
}
