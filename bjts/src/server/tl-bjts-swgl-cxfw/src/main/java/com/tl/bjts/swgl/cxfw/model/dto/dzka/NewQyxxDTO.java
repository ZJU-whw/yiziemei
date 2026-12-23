package com.tl.bjts.swgl.cxfw.model.dto.dzka;

import java.util.List;

/**
 * @description 新增企业名单推送给电子口岸数据传输对象
 * @author: Mamf
 * @date: 2025/10/10 13:59
 */
public class NewQyxxDTO {

    private List<DzkaPushQyxx> companyList;

    private String pushTime;

    private String lastMaxDjxh;


    public String getLastMaxDjxh() {
        return this.lastMaxDjxh;

    }

    public void setLastMaxDjxh(String lastMaxDjxh) {
        this.lastMaxDjxh = lastMaxDjxh;
    }

    public List<DzkaPushQyxx> getCompanyList() {
        return this.companyList;

    }

    public void setCompanyList(List<DzkaPushQyxx> companyList) {
        this.companyList = companyList;
    }

    public String getPushTime() {
        return this.pushTime;

    }

    public void setPushTime(String pushTime) {
        this.pushTime = pushTime;
    }

    public static class DzkaPushQyxx {

        private String name;

        private String scc;

        private String copRange;

        private String rgDate;

        private String djxh;

        public String getDjxh() {
            return this.djxh;

        }

        public void setDjxh(String djxh) {
            this.djxh = djxh;
        }

        public String getName() {
            return this.name;

        }

        public void setName(String name) {
            this.name = name;
        }

        public String getScc() {
            return this.scc;

        }

        public void setScc(String scc) {
            this.scc = scc;
        }

        public String getCopRange() {
            return this.copRange;

        }

        public void setCopRange(String copRange) {
            this.copRange = copRange;
        }

        public String getRgDate() {
            return this.rgDate;

        }

        public void setRgDate(String rgDate) {
            this.rgDate = rgDate;
        }
    }
}
