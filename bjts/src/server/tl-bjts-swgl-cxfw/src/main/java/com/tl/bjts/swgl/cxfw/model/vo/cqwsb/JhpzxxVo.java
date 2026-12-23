package com.tl.bjts.swgl.cxfw.model.vo.cqwsb;

import java.util.Date;

/**
 * @author : 进货凭证信息
 * @description :
 * @date : 2025/4/11 16:08
 */
public class JhpzxxVo {

    private String fpdm;

    private String fphm;

    private String fppzDm;

    private String hxytDm;

    private Date ygxrzsj;

    private String skssq;

    private String tableName;

    public String getSkssq() {
        return skssq;
    }

    public void setSkssq(String skssq) {
        this.skssq = skssq;
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public String getFpdm() {
        if (null == fpdm){
            return "";
        }
        return fpdm;
    }

    public void setFpdm(String fpdm) {
        this.fpdm = fpdm;
    }

    public String getFphm() {
        return fphm;
    }

    public void setFphm(String fphm) {
        this.fphm = fphm;
    }

    public String getFppzDm() {
        return fppzDm;
    }

    public void setFppzDm(String fppzDm) {
        this.fppzDm = fppzDm;
    }

    public String getHxytDm() {
        return hxytDm;
    }

    public void setHxytDm(String hxytDm) {
        this.hxytDm = hxytDm;
    }

    public Date getYgxrzsj() {
        return ygxrzsj;
    }

    public void setYgxrzsj(Date ygxrzsj) {
        this.ygxrzsj = ygxrzsj;
    }
}
