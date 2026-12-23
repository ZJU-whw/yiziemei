package com.tl.bjts.swgl.glfw.model.dto.cdgl;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.NotNull;

import java.util.List;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-16
 * 描述：
 */
public class CdsqSzfxDTO {
    @NotEmpty
    private List<Pzxx> pzxx;
    @NotNull
    private String fx_flag;

    private String bz;

    public List<Pzxx> getPzxx() {
        return pzxx;
    }

    public void setPzxx(List<Pzxx> pzxx) {
        this.pzxx = pzxx;
    }

    public String getFx_flag() {
        return fx_flag;
    }

    public void setFx_flag(String fx_flag) {
        this.fx_flag = fx_flag;
    }

    public String getBz() {
        return bz;
    }

    public void setBz(String bz) {
        this.bz = bz;
    }

    public  class  Pzxx {


        private String cpcode;
        private String pzlx;
        private String pzhm;

         public String getCpcode() {
             return cpcode;
         }

         public void setCpcode(String cpcode) {
             this.cpcode = cpcode;
         }

         public String getPzlx() {
             return pzlx;
         }

         public void setPzlx(String pzlx) {
             this.pzlx = pzlx;
         }

         public String getPzhm() {
             return pzhm;
         }

         public void setPzhm(String pzhm) {
             this.pzhm = pzhm;
         }
     }

}
