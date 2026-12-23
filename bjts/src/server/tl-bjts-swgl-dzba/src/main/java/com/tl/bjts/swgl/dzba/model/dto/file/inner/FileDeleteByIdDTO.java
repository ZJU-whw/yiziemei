package com.tl.bjts.swgl.dzba.model.dto.file.inner;


/**
 * @author :wanglintao
 * @description :
 * @date :2025/2/14 16:32
 */
public class FileDeleteByIdDTO extends BaseIdDTO {

    private String busitype;

    public String getBusitype() {
        return busitype;
    }

    public void setBusitype(String busitype) {
        this.busitype = busitype;
    }

    @Override
    public String toString() {
        return "FileDeleteByIdDTO{" +
                "busitype='" + busitype + '\'' +
                "} " + super.toString();
    }
}
