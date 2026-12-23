package com.tl.bjts.swgl.glfw.service;


import com.tl.bjts.swgl.glfw.model.SimpleResult;
import com.tl.bjts.swgl.glfw.model.dto.*;
import com.tl.bjts.swgl.glfw.model.vo.*;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.sjtsgwry.CzryxxVO;
import java.util.List;
import java.util.Map;

public interface TktzsService {

    // 调库通知书查询
    List<TktzsqdVO> queryTktzsqd(TktzsqdDTO tktzsqdDTO);

    // 调库通知书查询(记录数)
    Long queryTktzsqdCount(TktzsqdDTO tktzsqdDTO);

    //调库通知书查询（合计）
    Map queryTktzsqdSum(TktzsqdDTO tktzsqdDTO);

    //生成调库通知书清单
    void generateTktzsqd(TktzsqdDTO dto);

    //调库通知书清单-设置清单操作
    void tktzsqdSetQdcz(Map dto);

    //调库通知书书清单撤回
    void withdrawTktzsqd(List<String> noArr, List<String> qdnoArr);

}
