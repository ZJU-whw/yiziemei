package com.tl.bjts.swgl.glfw.service;

import com.tl.bjts.swgl.glfw.model.dto.LcslidDTO;
import com.tl.bjts.swgl.glfw.model.dto.cdgl.CddzfxglCxDTO;
import com.tl.bjts.swgl.glfw.model.dto.cdgl.CdsqSzfxDTO;
import com.tl.bjts.swgl.glfw.model.dto.cdgl.CdsqzhcxDTO;
import com.tl.bjts.swgl.glfw.model.dto.cdgl.CdsqzhcxThirdDTO;
import com.tl.bjts.swgl.glfw.model.vo.cdgl.*;

import java.util.List;
import java.util.Map;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-16
 * 描述：
 */
public interface CdService {

    // 撤单申请综合查询 一级输出
    List<CdsqzhcxVO> queryCdsqzhcx(CdsqzhcxDTO dto);
    // 撤单申请综合查询 二级输出
    CdsqzhcxSecondVO queryCdsqzhcxSecond(LcslidDTO dto);
    // 撤单申请综合查询 设置放下
    void cdsqzhcxSzfx(CdsqSzfxDTO dto);
    // 撤单申请综合查询

    List<CdsqzhcxThirdVO> queryCdsqzhcxThird(CdsqzhcxThirdDTO dto);
    // 撤单单证放行查询 一级
    List<CddzfxglCxFirstVO> queryCddzfxglCxFirst(CddzfxglCxDTO dto);
    // 撤单申请综合查询 二级输出
    CddzfxglCxSecondVO queryCddzfxglCxSecond(CddzfxglCxDTO dto);

    /**
     * 生成撤单明细表和放行表
     * @param list
     */
    boolean generateDzmxFxb(List<Map<String,Object>> list);
}
