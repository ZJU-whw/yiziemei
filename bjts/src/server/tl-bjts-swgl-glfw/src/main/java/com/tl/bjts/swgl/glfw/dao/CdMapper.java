package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.dto.cdgl.CddzfxglCxDTO;
import com.tl.bjts.swgl.glfw.model.dto.cdgl.CdsqzhcxDTO;
import com.tl.bjts.swgl.glfw.model.dto.cdgl.CdsqzhcxThirdDTO;
import com.tl.bjts.swgl.glfw.model.vo.cdgl.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * Created by THINK on 2020/1/16.
 */
@Repository
public interface CdMapper {

    List<CdsqzhcxVO> queryCdsqzhcx(CdsqzhcxDTO dto);

    List<CdsqPzmxVO> queryCdsqPzmx(String lcslid);

    CdsqSbxxVO queryCdsqSbxx(String lcslid);

    List<CdsqzhcxThirdVO> queryCdsqzhcxThird(CdsqzhcxThirdDTO dto);
    // 撤单单证放行查询 一级
    List<CddzfxglCxFirstVO> queryCddzfxglCxFirst(CddzfxglCxDTO dto);

    CddzfxglCxSecondVO queryCddzfxglCxSecond(CddzfxglCxDTO dto);

    //锁定数据
    void lockdata(Map paramMap);

    //获取锁定的数据
    List<Map<String,Object>> selectLockedList(Map paramMap);

    /**
     * 根据lcslid和数据来源删除撤单明细表数据
     * @param lcslid
     * @param sjly
     * @return
     */
    int deleteSbCancelDzmxByLcslid(@Param("lcslid") String lcslid,@Param("sjly") String sjly);
}
