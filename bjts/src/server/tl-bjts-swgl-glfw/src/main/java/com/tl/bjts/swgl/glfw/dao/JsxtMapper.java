package com.tl.bjts.swgl.glfw.dao;


import com.tl.bjts.swgl.glfw.model.domain.FgCktsfnHxzg;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;


@Repository
public interface JsxtMapper {


    List<FgCktsfnHxzg> queryFnxxFromJS();

    /**
     * 根据纳税人识别号查询登记序号
     * @param nsrsbh 纳税人识别号
     * @return
     */
    String selectDjxhByNsrsbh(String nsrsbh);

    /**
     * 据根据djxh查询企业状态
     * @param djxh
     * @return
     */
    String getJsxtQyztByDjxh(String djxh);

    /**
     * 根据登记序号查询上年度期末净资产
     * @param djxh 登记序号
     * @return
     */
    BigDecimal getSndQmjzcByDjxh(String djxh);

    /**
     * 根据登记序号查询税务登记日期
     * @param djxh
     * @return
     */
    Date getSwdjrqByDjxh(String djxh);

    /**
     * 根据登记序号查询近3年稽查案件情况
     * @param djxh
     * @return
     */
    List<Map> getJcajByDjxh(String djxh);

    /**
     * 退税指标测算-上个征期增值税报表的期末留抵税额
     * @param paramMap
     * @return
     */
    BigDecimal getSqldse4Tszbcs(Map paramMap);

}
