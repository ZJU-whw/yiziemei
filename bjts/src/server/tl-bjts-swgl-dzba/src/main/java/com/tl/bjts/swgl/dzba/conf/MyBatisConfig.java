package com.tl.bjts.swgl.dzba.conf;

import com.alibaba.druid.pool.DruidDataSourceFactory;
import com.alibaba.druid.wall.WallConfig;
import com.alibaba.druid.wall.WallFilter;
import com.tl.bjts.swgl.dzba.datasource.MultipleDataSource;
import com.tl.bjts.swgl.dzba.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import org.apache.ibatis.mapping.DatabaseIdProvider;
import org.apache.ibatis.mapping.VendorDatabaseIdProvider;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.type.JdbcType;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.core.env.Environment;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.util.StringUtils;
import tk.mybatis.spring.annotation.MapperScan;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;

/**
 * 说明：${DESCRIPTION}
 * 作者：王兆阳
 * 日期：2017-05-04
 **/
@Configuration
@MapperScan(basePackages = "com.tl.bjts.swgl.dzba.dao")
@ConfigurationProperties
@EnableTransactionManagement
public class MyBatisConfig {
    @Autowired
    Environment env;
    @Autowired
    WallFilter wallFilter;

    public DataSource getDataSource() throws Exception{
        Properties properties = new Properties();
        properties.setProperty(DruidDataSourceFactory.PROP_DRIVERCLASSNAME,env.getProperty("jdbc.driverClassName"));
        properties.setProperty(DruidDataSourceFactory.PROP_URL,env.getProperty("jdbc.url"));
        properties.setProperty(DruidDataSourceFactory.PROP_USERNAME,env.getProperty("jdbc.username"));
        properties.setProperty(DruidDataSourceFactory.PROP_PASSWORD,env.getProperty("jdbc.password"));
        properties.setProperty(DruidDataSourceFactory.PROP_FILTERS,env.getProperty("jdbc.filters"));

        properties.setProperty(DruidDataSourceFactory.PROP_MAXWAIT,env.getProperty("jdbc.maxWait","60000"));
        properties.setProperty(DruidDataSourceFactory.PROP_MAXACTIVE,env.getProperty("jdbc.maxActive","8"));
        properties.setProperty(DruidDataSourceFactory.PROP_INITIALSIZE,env.getProperty("jdbc.initialSize","1"));
        properties.setProperty(DruidDataSourceFactory.PROP_MINIDLE,env.getProperty("jdbc.minIdle","1"));
        //配置间隔多久才进行一次检测，检测需要关闭的空闲连接，单位是毫秒
        properties.setProperty(DruidDataSourceFactory.PROP_TIMEBETWEENEVICTIONRUNSMILLIS,env.getProperty("jdbc.timeBetweenEvictionRunsMillis","60000"));
        // 配置一个连接在池中最小生存的时间，单位是毫秒
        properties.setProperty(DruidDataSourceFactory.PROP_MINEVICTABLEIDLETIMEMILLIS,env.getProperty("jdbc.minEvictableIdleTimeMillis","300000"));

            /*
            Oracle	select 1 from dual
            MySql	select 1
            postgresql	select version()
            */
        properties.setProperty(DruidDataSourceFactory.PROP_VALIDATIONQUERY,env.getProperty("jdbc.validationQuery","select 1 from dual"));
        properties.setProperty(DruidDataSourceFactory.PROP_TESTONBORROW,env.getProperty("jdbc.testOnBorrow","false"));
        properties.setProperty(DruidDataSourceFactory.PROP_TESTONRETURN,env.getProperty("jdbc.testOnReturn","false"));
        properties.setProperty(DruidDataSourceFactory.PROP_TESTWHILEIDLE,env.getProperty("jdbc.testWhileIdle","true"));
            /*
            打开PSCache，并且指定每个连接上PSCache的大小
            Oracle，则把poolPreparedStatements配置为true，mysql可以配置为false
             */
        properties.setProperty(DruidDataSourceFactory.PROP_POOLPREPAREDSTATEMENTS,env.getProperty("jdbc.poolPreparedStatements","true"));
        properties.setProperty(DruidDataSourceFactory.PROP_MAXOPENPREPAREDSTATEMENTS,env.getProperty("jdbc.maxPoolPreparedStatementPerConnectionSize","20"));

        return DruidDataSourceFactory.createDataSource(properties);
    }

