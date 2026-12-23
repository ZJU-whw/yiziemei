package com.tl.bjts.swgl.cxfw.dao;

import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxBaseQycxListDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.AtfxTzListDTO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxBaseCzryListVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxBaseQycxListVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxBgjlBaseVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxGdxxVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxJclaVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxLsjlFlgldjVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxLsjlQyrdVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxMetaVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxSyglVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxQyjbxxXzcfVO;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.AtfxTzListVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author : sxf
 * @description : 案头分析管理数据基础内容dao层
 * @date : 2025/10/28 13:44
 */
@Repository
public interface AtfxGlsjBaseMapper {

    /**
     * 根据税务机关代码查询案头分析数据
     * @param dto
     * @return
     */
    List<AtfxTzListVO> tzListByCzrySwjgDm(AtfxTzListDTO dto);

    /**
     * 查询企业
     * @param dto
     * @return
     */
    List<AtfxBaseQycxListVO> baseQycxList(AtfxBaseQycxListDTO dto);

    /**
     * 根据税务机关代码或操作人员代码查询数据
     * @param swjgDm
     * @param gtfxryDm
     * @param czryDm
     * @return
     */
    List<AtfxBaseCzryListVO> queryCzryList(@Param("swjgDm") String swjgDm, @Param("gtfxryDm") String gtfxryDm, @Param("czryDm") String czryDm);

    /**
     * 根据登记序号查询企业基础数据
     * @param djxh
     * @return
     */
    AtfxQyjbxxMetaVO queryQyjbxxMeta(@Param("djxh") String djxh);

    /**
     * 根据登记序号查询企业分类管理等级
     * @param djxh
     * @return
     * ps：
     *  1.取有效范围内的 时间起始 最大的
     */
    String queryQyjbxxFlgldj(@Param("djxh") String djxh);

    /**
     * 根据登记序号查询企业一般纳税人认定时间
     * @param djxh
     * @return yyyy-MM-dd
     * ps：
     *  1.201，202，203，目前有效的，起始时间最小的
     */
    String queryQyjbxxYbnsrrdsj(@Param("djxh") String djxh);

    /**
     * 根据登记序号和代码查询变更记录
     * @param djxh
     * @param bgxmDmList
     * @return
     */
    int queryJcxxBgjlCount(@Param("djxh") String djxh, @Param("bgxmDmList") List<String> bgxmDmList);

    /**
     * 根据登记序号和代码查询变更记录
     * @param djxh
     * @param bgxmDmList
     * @return
     */
    List<AtfxQyjbxxBgjlBaseVO> queryJcxxBgjlList(@Param("djxh") String djxh, @Param("bgxmDmList") List<String> bgxmDmList);

    /**
     * 根据登记序号查询分类管理等级变更记录
     * @param djxh
     * @return
     */
    List<AtfxQyjbxxLsjlFlgldjVO> queryJcxxFlgldjList(@Param("djxh") String djxh);

    /**
     * 根据登记序号查询企业认定变更记录
     * @param djxh
     * @return
     */
    List<AtfxQyjbxxLsjlQyrdVO> queryJcxxQyrdList(@Param("djxh") String djxh);

    /**
     * 根据登记序号查询股东信息数量
     * @param djxh
     * @return
     */
    int queryJcxxGdxxCount(@Param("djxh") String djxh);

    /**
     * 根据登记序号查询股东信息
     * @param djxh
     * @return
     */
    List<AtfxQyjbxxGdxxVO> queryJcxxGdxxList(@Param("djxh") String djxh);

    /**
     * 根据登记序号查询三员关联信息数量
     * @param djxh
     * @return
     */
    int queryJcxxSyglCount(@Param("djxh") String djxh);

    /**
     * 根据登记序号查询三员关联信息
     * @param djxh
     * @return
     */
    List<AtfxQyjbxxSyglVO> queryJcxxSyglList(@Param("djxh") String djxh);

    /**
     * 根据登记序号查询稽查立案信息数量
     * @param djxh
     * @return
     */
    int queryJcxxJclaCount(@Param("djxh") String djxh);

    /**
     * 根据登记序号查询稽查立案信息
     * @param djxh
     * @return
     */
    List<AtfxQyjbxxJclaVO> queryJcxxJclaList(@Param("djxh") String djxh);

    /**
     * 根据登记序号查询行政处罚信息数量
     * @param djxh
     * @return
     */
    int queryJcxxXzcfCount(@Param("djxh") String djxh);

    /**
     * 根据登记序号查询行政处罚信息
     * @param djxh
     * @return
     */
    List<AtfxQyjbxxXzcfVO> queryJcxxXzcfList(@Param("djxh") String djxh);

}
