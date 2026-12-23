package com.tl.bjts.swgl.dzba.service;

import com.tl.bjts.swgl.dzba.model.bo.NsrxxKzxxBO;
import com.tl.bjts.swgl.dzba.model.bo.ShxtDjxxBO;
import com.tl.bjts.swgl.dzba.model.domain.trigger.HgbgdInfo;

import java.util.List;

/**
 * @描述: 审核系统服务接口
 * @作者: likun
 * @时间: 2021/4/8 15:28
 */
public interface IShxtService {
    /**
     * 获取报关单数据(便捷退税3.0版本)
     * @param bgdh 报关单号
     * @return 报关单信息
     */
    HgbgdInfo getBgdDataBjts3(String bgdh);

    /**
     * 获取报关单数据(便捷退税4.0版本)
     * @param djxh 登记序号
     * @param bgdh 报关单号
     * @return 报关单信息
     */
    HgbgdInfo getBgdDataBjts4(String djxh,String bgdh);


    /**
     * 从代理证明表中获取报关单数据(便捷退税4.0版本)
     * @param djxh 登记序号
     * @param dlzmhm 代理证明号码
     * @return 报关单信息
     */
    HgbgdInfo getBgdDataBjts4FromDlzm(String djxh,String dlzmhm);

    /**
     *  根据税号从金三系统获取纳税人登记信息
     * @param nsrsbh 纳税人识别号
     * @return
     */
    ShxtDjxxBO getNsrDjxxFromJsxt(String nsrsbh);

    /**
     *  根据登记序号和扩展类型从金三系统获取扩展内容
     * @param djxh 登记序号
     * @param kzlxList 扩展类型列表
     * @return
     */
    List<NsrxxKzxxBO> getFlglcdFromJsxt(String djxh, List<String> kzlxList);

}
