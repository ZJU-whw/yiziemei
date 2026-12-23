package com.tl.bjts.swgl.dzba.adapter;

import com.google.gson.stream.JsonWriter;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 * @Description: 自定义json处理
 * 使用此方式，gson的版本需要2.8.5及以上
 * @Author 王兆阳
 * @Date 2021/4/9 9:24
 * @Version 1.0
 */
public class ZtJsonWriter extends JsonWriter {

   public ZtJsonWriter(Writer writer){
       super(writer);
   }

   private String getDeferredName()  throws NoSuchFieldException,IllegalAccessException,IllegalArgumentException{
       Field field = this.getClass().getSuperclass().getDeclaredField("deferredName");

       field.setAccessible(true);
       String deferredName = (String)field.get(this);
       return deferredName;
   }

    private void setDeferredName(String str)  throws NoSuchFieldException,IllegalAccessException,IllegalArgumentException{
        Field field = this.getClass().getSuperclass().getDeclaredField("deferredName");
        field.setAccessible(true);
        field.set(this,str);
    }

    private Writer getWriter() throws NoSuchFieldException,IllegalAccessException,IllegalArgumentException{
        Field field = this.getClass().getSuperclass().getDeclaredField("out");
        field.setAccessible(true);
        return (Writer)field.get(this);
    }

    private void invoke(String methodName)  throws NoSuchMethodException,IllegalAccessException,IllegalArgumentException,InvocationTargetException {
        Method method=  this.getClass().getSuperclass().getDeclaredMethod(methodName,null);
        method.setAccessible(true);
        method.invoke(this,null);
    }

    private void invoke(String methodName,Class[] classes,Object[] obj)  throws NoSuchMethodException,IllegalAccessException,IllegalArgumentException,InvocationTargetException {
        Method method=  this.getClass().getSuperclass().getDeclaredMethod(methodName,classes);
        method.setAccessible(true);
        method.invoke(this,obj);
    }

   @Override
   public ZtJsonWriter nullValue() throws IOException {

        try {
            if (getDeferredName() != null) {
                if (getSerializeNulls()) {
                    invoke("writeDeferredName");
                } else {
                    setDeferredName(null);
                    return this; // skip the name and the value
                }
            }
            invoke("beforeValue");
            invoke("string",new Class[]{String.class},new Object[]{""});
//            getWriter().write("\"\"");
        }catch (NoSuchFieldException e){
            e.printStackTrace();
        }catch (IllegalAccessException e1){
            e1.printStackTrace();
        }catch (IllegalArgumentException e2){
            e2.printStackTrace();
        }catch (InvocationTargetException e3){
            e3.printStackTrace();
        }catch (NoSuchMethodException e4){
            e4.printStackTrace();
        }
        return this;
    }
}
