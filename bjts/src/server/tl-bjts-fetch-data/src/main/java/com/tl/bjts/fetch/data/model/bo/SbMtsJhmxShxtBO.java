package com.tl.bjts.fetch.data.model.bo;

import com.tl.bjts.fetch.data.model.jdgl.domain.CktsSbMtsJhmxProfile;

import java.util.List;

/**
 * @描述: 外贸免退税进货明细审核系统中业务对象类
 * @作者: likun
 * @时间: 2023/7/10 11:19
 */
public class SbMtsJhmxShxtBO {
   private String tableName;

   private String sbrq;

   private List<CktsSbMtsJhmxProfile> list;

   public String getTableName() {
      return tableName;
   }

   public void setTableName(String tableName) {
      this.tableName = tableName;
   }

   public String getSbrq() {
      return sbrq;
   }

   public void setSbrq(String sbrq) {
      this.sbrq = sbrq;
   }

   public List<CktsSbMtsJhmxProfile> getList() {
      return list;
   }

   public void setList(List<CktsSbMtsJhmxProfile> list) {
      this.list = list;
   }
}
