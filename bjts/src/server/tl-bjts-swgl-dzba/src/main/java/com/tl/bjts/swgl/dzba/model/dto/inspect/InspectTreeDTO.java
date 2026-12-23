package com.tl.bjts.swgl.dzba.model.dto.inspect;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.NotNull;

import java.util.Date;
import java.util.List;

/**
 * @描述: 获取核查类型树dto
 * @作者: likun
 * @时间: 2021/10/18 9:35
 */
public class InspectTreeDTO {
    @NotEmpty(msg="纳税人识别号不能为空")
    private String nsrsbh;
    @NotEmpty(msg="报关单信息的出口业务类型不能为空")
    @NotNull(msg="报关单信息的出口业务类型不能为空")
    private List<InspectTreeEntryDTO> entryIds;
    // 类型 老板的可不用传值，日常审单核查传值 daily，年度单证核查传值year
    private String type;

    /**
     * 退税计算方式变更字段，如果没有勾选退税计算方式变更前退税申报批次，则传值空，
     * 如果勾选了，则根据dzba/inspect/nsrxx/get接口返回的tsjsfs处理后进行传值，如果tsjsfs=1，则tsjsfsChg传值2，如果tsjsfs=2，则tsjsfsChg传值1
     */
    private String tsjsfsChg;


    /**
     *  是否包含文件标志，默认false, 当“已上报”或者“已审核”时传递true
     */
    private Boolean includeFileFlag = false;

    /**
     *  调阅单证类型范围，当includeFileFlag为true时传递
     */
    private String ranges;

    public class InspectTreeEntryDTO{
        private String ywlxCode; // 业务类型代码
        private String entryId; // 报关单号
        private Date sbrq; // 申报日期
        private String sbywzl; // 申报业务种类
        private String sbnypc; // 申报年月批次

        public String getYwlxCode() {
            return ywlxCode;
        }

        public void setYwlxCode(String ywlxCode) {
            this.ywlxCode = ywlxCode;
        }

        public String getEntryId() {
            return entryId;
        }

        public void setEntryId(String entryId) {
            this.entryId = entryId;
        }

        public Date getSbrq() {
            return sbrq;
        }

        public void setSbrq(Date sbrq) {
            this.sbrq = sbrq;
        }

        public String getSbywzl() {
            return sbywzl;
        }

        public void setSbywzl(String sbywzl) {
            this.sbywzl = sbywzl;
        }

        public String getSbnypc() {
            return sbnypc;
        }

        public void setSbnypc(String sbnypc) {
            this.sbnypc = sbnypc;
        }
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public List<InspectTreeEntryDTO> getEntryIds() {
        return entryIds;
    }

    public void setEntryIds(List<InspectTreeEntryDTO> entryIds) {
        this.entryIds = entryIds;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTsjsfsChg() {
        return tsjsfsChg;
    }

    public void setTsjsfsChg(String tsjsfsChg) {
        this.tsjsfsChg = tsjsfsChg;
    }

    public Boolean getIncludeFileFlag() {
        return includeFileFlag;
    }

    public void setIncludeFileFlag(Boolean includeFileFlag) {
        this.includeFileFlag = includeFileFlag;
    }

    public String getRanges() {
        return ranges;
    }

    public void setRanges(String ranges) {
        this.ranges = ranges;
    }
}
