package com.tl.bjts.swgl.dzba.dao;

import com.tl.bjts.swgl.dzba.model.vo.tsgz.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Repository
public interface TsgzMapper {

    /**
     * 数字化单证备案-基础信息(登记户数)
     * @param swjgDm 税务机关代码
     * @return
     */
    SzhJcxx szhJcxxDjhs(@Param("swjgDm") String swjgDm);

    /**
     * 数字化单证备案-基础信息（已备、在备）
     * @param swjgDm 税务机关代码
     * @return
     */
    SzhJcxx szhJcxxYbZb(@Param("swjgDm") String swjgDm);

    /**
     * 数字化单证备案-登记户数
     * @param swjgDm 税务机关代码
     * @return
     */
    SzhDjhs szhDjhs(@Param("swjgDm") String swjgDm);

    /**
     * 数字化单证备案-登记户数变动趋势
     * @param swjgDm 税务机关代码
     * @return
     */
    List<SzhDjBdqs> szhDjBdqs(@Param("swjgDm") String swjgDm);

    /**
     * 数字化单证备案-备案按退税方式统计
     * @param swjgDm 税务机关代码
     * @param tsjsfsDm  退税计算方式代码
     * @return
     */
    Map szhBaTsfstj(@Param("swjgDm") String swjgDm,@Param("tsjsfsDm") String tsjsfsDm);

    /**
     * 数字化单证备案-备案变动趋势
     * @param swjgDm 税务机关代码
     * @return
     */
    List<SzhBaBdqs> szhBaBdqs(@Param("swjgDm") String swjgDm);

    /**
     * 税务端单证核查
     * @param swjgDm
     * @return
     */
    HcQktj hcQktj(@Param("swjgDm") String swjgDm);

    /**
     * 出口退税-按业务分类退税情况统计(本年累计）
     * @param swjgDm  税务机关代码
     * @param sbywbDm 申报业务表代码
     * @return
     */
    CktsYwflqktj cktsYwflqktj(@Param("swjgDm") String swjgDm,@Param("sbywbDm") String sbywbDm);

    /**
     * 出口退税-变动趋势
     * @param swjgDm 税务机关代码
     * @return
     */
    List<CktsBdqs> cktsBdqs(@Param("swjgDm") String swjgDm);

    /**
     * 出口退税-按分类管理统计
     * @param swjgDm 税务机关代码
     * @return
     */
    List<CktsFlgltj> cktsFlgltj(@Param("swjgDm") String swjgDm);

    /**
     * 出口退税-业务办理情况列表
     * @param swjgDm 税务机关代码
     * @return
     */
    List<QtYwblqktj> qtYwblqktj(@Param("swjgDm") String swjgDm);

    /**
     * 出口退税-近6个月退税变动趋势表
     * @param swjgDm 税务机关代码
     * @return
     */
    List<QtBaxzzx> qtBaxzzx(@Param("swjgDm") String swjgDm);

    /**
     * 本年累计新增、变更、注销企业信息
     * @param swjgDm 税务机关代码
     * @return
     */
    QtBaxx qtBaxx(@Param("swjgDm") String swjgDm);

    /**
     * 取抽取数据的税务机关代码
     * @return
     */
    List<String> tsgzSwjgList();

    /**
     * 抽取抽取登记户数
     * @param swjgDm 税务机关代码
     * @param tsjsfsDm 退税计算方式代码
     * @return
     */
    Long collectDjhs(@Param("swjgDm") String swjgDm,@Param("tsjsfsDm") String tsjsfsDm, @Param("dbUserBjts") String dbUserBjts);

    /**
     * 抽取登记户数变动趋势
     * @param swjgDm 税务机关代码
     * @return
     */
    List<SzhDjBdqs> collectDjBdqs(@Param("swjgDm") String swjgDm, @Param("dbUserBjts") String dbUserBjts);

    /**
     * 抽取备案当前情况数据
     * @param swjgDm 税务机关代码
     * @return
     */
    SzhJcxx collectBaDqqk(@Param("swjgDm") String swjgDm, @Param("dbUserBjts") String dbUserBjts);

    /**
     * 抽取备案变动趋势数据
     * @param swjgDm 税务机关代码
     * @return
     */
    List<SzhBaBdqs> collectBaBdqs(@Param("swjgDm") String swjgDm, @Param("dbUserBjts") String dbUserBjts);

    /**
     * 抽取按退税方式统计数据
     * @param swjgDm 税务机关代码
     * @return
     */
    List<SzhBaTsfstj> collectBaTsfstj(@Param("swjgDm") String swjgDm, @Param("dbUserBjts") String dbUserBjts);

