package com.tl.bjts.swgl.cxfw.utils;

import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyAiReviewBundleResponse;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyCrossCheckBundleResponse;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjySyncResponse;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyTaskResolveResponse;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyBusinessSyncResponse;
import com.tl.bjts.swgl.cxfw.model.dto.bizjy.BizjyBusinessSyncJobResponse;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @description Bizjy接口Mock测试数据
 * <p>
 * 数据来源于 files/1.json 真实接口响应
 * </p>
 * @author: mmf
 * @date: 2026-04-23
 **/
public class BizjyMockData {

    private static final String CURRENT_TIME = ZonedDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ssXXX"));

    // ==================== 触发AI比对 Mock数据 ====================
    public static BizjySyncResponse createTriggerAiCompareMockData(String projectSeq, String taxpayerId, String externalRequestId) {
        BizjySyncResponse mockResponse = new BizjySyncResponse();
        mockResponse.setJobId("mock-sync-job-" + System.currentTimeMillis());
        mockResponse.setStatus("accepted");
        mockResponse.setAcceptedAt(CURRENT_TIME);
        mockResponse.setIdempotencyStatus("new");
        mockResponse.setTriggerLabel("ai_compare");
        BizjySyncResponse.ProjectInfo projectInfo = new BizjySyncResponse.ProjectInfo();
        projectInfo.setProjectSeq(projectSeq);
        projectInfo.setTaxpayerId(taxpayerId);
        mockResponse.setProject(projectInfo);
        return mockResponse;
    }

    // ==================== 查询任务状态 Mock数据 ====================
    public static BizjyTaskResolveResponse createResolveTaskMockData(String businessId, String projectSeq, String taxpayerId) {
        BizjyTaskResolveResponse mockResponse = new BizjyTaskResolveResponse();
        mockResponse.setTaskId("mock-task-" + System.currentTimeMillis());
        mockResponse.setTaskStatus("completed");
        mockResponse.setBusinessId(businessId);
        mockResponse.setProjectSeq(projectSeq);
        mockResponse.setTaxpayerId(taxpayerId);
        mockResponse.setMatchStrategy("business_id+project_seq+taxpayer_id_exact");
        mockResponse.setResolvedAt(CURRENT_TIME);
        return mockResponse;
    }