    //金三系统
    public DataSource getJsxtDataSource() throws Exception{
        Properties properties = new Properties();
        properties.setProperty(DruidDataSourceFactory.PROP_DRIVERCLASSNAME,env.getProperty("jsxt.jdbc.driverClassName"));
        properties.setProperty(DruidDataSourceFactory.PROP_URL,env.getProperty("jsxt.jdbc.url"));
        properties.setProperty(DruidDataSourceFactory.PROP_USERNAME,env.getProperty("jsxt.jdbc.username"));
        properties.setProperty(DruidDataSourceFactory.PROP_PASSWORD,env.getProperty("jsxt.jdbc.password"));
        properties.setProperty(DruidDataSourceFactory.PROP_FILTERS,env.getProperty("jsxt.jdbc.filters"));

        properties.setProperty(DruidDataSourceFactory.PROP_MAXWAIT,env.getProperty("jsxt.maxWait","60000"));
        properties.setProperty(DruidDataSourceFactory.PROP_MAXACTIVE,env.getProperty("jsxt.maxActive","8"));
        properties.setProperty(DruidDataSourceFactory.PROP_INITIALSIZE,env.getProperty("jsxt.initialSize","1"));
        properties.setProperty(DruidDataSourceFactory.PROP_MINIDLE,env.getProperty("jsxt.minIdle","1"));
        //配置间隔多久才进行一次检测，检测需要关闭的空闲连接，单位是毫秒
        properties.setProperty(DruidDataSourceFactory.PROP_TIMEBETWEENEVICTIONRUNSMILLIS,env.getProperty("jsxt.timeBetweenEvictionRunsMillis","60000"));
        properties.setProperty(DruidDataSourceFactory.PROP_MINEVICTABLEIDLETIMEMILLIS,env.getProperty("jsxt.minEvictableIdleTimeMillis","300000"));

            /*
            Oracle	select 1 from dual
            MySql	select 1
            postgresql	select version()
            */
        properties.setProperty(DruidDataSourceFactory.PROP_VALIDATIONQUERY,env.getProperty("jsxt.validationQuery","select 1 from dual"));
        properties.setProperty(DruidDataSourceFactory.PROP_TESTWHILEIDLE,env.getProperty("jsxt.testWhileIdle","true"));
        properties.setProperty(DruidDataSourceFactory.PROP_TESTONBORROW,env.getProperty("jsxt.testOnBorrow","false"));
        properties.setProperty(DruidDataSourceFactory.PROP_TESTONRETURN,env.getProperty("jsxt.testOnReturn","false"));

            /*
            打开PSCache，并且指定每个连接上PSCache的大小
            Oracle，则把poolPreparedStatements配置为true，mysql可以配置为false
             */
        properties.setProperty(DruidDataSourceFactory.PROP_POOLPREPAREDSTATEMENTS,env.getProperty("jsxt.poolPreparedStatements","true"));
        properties.setProperty(DruidDataSourceFactory.PROP_MAXOPENPREPAREDSTATEMENTS,env.getProperty("jsxt.maxPoolPreparedStatementPerConnectionSize","20"));

        return DruidDataSourceFactory.createDataSource(properties);
    }

