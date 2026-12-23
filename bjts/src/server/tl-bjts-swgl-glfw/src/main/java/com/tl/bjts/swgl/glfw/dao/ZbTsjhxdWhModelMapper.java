package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.domain.ZbTsjhxdWhModel;
import com.tl.bjts.swgl.glfw.model.dto.plan.ZbPlanDTO;
import com.tl.bjts.swgl.glfw.model.vo.plan.FfjgSelVO;
import com.tl.bjts.swgl.glfw.model.vo.plan.SjzbJgHzVo;
import com.tl.bjts.swgl.glfw.model.vo.plan.ZbTsjhxdVo;
import com.tl.bjts.swgl.glfw.utils.TlTKMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
@Repository
public interface ZbTsjhxdWhModelMapper extends TlTKMapper<ZbTsjhxdWhModel> {

    List<ZbTsjhxdVo> getZbxdWhlist(ZbPlanDTO dto);

    List<String> selectZbdmList(@Param("whqx") String whqx);

    ZbTsjhxdWhModel selectMaxpcByCurMonth(@Param("tszbYn") String tszbYn,@Param("whqx") String whqx);

    int countSxbz(@Param("tszbYn") String tszbYn, @Param("tszbPc") String tszbPc, @Param("zbjgDm") String zbjgDm, @Param("whqx") String whqx);

    List<SjzbJgHzVo> getSubDatas(@Param("mm") String mm, @Param("pc") String pc, @Param("qxdm") String qxdm);

    List<SjzbJgHzVo> getHzDataList(@Param("mm") String mm, @Param("pc") String pc, @Param("qxdm") String qxdm);

    List<String> getJhynListByQxdm(@Param("zbjgDm") String zbjgDm, @Param("whqx") String whqx);

    List<String> getJhPcListByQxdm(@Param("zbjgDm") String zbjgDm,@Param("whqx") String qxdm, @Param("jhny") String jhny);

    /**
     * 获取发放机关的下拉框数据
     * @param whqx 维护权限
     * @return
     */
    List<FfjgSelVO> getFfjgSelect(@Param("whqx") String whqx);

    /**
     * 根据退税年月和指标机关代码获取可分配指标余额
     * @param tszbYn 退税年月
     * @param zbjgDm 指标机关代码
     * @return
     */
    BigDecimal getByjhye(@Param("tszbYn") String tszbYn,@Param("zbjgDm") String zbjgDm);

    /**
     * 当前年月，本用户创建的批次是否有未生效记录
     * @param tszbYn 退税年月
     * @param whqx 维护权限
     * @return
     */
    String getMaxPc4CurYnWsx(@Param("tszbYn") String tszbYn,@Param("whqx") String whqx);

    /**
     * 省局用户，要保证（lx=2）汇总类指标机关代码的金额，需等于下级机关代码的金额合计
     * @param tszbYn 计划年月
     * @param tszbPc 批次
     * @param zbjgDm 指标机关代码
     * @return
     */
    Map checkShengju4Xd(@Param("tszbYn") String tszbYn, @Param("tszbPc") String tszbPc,@Param("zbjgDm") String zbjgDm);

    /**
     *  市局用户，总分配金额不能超过出库指标的余额（即：各辖区分配金额合计，应小于等于出库机关指标余额)
     * @param whqx 维护权限
     * @param tszbYn 计划年月
     * @param tszbPc 批次
     * @param zbjgDm 指标机关代码
     * @return
     */
    Map checkShiju4Xd(@Param("whqx") String whqx,@Param("tszbYn") String tszbYn, @Param("tszbPc") String tszbPc, @Param("zbjgDm") String zbjgDm);

    /**
     *  2）冲红金额不能超过辖区指标的当前余额。即：当某辖区机关的分配金额为负数时，表示归还指标给出库机关，其绝对值应小于该辖区机关的指标余额
     * @param whqx 维护权限
     * @param tszbYn 计划年月
     * @param tszbPc 批次
     * @param zbjgDm 指标机关代码
     * @return
     */
    Map checkShiju4XdCj(@Param("whqx") String whqx,@Param("tszbYn") String tszbYn, @Param("tszbPc") String tszbPc, @Param("zbjgDm") String zbjgDm);

    /**
     * 调用函数FUNC_ZB_TSJHZX_HZB_INIT，生成zb_tsjhzx_hzb数据
     * @param paramMap
     */
    void callFunctionForZbTsjhzxHzb(Map paramMap);
}