    // ==================== 智审详情 Mock数据（来源于1.json查询智审单指标详情）====================
    public static BizjyAiReviewBundleResponse createAiReviewBundleMockData(String businessId, String projectSeq, String taxpayerId) {
        BizjyAiReviewBundleResponse mockResponse = new BizjyAiReviewBundleResponse();

        // 业务信息
        BizjyAiReviewBundleResponse.BusinessInfo businessInfo = new BizjyAiReviewBundleResponse.BusinessInfo();
        businessInfo.setBusinessId(businessId);
        businessInfo.setStatus("pending");
        BizjyAiReviewBundleResponse.BusinessMetadata metadata = new BizjyAiReviewBundleResponse.BusinessMetadata();
        metadata.setProjectSeq(projectSeq);
        metadata.setTaxpayerId(taxpayerId);
        metadata.setTaxpayerName("温岭市鑫泰工艺品有限公司");
        businessInfo.setMetadata(metadata);
        mockResponse.setBusiness(businessInfo);

        // 刷新状态
        BizjyAiReviewBundleResponse.RefreshStatus refreshStatus = new BizjyAiReviewBundleResponse.RefreshStatus();
        refreshStatus.setRefreshState("ready");
        refreshStatus.setResultSnapshotAt("2026-04-23T19:00:07.698153+08:00");
        mockResponse.setRefreshStatus(refreshStatus);

        // 工作流状态
        BizjyAiReviewBundleResponse.WorkflowStatus workflowStatus = new BizjyAiReviewBundleResponse.WorkflowStatus();
        workflowStatus.setStage("rules_eval");
        workflowStatus.setStatus("succeeded");
        workflowStatus.setAttemptCount(1);
        workflowStatus.setUpdatedAt(CURRENT_TIME);
        mockResponse.setWorkflowStatus(workflowStatus);

        // 汇总统计
        BizjyAiReviewBundleResponse.Summary summary = new BizjyAiReviewBundleResponse.Summary();
        summary.setRulesTotal(7);
        summary.setNonOkRules(0);
        summary.setErrors(0);
        mockResponse.setSummary(summary);

        // 智审明细列表（7条规则，来源于1.json查询智审详情列表）
        List<BizjyAiReviewBundleResponse.AiReviewItem> items = new ArrayList<>();

        // 规则1
        items.add(createAiReviewItem(
                "ext_task_platform_test_0001_" + businessId + ":RULE_PAR_006",
                "18308412-95f5-446f-b9a9-46f21d752972",
                "主体一致性：报关单申报单位 vs 报关费/代理费发票销售方",
                "L1",
                "error",
                "mismatch",
                "pending",
                "cross_doc_discrepancy",
                "主体一致性：报关单申报单位与报关费/代理费发票销售方不一致，请核实服务主体",
                "126046025", "报关单", "报关单", "customs_declaration", "申报单位(declarant)", "宁波保税区捷达报关有限公司",
                "126046022", "代理报关服务费发票", "代理报关服务费发票", "freight_invoice", "销售方(seller)", "台州市莘客国际物流有限公司"
        ));

        // 规则2
        items.add(createAiReviewItem(
                "ext_task_platform_test_0001_" + businessId + ":RULE_TRN_001",
                "18308412-95f5-446f-b9a9-46f21d752972",
                "运输信息一致性：报关单运输工具名称 vs 提单船名",
                "L1",
                "warning",
                "pending",
                "pending",
                "cross_doc_discrepancy",
                "运输信息一致性：报关单运输工具名称与提单船名不一致",
                null, "报关单", "报关单", "customs_declaration", "运输工具名称", null,
                null, "海运提单", "海运提单", "bill_of_lading", "船名", null
        ));

        // 规则3
        items.add(createAiReviewItem(
                "ext_task_platform_test_0001_" + businessId + ":RULE_TRN_002",
                "18308412-95f5-446f-b9a9-46f21d752972",
                "运输信息一致性：报关单航次号 vs 提单航次号",
                "L1",
                "warning",
                "pending",
                "pending",
                "cross_doc_discrepancy",
                "运输信息一致性：报关单航次号与提单航次号不一致",
                null, "报关单", "报关单", "customs_declaration", "航次号", null,
                null, "海运提单", "海运提单", "bill_of_lading", "航次号", null
        ));

        // 规则4
        items.add(createAiReviewItem(
                "ext_task_platform_test_0001_" + businessId + ":RULE_TRN_003",
                "18308412-95f5-446f-b9a9-46f21d752972",
                "运输信息一致性：报关单提运单号 vs 提单号",
                "L1",
                "warning",
                "pending",
                "pending",
                "cross_doc_discrepancy",
                "运输信息一致性：报关单提运单号与提单号不一致",
                null, "报关单", "报关单", "customs_declaration", "提运单号", null,
                null, "海运提单", "海运提单", "bill_of_lading", "提单号", null
        ));

        // 规则5
        items.add(createAiReviewItem(
                "ext_task_platform_test_0001_" + businessId + ":RULE_TRN_006",
                "18308412-95f5-446f-b9a9-46f21d752972",
                "港口/国家信息一致性：报关单运抵国(地区) vs 提单交货地",
                "L1",
                "warning",
                "pending",
                "pending",
                "cross_doc_discrepancy",
                "港口/国家信息一致性：报关单运抵国(地区)与提单交货地不一致",
                null, "报关单", "报关单", "customs_declaration", "运抵国(地区)", null,
                null, "海运提单", "海运提单", "bill_of_lading", "交货地", null
        ));

        // 规则6
        items.add(createAiReviewItem(
                "ext_task_platform_test_0001_" + businessId + ":RULE_TRN_008",
                "18308412-95f5-446f-b9a9-46f21d752972",
                "重量一致性：报关单毛重 vs 提单毛重",
                "L1",
                "warning",
                "pending",
                "pending",
                "cross_doc_discrepancy",
                "重量一致性：报关单毛重与提单毛重不一致",
                null, "报关单", "报关单", "customs_declaration", "毛重", null,
                null, "海运提单", "海运提单", "bill_of_lading", "毛重", null
        ));

        // 规则7
        items.add(createAiReviewItem(
                "ext_task_platform_test_0001_" + businessId + ":RULE_TRN_009",
                "18308412-95f5-446f-b9a9-46f21d752972",
                "商品信息一致性：报关单商品名称 vs 提单商品名称",
                "L1",
                "warning",
                "pending",
                "pending",
                "cross_doc_discrepancy",
                "商品信息一致性：报关单商品名称与提单商品名称不一致",
                null, "报关单", "报关单", "customs_declaration", "商品名称", null,
                null, "海运提单", "海运提单", "bill_of_lading", "商品名称", null
        ));

        mockResponse.setItems(items);

        return mockResponse;
    }

    private static BizjyAiReviewBundleResponse.AiReviewItem createAiReviewItem(
            String id, String executionId, String ruleName, String ruleType, String severity,
            String status, String handlingStatus, String resultType, String description,
            String leftDocId, String leftDocName, String leftDocumentName, String leftDocumentType, String leftFieldLabel, String leftValue,
            String rightDocId, String rightDocName, String rightDocumentName, String rightDocumentType, String rightFieldLabel, String rightValue) {
        BizjyAiReviewBundleResponse.AiReviewItem item = new BizjyAiReviewBundleResponse.AiReviewItem();
        item.setId(id);
        item.setExecutionId(executionId);
        item.setRuleName(ruleName);
        item.setRuleType(ruleType);
        item.setSeverity(severity);
        item.setStatus(status);
        item.setHandlingStatus(handlingStatus);
        item.setResultType(resultType);
        item.setDescription(description);
        item.setLeftDocId(leftDocId);
        item.setLeftDocumentName(leftDocumentName);
        item.setLeftDocumentType(leftDocumentType);
        item.setLeftFieldLabel(leftFieldLabel);
        item.setLeftValue(leftValue);
        item.setRightDocId(rightDocId);
        item.setRightDocumentName(rightDocumentName);
        item.setRightDocumentType(rightDocumentType);
        item.setRightFieldLabel(rightFieldLabel);
        item.setRightValue(rightValue);
        return item;
    }

