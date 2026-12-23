package com.tl.bjts.swgl.dzba.service;

import com.tl.bjts.swgl.dzba.SwglDzbaApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @描述: 文件服务测试类
 * @作者: likun
 * @时间: 2021/9/18 11:50
 */
@SpringBootTest(classes = SwglDzbaApplication.class)
public class FileServiceImplTest {
    @Autowired
    IFileService fileService;

    /**
     * 清除文件测试
     * @throws Exception
     */
    @Test
    public void testFileClear() throws Exception{
        fileService.fileClear();
    }
}
