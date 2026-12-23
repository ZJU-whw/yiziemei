package com.tl.bjts.swgl.dzba.service;

import com.tl.bjts.swgl.dzba.SwglDzbaApplication;
import com.tl.bjts.swgl.dzba.model.dto.interchange.NsrsbhDTO;
import com.tl.bjts.swgl.dzba.service.impl.TaskServiceImpl;
import com.tl.common.ext.utils.GsonUtils;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author : likun
 * @description : 金三系统中用户登记信息服务测试类
 * @date : 2024/12/10 17:45
 */
@SpringBootTest(classes = SwglDzbaApplication.class)
public class ShxtDjxxServiceTest {
    @Autowired
    private TaskServiceImpl taskService;
    /**
     * 清除文件测试
     * @throws Exception
     */
    @Test
    public void getUserTest() throws Exception {
        NsrsbhDTO dto = new NsrsbhDTO();
        dto.setNsrsbh("91330100762016826N");
        String content = GsonUtils.getDefaultGson().toJson(dto);
        String result = taskService.getUser("91330100762016826N", content);
        System.out.print(result);
    }
}
