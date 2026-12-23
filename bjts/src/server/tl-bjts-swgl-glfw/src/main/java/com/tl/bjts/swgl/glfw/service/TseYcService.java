package com.tl.bjts.swgl.glfw.service;

import com.tl.bjts.swgl.glfw.model.dto.tseyc.*;
import com.tl.bjts.swgl.glfw.model.vo.tseyc.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * @Author whg
 * @create 2024/5/10 16:54
 * @description：
 */
public interface TseYcService {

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
     * 退税预测企业报送结果统计执行
     * @param dto
     */
    void statExecute(TseYcQyBsjgExecuteDTO dto);

    /**
     * 保存统计信息动作
     * @param list
     */
    void saveTjAction(List<TseYcQyTjDTO> list);

    /**
     * 重点企业查询
     * @param dto TseYcZdqyPageDTO
     * @return List<TseYcZdqyVO>
     */
    List<TseYcZdqyVO> pageZdqy(TseYcZdqyPageDTO dto);

    /**
     * 新增重点企业
     * @param dto TseYcZdqyAddDTO
     */
    void addZdqy(TseYcZdqyAddDTO dto);

    /**
     * 修改重点企业
     * @param dto TseYcZdqyUpdateDTO
     */
    void updateZdqy(TseYcZdqyUpdateDTO dto);

    /**
     * 删除重点企业
     * @param dto TseYcZdqyDeleteDTO
     */
    void deleteZdqy(TseYcZdqyDeleteDTO dto);

    /**
     * 导入重点企业
     * @param importVOList List<TseYcZdqyImportVO>
     * @param swjgDm 税务机关代码
     * @return TseYcZdqyImportResultVO
     */
    TseYcZdqyImportResultVO importZdqy(List<TseYcZdqyImportVO> importVOList, String swjgDm);

    /**
     * 档案表企业模糊查询
     * @param dto TseYcQyQueryDTO
     * @return List<TseYcZdqyVO>
     */
    List<TseYcZdqyVO> queryQy(TseYcQyQueryDTO dto);

    /**
     * 退税额预测-获取重点企业导入模板
     * @param response HttpServletResponse
     * @throws IOException 异常描述
     */
    void importZdqyTemplate(HttpServletResponse response) throws IOException;

    TseYcZdqyImportResultVO importZdqyAfterDelete(List<TseYcZdqyImportVO> importVOList, String swjgDm);

    TseYcZdqyImportResultVO importZdqy4Update(List<TseYcZdqyImportVO> importVOList, String swjgDm);
}
