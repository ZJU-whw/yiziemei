package com.tl.bjts.fetch.data.aop;



import com.github.pagehelper.Page;
import com.tl.bjts.fetch.data.model.TLITEListInfo;
import com.tl.bjts.fetch.data.utils.SnippetUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @Description:map中key大写转小写aop
 * @Author Neo Lin
 * @Date  2017/11/24 15:58
 */
@Aspect
@Component
public class ToLowerMapKeyAspect {

    private  final Logger LOGGER = LoggerFactory.getLogger(ToLowerMapKeyAspect.class);


    @Around("@annotation(toLowerMapKey)")
    public Object toLowerMapKeyAspect(ProceedingJoinPoint pjp, ToLowerMapKey toLowerMapKey) {
        try {
            Object object = pjp.proceed();
            if (object instanceof Page){
                Page r=(Page)object;
                List<Map> fora=new ArrayList<>();
                fora.addAll(r);
                for (int i=0;i<fora.size();i++){
                    r.add(SnippetUtils.transformUpperCase((Map<String, Object>) fora.get(i)));

                }
                r.removeAll(fora);
                return r;

            }
           return object;

        }catch (Throwable e){
            e.printStackTrace();
            LOGGER.error("调用AOP 将Map key 转小写异常 errmsg--:{}",e.getMessage());
        }


        return null;


    }

}
