package com.tl.bjts.fetch.data.conf;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

/**
 * @Author：Mamf
 * @Date: 2020/9/7.
 * @Description:
 */
@Component
@ConfigurationProperties(
        prefix = "app"
)
@RefreshScope
public class AppProperties {

    private boolean preTest=true;

    private boolean dzdzRun=true;
    //申报反馈服务路径
    private String sbServiceUrl = "http://80.12.137.23:9800/sb_service/";

    //历史申报批次查询是否包含gc_ywlc_info_his表(宁波生产环境数据库中有该表，浙江生产环境不一定有)
    private String hasYwlcHis = "Y";

    /**
     *  数电用户
     */
    private String sdUser = "gt4_yyzc_zr_sjtb";

    /**
     *  历史申报数据反馈每次分包大小(明细量)
     */
    private Integer hisSjfkPacket = 500;

    public String getSdUser() {
        return this.sdUser;

    }

    public void setSdUser(String sdUser) {
        this.sdUser = sdUser;
    }

    public boolean getDzdzRun() {
        return this.dzdzRun;
    }

    public void setDzdzRun(boolean dzdzRun) {
        this.dzdzRun = dzdzRun;
    }

    public boolean getPreTest() {
        return this.preTest;

    }

    public void setPreTest(boolean preTest) {
        this.preTest = preTest;
    }

    public String getSbServiceUrl() {
        return sbServiceUrl;
    }

    public void setSbServiceUrl(String sbServiceUrl) {
        this.sbServiceUrl = sbServiceUrl;
    }

    public String getHasYwlcHis() {
        return hasYwlcHis;
    }

    public void setHasYwlcHis(String hasYwlcHis) {
        this.hasYwlcHis = hasYwlcHis;
    }

    public Integer getHisSjfkPacket() {
        return hisSjfkPacket;
    }

    public void setHisSjfkPacket(Integer hisSjfkPacket) {
        this.hisSjfkPacket = hisSjfkPacket;
    }
}
