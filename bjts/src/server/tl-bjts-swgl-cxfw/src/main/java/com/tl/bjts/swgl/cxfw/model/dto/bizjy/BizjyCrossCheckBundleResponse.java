package com.tl.bjts.swgl.cxfw.model.dto.bizjy;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * @description 跨单证比对响应DTO
 * @author: mmf
 * @date: 2026-04-21
 **/
public class BizjyCrossCheckBundleResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 当前业务基础信息
     */
    private BusinessInfo business;

    /**
     * 当前快照刷新状态
     */
    private RefreshStatus refreshStatus;

    /**
     * 按业务阶段归类的单证摘要
     */
    private Documents documents;

    /**
     * 字段映射定义
     */
    private List<FieldMapping> fieldMappings;

    /**
     * 当前可展示字段清单
     */
    private List<AvailableField> availableFields;

    /**
     * 实际比对结果
     */
    private ComparisonFields comparisonFields;

    /**
     * 时间线数据
     */
    private List<Timeline> timeline;

    /**
     * 默认选中字段和单证
     */
    private Defaults defaults;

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

    // 内部类：文档摘要（按阶段分组）
    public static class Documents implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private List<DocumentItem> purchase;
        private List<DocumentItem> sales;
        private List<DocumentItem> other;

        public List<DocumentItem> getPurchase() { return purchase; }
        public void setPurchase(List<DocumentItem> purchase) { this.purchase = purchase; }
        public List<DocumentItem> getSales() { return sales; }
        public void setSales(List<DocumentItem> sales) { this.sales = sales; }
        public List<DocumentItem> getOther() { return other; }
        public void setOther(List<DocumentItem> other) { this.other = other; }
    }

    // 内部类：文档项
    public static class DocumentItem implements Serializable {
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

    // 内部类：字段映射
    public static class FieldMapping implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private String mappingId;
        private String logicalField;
        private String displayName;
        private String dataType;
        private String description;
        private Map<String, Object> documentMappings;
        private Map<String, Object> comparisonRule;
        private String createdAt;
        private String updatedAt;

        public String getMappingId() { return mappingId; }
        public void setMappingId(String mappingId) { this.mappingId = mappingId; }
        public String getLogicalField() { return logicalField; }
        public void setLogicalField(String logicalField) { this.logicalField = logicalField; }
        public String getDisplayName() { return displayName; }
        public void setDisplayName(String displayName) { this.displayName = displayName; }
        public String getDataType() { return dataType; }
        public void setDataType(String dataType) { this.dataType = dataType; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public Map<String, Object> getDocumentMappings() { return documentMappings; }
        public void setDocumentMappings(Map<String, Object> documentMappings) { this.documentMappings = documentMappings; }
        public Map<String, Object> getComparisonRule() { return comparisonRule; }
        public void setComparisonRule(Map<String, Object> comparisonRule) { this.comparisonRule = comparisonRule; }
        public String getCreatedAt() { return createdAt; }
        public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
        public String getUpdatedAt() { return updatedAt; }
        public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
    }

    // 内部类：可用字段
    public static class AvailableField implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private String fieldKey;
        private String fieldName;
        private String status;

        public String getFieldKey() { return fieldKey; }
        public void setFieldKey(String fieldKey) { this.fieldKey = fieldKey; }
        public String getFieldName() { return fieldName; }
        public void setFieldName(String fieldName) { this.fieldName = fieldName; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }

    // 内部类：比对字段（按阶段分组）
    public static class ComparisonFields implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private List<ComparisonRow> purchase;
        private List<ComparisonRow> sales;
        private List<ComparisonRow> other;

        public List<ComparisonRow> getPurchase() { return purchase; }
        public void setPurchase(List<ComparisonRow> purchase) { this.purchase = purchase; }
        public List<ComparisonRow> getSales() { return sales; }
        public void setSales(List<ComparisonRow> sales) { this.sales = sales; }
        public List<ComparisonRow> getOther() { return other; }
        public void setOther(List<ComparisonRow> other) { this.other = other; }
    }

    // 内部类：比对行
    public static class ComparisonRow implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private String fieldKey;
        private String fieldName;
        private List<FieldValue> values;

        public String getFieldKey() { return fieldKey; }
        public void setFieldKey(String fieldKey) { this.fieldKey = fieldKey; }
        public String getFieldName() { return fieldName; }
        public void setFieldName(String fieldName) { this.fieldName = fieldName; }
        public List<FieldValue> getValues() { return values; }
        public void setValues(List<FieldValue> values) { this.values = values; }
    }

    // 内部类：字段值
    public static class FieldValue implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private String docType;
        private String docTypeName;
        private String value;
        private String status;
        private String hint;

        public String getDocType() { return docType; }
        public void setDocType(String docType) { this.docType = docType; }
        public String getDocTypeName() { return docTypeName; }
        public void setDocTypeName(String docTypeName) { this.docTypeName = docTypeName; }
        public String getValue() { return value; }
        public void setValue(String value) { this.value = value; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public String getHint() { return hint; }
        public void setHint(String hint) { this.hint = hint; }
    }

    // 内部类：时间线
    public static class Timeline implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private String key;
        private String label;
        private String value;
        private Boolean hasIssue;

        public String getKey() { return key; }
        public void setKey(String key) { this.key = key; }
        public String getLabel() { return label; }
        public void setLabel(String label) { this.label = label; }
        public String getValue() { return value; }
        public void setValue(String value) { this.value = value; }
        public Boolean getHasIssue() { return hasIssue; }
        public void setHasIssue(Boolean hasIssue) { this.hasIssue = hasIssue; }
    }

    // 内部类：默认值
    public static class Defaults implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private List<String> selectedDocTypes;
        private List<String> selectedFieldKeys;

        public List<String> getSelectedDocTypes() { return selectedDocTypes; }
        public void setSelectedDocTypes(List<String> selectedDocTypes) { this.selectedDocTypes = selectedDocTypes; }
        public List<String> getSelectedFieldKeys() { return selectedFieldKeys; }
        public void setSelectedFieldKeys(List<String> selectedFieldKeys) { this.selectedFieldKeys = selectedFieldKeys; }
    }

    // Getter/Setter
    public BusinessInfo getBusiness() { return business; }
    public void setBusiness(BusinessInfo business) { this.business = business; }
    public RefreshStatus getRefreshStatus() { return refreshStatus; }
    public void setRefreshStatus(RefreshStatus refreshStatus) { this.refreshStatus = refreshStatus; }
    public Documents getDocuments() { return documents; }
    public void setDocuments(Documents documents) { this.documents = documents; }
    public List<FieldMapping> getFieldMappings() { return fieldMappings; }
    public void setFieldMappings(List<FieldMapping> fieldMappings) { this.fieldMappings = fieldMappings; }
    public List<AvailableField> getAvailableFields() { return availableFields; }
    public void setAvailableFields(List<AvailableField> availableFields) { this.availableFields = availableFields; }
    public ComparisonFields getComparisonFields() { return comparisonFields; }
    public void setComparisonFields(ComparisonFields comparisonFields) { this.comparisonFields = comparisonFields; }
    public List<Timeline> getTimeline() { return timeline; }
    public void setTimeline(List<Timeline> timeline) { this.timeline = timeline; }
    public Defaults getDefaults() { return defaults; }
    public void setDefaults(Defaults defaults) { this.defaults = defaults; }
}
