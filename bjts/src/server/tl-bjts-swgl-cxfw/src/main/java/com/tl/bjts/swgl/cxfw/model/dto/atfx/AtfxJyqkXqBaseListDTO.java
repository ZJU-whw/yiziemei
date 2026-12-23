package com.tl.bjts.swgl.cxfw.model.dto.atfx;

import com.tl.bjts.swgl.cxfw.model.dto.UuidDTO;
import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.NotNull;
import com.tl.common.ext.model.BaseListDTO;

import java.util.Date;
import java.util.List;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-进货信息-详情分页查询基础dto
 * @date : 2025/11/3 15:25
 */
public class AtfxJyqkXqBaseListDTO extends BaseListDTO {

    /**
     * uuid
     */
    @NotEmpty(msg = "数据凭证不能为空")
    private String uuid;

    /**
     * uuid的dto，用于衍生传递用户信息等
     */
    private UuidDTO uuidDto;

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
     * 关键字list，用于处理计算同比等
     */
    private List<String> gjzList;


    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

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

    public UuidDTO getUuidDto() {
        return uuidDto;
    }

    public void setUuidDto(UuidDTO uuidDto) {
        this.uuidDto = uuidDto;
    }

    public List<String> getGjzList() {
        return gjzList;
    }

    public void setGjzList(List<String> gjzList) {
        this.gjzList = gjzList;
    }

    @Override
    public String toString() {
        return "AtfxJyqkXqBaseListDTO{" +
                "uuid='" + uuid + '\'' +
                ", uuidDto=" + uuidDto +
                ", fxqq=" + fxqq +
                ", fxqz=" + fxqz +
                ", gjzList=" + gjzList +
                "} " + super.toString();
    }
}