    /**
     * 抽取单证核查情况数据
     * @param swjgDm 税务机关代码
     * @param all 是否查询所有的记录（包括未核查）  N:只查询核查的记录
     * @return
     */
    HcQktj collectHcQktj(@Param("swjgDm") String swjgDm,@Param("all") String all);

    /**
     * 抽取按业务分类退税情况统计数据(本年累计)
     * @param swjgDm 税务机关代码
     * @param sbywbDm 申报业务表代码
     * @return
     */
    CktsYwflqktj collectCktsYwflqk4Sb(@Param("swjgDm") String swjgDm,@Param("sbywbDm") String sbywbDm, @Param("dbUserTssh") String dbUserTssh);

    /**
     * 抽取按业务分类退税情况统计数据(上年累计)
     * @param swjgDm 税务机关代码
     * @param sbywbDm 申报业务表代码
     * @return
     */
    CktsYwflqktj collectCktsYwflqk4Sq(@Param("swjgDm") String swjgDm,@Param("sbywbDm") String sbywbDm, @Param("dbUserTssh") String dbUserTssh);

    /**
     * 抽取近12个月退税变动趋势数据
     * @param swjgDm 税务机关代码
     * @return
     */
    List<CktsBdqs> collectCktsBdqs(@Param("swjgDm") String swjgDm, @Param("dbUserTssh") String dbUserTssh);

    /**
     * 抽取近12个月退税变动趋势数据(上期)
     * @param swjgDm 税务机关代码
     * @return
     */
    List<CktsBdqs> collectCktsBdqsSq(@Param("swjgDm") String swjgDm, @Param("dbUserTssh") String dbUserTssh);

    /**
     * 抽取按分类管理统计数据
     * @param swjgDm 税务机关代码
     * @return
     */
    List<CktsFlgltj> collectFlgltj(@Param("swjgDm") String swjgDm, @Param("dbUserTssh") String dbUserTssh);

    /**
     * 抽取业务办理情况统计数据
     * @param swjgDm 税务机关代码
     * @param all 是否查询所有的记录（包括未核查）  N:只查询核查的记录
     * @return
     */
    List<QtYwblqktj> collectQtYwblqktj(@Param("swjgDm") String swjgDm,@Param("all") String all, @Param("dbUserBjts") String dbUserBjts);

    /**
     * 抽取近6个月新增注销备案企业数据
     * @param swjgDm 税务机关代码
     * @param op  操作  add:新增  del:注销
     * @return
     */
    List<QtBaxzzx> collectQtBaxzzx(@Param("swjgDm") String swjgDm,@Param("op") String op);

    /**
     * 从金三获取出口企业户数
     * @param swjgDm 税务机关代码
     * @return
     */
    Long countCkqyhsFromJs(@Param("swjgDm") String swjgDm);

    /**
     * 从便捷退税获取出口企业户数
     * @param swjgDm
     * @return
     */
    Long countCkqyhsFromBjts(@Param("swjgDm") String swjgDm, @Param("dbUserTssh") String dbUserTssh);

    /**
     * 从金三获取本年累计的退(免)税额
     * @param swjgDm 税务机关代码
     * @return
     */
    SzhJcxx getTseBnljFromJs(@Param("swjgDm") String swjgDm);

    /**
     * 从tl_tssh获取免抵退税额截止昨天的本年累计数
     * @param swjgDm 税务机关代码
     * @return 抵退税额截止昨天的本年累计数
     */
    BigDecimal getMdtselj(@Param("swjgDm") String swjgDm, @Param("dbUserTssh") String dbUserTssh);

    /**
     * 从金三获取备案信息数据
     * @param swjgDm 税务机关代码
     * @param op 操作  add:新增  del:注销 modify:变更
     * @return
     */
    Long countBaxxFromJs(@Param("swjgDm") String swjgDm,@Param("op") String op);

    /**
     * 获取商品分布情况列表
     * @param swjgDm 税务机关代码
     * @return
     */
    List<TjbbSpfbqk> tjbbSpfbqkList(@Param("swjgDm") String swjgDm);

    /**
     * 获取海关分布情况列表
     * @param swjgDm 税务机关代码
     * @return
     */
    List<TjbbHgfbqk> tjbbHgfbqkList(@Param("swjgDm") String swjgDm);

    /**
     * 获取监管方式情况列表
     * @param swjgDm 税务机关代码
     * @return
     */
    List<TjbbJgfsqk> tjbbJgfsqkList(@Param("swjgDm") String swjgDm);

    /**
     * 获取贸易国家分布情况列表
     * @param swjgDm 税务机关代码
     * @return
     */
    List<TjbbMygjfbqk> tjbbMygjfbqkList(@Param("swjgDm") String swjgDm);

}