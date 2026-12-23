package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.bjts.swgl.cxfw.model.enu.AtfxQyjbxxLsjlTypeEnum;
import com.tl.bjts.swgl.general.annotation.Dict;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * @author : sxf
 * @description : 案头分析-企业基本信息
 * @date : 2025/10/29 17:08
 */
public class AtfxQyjbxxMetaVO {


    /**
     * 登记序号
     */
    private String djxh;

    /**
     * 纳税人名称
     */
    private String nsrmc;

    /**
     * 纳税人识别号
     */
    private String nsrsbh;

    /**
     * 社会信用代码
     */
    private String shxydm;

    /**
     * 企业海关代码
     */
    private String hgqyDm;

    /**
     * 登记注册类型代码
     */
    @Dict("djzclx")
    private String djzclxDm;

    /**
     * 出口退税企业类型代码
     */
    @Dict("qylx_dm")
    private String cktsqylxDm;

    /**
     * 出口货物退(免)税计算方法代码
     */
    @Dict("js_mode")
    private String ckhwtmsjsffDm;

    /**
     * 生产经营地址
     */
    private String scjydz;

    /**
     * 注册地址
     */
    private String zcdz;

    /**
     * 经营范围
     */
    private String jyfw;

    /**
     * 登记日期
     */
    private String djrq;

    /**
     * 备案日期
     */
    private String barq;

    /**
     * 纳税人状态代码
     */
    @Dict("nsrzt")
    private String nsrztDm;

    /**
     * 法定代表人身份证号码
     */
    private String fddbrsfzjhm;

    /**
     * 法定代表人身份证件类型代码
     */
    @Dict("sfzjlx")
    private String fddbrsfzjlxDm;

    /**
     * 法定代表人姓名
     */
    private String fddbrxm;

    /**
     * 财务负责人身份证件号码
     */
    private String cwfzrsfzjhm;

    /**
     * 财务负责人身份证件种类代码
     */
    @Dict("sfzjlx")
    private String cwfzrsfzjzlDm;

    /**
     * 财务负责人姓名
     */
    private String cwfzrxm;

    /**
     * 从业人数
     */
    private String cyrs;

    /**
     * 首次出口日期
     */
    private String scckrq;

    /**
     * 首次退税申报日期
     */
    private String sctssbrq;

    /**
     * 企业分类管理等级
     */
    private String flgldj;

    /**
     * 一般纳税人认定时间
     */
    private String ybnsrrdsj;

    /**
     * 最大股东姓名
     */
    private String zdgdXm;

    /**
     * 股东数量
     */
    private Integer gdxxAllSize;

    /**
     * 变更记录数量
     */
    private Integer bgjlAllSize;

    /**
     * 三员关联数量
     */
    private Integer syglAllSize;

    /**
     * 稽查立案数量
     */
    private Integer jclaAllSize;

    /**
     * 行政处罚数量
     */
    private Integer xzcfAllSize;

    /**
     * 历史记录
     */
    private LsjlMeta lsjlMeta;


    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getShxydm() {
        return shxydm;
    }

    public void setShxydm(String shxydm) {
        this.shxydm = shxydm;
    }

    public String getHgqyDm() {
        return hgqyDm;
    }

    public void setHgqyDm(String hgqyDm) {
        this.hgqyDm = hgqyDm;
    }

    public String getDjzclxDm() {
        return djzclxDm;
    }

    public void setDjzclxDm(String djzclxDm) {
        this.djzclxDm = djzclxDm;
    }

    public String getCktsqylxDm() {
        return cktsqylxDm;
    }

    public void setCktsqylxDm(String cktsqylxDm) {
        this.cktsqylxDm = cktsqylxDm;
    }

    public String getCkhwtmsjsffDm() {
        return ckhwtmsjsffDm;
    }

    public void setCkhwtmsjsffDm(String ckhwtmsjsffDm) {
        this.ckhwtmsjsffDm = ckhwtmsjsffDm;
    }

    public String getScjydz() {
        return scjydz;
    }

    public void setScjydz(String scjydz) {
        this.scjydz = scjydz;
    }

    public String getZcdz() {
        return zcdz;
    }

    public void setZcdz(String zcdz) {
        this.zcdz = zcdz;
    }

    public String getJyfw() {
        return jyfw;
    }

    public void setJyfw(String jyfw) {
        this.jyfw = jyfw;
    }

    public String getDjrq() {
        return djrq;
    }