    /**
     * 审核助手数据源(oralce)
     * @return
     */
    public DataSource getShzsDataSource() throws Exception{
        Properties properties = new Properties();
        properties.setProperty(DruidDataSourceFactory.PROP_DRIVERCLASSNAME,env.getProperty("shzs.jdbc.driverClassName"));
        properties.setProperty(DruidDataSourceFactory.PROP_URL,env.getProperty("shzs.jdbc.url"));
        properties.setProperty(DruidDataSourceFactory.PROP_USERNAME,env.getProperty("shzs.jdbc.username"));
        properties.setProperty(DruidDataSourceFactory.PROP_PASSWORD,env.getProperty("shzs.jdbc.password"));
        properties.setProperty(DruidDataSourceFactory.PROP_FILTERS,env.getProperty("shzs.jdbc.filters"));

        properties.setProperty(DruidDataSourceFactory.PROP_MAXWAIT,env.getProperty("jdbc.maxWait","60000"));
        properties.setProperty(DruidDataSourceFactory.PROP_MAXACTIVE,env.getProperty("jdbc.maxActive","8"));
        properties.setProperty(DruidDataSourceFactory.PROP_INITIALSIZE,env.getProperty("jdbc.initialSize","4"));
        properties.setProperty(DruidDataSourceFactory.PROP_MINIDLE,env.getProperty("jdbc.minIdle","3"));
        //配置间隔多久才进行一次检测，检测需要关闭的空闲连接，单位是毫秒
        properties.setProperty(DruidDataSourceFactory.PROP_TIMEBETWEENEVICTIONRUNSMILLIS,env.getProperty("jdbc.timeBetweenEvictionRunsMillis","60000"));
        properties.setProperty(DruidDataSourceFactory.PROP_MINEVICTABLEIDLETIMEMILLIS,env.getProperty("jdbc.minEvictableIdleTimeMillis","300000"));

            /*
            Oracle	select 1 from dual
            MySql	select 1
            postgresql	select version()
            */
        properties.setProperty(DruidDataSourceFactory.PROP_VALIDATIONQUERY,env.getProperty("jdbc.validationQuery","select 1 from dual"));
        properties.setProperty(DruidDataSourceFactory.PROP_TESTWHILEIDLE,env.getProperty("jdbc.testWhileIdle","true"));
        properties.setProperty(DruidDataSourceFactory.PROP_TESTONBORROW,env.getProperty("jdbc.testOnBorrow","false"));
        properties.setProperty(DruidDataSourceFactory.PROP_TESTONRETURN,env.getProperty("jdbc.name","false"));
        properties.setProperty(DruidDataSourceFactory.PROP_TESTWHILEIDLE,env.getProperty("jdbc.testWhileIdle","true"));
            /*
            打开PSCache，并且指定每个连接上PSCache的大小
            Oracle，则把poolPreparedStatements配置为true，mysql可以配置为false
             */
        properties.setProperty(DruidDataSourceFactory.PROP_POOLPREPAREDSTATEMENTS,env.getProperty("jdbc.poolPreparedStatements","false"));
        properties.setProperty(DruidDataSourceFactory.PROP_MAXOPENPREPAREDSTATEMENTS,env.getProperty("jdbc.maxPoolPreparedStatementPerConnectionSize","20"));
        return DruidDataSourceFactory.createDataSource(properties);
    }

