package com.tl.bjts.swgl.dzba.model.vo.inspect.year;

import java.math.BigDecimal;
import java.util.List;

/**
 * @描述: 年度单证核查-核查完成前置服务返回vo
 * @作者: likun
 * @时间: 2022/3/7 10:11
 */
public class ProjectExaminePreVO {
    //项目结论(1合格2整改后合格3不合格)
    private String projectResult;
    // 项目结论为不合格时，有问题的业务笔数
    private Integer problemNum;
    // 项目结论为不合格时，有问题的退税额
    private BigDecimal problemSe;
    // 核查完成时间(XXXX年XX月XX日)
    private String inspectTime;
    // 项目结论为不合格时，有问题的业务明细
    private List<ExamineBusinessVO> problemDatas;

    public class ExamineBusinessVO{
        private Long  id; // 核查业务序号(前端隐藏)
        private String sbywzl; //申报业务种类
        private String sbnypc; //申报年月批次
        private String entryId; //报关单号
        private BigDecimal je; //出口销售额(美元)
        private BigDecimal se; //申报退免税额
        private String examineResult; //审核结论
        private String examineNote; //审核意见

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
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

        public String getEntryId() {
            return entryId;
        }

        public void setEntryId(String entryId) {
            this.entryId = entryId;
        }

        public BigDecimal getJe() {
            return je;
        }

        public void setJe(BigDecimal je) {
            this.je = je;
        }

        public BigDecimal getSe() {
            return se;
        }

        public void setSe(BigDecimal se) {
            this.se = se;
        }

        public String getExamineResult() {
            return examineResult;
        }

        public void setExamineResult(String examineResult) {
            this.examineResult = examineResult;
        }

        public String getExamineNote() {
            return examineNote;
        }

        public void setExamineNote(String examineNote) {
            this.examineNote = examineNote;
        }
    }

    public String getProjectResult() {
        return projectResult;
    }

    public void setProjectResult(String projectResult) {
        this.projectResult = projectResult;
    }

    public Integer getProblemNum() {
        return problemNum;
    }

    public void setProblemNum(Integer problemNum) {
        this.problemNum = problemNum;
    }

    public BigDecimal getProblemSe() {
        return problemSe;
    }

    public void setProblemSe(BigDecimal problemSe) {
        this.problemSe = problemSe;
    }

    public String getInspectTime() {
        return inspectTime;
    }

    public void setInspectTime(String inspectTime) {
        this.inspectTime = inspectTime;
    }

    public List<ExamineBusinessVO> getProblemDatas() {
        return problemDatas;
    }

    public void setProblemDatas(List<ExamineBusinessVO> problemDatas) {
        this.problemDatas = problemDatas;
    }
}
