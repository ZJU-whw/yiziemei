package com.tl.bjts.fetch.data.model.bo;

import com.tl.bjts.fetch.data.model.jdgl.domain.CktsSbMtsCkmxProfile;

import java.util.List;

/**
 * @描述: 外贸免退税出口明细审核系统中业务对象类
 * @作者: likun
 * @时间: 2023/7/10 11:19
 */
public class SbMtsCkmxShxtBO {
   private String tableName;

   private String sbrq;

   private List<CktsSbMtsCkmxProfile> list;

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

   public List<CktsSbMtsCkmxProfile> getList() {
      return list;
   }

   public void setList(List<CktsSbMtsCkmxProfile> list) {
      this.list = list;
   }
}
