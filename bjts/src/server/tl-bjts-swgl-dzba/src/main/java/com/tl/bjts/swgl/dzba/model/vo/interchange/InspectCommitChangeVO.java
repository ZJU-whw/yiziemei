package com.tl.bjts.swgl.dzba.model.vo.interchange;

import java.util.List;

/**
 * @描述:  核查资料上报（用于交互） vo
 * @作者: likun
 * @时间: 2021/3/25 11:01
 */
public class InspectCommitChangeVO {
    private String nsrsbh;
    /**
     * 上报类型（单证备案1.0时可以没有该参数， 日常审单核查传值daily,年度单证核查传值year）
     */
    private String type;
    // 核查业务序号 当type=daily时传值日常审单核查业务序号，当type=year时传值年度单证核查业务序号。备案1.0的模式保持不变
    private Long inspectNo;
    private List<InspectCommitChangeVO.CommitChangeVO> dzmx;
    private String first;//是否是首次成功处理

    private WlxxVO wlxx;//物流信息

    /**
     *  任务表id(rwgl_external)，当有该节点并且值不为空时，代表补充核查资料报送
     *  问题： (企业端报送核查资料后，局端任务服务会监控上传的文件是否齐全，可能由于网络原因，上传的文件不全，而任务服务监控超过了最大的提取
     *  次数，会把该任务置为失败。企业端有个定时补充上传失败的服务，只把上传失败的文件同步到局端，而没有重新开启任务服务，让其监控，
     *  这样就造成企业端核查报送一直处于报送中)
     *  解决方式：这里增加taskId=rwgl_external表的主键， 更新任务表的状态为初始状态，提取次数置为0，让该任务重新处理
     */
    private Long taskId;

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getFirst() {
        return first;
    }

    public void setFirst(String first) {
        this.first = first;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public Long getInspectNo() {
        return inspectNo;
    }

    public void setInspectNo(Long inspectNo) {
        this.inspectNo = inspectNo;
    }

    public List<CommitChangeVO> getDzmx() {
        return dzmx;
    }

    public void setDzmx(List<CommitChangeVO> dzmx) {
        this.dzmx = dzmx;
    }

    public WlxxVO getWlxx() {
        return this.wlxx;

    }

    public void setWlxx(WlxxVO wlxx) {
        this.wlxx = wlxx;
    }

    public class CommitChangeVO{
        private Long id;
        private String dzdl;
        private String edocType;
        private String edocFlag;
        private Long edocId;
        private String edocState;
        private String edocTypeSub;
        private String edocNo;
        private String edocName;
        private String edocSize;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getDzdl() {
            return dzdl;
        }

        public void setDzdl(String dzdl) {
            this.dzdl = dzdl;
        }

        public String getEdocType() {
            return edocType;
        }

        public void setEdocType(String edocType) {
            this.edocType = edocType;
        }

        public String getEdocFlag() {
            return edocFlag;
        }

        public void setEdocFlag(String edocFlag) {
            this.edocFlag = edocFlag;
        }

        public Long getEdocId() {
            return edocId;
        }

        public void setEdocId(Long edocId) {
            this.edocId = edocId;
        }

        public String getEdocState() {
            return edocState;
        }

        public void setEdocState(String edocState) {
            this.edocState = edocState;
        }

        public String getEdocTypeSub() {
            return edocTypeSub;
        }

        public void setEdocTypeSub(String edocTypeSub) {
            this.edocTypeSub = edocTypeSub;
        }

        public String getEdocNo() {
            return edocNo;
        }

        public void setEdocNo(String edocNo) {
            this.edocNo = edocNo;
        }

        public String getEdocName() {
            return edocName;
        }

        public void setEdocName(String edocName) {
            this.edocName = edocName;
        }

        public String getEdocSize() {
            return edocSize;
        }

        public void setEdocSize(String edocSize) {
            this.edocSize = edocSize;
        }
    }
}
