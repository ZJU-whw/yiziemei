package com.tl.bjts.swgl.glfw.service;

import com.tl.bjts.swgl.glfw.model.dto.shfhfz.fztsqyqd.FztsqyqdDTO;
import com.tl.bjts.swgl.glfw.model.dto.shfhfz.fztsqyqd.QyqdEditDTO;
import com.tl.bjts.swgl.glfw.model.dto.shfhfz.sjtsgwry.SjtsGwryDTO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.FztsNsrxxVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.fztsgwpl.FgqyListVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.fztsgwpl.TzryListVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.fztsqyqd.FztsqyqdVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.sjtsgwry.CzryxxVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.sjtsgwry.SjtsgwryVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.ydfltssz.YdfltsszCustomVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.ydfltssz.YdfltsszVO;

import java.util.List;
import java.util.Map;

/**
 * 作者:     likun
 * 创建时间： 2020-03-11
 * 描述：审核分户分组接口
 */
public interface ShfhfzService {

    /**
     * 疑点分类推送规则设置-查询
     * @return
     */
    YdfltsszVO ydfltsszSelect();

    /**
     * 疑点分类推送规则设置-保存
     * @param paramMap
     */
    void ydfltsszSave(Map paramMap);

    /**
     * 机关推送岗位设置下拉框
     * @param paramMap
     * @return
     */
    List<YdfltsszCustomVO> ydfltsszGetCustom(Map paramMap);

    /**
     * 随机推送岗位人员设置-查询
     * @param paramMap
     * @return
     */
    SjtsgwryVO sjtsgwrySelect(Map paramMap);

    /**
     * 随机推送岗位人员设置-添加
     * @param dto
     */
    void sjtsgwryAdd(SjtsGwryDTO dto);

    /**
     * 随机推送岗位人员设置-删除
     * @param dto
     */
    void sjtsgwryDelete(SjtsGwryDTO dto);

    /**
     * 获取岗位下操作人员下拉框
     * @param paramMap
     * @return
     */
    List<CzryxxVO> fztsGwxxbox(Map paramMap);

    /**
     * 获取纳税人信息
     * @param paramMap
     * @return
     */
    FztsNsrxxVO fztsGetnsrxx(Map paramMap);

    /**
     *分组推送企业清单维护-查询
     * @param dto
     * @return
     */
    FztsqyqdVO fztsqyqdSelect(FztsqyqdDTO dto);

    /**
     * 分组推送企业清单维护-修改
     * @param dto
     */
    void fztsqyqdEdit(QyqdEditDTO dto);

    /**
     * 分组推送企业清单维护-删除
     * @param paramMap
     */
    void fztsqyqdDelete(Map paramMap);

    /**
     * 分组推送企业清单维护-数据校验
     */
    void fztsqyqdCheck();

    /**
     * 分组推送企业清单维护-保存
     */
    void fztsqyqdSave();

    /**
     * 分组推送岗位批量调整-获取调整人员
     * @param paramMap
     * @return
     */
    TzryListVO fztsgwplGettzry(Map paramMap);

    /**
     * 分组推送岗位批量调整-获取分管的企业
     * @param paramMap
     * @return
     */
    List<FgqyListVO> fztsgwplGetfgqy(Map paramMap);

    /**
     * 组推送岗位批量调整-批量调整
     * @param paramMap
     */
    void fztsgwplPltz(Map paramMap);

    /**
     * 分组推送岗位查询和修改-查询
     * @param dto
     * @return
     */
    FztsqyqdVO fztscxxgSelect(FztsqyqdDTO dto);

    /**
     * 分组推送岗位查询和修改-新增/保存
     * @param dto
     */
    void fztscxxgSave(QyqdEditDTO dto);

    /**
     * 分组推送岗位查询和修改-删除
     * @param paramMap
     */
    void fztscxxgDelete(Map paramMap);

    /**
     * 分组推送企业清单维护-导入excel
     * @param excels
     */
    void importFztsqyqdExcel(List<String[]> excels);


}
