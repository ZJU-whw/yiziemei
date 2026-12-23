package com.tl.bjts.fetch.data.service;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;

import com.tl.bjts.fetch.data.model.TLITEListInfo;
import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import java.util.Map;


/**
 * 作者:     zhouxi
 * 创建时间： 2019-05-22
 * 描述：    反射调用Mapper 接口中的方法名
 */
@Service
public class TlHistoryBaseDataQueryService {

    @Autowired
    SqlSession sqlSession;

    public TLITEListInfo getTLITEList(Map parampMap){
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("size")).intValue();
        TLITEListInfo res=new TLITEListInfo();
        List<Map> resList=getList(parampMap);
        Page<Map> page = (Page<Map>) resList;
        res.setDetails(page.getResult());
        res.setOffset(offset);
        res.setSize(size);
        res.setTotal(Integer.valueOf((int)page.getTotal()));
        // 是否需要进行特殊统计
        if (parampMap.get("isStat").equals("Y")){
            Map stat=getStat(parampMap);
            res.setStat(stat);
        }
        return res;
    }


    public List<Map> getList(Map parampMap){
        List<Map> var1=null;
        int offset=((Number)parampMap.get("offset")).intValue();
        int size=((Number)parampMap.get("size")).intValue();
        try{
            Object instance =getInstance("TlHistoryBaseDataQueryMapper");
            Method method = instance.getClass().getMethod("selectById", Map.class);
            PageHelper.offsetPage(offset,size);
            Object res =method.invoke(instance,parampMap);
            if (res instanceof List){
                var1=(List<Map>) res;
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return var1;
    }


    // 有无需要特殊处理的统计值
    private Map getStat(Map parampMap){
        Map stat=null;
        try{
            Object instance =getInstance("TlHistoryBaseDataQueryMapper");
            Method method = instance.getClass().getMethod("selectById", Map.class);
            Object res =method.invoke(instance,parampMap);
            if (res instanceof List){
               List<Map> var1=(List<Map>) res;
               if (!var1.isEmpty()){
                   stat=var1.get(0);
               }
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    return stat;

    }


    public Object getInstance(String className){
        try{
            Class interfaceImpl = Class.forName(className);//这里要写全类名
            Object instance = Proxy.newProxyInstance(
                    interfaceImpl.getClassLoader(),
                    new Class[]{interfaceImpl},
                    new MyInvocationHandler(sqlSession.getMapper(interfaceImpl))
            );
            return instance;
        }catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }

}
