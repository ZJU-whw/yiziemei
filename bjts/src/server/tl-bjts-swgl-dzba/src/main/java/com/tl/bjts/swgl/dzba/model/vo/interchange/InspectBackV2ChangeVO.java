package com.tl.bjts.swgl.dzba.model.vo.interchange;

import java.util.List;

/**
 * @描述: 日常审单核查、年度单证核查退回vo(用于交互)
 * @作者: likun
 * @时间: 2022/2/15 13:39
 */
public class InspectBackV2ChangeVO {
    private List<BackV2ChangeVO> tasks;

    public List<BackV2ChangeVO> getTasks() {
        return tasks;
    }

    public void setTasks(List<BackV2ChangeVO> tasks) {
        this.tasks = tasks;
    }

    public class BackV2ChangeVO {
        private Long taskid;
        private Long inspectNo; // 日常审单核查业务序号、年度单证核查业务序号
        private String backReason; // 退回原因
        private String range; // 核查类型范围
        private String qtxgzlMsg;
        private String hwysdlclMsg; // 货物运输代理资料说明（0310，字段名与易税云 RPC 对齐）
        private String noFileRanges; //无文件调阅单证类型范围
        private WlxxVO wlxx;
        List<InspectYjxxChangeVO> yjxx; // 预警信息

        public WlxxVO getWlxx() {
            return this.wlxx;

        }

        public void setWlxx(WlxxVO wlxx) {
            this.wlxx = wlxx;
        }

        public String getQtxgzlMsg() {
            return this.qtxgzlMsg;

        }

        public void setQtxgzlMsg(String qtxgzlMsg) {
            this.qtxgzlMsg = qtxgzlMsg;
        }

        public String getHwysdlclMsg() {
            return this.hwysdlclMsg;
        }

        public void setHwysdlclMsg(String hwysdlclMsg) {
            this.hwysdlclMsg = hwysdlclMsg;
        }

        public String getNoFileRanges() {
            return this.noFileRanges;

        }

        public void setNoFileRanges(String noFileRanges) {
            this.noFileRanges = noFileRanges;
        }

        public Long getTaskid() {
            return taskid;
        }

        public void setTaskid(Long taskid) {
            this.taskid = taskid;
        }

        public Long getInspectNo() {
            return inspectNo;
        }

        public void setInspectNo(Long inspectNo) {
            this.inspectNo = inspectNo;
        }

        public String getBackReason() {
            return backReason;
        }

        public void setBackReason(String backReason) {
            this.backReason = backReason;
        }

        public String getRange() {
            return range;
        }

        public void setRange(String range) {
            this.range = range;
        }

        public List<InspectYjxxChangeVO> getYjxx() {
            return yjxx;
        }

        public void setYjxx(List<InspectYjxxChangeVO> yjxx) {
            this.yjxx = yjxx;
        }
    }


}
