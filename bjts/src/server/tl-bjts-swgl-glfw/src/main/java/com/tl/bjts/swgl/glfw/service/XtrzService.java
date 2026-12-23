package com.tl.bjts.swgl.glfw.service;

import com.tl.bjts.swgl.glfw.model.dto.xtrz.XtczrzDTO;
import com.tl.bjts.swgl.glfw.model.dto.xtrz.XttbrzDTO;
import com.tl.bjts.swgl.glfw.model.vo.xtrz.XtczrzVO;
import com.tl.bjts.swgl.glfw.model.vo.xtrz.XttbrzVO;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 说明：系统日志查询接口
 * 作者：李坤
 * 时间：2/10/20
 */
public interface XtrzService {
    /**
     * 系统操作日志查询
     * @param dto
     * @return
     */
    List<XtczrzVO> queryXtczrz(XtczrzDTO dto);

    /**
     * 系统操作日志查询(记录数)
     * @param dto
     * @return
     */
    Long queryXtczrzCount(XtczrzDTO dto);

    /**
     * 系统同步日志查询
     * @param dto
     * @return
     */
    List<XttbrzVO> queryXttbrz(XttbrzDTO dto);

    /**
     * 系统同步日志查询(记录数)
     * @param dto
     * @return
     */
    Long queryXttbrzCount(XttbrzDTO dto);

    /**
     * 系统操作日志插入记录
     * @param dto
     * @return
     */
    int insertXtczrz(XtczrzDTO dto,HttpServletRequest request);

    /**
     * 系统同步日志插入记录
     * @param dto
     * @return
     */
    int insertXttbrz(XttbrzDTO dto,HttpServletRequest request);
}
