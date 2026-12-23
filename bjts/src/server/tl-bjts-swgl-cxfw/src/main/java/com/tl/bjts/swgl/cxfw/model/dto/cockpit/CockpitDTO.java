package com.tl.bjts.swgl.cxfw.model.dto.cockpit;

import com.tl.common.ext.annotation.AntiSqlInjection;
import org.apache.commons.lang3.StringUtils;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * @Author whg
 * @create 2022/12/16 14:34
 * @description：
 */
public class CockpitDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 税务机关代码
     */
    private String swjgDm;

    /**
     * 税务机关代码前缀
     */
    @AntiSqlInjection
    private String swjgDmPre;

    /**
     * 需要截取的税务机关代码位数
     */
    private int subNum;

    /**
     * 企业类型，1-生产，2-外贸
     */
    private String qylx;

    /**
     * 所属期
     */
    private String ssq;

    /**
     * 上年所属期
     */
    private String snSsq;

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getSwjgDmPre() {
        return swjgDmPre;
    }

    public void setSwjgDmPre(String swjgDmPre) {
        this.swjgDmPre = swjgDmPre;
    }

    public int getSubNum() {
        return subNum;
    }

    public void setSubNum(int subNum) {
        this.subNum = subNum;
    }

    public String getSsq() {
        //默认取上个月作为所属期
        if (StringUtils.isEmpty(ssq)){
            DateTimeFormatter df = DateTimeFormatter.ofPattern("YYYYMM");
            return df.format(LocalDate.now().plusMonths(-1));
        }
        return ssq;
    }

    public void setSsq(String ssq) {
        this.ssq = ssq;
    }

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public String getSnSsq() {
        return snSsq;
    }

    public void setSnSsq(String snSsq) {
        this.snSsq = snSsq;
    }
}
