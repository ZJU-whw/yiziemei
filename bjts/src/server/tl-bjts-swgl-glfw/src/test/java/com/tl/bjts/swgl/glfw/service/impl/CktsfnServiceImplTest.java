package com.tl.bjts.swgl.glfw.service.impl;

import com.tl.bjts.swgl.glfw.dao.FgSbCancelFxbMapper;
import com.tl.bjts.swgl.glfw.model.domain.FgSbCancelFxb;
import com.tl.bjts.swgl.glfw.service.CktsfnService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Created by THINK on 2020/1/15.
 */
@SpringBootTest
public class CktsfnServiceImplTest {

    @Autowired
    CktsfnService cktsfnService;

    @Autowired
    FgSbCancelFxbMapper fgSbCancelFxbMapper;
    @Test
    public void cktsfndzDz() throws Exception {
        FgSbCancelFxb fgSbCancelFxb=new FgSbCancelFxb();
        fgSbCancelFxb.setCpcode("1");
        fgSbCancelFxb.setPzlx("1");
        fgSbCancelFxb.setPzhm("23");
        fgSbCancelFxb.setFxFlag("3");
        FgSbCancelFxb fgSbCancelFxb1=fgSbCancelFxbMapper.selectByPrimaryKey(fgSbCancelFxb);
//        System.out.println(fgSbCancelFxb1);
        cktsfnService.fnxxcx4cksync();
    }

}