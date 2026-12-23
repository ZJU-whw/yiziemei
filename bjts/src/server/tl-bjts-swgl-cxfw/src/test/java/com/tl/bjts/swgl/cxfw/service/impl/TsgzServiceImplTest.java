package com.tl.bjts.swgl.cxfw.service.impl;


import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

import java.util.Arrays;

import static com.tl.bjts.swgl.cxfw.utils.TlConst.TSGZ_SCHEDULE_FAST;

/**
 * @Author whg
 * @create 2023/6/12 9:50
 * @description：
 */
@SpringBootTest
public class TsgzServiceImplTest{

    @Resource
    private TsgzServiceImpl tsgzService;

    @Test
    public void testCollectData() {
        tsgzService.collectData(TSGZ_SCHEDULE_FAST);
    }

    /**
     * 收集数据“首页-退免税办理情况”
     *
     */
    @Test
    public void collectA(){
        tsgzService.collectData(Arrays.asList("2,2,2,2,2,2,1".split(",")),
                "13300000000","1");
    }
}