package com.tl.bjts.swgl.glfw.model.vo.JkmZbgl;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @author: Mamf
 * @date: 2022/6/10
 * @description
 */
public class JkmYcffMxVo {

    @ExcelSetting(colTitleName = "业务分类",isFirst=true)
    private String ywflJc;

    @ExcelSetting(colTitleName = "指标名称")
    private String zbSname;

    @ExcelSetting(colTitleName = "指标赋分")
    private String score;

    @ExcelSetting(colTitleName = "折算分数")
    private BigDecimal jkmScore;

    public String getYwflJc() {
        return this.ywflJc;

    }

    public void setYwflJc(String ywflJc) {
        this.ywflJc = ywflJc;
    }

    public String getZbSname() {
        return this.zbSname;

    }

    public void setZbSname(String zbSname) {
        this.zbSname = zbSname;
    }

    public String getScore() {
        return this.score;

    }

    public void setScore(String score) {
        this.score = score;
    }

    public BigDecimal getJkmScore() {
        return jkmScore;
    }

    public void setJkmScore(BigDecimal jkmScore) {
        this.jkmScore = jkmScore;
    }
}
