package com.tl.bjts.swgl.cxfw.dao;

import com.tl.bjts.swgl.cxfw.model.domain.TsgzDataHistoryModel;
import com.tl.bjts.swgl.cxfw.model.domain.TsgzDataModel;
import com.tl.bjts.swgl.cxfw.utils.TlTkMapper;

public interface TsgzDataHistoryModelMapper extends TlTkMapper<TsgzDataHistoryModel> {

    /**
     * 查询数据信息是否存在
     * @param model
     * @return
     */
    TsgzDataHistoryModel existData(TsgzDataHistoryModel model);

    /**
     * 插入数据信息
     * @param model
     */
    void insertData(TsgzDataHistoryModel model);

    /**
     * 更新数据信息
     * @param model
     */
    void updateData(TsgzDataHistoryModel model);
}