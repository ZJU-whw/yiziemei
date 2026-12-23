package com.tl.bjts.fetch.data.controller;



import org.json.JSONException;



import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashSet;
import java.util.Set;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-05-23
 * 描述：     测试
 */
@RestController
public class MyController {

    @RequestMapping("test/a/a")
    public Object test() throws JSONException{

        Set a=new HashSet();
        a.add("a");
        return a;
    }


}
