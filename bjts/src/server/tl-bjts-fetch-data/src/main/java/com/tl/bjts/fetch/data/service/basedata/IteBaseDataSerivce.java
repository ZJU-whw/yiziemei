package com.tl.bjts.fetch.data.service.basedata;


import com.tl.bjts.fetch.data.model.TLITEListInfo;

import java.util.Map;

public interface IteBaseDataSerivce {

    // 获取列表List
    TLITEListInfo getLbList(Map parampMap);
    // 获取详细信息集合
    TLITEListInfo getDetailList(Map parampMap);


}
