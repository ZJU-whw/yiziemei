package com.tl.bjts.swgl.dzba.dao;

import com.tl.bjts.swgl.dzba.model.bo.ShxtDjxxBO;
import com.tl.bjts.swgl.dzba.model.domain.CatalogIndexRange;
import com.tl.bjts.swgl.dzba.model.domain.DmCatalog;
import com.tl.bjts.swgl.dzba.model.domain.Nsrxx;
import com.tl.bjts.swgl.dzba.model.dto.inspect.edit.InspectAvailableSbpcsDTO;
import com.tl.bjts.swgl.dzba.model.vo.common.NsrxxListVO;
import com.tl.bjts.swgl.dzba.model.vo.common.SwjgInfo;
import com.tl.bjts.swgl.dzba.model.vo.dzzs.DzzsDzxxVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Repository
public interface CommonMapper {
    /**
     * 根据税号查询纳税人信息
     * @param nsrsbh 纳税人识别号
     * @param dbUserTssh 局端tssh用户前缀
     * @param dbUserAdmin 局端admin用户前缀
     * @return
     */
    Nsrxx getNsrxxByNsrsbh(@Param("nsrsbh") String nsrsbh, @Param("dbUserTssh") String dbUserTssh, @Param("dbUserAdmin") String dbUserAdmin);

    /**
     * 根据税号查询纳税人信息
     * 包含已经备案注销的企业
     * @param nsrsbh 纳税人识别号
     * @param dbUserTssh 局端tssh用户前缀
     * @param dbUserAdmin 局端admin用户前缀
     * @return
     */
    Nsrxx getNsrxxByNsrsbhV2(@Param("nsrsbh") String nsrsbh, @Param("dbUserTssh") String dbUserTssh, @Param("dbUserAdmin") String dbUserAdmin);


    /**
     * 根据企业标识(纳税人识别号或海关代码)查询纳税人信息
     * @param qybs 企业标识
     * @param swjgdm 税务机关代码
     * @param dbUserTssh 局端tssh用户前缀
     * @return
     */
    Nsrxx getNsrxxByQybs(@Param("qybs") String qybs,@Param("swjgDm") String swjgdm, @Param("dbUserTssh") String dbUserTssh);

    /**
     * 根据电子档案号+申报业务种类+所属时期+申报批次获取申报id
     * @param nsrdzdah  电子档案号
     * @param sbywbDm 申报业务种类
     * @param sssq 所属时期
     * @param sbpc 申报批次
     * @return 申报id
     */
    Long getSbidBySssqSbpc(@Param("nsrdzdah") BigDecimal nsrdzdah,@Param("sbywbDm") String sbywbDm,@Param("sssq")
            String sssq,@Param("sbpc") String sbpc, @Param("dbUserBjts") String dbUserBjts);

    /**
     * 根据纳税人识别号查询纳税人电子档案号
     * @param nsrsbh 纳税人识别号
     * @param dbUserBjts 使用bjts用户名前缀
     * @return 纳税人电子档案号
     */
    BigDecimal getNsrdzdahByNsrsbh(@Param("nsrsbh") String nsrsbh, @Param("dbUserBjts") String dbUserBjts);

    /**
     * 根据税号查询登记序号(从tl_bjts.gs_dj_cktmsdab中获取)
     * @param nsrsbh 纳税人识别号
     * @param dbUserBjts 使用bjts用户名前缀
     * @return 登记序号
     */
    String getDjxhByNsrsbh(@Param("nsrsbh") String nsrsbh, @Param("dbUserBjts") String dbUserBjts);

    /**
     * 获取单证类型索引范围模板
     * @return List<CatalogIndexRange>
     */
    List<CatalogIndexRange> indexRangeTemplateList(@Param("swjgdm") String swjgdm);

    /**
     * 获取备案目录字典表
     * @return
     */
    List<DmCatalog> dmCatalogList(@Param("swjgdm") String swjgdm);

    /**
     *  获取单证类型字典（4位或6位）
     * @return
     */
    List<DzzsDzxxVO> listDzxxDict(String dict);

    /**
     * 根据单证类型代码获取单证类型名称
     * @param code
     * @return
     */
    String getDzlxNameByCode(@Param("code") String code);

    /**
     * 获取数据库当前时间
     * @return
     */
    Date getCurrentTime();

    String getCurrentTimeStr();

    /**
     * 获取当前时间戳（oracle）
     * @return
     */
    Long getCurrentTimeMillis();

    /**
     * 根据税务机关代码查询税务机关名称
     * @param swjgDm  税务机关代码
     * @return 税务机关名称
     */
    SwjgInfo selectSwjgByDm(@Param("swjgDm") String swjgDm);

    /**
     *  根据国别代码查询国别名称
     * @param gbCode 国别代码
     * @return 国别名称
     */
    String getGbNameByCode(@Param("gbCode") String gbCode);

    /**
     * 根据字典类型和字典代码查询字典名称
     * @param dtype 字典类型
     * @param dcode 字典代码
     * @return 字典名称
     */
    String getDnameByDtypeAndDcode(@Param("dtype") String dtype,@Param("dcode") String dcode);

    /**
     * 根据税号和税务机关代码获取纳税人信息
     * @param qybs 企业标识，这里是税号
     * @param swjgDm 税务机关代码
     * @param dbUserTssh 局端tssh用户
     * @return   List<NsrxxListVO>
     */
    List<NsrxxListVO> nsrxxList(@Param("qybs") String qybs, @Param("swjgDm") String swjgDm, @Param("dbUserTssh") String dbUserTssh);

    /**
     * 根据上级税务机关代码查询税务机关信息
     * @param swjgDm  税务机关上级代码
     * @return
     */
    List<SwjgInfo> selectSwjgBySjDm( @Param("swjgDm") String swjgDm);

    /**
     * 根据税务机关代码查询税务机关信息
     * @param swjgDm 税务机关代码
     * @return
     */
    SwjgInfo selectSwjgBySwjgdm( @Param("swjgDm") String swjgDm);

    /**
     *  获取税务机关树
     * @param swjgDm 税务机关代码
     * @param tsjgBz 退税机关标志
     * @return
     */
    List<SwjgInfo> swjgdmTree(@Param("swjgDm") String swjgDm, @Param("tsjgBz") String tsjgBz);

    /**
     * 根据操作人员代码获取联系电话
     * @param czryDm 操作人员代码
     * @return 联系电话
     */
    String getCzryLxdh( @Param("czryDm") String czryDm);

    /**
     * 更新操作人员联系电话
     * @param czryDm 操作人员代码
     * @param lxrdh 操作人员联系电话
     * @return
     */
    int updateCzryLxdh( @Param("czryDm") String czryDm, @Param("lxrdh") String lxrdh);

    /**
     *  根据代码获取信息
     * @param list
     * @return
     */
    List<DzzsDzxxVO> listDzxxByCode(@Param("list") List<String> list);

    /**
     *  保存金三系统中用户的登记信息
     * @param bo 用户登记业务信息
     * @return
     */
    int saveShxtDjxx(ShxtDjxxBO bo);

}