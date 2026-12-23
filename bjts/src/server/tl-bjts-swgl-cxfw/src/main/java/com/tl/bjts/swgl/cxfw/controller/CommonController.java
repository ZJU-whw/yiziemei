package com.tl.bjts.swgl.cxfw.controller;

import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.StreetTreeNode;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.common.ext.utils.BaseController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;

@RequestMapping("common")
@RestController
public class CommonController extends BaseController {
    @Autowired
    CommonService commonService;

    /**
     * 获取街道乡镇树
     * @param request
     * @return
     * @throws Exception
     */
    @PostMapping("streetTree")
    public SimpleResult readjson(HttpServletRequest request) throws Exception {
        SimpleResult result=new SimpleResult();
        List<StreetTreeNode> list = new ArrayList<>();
        //权限税务机关
        String qxSwjg = commonService.getQxdm();
        list  = commonService.getStreetTree(commonService.getCurrentUser().getSwjgDm(),TlUtils.getPreSwjgdm(qxSwjg));
        result.setData(list);
        return result;
    }

}
