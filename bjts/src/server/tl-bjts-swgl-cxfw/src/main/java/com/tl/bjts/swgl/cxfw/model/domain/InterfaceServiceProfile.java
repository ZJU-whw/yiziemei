package com.tl.bjts.swgl.cxfw.model.domain;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "INTERFACE_SERVICE_PROFILE")
public class InterfaceServiceProfile implements Serializable {
    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "SERVNAME")
    private String servname;

    @Column(name = "SERVURL")
    private String servurl;

    @Column(name = "APPID")
    private String appid;

    @Column(name = "APPKEY")
    private String appkey;

    @Column(name = "IPSET")
    private String ipset;

    @Column(name = "YXBZ")
    private String yxbz;

    @Column(name = "NOTE")
    private String note;

    @Column(name = "LASTTIME")
    private Date lasttime;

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
     * @return SERVNAME
     */
    public String getServname() {
        return servname;
    }

    /**
     * @param servname
     */
    public void setServname(String servname) {
        this.servname = servname == null ? null : servname.trim();
    }

    /**
     * @return SERVURL
     */
    public String getServurl() {
        return servurl;
    }

    /**
     * @param servurl
     */
    public void setServurl(String servurl) {
        this.servurl = servurl == null ? null : servurl.trim();
    }

    /**
     * @return APPID
     */
    public String getAppid() {
        return appid;
    }

    /**
     * @param appid
     */
    public void setAppid(String appid) {
        this.appid = appid == null ? null : appid.trim();
    }

    /**
     * @return APPKEY
     */
    public String getAppkey() {
        return appkey;
    }

    /**
     * @param appkey
     */
    public void setAppkey(String appkey) {
        this.appkey = appkey == null ? null : appkey.trim();
    }

    /**
     * @return IPSET
     */
    public String getIpset() {
        return ipset;
    }

    /**
     * @param ipset
     */
    public void setIpset(String ipset) {
        this.ipset = ipset == null ? null : ipset.trim();
    }

    /**
     * @return YXBZ
     */
    public String getYxbz() {
        return yxbz;
    }

    /**
     * @param yxbz
     */
    public void setYxbz(String yxbz) {
        this.yxbz = yxbz == null ? null : yxbz.trim();
    }

    /**
     * @return NOTE
     */
    public String getNote() {
        return note;
    }

    /**
     * @param note
     */
    public void setNote(String note) {
        this.note = note == null ? null : note.trim();
    }

    /**
     * @return LASTTIME
     */
    public Date getLasttime() {
        return lasttime;
    }

    /**
     * @param lasttime
     */
    public void setLasttime(Date lasttime) {
        this.lasttime = lasttime;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", servname=").append(servname);
        sb.append(", servurl=").append(servurl);
        sb.append(", appid=").append(appid);
        sb.append(", appkey=").append(appkey);
        sb.append(", ipset=").append(ipset);
        sb.append(", yxbz=").append(yxbz);
        sb.append(", note=").append(note);
        sb.append(", lasttime=").append(lasttime);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}