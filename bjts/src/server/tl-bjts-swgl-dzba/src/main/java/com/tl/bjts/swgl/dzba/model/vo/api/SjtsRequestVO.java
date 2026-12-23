package com.tl.bjts.swgl.dzba.model.vo.api;

import java.util.List;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-03-27
 * 描述：     第三方接口---下载实际退税信息请求
 */
public class SjtsRequestVO {

    private int  nums; //总数数量

    private List<SjtsDetailsList> stxxlist;

    public int getNums() {
        return nums;
    }

    public void setNums(int nums) {
        this.nums = nums;
    }

    public List<SjtsDetailsList> getStxxlist() {
        return stxxlist;
    }

    public void setStxxlist(List<SjtsDetailsList> stxxlist) {
        this.stxxlist = stxxlist;
    }
}
