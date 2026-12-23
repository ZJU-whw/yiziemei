package com.tl.bjts.swgl.glfw.service.impl;

import com.tl.bjts.swgl.general.model.logs.Xtczrz;
import com.tl.bjts.swgl.general.model.logs.Xttbrz;
import com.tl.bjts.swgl.general.service.LogUtilService;
import com.tl.bjts.swgl.general.util.ParamUtils;
import com.tl.common.utils.CryptManager;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;
import java.util.Calendar;

/**
 * 说明：生成系统日志（操作日志、同步日志）
 * 作者：李坤
 * 时间：3/3/20
 */
@SpringBootTest
public class XtrzServiceImplTest {
    private  final Logger logger = LoggerFactory.getLogger(XtrzServiceImplTest.class);
    @Autowired
    LogUtilService logUtilService;

    @Autowired
    AuthService authService;

    @Autowired
    Environment evn;


    /**
     * 通过rpc调用系统操作日志
     * @throws Exception
     */
    @Test
    public void rpcXtczrz() throws Exception {
//        String url = "http://localhost:20004/glfw/rpc/logs/xtczrz/insert";

        Xtczrz xtczrz = new Xtczrz(); //系统操作日志对象
        xtczrz.setFuncno("登陆1"); //功能
        xtczrz.setActno("登陆1"); //操作
        xtczrz.setLoglevel(ParamUtils.LOGLEVEL_E); //日志级别
        xtczrz.setLognr("不存在用户(2020-03-03)"); //日志内容
        logUtilService.rpcXtczrz(xtczrz,true);
//        logUtilService.rpcXtczrz(url,xtczrz,true);

    }

    /**
     * 通过rpc调用系统同步日志
     * @throws Exception
     */
    @Test
    public void rpcXttbrz() throws Exception {

        Xttbrz xttbrz = new Xttbrz();
        xttbrz.setSync_type("分类管理评定指标"); //同步类型
        xttbrz.setSync_obj("所有备案的企业"); //同步对象
        xttbrz.setLoglevel(ParamUtils.LOGLEVEL_I);//日志级别
        xttbrz.setLognr("成功(2020-03-03)");//日志内容
        logUtilService.rpcXttbrz(xttbrz,true);

    }

    /**
     * 获取
     * @throws Exception
     */
    @Test
    public void test() throws Exception {

//        String enPassword = "51a169090d8d7856809ecdd40dbf97b0";

//        PasswordManger.instance().

      //  System.out.println( PasswordManger.instance().encryptPassword("123456", "zt-soft"));

        ;
//        System.out.println(String.format("%%","19.234"));
     //   logger.info(String.format("%.2f",new BigDecimal("19")).concat("%"));
        Calendar date = Calendar.getInstance();
        logger.info( "当前年度：" + String.valueOf(date.get(Calendar.YEAR)));
        logger.info( "当前月份：" + String.valueOf(date.get(Calendar.MONTH)  + 1));

        logger.info( "补零：" +  String.format("%02d", 2));

        String key = "5b6df642899ef3b3c1c1b429e9ac3a0e";
        String src = "";
        byte[] tokenBytes = CryptManager.getIns().getTokenKey();
//        System.out.println("token:" + CryptManager.byteToHex(tokenBytes));
        CryptManager.byteToHex(CryptManager.getIns().des3Encrypt(src.getBytes("UTF-8"), CryptManager.hexToBytes(key)));

    }
}
