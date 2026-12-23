package com.tl.bjts.swgl.dzba.model.dto.dzswj;

/**
 * @author : likun
 * @description : 电子税务局（征纳互动）传输对象
 * @date : 2026/7/24 11:02
 */
public class DzswjZnhdV2DTO {
    /**
     *  业务报文
     *  JSON业务报文，以Base64编码
     */
    private String data;

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "DzswjZnhdV2DTO{" +
                "data='" + data + '\'' +
                '}';
    }
}
