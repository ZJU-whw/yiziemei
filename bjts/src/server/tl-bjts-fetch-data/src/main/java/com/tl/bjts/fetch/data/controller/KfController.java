package com.tl.bjts.fetch.data.controller;

import com.github.pagehelper.Page;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tl.bjts.fetch.data.dao.BjtsMapper;
import com.tl.bjts.fetch.data.model.PageInfo;
import com.tl.bjts.fetch.data.model.SimpleResult;
import com.tl.bjts.fetch.data.model.vo.QysbDsbdVo;
import com.tl.bjts.fetch.data.model.vo.ScsbwtsQcVO;
import com.tl.bjts.fetch.data.service.CxShxtService;
import com.tl.common.utils.CommonUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.session.RowBounds;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

/**
 * @Author：Mamf
 * @Date: 2019/8/22.
 * @Description:
 */
@RestController
public class KfController {

    @Autowired
    CxShxtService cxShxtService;

    @Autowired
    BjtsMapper bjtsMapper;

    /**
     * 免抵退申报对审比对
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/qysbdsbd")
    public SimpleResult queryQysbdsbd(HttpServletRequest request)throws Exception{
        SimpleResult rtn=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());

        Map<String,String> pramMap = new Gson().fromJson(reqStr,new TypeToken<Map<String,String>>(){}.getType());


        String offset= StringUtils.trimToEmpty(pramMap.get("offset"));
        String size=StringUtils.trimToEmpty(pramMap.get("size"));
        if("".equals(offset)){
            pramMap.put("offset","0");
        }
        if("".equals(size)){
            pramMap.put("size", RowBounds.NO_ROW_LIMIT+"");
        }

        String qyhgdm = bjtsMapper.selectNsrxxQyhgdm(pramMap);
        pramMap.put("qyhgdm",qyhgdm);

        Page<QysbDsbdVo> page=(Page<QysbDsbdVo>)cxShxtService.qysbdsbd(pramMap);
        PageInfo<QysbDsbdVo> pageInfo = new PageInfo<>();
        pageInfo.setTotal(page.getTotal());
        pageInfo.setDetail(page);
        pageInfo.setOffset(Integer.valueOf(pramMap.get("offset")));
        pageInfo.setSize(Integer.valueOf(pramMap.get("size")));

        rtn.setData(pageInfo);

        return rtn;
    }

    /**
     * 查询首次申报未退税账册
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/scsbwtsqc")
    public SimpleResult queryScsbwtsqc(HttpServletRequest request)throws Exception{
        SimpleResult rtn=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,String> pramMap = new Gson().fromJson(reqStr,new TypeToken<Map<String,String>>(){}.getType());
        String offset= StringUtils.trimToEmpty(pramMap.get("offset"));
        String size=StringUtils.trimToEmpty(pramMap.get("size"));
        if("".equals(offset)){
            pramMap.put("offset","0");
        }
        if("".equals(size)){
            pramMap.put("size", RowBounds.NO_ROW_LIMIT+"");
        }
        Page<ScsbwtsQcVO> page=(Page<ScsbwtsQcVO>)cxShxtService.getScsbwtsqc(pramMap);
        PageInfo<ScsbwtsQcVO> pageInfo = new PageInfo<>();
        pageInfo.setTotal(page.getTotal());
        pageInfo.setDetail(page);
        pageInfo.setOffset(Integer.valueOf(pramMap.get("offset")));
        pageInfo.setSize(Integer.valueOf(pramMap.get("size")));
        rtn.setData(pageInfo);
        return rtn;
    }





}
