package com.tl.bjts.swgl.cxfw.controller;

import com.google.gson.Gson;
import com.tl.bjts.swgl.cxfw.SwglCxfwApplication;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.*;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

/**
 * @description Bizjy模块接口测试类
 * 用于本地测试便捷退税系统AI比对接口（Mock模式）
 * @author: mmf
 * @date: 2026-04-23
 **/
@SpringBootTest(classes = SwglCxfwApplication.class)
@RunWith(SpringRunner.class)
@AutoConfigureMockMvc
@EnableAutoConfiguration(exclude = {
        com.alibaba.druid.spring.boot.autoconfigure.DruidDataSourceAutoConfigure.class
})
public class AiSdhcControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private static final Gson GSON = new Gson();

    /**
     * 测试触发AI比对
     */
    @Test
    public void testTriggerAiCompare() throws Exception {
        BizjyAiCompareDTO dto = new BizjyAiCompareDTO();
        dto.setProjectSeq("123456");
        dto.setTaxpayerId("91100000XXXXXXXX");

        String requestBody = GSON.toJson(dto);

        MvcResult result = mockMvc.perform(
                MockMvcRequestBuilders.post("/aisdhc/aicompare/trigger")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody)
        ).andReturn();

        System.out.println("【触发AI比对】响应状态: " + result.getResponse().getStatus());
        System.out.println("【触发AI比对】响应内容: " + result.getResponse().getContentAsString());
    }

    /**
     * 测试业务级同步
     */
    @Test
    public void testSyncBusiness() throws Exception {
        BizjyBusinessSyncDTO dto = new BizjyBusinessSyncDTO();
        dto.setProjectSeq("123456");
        dto.setBusinessId("789012");
        dto.setTaxpayerId("91100000XXXXXXXX");

        String requestBody = GSON.toJson(dto);

        MvcResult result = mockMvc.perform(
                MockMvcRequestBuilders.post("/aisdhc/aicompare/business/sync")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody)
        ).andReturn();

        System.out.println("【业务级同步】响应状态: " + result.getResponse().getStatus());
        System.out.println("【业务级同步】响应内容: " + result.getResponse().getContentAsString());
    }

    /**
     * 测试重新触发业务级同步
     */
    @Test
    public void testReTriggerBusinessSync() throws Exception {
        BizjyBusinessSyncDTO dto = new BizjyBusinessSyncDTO();
        dto.setProjectSeq("123456");
        dto.setBusinessId("789012");
        dto.setTaxpayerId("91100000XXXXXXXX");

        String requestBody = GSON.toJson(dto);

        MvcResult result = mockMvc.perform(
                MockMvcRequestBuilders.post("/aisdhc/aicompare/business/retrigger")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody)
        ).andReturn();

        System.out.println("【重新触发业务级同步】响应状态: " + result.getResponse().getStatus());
        System.out.println("【重新触发业务级同步】响应内容: " + result.getResponse().getContentAsString());
    }

    /**
     * 测试获取智审详情
     */
    @Test
    public void testGetAiReviewBundle() throws Exception {
        BizjyAiReviewRequest request = new BizjyAiReviewRequest();
        request.setBusinessId("789012");
        request.setProjectSeq("123456");
        request.setTaxpayerId("91100000XXXXXXXX");

        String requestBody = GSON.toJson(request);

        // 注意：使用POST请求，因为Controller使用getAndCheckParam从body中读取参数
        MvcResult result = mockMvc.perform(
                MockMvcRequestBuilders.post("/aisdhc/aicompare/view")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody)
        ).andReturn();

        System.out.println("【获取智审详情】响应状态: " + result.getResponse().getStatus());
        System.out.println("【获取智审详情】响应内容: " + result.getResponse().getContentAsString());
    }

    /**
     * 测试获取跨单证比对
     */
    @Test
    public void testGetCrossCheckBundle() throws Exception {
        BizjyCrossCheckRequest request = new BizjyCrossCheckRequest();
        request.setBusinessId("789012");
        request.setProjectSeq("123456");
        request.setTaxpayerId("91100000XXXXXXXX");

        String requestBody = GSON.toJson(request);

        MvcResult result = mockMvc.perform(
                MockMvcRequestBuilders.post("/aisdhc/aicompare/crosscheck")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody)
        ).andReturn();

        System.out.println("【获取跨单证比对】响应状态: " + result.getResponse().getStatus());
        System.out.println("【获取跨单证比对】响应内容: " + result.getResponse().getContentAsString());
    }

    /**
     * 测试查询任务状态
     */
    @Test
    public void testResolveTask() throws Exception {
        BizjyTaskResolveRequest request = new BizjyTaskResolveRequest();
        request.setBusinessId("789012");
        request.setProjectSeq("123456");
        request.setTaxpayerId("91100000XXXXXXXX");

        String requestBody = GSON.toJson(request);

        MvcResult result = mockMvc.perform(
                MockMvcRequestBuilders.post("/aisdhc/aicompare/resolve")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody)
        ).andReturn();

        System.out.println("【查询任务状态】响应状态: " + result.getResponse().getStatus());
        System.out.println("【查询任务状态】响应内容: " + result.getResponse().getContentAsString());
    }

    /**
     * 测试查询业务级同步状态
     */
    @Test
    public void testGetBusinessSyncJobStatus() throws Exception {
        BizjyBusinessSyncJobQueryDTO query = new BizjyBusinessSyncJobQueryDTO();
        query.setProjectSeq("123456");
        query.setBusinessId("789012");
        query.setJobId("mock-job-123456789");
        query.setTaxpayerId("91100000XXXXXXXX");

        String requestBody = GSON.toJson(query);

        MvcResult result = mockMvc.perform(
                MockMvcRequestBuilders.post("/aisdhc/aicompare/business/jobstatus")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody)
        ).andReturn();

        System.out.println("【查询业务级同步状态】响应状态: " + result.getResponse().getStatus());
        System.out.println("【查询业务级同步状态】响应内容: " + result.getResponse().getContentAsString());
    }
}
