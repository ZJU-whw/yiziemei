package com.tl.bjts.swgl.dzba.model.dto.apply;

import com.tl.bjts.swgl.dzba.model.dto.QueryBaseDTO;
import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.model.BaseListDTO;

import java.util.List;

/**
 * @描述: 未开通数字化单证备案企业查询
 * @作者: likun
 * @时间: 2022/4/15 16:15
 */
public class ApplyNotQueryDTO extends BaseListDTO {
    @NotEmpty(msg = "退税机关不能为空")
    private String swjgdm;
    private String qybs; // 社会信用码，企业海关代码，企业名称
    private List tsjsfs; // 是|退税计算方式，可以多选，参加下面字典
    private List gllb; // 是|管理类别，可以多选
    private String group; // 是|接单分组
    // 局端bjts同户名前缀
    private String dbUserBjts;
    // 局端tssh用户前缀
    private String dbUserTssh;

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getQybs() {
        return qybs;
    }

    public void setQybs(String qybs) {
        this.qybs = qybs;
    }

    public List getTsjsfs() {
        return tsjsfs;
    }

    public void setTsjsfs(List tsjsfs) {
        this.tsjsfs = tsjsfs;
    }

    public List getGllb() {
        return gllb;
    }

    public void setGllb(List gllb) {
        this.gllb = gllb;
    }

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public String getDbUserBjts() {
        return dbUserBjts;
    }

    public void setDbUserBjts(String dbUserBjts) {
        this.dbUserBjts = dbUserBjts;
    }

    public String getDbUserTssh() {
        return dbUserTssh;
    }

    public void setDbUserTssh(String dbUserTssh) {
        this.dbUserTssh = dbUserTssh;
    }
}
