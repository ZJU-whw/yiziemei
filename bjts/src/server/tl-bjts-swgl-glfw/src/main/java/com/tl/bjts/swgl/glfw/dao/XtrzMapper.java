package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.domain.xtrz.FgLogOperator;
import com.tl.bjts.swgl.glfw.model.domain.xtrz.FgLogSyncData;
import com.tl.bjts.swgl.glfw.model.dto.xtrz.XtczrzDTO;
import com.tl.bjts.swgl.glfw.model.dto.xtrz.XttbrzDTO;
import com.tl.bjts.swgl.glfw.model.vo.xtrz.XtczrzVO;
import com.tl.bjts.swgl.glfw.model.vo.xtrz.XttbrzVO;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 说明：系统日志管理
 * 作者：李坤
 * 时间：2/10/20
 */
@Repository
public interface XtrzMapper {
    /**
     * 系统操作日志查询
     * @param dto
     * @return
     */
    List<XtczrzVO> queryXtczrz(XtczrzDTO dto);

    /**
     * 系统操作日志查询（记录数）
     * @param dto
     * @return
     */
    Long queryXtczrz_Stat(XtczrzDTO dto);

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
    Long queryXttbrz_Stat(XttbrzDTO dto);

    /**
     * 系统操作日志插入记录
     * @param object
     * @return
     */
    int insertXtczrz(FgLogOperator object);

    /**
     * 系统同步日志插入记录
     * @param object
     * @return
     */
    int insertXttbrz(FgLogSyncData object);
}
