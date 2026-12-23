package com.tl.bjts.swgl.cxfw.model.dto.fxgl;

import java.math.BigDecimal;
import java.util.List;

/**
 * @description 出口应征税货物提交批量处理参数
 * @author: Mamf
 * @date: 2024/7/16 12:00
 */
public class CkyzsUpdateDTO {

    private List<CkyzsUpdate> saveList;  //标注列表

    private String remark; //标注信息

    public List<CkyzsUpdate> getSaveList() {
        return this.saveList;

    }

    public void setSaveList(List<CkyzsUpdate> saveList) {
        this.saveList = saveList;
    }

    public String getRemark() {
        return this.remark;

    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public static class CkyzsUpdate {

        private BigDecimal djxh;

        private String ckbgdh;

        public BigDecimal getDjxh() {
            return this.djxh;

        }

        public void setDjxh(BigDecimal djxh) {
            this.djxh = djxh;
        }

        public String getCkbgdh() {
            return this.ckbgdh;

        }

        public void setCkbgdh(String ckbgdh) {
            this.ckbgdh = ckbgdh;
        }
    }


}
