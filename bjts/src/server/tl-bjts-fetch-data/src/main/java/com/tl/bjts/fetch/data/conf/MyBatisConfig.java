package com.tl.bjts.fetch.data.conf;

import com.alibaba.druid.pool.DruidDataSourceFactory;
import com.tl.bjts.fetch.data.datasource.MultipleDataSource;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.util.StringUtils;
import tk.mybatis.spring.annotation.MapperScan;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/**
 * 说明：${DESCRIPTION}
 * 作者：王兆阳
 * 日期：2017-05-04
 **/
@Configuration
@EnableTransactionManagement
@MapperScan(basePackages = "com.tl.bjts.fetch.data.dao")
@ConfigurationProperties
public class MyBatisConfig {
    public Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    Environment env;

    @Autowired
    AppProperties appProperties;

    /**
     * 审核助手数据源
     * @return
     */
    public DataSource getDataSource() throws Exception{
        Properties properties = new Properties();
        properties.setProperty(DruidDataSourceFactory.PROP_DRIVERCLASSNAME,env.getProperty("jdbc.driverClassName"));
        properties.setProperty(DruidDataSourceFactory.PROP_URL,env.getProperty("jdbc.url"));
        properties.setProperty(DruidDataSourceFactory.PROP_USERNAME,env.getProperty("jdbc.username"));
        properties.setProperty(DruidDataSourceFactory.PROP_PASSWORD,env.getProperty("jdbc.password"));
        properties.setProperty(DruidDataSourceFactory.PROP_FILTERS,env.getProperty("jdbc.filters"));

        //获取连接时最大等待时间，单位毫秒。配置了maxWait之后，缺省启用公平锁，并发效率会有所下降，如果需要可以通过配置useUnfairLock属性为true使用非公平锁。
        properties.setProperty(DruidDataSourceFactory.PROP_MAXWAIT,env.getProperty("jdbc.maxWait","60000"));
        //最大连接池数量  默认为8
        properties.setProperty(DruidDataSourceFactory.PROP_MAXACTIVE,env.getProperty("jdbc.maxActive","20"));
        //初始化时建立物理连接的个数。
        properties.setProperty(DruidDataSourceFactory.PROP_INITIALSIZE,env.getProperty("jdbc.initialSize","1"));
        //最小连接池数量
        properties.setProperty(DruidDataSourceFactory.PROP_MINIDLE,env.getProperty("jdbc.minIdle","1"));
        //配置间隔多久才进行一次检测，检测需要关闭的空闲连接，单位是毫秒
        // 1) Destroy线程会检测连接的间隔时间 2) testWhileIdle的判断依据，详细看testWhileIdle属性的说明
        properties.setProperty(DruidDataSourceFactory.PROP_TIMEBETWEENEVICTIONRUNSMILLIS,env.getProperty("jdbc.timeBetweenEvictionRunsMillis","60000"));
        // 配置一个连接在池中最小生存的时间，单位是毫秒
        properties.setProperty(DruidDataSourceFactory.PROP_MINEVICTABLEIDLETIMEMILLIS,env.getProperty("jdbc.minEvictableIdleTimeMillis","300000"));

            /*
            Oracle	select 1 from dual
            MySql	select 1
            postgresql	select version()
            */
        properties.setProperty(DruidDataSourceFactory.PROP_VALIDATIONQUERY,env.getProperty("jdbc.validationQuery","select 1 from dual"));
        //建议配置为true，不影响性能，并且保证安全性。申请连接的时候检测，如果空闲时间大于timeBetweenEvictionRunsMillis，执行validationQuery检测连接是否有效。
        properties.setProperty(DruidDataSourceFactory.PROP_TESTWHILEIDLE,env.getProperty("jdbc.testWhileIdle","true"));
        //申请连接时执行validationQuery检测连接是否有效，做了这个配置会降低性能。默认为true
        properties.setProperty(DruidDataSourceFactory.PROP_TESTONBORROW,env.getProperty("jdbc.testOnBorrow","false"));
        //归还连接时执行validationQuery检测连接是否有效，做了这个配置会降低性能  默认false
        properties.setProperty(DruidDataSourceFactory.PROP_TESTONRETURN,env.getProperty("jdbc.testOnReturn","false"));
        return DruidDataSourceFactory.createDataSource(properties);
    }


    /**
     * 审核系统数据源
     * @return
     */
    public DataSource getShxtDataSource() throws Exception{
        Properties properties = new Properties();
        properties.setProperty(DruidDataSourceFactory.PROP_DRIVERCLASSNAME,env.getProperty("shxt.jdbc.driverClassName"));
        properties.setProperty(DruidDataSourceFactory.PROP_URL,env.getProperty("shxt.jdbc.url"));
        properties.setProperty(DruidDataSourceFactory.PROP_USERNAME,env.getProperty("shxt.jdbc.username"));
        properties.setProperty(DruidDataSourceFactory.PROP_PASSWORD,env.getProperty("shxt.jdbc.password"));
        properties.setProperty(DruidDataSourceFactory.PROP_FILTERS,env.getProperty("shxt.jdbc.filters"));
        return DruidDataSourceFactory.createDataSource(properties);
    }

