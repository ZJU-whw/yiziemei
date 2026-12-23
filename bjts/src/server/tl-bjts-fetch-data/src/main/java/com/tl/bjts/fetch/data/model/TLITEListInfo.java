package com.tl.bjts.fetch.data.model;

import java.util.Map;

public class TLITEListInfo<T> {

    private Integer total;

    private Integer size;

    private Integer offset;

    private T details;

    private Map stat;


    public Map getStat() {
        return stat;
    }

    public void setStat(Map stat) {
        this.stat = stat;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    public T getDetails() {
        return details;
    }

    public void setDetails(T details) {
        this.details = details;
    }
}
