package com.tl.bjts.swgl.glfw.model.dto.xtrz;

import com.tl.common.ext.model.BaseListDTO;

/**
 * 说明：系统操作日志
 * 作者：李坤
 * 时间：2/10/20
 */
public class XtczrzDTO extends BaseListDTO {
    private String loglevel;
    private String logtimeq;
    private String logtimez;
    private String funcno;
    private String actno;
    private String loguser;
    private String lognr;

    public String getLoglevel() {
        return loglevel;
    }

    public void setLoglevel(String loglevel) {
        this.loglevel = loglevel;
    }

    public String getLogtimeq() {
        return logtimeq;
    }

    public void setLogtimeq(String logtimeq) {
        this.logtimeq = logtimeq;
    }

    public String getLogtimez() {
        return logtimez;
    }

    public void setLogtimez(String logtimez) {
        this.logtimez = logtimez;
    }

    public String getFuncno() {
        return funcno;
    }

    public void setFuncno(String funcno) {
        this.funcno = funcno;
    }

    public String getActno() {
        return actno;
    }

    public void setActno(String actno) {
        this.actno = actno;
    }

    public String getLoguser() {
        return loguser;
    }

    public void setLoguser(String loguser) {
        this.loguser = loguser;
    }

    public String getLognr() {
        return lognr;
    }

    public void setLognr(String lognr) {
        this.lognr = lognr;
    }
}
