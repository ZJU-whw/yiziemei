package com.tl.bjts.swgl.dzba.model.vo.cqwsb;

/**
 * @description 查询进项发票信息
 * @author: Mamf
 * @date: 2025/3/28 11:37
 */
public class JxfpxxVo {

    private String fppzDm;  //01 专票  02 普票

    private String hxytDm;  //增值税抵扣用途:1 ，   退税抵扣用途:2

    private String ygxrzsj; //勾选认证日期

    public String getFppzDm() {
        return this.fppzDm;

    }

    public void setFppzDm(String fppzDm) {
        this.fppzDm = fppzDm;
    }

    public String getHxytDm() {
        return this.hxytDm;

    }

    public void setHxytDm(String hxytDm) {
        this.hxytDm = hxytDm;
    }

    public String getYgxrzsj() {
        return this.ygxrzsj;

    }

    public void setYgxrzsj(String ygxrzsj) {
        this.ygxrzsj = ygxrzsj;
    }
}
