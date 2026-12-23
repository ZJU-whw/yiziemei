package com.tl.bjts.swgl.glfw.service;

import java.util.List;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-13
 * 描述：     通用查询接口
 */
public interface CommonQuerySevice<T,K> {

    /**
     * 审核系统通用查询方法
     * 注：一般使用审核系统 只会涉及到查询数据
     * k:查询参数
     * sqid: sqid
     * dataSource:使用的数据源
     */
    T commonQuery(K k,String sqid,String dataSource);

    /**
     * 审核系统通用查询方法
     * 注：一般使用审核系统 只会涉及到查询数据
     * k:查询参数
     * sqid: sqid
     * dataSource:使用的数据源
     */
    List<T> commonQueryList(K k, String sqid,String dataSource);



    /**
     * 审核系统通用查询方法
     * 注：一般使用审核系统 只会涉及到查询数据
     * k:查询参数
     * sqid: sqid
     * dataSource:使用的数据源
     */
    List<T> commonQueryList(K k, String sqid);
}
