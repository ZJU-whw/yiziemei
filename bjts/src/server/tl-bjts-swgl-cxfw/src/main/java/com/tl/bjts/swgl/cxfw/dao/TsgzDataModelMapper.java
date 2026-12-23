package com.tl.bjts.swgl.cxfw.dao;

import com.tl.bjts.swgl.cxfw.model.domain.TsgzDataModel;
import com.tl.bjts.swgl.cxfw.model.vo.tsgz.SwjgDispsxVO;
import com.tl.bjts.swgl.cxfw.model.vo.tsgz.TsgzSecAQyckSbVO;
import com.tl.bjts.swgl.cxfw.utils.TlTkMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface TsgzDataModelMapper extends TlTkMapper<TsgzDataModel> {

    /**
     * 保存数据信息
     * @param model
     */
    void saveData(TsgzDataModel model);

    /**
     * 查询数据信息是否存在
     * @param model
     * @return
     */
    TsgzDataModel existData(TsgzDataModel model);

    /**
     * 插入数据信息
     * @param model
     */
    void insertData(TsgzDataModel model);

    /**
     * 更新数据信息
     * @param model
     */
    void updateData(TsgzDataModel model);

    /**
     * 2026年以来企业出口及申报排名
     * @return
     * @param qxdm
     * @param pm
     */
    List<TsgzSecAQyckSbVO> getQyckSbList(@Param("qxdm") String qxdm, @Param("pm") int pm);

    /**
     * 批量查询税务机关显示顺序
     * @param qxdm 税务机关代码权限
     * @return Map<税务机关代码, 显示顺序>
     */
    List<SwjgDispsxVO> getDispsxMapBySwjgDms(@Param("qxdm") String qxdm);
}