package com.tl.bjts.swgl.glfw.biz;

import com.tl.bjts.swgl.glfw.conf.AppProperties;
import com.tl.common.conf.TLConfigManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * 说明：初始化配置,配置文件内容修改后最大10秒后更新
 * 作者：王兆阳
 * 日期：2017-05-23
 **/
@Component
public class InitApp {
    private Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    AppProperties appProperties;
    @Autowired
    Environment evn;

    public void init() {
        printConf(AppProperties.class, appProperties);
        initConf();
        logger.info("init app success.");
    }

    public void printConf(Class clazz, Object o) {
        //打印参数
        StringBuilder sb = new StringBuilder("***********************打印配置参数***********************\n");
        for (Field i : clazz.getDeclaredFields()) {
            Class<?> type = i.getType();
            Method method;
            String name = i.getName();
            if (type == boolean.class) {
                method = ReflectionUtils.findMethod(clazz, "is" + initStr(name));
            } else {
                method = ReflectionUtils.findMethod(clazz, "get" + initStr(name));
            }
            Object objRe = ReflectionUtils.invokeMethod(method, o);
            String format = String.format("%s=%s", name, objRe);
            sb.append(format);
            sb.append("\n");
        }
        String str = sb.toString();
        logger.info(str);
    }

    public static String initStr(String attr) {//如果第二个字母是大写，第一个字母不转大写
        boolean isUpperCase = Character.isUpperCase(attr.charAt(1));
        if (isUpperCase) {
            return attr;
        }
        return Character.toUpperCase(attr.charAt(0)) + attr.substring(1);
    }

    /**
     * 初始化本地配置文件
     */
    public void initConf() {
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
    }
}
