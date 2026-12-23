package com.tl.bjts.swgl.dzba.model.dto.interchange;

import java.util.List;

/**
 * @描述: 备案目录剔除数据传输对象
 * @作者: likun
 * @时间: 2021/10/25 10:49
 */
public class RecordEliminateDTO {
    private String nsrsbh; // 纳税人识别号
    private String entryId; // 报关单号(18位)/代理证明号
    private String entryType; // 类型 1：报关单 2：代理证明号
    private List<String> sbnypcs; // 申报年月批次对象

    /**
     * 查询数据库的对象
     */
    public class EliminateQueryDTO{
        private String djxh;
        private String sssq;
        private Integer sbpc;
        private String entryId;

        public String getDjxh() {
            return djxh;
        }

        public void setDjxh(String djxh) {
            this.djxh = djxh;
        }

        public String getSssq() {
            return sssq;
        }

        public void setSssq(String sssq) {
            this.sssq = sssq;
        }

        public Integer getSbpc() {
            return sbpc;
        }

        public void setSbpc(Integer sbpc) {
            this.sbpc = sbpc;
        }

        public String getEntryId() {
            return entryId;
        }

        public void setEntryId(String entryId) {
            this.entryId = entryId;
        }

        @Override
        public String toString() {
            return "EliminateQueryDTO{" +
                    "djxh='" + djxh + '\'' +
                    ", sssq='" + sssq + '\'' +
                    ", sbpc=" + sbpc +
                    ", entryId='" + entryId + '\'' +
                    '}';
        }
    }

    public String getEntryType() {
        return entryType;
    }

    public void setEntryType(String entryType) {
        this.entryType = entryType;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public List<String> getSbnypcs() {
        return sbnypcs;
    }

    public void setSbnypcs(List<String> sbnypcs) {
        this.sbnypcs = sbnypcs;
    }

    @Override
    public String toString() {
        return "RecordEliminateDTO{" +
                "nsrsbh='" + nsrsbh + '\'' +
                ", entryId='" + entryId + '\'' +
                ", entryType='" + entryType + '\'' +
                ", sbnypcs=" + sbnypcs +
                '}';
    }
}