    // ==================== 跨单证比对 Mock数据（来源于1.json查询跨单证比对）====================
    public static BizjyCrossCheckBundleResponse createCrossCheckBundleMockData(String businessId, String projectSeq, String taxpayerId) {
        BizjyCrossCheckBundleResponse mockResponse = new BizjyCrossCheckBundleResponse();

        // 业务信息
        BizjyCrossCheckBundleResponse.BusinessInfo businessInfo = new BizjyCrossCheckBundleResponse.BusinessInfo();
        businessInfo.setBusinessId(businessId);
        businessInfo.setStatus("pending");
        BizjyCrossCheckBundleResponse.BusinessMetadata metadata = new BizjyCrossCheckBundleResponse.BusinessMetadata();
        metadata.setProjectSeq(projectSeq);
        metadata.setTaxpayerId(taxpayerId);
        metadata.setTaxpayerName("温岭市鑫泰工艺品有限公司");
        businessInfo.setMetadata(metadata);
        mockResponse.setBusiness(businessInfo);

        // 刷新状态
        BizjyCrossCheckBundleResponse.RefreshStatus refreshStatus = new BizjyCrossCheckBundleResponse.RefreshStatus();
        refreshStatus.setRefreshState("ready");
        refreshStatus.setResultSnapshotAt("2026-04-23T19:01:03.341478+08:00");
        mockResponse.setRefreshStatus(refreshStatus);

        // 文档列表（来源于1.json documents）
        mockResponse.setDocuments(createDocuments());

        // 字段映射列表（来源于1.json field_mappings）
        mockResponse.setFieldMappings(createFieldMappings());

        // 可用字段列表（来源于1.json）
        mockResponse.setAvailableFields(createAvailableFields());

        // 时间线数据（来源于1.json timeline）
        mockResponse.setTimeline(createTimeline());

        // 默认选中字段（来源于1.json defaults）
        mockResponse.setDefaults(createDefaults());

        // 比对字段数据（来源于1.json comparison_fields）
        mockResponse.setComparisonFields(createComparisonFields());

        return mockResponse;
    }

    // ==================== 比对字段数据（来源于1.json comparison_fields）====================
    private static BizjyCrossCheckBundleResponse.ComparisonFields createComparisonFields() {
        BizjyCrossCheckBundleResponse.ComparisonFields comparisonFields = new BizjyCrossCheckBundleResponse.ComparisonFields();
        comparisonFields.setPurchase(createComparisonPurchaseRows());
        comparisonFields.setOther(createComparisonOtherRows());
        comparisonFields.setSales(createComparisonSalesRows());
        return comparisonFields;
    }

