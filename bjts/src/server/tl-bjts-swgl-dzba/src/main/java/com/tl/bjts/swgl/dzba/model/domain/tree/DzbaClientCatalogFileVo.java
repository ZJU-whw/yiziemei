package com.tl.bjts.swgl.dzba.model.domain.tree;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.Column;
import java.util.Date;
import java.util.List;

/**
 * @author: wl
 * @date: 2021/3/18
 * @Description: 客户端获取单证业务目录
 */
public class DzbaClientCatalogFileVo {

    /**
     * 备案业务id
     */
    private Long bid;

    /**
     * 备案业务名称
     */
    private String bname;

    /**
     * 生产销售单位名称 外贸和生产时为本单位信息；外综服业务时，为被代理企业的信息
     */
    private String ownerName;

    /**
     * 出口日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    private Date eDate;

    /**
     * 贸易方式名称
     */
    private String supvModeName;

    /**
     * 合同协议号
     */
    private String contrNo;

    /**
     * 备案号
     */
    private String manualNo;

    /**
     * 运输工具名称
     */
    private String trafName;

    /**
     * 运输方式名称
     */
    private String cusTrafModeName;

    /**
     * 提运单号
     */
    private String billNo;

    /**
     * 贸易国别(地区)名称
     */
    private String cusTradeNationCodeName;

    /**
     * 报关单号
     */
    private String entryId;

    /**
     * 核查序号
     */
    private Long inspectNo;

    /**
     * 模式（edit/view） 当在单证核查管理中点击查看单证时，传值为edit;在单证核查情况查询中点击查看时传值view
     * 单证助手中用于控制核查备注意见是否可以编辑
     */
    private String mode;

    private String sbdwmc; // 申报单位名称(委托报关单位名称)
    private String transModeName; // 成交方式名称

    /**
     * 文件目录
     */
    private List data;

    public static class Catalog {

        /**
         * 字典代码
         */
        private String id;

        /**
         * 中文描述
         */
        private String title;

        /**
         * 类型dict-文件夹，file-文件
         */
        private String type;

        /**
         * 父字典pcode
         */
        private String pcode;

        /**
         * 是否必备
         */
        private Boolean necessary;

        /**
         * 是否只读
         */
        private boolean readonly;

        /**
         * 是否核查
         */
        private boolean inspect;

        /**
         * 是否自动打开
         */
        private boolean autoOpen;

        /**
         * 是否剔除必备节点要求
         */
        private boolean extra;

        /**
         * 子目录或单证文件
         */
        private List data;

        public boolean isExtra() {
            return extra;
        }

        public void setExtra(boolean extra) {
            this.extra = extra;
        }

        public boolean isAutoOpen() {
            return autoOpen;
        }

        public void setAutoOpen(boolean autoOpen) {
            this.autoOpen = autoOpen;
        }

        public boolean isReadonly() {
            return readonly;
        }

        public void setReadonly(boolean readonly) {
            this.readonly = readonly;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getPcode() {
            return pcode;
        }

        public void setPcode(String pcode) {
            this.pcode = pcode;
        }

        public Boolean getNecessary() {
            return necessary;
        }

        public void setNecessary(Boolean necessary) {
            this.necessary = necessary;
        }

        public List getData() {
            return data;
        }

        public void setData(List data) {
            this.data = data;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public boolean isInspect() {
            return inspect;
        }

        public void setInspect(boolean inspect) {
            this.inspect = inspect;
        }
    }

    public Long getBid() {
        return bid;
    }

    public void setBid(Long bid) {
        this.bid = bid;
    }

    public String getBname() {
        return bname;
    }

    public void setBname(String bname) {
        this.bname = bname;
    }

    public List getData() {
        return data;
    }

    public void setData(List data) {
        this.data = data;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public Date geteDate() {
        return eDate;
    }

    public void seteDate(Date eDate) {
        this.eDate = eDate;
    }

    public String getContrNo() {
        return contrNo;
    }

    public void setContrNo(String contrNo) {
        this.contrNo = contrNo;
    }

    public String getManualNo() {
        return manualNo;
    }

    public void setManualNo(String manualNo) {
        this.manualNo = manualNo;
    }

    public String getTrafName() {
        return trafName;
    }

    public void setTrafName(String trafName) {
        this.trafName = trafName;
    }

    public String getCusTrafModeName() {
        return cusTrafModeName;
    }

    public void setCusTrafModeName(String cusTrafModeName) {
        this.cusTrafModeName = cusTrafModeName;
    }

    public String getBillNo() {
        return billNo;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public String getCusTradeNationCodeName() {
        return cusTradeNationCodeName;
    }

    public void setCusTradeNationCodeName(String cusTradeNationCodeName) {
        this.cusTradeNationCodeName = cusTradeNationCodeName;
    }

    public String getSupvModeName() {
        return supvModeName;
    }

    public void setSupvModeName(String supvModeName) {
        this.supvModeName = supvModeName;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public Long getInspectNo() {
        return inspectNo;
    }

    public void setInspectNo(Long inspectNo) {
        this.inspectNo = inspectNo;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getSbdwmc() {
        return sbdwmc;
    }

    public void setSbdwmc(String sbdwmc) {
        this.sbdwmc = sbdwmc;
    }

    public String getTransModeName() {
        return transModeName;
    }

    public void setTransModeName(String transModeName) {
        this.transModeName = transModeName;
    }
}