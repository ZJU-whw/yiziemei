package com.tl.bjts.swgl.dzba.model.domain.inspect;

import com.tl.bjts.swgl.dzba.model.domain.InspectBackIndexProfile;
import com.tl.bjts.swgl.dzba.model.domain.InspectBackProfile;

import java.util.List;

/**
 * @描述: 核查任务退回写入数据库对象
 * @作者: likun
 * @时间: 2022/12/14 13:35
 */
public class InspectBackDB {
    /**
     *  核查任务退回对象
     */
    private InspectBackProfile back;
    /**
     *  核查任务退回索引对象列表
     */
    private List<InspectBackIndexProfile> backIndexList;

    public InspectBackProfile getBack() {
        return back;
    }

    public void setBack(InspectBackProfile back) {
        this.back = back;
    }

    public List<InspectBackIndexProfile> getBackIndexList() {
        return backIndexList;
    }

    public void setBackIndexList(List<InspectBackIndexProfile> backIndexList) {
        this.backIndexList = backIndexList;
    }

    @Override
    public String toString() {
        return "InspectBackDB{" +
                "back=" + back +
                ", backIndexList=" + backIndexList +
                '}';
    }
}
