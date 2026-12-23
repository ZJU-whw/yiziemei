package com.tl.bjts.swgl.cxfw.model.dto.atfx;

import com.tl.bjts.swgl.cxfw.model.dto.UuidDTO;
import com.tl.common.ext.annotation.NeedCheck;
import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.NotNull;
import com.tl.common.ext.annotation.RegexCheck;

import java.util.Date;
import java.util.List;

/**
 * @author : sxf
 * @description : 查询企业经营情况-概要信息 请求dto
 * @date : 2025/10/31 10:29
 */
public class AtfxJyqkGyxxQueryReqDTO extends UuidDTO {

    /**
     * 分析期起
     */
    @NotNull(msg = "分析期起不能为空")
    private Date fxqq;

    /**
     * 分析期止
     */
    @NotNull(msg = "分析期止不能为空")
    private Date fxqz;

    /**
     * 汇总纬度(n,y,j)
     */
    @NotEmpty(msg = "汇总纬度不能为空")
    @RegexCheck(pattern = "^n|y|j$")
    private String hzwd;

    /**
     * 汇总项目类型(jh, xs, ck, ts, sh)
     */
    private List<String> typeList;

    /**
     * 独立参数集合
     */
    @NeedCheck(nullEnable = true, collectEmpytEnable = true)
    private List<SelfParam> selfParamList;


    public Date getFxqq() {
        return fxqq;
    }

    public void setFxqq(Date fxqq) {
        this.fxqq = fxqq;
    }

    public Date getFxqz() {
        return fxqz;
    }

    public void setFxqz(Date fxqz) {
        this.fxqz = fxqz;
    }

    public String getHzwd() {
        return hzwd;
    }

    public void setHzwd(String hzwd) {
        this.hzwd = hzwd;
    }

    public List<String> getTypeList() {
        return typeList;
    }

    public void setTypeList(List<String> typeList) {
        this.typeList = typeList;
    }

    public List<SelfParam> getSelfParamList() {
        return selfParamList;
    }

    public void setSelfParamList(List<SelfParam> selfParamList) {
        this.selfParamList = selfParamList;
    }


    @Override
    public String toString() {
        return "AtfxJyqkGyxxQueryReqDTO{" +
                "fxqq=" + fxqq +
                ", fxqz=" + fxqz +
                ", hzwd='" + hzwd + '\'' +
                ", typeList=" + typeList +
                ", selfParamList=" + selfParamList +
                "} " + super.toString();
    }

    /**----------------------------- static class -----------------------------*/

    public static class SelfParam {

        /**
         * 项目类型(jh, xs, ck, ts, sh)
         */
        @RegexCheck(pattern = "^jh|xs|ck|ts|sh$", msg = "统计类型错误")
        private String type;

        /**
         * 具体参数值
         */
        private SelfParamInfo paramInfo;


        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public SelfParamInfo getParamInfo() {
            return paramInfo;
        }

        public void setParamInfo(SelfParamInfo paramInfo) {
            this.paramInfo = paramInfo;
        }


        @Override
        public String toString() {
            return "SelfParam{" +
                    "type='" + type + '\'' +
                    ", paramInfo=" + paramInfo +
                    '}';
        }
    }

    public static class SelfParamInfo {

        /**
         * 偏移量（正数代表曲线向左偏移【即时间加】，负数代表曲线向右偏移【即时间减】）
         */
        private Integer pyl;

        public Integer getPyl() {
            return pyl;
        }

        public void setPyl(Integer pyl) {
            this.pyl = pyl;
        }


        @Override
        public String toString() {
            return "SelfParamInfo{" +
                    "pyl=" + pyl +
                    '}';
        }
    }



}
