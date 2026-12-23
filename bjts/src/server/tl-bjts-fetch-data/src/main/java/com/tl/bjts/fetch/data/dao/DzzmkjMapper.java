package com.tl.bjts.fetch.data.dao;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * 作者:     likun
 * 创建时间： 2019-09-10
 * 描述：  电子证明开具mapper
 */
@Repository
public interface DzzmkjMapper {
    /**
     * 代理出口证明（主表)查询
     * @param paramMap
     * @return
     */
    List<Map> dlckzmMainSelect(Map paramMap);

    /**
     * 代理出口证明（子表)查询
     * @param paramMap
     * @return
     */
    List<Map> dlckzmSubSelect(Map paramMap);

    /**
     * 代理出口证明（主表)查询--根据uuid查询
     * @param paramMap
     * @return
     */
    List<Map> dlckzmMainOneSelect(Map paramMap);

    /**
     * 代理进口证明（主表)查询
     * @param paramMap
     * @return
     */
    List<Map> dljkzmMainSelect(Map paramMap);

    /**
     * 代理进口证明（子表)查询
     * @param paramMap
     * @return
     */
    List<Map> dljkzmSubSelect(Map paramMap);

    /**
     * 代理进口证明（主表)查询--根据uuid查询
     * @param paramMap
     * @return
     */
    List<Map> dljkzmMainOneSelect(Map paramMap);

    /**
     * 委托出口货物证明（主表)查询
     * @param paramMap
     * @return
     */
    List<Map> wtckhwzmMainSelect(Map paramMap);

    /**
     * 委托出口货物证明（子表)查询
     * @param paramMap
     * @return
     */
    List<Map> wtckhwzmSubSelect(Map paramMap);

    /**
     * 委托出口货物证明（主表)查询--根据uuid查询
     * @param paramMap
     * @return
     */
    List<Map> wtckhwzmMainOneSelect(Map paramMap);

    /**
     * 出口转内销证明（主表)查询
     * @param paramMap
     * @return
     */
    List<Map> ckznxzmMainSelect(Map paramMap);

    /**
     * 出口转内销证明（子表)查询
     * @param paramMap
     * @return
     */
    List<Map> ckznxzmSubSelect(Map paramMap);

    /**
     * 出口转内销证明（子表)统计查询
     * @param paramMap
     * @return
     */
    List<Map> ckznxzmSubTotalSelect(Map paramMap);

    /**
     * 出口转内销证明（主表)查询--根据uuid查询
     * @param paramMap
     * @return
     */
    List<Map> ckznxzmMainOneSelect(Map paramMap);

    /**
     * 来料加工免税证明（主表)查询
     * @param paramMap
     * @return
     */
    List<Map> lljgmszmMainSelect(Map paramMap);

    /**
     * 来料加工免税证明（子表)查询
     * @param paramMap
     * @return
     */
    List<Map> lljgmszmSubSelect(Map paramMap);

    /**
     * 委来料加工免税证明（主表)查询--根据uuid查询
     * @param paramMap
     * @return
     */
    List<Map> lljgmszmMainOneSelect(Map paramMap);

    /**
     * 准予免税购进出口卷烟证明（主表)查询
     * @param paramMap
     * @return
     */
    List<Map> msgjckyyzmMainSelect(Map paramMap);

    /**
     * 准予免税购进出口卷烟证明（子表)查询
     * @param paramMap
     * @return
     */
    List<Map> msgjckyyzmSubSelect(Map paramMap);

    /**
     * 准予免税购进出口卷烟证明（主表)查询--根据uuid查询
     * @param paramMap
     * @return
     */
    List<Map> msgjckyyzmMainOneSelect(Map paramMap);

    /**
     * 出口卷烟已免税证明（主表)查询
     * @param paramMap
     * @return
     */
    List<Map> ckjyymszmMainSelect(Map paramMap);

    /**
     * 出口卷烟已免税证明（子表)查询
     * @param paramMap
     * @return
     */
    List<Map> ckjyymszmSubSelect(Map paramMap);

    /**
     * 出口卷烟已免税证明（主表)查询--根据uuid查询
     * @param paramMap
     * @return
     */
    List<Map> ckjyymszmMainOneSelect(Map paramMap);

    /**
     * 退运补税证明（主表)查询
     * @param paramMap
     * @return
     */
    List<Map> tybszmMainSelect(Map paramMap);

    /**
     * 退运补税证明（主表)查询--根据uuid查询
     * @param paramMap
     * @return
     */
    List<Map> tybszmMainOneSelect(Map paramMap);

    /**
     * 获取出具人
     * @param lcslid
     * @return
     */
    String selectFsr(@Param("lcslid") String lcslid);

    String selectCjrmc(@Param("cjr") String cjr);
}