    public void setDjrq(String djrq) {
        this.djrq = djrq;
    }

    public String getBarq() {
        return barq;
    }

    public void setBarq(String barq) {
        this.barq = barq;
    }

    public String getNsrztDm() {
        return nsrztDm;
    }

    public void setNsrztDm(String nsrztDm) {
        this.nsrztDm = nsrztDm;
    }

    public String getFddbrsfzjhm() {
        return fddbrsfzjhm;
    }

    public void setFddbrsfzjhm(String fddbrsfzjhm) {
        this.fddbrsfzjhm = fddbrsfzjhm;
    }

    public String getFddbrsfzjlxDm() {
        return fddbrsfzjlxDm;
    }

    public void setFddbrsfzjlxDm(String fddbrsfzjlxDm) {
        this.fddbrsfzjlxDm = fddbrsfzjlxDm;
    }

    public String getFddbrxm() {
        return fddbrxm;
    }

    public void setFddbrxm(String fddbrxm) {
        this.fddbrxm = fddbrxm;
    }

    public String getCwfzrsfzjhm() {
        return cwfzrsfzjhm;
    }

    public void setCwfzrsfzjhm(String cwfzrsfzjhm) {
        this.cwfzrsfzjhm = cwfzrsfzjhm;
    }

    public String getCwfzrsfzjzlDm() {
        return cwfzrsfzjzlDm;
    }

    public void setCwfzrsfzjzlDm(String cwfzrsfzjzlDm) {
        this.cwfzrsfzjzlDm = cwfzrsfzjzlDm;
    }

    public String getCwfzrxm() {
        return cwfzrxm;
    }

    public void setCwfzrxm(String cwfzrxm) {
        this.cwfzrxm = cwfzrxm;
    }

    public String getCyrs() {
        return cyrs;
    }

    public void setCyrs(String cyrs) {
        this.cyrs = cyrs;
    }

    public String getScckrq() {
        return scckrq;
    }

    public void setScckrq(String scckrq) {
        this.scckrq = scckrq;
    }

    public String getSctssbrq() {
        return sctssbrq;
    }

    public void setSctssbrq(String sctssbrq) {
        this.sctssbrq = sctssbrq;
    }

    public String getFlgldj() {
        return flgldj;
    }

    public void setFlgldj(String flgldj) {
        this.flgldj = flgldj;
    }

    public String getYbnsrrdsj() {
        return ybnsrrdsj;
    }

    public void setYbnsrrdsj(String ybnsrrdsj) {
        this.ybnsrrdsj = ybnsrrdsj;
    }

    public String getZdgdXm() {
        return zdgdXm;
    }

    public void setZdgdXm(String zdgdXm) {
        this.zdgdXm = zdgdXm;
    }

    public Integer getGdxxAllSize() {
        return gdxxAllSize;
    }

    public void setGdxxAllSize(Integer gdxxAllSize) {
        this.gdxxAllSize = gdxxAllSize;
    }

    public Integer getBgjlAllSize() {
        return bgjlAllSize;
    }

    public void setBgjlAllSize(Integer bgjlAllSize) {
        this.bgjlAllSize = bgjlAllSize;
    }

    public Integer getSyglAllSize() {
        return syglAllSize;
    }

    public void setSyglAllSize(Integer syglAllSize) {
        this.syglAllSize = syglAllSize;
    }

    public Integer getJclaAllSize() {
        return jclaAllSize;
    }

    public void setJclaAllSize(Integer jclaAllSize) {
        this.jclaAllSize = jclaAllSize;
    }

    public Integer getXzcfAllSize() {
        return xzcfAllSize;
    }

    public void setXzcfAllSize(Integer xzcfAllSize) {
        this.xzcfAllSize = xzcfAllSize;
    }

    public LsjlMeta getLsjlMeta() {
        return lsjlMeta;
    }

    public void setLsjlMeta(LsjlMeta lsjlMeta) {
        this.lsjlMeta = lsjlMeta;
    }