    // ==================== 采购阶段比对数据 ====================
    private static List<BizjyCrossCheckBundleResponse.ComparisonRow> createComparisonPurchaseRows() {
        List<BizjyCrossCheckBundleResponse.ComparisonRow> rows = new ArrayList<>();
        rows.add(createComparisonRow("buyer", "采购方/买方名称", createBuyerValues()));
        rows.add(createComparisonRow("contract_no", "合同编号", createPurchaseContractNoValues()));
        rows.add(createComparisonRow("invoice_number", "发票号码/账单号", createPurchaseInvoiceNumberValues()));
        rows.add(createComparisonRow("invoice_date", "开票日期", createPurchaseInvoiceDateValues()));
        rows.add(createComparisonRow("currency", "整体币制", createPurchaseCurrencyValues()));
        return rows;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createBuyerValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("purchase_contract", "采购合同", "温岭市鑫泰工艺品有限公司", "match", null));
        values.add(createFieldValue("purchase_invoice", "采购发票", "温岭市鑫泰工艺品有限公司", "match", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createPurchaseContractNoValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("purchase_contract", "采购合同", "C24106-1", "match", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createPurchaseInvoiceNumberValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("purchase_invoice", "采购发票", "123456789", "match", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createPurchaseInvoiceDateValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("purchase_invoice", "采购发票", "2025-01-15", "match", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createPurchaseCurrencyValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("purchase_invoice", "采购发票", "CNY", "match", null));
        return values;
    }

    // ==================== 其他阶段比对数据 ====================
    private static List<BizjyCrossCheckBundleResponse.ComparisonRow> createComparisonOtherRows() {
        List<BizjyCrossCheckBundleResponse.ComparisonRow> rows = new ArrayList<>();
        rows.add(createComparisonRow("amount", "金额或总金额", createOtherAmountValues()));
        rows.add(createComparisonRow("currency", "整体币制", createOtherCurrencyValues()));
        return rows;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createOtherAmountValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("payment_voucher", "付款凭证", "5000.00", "match", null));
        values.add(createFieldValue("receipt_voucher", "收款凭证", "5000.00", "match", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createOtherCurrencyValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("payment_voucher", "付款凭证", "CNY", "match", null));
        values.add(createFieldValue("receipt_voucher", "收款凭证", "CNY", "match", null));
        return values;
    }

    // ==================== 销售阶段比对数据 ====================
    private static List<BizjyCrossCheckBundleResponse.ComparisonRow> createComparisonSalesRows() {
        List<BizjyCrossCheckBundleResponse.ComparisonRow> rows = new ArrayList<>();
        rows.add(createComparisonRow("hs_code", "主要货物对应的 HS 编码", createHsCodeValues()));
        rows.add(createComparisonRow("package_count", "件数/包装数量", createPackageCountValues()));
        rows.add(createComparisonRow("seller", "供货方/卖方名称", createSellerValues()));
        rows.add(createComparisonRow("unit_price", "单价", createUnitPriceValues()));
        rows.add(createComparisonRow("port_of_discharge", "卸货港/目的港", createPortOfDischargeValues()));
        rows.add(createComparisonRow("invoice_number", "发票号码/账单号", createInvoiceNumberValues()));
        rows.add(createComparisonRow("total_amount", "合同总金额", createTotalAmountValues()));
        rows.add(createComparisonRow("contract_no", "合同编号", createContractNoValues()));
        rows.add(createComparisonRow("quantity", "商品数量", createQuantityValues()));
        rows.add(createComparisonRow("invoice_date", "开票日期", createInvoiceDateValues()));
        rows.add(createComparisonRow("total_price", "总价", createTotalPriceValues()));
        rows.add(createComparisonRow("shipper", "托运人", createShipperValues()));
        rows.add(createComparisonRow("declaration_number", "报关单编号/报关单号", createDeclarationNumberValues()));
        rows.add(createComparisonRow("bill_of_lading_number", "提单号/运单号", createBillOfLadingNumberValues()));
        rows.add(createComparisonRow("consignee", "收货人", createConsigneeValues()));
        rows.add(createComparisonRow("currency", "整体币制", createCurrencyValues()));
        rows.add(createComparisonRow("gross_weight", "毛重", createGrossWeightValues()));
        rows.add(createComparisonRow("vessel_name", "船名", createVesselNameValues()));
        rows.add(createComparisonRow("port_of_loading", "装货港/起运港", createPortOfLoadingValues()));
        return rows;
    }

    private static BizjyCrossCheckBundleResponse.ComparisonRow createComparisonRow(String fieldKey, String fieldName, List<BizjyCrossCheckBundleResponse.FieldValue> values) {
        BizjyCrossCheckBundleResponse.ComparisonRow row = new BizjyCrossCheckBundleResponse.ComparisonRow();
        row.setFieldKey(fieldKey);
        row.setFieldName(fieldName);
        row.setValues(values);
        return row;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createHsCodeValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("bill_of_lading", "海运提单", "-", "empty", null));
        values.add(createFieldValue("customs_agency_agreement", "委托报关协议", "2309109000", "match", null));
        values.add(createFieldValue("customs_declaration", "报关单", "-", "empty", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createPackageCountValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("bill_of_lading", "海运提单", "-", "empty", null));
        values.add(createFieldValue("customs_declaration", "报关单", "1522", "match", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createSellerValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("customs_agency_agreement", "委托报关协议", "温岭市鑫泰工艺品有限公司", "match", null));
        values.add(createFieldValue("sales_contract", "出口合同", "温岭市鑫泰工艺品有限公司（译）WENLING XINTAI ARTS & CRAFTS CO., LTD.", "mismatch", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createUnitPriceValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("customs_declaration", "报关单", "-", "empty", null));
        values.add(createFieldValue("sales_contract", "出口合同", "-", "empty", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createPortOfDischargeValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("bill_of_lading", "海运提单", "-", "empty", null));
        values.add(createFieldValue("customs_declaration", "报关单", "汉堡", "match", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createInvoiceNumberValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("freight_invoice", "代理报关服务费发票", "25332000000062441128", "match", null));
        values.add(createFieldValue("transport_invoice", "国内运输发票", "247601314", "mismatch", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createTotalAmountValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("customs_declaration", "报关单", "94052.62", "match", null));
        values.add(createFieldValue("freight_invoice", "代理报关服务费发票", "73122.00", "mismatch", null));
        values.add(createFieldValue("sales_contract", "出口合同", "94052.62", "match", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createContractNoValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("customs_declaration", "报关单", "P24106-1", "match", null));
        values.add(createFieldValue("sales_contract", "出口合同", "P24106-1", "match", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createQuantityValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("bill_of_lading", "海运提单", "-", "empty", null));
        values.add(createFieldValue("sales_contract", "出口合同", "-", "empty", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createInvoiceDateValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("freight_invoice", "代理报关服务费发票", "2025-02-17", "match", null));
        values.add(createFieldValue("transport_invoice", "国内运输发票", "2025-01-07", "warning", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createTotalPriceValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("customs_declaration", "报关单", "-", "empty", null));
        values.add(createFieldValue("sales_contract", "出口合同", "-", "empty", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createShipperValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("bill_of_lading", "海运提单", "-", "empty", null));
        values.add(createFieldValue("customs_declaration", "报关单", "温岭市鑫泰工艺品有限公司", "match", null));
        values.add(createFieldValue("freight_invoice", "代理报关服务费发票", "温岭市鑫泰工艺品有限公司", "match", null));
        values.add(createFieldValue("sales_contract", "出口合同", "温岭市鑫泰工艺品有限公司（译）WENLING XINTAI ARTS & CRAFTS CO., LTD.", "mismatch", null));
        values.add(createFieldValue("transport_invoice", "国内运输发票", "温岭市鑫泰工艺品有限公司", "match", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createDeclarationNumberValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("customs_agency_agreement", "委托报关协议", "310120250519533423", "match", null));
        values.add(createFieldValue("customs_declaration", "报关单", "310120250519533423", "match", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createBillOfLadingNumberValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("bill_of_lading", "海运提单", "-", "empty", null));
        values.add(createFieldValue("customs_agency_agreement", "委托报关协议", "NGP2020270", "match", null));
        values.add(createFieldValue("customs_declaration", "报关单", "NGP2020270", "match", null));
        values.add(createFieldValue("freight_invoice", "代理报关服务费发票", "-", "empty", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createConsigneeValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("bill_of_lading", "海运提单", "-", "empty", null));
        values.add(createFieldValue("sales_contract", "出口合同", "特里克西宠物用品有限责任公司（译）TRIXIE HEIMTIER BEDARF GMBH & CO. KG", "match", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createCurrencyValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("customs_declaration", "报关单", "USD", "match", null));
        values.add(createFieldValue("freight_invoice", "代理报关服务费发票", "CNY", "warning", null));
        values.add(createFieldValue("sales_contract", "出口合同", "USD", "match", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createGrossWeightValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("bill_of_lading", "海运提单", "-", "empty", null));
        values.add(createFieldValue("customs_declaration", "报关单", "18242.4", "match", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createVesselNameValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("bill_of_lading", "海运提单", "-", "empty", null));
        values.add(createFieldValue("customs_declaration", "报关单", "UN9839131", "match", null));
        return values;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldValue> createPortOfLoadingValues() {
        List<BizjyCrossCheckBundleResponse.FieldValue> values = new ArrayList<>();
        values.add(createFieldValue("bill_of_lading", "海运提单", "NINGBO", "match", null));
        values.add(createFieldValue("customs_declaration", "报关单", "宁波", "match", null));
        return values;
    }

    private static BizjyCrossCheckBundleResponse.FieldValue createFieldValue(String docType, String docTypeName, String value, String status, String hint) {
        BizjyCrossCheckBundleResponse.FieldValue fieldValue = new BizjyCrossCheckBundleResponse.FieldValue();
        fieldValue.setDocType(docType);
        fieldValue.setDocTypeName(docTypeName);
        fieldValue.setValue(value);
        fieldValue.setStatus(status);
        fieldValue.setHint(hint);
        return fieldValue;
    }

    // ==================== 文档列表（来源于1.json documents）====================
    private static BizjyCrossCheckBundleResponse.Documents createDocuments() {
        BizjyCrossCheckBundleResponse.Documents documents = new BizjyCrossCheckBundleResponse.Documents();

        // 采购阶段文档
        documents.setPurchase(createPurchaseDocuments());

        // 销售阶段文档
        documents.setSales(createSalesDocuments());

        // 其他阶段文档
        documents.setOther(createOtherDocuments());

        return documents;
    }

    private static List<BizjyCrossCheckBundleResponse.DocumentItem> createPurchaseDocuments() {
        List<BizjyCrossCheckBundleResponse.DocumentItem> list = new ArrayList<>();
        list.add(createDocumentItem("126046001", "11111111-1111-1111-1111-111111111111", "purchase_contract", "采购合同", "采购合同1", true, "/api/v1/files/11111111-1111-1111-1111-111111111111"));
        list.add(createDocumentItem("126046002", "22222222-2222-2222-2222-222222222222", "purchase_invoice", "采购发票", "采购发票1", true, "/api/v1/files/22222222-2222-2222-2222-222222222222"));
        return list;
    }

    private static List<BizjyCrossCheckBundleResponse.DocumentItem> createSalesDocuments() {
        List<BizjyCrossCheckBundleResponse.DocumentItem> list = new ArrayList<>();
        list.add(createDocumentItem("126046017", "78b3ddbb-3f1a-49d9-8d05-34b4e1343b13", "bill_of_lading", "海运提单", "海运提单1", true, "/api/v1/files/78b3ddbb-3f1a-49d9-8d05-34b4e1343b13"));
        list.add(createDocumentItem("126046020", "5785e731-4ecf-4d03-92a0-74d8678636ac", "customs_agency_agreement", "委托报关协议", "委托报关协议1", true, "/api/v1/files/5785e731-4ecf-4d03-92a0-74d8678636ac"));
        list.add(createDocumentItem("126046025", "b766ec0a-f5f8-4fe9-8ad0-af37fcc85f51", "customs_declaration", "报关单", "出口货物报关单1", true, "/api/v1/files/b766ec0a-f5f8-4fe9-8ad0-af37fcc85f51"));
        list.add(createDocumentItem("126046022", "422183c0-16ab-4aa0-b855-70a8390b688f", "freight_invoice", "代理报关服务费发票", "代理报关服务费发票1", true, "/api/v1/files/422183c0-16ab-4aa0-b855-70a8390b688f"));
        list.add(createDocumentItem("126046016", "3537b229-be46-4c25-a4fb-ff22f6639bb9", "sales_contract", "出口合同", "出口合同1", true, "/api/v1/files/3537b229-be46-4c25-a4fb-ff22f6639bb9"));
        list.add(createDocumentItem("126046019", "b4876dc4-2ae9-4c38-9451-04dace42c614", "transport_invoice", "国内运输发票", "国内运输发票2", false, "/api/v1/files/b4876dc4-2ae9-4c38-9451-04dace42c614"));
        return list;
    }

    private static List<BizjyCrossCheckBundleResponse.DocumentItem> createOtherDocuments() {
        List<BizjyCrossCheckBundleResponse.DocumentItem> list = new ArrayList<>();
        list.add(createDocumentItem("126046003", "33333333-3333-3333-3333-333333333333", "payment_voucher", "付款凭证", "付款凭证1", true, "/api/v1/files/33333333-3333-3333-3333-333333333333"));
        list.add(createDocumentItem("126046004", "44444444-4444-4444-4444-444444444444", "receipt_voucher", "收款凭证", "收款凭证1", true, "/api/v1/files/44444444-4444-4444-4444-444444444444"));
        return list;
    }

    private static BizjyCrossCheckBundleResponse.DocumentItem createDocumentItem(String docId, String localFileId, String docType, String docTypeName, String filename, Boolean isCore, String previewUrl) {
        BizjyCrossCheckBundleResponse.DocumentItem item = new BizjyCrossCheckBundleResponse.DocumentItem();
        item.setDocId(docId);
        item.setLocalFileId(localFileId);
        item.setDocType(docType);
        item.setDocTypeName(docTypeName);
        item.setFilename(filename);
        item.setIsCore(isCore);
        item.setPreviewUrl(previewUrl);
        return item;
    }

    private static List<BizjyCrossCheckBundleResponse.FieldMapping> createFieldMappings() {
        List<BizjyCrossCheckBundleResponse.FieldMapping> fieldMappings = new ArrayList<>();

        // 合同总金额
        BizjyCrossCheckBundleResponse.FieldMapping fm1 = new BizjyCrossCheckBundleResponse.FieldMapping();
        fm1.setMappingId("b4984ccc-8146-4a52-b13c-e7154d7bda07");
        fm1.setLogicalField("total_amount");
        fm1.setDisplayName("合同总金额");
        fm1.setDataType("currency");
        fm1.setDescription("合同总金额。");
        fm1.setDocumentMappings(createTotalAmountDocMappings());
        fm1.setComparisonRule(createExactMatchRule(true));
        fm1.setCreatedAt("2026-02-09T08:26:04.288494+08:00");
        fm1.setUpdatedAt("2026-04-02T14:26:14.889855+08:00");
        fieldMappings.add(fm1);

        // 货物名称
        BizjyCrossCheckBundleResponse.FieldMapping fm2 = new BizjyCrossCheckBundleResponse.FieldMapping();
        fm2.setMappingId("ccf4f31a-b5dc-4bda-b195-84384bbea421");
        fm2.setLogicalField("goods_name");
        fm2.setDisplayName("货物名称/货物描述摘要");
        fm2.setDataType("string");
        fm2.setDescription("货物名称/货物描述摘要。");
        fm2.setDocumentMappings(createGoodsNameDocMappings());
        fm2.setComparisonRule(createExactMatchIgnoreCaseRule());
        fm2.setCreatedAt("2026-02-09T08:26:04.349643+08:00");
        fm2.setUpdatedAt("2026-03-08T15:21:36.959215+08:00");
        fieldMappings.add(fm2);

        // 装货港
        BizjyCrossCheckBundleResponse.FieldMapping fm3 = new BizjyCrossCheckBundleResponse.FieldMapping();
        fm3.setMappingId("67ea4858-3ea9-416d-af3e-2787d966385a");
        fm3.setLogicalField("port_of_loading");
        fm3.setDisplayName("装货港/起运港");
        fm3.setDataType("string");
        fm3.setDescription("装货港/起运港。");
        fm3.setDocumentMappings(createPortOfLoadingDocMappings());
        fm3.setComparisonRule(createExactMatchIgnoreCaseRule());
        fm3.setCreatedAt("2026-02-09T08:26:04.266737+08:00");
        fm3.setUpdatedAt("2026-03-07T18:05:43.058994+08:00");
        fieldMappings.add(fm3);

        // 船名
        BizjyCrossCheckBundleResponse.FieldMapping fm4 = new BizjyCrossCheckBundleResponse.FieldMapping();
        fm4.setMappingId("2b68bd60-67cd-448e-a10f-b35c25214120");
        fm4.setLogicalField("vessel_name");
        fm4.setDisplayName("船名");
        fm4.setDataType("string");
        fm4.setDescription("船名。");
        fm4.setDocumentMappings(createVesselNameDocMappings());
        fm4.setComparisonRule(createExactMatchIgnoreCaseRule());
        fm4.setCreatedAt("2026-02-09T08:26:04.268886+08:00");
        fm4.setUpdatedAt("2026-03-07T18:05:43.046992+08:00");
        fieldMappings.add(fm4);

        // 集装箱号
        BizjyCrossCheckBundleResponse.FieldMapping fm5 = new BizjyCrossCheckBundleResponse.FieldMapping();
        fm5.setMappingId("f9834697-4613-4d7c-95e5-63db931d39e9");
        fm5.setLogicalField("container_no");
        fm5.setDisplayName("集装箱号/箱号");
        fm5.setDataType("string");
        fm5.setDescription("集装箱号/箱号。");
        fm5.setDocumentMappings(createContainerNoDocMappings());
        fm5.setComparisonRule(createExactMatchIgnoreCaseRule());
        fm5.setCreatedAt("2026-02-09T08:26:04.292804+08:00");
        fm5.setUpdatedAt("2026-03-07T18:05:43.033684+08:00");
        fieldMappings.add(fm5);

        return fieldMappings;
    }

    private static Map<String, Object> createTotalAmountDocMappings() {
        Map<String, Object> mappings = new HashMap<>();
        Map<String, Object> customs = new HashMap<>();
        customs.put("field_name", "total_value");
        mappings.put("customs_declaration", customs);
        Map<String, Object> freight = new HashMap<>();
        freight.put("field_name", "amount_without_tax");
        mappings.put("freight_invoice", freight);
        Map<String, Object> contract = new HashMap<>();
        contract.put("field_name", "total_amount");
        mappings.put("sales_contract", contract);
        Map<String, Object> invoice = new HashMap<>();
        invoice.put("field_name", "amount_without_tax");
        mappings.put("sales_invoice", invoice);
        return mappings;
    }

    private static Map<String, Object> createGoodsNameDocMappings() {
        Map<String, Object> mappings = new HashMap<>();
        String[] docTypes = {"bill_of_lading", "bill_of_lading_10401", "bill_of_lading_10402", "bill_of_lading_10403",
                "bill_of_lading_10404", "bill_of_lading_10406", "bill_of_lading_30204"};
        for (String docType : docTypes) {
            Map<String, Object> mapping = new HashMap<>();
            mapping.put("field_name", "goods_description");
            mappings.put(docType, mapping);
        }
        Map<String, Object> customs = new HashMap<>();
        customs.put("field_name", "goods_items[].goods_name");
        mappings.put("customs_declaration", customs);
        Map<String, Object> contract = new HashMap<>();
        contract.put("field_name", "main_goods_name");
        mappings.put("customs_agency_agreement", contract);
        Map<String, Object> salesContract = new HashMap<>();
        salesContract.put("field_name", "goods_items[].goods_name");
        mappings.put("sales_contract", salesContract);
        return mappings;
    }

    private static Map<String, Object> createPortOfLoadingDocMappings() {
        Map<String, Object> mappings = new HashMap<>();
        String[] docTypes = {"bill_of_lading", "bill_of_lading_10401", "bill_of_lading_10402", "bill_of_lading_10403",
                "bill_of_lading_10404", "bill_of_lading_10406", "bill_of_lading_30204"};
        for (String docType : docTypes) {
            Map<String, Object> mapping = new HashMap<>();
            mapping.put("field_name", "port_of_loading");
            mappings.put(docType, mapping);
        }
        Map<String, Object> customs = new HashMap<>();
        customs.put("field_name", "export_port");
        mappings.put("customs_declaration", customs);
        return mappings;
    }

    private static Map<String, Object> createVesselNameDocMappings() {
        Map<String, Object> mappings = new HashMap<>();
        String[] docTypes = {"bill_of_lading", "bill_of_lading_10401", "bill_of_lading_10402", "bill_of_lading_10403",
                "bill_of_lading_10404", "bill_of_lading_10406", "bill_of_lading_30204"};
        for (String docType : docTypes) {
            Map<String, Object> mapping = new HashMap<>();
            mapping.put("field_name", "vessel_name");
            mappings.put(docType, mapping);
        }
        Map<String, Object> customs = new HashMap<>();
        customs.put("field_name", "transport_name");
        mappings.put("customs_declaration", customs);
        return mappings;
    }

    private static Map<String, Object> createContainerNoDocMappings() {
        Map<String, Object> mappings = new HashMap<>();
        String[] docTypes = {"bill_of_lading", "bill_of_lading_10401", "bill_of_lading_10402", "bill_of_lading_10403",
                "bill_of_lading_10404", "bill_of_lading_10406", "bill_of_lading_30204"};
        for (String docType : docTypes) {
            Map<String, Object> mapping = new HashMap<>();
            mapping.put("field_name", "container_no");
            mappings.put(docType, mapping);
        }
        Map<String, Object> customs = new HashMap<>();
        customs.put("field_name", "container_number");
        mappings.put("customs_declaration", customs);
        return mappings;
    }

    private static Map<String, Object> createExactMatchRule(boolean exactMatch) {
        Map<String, Object> rule = new HashMap<>();
        rule.put("exact_match", exactMatch);
        return rule;
    }

    private static Map<String, Object> createExactMatchIgnoreCaseRule() {
        Map<String, Object> rule = new HashMap<>();
        rule.put("exact_match", true);
        rule.put("ignore_case", true);
        return rule;
    }

    private static List<BizjyCrossCheckBundleResponse.AvailableField> createAvailableFields() {
        List<BizjyCrossCheckBundleResponse.AvailableField> fields = new ArrayList<>();

        BizjyCrossCheckBundleResponse.AvailableField f1 = new BizjyCrossCheckBundleResponse.AvailableField();
        f1.setFieldKey("total_amount");
        f1.setFieldName("合同总金额");
        f1.setStatus("ok");
        fields.add(f1);

        BizjyCrossCheckBundleResponse.AvailableField f2 = new BizjyCrossCheckBundleResponse.AvailableField();
        f2.setFieldKey("goods_name");
        f2.setFieldName("货物名称/货物描述摘要");
        f2.setStatus("ok");
        fields.add(f2);

        BizjyCrossCheckBundleResponse.AvailableField f3 = new BizjyCrossCheckBundleResponse.AvailableField();
        f3.setFieldKey("port_of_loading");
        f3.setFieldName("装货港/起运港");
        f3.setStatus("warning");
        fields.add(f3);

        BizjyCrossCheckBundleResponse.AvailableField f4 = new BizjyCrossCheckBundleResponse.AvailableField();
        f4.setFieldKey("vessel_name");
        f4.setFieldName("船名");
        f4.setStatus("mismatch");
        fields.add(f4);

        BizjyCrossCheckBundleResponse.AvailableField f5 = new BizjyCrossCheckBundleResponse.AvailableField();
        f5.setFieldKey("container_no");
        f5.setFieldName("集装箱号/箱号");
        f5.setStatus("ok");
        fields.add(f5);

        return fields;
    }

    private static List<BizjyCrossCheckBundleResponse.Timeline> createTimeline() {
        List<BizjyCrossCheckBundleResponse.Timeline> timeline = new ArrayList<>();

        BizjyCrossCheckBundleResponse.Timeline tl1 = new BizjyCrossCheckBundleResponse.Timeline();
        tl1.setKey("sales-contract-signed-at");
        tl1.setLabel("销售合同签订时间");
        tl1.setValue("2024-11-29");
        tl1.setHasIssue(true);
        timeline.add(tl1);

        BizjyCrossCheckBundleResponse.Timeline tl2 = new BizjyCrossCheckBundleResponse.Timeline();
        tl2.setKey("purchase-contract-signed-at");
        tl2.setLabel("采购合同签订时间");
        tl2.setValue("-");
        tl2.setHasIssue(false);
        timeline.add(tl2);

        BizjyCrossCheckBundleResponse.Timeline tl3 = new BizjyCrossCheckBundleResponse.Timeline();
        tl3.setKey("declaration-exported-at");
        tl3.setLabel("报关单出口时间");
        tl3.setValue("2025-02-05");
        tl3.setHasIssue(true);
        timeline.add(tl3);

        BizjyCrossCheckBundleResponse.Timeline tl4 = new BizjyCrossCheckBundleResponse.Timeline();
        tl4.setKey("bill-of-lading-issued-at");
        tl4.setLabel("提单签发时间");
        tl4.setValue("-");
        tl4.setHasIssue(false);
        timeline.add(tl4);

        BizjyCrossCheckBundleResponse.Timeline tl5 = new BizjyCrossCheckBundleResponse.Timeline();
        tl5.setKey("sales-invoice-issued-at");
        tl5.setLabel("销售发票开具时间");
        tl5.setValue("-");
        tl5.setHasIssue(false);
        timeline.add(tl5);

        return timeline;
    }

    private static BizjyCrossCheckBundleResponse.Defaults createDefaults() {
        BizjyCrossCheckBundleResponse.Defaults defaults = new BizjyCrossCheckBundleResponse.Defaults();
        defaults.setSelectedDocTypes(java.util.Arrays.asList(
                "bill_of_lading", "customs_agency_agreement", "customs_declaration",
                "freight_invoice", "sales_contract", "transport_invoice"
        ));
        defaults.setSelectedFieldKeys(java.util.Arrays.asList(
                "amount", "bill_of_lading_number", "consignee", "container_no", "contract_no",
                "currency", "declaration_number", "goods_name", "gross_weight", "hs_code",
                "invoice_date", "invoice_number", "package_count", "port_of_discharge",
                "port_of_loading", "quantity", "seller", "shipper", "total_amount",
                "total_price", "unit_price", "vessel_name"
        ));
        return defaults;
    }

    // ==================== 业务级同步 Mock数据 ====================
    public static BizjyBusinessSyncResponse createSyncBusinessMockData(String projectSeq, String businessId, String taxpayerId) {
        BizjyBusinessSyncResponse mockResponse = new BizjyBusinessSyncResponse();
        mockResponse.setJobId("mock-sync-job-" + System.currentTimeMillis());
        mockResponse.setStatus("accepted");
        mockResponse.setAcceptedAt(CURRENT_TIME);
        mockResponse.setIdempotencyStatus("new");
        BizjyBusinessSyncResponse.ProjectInfo projectInfo = new BizjyBusinessSyncResponse.ProjectInfo();
        projectInfo.setProjectSeq(projectSeq);
        projectInfo.setTaxpayerId(taxpayerId);
        mockResponse.setProject(projectInfo);
        BizjyBusinessSyncResponse.BusinessInfo businessInfo = new BizjyBusinessSyncResponse.BusinessInfo();
        businessInfo.setBusinessId(businessId);
        mockResponse.setBusiness(businessInfo);
        return mockResponse;
    }

    // ==================== 业务级同步状态查询 Mock数据 ====================
    public static BizjyBusinessSyncJobResponse createGetBusinessSyncJobStatusMockData(
            String projectSeq, String businessId, String taxpayerId, String jobId, String jobStatus) {
        BizjyBusinessSyncJobResponse mockResponse = new BizjyBusinessSyncJobResponse();

        BizjyBusinessSyncJobResponse.ProjectInfo projectInfo = new BizjyBusinessSyncJobResponse.ProjectInfo();
        projectInfo.setProjectSeq(projectSeq);
        projectInfo.setTaxpayerId(taxpayerId);
        mockResponse.setProject(projectInfo);

        BizjyBusinessSyncJobResponse.BusinessInfo businessInfo = new BizjyBusinessSyncJobResponse.BusinessInfo();
        businessInfo.setBusinessId(businessId);
        mockResponse.setBusiness(businessInfo);

        BizjyBusinessSyncJobResponse.JobInfo jobInfo = new BizjyBusinessSyncJobResponse.JobInfo();
        jobInfo.setJobId(jobId != null ? jobId : "mock-job-" + System.currentTimeMillis());
        jobInfo.setStatus(jobStatus);
        jobInfo.setAcceptedAt("2026-04-23T19:00:07.698153+08:00");
        jobInfo.setCompletedAt("2026-04-23T19:00:14.995301+08:00");
        jobInfo.setTasksTotal(1);
        jobInfo.setTasksProcessed(1);
        jobInfo.setTasksSucceeded(1);
        jobInfo.setTasksFailed(0);
        mockResponse.setJob(jobInfo);

        if ("completed".equals(jobStatus)) {
            mockResponse.setRefreshed(true);
            mockResponse.setRefreshState("ready");
        } else {
            mockResponse.setRefreshed(false);
            mockResponse.setRefreshState("refreshing");
        }

        return mockResponse;
    }
}
