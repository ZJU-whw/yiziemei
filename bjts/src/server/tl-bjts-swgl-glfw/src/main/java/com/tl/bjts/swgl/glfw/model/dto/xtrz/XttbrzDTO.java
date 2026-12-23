package com.tl.bjts.swgl.glfw.model.dto.xtrz;

import com.tl.common.ext.model.BaseListDTO;

/**
 * 说明：系统同步日志
 * 作者：李坤
 * 时间：2/10/20
 */
public class XttbrzDTO extends BaseListDTO {
    private String loglevel;
    private String logtimeq;
    private String logtimez;
    private String sync_type;
    private String sync_obj;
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

    public String getSync_type() {
        return sync_type;
    }

    public void setSync_type(String sync_type) {
        this.sync_type = sync_type;
    }

    public String getSync_obj() {
        return sync_obj;
    }

    public void setSync_obj(String sync_obj) {
        this.sync_obj = sync_obj;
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
