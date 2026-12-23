package com.tl.bjts.swgl.dzba.dao.jsxt;

import com.tl.bjts.swgl.dzba.model.dto.api.SjtsRequestDTO;
import com.tl.bjts.swgl.dzba.model.dto.rcgl.FjsbQueryDTO;
import com.tl.bjts.swgl.dzba.model.vo.api.SjtsVO;
import com.tl.bjts.swgl.dzba.model.vo.api.XhjgRequestVO;
import com.tl.bjts.swgl.dzba.model.vo.dzba.FjsbTaskVo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @author : likun
 * @description : 从金三数据库获取数据
 * @date : 2024/6/16 17:18
 */
@Repository
public interface JsxtAccessMapper {
    /**
     * 从金三获取税务机关信息
     * @param nsrsbh 税号
     * @return  税务机关信息
     */
    Map getSwjginfo(@Param("nsrsbh") String nsrsbh);

    /**
     * 从金三数据库中获取实际退税数据
     * @param requestDto 登记序号
     * @return 企业开业信息(开业时间、经营起止日期)
     */
    List<SjtsVO> querySjtsFormJs(SjtsRequestDTO requestDto);

    /**
     * 从金三数据库中获取下户结果数据
     * @param djxh 登记序号
     * @return 下户结果
     */
    XhjgRequestVO queryXhjgFormJs(@Param("djxh") String djxh);

    /**
     * 当前企业已正式申报且被金三受理的出口退税流程信息
     * @param fjsbQueryDTO
     * @return
     */
    List<FjsbTaskVo> queryFjsbQueryTask(FjsbQueryDTO fjsbQueryDTO);
}
