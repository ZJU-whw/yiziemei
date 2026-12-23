package com.tl.bjts.swgl.glfw.service;

import com.tl.bjts.swgl.glfw.model.dto.FnxxcxDTO;
import com.tl.bjts.swgl.glfw.model.dto.cktsfn.FndzClDTO;
import com.tl.bjts.swgl.glfw.model.vo.CktsfndzCxVO;
import com.tl.bjts.swgl.glfw.model.vo.Fnxxcx4ckVO;
import com.tl.bjts.swgl.glfw.model.vo.Fnxxcx4zgCxVO;

import java.util.List;
import java.util.Map;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-14
 * 描述：
 */
public interface CktsfnService {
    // 出口退税返纳对账查询
    List<CktsfndzCxVO> queryFnDz(FnxxcxDTO fnxxcxDTO);
    // 出口退税返纳对账查询(记录数)
    Long queryFnDzCount(FnxxcxDTO fnxxcxDTO);
    // 出口退税返纳对账(合计)
    Map queryFnDzSum(FnxxcxDTO fnxxcxDTO);
    // 出口退税返征管查询
    List<Fnxxcx4zgCxVO> queryFnxxcx4zg(FnxxcxDTO fnxxcxDTO);
    // 出口退税返征管查询(合计)
    Map queryFnxxcx4zgSum(FnxxcxDTO fnxxcxDTO);
    // 出口退税返征管查询(记录数)
    Long queryFnxxcx4zgCount(FnxxcxDTO fnxxcxDTO);
    // 出口退税返征管查询
    List<Fnxxcx4ckVO> queryFnxxcx4ck(FnxxcxDTO fnxxcxDTO);
    // 出口退税返征管查询(合计)
    Map queryFnxxcx4ckSum(FnxxcxDTO fnxxcxDTO);
    Long queryFnxxcx4ckCount(FnxxcxDTO fnxxcxDTO);
    // 出口退税返纳对账
    void cktsfndzDz();
    // 出口退税返纳对账-处理标志
    void cktsfndzClbz(FndzClDTO dto);
    // 出口退税返纳征管同步
    void fnxxcx4zgsync();
    // 出口退税返纳审核系统同步
    void fnxxcx4cksync();
}
