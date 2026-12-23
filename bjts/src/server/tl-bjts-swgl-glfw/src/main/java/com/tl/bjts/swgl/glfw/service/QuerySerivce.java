package com.tl.bjts.swgl.glfw.service;


import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.dto.BlqyxxcxDTO;
import com.tl.bjts.swgl.glfw.model.dto.DzzmrzcxDTO;
import com.tl.bjts.swgl.glfw.model.dto.SrthsqdDTO;
import com.tl.bjts.swgl.glfw.model.dto.YwybaDTO;
import com.tl.bjts.swgl.glfw.model.vo.*;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.sjtsgwry.CzryxxVO;
import java.util.List;
import java.util.Map;

public interface QuerySerivce {
    // 电子证明查询（列表）
    List<DzzmrzcxVO> queryDzzmrz(DzzmrzcxDTO dzzmrzcxDTO);

    // 电子证明查询(记录数)
    Long queryDzzmrzCount(DzzmrzcxDTO dzzmrzcxDTO);

    // 收入退还书查询
    List<SrthsqdVO> querySrthsqd(SrthsqdDTO srthsqdDTO);

    //收入退还书查询（合计）
    Map querySrthsqdSum(SrthsqdDTO srthsqdDTO);

    // 查询收入退还书查询(记录数)
    Long querySrthsqdCount(SrthsqdDTO srthsqdDTO);

    //获取指标计划余额描述
    String getSrthsByjhyeDesc();

    //生成收入退还书清单-校验
    void srthsqdGenerate4Check(SrthsqdDTO dto,SimpleResult rtn);

    //生成收入退还书清单
    void generateSrthsqd(SrthsqdDTO dto);

    //收入退还书清单-设置清单操作
    void srthsqdSetQdcz(Map dto);

    //收入退还书清单撤回
    void withdrawSrthsqd(List<String> noArr, List<String> qdnoArr);

   //业务员备案（列表）
    List<YwybaVO> queryYwyba(YwybaDTO ywybaDTO);

    //业务员备案（记录数）
    Long queryYwybaCount(YwybaDTO ywybaDTO);

    //不良企业信息维护明细
    List<BlqyxxwhMxVO> queryBlqyxxwhMx(BlqyxxcxDTO blqyxxcxDTO);

    //不良企业信息维护明细（记录数）
    Long queryBlqyxxwhMxCount(BlqyxxcxDTO blqyxxcxDTO);

    //企业信息
    BlqyxxwhQyxxVO queryQyxx(BlqyxxcxDTO blqyxxcxDTO);

    //税务机关代码取本机关的某岗位的全部有效人员列表
    List<CzryxxVO> queryCzryFromShxt(Map paramMap);

    /**
     *根据操作员代码和岗位代码查询信息
     * @param paramMap
     * @return
     */
    Map queryFromShxtByUserId(Map paramMap);

    /**
     * 根据行业代码查询行业名称
     * @param code
     * @return
     */
    Map queryHyxxByCode(String code);
}