    /**
     * 金三系统数据源
     * @return
     */
    public DataSource getjsDataSource() throws Exception{
        Properties properties = new Properties();
        properties.setProperty(DruidDataSourceFactory.PROP_DRIVERCLASSNAME,env.getProperty("jsxt.jdbc.driverClassName"));
        properties.setProperty(DruidDataSourceFactory.PROP_URL,env.getProperty("jsxt.jdbc.url"));
        properties.setProperty(DruidDataSourceFactory.PROP_USERNAME,env.getProperty("jsxt.jdbc.username"));
        properties.setProperty(DruidDataSourceFactory.PROP_PASSWORD,env.getProperty("jsxt.jdbc.password"));
        properties.setProperty(DruidDataSourceFactory.PROP_FILTERS,env.getProperty("jsxt.jdbc.filters"));
        return DruidDataSourceFactory.createDataSource(properties);
    }


    /**
     * 电子底账系统数据源
     * @return
     */

    public DataSource getDzdzDataSource() throws Exception{
        Properties properties = new Properties();
        properties.setProperty(DruidDataSourceFactory.PROP_DRIVERCLASSNAME,env.getProperty("dzdz.jdbc.driverClassName"));
        properties.setProperty(DruidDataSourceFactory.PROP_URL,env.getProperty("dzdz.jdbc.url"));
        properties.setProperty(DruidDataSourceFactory.PROP_USERNAME,env.getProperty("dzdz.jdbc.username"));
        properties.setProperty(DruidDataSourceFactory.PROP_PASSWORD,env.getProperty("dzdz.jdbc.password"));
        properties.setProperty(DruidDataSourceFactory.PROP_FILTERS,env.getProperty("dzdz.jdbc.filters"));
        return DruidDataSourceFactory.createDataSource(properties);
    }

    public DataSource getSdDataSource() throws Exception{
        Properties properties = new Properties();
        properties.setProperty(DruidDataSourceFactory.PROP_DRIVERCLASSNAME,env.getProperty("sd.jdbc.driverClassName"));
        properties.setProperty(DruidDataSourceFactory.PROP_URL,env.getProperty("sd.jdbc.url"));
        properties.setProperty(DruidDataSourceFactory.PROP_USERNAME,env.getProperty("sd.jdbc.username"));
        properties.setProperty(DruidDataSourceFactory.PROP_PASSWORD,env.getProperty("sd.jdbc.password"));
        properties.setProperty(DruidDataSourceFactory.PROP_FILTERS,env.getProperty("sd.jdbc.filters"));
        return DruidDataSourceFactory.createDataSource(properties);
    }

    /**
     * 局端管理系统（新版）数据源
     * @return
     */

    public DataSource getDdglDataSource() throws Exception{
        Properties properties = new Properties();
        properties.setProperty(DruidDataSourceFactory.PROP_DRIVERCLASSNAME,env.getProperty("jdgl.jdbc.driverClassName"));
        properties.setProperty(DruidDataSourceFactory.PROP_URL,env.getProperty("jdgl.jdbc.url"));
        properties.setProperty(DruidDataSourceFactory.PROP_USERNAME,env.getProperty("jdgl.jdbc.username"));
        properties.setProperty(DruidDataSourceFactory.PROP_PASSWORD,env.getProperty("jdgl.jdbc.password"));
        properties.setProperty(DruidDataSourceFactory.PROP_FILTERS,env.getProperty("jdgl.jdbc.filters"));
        return DruidDataSourceFactory.createDataSource(properties);
    }

    @Bean(name = "multds")
    MultipleDataSource multipleDataSource()  throws Exception{
        MultipleDataSource multipleDataSource = new MultipleDataSource();
        Map<String,DataSource> dataSourceMap = new HashMap<>();



        dataSourceMap.put(MultipleDataSourceHolder.SHXT,getShxtDataSource());
        MultipleDataSourceHolder.dataSourceIds.add(MultipleDataSourceHolder.SHXT);


        dataSourceMap.put(MultipleDataSourceHolder.SHZS,getDataSource());
        MultipleDataSourceHolder.dataSourceIds.add(MultipleDataSourceHolder.SHZS);


        dataSourceMap.put(MultipleDataSourceHolder.JSXT,getjsDataSource());
        MultipleDataSourceHolder.dataSourceIds.add(MultipleDataSourceHolder.JSXT);

        if(appProperties.getDzdzRun()){
            dataSourceMap.put(MultipleDataSourceHolder.DZDZ,getDzdzDataSource());
            MultipleDataSourceHolder.dataSourceIds.add(MultipleDataSourceHolder.DZDZ);

            dataSourceMap.put(MultipleDataSourceHolder.SDXT,getSdDataSource());
            MultipleDataSourceHolder.dataSourceIds.add(MultipleDataSourceHolder.SDXT);
        }

        if(!appProperties.getPreTest()){
            dataSourceMap.put(MultipleDataSourceHolder.JDGL,getDdglDataSource());
            MultipleDataSourceHolder.dataSourceIds.add(MultipleDataSourceHolder.JDGL);
        }

        multipleDataSource.setTargetDataSources(dataSourceMap);
        return multipleDataSource;
    }

    /**
     * spring和MyBatis完美整合 会话工程类 省去配置映射文件
     * @return
     */
    @Bean
    public SqlSessionFactory sqlSessionFactory(DataSource multds) throws Exception{
        SqlSessionFactoryBean bean = new SqlSessionFactoryBean();
        bean.setDataSource(multds);
        bean.setTypeAliasesPackage(env.getProperty("mybatis.type-aliases-package"));
        String mapper = env.getProperty("mybatis.mapper-locations");
        if (!StringUtils.isEmpty(mapper)){
            bean.setMapperLocations(new PathMatchingResourcePatternResolver().getResources(mapper));
        }
        return bean.getObject();
    }
}
