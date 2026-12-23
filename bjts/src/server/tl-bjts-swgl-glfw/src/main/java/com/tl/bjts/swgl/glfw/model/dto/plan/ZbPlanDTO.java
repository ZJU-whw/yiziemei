package com.tl.bjts.swgl.glfw.model.dto.plan;

import com.tl.bjts.swgl.glfw.model.domain.ZbTsjhxdWhModel;
import com.tl.common.ext.model.BaseListDTO;

import java.util.List;

/**
 * @Author：Mamf
 * @Date: 2020/11/27.
 * @Description:
 */
public class ZbPlanDTO extends BaseListDTO {

    private String swjgdm;

    private String jhny;

    private String pc;

    private String whqx;//维护权限

    private List<ZbTsjhxdWhModel> saveList; //保存数据

    public List<ZbTsjhxdWhModel> getSaveList() {
        return this.saveList;

    }

    public void setSaveList(List<ZbTsjhxdWhModel> saveList) {
        this.saveList = saveList;
    }

    public String getSwjgdm() {
        return this.swjgdm;

    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getJhny() {
        return this.jhny;

    }

    public void setJhny(String jhny) {
        this.jhny = jhny;
    }

    public String getPc() {
        return this.pc;

    }

    public void setPc(String pc) {
        this.pc = pc;
    }

    public String getWhqx() {
        return whqx;
    }

    public void setWhqx(String whqx) {
        this.whqx = whqx;
    }
}
