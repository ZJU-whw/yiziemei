package com.tl.bjts.swgl.dzba.model.dto.inspect;

/**
 * @描述: 核查序号字符串对象
 * @作者: likun
 * @时间: 2022/2/14 11:56
 */
public class InspectIdsDTO {
    private String ids;

    public String getIds() {
        return ids;
    }

    public void setIds(String ids) {
        this.ids = ids;
    }

    @Override
    public String toString() {
        return "InspectIdsDTO{" +
                "ids='" + ids + '\'' +
                '}';
    }
}
