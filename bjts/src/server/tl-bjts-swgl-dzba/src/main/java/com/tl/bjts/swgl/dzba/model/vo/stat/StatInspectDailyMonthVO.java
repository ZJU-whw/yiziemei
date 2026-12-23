package com.tl.bjts.swgl.dzba.model.vo.stat;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * @描述: 审单核查情况(月度)统计返回对象
 * @作者: likun
 * @时间: 2022/12/12 14:21
 */
public class StatInspectDailyMonthVO {
    /**
     *  合并信息
     */
    private List<MergeInfo> mergeInfo;

    /**
     *  统计数据
     */
    private List<StatData> statData;

    public List<MergeInfo> getMergeInfo() {
        return mergeInfo;
    }

    public void setMergeInfo(List<MergeInfo> mergeInfo) {
        this.mergeInfo = mergeInfo;
    }

    public List<StatData> getStatData() {
        return statData;
    }

    public void setStatData(List<StatData> statData) {
        this.statData = statData;
    }

    /**
     *  合并信息
     */
    public static class MergeInfo {
        /**
         *  税务机关代码(前端隐藏)
         */
        private String swjgdm;
        /**
         *  税务机关名称合并行数
         */
        private Long swjgmcLine;
        /**
         *  月度合并行数
         *  元素map<key=月度，value：月度合并的行数>
         */
        private List<Map> monthLine;

        public String getSwjgdm() {
            return swjgdm;
        }

        public void setSwjgdm(String swjgdm) {
            this.swjgdm = swjgdm;
        }

        public Long getSwjgmcLine() {
            return swjgmcLine;
        }

        public void setSwjgmcLine(Long swjgmcLine) {
            this.swjgmcLine = swjgmcLine;
        }

        public List<Map> getMonthLine() {
            return monthLine;
        }

        public void setMonthLine(List<Map> monthLine) {
            this.monthLine = monthLine;
        }
    }

    /**
     *  统计数据
     */
    public static class StatData {
        @JsonIgnore
        private Integer xh; // 序号  1:正常  2：小计
        private String swjgdm; //税务机关代码(前端隐藏)
        @ExcelSetting(colTitleName = "税务机关名称",width = 20)
        private String swjgmc; //税务机关(前端显示)
        @ExcelSetting(colTitleName = "月度",width = 12)
        private String month; // 月度
        @ExcelSetting(colTitleName = "下达人",width = 12)
        private String releaser; // 下达人
        @ExcelSetting(colTitleName = "核查业务笔数",width = 15)
        private Integer hcYwbs; //核查业务笔数
        @ExcelSetting(colTitleName = "核查总出口额(美元)",width = 20)
        private BigDecimal hcZcke; //核查总出口额(美元)
        @ExcelSetting(colTitleName = "核查总退免税额",width = 18)
        private BigDecimal hcZtmse; //核查总退免税额
        @ExcelSetting(colTitleName = "核查问题业务笔数",width = 18)
        private Integer hcYwbsWt; //核查问题业务笔数
        @ExcelSetting(colTitleName = "问题业务出口额(美元)",width = 21)
        private BigDecimal hcCkeWt; //问题业务出口额(美元)
        @ExcelSetting(colTitleName = "问题业务退免税额",width = 20)
        private BigDecimal hcTmseWt; //问题业务退免税额
        @ExcelSetting(colTitleName = "三新预警-核查业务笔数",width = 22)
        private Integer hcYwbsYj; //核查业务笔数-三新预警
        @ExcelSetting(colTitleName = "三新预警-核查总出口额(美元)",width = 24)
        private BigDecimal hcZckeYj; //核查总出口额(美元)-三新预警
        @ExcelSetting(colTitleName = "三新预警-核查总退免税额",width = 23)
        private BigDecimal hcZtmseYj; //核查总退免税额-三新预警
        @ExcelSetting(colTitleName = "三新预警-核查问题业务笔数",width = 23)
        private Integer hcYwbsWtYj; //核查问题业务笔数-三新预警
        @ExcelSetting(colTitleName = "三新预警-问题业务出口额(美元)",width = 25)
        private BigDecimal hcCkeWtYj; //问题业务出口额(美元)-三新预警
        @ExcelSetting(colTitleName = "三新预警-问题业务退免税额",width = 24,isLast = true)
        private BigDecimal hcTmseWtYj; // 问题业务退免税额-三新预警

        public Integer getXh() {
            return xh;
        }

        public void setXh(Integer xh) {
            this.xh = xh;
        }

        public String getSwjgdm() {
            return swjgdm;
        }

        public void setSwjgdm(String swjgdm) {
            this.swjgdm = swjgdm;
        }

        public String getSwjgmc() {
            return swjgmc;
        }

        public void setSwjgmc(String swjgmc) {
            this.swjgmc = swjgmc;
        }

        public String getMonth() {
            return month;
        }

        public void setMonth(String month) {
            this.month = month;
        }

        public String getReleaser() {
            return releaser;
        }

        public void setReleaser(String releaser) {
            this.releaser = releaser;
        }

        public Integer getHcYwbs() {
            return hcYwbs;
        }

        public void setHcYwbs(Integer hcYwbs) {
            this.hcYwbs = hcYwbs;
        }

        public BigDecimal getHcZcke() {
            return hcZcke;
        }

        public void setHcZcke(BigDecimal hcZcke) {
            this.hcZcke = hcZcke;
        }

        public BigDecimal getHcZtmse() {
            return hcZtmse;
        }

        public void setHcZtmse(BigDecimal hcZtmse) {
            this.hcZtmse = hcZtmse;
        }

        public Integer getHcYwbsWt() {
            return hcYwbsWt;
        }

        public void setHcYwbsWt(Integer hcYwbsWt) {
            this.hcYwbsWt = hcYwbsWt;
        }

        public BigDecimal getHcCkeWt() {
            return hcCkeWt;
        }

        public void setHcCkeWt(BigDecimal hcCkeWt) {
            this.hcCkeWt = hcCkeWt;
        }

        public BigDecimal getHcTmseWt() {
            return hcTmseWt;
        }

        public void setHcTmseWt(BigDecimal hcTmseWt) {
            this.hcTmseWt = hcTmseWt;
        }

        public Integer getHcYwbsYj() {
            return hcYwbsYj;
        }

        public void setHcYwbsYj(Integer hcYwbsYj) {
            this.hcYwbsYj = hcYwbsYj;
        }

        public BigDecimal getHcZckeYj() {
            return hcZckeYj;
        }

        public void setHcZckeYj(BigDecimal hcZckeYj) {
            this.hcZckeYj = hcZckeYj;
        }

        public BigDecimal getHcZtmseYj() {
            return hcZtmseYj;
        }

        public void setHcZtmseYj(BigDecimal hcZtmseYj) {
            this.hcZtmseYj = hcZtmseYj;
        }

        public Integer getHcYwbsWtYj() {
            return hcYwbsWtYj;
        }

        public void setHcYwbsWtYj(Integer hcYwbsWtYj) {
            this.hcYwbsWtYj = hcYwbsWtYj;
        }

        public BigDecimal getHcCkeWtYj() {
            return hcCkeWtYj;
        }

        public void setHcCkeWtYj(BigDecimal hcCkeWtYj) {
            this.hcCkeWtYj = hcCkeWtYj;
        }

        public BigDecimal getHcTmseWtYj() {
            return hcTmseWtYj;
        }

        public void setHcTmseWtYj(BigDecimal hcTmseWtYj) {
            this.hcTmseWtYj = hcTmseWtYj;
        }
    }
}
