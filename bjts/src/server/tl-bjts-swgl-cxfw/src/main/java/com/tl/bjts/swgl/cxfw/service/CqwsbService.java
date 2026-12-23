package com.tl.bjts.swgl.cxfw.service;

import com.tl.bjts.swgl.cxfw.model.domain.RcglCqwsbDataModel;
import com.tl.bjts.swgl.cxfw.model.domain.SysDict;
import com.tl.bjts.swgl.cxfw.model.domain.SysUser;
import com.tl.bjts.swgl.cxfw.model.dto.cqwsb.CqWsbDTO;
import com.tl.bjts.swgl.cxfw.model.dto.cqwsb.FjUpdateDTO;
import com.tl.bjts.swgl.cxfw.model.vo.cqwsb.DocQueryVO;
import com.tl.bjts.swgl.cxfw.model.vo.cqwsb.ShmxTjVo;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public interface CqwsbService {

    /**
     * 依职权处理列表
     * @param dto
     * @return
     */
    List queryYzqclList(CqWsbDTO dto);

    /**
     * 依职权处理已处理列表
     * @param dto
     * @return
     */
    List queryYzqclYclList(CqWsbDTO dto);

    /**
     * 依职权处理
     * @param ckpzs
     * @param zmtbz
     * @param currentUser
     */
    void submitYzqcl(List<CqWsbDTO.DjxhCkpzDTO> ckpzs, String zmtbz, SysUser currentUser);

    /**
     * 审核明细列表查询
     * @param dto
     * @return
     */
    List queryShmxList(CqWsbDTO dto);

    /**
     * 审核查询回退日志
     * @param dto
     * @return
     */
    List queryShmxHtrzList(CqWsbDTO dto);

    /**
     * 审核提交
     * @param dto
     * @param user
     */
    void submitShmx(RcglCqwsbDataModel dto, SysUser user);

    /**
     * 审核统计
     * @param dto
     * @param currentUser
     * @return
     */
    List<ShmxTjVo> queryShmxTjList(CqWsbDTO dto, SysUser currentUser);

    /**
     * 长期未申报业务自动审核任务
     * @param lockId
     */
    void executeCqwsbZdshTask(String lockId);

    /**
     * 查询附件列表
     * @param dto
     * @return
     */
    List<DocQueryVO> listFjDocList(CqWsbDTO dto);

    /**
     * 修改附件调阅次数和锁定状态
     * @param dto
     */
    void updateStatus(FjUpdateDTO dto);

    /**
     * "不适用出口退免税政策出口明细结果表"查询统计
     * @param dto
     * @param currentUser
     * @return
     */
    List queryBsyckTjList(CqWsbDTO dto, SysUser currentUser);

    /**
     *待审核明细列表查询
     * @param dto
     * @return
     */
    List queryWshShmxList(CqWsbDTO dto);

    /**
     * 批量审核通过
     * @param dataModels
     * @param currentUser
     */
    void submitShmxMultiProcess(List<RcglCqwsbDataModel> dataModels, SysUser currentUser);

    /**
     * 锁定任务
     * @return
     * @param qyqrFlag
     */
    String lockCqwsbZdshTask(boolean qyqrFlag);

    /**
     * 根据登记序号和出口报关单号单条机审
     * @param djxh
     * @param ckbgdh
     * @return
     */
    String lockCqwsbZdshTask(BigDecimal djxh, String ckbgdh);

    /**
     * 加载机审疑点代码列表
     * @return
     */
    List<SysDict> queryJsydList();

    /**
     * 执行单笔机审任务
     * @param lockId
     * @param djxh
     * @param ckbgdh
     */
    void executeCqwsbZdshTask4Single(String lockId, BigDecimal djxh, String ckbgdh);

    /**
     * 提取任务列表
     * @return
     */
    List<RcglCqwsbDataModel> lockCqwsbDataByTqsj(Date tqsj, int pageSize, String qxdm);

    /**
     * 执行机审逻辑
     * @param model
     * @param isHandler
     */
    void processCqwsbZdshTask(RcglCqwsbDataModel model, boolean isHandler);

    /**
     * 查询数量
     * @param dto
     * @return
     */
    int countWshShmxList(CqWsbDTO dto);

    int countShmxList(CqWsbDTO dto);

    int countShmxTjList(CqWsbDTO dto, SysUser currentUser);
}
