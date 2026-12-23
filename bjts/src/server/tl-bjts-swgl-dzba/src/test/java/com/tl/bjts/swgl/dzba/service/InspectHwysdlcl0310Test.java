package com.tl.bjts.swgl.dzba.service;

import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.domain.ExamineBusinessProfile;
import com.tl.bjts.swgl.dzba.model.domain.InspectBusinessProfile;
import com.tl.bjts.swgl.dzba.model.dto.inspect.edit.InspectTaskAddDTO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.RangeSplitVO;
import com.tl.bjts.swgl.dzba.service.impl.InspectDailyServiceImpl;
import com.tl.bjts.swgl.dzba.service.impl.InspectYearServiceImpl;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @description : 货物运输代理资料（0310）离线单元测试——覆盖 range 通道归属、
 * 核查范围校正透传、"仅勾选物流信息"拦截（新文案与放行口径）、入口接线与说明字段语义
 * @date : 2026/11/09
 */
public class InspectHwysdlcl0310Test {

    private static final String WLXX = "0309";
    private static final String HWYSDLCL = "0310";
    private static final String SINGLE_WLXX_MSG = "仅勾选【物流信息】核查项的情况下，需同时勾选其他单证类型";

    private static InspectDailyServiceImpl dailyService;
    private static InspectYearServiceImpl yearService;

    @BeforeAll
    public static void init() {
        // 被测方法仅依赖常量/静态工具，无需注入依赖即可裸实例化
        dailyService = new InspectDailyServiceImpl();
        yearService = new InspectYearServiceImpl();
    }

    /** 0310 属文件类单证：随 range 通道下发给企业端；0309 物流信息归入 noFileRanges（无文件调阅） */
    @Test
    @DisplayName("拆分range：0310保留在range，0309移入noFileRanges")
    public void splitRange_keeps0310_movesWlxxToNoFile() {
        RangeSplitVO split = dailyService.splitRangeAndNoFileRanges("0101," + HWYSDLCL + "," + WLXX);
        assertEquals("0101," + HWYSDLCL, split.getRange());
        assertEquals(WLXX, split.getNoFileRanges());
    }

    /** 下发与退回两侧拆分/合并需可还原，0310 不在合并中丢失 */
    @Test
    @DisplayName("合并range：拆分结果可还原")
    public void mergeRange_roundtrip() {
        RangeSplitVO split = dailyService.splitRangeAndNoFileRanges("0101," + HWYSDLCL + "," + WLXX);
        assertEquals("0101," + HWYSDLCL + "," + WLXX, dailyService.mergeRangeAndNoFileRanges(split.getRange(), split.getNoFileRanges()));
    }

    /** 生产企业非视同自产时剔除购货合同(0101)/进货凭证(0203)，0310 不在校正白名单内、必须透传 */
    @Test
    @DisplayName("核查范围校正：剔除0101/0203，0310透传保留")
    public void correctingRange_keeps0310() {
        String result = dailyService.correctingRange(true, "0101,0201,0203,0305," + HWYSDLCL, null, false, false);
        assertEquals("0201,0305," + HWYSDLCL, result);
    }

    /** 仅勾选物流信息拦截（私有方法反射验证）：日常与年度同规则，文案为本次定稿文案 */
    @Test
    @DisplayName("仅勾选0309：日常/年度均拦截，提示新文案")
    public void checkIsSingleWlhc_rejectsOnlyWlxx() throws Exception {
        BusinessException dailyEx = assertThrows(BusinessException.class,
                () -> invokeCheckIsSingleWlhc(dailyService, WLXX));
        assertEquals(SINGLE_WLXX_MSG, dailyEx.getMessage());
        BusinessException yearEx = assertThrows(BusinessException.class,
                () -> invokeCheckIsSingleWlhc(yearService, WLXX));
        assertEquals(SINGLE_WLXX_MSG, yearEx.getMessage());
    }

    /** 0310 不参与"仅物流信息"限制：仅勾 0310、或 0309 搭配 0310 均放行 */
    @Test
    @DisplayName("仅勾0310或0309+0310：放行")
    public void checkIsSingleWlhc_passesWith0310() throws Exception {
        assertDoesNotThrow(() -> invokeCheckIsSingleWlhc(dailyService, HWYSDLCL));
        assertDoesNotThrow(() -> invokeCheckIsSingleWlhc(yearService, WLXX + "," + HWYSDLCL));
    }

    /** 入口接线验证：日常 addDailyBusiness / 年度 addYearBusiness 第一步即拦截（裸实例下校验先于任何依赖调用） */
    @Test
    @DisplayName("添加入口接线：仅勾0309提交直接拦截")
    public void addEntry_wiredWithCheck() {
        InspectTaskAddDTO dto = new InspectTaskAddDTO();
        dto.setRange(WLXX);
        BusinessException dailyEx = assertThrows(BusinessException.class, () -> dailyService.addDailyBusiness(dto, "测试人"));
        assertEquals(SINGLE_WLXX_MSG, dailyEx.getMessage());
        BusinessException yearEx = assertThrows(BusinessException.class, () -> yearService.addYearBusiness(dto));
        assertEquals(SINGLE_WLXX_MSG, yearEx.getMessage());
    }

    /** 说明字段语义与既有 qtxgzlMsg 镜像：日常表 Profile 判空裁剪，年度表 Profile 原样保存 */
    @Test
    @DisplayName("说明字段：Examine裁剪空值，Inspect原样")
    public void hwysdlclMsg_trimSemantics() {
        ExamineBusinessProfile examine = new ExamineBusinessProfile();
        examine.setHwysdlclMsg("  货代说明  ");
        assertEquals("货代说明", examine.getHwysdlclMsg());
        examine.setHwysdlclMsg(null);
        assertNull(examine.getHwysdlclMsg());

        InspectBusinessProfile inspect = new InspectBusinessProfile();
        inspect.setHwysdlclMsg("  货代说明  ");
        assertEquals("  货代说明  ", inspect.getHwysdlclMsg());
    }

    /** 反射调用私有校验方法，避免为触达校验构造完整业务上下文；业务异常解包还原后供断言捕获 */
    private void invokeCheckIsSingleWlhc(Object target, String range) throws Exception {
        Method method = target.getClass().getDeclaredMethod("checkIsSingleWlhc", String.class);
        method.setAccessible(true);
        try {
            method.invoke(target, range);
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause instanceof BusinessException) {
                throw (BusinessException) cause;
            }
            throw e;
        }
    }
}