    /**
     * 数字电票查询库
     * @return
     * @throws Exception
     */
    public DataSource getSzdpDataSource() throws Exception{
        Properties properties = new Properties();
        properties.setProperty(DruidDataSourceFactory.PROP_DRIVERCLASSNAME,env.getProperty("szdp.jdbc.driverClassName"));
        properties.setProperty(DruidDataSourceFactory.PROP_URL,env.getProperty("szdp.jdbc.url"));
        properties.setProperty(DruidDataSourceFactory.PROP_USERNAME,env.getProperty("szdp.jdbc.username"));
        properties.setProperty(DruidDataSourceFactory.PROP_PASSWORD,env.getProperty("szdp.jdbc.password"));
        properties.setProperty(DruidDataSourceFactory.PROP_FILTERS,env.getProperty("szdp.jdbc.filters"));

        properties.setProperty(DruidDataSourceFactory.PROP_MAXWAIT,env.getProperty("jdbc.maxWait","60000"));
        properties.setProperty(DruidDataSourceFactory.PROP_MAXACTIVE,env.getProperty("jdbc.maxActive","8"));
        properties.setProperty(DruidDataSourceFactory.PROP_INITIALSIZE,env.getProperty("jdbc.initialSize","4"));
        properties.setProperty(DruidDataSourceFactory.PROP_MINIDLE,env.getProperty("jdbc.minIdle","3"));
        //配置间隔多久才进行一次检测，检测需要关闭的空闲连接，单位是毫秒
        properties.setProperty(DruidDataSourceFactory.PROP_TIMEBETWEENEVICTIONRUNSMILLIS,env.getProperty("jdbc.timeBetweenEvictionRunsMillis","60000"));
        properties.setProperty(DruidDataSourceFactory.PROP_MINEVICTABLEIDLETIMEMILLIS,env.getProperty("jdbc.minEvictableIdleTimeMillis","300000"));

            /*
            Oracle	select 1 from dual
            MySql	select 1
            postgresql	select version()
            */
        properties.setProperty(DruidDataSourceFactory.PROP_VALIDATIONQUERY,env.getProperty("jdbc.validationQuery","select 1 from dual"));
        properties.setProperty(DruidDataSourceFactory.PROP_TESTWHILEIDLE,env.getProperty("jdbc.testWhileIdle","true"));
        properties.setProperty(DruidDataSourceFactory.PROP_TESTONBORROW,env.getProperty("jdbc.testOnBorrow","false"));
        properties.setProperty(DruidDataSourceFactory.PROP_TESTONRETURN,env.getProperty("jdbc.name","false"));
        properties.setProperty(DruidDataSourceFactory.PROP_TESTWHILEIDLE,env.getProperty("jdbc.testWhileIdle","true"));
            /*
            打开PSCache，并且指定每个连接上PSCache的大小
            Oracle，则把poolPreparedStatements配置为true，mysql可以配置为false
             */
        properties.setProperty(DruidDataSourceFactory.PROP_POOLPREPAREDSTATEMENTS,env.getProperty("jdbc.poolPreparedStatements","false"));
        properties.setProperty(DruidDataSourceFactory.PROP_MAXOPENPREPAREDSTATEMENTS,env.getProperty("jdbc.maxPoolPreparedStatementPerConnectionSize","20"));
        return DruidDataSourceFactory.createDataSource(properties);
    }

    /**
     * 电子底账查询库
     * @return
     * @throws Exception
     */
    public DataSource getDzdzDataSource() throws Exception{
        Properties properties = new Properties();
        properties.setProperty(DruidDataSourceFactory.PROP_DRIVERCLASSNAME,env.getProperty("dzdz.jdbc.driverClassName"));
        properties.setProperty(DruidDataSourceFactory.PROP_URL,env.getProperty("dzdz.jdbc.url"));
        properties.setProperty(DruidDataSourceFactory.PROP_USERNAME,env.getProperty("dzdz.jdbc.username"));
        properties.setProperty(DruidDataSourceFactory.PROP_PASSWORD,env.getProperty("dzdz.jdbc.password"));
        properties.setProperty(DruidDataSourceFactory.PROP_FILTERS,env.getProperty("dzdz.jdbc.filters"));

        properties.setProperty(DruidDataSourceFactory.PROP_MAXWAIT,env.getProperty("jdbc.maxWait","60000"));
        properties.setProperty(DruidDataSourceFactory.PROP_MAXACTIVE,env.getProperty("jdbc.maxActive","8"));
        properties.setProperty(DruidDataSourceFactory.PROP_INITIALSIZE,env.getProperty("jdbc.initialSize","4"));
        properties.setProperty(DruidDataSourceFactory.PROP_MINIDLE,env.getProperty("jdbc.minIdle","3"));
        //配置间隔多久才进行一次检测，检测需要关闭的空闲连接，单位是毫秒
        properties.setProperty(DruidDataSourceFactory.PROP_TIMEBETWEENEVICTIONRUNSMILLIS,env.getProperty("jdbc.timeBetweenEvictionRunsMillis","60000"));
        properties.setProperty(DruidDataSourceFactory.PROP_MINEVICTABLEIDLETIMEMILLIS,env.getProperty("jdbc.minEvictableIdleTimeMillis","300000"));

            /*
            Oracle	select 1 from dual
            MySql	select 1
            postgresql	select version()
            */
        properties.setProperty(DruidDataSourceFactory.PROP_VALIDATIONQUERY,env.getProperty("jdbc.validationQuery","select 1 from dual"));
        properties.setProperty(DruidDataSourceFactory.PROP_TESTWHILEIDLE,env.getProperty("jdbc.testWhileIdle","true"));
        properties.setProperty(DruidDataSourceFactory.PROP_TESTONBORROW,env.getProperty("jdbc.testOnBorrow","false"));
        properties.setProperty(DruidDataSourceFactory.PROP_TESTONRETURN,env.getProperty("jdbc.name","false"));
        properties.setProperty(DruidDataSourceFactory.PROP_TESTWHILEIDLE,env.getProperty("jdbc.testWhileIdle","true"));
            /*
            打开PSCache，并且指定每个连接上PSCache的大小
            Oracle，则把poolPreparedStatements配置为true，mysql可以配置为false
             */
        properties.setProperty(DruidDataSourceFactory.PROP_POOLPREPAREDSTATEMENTS,env.getProperty("jdbc.poolPreparedStatements","false"));
        properties.setProperty(DruidDataSourceFactory.PROP_MAXOPENPREPAREDSTATEMENTS,env.getProperty("jdbc.maxPoolPreparedStatementPerConnectionSize","20"));
        return DruidDataSourceFactory.createDataSource(properties);
    }

