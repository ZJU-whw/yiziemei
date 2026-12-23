package com.tl.bjts.swgl.cxfw.model.dto;

import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.model.BaseListDTO;

import java.math.BigDecimal;
import java.util.List;

/**
 * @描述: 办理情况查询保存
 * @作者: likun
 * @时间: 2020/11/10 10:56
 */
public class BlqkcxSaveListDTO  {
    private List<BlqkcxSaveDTO> list;

    public List<BlqkcxSaveDTO> getList() {
        return list;
    }

    public void setList(List<BlqkcxSaveDTO> list) {
        this.list = list;
    }
}
