package com.tl.bjts.swgl.dzba.utils;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.tl.bjts.swgl.dzba.annotation.Exclude;

/**
 * @Author：Mamf
 * @Date: 2018/1/19.
 * @Description:
 */
public class AnnotationExclusionStrategy implements ExclusionStrategy {

    @Override
    public boolean shouldSkipField(FieldAttributes fieldAttributes) {
         return fieldAttributes.getAnnotation(Exclude.class) != null;
    }

    @Override
    public boolean shouldSkipClass(Class<?> aClass) {
        return false;
    }
}
