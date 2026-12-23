package com.tl.bjts.fetch.data.model.bo;

import com.tl.bjts.fetch.data.model.jdgl.domain.CktsSbMdtCkmxProfile;

import java.util.List;

/**
 * @描述: 生产免抵退税审核系统中业务对象类
 * @作者: likun
 * @时间: 2023/7/10 11:19
 */
public class SbMdtsMxbShxtBO {
   private String tableName;

   private String sbrq;

   private List<CktsSbMdtCkmxProfile> list;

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

   public List<CktsSbMdtCkmxProfile> getList() {
      return list;
   }

   public void setList(List<CktsSbMdtCkmxProfile> list) {
      this.list = list;
   }
}
