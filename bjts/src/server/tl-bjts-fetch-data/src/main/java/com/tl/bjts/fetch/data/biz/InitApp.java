package com.tl.bjts.fetch.data.biz;

import com.tl.common.conf.TLConfigManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;

/**
 * 说明：初始化配置,配置文件内容修改后最大10秒后更新
 * 作者：王兆阳
 * 日期：2017-05-23
 **/
public class InitApp {
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    Environment evn;

    public void init() {
        try {
            String confPath = evn.getProperty("conf.path","/home/tonlan/etc") ;
            if(!confPath.endsWith("/")){
                confPath = confPath.concat("/");
            }
            confPath = confPath.concat(evn.getProperty("spring.application.name")).concat(".ini");
            String confPackage = this.getClass().getPackage().getName();
            confPackage = confPackage.substring(0,confPackage.lastIndexOf('.')).concat(".conf");
            TLConfigManager.initializeConfig(confPath, confPackage);
            logger.info("init conf path:{}", confPath);

        } catch (Exception e) {
            logger.error("init conf failed.", e);
        }

        logger.info("init app success.");
    }
}