    public DataSource getTltsshDataSource() throws Exception{
        Properties properties = new Properties();
        properties.setProperty(DruidDataSourceFactory.PROP_DRIVERCLASSNAME,env.getProperty("tltssh.jdbc.driverClassName"));
        properties.setProperty(DruidDataSourceFactory.PROP_URL,env.getProperty("tltssh.jdbc.url"));
        properties.setProperty(DruidDataSourceFactory.PROP_USERNAME,env.getProperty("tltssh.jdbc.username"));
        properties.setProperty(DruidDataSourceFactory.PROP_PASSWORD,env.getProperty("tltssh.jdbc.password"));
        properties.setProperty(DruidDataSourceFactory.PROP_FILTERS,env.getProperty("tltssh.jdbc.filters"));

        properties.setProperty(DruidDataSourceFactory.PROP_MAXWAIT,env.getProperty("jdbc.maxWait","60000"));
        properties.setProperty(DruidDataSourceFactory.PROP_MAXACTIVE,env.getProperty("jdbc.maxActive","15"));
        properties.setProperty(DruidDataSourceFactory.PROP_INITIALSIZE,env.getProperty("jdbc.initialSize","1"));
        properties.setProperty(DruidDataSourceFactory.PROP_MINIDLE,env.getProperty("jdbc.minIdle","1"));
        //配置间隔多久才进行一次检测，检测需要关闭的空闲连接，单位是毫秒
        properties.setProperty(DruidDataSourceFactory.PROP_TIMEBETWEENEVICTIONRUNSMILLIS,env.getProperty("jdbc.timeBetweenEvictionRunsMillis","60000"));
        properties.setProperty(DruidDataSourceFactory.PROP_MINEVICTABLEIDLETIMEMILLIS,env.getProperty("jdbc.minEvictableIdleTimeMillis","300000"));

           /*
            Oracle	select 1 from dual
            MySql	select 1
            postgresql	select version()
            */
        properties.setProperty(DruidDataSourceFactory.PROP_VALIDATIONQUERY,env.getProperty("jdbc.validationQuery","select 1 from dual"));
        properties.setProperty(DruidDataSourceFactory.PROP_TESTWHILEIDLE,env.getProperty("jdbc.testWhileIdle","true"));
        properties.setProperty(DruidDataSourceFactory.PROP_TESTONBORROW,env.getProperty("jdbc.testOnBorrow","false"));
        properties.setProperty(DruidDataSourceFactory.PROP_TESTONRETURN,env.getProperty("dbc.testOnReturn","false"));

            /*
            打开PSCache，并且指定每个连接上PSCache的大小
            Oracle，则把poolPreparedStatements配置为true，mysql可以配置为false
             */
        properties.setProperty(DruidDataSourceFactory.PROP_POOLPREPAREDSTATEMENTS,env.getProperty("jdbc.poolPreparedStatements","true"));
        properties.setProperty(DruidDataSourceFactory.PROP_MAXOPENPREPAREDSTATEMENTS,env.getProperty("jdbc.maxPoolPreparedStatementPerConnectionSize","20"));

        return DruidDataSourceFactory.createDataSource(properties);
    }


