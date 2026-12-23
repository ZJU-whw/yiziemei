package com.tl.bjts.swgl.glfw.model.domain.xtrz;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "FG_LOG_SYNC_DATA")
public class FgLogSyncData implements Serializable {
    @Id
    @Column(name = "ID")
//    @GeneratedValue(strategy = GenerationType.IDENTITY, generator = "oracle")
    private Long id;

    @Column(name = "SYNC_TYPE")
    private String syncType;

    @Column(name = "SYNC_OBJ")
    private String syncObj;

    @Column(name = "LOGNR")
    private String lognr;

    @Column(name = "LOGTIME")
    private Date logtime;

    @Column(name = "LOGLEVEL")
    private String loglevel;

    @Column(name = "LOGUSER")
    private String loguser;

    private static final long serialVersionUID = 1L;

    /**
     * @return ID
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return SYNC_TYPE
     */
    public String getSyncType() {
        return syncType;
    }

    /**
     * @param syncType
     */
    public void setSyncType(String syncType) {
        this.syncType = syncType == null ? null : syncType.trim();
    }

    /**
     * @return SYNC_OBJ
     */
    public String getSyncObj() {
        return syncObj;
    }

    /**
     * @param syncObj
     */
    public void setSyncObj(String syncObj) {
        this.syncObj = syncObj == null ? null : syncObj.trim();
    }

    /**
     * @return LOGNR
     */
    public String getLognr() {
        return lognr;
    }

    /**
     * @param lognr
     */
    public void setLognr(String lognr) {
        this.lognr = lognr == null ? null : lognr.trim();
    }

    /**
     * @return LOGTIME
     */
    public Date getLogtime() {
        return logtime;
    }

    /**
     * @param logtime
     */
    public void setLogtime(Date logtime) {
        this.logtime = logtime;
    }

    /**
     * @return LOGLEVEL
     */
    public String getLoglevel() {
        return loglevel;
    }

    /**
     * @param loglevel
     */
    public void setLoglevel(String loglevel) {
        this.loglevel = loglevel == null ? null : loglevel.trim();
    }

    /**
     * @return LOGUSER
     */
    public String getLoguser() {
        return loguser;
    }

    /**
     * @param loguser
     */
    public void setLoguser(String loguser) {
        this.loguser = loguser == null ? null : loguser.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", syncType=").append(syncType);
        sb.append(", syncObj=").append(syncObj);
        sb.append(", lognr=").append(lognr);
        sb.append(", logtime=").append(logtime);
        sb.append(", loglevel=").append(loglevel);
        sb.append(", loguser=").append(loguser);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}