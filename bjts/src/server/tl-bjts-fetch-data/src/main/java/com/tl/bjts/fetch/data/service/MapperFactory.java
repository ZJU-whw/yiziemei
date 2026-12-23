package com.tl.bjts.fetch.data.service;


import com.tl.bjts.fetch.data.dao.TlHistoryDataMapper;

public class MapperFactory {

    public  static TlHistoryDataMapper createMapper(String type) {
       return  (TlHistoryDataMapper) BeanFactory.getApplicationContext().getBean(type);
    }
}
