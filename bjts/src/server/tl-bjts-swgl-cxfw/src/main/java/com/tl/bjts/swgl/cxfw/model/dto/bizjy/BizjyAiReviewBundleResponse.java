package com.tl.bjts.swgl.cxfw.model.dto.bizjy;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * @description 智审详情响应DTO
 * @author: mmf
 * @date: 2026-04-21
 **/
public class BizjyAiReviewBundleResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 当前业务基础信息
     */
    private BusinessInfo business;

    /**
     * 结果刷新状态
     */
    private RefreshStatus refreshStatus;

    /**
     * 当前工作流阶段状态
     */
    private WorkflowStatus workflowStatus;

    /**
     * 汇总统计
     */
    private Summary summary;

    /**
     * 智审明细列表
     */
    private List<AiReviewItem> items;

    /**
     * 文档摘要列表
     */
    private List<Document> documents;

    /**
     * 原始规则快照
     */
    private Map<String, Object> rawRules;

    // 内部类：业务基础信息
    public static class BusinessInfo implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private String businessId;
        private String status;
        private BusinessMetadata metadata;

        public String getBusinessId() { return businessId; }
        public void setBusinessId(String businessId) { this.businessId = businessId; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public BusinessMetadata getMetadata() { return metadata; }
        public void setMetadata(BusinessMetadata metadata) { this.metadata = metadata; }
    }

    // 内部类：业务元数据
    public static class BusinessMetadata implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private String projectSeq;
        private String taxpayerId;
        private String taxpayerName;

        public String getProjectSeq() { return projectSeq; }
        public void setProjectSeq(String projectSeq) { this.projectSeq = projectSeq; }
        public String getTaxpayerId() { return taxpayerId; }
        public void setTaxpayerId(String taxpayerId) { this.taxpayerId = taxpayerId; }
        public String getTaxpayerName() { return taxpayerName; }
        public void setTaxpayerName(String taxpayerName) { this.taxpayerName = taxpayerName; }
    }

    // 内部类：刷新状态
    public static class RefreshStatus implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private String refreshState;
        private String resultSnapshotAt;

        public String getRefreshState() { return refreshState; }
        public void setRefreshState(String refreshState) { this.refreshState = refreshState; }
        public String getResultSnapshotAt() { return resultSnapshotAt; }
        public void setResultSnapshotAt(String resultSnapshotAt) { this.resultSnapshotAt = resultSnapshotAt; }
    }

    // 内部类：工作流状态
    public static class WorkflowStatus implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private String stage;
        private String status;
        private Integer attemptCount;
        private String updatedAt;
        private String lastError;

        public String getStage() { return stage; }
        public void setStage(String stage) { this.stage = stage; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public Integer getAttemptCount() { return attemptCount; }
        public void setAttemptCount(Integer attemptCount) { this.attemptCount = attemptCount; }
        public String getUpdatedAt() { return updatedAt; }
        public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
        public String getLastError() { return lastError; }
        public void setLastError(String lastError) { this.lastError = lastError; }
    }

    // 内部类：汇总统计
    public static class Summary implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private Integer rulesTotal;
        private Integer nonOkRules;
        private Integer errors;

        public Integer getRulesTotal() { return rulesTotal; }
        public void setRulesTotal(Integer rulesTotal) { this.rulesTotal = rulesTotal; }
        public Integer getNonOkRules() { return nonOkRules; }
        public void setNonOkRules(Integer nonOkRules) { this.nonOkRules = nonOkRules; }
        public Integer getErrors() { return errors; }
        public void setErrors(Integer errors) { this.errors = errors; }
    }

    // 内部类：智审明细项
    public static class AiReviewItem implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private String id;
        private String executionId;
        private String ruleName;
        private String ruleType;
        private String severity;
        private String status;
        private String handlingStatus;
        private String resultType;
        private String description;
        private String leftDocId;
        private String leftDocumentName;
        private String leftDocumentType;
        private String leftFieldLabel;
        private String leftValue;
        private String rightDocId;
        private String rightDocumentName;
        private String rightDocumentType;
        private String rightFieldLabel;
        private String rightValue;

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getExecutionId() { return executionId; }
        public void setExecutionId(String executionId) { this.executionId = executionId; }
        public String getRuleName() { return ruleName; }
        public void setRuleName(String ruleName) { this.ruleName = ruleName; }
        public String getRuleType() { return ruleType; }
        public void setRuleType(String ruleType) { this.ruleType = ruleType; }
        public String getSeverity() { return severity; }
        public void setSeverity(String severity) { this.severity = severity; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public String getHandlingStatus() { return handlingStatus; }
        public void setHandlingStatus(String handlingStatus) { this.handlingStatus = handlingStatus; }
        public String getResultType() { return resultType; }
        public void setResultType(String resultType) { this.resultType = resultType; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getLeftDocId() { return leftDocId; }
        public void setLeftDocId(String leftDocId) { this.leftDocId = leftDocId; }
        public String getLeftDocumentName() { return leftDocumentName; }
        public void setLeftDocumentName(String leftDocumentName) { this.leftDocumentName = leftDocumentName; }
        public String getLeftDocumentType() { return leftDocumentType; }
        public void setLeftDocumentType(String leftDocumentType) { this.leftDocumentType = leftDocumentType; }
        public String getLeftFieldLabel() { return leftFieldLabel; }
        public void setLeftFieldLabel(String leftFieldLabel) { this.leftFieldLabel = leftFieldLabel; }
        public String getLeftValue() { return leftValue; }
        public void setLeftValue(String leftValue) { this.leftValue = leftValue; }
        public String getRightDocId() { return rightDocId; }
        public void setRightDocId(String rightDocId) { this.rightDocId = rightDocId; }
        public String getRightDocumentName() { return rightDocumentName; }
        public void setRightDocumentName(String rightDocumentName) { this.rightDocumentName = rightDocumentName; }
        public String getRightDocumentType() { return rightDocumentType; }
        public void setRightDocumentType(String rightDocumentType) { this.rightDocumentType = rightDocumentType; }
        public String getRightFieldLabel() { return rightFieldLabel; }
        public void setRightFieldLabel(String rightFieldLabel) { this.rightFieldLabel = rightFieldLabel; }
        public String getRightValue() { return rightValue; }
        public void setRightValue(String rightValue) { this.rightValue = rightValue; }
    }

    // 内部类：文档摘要
    public static class Document implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private String docId;
        private String localFileId;
        private String docType;
        private String docTypeName;
        private String filename;
        private Boolean isCore;
        private String previewUrl;

        public String getDocId() { return docId; }
        public void setDocId(String docId) { this.docId = docId; }
        public String getLocalFileId() { return localFileId; }
        public void setLocalFileId(String localFileId) { this.localFileId = localFileId; }
        public String getDocType() { return docType; }
        public void setDocType(String docType) { this.docType = docType; }
        public String getDocTypeName() { return docTypeName; }
        public void setDocTypeName(String docTypeName) { this.docTypeName = docTypeName; }
        public String getFilename() { return filename; }
        public void setFilename(String filename) { this.filename = filename; }
        public Boolean getIsCore() { return isCore; }
        public void setIsCore(Boolean isCore) { this.isCore = isCore; }
        public String getPreviewUrl() { return previewUrl; }
        public void setPreviewUrl(String previewUrl) { this.previewUrl = previewUrl; }
    }

    // Getter/Setter
    public BusinessInfo getBusiness() { return business; }
    public void setBusiness(BusinessInfo business) { this.business = business; }
    public RefreshStatus getRefreshStatus() { return refreshStatus; }
    public void setRefreshStatus(RefreshStatus refreshStatus) { this.refreshStatus = refreshStatus; }
    public WorkflowStatus getWorkflowStatus() { return workflowStatus; }
    public void setWorkflowStatus(WorkflowStatus workflowStatus) { this.workflowStatus = workflowStatus; }
    public Summary getSummary() { return summary; }
    public void setSummary(Summary summary) { this.summary = summary; }
    public List<AiReviewItem> getItems() { return items; }
    public void setItems(List<AiReviewItem> items) { this.items = items; }
    public List<Document> getDocuments() { return documents; }
    public void setDocuments(List<Document> documents) { this.documents = documents; }
    public Map<String, Object> getRawRules() { return rawRules; }
    public void setRawRules(Map<String, Object> rawRules) { this.rawRules = rawRules; }
}
