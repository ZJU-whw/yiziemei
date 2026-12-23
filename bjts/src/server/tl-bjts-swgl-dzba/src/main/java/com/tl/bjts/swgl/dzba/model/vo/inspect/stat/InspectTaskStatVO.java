package com.tl.bjts.swgl.dzba.model.vo.inspect.stat;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @描述: 核查任务统计 返回对象
 * @作者: likun
 * @时间: 2021/3/30 10:29
 */
public class InspectTaskStatVO {
    @ExcelSetting(colTitleName = "退税方式",isFirst = true,width = 12)
    private String tsjsfs;
    @ExcelSetting(colTitleName = "分类管理",width = 12)
    private String gllb;

    @ExcelSetting(colTitleName = "企业户数",width = 17)
    private Long qyhs;//企业户数

    @ExcelSetting(colTitleName = "核查任务【总数】")
    private Long hcrwZs; //核查任务总数
    @ExcelSetting(colTitleName = "核查任务【无纸化】")
    private Long hcrwWzh;//核查任务无纸化
    @ExcelSetting(colTitleName = "核查任务【无纸化占比(百分比)】",width = 30)
    private BigDecimal hcrwWZhZb;//核查任务无纸化占比
    @ExcelSetting(colTitleName = "结论正常【户数】")
    private Long jlzcHs;//	结论正常户数
    @ExcelSetting(colTitleName = "结论正常【任务数】")
    private Long jlzcRws;//	结论正常任务数
    @ExcelSetting(colTitleName = "结论异常【户数】")
    private Long jlycHs;//结论异常户数
    @ExcelSetting(colTitleName = "结论异常【任务数】")
    private Long jlycRws;//结论异常任务数


    public Long getQyhs() {
        return qyhs;
    }

    public void setQyhs(Long qyhs) {
        this.qyhs = qyhs;
    }

    public Long getHcrwZs() {
        return hcrwZs;
    }

    public void setHcrwZs(Long hcrwZs) {
        this.hcrwZs = hcrwZs;
    }

    public Long getHcrwWzh() {
        return hcrwWzh;
    }

    public void setHcrwWzh(Long hcrwWzh) {
        this.hcrwWzh = hcrwWzh;
    }

    public BigDecimal getHcrwWZhZb() {
        return hcrwWZhZb;
    }

    public void setHcrwWZhZb(BigDecimal hcrwWZhZb) {
        this.hcrwWZhZb = hcrwWZhZb;
    }

    public Long getJlzcHs() {
        return jlzcHs;
    }

    public void setJlzcHs(Long jlzcHs) {
        this.jlzcHs = jlzcHs;
    }

    public Long getJlzcRws() {
        return jlzcRws;
    }

    public void setJlzcRws(Long jlzcRws) {
        this.jlzcRws = jlzcRws;
    }

    public Long getJlycHs() {
        return jlycHs;
    }

    public void setJlycHs(Long jlycHs) {
        this.jlycHs = jlycHs;
    }

    public Long getJlycRws() {
        return jlycRws;
    }

    public void setJlycRws(Long jlycRws) {
        this.jlycRws = jlycRws;
    }

    public String getGllb() {
        return gllb;
    }

    public void setGllb(String gllb) {
        this.gllb = gllb;
    }

    public String getTsjsfs() {
        return tsjsfs;
    }

    public void setTsjsfs(String tsjsfs) {
        this.tsjsfs = tsjsfs;
    }
}
