package com.tl.bjts.swgl.glfw.service.impl;

import com.tl.bjts.swgl.glfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.service.CommonQuerySevice;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-13
 * 描述：     直连数据库的方式查询数据
 */
@Service("jdbcCommonQuerySevice")
public class JDBCCommonQuerySevice<T,K> implements CommonQuerySevice<T,K> {
    private Logger LOGGER = LoggerFactory.getLogger(this.getClass());
    private static final ThreadLocal<SqlSession> localSqlSession = new ThreadLocal();
    @Autowired
    private SqlSessionFactory sqlSessionFactory;


    private T select(K k,String sqid,String dataSource){

        MultipleDataSourceHolder.setDBType(dataSource);
        SqlSession sqlSession=localSqlSession.get();
        try {
            if (sqlSession==null){
                sqlSession=sqlSessionFactory.openSession();
            }
            return sqlSession.selectOne(sqid,k);
        }catch (Exception e){
            LOGGER.error("查询数据源"  + dataSource + "执行sql执行出错 :{}",e);
            throw new BusinessException("服务异常，请稍后再试");
        }finally {

            if (sqlSession!=null){
                sqlSession.close();
                localSqlSession.remove();
            }
            MultipleDataSourceHolder.clearDBType();
        }

    }


    private List<T> selectList(K k, String sqid,String dataSource){
        MultipleDataSourceHolder.setDBType(dataSource);
        SqlSession sqlSession=localSqlSession.get();
        try {
            if (sqlSession==null){
                sqlSession=sqlSessionFactory.openSession();
            }
            return sqlSession.selectList(sqid,k);
        }catch (Exception e){
            LOGGER.error("查询数据源"  + dataSource + "执行sql执行出错 :{}",e);
            throw new BusinessException("服务异常，请稍后再试");
        }finally {

            if (sqlSession!=null){
                sqlSession.close();
                localSqlSession.remove();
            }
            MultipleDataSourceHolder.clearDBType();
        }

    }


    /**
     *
     * @param k sqid
     * K:查询参数
     * sqid: 查询的sqid
     *
     * @return T: 返回值
     */
    @Override
    public T commonQuery(K k,String sqid,String dataSource) {
        if (StringUtils.isBlank(dataSource)){
            dataSource=MultipleDataSourceHolder.SHXT;
        }
        return select(k,sqid,dataSource);
    }

    @Override
    public List<T> commonQueryList(K k,String sqid,String dataSource) {
        if (StringUtils.isBlank(dataSource)){
            dataSource=MultipleDataSourceHolder.SHXT;
        }
        return selectList(k,sqid,dataSource);
    }

    @Override
    public List<T> commonQueryList(K k, String sqid) {
        return selectList(k,sqid,MultipleDataSourceHolder.SHXT);
    }


}
