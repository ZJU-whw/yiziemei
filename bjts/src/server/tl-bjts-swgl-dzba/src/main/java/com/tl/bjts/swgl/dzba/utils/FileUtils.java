package com.tl.bjts.swgl.dzba.utils;

import com.tl.bjts.swgl.dzba.service.impl.CommonService;
import com.tl.common.utils.DateTimeUtils;
import org.springframework.util.Base64Utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Date;

/**
 * 说明：文件操作工具
 * 作者：王兆阳
 * 日期：2019-08-20
 **/

public class FileUtils {
    public static String getFilePath(String rootpath,String title,String nsrsbh,Long fileid){
        if (!rootpath.endsWith("/")){
            rootpath += "/";
        }
        rootpath = rootpath.concat(DateTimeUtils.format(CommonService.getCurrentTime(),"yyyy.MM.dd")).concat("/")
                .concat(title).concat("_").concat(nsrsbh).concat("_").concat(String.valueOf(fileid));
        return rootpath;
    }
    public static int saveFileData(String filepath, String base64str) {
        FileOutputStream fos = null;
        int r =0;
        try {
            File file = new File(filepath);
            createFile(file);
            fos = new FileOutputStream(file);
            fos.write(Base64Utils.decodeFromString(base64str));
            fos.flush();
        } catch (Exception e) {
            e.printStackTrace();
            r = -1;
        }finally {
            try{
                if(fos != null){
                    fos.close();
                }
            }catch (IOException e){
                e.printStackTrace();
            }
            return r;
        }
    }

    //创建文件
    public static boolean createFile(File file) throws IOException {
        if (!file.exists()) {
            makeDir(file.getParentFile());
        }
        return file.createNewFile();
    }
    //创建目录
    public static void makeDir(File dir) {
        if (!dir.getParentFile().exists()) {
            makeDir(dir.getParentFile());
        }
        dir.mkdir();
    }

    // 计算文件的 MD5 值
    public static String getFileMD5(File file) {
        if(file == null){
            return null;
        }
        if (!file.isFile()) {
            return null;
        }
        MessageDigest digest = null;
        FileInputStream in = null;
        byte buffer[] = new byte[8192];
        int len;
        try {
            digest = MessageDigest.getInstance("MD5");
            in = new FileInputStream(file);
            while ((len = in.read(buffer)) != -1) {
                digest.update(buffer, 0, len);
            }
            BigInteger bigInt = new BigInteger(1, digest.digest());
            return bigInt.toString(16);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            try {
                in.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}