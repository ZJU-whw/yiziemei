package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.domain.DcbNsrYsbqcProfile;
import com.tl.bjts.swgl.glfw.model.dto.tseyc.*;
import com.tl.bjts.swgl.glfw.model.vo.tseyc.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Author whg
 * @create 2024/5/10 17:05
 * @description：
 */
@Repository
public interface TseYcMapper {

    /**
     * 查询退税额预测不符接单日志
     * @param dto
     * @return
     */
    List<TseYcQueryLogVO> queryLog(TseYcQueryLogDTO dto);

    /**
     * 退税预测企业报送状态查询
     * @param dto
     * @return
     */
    List<TseYcQyBsztQueryVO> qyBsztQuery(TseYcQyBsztQueryDTO dto);

    /**
     * 退税预测企业报送结果查询
     * @param dto
     * @return
     */
    List<TseYcQyBsjgQueryVO> qyBsjgQuery(TseYcQyBsjgQueryDTO dto);

    /**
     * 退税预测企业报送结果统计
     * @param dto
     * @return
     */
    TseYcQyBsjgQueryVO qyBsjgStat(TseYcQyBsjgQueryDTO dto);

    /**
     * 查询需要进行单户统计的企业信息
     * @param dto
     * @return
     */
    List<TseYcQyQueryVO> queryStatQy(TseYcQyBsjgExecuteDTO dto);

    /**
     * 查询生产企业统计退税额与免抵额
     * @param djxh
     * @param firstDay
     * @param lastDay
     * @return
     */
    TseYcQyTjVO queryQyTjSc(@Param("djxh") String djxh,
                            @Param("firstDay") String firstDay,
                            @Param("lastDay") String lastDay);

    /**
     * 查询外贸企业统计退税额
     * @param djxh
     * @param firstDay
     * @param lastDay
     * @return
     */
    TseYcQyTjVO queryQyTjWm(@Param("djxh") String djxh,
                            @Param("firstDay") String firstDay,
                            @Param("lastDay") String lastDay);

    /**
     * 查询退税额预测信息
     * @param dto
     */
    void insertTseYc(TseYcQyTjDTO dto);

    /**
     * 保存退税额预测信息
     * @param dto
     */
    void updateTseYc(TseYcQyTjDTO dto);

    /**
     * 查询重点企业
     * @param dto TseYcZdqyPageDTO
     * @return List<TseYcZdqyVO>
     */
    List<TseYcZdqyVO> queryZdqy(TseYcZdqyPageDTO dto);

    /**
     * 从档案表查询重点企业信息
     */
    TseYcZdqyVO queryQyFromDab(@Param("nsrdzdah") BigDecimal nsrdzdah, @Param("nsrmc") String nsrmc);

    /**
     * 查询重点企业，通过纳税人电子档案号
     */
    DcbNsrYsbqcProfile queryZdqyByNsrdzdah(@Param("nsrdzdah")  BigDecimal nsrdzdah);

    /**
     * 新增重点企业
     */
    void insertZdqy(@Param("nsrdzdah") BigDecimal nsrdzdah,@Param("tsjsfsDm")  String tsjsfsDm);

    /**
     * 修改重点企业
     */
    void updateZdqy(TseYcZdqyUpdateDTO dto);

    /**
     * 删除重点企业
     */
    void deleteZdqy(@Param("nsrdzdah") BigDecimal nsrdzdah);

    /**
     * 批量查询档案表
     * @param nsrsbhList 纳税人识别号
     */
    List<TseYcZdqyVO> queryDabQy(@Param("nsrsbhList") List<String> nsrsbhList);

    /**
     * 查询重点企业，通过纳税人电子档案号
     */
    List<DcbNsrYsbqcProfile> queryZdqyByNsrdzdahList(@Param("nsrdzdahList")  List<BigDecimal> nsrdzdahList);

    /**
     * 批量插入重点企业
     */
    void batchInsertZdqy(@Param("dataList") List<TseYcZdqyVO> zdqyVOList);

    /**
     *档案表企业模糊查询
     */
    List<TseYcZdqyVO> queryQy(TseYcQyQueryDTO dto);

    /**
     * 通过纳税人识别号查询纳税人电子档案号
     * @param nsrsbh 纳税人识别号
     * @return 纳税人电子档案号
     */
    BigDecimal queryNsrdzdahByNsrsbh(@Param("nsrsbh") String nsrsbh);

    /**
     * 删除税务机关下所有重点企业
     * @param swjgDm
     * @param nsrsbhList
     */
    void deleteZdqyBySwjgdm(@Param("swjgDm") String swjgDm, @Param("nsrsbhList") List<String> nsrsbhList);
}
