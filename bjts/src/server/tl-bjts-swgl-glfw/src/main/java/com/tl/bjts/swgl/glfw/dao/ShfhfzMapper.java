package com.tl.bjts.swgl.glfw.dao;

import com.tl.bjts.swgl.glfw.model.dto.cdgl.CddzfxglCxDTO;
import com.tl.bjts.swgl.glfw.model.dto.cdgl.CdsqzhcxDTO;
import com.tl.bjts.swgl.glfw.model.dto.cdgl.CdsqzhcxThirdDTO;
import com.tl.bjts.swgl.glfw.model.dto.shfhfz.fztsqyqd.FztsqyqdDTO;
import com.tl.bjts.swgl.glfw.model.vo.cdgl.*;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.fztsgwpl.FgqyListVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.fztsqyqd.FztsqyqdVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.fztsqyqd.QyqdmxVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.sjtsgwry.CzryxxGwxxVO;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.sjtsgwry.CzryxxVO;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * 审核分户分组
 */
@Repository
public interface ShfhfzMapper {

    /**
     * 获取某个税务机关下的岗位信息
     * @param swjgdm 税务机关代码
     * @return
     */
    Map getGwxxBySwjgdm(String swjgdm);

    @MapKey("shgwdm")
    Map<String, Map<String, Object>> selectByShgwdm();

    int ydfltsszSave(Map paramMap);

    //按税务机关代码取本机关的某岗位的可推送人员列表
    List<CzryxxVO> queryChooseCzryxx(Map paramMap);

    //取全部审核岗位和人员列表一栏展示（岗位名称、人员代码、人员名称）
    List<CzryxxGwxxVO> queryAllCzryxx(Map paramMap);


    /**
     * 分组推送企业清单维护-获取岗位下拉框
     * @param paramMap
     * @return
     */
    List<CzryxxVO> fztsGwxxboxTmp(Map paramMap);

    /**
     * 分组推送岗位查询和修改-获取岗位下拉框
     * @param paramMap
     * @return
     */
    List<CzryxxVO> fztsGwxxboxFormal(Map paramMap);

    /**
     * 分组推送企业清单维护-查询
     * @param dto
     * @return
     */
    List<QyqdmxVO> fztsqyqdSelect(FztsqyqdDTO dto);

    /**
     * 分组推送企业清单维护-分临时表cs_sh_fztsgwry_tmp数据迁移到正式表cs_sh_fztsgwry中
     * @param swjg_dm
     * @return
     */
    int fztsqyqdTransfer(String swjg_dm);

    /**
     * 分组推送岗位批量调整-获取分管的企业
     * @return
     */
    List<FgqyListVO> fztsgwplGetfgqy(Map paramMap);

    /**
     * 分组推送岗位批量调整-批量调整
     * @param paramMap
     * @return
     */
    int fztsgwplPltz(Map paramMap);

    /**
     * 分分组推送岗位查询和修改-查询
     * @param dto
     * @return
     */
    List<QyqdmxVO> fztscxxgSelect(FztsqyqdDTO dto);

    /**
     * 清册维护(数据校验)判断qyhgdm是否重复
     * @param swjg_dm
     */
    int checkDuplicateQyhgdm(@Param("swjg_dm") String swjg_dm);

    /**
     * 清册维护(数据校验)企业不存在情况设置
     * @param swjg_dm
     */
    int checkNotExistQyxx(@Param("swjg_dm") String swjg_dm);

    /**
     * 清册维护(数据校验)企业虽存在但有其他不通过情况的设置
     * @param swjg_dm
     */
    int checkQyxxNotPast(@Param("swjg_dm") String swjg_dm);

    /**
     * 校验岗位，不通过的状态下更新校验结果
     * @param paramMap  {swjg_dm,shgwdm,user_id,note}
     * @return
     */
    int updateNoteByGwxx(Map paramMap);

    /**
     * 校验兼岗
     * @param swjg_dm
     * @return
     */
    int checkDuplicateGwxx(@Param("swjg_dm") String swjg_dm);

    /**
     * 校验岗位顺序
     * @param swjg_dm
     * @return
     */
    int checkGwxxOrder(@Param("swjg_dm") String swjg_dm);

    /**
     * 校验通过，更新校验标志
     * @param swjg_dm
     * @return
     */
    int checkFinalUpdate(@Param("swjg_dm") String swjg_dm);

    /**
     * 校验后，更新cpcode
     * @param swjg_dm
     * @return
     */
    int checkUpdateCpcode(@Param("swjg_dm") String swjg_dm);


    /**
     * 校验兼岗(批量调整)
     * @param paramMap
     * @return
     */
    int   checkDuplicateGwxxPltz(Map paramMap);

    /**
     * 岗位查询和修改-(数据校验) 判断qyhgdm是否重复
     * @param qyhgdm  海关代码
     * @param swjg_dm  税务机关代码
     * @return
     */
    int checkDuplicateQyhgdmFormal(@Param("qyhgdm") String qyhgdm,@Param("swjg_dm") String swjg_dm);

    /**
     * 岗位查询和修改-校验不通过后，修改校验信息
     * @param qyhgdm  海关代码
     * @param swjg_dm  税务机关代码
     * @param note  校验结果
     * @return
     */
    int checkFinalUpdateFormal(@Param("qyhgdm") String qyhgdm,@Param("swjg_dm") String swjg_dm,@Param("note") String note);


}