    @Override
    public String toString() {
        return "AtfxQyjbxxMetaVO{" +
                "djxh='" + djxh + '\'' +
                ", nsrmc='" + nsrmc + '\'' +
                ", nsrsbh='" + nsrsbh + '\'' +
                ", shxydm='" + shxydm + '\'' +
                ", hgqyDm='" + hgqyDm + '\'' +
                ", djzclxDm='" + djzclxDm + '\'' +
                ", cktsqylxDm='" + cktsqylxDm + '\'' +
                ", ckhwtmsjsffDm='" + ckhwtmsjsffDm + '\'' +
                ", scjydz='" + scjydz + '\'' +
                ", zcdz='" + zcdz + '\'' +
                ", jyfw='" + jyfw + '\'' +
                ", djrq='" + djrq + '\'' +
                ", barq='" + barq + '\'' +
                ", nsrztDm='" + nsrztDm + '\'' +
                ", fddbrsfzjhm='" + fddbrsfzjhm + '\'' +
                ", fddbrsfzjlxDm='" + fddbrsfzjlxDm + '\'' +
                ", fddbrxm='" + fddbrxm + '\'' +
                ", cwfzrsfzjhm='" + cwfzrsfzjhm + '\'' +
                ", cwfzrsfzjzlDm='" + cwfzrsfzjzlDm + '\'' +
                ", cwfzrxm='" + cwfzrxm + '\'' +
                ", cyrs='" + cyrs + '\'' +
                ", scckrq='" + scckrq + '\'' +
                ", sctssbrq='" + sctssbrq + '\'' +
                ", flgldj='" + flgldj + '\'' +
                ", ybnsrrdsj='" + ybnsrrdsj + '\'' +
                ", zdgdXm='" + zdgdXm + '\'' +
                ", gdxxAllSize=" + gdxxAllSize +
                ", bgjlAllSize=" + bgjlAllSize +
                ", syglAllSize=" + syglAllSize +
                ", jclaAllSize=" + jclaAllSize +
                ", xzcfAllSize=" + xzcfAllSize +
                ", lsjlMeta=" + lsjlMeta +
                '}';
    }


    /**------------------------------- static class -------------------------------*/

    /**
     * 历史记录元数据
     */
    public static class LsjlMeta {

        public LsjlMeta() {
        }

        public LsjlMeta(boolean init) {
            if (init) {
                bgjlUnitMap = new HashMap<>();
                for (String s : AtfxQyjbxxLsjlTypeEnum.BGJL_TYPE_LIST) {
                    AtfxQyjbxxLsjlTypeEnum enu = AtfxQyjbxxLsjlTypeEnum.getByCode(s);
                    if (null != enu) {
                        bgjlUnitMap.put(enu.getCode(), new AtfxQyjbxxBgjlUnitVO(0, new ArrayList<>()));
                    }
                }

                this.flgldj = new AtfxQyjbxxLsjlFlgldjUnitVO(0, new ArrayList<>());
                this.ybnsrrdsj = new AtfxQyjbxxLsjlQyrdUnitVO(0, new ArrayList<>());
            }
        }

        /**
         * 变更记录表内的历史记录项
         * 详见 AtfxQyjbxxLsjlTypeEnum
         * key：枚举code
         */
        Map<String, AtfxQyjbxxBgjlUnitVO> bgjlUnitMap;

        /**
         * 企业分类管理等级
         */
        private AtfxQyjbxxLsjlFlgldjUnitVO flgldj;

        /**
         * 一般纳税人认定时间
         */
        private AtfxQyjbxxLsjlQyrdUnitVO ybnsrrdsj;


        public Map<String, AtfxQyjbxxBgjlUnitVO> getBgjlUnitMap() {
            return bgjlUnitMap;
        }

        public void setBgjlUnitMap(Map<String, AtfxQyjbxxBgjlUnitVO> bgjlUnitMap) {
            this.bgjlUnitMap = bgjlUnitMap;
        }

        public AtfxQyjbxxLsjlFlgldjUnitVO getFlgldj() {
            return flgldj;
        }

        public void setFlgldj(AtfxQyjbxxLsjlFlgldjUnitVO flgldj) {
            this.flgldj = flgldj;
        }

        public AtfxQyjbxxLsjlQyrdUnitVO getYbnsrrdsj() {
            return ybnsrrdsj;
        }

        public void setYbnsrrdsj(AtfxQyjbxxLsjlQyrdUnitVO ybnsrrdsj) {
            this.ybnsrrdsj = ybnsrrdsj;
        }


        @Override
        public String toString() {
            return "LsjlMeta{" +
                    "bgjlUnitMap=" + bgjlUnitMap +
                    ", flgldj=" + flgldj +
                    ", ybnsrrdsj=" + ybnsrrdsj +
                    '}';
        }
    }





}
