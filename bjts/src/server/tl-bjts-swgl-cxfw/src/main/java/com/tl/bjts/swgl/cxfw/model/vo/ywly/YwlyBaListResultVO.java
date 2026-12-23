package com.tl.bjts.swgl.cxfw.model.vo.ywly;

import java.util.List;

/**
 * 说明：BA_LIST 出参（列表 + 场景计数）
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyBaListResultVO {

    /** 当前页码 */
    private Integer page;
    /** 总记录数 */
    private Long records;
    /** 总页数 */
    private Integer total;
    /** 数据数组 */
    private List<YwlyBaVO> rows;
    /** 各场景计数 */
    private YwlyBaCountVO tjInfo;

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Long getRecords() {
        return records;
    }

    public void setRecords(Long records) {
        this.records = records;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public List<YwlyBaVO> getRows() {
        return rows;
    }

    public void setRows(List<YwlyBaVO> rows) {
        this.rows = rows;
    }

    public YwlyBaCountVO getTjInfo() {
        return tjInfo;
    }

    public void setTjInfo(YwlyBaCountVO tjInfo) {
        this.tjInfo = tjInfo;
    }

    @Override
    public String toString() {
        return "YwlyBaListResultVO{" +
                "page=" + page +
                ", records=" + records +
                ", total=" + total +
                ", rows.size=" + (rows == null ? 0 : rows.size()) +
                ", tjInfo=" + tjInfo +
                '}';
    }
}
