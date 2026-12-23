package com.tl.bjts.swgl.glfw.model.dto.notice;

import com.tl.common.ext.annotation.ExcelSetting;
import com.tl.common.ext.annotation.ExcelSheet;

import java.util.Date;

/**
 * 说明：新增/更新通知
 *   该类中的ExcelSetting用于excel通用导入方式
 * 作者：李坤
 * 时间：2/17/20
 */
@ExcelSheet(name="企业通知导入")
public class NoticeUpdateDTO {
    private Long id;
    private String notitype;
    @ExcelSetting(colTitleName = "截止时间")
    private String valid_time;
    @ExcelSetting(colTitleName = "通知对象",notEmpty = true,maxLength = 20)
    private String objval;
    @ExcelSetting(colTitleName = "标题",notEmpty = true,maxLength = 200)
    private String title;
    @ExcelSetting(colTitleName = "正文",notEmpty = true,maxLength = 4000)
    private String content;
    private String bz;
    @ExcelSetting(colTitleName = "抄送对象",maxLength = 4000)
    private String csdx;

//    @ExcelSetting(colTitleName = "测试时间",notEmpty = true)
//    private Date testDate;
//
//    @ExcelSetting(colTitleName = "测试数值",isNumber = true,notEmpty = true)
//    private Long testNumber;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNotitype() {
        return notitype;
    }

    public void setNotitype(String notitype) {
        this.notitype = notitype;
    }

    public String getValid_time() {
        return valid_time;
    }

    public void setValid_time(String valid_time) {
        this.valid_time = valid_time;
    }

    public String getObjval() {
        return objval;
    }

    public void setObjval(String objval) {
        this.objval = objval;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getBz() {
        return bz;
    }

    public void setBz(String bz) {
        this.bz = bz;
    }

    public String getCsdx() {
        return csdx;
    }

    public void setCsdx(String csdx) {
        this.csdx = csdx;
    }

//    public Date getTestDate() {
//        return testDate;
//    }
//
//    public void setTestDate(Date testDate) {
//        this.testDate = testDate;
//    }
//
//    public Long getTestNumber() {
//        return testNumber;
//    }
//
//    public void setTestNumber(Long testNumber) {
//        this.testNumber = testNumber;
//    }
}

