package com.tl.bjts.swgl.dzba.model.vo.cqwsb;

/**
 * @author : likun
 * @description : 导入excel结果返回对象
 * 导入Excel申报明细反馈结果
 * @date : 2024/8/21 14:59
 */
public class ImportExcelResultVO {
    /**
     *  行号
     */
    private String line;
    /**
     *  业务主键，例如21位报关单号或者20位代理证明号
     */
    private String busiKey;

    /**
     *  说明
     */
    private String note;

    /**
     *  结果，true-成功 false-失败
     */
    private Boolean flag;

    /**
     * 结果中文
     */
    private String flagZh;


    /**
     *  业务主键2，通过与busiKey组成唯一性主键，目前预警指标（货源地不一致）使用
     */
    private String busiKey2;

    public String getLine() {
        return line;
    }

    public void setLine(String line) {
        this.line = line;
    }

    public ImportExcelResultVO() {
    }

    public ImportExcelResultVO(String line, String busiKey, String note, Boolean flag, String flagZh) {
        this.line = line;
        this.busiKey = busiKey;
        this.note = note;
        this.flag = flag;
        this.flagZh = flagZh;
    }

    public ImportExcelResultVO(String line, String busiKey, String note, Boolean flag, String flagZh, String busiKey2) {
        this.line = line;
        this.busiKey = busiKey;
        this.note = note;
        this.flag = flag;
        this.flagZh = flagZh;
        this.busiKey2 = busiKey2;
    }

    public ImportExcelResultVO(String line, String busiKey, String note, Boolean flag, String flagZh, Long mxbId) {
        this.line = line;
        this.busiKey = busiKey;
        this.note = note;
        this.flag = flag;
        this.flagZh = flagZh;
    }

    public ImportExcelResultVO(String line, String busiKey, String note, Boolean flag) {
        this.line = line;
        this.busiKey = busiKey;
        this.note = note;
        this.flag = flag;
    }

    public ImportExcelResultVO(String busiKey, String note, Boolean flag) {
        this.busiKey = busiKey;
        this.note = note;
        this.flag = flag;
    }

    public String getBusiKey() {
        return busiKey;
    }

    public void setBusiKey(String busiKey) {
        this.busiKey = busiKey;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public Boolean getFlag() {
        return flag;
    }

    public void setFlag(Boolean flag) {
        this.flag = flag;
    }

    public String getFlagZh() {
        return flagZh;
    }

    public void setFlagZh(String flagZh) {
        this.flagZh = flagZh;
    }


    // 添加一个方法用于将 line 字段转换为整数
    public int getLineAsInteger() {
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid line value: " + line, e);
        }
    }

    @Override
    public String toString() {
        return "ImportExcelResultVO{" +
                "line='" + line + '\'' +
                ", busiKey='" + busiKey + '\'' +
                ", note='" + note + '\'' +
                ", flag=" + flag +
                ", flagZh='" + flagZh + '\'' +
                '}';
    }

    public String getBusiKey2() {
        return busiKey2;
    }

    public void setBusiKey2(String busiKey2) {
        this.busiKey2 = busiKey2;
    }
}
