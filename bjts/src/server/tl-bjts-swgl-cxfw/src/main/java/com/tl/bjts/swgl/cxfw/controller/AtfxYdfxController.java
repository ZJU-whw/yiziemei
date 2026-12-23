package com.tl.bjts.swgl.cxfw.controller;

import com.tl.bjts.swgl.cxfw.annotation.TLParam;
import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.domain.AtfxGlsjDataTzModel;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.*;
import com.tl.bjts.swgl.cxfw.model.enu.BusinessTypeEnum;
import com.tl.bjts.swgl.cxfw.model.vo.atfx.*;
import com.tl.bjts.swgl.cxfw.service.ExportService;
import com.tl.bjts.swgl.cxfw.service.IAtfxYdfxService;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.common.ext.model.PageInfo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * @author : mamf
 * @description : 案头分析疑点分析控制器
 * @date : 2025/12/15 10:58
 */
@RequestMapping("/atfx/ydfx")
@RestController
public class AtfxYdfxController extends TLBaseController {



    @Resource
    private CommonService commonService;
    @Resource
    private IAtfxYdfxService atfxYdfxService;
    @Resource
    private ExportService exportService;



    /**
     * 产品电压与目的国电压不匹配列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/cpdy/list")
    public SimpleResult cpdyList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxCpdyListVO> list = atfxYdfxService.cpdyList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.CPDY_LIST.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 同一品牌有两种以上品牌类型列表查询
     */
    @RequestMapping("/ppMultiType/list")
    public SimpleResult ppMultiTypeList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxPpListVO> list = atfxYdfxService.ppMultiTypeList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.PP_MULTI_TYPE.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 相同商品规格型号一致 重量单价异常列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/zldjAbnormal/list")
    public SimpleResult zldjAbnormalList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxZldjAbnormalVO> list = atfxYdfxService.zldjAbnormalList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.ZLDJ_ABNORMAL.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 双抬头报关列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/doubleHeader/list")
    public SimpleResult doubleHeaderList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxDoubleHeaderVO> list = atfxYdfxService.doubleHeaderList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.DOUBLE_HEADER.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 异常大额报关单列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/abnormalLarge/list")
    public SimpleResult abnormalLargeList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxAbnormalLargeVO> list = atfxYdfxService.abnormalLargeList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.ABNORMAL_LARGE.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 同一提单分单报关列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/splitBill/list")
    public SimpleResult splitBillList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxSplitBillVO> list = atfxYdfxService.splitBillList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.SPLIT_BILL.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 四同报关单超阈值列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/fourSame/list")
    public SimpleResult fourSameList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxFourSameVO> list = atfxYdfxService.fourSameList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.FOUR_SAME.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 敏感口岸列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/sensitivePort/list")
    public SimpleResult sensitivePortList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxSensitivePortVO> list = atfxYdfxService.sensitivePortList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.SENSITIVE_PORT.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 重量单价与全省平均单价差异列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/weightPriceDiff/list")
    public SimpleResult weightPriceDiffList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxWeightPriceDiffVO> list = atfxYdfxService.weightPriceDiffList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.WEIGHT_PRICE_DIFF.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 第三方收汇列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/thirdPartyRemittance/list")
    public SimpleResult thirdPartyRemittanceList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxThirdPartyRemittanceVO> list = atfxYdfxService.thirdPartyRemittanceList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.THIRD_PARTY_REMITTANCE.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 同一个报关单项号匹配多个供应商列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/multiSupplier/list")
    public SimpleResult multiSupplierList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxMultiSupplierVO> list = atfxYdfxService.multiSupplierList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.MULTI_SUPPLIER.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 出口时间与进货发票时间相差较大列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/exportInvoiceTimeDiff/list")
    public SimpleResult exportInvoiceTimeDiffList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxExportInvoiceTimeDiffVO> list = atfxYdfxService.exportInvoiceTimeDiffList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.EXPORT_INVOICE_TIME_DIFF.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 省外企业供货比例偏高列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/outProvinceSupply/list")
    public SimpleResult outProvinceSupplyList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxOutProvinceSupplyVO> list = atfxYdfxService.outProvinceSupplyList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.OUT_PROVINCE_SUPPLY.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 供货企业供货比例异常增大列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/supplyRatioAbnormal/list")
    public SimpleResult supplyRatioAbnormalList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxSupplyRatioAbnormalVO> list = atfxYdfxService.supplyRatioAbnormalList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.SUPPLY_RATIO_ABNORMAL.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 供货企业成立时间短且供货比例高列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/newSupplyHighRatio/list")
    public SimpleResult newSupplyHighRatioList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxNewSupplyHighRatioVO> list = atfxYdfxService.newSupplyHighRatioList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.NEW_SUPPLY_HIGH_RATIO.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 人均销售收入变动情况列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/perCapitaSales/list")
    public SimpleResult perCapitaSalesList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxPerCapitaSalesVO> list = atfxYdfxService.perCapitaSalesList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.PER_CAPITA_SALES.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }


    /**
     * 单位能耗变动情况列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/unitEnergyConsumption/list")
    public SimpleResult unitEnergyConsumptionList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxUnitEnergyConsumptionVO> list = atfxYdfxService.unitEnergyConsumptionList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.UNIT_ENERGY_CONSUMPTION.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 能耗与销售变动的弹性系数列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/energySalesElastic/list")
    public SimpleResult energySalesElasticList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxEnergySalesElasticVO> list = atfxYdfxService.energySalesElasticList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.ENERGY_SALES_ELASTIC.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 报关费用变动情况列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/customsFeeChange/list")
    public SimpleResult customsFeeChangeList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxCustomsFeeChangeVO> list = atfxYdfxService.customsFeeChangeList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.CUSTOMS_FEE_CHANGE.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 运输费用变动情况列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/transportFeeChange/list")
    public SimpleResult transportFeeChangeList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxTransportFeeChangeVO> list = atfxYdfxService.transportFeeChangeList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.TRANSPORT_FEE_CHANGE.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 运输费用变动弹性系数列表查询
     * @param request
     * @return
     * @throws IOException
     */
    @RequestMapping("/transportFeeElastic/list")
    public SimpleResult transportFeeElasticList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxTransportFeeElasticVO> list = atfxYdfxService.transportFeeElasticList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.TRANSPORT_FEE_ELASTIC.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 触发日常专项指标情况列表查询
     * @param request
     * @return 结果
     * @throws IOException
     */
    @RequestMapping("/dailySpecialIndex/list")
    public SimpleResult dailySpecialIndexList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxDailySpecialIndexVO> list = atfxYdfxService.dailySpecialIndexList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.DAILY_SPECIAL_INDEX.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 出口敏感商品列表查询（出口+明细）
     * @param request
     * @return 结果
     * @throws IOException
     */
    @RequestMapping("/sensitiveGoods/list")
    public SimpleResult exportSensitiveGoodsList(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxSensitiveGoodsVO> list = atfxYdfxService.sensitiveGoodsList(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.SENSITIVE_GOODS.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 投入产出情况-商品类别分析查询
     * dataType：1外销（默认）/2内销/3投入
     * @param request
     * @return 结果
     * @throws IOException
     */
    @RequestMapping("/trcz/category")
    public SimpleResult trczCategory(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<?> list = atfxYdfxService.trczCategory(dto);
        atfxYdfxService.recordYzjl(dto, BusinessTypeEnum.TRCZ.getType(), list);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 投入产出情况-商品明细分析查询（导出结果，同时记录参数和记录数到阈值表）
     * dataType：1外销（默认）/2内销/3投入；selectedCodes 为空则统计全部
     * @param request
     * @return 结果
     * @throws IOException
     */
    @RequestMapping("/trcz/detail")
    public SimpleResult trczDetail(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getAndCheckParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<?> list = atfxYdfxService.trczDetail(dto);
        PageInfo pageInfo = dealPageInfo(list);
        result.setData(pageInfo);
        return result;
    }

    /**
     * 查询某台账下全部指标最近一次的参数JSON与记录数（替代 /atfx/ydfx/counts）
     * 无记录时返回空列表，前端沿用原初始化逻辑
     * @param request
     * @return 结果
     * @throws IOException
     */
    @RequestMapping("/lastParams")
    public SimpleResult lastParams(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        List<AtfxYdfxYzjlVO> list = atfxYdfxService.getLastParams(dto);
        result.setData(list);
        return result;
    }

    /**
     * 备案单证核查情况（疑点分析菜单新增项）
     * 返回结构化数值+判定标识（开通情况/备案任务/日常核查/年度核查/问题业务/AI预留），文案由前端组装
     * 台账鉴权走 TLTSSH 数据源、EDOC 统计走 JDGL 数据源，须分两次独立调用（同类自调注解不生效）
     * @param request
     * @return 结果
     * @throws IOException
     */
    @RequestMapping("/bzdHc")
    public SimpleResult bzdHc(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        AtfxGlsjDataTzModel model = atfxYdfxService.getYdfxQyjbxx(dto);
        AtfxBzdHcVO vo = atfxYdfxService.buildBzdHcVO(model);
        result.setData(vo);
        return result;
    }

    /**
     * 触发异地核查疑点情况（疑点分析菜单新增项）
     * 台账鉴权走 TLTSSH 数据源、hx_ckts 统计走 JSXT 数据源，须分两次独立调用（同类自调注解不生效）；
     * 未触发时前端展示提示语，触发时返回涉及供货企业列表（指标(次数)、综合得分范围为拼接串，文案由前端组装）
     * 不分页、不导出、不记录阈值
     * @param request
     * @return 结果
     * @throws IOException
     */
    @RequestMapping("/ydhcqk")
    public SimpleResult ydhcqk(HttpServletRequest request) throws IOException {
        SimpleResult result = new SimpleResult();
        AtfxYdfxDTO dto = getParam(request.getInputStream(), AtfxYdfxDTO.class);
        dto.setCzryDm(commonService.getCurrentUser().getCzryDm());
        AtfxGlsjDataTzModel model = atfxYdfxService.getYdfxQyjbxx(dto);
        AtfxYdhcVO vo = atfxYdfxService.buildYdhcVO(model);
        result.setData(vo);
        return result;
    }

    /**
     * 疑点查询通用导出
     * @param request
     * @return
     * @throws IOException
     */
    @PostMapping("/list/export")
    public void listExport(String data, HttpServletRequest request, HttpServletResponse response, @TLParam List<String> exual) throws IOException {
        String reqStr = data.replace("&quot;", "\"");
        AtfxYdfxDTO dto =getParam(reqStr, AtfxYdfxDTO.class);
        try{
            atfxYdfxService.exportExcelByType(dto,response,commonService.getCurrentUser());
        }catch (Exception e){
            String msg = TlUtils.getErrorMsg(e);
            exportService.processErrorResponse(response,msg);
        }
    }
}
