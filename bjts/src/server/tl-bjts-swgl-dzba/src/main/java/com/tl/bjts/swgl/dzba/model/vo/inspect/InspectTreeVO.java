package com.tl.bjts.swgl.dzba.model.vo.inspect;

import java.util.List;

/**
 * @描述: 核查单证类型树
 * @作者: likun
 * @时间: 2021/5/10 14:09
 */
public class InspectTreeVO {
    private String name;
    //是否已勾选
    private Boolean checked;
    //是否不能编辑
    private Boolean chkDisabled;
    private List<InspectTreeSubVO> item;

    public class InspectTreeSubVO{
        private String name;
        private String value;
        //是否已勾选
        private Boolean checked;
        //是否不能编辑
        private Boolean chkDisabled;

        // 单证文件信息
        private List<FileInfo> fileInfos;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        public Boolean getChecked() {
            return checked;
        }

        public void setChecked(Boolean checked) {
            this.checked = checked;
        }

        public Boolean getChkDisabled() {
            return chkDisabled;
        }

        public void setChkDisabled(Boolean chkDisabled) {
            this.chkDisabled = chkDisabled;
        }

        public List<FileInfo> getFileInfos() {
            return fileInfos;
        }

        public void setFileInfos(List<FileInfo> fileInfos) {
            this.fileInfos = fileInfos;
        }
    }

    public class FileInfo {
        /**
         *  文件标题
         */
        private String title;

        /**
         *  纳税人识别号
         */
        private String nsrsbh;

        /**
         *  文件id
         */
        private Long edocId;

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public Long getEdocId() {
            return edocId;
        }

        public void setEdocId(Long edocId) {
            this.edocId = edocId;
        }

        public String getNsrsbh() {
            return nsrsbh;
        }

        public void setNsrsbh(String nsrsbh) {
            this.nsrsbh = nsrsbh;
        }

        @Override
        public String toString() {
            return "FileInfo{" +
                    "title='" + title + '\'' +
                    ", nsrsbh='" + nsrsbh + '\'' +
                    ", edocId=" + edocId +
                    '}';
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Boolean getChecked() {
        return checked;
    }

    public void setChecked(Boolean checked) {
        this.checked = checked;
    }

    public Boolean getChkDisabled() {
        return chkDisabled;
    }

    public void setChkDisabled(Boolean chkDisabled) {
        this.chkDisabled = chkDisabled;
    }

    public List<InspectTreeSubVO> getItem() {
        return item;
    }

    public void setItem(List<InspectTreeSubVO> item) {
        this.item = item;
    }
}