    @Bean(name = "multds")
    MultipleDataSource multipleDataSource()  throws Exception{
        MultipleDataSource multipleDataSource = new MultipleDataSource();
        Map<String,DataSource> dataSourceMap = new HashMap<>();
        dataSourceMap.put(MultipleDataSourceHolder.JDGL,getDataSource());
        dataSourceMap.put(MultipleDataSourceHolder.JSXT,getJsxtDataSource());
        dataSourceMap.put(MultipleDataSourceHolder.SHZS,getShzsDataSource());
        dataSourceMap.put(MultipleDataSourceHolder.TLTSSH,getTltsshDataSource());
        MultipleDataSourceHolder.dataSourceIds.add(MultipleDataSourceHolder.JDGL);
        MultipleDataSourceHolder.dataSourceIds.add(MultipleDataSourceHolder.JSXT);
        MultipleDataSourceHolder.dataSourceIds.add(MultipleDataSourceHolder.SHZS);
        MultipleDataSourceHolder.dataSourceIds.add(MultipleDataSourceHolder.TLTSSH);

        /**
         *  如果开启电子底账和数电数据源，则初始化相关数据源
         *  1、浙江环境开启，深圳环境不开启
         */
        if (Objects.equals(TlConstUtil.WHETHER_YES, env.getProperty("app.DzdzSzdpNeed","Y"))) {
            dataSourceMap.put(MultipleDataSourceHolder.SZDP,getSzdpDataSource());
            dataSourceMap.put(MultipleDataSourceHolder.DZDZ,getDzdzDataSource());
            MultipleDataSourceHolder.dataSourceIds.add(MultipleDataSourceHolder.SZDP);
            MultipleDataSourceHolder.dataSourceIds.add(MultipleDataSourceHolder.DZDZ);
        }
        multipleDataSource.setTargetDataSources(dataSourceMap);
        return multipleDataSource;
    }

    /**
     * 多类型数据库源切换支持，目前支持Mysql\Pgsql\oracle
     * @return
     */
    @Bean
    public DatabaseIdProvider getDatabaseIdProvider(){
        DatabaseIdProvider databaseIdProvider = new VendorDatabaseIdProvider();
        Properties properties = new Properties();
        properties.setProperty("Oracle","oracle");
        properties.setProperty("MySQL","mysql");
        properties.setProperty("PostgreSQL","pgsql");
        databaseIdProvider.setProperties(properties);
        return databaseIdProvider;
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
        //支持多数据源库切换
        bean.setDatabaseIdProvider(getDatabaseIdProvider());
        String mapper = env.getProperty("mybatis.mapper-locations");
        if (!StringUtils.isEmpty(mapper)){
            bean.setMapperLocations(new PathMatchingResourcePatternResolver().getResources(mapper));
        }
        // 此处待定
        org.apache.ibatis.session.Configuration configuration=new org.apache.ibatis.session.Configuration();
        configuration.setJdbcTypeForNull(JdbcType.NULL);
        bean.setConfiguration(configuration);
        return bean.getObject();
    }

    @Bean
    public WallFilter wallFilter(){
        WallFilter wallFilter=new WallFilter();
        wallFilter.setConfig(wallConfig());
        return  wallFilter;
    }
    @Bean
    public WallConfig wallConfig(){
        WallConfig config =new WallConfig();
        config.setMultiStatementAllow(true);//允许一次执行多条语句
        config.setNoneBaseStatementAllow(true);//允许非基本语句的其他语句
        return config;
    }
}
