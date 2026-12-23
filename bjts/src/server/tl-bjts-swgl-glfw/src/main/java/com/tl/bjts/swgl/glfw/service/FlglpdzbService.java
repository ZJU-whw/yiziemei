package com.tl.bjts.swgl.glfw.service;

import com.tl.bjts.swgl.glfw.model.dto.flglpdzb.FlglpdzbDTO;
import com.tl.bjts.swgl.glfw.model.dto.xtrz.XtczrzDTO;
import com.tl.bjts.swgl.glfw.model.vo.flglpdzb.FlglpdzbDtbhtxVO;
import com.tl.bjts.swgl.glfw.model.vo.flglpdzb.FlglpdzbJcxxtjVO;
import com.tl.bjts.swgl.glfw.model.vo.xtrz.XtczrzVO;

import java.util.List;

/**
 * 说明：分类管理评定指标接口
 * 作者：李坤
 * 时间：2/11/20
 */
public interface FlglpdzbService {
    /**
     * 基础信息统计查询
     * @param dto
     * @return
     */
    List<FlglpdzbJcxxtjVO> queryJcxxtj(FlglpdzbDTO dto);

    /**
     * 基础信息统计查询（记录数）
     * @param dto
     * @return
     */
    Long queryJcxxtjCount(FlglpdzbDTO dto);

    /**
     * 动态变化提醒
     * @param dto
     * @return
     */
    List<FlglpdzbDtbhtxVO> queryDtbhtx(FlglpdzbDTO dto);

    /**
     * 动态变化提醒（记录数）
     * @param dto
     * @return
     */
    Long queryDtbhtxCount(FlglpdzbDTO dto);

    /**
     * 处理基础信息统计（月末扫描表）和动态变化提醒
     * @param swjgdm  需要扫描属于税务机关代码及其下属机关大企业，如果传值为空，则扫描所有的企业
     */
    void dealJcxxtjDtbhtx(String swjgdm);
}
