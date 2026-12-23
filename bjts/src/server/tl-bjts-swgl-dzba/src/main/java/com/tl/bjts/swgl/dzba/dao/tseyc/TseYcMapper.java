package com.tl.bjts.swgl.dzba.dao.tseyc;

import com.tl.bjts.swgl.dzba.model.dto.tseyc.SaveTseYcDTO;
import com.tl.bjts.swgl.dzba.model.vo.tseyc.TseYcQyInfoVO;
import com.tl.bjts.swgl.dzba.model.vo.tseyc.TseycSbTseAndMdeOfScVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2024/5/10 10:38
 * @description：
 */
@Repository
public interface TseYcMapper {

    /**
     * 查询退税额预测主键ID
     * @param dto
     * @return
     */
    Long queryTseYcId(SaveTseYcDTO dto);

    /**
     * 插入退税额预测信息
     * @param dto
     */
    void insertTseYc(SaveTseYcDTO dto);

    /**
     * 更新退税额预测信息
     * @param dto
     */
    void updateTseYc(SaveTseYcDTO dto);

    /**
     * 查询企业信息
     * @param nsrdzdah
     * @return
     */
    TseYcQyInfoVO queryQyInfo(@Param("nsrdzdah") Long nsrdzdah);

    /**
     * 统计生产企业申报退税额
     * @param djxh
     * @param firstDay
     * @param lastDay
     * @return
     */
    TseycSbTseAndMdeOfScVO queryQySbSc(@Param("djxh") String djxh,
                                       @Param("firstDay") String firstDay,
                                       @Param("lastDay") String lastDay);

    /**
     * 统计外贸企业申报退税额
     * @param djxh
     * @param firstDay
     * @param lastDay
     * @return
     */
    BigDecimal queryQySbWm(@Param("djxh") String djxh,
                           @Param("firstDay") String firstDay,
                           @Param("lastDay") String lastDay);
}
