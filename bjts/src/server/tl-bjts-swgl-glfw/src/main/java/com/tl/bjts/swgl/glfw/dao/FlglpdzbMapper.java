package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.domain.flglpdzb.FgFlglpdzbDtbhtx;
import com.tl.bjts.swgl.glfw.model.domain.flglpdzb.FgFlglpdzbJcxxtj;
import com.tl.bjts.swgl.glfw.model.dto.flglpdzb.FlglpdzbDTO;
import com.tl.bjts.swgl.glfw.model.dto.xtrz.XtczrzDTO;
import com.tl.bjts.swgl.glfw.model.dto.xtrz.XttbrzDTO;
import com.tl.bjts.swgl.glfw.model.vo.flglpdzb.FlglpdzbDtbhtxVO;
import com.tl.bjts.swgl.glfw.model.vo.flglpdzb.FlglpdzbJcxxtjVO;
import com.tl.bjts.swgl.glfw.model.vo.xtrz.XtczrzVO;
import com.tl.bjts.swgl.glfw.model.vo.xtrz.XttbrzVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * 说明：分类管理评定指标
 * 作者：李坤
 * 时间：2/11/20
 */
@Repository
public interface FlglpdzbMapper {
    /**
     * 分类管理评定指标-基础信息统计查询
     * @param dto
     * @return
     */
    List<FlglpdzbJcxxtjVO> queryJcxxtj(FlglpdzbDTO dto);

    /**
     * 分类管理评定指标-基础信息统计查询(记录数)
     * @param dto
     * @return
     */
    Long queryJcxxtj_Stat(FlglpdzbDTO dto);

    /**
     * 分类管理评定指标-动态变化提醒查询
     * @param dto
     * @return
     */
    List<FlglpdzbDtbhtxVO> queryDtbhtx(FlglpdzbDTO dto);

    /**
     * 分类管理评定指标-动态变化提醒查询（记录数）
     * @param dto
     * @return
     */
    Long queryDtbhtx_Stat(FlglpdzbDTO dto);


    //以下为定时任务（月末）的信息

    /**
     * 查询所有备案的企业
     * 从tl_tssh用户下GLXT_BB_SHXT_DJXX表获取数据
     * 支持传入税务机关代码
     * @return
     */
    List<Map> queryAllEnterprise(@Param("swjgdm") String swjgdm);

    /**
     * 新增基础信息统计表记录
     * @param object
     * @return
     */
    int insertJcxxtj(FgFlglpdzbJcxxtj object);

    /**
     * 更新基础信息统计表记录
     * @param object
     * @return
     */
    int updateJcxxtj(FgFlglpdzbJcxxtj object);

    /**
     * 根据nsrsbh+ssny查找
     * @return
     */
    FlglpdzbJcxxtjVO queryByNsrsbhSsny(@Param("nsrsbh") String appFormSchema, @Param("ssny") String ssny);


    /**
     * 新增动态变化提醒表记录
     * @param object
     * @return
     */
    int insertDtbhtx(FgFlglpdzbDtbhtx object);

    /**
     * 更新动态变化提醒表记录
     * @param object
     * @return
     */
    int updateDtbhtx(FgFlglpdzbDtbhtx object);

    /**
     * 根据登记序号查询四类出口企业的法定代表人新成立的出口企业
     * @param cpcode
     * @return
     */
    String getSlqyfrNew(String cpcode);

}
