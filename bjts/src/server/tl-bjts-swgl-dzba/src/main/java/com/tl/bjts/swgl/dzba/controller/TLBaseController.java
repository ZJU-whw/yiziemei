package com.tl.bjts.swgl.dzba.controller;

import com.github.pagehelper.Page;
import com.tl.common.ext.model.PageInfo;
import com.tl.common.ext.utils.BaseController;
import java.util.ArrayList;
import java.util.List;

/*
 * @Description: 控制器常用工具
 * @Author Neo Lin
 * @Date  2018/4/11 14:30
 */
public class TLBaseController extends BaseController {

    public PageInfo dealPageInfo(List list) {
        PageInfo<List> pageInfo = new PageInfo();
        if(list != null && !list.isEmpty()) {
            Page page = (Page)list;
            com.github.pagehelper.PageInfo pi = page.toPageInfo();
            pageInfo.setPage(Integer.valueOf(pi.getPageNum())); // 当前页号
            pageInfo.setRecords((int)pi.getTotal()); // 总记录数
            pageInfo.setCount(Long.valueOf(pi.getTotal()));
            pageInfo.setTotal(Integer.valueOf(pi.getPages())); // 总页数
            pageInfo.setRows(pi.getList());

        } else {
            pageInfo.setPage(Integer.valueOf(1));
            pageInfo.setRecords(Integer.valueOf(0));
            pageInfo.setTotal(Integer.valueOf(0));
            pageInfo.setCount(Long.valueOf(0L));
            pageInfo.setRows(new ArrayList());
        }

        return pageInfo;
    }

}