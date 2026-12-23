package com.tl.bjts.swgl.dzba.model.vo.tsgz;

import java.util.List;

/**
 * @描述: 获取统计数据(来源统计报表)
 * @作者: likun
 * @时间: 2021/7/12 22:17
 */
public class TsgzTjbbVO {
     private TsgzUserInfo userInfo;//用户信息
     private TjbbOtherInfo otherInfo;//其他信息
     private List<TjbbSpfbqk> spfbqk; //商品分布情况
     private List<TjbbHgfbqk> hgfbqk; //海关分布情况
     private List<TjbbJgfsqk> jgfsqk; //监管方式情况
     private List<TjbbMygjfbqk> mygjfbqk; //贸易国家分布情况

    public TsgzUserInfo getUserInfo() {
        return userInfo;
    }

    public void setUserInfo(TsgzUserInfo userInfo) {
        this.userInfo = userInfo;
    }

    public List<TjbbSpfbqk> getSpfbqk() {
        return spfbqk;
    }

    public void setSpfbqk(List<TjbbSpfbqk> spfbqk) {
        this.spfbqk = spfbqk;
    }

    public List<TjbbHgfbqk> getHgfbqk() {
        return hgfbqk;
    }

    public void setHgfbqk(List<TjbbHgfbqk> hgfbqk) {
        this.hgfbqk = hgfbqk;
    }

    public List<TjbbJgfsqk> getJgfsqk() {
        return jgfsqk;
    }

    public void setJgfsqk(List<TjbbJgfsqk> jgfsqk) {
        this.jgfsqk = jgfsqk;
    }

    public List<TjbbMygjfbqk> getMygjfbqk() {
        return mygjfbqk;
    }

    public void setMygjfbqk(List<TjbbMygjfbqk> mygjfbqk) {
        this.mygjfbqk = mygjfbqk;
    }

    public TjbbOtherInfo getOtherInfo() {
        return otherInfo;
    }

    public void setOtherInfo(TjbbOtherInfo otherInfo) {
        this.otherInfo = otherInfo;
    }
}
