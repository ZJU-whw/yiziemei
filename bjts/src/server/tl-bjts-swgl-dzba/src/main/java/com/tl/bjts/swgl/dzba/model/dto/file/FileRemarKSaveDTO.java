package com.tl.bjts.swgl.dzba.model.dto.file;

import com.tl.common.ext.annotation.NotEmpty;

import java.util.List;

/**
 * @描述:  从单证助手获取的核查意见备注
 * @作者: likun
 * @时间: 2021/7/16 17:34
 */
public class FileRemarKSaveDTO {
    @NotEmpty(msg = "请求数据不能为空")
    private List<DocInfo> docInfo;

    public List<FileRemarKSaveDTO.DocInfo> getDocInfo() {
        return docInfo;
    }

    public void setDocInfo(List<FileRemarKSaveDTO.DocInfo> docInfo) {
        this.docInfo = docInfo;
    }

    public class DocInfo{
        private Long docid;
        private String remark; // 核查备注意见
        private String changeFlag; // 核查备注意见是否发生改变 (Y/N)


        public Long getDocid() {
            return docid;
        }

        public void setDocid(Long docid) {
            this.docid = docid;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        public String getChangeFlag() {
            return changeFlag;
        }

        public void setChangeFlag(String changeFlag) {
            this.changeFlag = changeFlag;
        }
    }
}
